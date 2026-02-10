package com.cricketInfo.cricyfy.Controller;


import com.cricketInfo.cricyfy.Modules.PlayerDetails;
import com.cricketInfo.cricyfy.Service.PlayerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class PlayerController {
    @Autowired
    PlayerService playerService;

    @PostMapping("/insert")
    ResponseEntity<PlayerDetails> insertPlayer( @RequestBody PlayerDetails playerDetails) {
        return new ResponseEntity<>(playerService.insertDetails(playerDetails), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    ResponseEntity<PlayerDetails>getPlayer(@PathVariable int id){
        return new ResponseEntity<>(playerService.getPlayer(id), HttpStatus.OK);
    }
    @GetMapping("/players")
    ResponseEntity<List<PlayerDetails>> getAllPlayers(){
        return  new ResponseEntity<>(playerService.getAllPlayer(),HttpStatus.OK);
    }
    @DeleteMapping("/{id}")
     void deletePlayer(@PathVariable int id){
       playerService.deletePlayer(id);
    }
    @PutMapping("/update")
    ResponseEntity<PlayerDetails> updatePlayer(@RequestBody PlayerDetails playerDetails){
        return new ResponseEntity<>(playerService.updatePlayer(playerDetails), HttpStatus.OK);
    }
    @GetMapping("/page")
    ResponseEntity<Page<PlayerDetails>>  gettodosByPage(@RequestParam int num, @RequestParam int size){
        return new ResponseEntity<>(playerService.paging(num,size),HttpStatus.OK);
    }



}
