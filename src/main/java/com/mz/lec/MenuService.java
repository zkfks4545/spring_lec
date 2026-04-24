package com.mz.lec;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MenuService {
    // spring -> springboot (DI, IoC)

    @Autowired  // DI (dependency injection) => 객체 만들어서 할당해준거
    private MenuMapper menuMapper;


    public List<MenuVO> selectAllMenu(){
        // db -> mybatis ( db server, sql ) => .xml (config.xml, mapper.xml)
        // mybatis => controller
        // controller => view
        // view => index.jsp
        // index.jsp => jsp
        // jsp => html
        // html => browser
        // browser => user

        menuMapper.selectAll();
//        MenuMapper.selectAll();

        // JPA = Java Persistence API
        // ORM = Object Relational Mapping
        // SQL => ORM => JPA
        // JPA - SQL을 고도화해서 운용하기엔 부적합


        return menuMapper.selectAll();
    }

    public void deleteMenu(int no) {
        menuMapper.deleteMenu(no);
    }

    public void addMenu(MenuVO menuVO) {
        menuMapper.insertMenu(menuVO);
    }

    public void editMenu(MenuVO menuVO) {
        menuMapper.updateMenu(menuVO);
    }

    public MenuVO getMenu(int no) {
        return menuMapper.selectOne(no);
    }

    public void updateMenu(MenuVO menuVO) {
        menuMapper.updateMenu2(menuVO);
    }
}
