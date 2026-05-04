package com.re.ktth2.controller;

import com.re.ktth2.model.entity.Device;
import com.re.ktth2.service.BrandService;
import com.re.ktth2.service.DeviceService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

@Controller
@RequestMapping("/devices")
@RequiredArgsConstructor
public class DeviceController {

    private final DeviceService deviceService;
    private final BrandService brandService;

    @Value("${app.upload.dir:uploads/images}")
    private String uploadDir;

    @Value("${app.upload.public-prefix:/uploads/images/}")
    private String uploadPublicPrefix;

    @GetMapping
    public String listDevices(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) Long brandId,
            @RequestParam(defaultValue = "0") int page,
            Model model) {

        Page<Device> devicePage = deviceService.findAll(name, brandId, PageRequest.of(page, 5));

        model.addAttribute("devices", devicePage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", devicePage.getTotalPages());
        model.addAttribute("brands", brandService.findAll());
        model.addAttribute("searchName", name);
        model.addAttribute("searchBrandId", brandId);

        return "device/list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("device", new Device());
        model.addAttribute("brands", brandService.findAll());
        return "device/form";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Device device = deviceService.findById(id);
        if (device == null) {
            return "redirect:/devices";
        }
        model.addAttribute("device", device);
        model.addAttribute("brands", brandService.findAll());
        return "device/form";
    }

    @PostMapping("/save")
    public String saveDevice(@Valid @ModelAttribute("device") Device device,
                             BindingResult result,
                             @RequestParam(value = "imageFile", required = false) MultipartFile imageFile,
                             Model model) throws IOException {

        if (result.hasErrors()) {
            model.addAttribute("brands", brandService.findAll());
            return "device/form";
        }

        if (device.getId() != null) {
            Device existingDevice = deviceService.findById(device.getId());
            if (device.getManufactureDate() == null) {
                device.setManufactureDate(existingDevice.getManufactureDate());
            }
        }

        if (imageFile != null && !imageFile.isEmpty()) {
            Path root = Paths.get(uploadDir).toAbsolutePath().normalize();
            Files.createDirectories(root);

            String fileName = UUID.randomUUID() + "_" + imageFile.getOriginalFilename();
            Files.copy(imageFile.getInputStream(), root.resolve(fileName), StandardCopyOption.REPLACE_EXISTING);

            device.setProductImage(uploadPublicPrefix + fileName);
        } else if (device.getId() != null) {
            Device existingDevice = deviceService.findById(device.getId());
            if (existingDevice != null) {
                device.setProductImage(existingDevice.getProductImage());
            }
        }

        deviceService.save(device);
        return "redirect:/devices";
    }

    @GetMapping("/delete/{id}")
    public String deleteDevice(@PathVariable Long id) {
        deviceService.deleteById(id);
        return "redirect:/devices";
    }
}
