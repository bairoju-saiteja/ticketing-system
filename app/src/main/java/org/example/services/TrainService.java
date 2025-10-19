package org.example.services;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.entities.Train;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class TrainService {
    private Train train;
    private static final String trainDbLocation = "C:\\Users\\saite\\OneDrive\\Desktop\\IRCTC\\app\\src\\main\\java\\org\\example\\localDB\\trains.json";
      List<Train> trainList;
     ObjectMapper mapper = new ObjectMapper();

    public  void allAvailableTrains() throws IOException {

        trainList = loadTrain();
    }
    public void seatsAvailableTrains(Train train){
        List<List<Integer>> seats = train.getSeats();

        for(int i=0;i<seats.size();i++){
            if(i==0){
                System.out.print("  ");
                for(int j=0;j<seats.get(i).size();j++){
                    System.out.print(j+" ");
                }
            }
            System.out.println();
            for(int j=0;j<seats.get(i).size();j++){
                if(j==0){
                    System.out.print(i+" ");
                }
                System.out.print(seats.get(i).get(j) == 0?"E ":"F ");
            }
                System.out.println();
        }

    }

    public boolean isSeatAvailable(int row, int col,Train train){
        if(row >=0 && row<train.getSeats().size()&&col>=0 && col<train.getSeats().get(0).size()){
            return  (train.getSeats().get(row).get(col) == 0?true:false);
        }
        return false;
    }

    public void updateTrain(Train train1) throws IOException{
        allAvailableTrains();
        for(int i=0;i<trainList.size();i++){
//            System.out.println(trainList.get(i).getTrainID() +"   "+train1.getTrainID());
            if(trainList.get(i).getTrainID().equals(train1.getTrainID())){
                trainList.set(i,train1);
//                System.out.println("Equalllllllllll");
//                System.out.println(t.toString());
                break;
            }
        }

        writeTrain();

    }

    public List<Train> loadTrain() throws IOException{
        File file = new File(trainDbLocation);
        return mapper.readValue(file, new TypeReference<List<Train>>() {});
    }

    public void writeTrain() throws IOException{
        File file = new File(trainDbLocation);
        mapper.writeValue(file,trainList);
    }


}
