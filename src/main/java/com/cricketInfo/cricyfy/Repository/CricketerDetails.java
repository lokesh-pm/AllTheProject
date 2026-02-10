package com.cricketInfo.cricyfy.Repository;

import com.cricketInfo.cricyfy.Modules.PlayerDetails;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CricketerDetails extends JpaRepository<PlayerDetails, Integer> {

}
