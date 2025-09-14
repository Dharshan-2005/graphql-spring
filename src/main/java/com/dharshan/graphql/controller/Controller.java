package com.dharshan.graphql.controller;

import com.dharshan.graphql.model.Player;
import com.dharshan.graphql.model.Team;
import com.dharshan.graphql.service.Service;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;

import java.util.List;

@org.springframework.stereotype.Controller
public class Controller {

    public final Service service;
    @QueryMapping
    public List<Player> findAll(){
        return service.findAll();
    }
    @QueryMapping
    public Player findOne(@Argument int id){
        return service.findone(id);
    }

    @MutationMapping
    public String update(@Argument int id, @Argument String name, @Argument Team team){
        return service.update(id,name,team);
    }

    @MutationMapping
    public String delete(@Argument int id){
        return service.delete(id);
    }
    public Controller(Service service) {
        this.service = service;
    }
}
