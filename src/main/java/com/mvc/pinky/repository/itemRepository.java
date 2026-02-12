package com.mvc.pinky.repository;

import com.mvc.pinky.model.item;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class itemRepository {


    private JdbcTemplate jdbc;


//    public void save(item i){
//        String sql="insert into inventory ()"
//    }
    public List<item> findAll(){
        List<item> items=new ArrayList<>();
        return items;
    }

    public JdbcTemplate getJdbc() {
        return jdbc;
    }
    @Autowired
    public void setJdbc(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

}
