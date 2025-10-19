package org.example.entities;



import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.databind.PropertyNamingStrategy;
import com.fasterxml.jackson.databind.annotation.JsonNaming;

import java.sql.Time;
import java.util.List;
import java.util.Map;

@JsonNaming(PropertyNamingStrategy.SnakeCaseStrategy.class)
@JsonIgnoreProperties(ignoreUnknown = true)
public class Train {
    private String trainID;
    private String trainNo;
    private List<List<Integer>> seats;
    private String source;
    private List<String> stations;

    public void setTrainID(String trainID){
        this.trainID = trainID;
    }
    public void setTrainNo(String trainNo){
        this.trainNo = trainNo;

    }
    public void setSeats(List<List<Integer>> seats){
        this.seats = seats;
    }

    public void setSource(String source){
        this.source = source;
    }
    public void setStations(List<String> stations){
        this.stations = stations;
    }
    public String getTrainID(){
        return trainID;
    }
    public String getTrainNo(){
        return trainNo;
    }
    public List<List<Integer>> getSeats(){
        return seats;
    }
    public String getSource(){
        return source;
    }
    public List<String> getStations(){
        return stations;
    }

    public String toString(){
        return  trainID + " " + trainNo + " " + seats + " " + source + " " + stations;
    }




}
