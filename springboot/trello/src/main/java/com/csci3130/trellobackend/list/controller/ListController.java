package com.csci3130.trellobackend.list.controller;

import com.csci3130.trellobackend.list.controller.model.ListModel;
import com.csci3130.trellobackend.list.service.Implementation.ListServiceImplementation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/list")
public class ListController {


    @Autowired
    ListServiceImplementation listService;

    @PostMapping("/save")
    public String createList(@RequestBody ListModel listModel){
        String response = listService.createList(listModel);
        return response;
    }

    //Delete
    //Update
}
