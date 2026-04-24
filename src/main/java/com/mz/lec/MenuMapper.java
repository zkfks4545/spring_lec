package com.mz.lec;

import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface MenuMapper {



    @Select("select * from menu_test")
    List<MenuVO> selectAll();

    @Delete("delete from menu_test where m_no = #{no}")
    void deleteMenu(int no);

    @Insert("insert into menu_test values (menu_test_seq.nextval, #{m_name}, #{m_price})")
    void insertMenu(MenuVO menuVO);

    @Update("update menu_test set m_price = #{m_price} where m_no = #{m_no}")
    void updateMenu(MenuVO menuVO);

    @Select("select * from menu_test where m_no = #{no}")
    MenuVO selectOne(int no);

    @Update("update menu_test set m_name = #{m_name}, m_price = #{m_price} where m_no = #{m_no}")
    void updateMenu2(MenuVO menuVO);
}
