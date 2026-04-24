package com.mz.lec;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/menu")
@Controller
public class MenuC {

    @Autowired
    private MenuService menuService;

    @GetMapping
    public String menu(Model model) {
        // db에서 menutable 전체조회
        // DAO (M) => service           VO POJO
        // service => controller
        // controller => view
        // view => index.jsp

//        MenuService

        List<MenuVO> menus = menuService.selectAllMenu();
        System.out.println(menus);
        model.addAttribute("menus", menus);

        return "select";
    }

    @GetMapping("/del")
    public String deleteMenu(@RequestParam int no) {
        System.out.println(no);
        menuService.deleteMenu(no);
        return "redirect:/menu";
    }
//    @PostMapping("/menu")
//    public String addMenu(@RequestParam String m_name, @RequestParam int m_price) {
//        System.out.println(m_name);
//        System.out.println(m_price);
//        return "index";
//    }

    @PostMapping
    public String addMenu(@ModelAttribute MenuVO menuVO) {
        System.out.println(menuVO);
        menuService.addMenu(menuVO);
        return "redirect:/menu";
    }

    @GetMapping("/edit")
    public String editMenu(MenuVO menuVO) {
        menuService.editMenu(menuVO);
        return "redirect:/menu";
    }

    @GetMapping("/detail")
    public String detailMenu(@RequestParam int no, Model model) {
        model.addAttribute("menu", menuService.getMenu(no));
        return "detail";
    }

    @GetMapping("/update")
    public String updateMenu(@RequestParam int no, Model model) {
        model.addAttribute("menu", menuService.getMenu(no));
        return "update";
    }

    @PostMapping("/update")
    public String updateMenu(MenuVO menuVO) {
        menuService.updateMenu(menuVO);

        return "redirect:/menu/detail?no=" + menuVO.getM_no();
    }

    @GetMapping("/{id}")
    public String detailMenu2(@PathVariable int id, Model model) {
        System.out.println(id);
        model.addAttribute("menu", menuService.getMenu(id));
        return "detail";
    }

    @ResponseBody
    @GetMapping("/json")
    public MenuVO getJSON(@RequestParam int m_no) {
        return menuService.getMenu(m_no);
    }

    @ResponseBody
    @GetMapping("/json/all")
    public List<MenuVO> getJSON() {
        return menuService.selectAllMenu();
    }

}
