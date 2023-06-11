package com.csci3130.trellobackend.List.controller;

import com.csci3130.trellobackend.List.entity.ListModel;
import com.csci3130.trellobackend.List.service.ListService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/list")
public class ListController {


    @Autowired
    ListService listService;

    @PostMapping("/save")
    public String createList(@RequestBody ListModel listModel){
        String response = listService.createList(listModel);
        return response;
    }

    //Delete
    //Update
}
