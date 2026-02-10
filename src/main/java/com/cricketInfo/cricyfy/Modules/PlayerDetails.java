package com.cricketInfo.cricyfy.Modules;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.Date;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PlayerDetails {
    @Id
    int cricketer_id;
    String name;
    int jersey_number;
    LocalDate date_of_birth;
    String country;
    String playing_role;
    String batting_style;
    String bowling_style;
    String team_name;
    int matches_played;
    int total_runs;
    int total_wickets;
    float batting_average;
    float bowling_average;


}
