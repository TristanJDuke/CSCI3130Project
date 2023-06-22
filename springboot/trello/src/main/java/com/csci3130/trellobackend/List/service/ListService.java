package com.csci3130.trellobackend.List.service;

import com.csci3130.trellobackend.List.entity.ListModel;
import com.csci3130.trellobackend.List.repository.ListRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ListService implements IListService{

    @Autowired
    ListRepository listRepository;

    public String createList(ListModel listModel){
        listRepository.save(listModel);
        return "List data successfully created";
    }
}
