package com.dharshan.graphql.service;

import com.dharshan.graphql.model.Player;
import com.dharshan.graphql.model.Team;
import jakarta.annotation.PostConstruct;


import java.util.ArrayList;
import java.util.List;
;

@org.springframework.stereotype.Service
public class Service {
//    let us have the array which stores the valles of the user
    ArrayList<Player>players=new ArrayList<>();
    int id;

//    get players
    public List<Player> findAll(){
        return players;
    }
//    get player by id
    public Player findone(int Id){
        for(Player p:players){
            if(p.Id()==Id){
                return p;
            }
        }
        return null;
    }

//    update the player
    public String update(int id,String name, Team team){
        for(int i=0;i<players.size();i++){
            Player p=players.get(i);
            if(p.Id()==id){
                players.set(i,new Player(id,name,team));
                return "Updated sucessfully";
            }
        }
        return "No record found";
    }
//    delete the record
    public String delete(int id){
        for(int i=0;i<players.size();i++){
            Player p=players.get(i);
            if(p.Id()==id){
                players.remove(i);
                return "Record deleted sucessfully";
            }
        }
        return "No record found";
    }

    @PostConstruct
    public void init(){
        players.add(new Player(1,"Dhoni",Team.CSK));
        players.add(new Player(2,"ROHIT",Team.MI));
        players.add(new Player(3,"PANDIYA",Team.GT));
        players.add(new Player(4,"KHOLI",Team.RCB));
    }
}
