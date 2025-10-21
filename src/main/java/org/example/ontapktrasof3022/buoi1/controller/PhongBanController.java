package org.example.ontapktrasof3022.buoi1.controller;

import org.example.ontapktrasof3022.buoi1.model.LoaiPhongBan;
import org.example.ontapktrasof3022.buoi1.model.PhongBan;
import org.example.ontapktrasof3022.buoi1.repository.PhongBanRepository;
import org.example.ontapktrasof3022.buoi1.service.LoaiPhongBanService;
import org.example.ontapktrasof3022.buoi1.service.PhongBanSerivce;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/phong-ban")
public class PhongBanController {
    @Autowired
    private PhongBanSerivce phongBanSerivce;

    @Autowired
    private PhongBanRepository phongBanRepository;

    @Autowired
    private LoaiPhongBanService loaiPhongBanService;


    @GetMapping("/hien-thi")
    public String PhongBanHienThi(PhongBan phongBan, Model model, LoaiPhongBan loaiPhongBan,@RequestParam(defaultValue = "0") int pageNo, @RequestParam(defaultValue = "3") int pageSize) {
        Page<PhongBan> page = phongBanSerivce.phanTrang(pageNo, pageSize);
        model.addAttribute("PhongBanList", page.getContent());
        model.addAttribute("currentPage", pageNo);
        model.addAttribute("pageSize", pageSize);
        model.addAttribute("totalPages", page.getTotalPages());
//        model.addAttribute("phongBan", phongBanSerivce.getAllPhongBans());
        model.addAttribute("loaiPhongBan", loaiPhongBanService.getAllLoaiPhongBan());
        model.addAttribute("phongBanForm", new PhongBan());
        return "phong-ban";
    }

    @PostMapping("/them")
    public String PhongBanThem(PhongBan phongBan, Model model) {
        phongBanSerivce.themPhongBan(phongBan);
        model.addAttribute("phongBan", phongBanSerivce.getAllPhongBans());
        return "redirect:/phong-ban/hien-thi";
    }

    @GetMapping("/xoa/{id}")
    public String PhongBanXoa(Model model,@PathVariable Integer id) {
        phongBanSerivce.xoaPhongBan(id);
        return "redirect:/phong-ban/hien-thi";
    }

    @GetMapping("/view-update/{id}")
    public String PhongBanViewUpdate(@PathVariable Integer id, Model model, PhongBan phongBan, LoaiPhongBan loaiPhongBan) {
        model.addAttribute("phongBan", phongBanSerivce.getPhongBanById(id));
        model.addAttribute("loaiPhongBan", loaiPhongBanService.getAllLoaiPhongBan());
        return "phong-ban-view";
    }

    @PostMapping("/sua")
    public String PhongBanSua(PhongBan phongBan, Model model) {
        phongBanSerivce.suaPhongBan(phongBan);
        return "redirect:/phong-ban/hien-thi";
    }

    @GetMapping("/detail/{id}")
    public String PhongBanDetail(Model model, PhongBan phongBan, @PathVariable Integer id, LoaiPhongBan loaiPhongBan) {
        model.addAttribute("phongBan", phongBanSerivce.getPhongBanById(id));
        return "redirect:/phong-ban/hien-thi";
    }


    @ResponseBody
    @GetMapping("/phan-trang")
    public List<PhongBan> phongBanTrang(@RequestParam("pageNo") int pageNo,@RequestParam("pageSize") int pageSize) {
        return phongBanSerivce.phanTrang(pageNo, pageSize).getContent();
    }


    @GetMapping("/tim-kiem")
    public String PhongBanTimKiem(Model model,@RequestParam(name = "ten", required = false) String ten) {
        String key = (ten == null) ? "" : ten.trim();

        // đưa productForm vào model vì template dùng th:object="${productForm}"
        model.addAttribute("phongBanForm", new PhongBan());

        // lấy kết quả: nếu key rỗng thì trả all
        List<PhongBan> results = key.isEmpty() ? phongBanSerivce.getAllPhongBans() : phongBanSerivce.timkiem(ten);
        model.addAttribute("PhongBanList", results);

        // categories cho select
        model.addAttribute("loaiPhongBan", loaiPhongBanService.getAllLoaiPhongBan());

        // giữ lại từ tìm để hiển thị lại trong ô input (tùy template)
        model.addAttribute("searchKey", key);
        return "phong-ban";
    }

}
