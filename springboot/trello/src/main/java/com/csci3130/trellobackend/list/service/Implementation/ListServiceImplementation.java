package com.csci3130.trellobackend.list.service.Implementation;

import com.csci3130.trellobackend.list.controller.model.ListModel;
import com.csci3130.trellobackend.list.repository.ListRepository;
import com.csci3130.trellobackend.list.service.ListService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ListServiceImplementation implements ListService {

    @Autowired
    ListRepository listRepository;

    @Override
    public String createList(ListModel listModel){
        listRepository.save(listModel);
        return "List data successfully created";
    }
}
