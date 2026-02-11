package com.springbootQuestion3.springBootQuestion3;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/employees")
public class TestController {

    @Autowired
    private JdbcTemplate jdbc;

    @GetMapping
    public List<Map<String,Object>> getAll() {
        return jdbc.queryForList("SELECT * FROM employee");
    }
}
