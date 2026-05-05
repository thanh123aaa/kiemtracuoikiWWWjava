package com.example.ktrack.Controller;

import com.example.ktrack.Entity.XeOto;
import com.example.ktrack.Repository.HangXeRepository;
import com.example.ktrack.Service.XeOtoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/cars")
public class XeOtoController {

    private final XeOtoService service;
    private final HangXeRepository hangRepo;

    public XeOtoController(XeOtoService service, HangXeRepository hangRepo) {
        this.service = service;
        this.hangRepo = hangRepo;
    }

    // a. Danh sách xe
    @GetMapping
    public String list(@RequestParam(required = false) String keyword,
                       @RequestParam(required = false) String maHang,
                       Model model) {

        List<XeOto> list;

        if (keyword != null && !keyword.isEmpty()) {
            list = service.search(keyword);
        } else if (maHang != null && !maHang.isEmpty()) {
            list = service.fillterByHang(maHang);
        } else {
            list = service.getAll();
        }

        model.addAttribute("cars", list);
        model.addAttribute("hangs", hangRepo.findAll());
        return "index";
    }

    // b. Chi tiết
    @GetMapping("/{id}")
    public String detail(@PathVariable String id, Model model) {
        model.addAttribute("car", service.getById(id));
        return "detail";
    }

    // e. Form thêm
    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("car", new XeOto());
        model.addAttribute("hangs", hangRepo.findAll());
        return "add";
    }

    // e. Lưu
    @PostMapping("/save")
    public String save(@ModelAttribute XeOto car) {
        service.save(car);
        return "redirect:/cars";
    }
    // form edit
    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable String id, Model model) {
        model.addAttribute("car", service.getById(id));
        model.addAttribute("hangs", hangRepo.findAll());
        return "edit";
    }

    // delete
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable String id) {
        service.delete(id);
        return "redirect:/cars";
    }
}
