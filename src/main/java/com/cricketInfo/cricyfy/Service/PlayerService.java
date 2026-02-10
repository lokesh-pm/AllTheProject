package com.cricketInfo.cricyfy.Service;


import com.cricketInfo.cricyfy.Modules.PlayerDetails;
import com.cricketInfo.cricyfy.Repository.CricketerDetails;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlayerService {
    @Autowired
    CricketerDetails cricketerDetails;

    public PlayerDetails insertDetails(PlayerDetails playerDetails) {
        return cricketerDetails.save(playerDetails);
    }

    public PlayerDetails getPlayer(int id) {
        return cricketerDetails.findById(id).orElseThrow(() -> new RuntimeException("FirstInsertDetails"));
    }

    public List<PlayerDetails> getAllPlayer() {
        return cricketerDetails.findAll();
    }

    public void deletePlayer(int id) {
        cricketerDetails.deleteById(id);
    }

    public PlayerDetails updatePlayer(PlayerDetails playerDetails) {
        return cricketerDetails.save(playerDetails);
    }

    public Page<PlayerDetails> paging(int num, int size) {
        Pageable pageable = PageRequest.of(num, size);
        return cricketerDetails.findAll(pageable);
    }

}
