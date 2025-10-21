package org.example.ontapktrasof3022.buoi2.controller;

import jakarta.validation.Valid;
import org.example.ontapktrasof3022.buoi2.model.NhanVien;
import org.example.ontapktrasof3022.buoi2.service.ChucVuService;
import org.example.ontapktrasof3022.buoi2.service.NhanVienService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;


@Controller
@RequestMapping("NhanVien/")
public class NhanVienController {

    @Autowired
    private NhanVienService NhanVienService;

    @Autowired
    private ChucVuService chucVuService;


    @GetMapping("hien-thi")
    public String getAllNhanVien(Model model) {
        model.addAttribute("NhanVienList", NhanVienService.getAllNhanVien());
        model.addAttribute("chucVuList", chucVuService.getAllChucVu());
        model.addAttribute("NhanVienForm", new NhanVien());
        return "/buoi2/hienthinv";
    }


    @PostMapping("add")
    public String addNhanVien(@Valid @ModelAttribute("NhanVienForm") NhanVien nhanVien,
                              BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("NhanVienList", NhanVienService.getAllNhanVien());
            model.addAttribute("chucVuList", chucVuService.getAllChucVu());
            return "buoi2/hienthinv";
        }
        NhanVienService.ThemNhanVien(nhanVien);
        return "redirect:/NhanVien/hien-thi";
    }

    @GetMapping("view-update/{id}")
    public String viewUpdateNhanVien(@PathVariable("id") Integer id, Model model) {
        NhanVien NhanVien = NhanVienService.getNhanVien(id);
        model.addAttribute("NhanVienList", NhanVienService.getAllNhanVien());
        model.addAttribute("chucVuList", chucVuService.getAllChucVu());
        model.addAttribute("NhanVien1", NhanVien);
        return "buoi2/update-NhanVien";
    }

    @PostMapping("update")
    public String updateNhanVien(@Valid @ModelAttribute("NhanVien1") NhanVien nhanVien,
                                 BindingResult result, Model model) {

        if (result.hasErrors()) {
            model.addAttribute("chucVuList", chucVuService.getAllChucVu());
            return "buoi2/update-NhanVien";
        }

        NhanVienService.SuaNhanVien(nhanVien);
        return "redirect:/NhanVien/hien-thi";
    }


    @GetMapping("delete/{id}")
    public String deleteNhanVien(@PathVariable("id") Integer id) {
        NhanVienService.deleteNhanVien(id);
        return "redirect:/NhanVien/hien-thi";
    }
}