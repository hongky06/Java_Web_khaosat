package org.example.java_web_baikhaosat_02.conrtroller;

import org.example.java_web_baikhaosat_02.model.Device;
import org.example.java_web_baikhaosat_02.repository.DeviceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class DeviceController {
    @Autowired private DeviceRepository deviceRepo;

    @GetMapping("/devices")
    public String list(Model model, @RequestParam(defaultValue = "0") int page) {
        Page<Device> devicePage = deviceRepo.findAll(PageRequest.of(page, 5));[cite: 1]
        model.addAttribute("devices", devicePage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", devicePage.getTotalPages());
        return "device-list";
    }
}