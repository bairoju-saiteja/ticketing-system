package org.example.services;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.common.math.PairedStats;
import org.example.entities.Ticket;
import org.example.entities.Train;
import org.example.entities.User;
import org.example.util.HashedPasswords;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;


public class UserBookingService {
    private User user;
    private static final String userDbLocation = "C:\\Users\\saite\\OneDrive\\Desktop\\IRCTC\\app\\src\\main\\java\\org\\example\\localDB\\users.json";
    private List<User> userList;
    private static ObjectMapper mapper = new ObjectMapper();

    public UserBookingService(String name,String passWord) throws IOException {
//        this.user = user;

        userList = loadUserFromFile();
        user = userLogin(name,passWord);
        if(user != null){
            System.out.println("User Login Successful");
        }
        else
            System.out.println("User Login Failed");

    }
    public UserBookingService() throws IOException {
        File userFile = new File(userDbLocation);
        userList = mapper.readValue(userFile, new TypeReference<List<User>>() {});

    }

    public User userLogin(String name,String passWord) {
         Optional<User> op = userList.stream().filter(e -> e.getName().equals(name) && e.getPassword().equals(passWord)).findFirst();
         if(!op.isPresent()){
             return null;
         }
         return op.get();

    }
    public Boolean signUp(User user) {
        try{
//            this.user = user;
            userList.add(user);
            writeUserToFile();
            return Boolean.TRUE;
        }
        catch(Exception e){
            return Boolean.FALSE;
        }

    }

    public User getUser() {
        return user;
    }

    public void bookTicket(String src, String dest,String dateOfTravel) throws IOException {
        List<Ticket> lTicket = user.getTicketsBooked();
        Ticket ticket = new Ticket();
        ticket.setTicketID(Integer.toString((int)(Math.random() * 900000) + 100000));
        ticket.setUserID(user.getUserID());
        TrainService trainService = new TrainService();
        trainService.allAvailableTrains();
        List<Train> trains = trainService.trainList;
        boolean srcFound = false;
        boolean destFound = false;
        Train mainTrain = null;
        for(Train train : trains){
            if(!train.getSource().equals(src)){
                continue;
            }
            else{
                Optional<String> op = train.getStations().stream().filter(station -> station.equals(dest)).findFirst();
                if(op.isPresent()){
                    srcFound = true;
                    destFound = true;
                    mainTrain = train;
                }
            }
        }
        if(!srcFound && !destFound){
            System.out.println("Train Not Found");
            return;
        }
        ticket.setSource(mainTrain.getSource());
        ticket.setDestination(dest);
        ticket.setDateOfTravel(dateOfTravel);
        ticket.setTrain(mainTrain);
        trainService.seatsAvailableTrains(mainTrain);
        Scanner sc = new Scanner(System.in);
        int row=0,col=0;
        boolean seatFound = false;
        while(!seatFound){
            System.out.println("\nSelect the seat number ROW");
            row = sc.nextInt();
            System.out.println("Select the seat number Column");
            col = sc.nextInt();
            seatFound = trainService.isSeatAvailable(row,col,mainTrain);
            if(!seatFound){
                System.out.println("Seat Not Available. Choose another one");
            }
        }
        mainTrain.getSeats().get(row).set(col, 1);
        trainService.updateTrain(mainTrain);
        ticket.setSeatNo(row +""+col);
        user.setTicketsBooked(getTickets(ticket));
        updateUserList();
        System.out.println("Train Booked Successfully");
        return;
    }

    public List<Ticket> getTickets(Ticket ticket) {
        user.getTicketsBooked().add(ticket);
        return user.getTicketsBooked();
    }

    public void writeUserToFile() throws IOException {
        File userFile = new File(userDbLocation);
        mapper.writeValue(userFile,userList);
    }

    public List<User> loadUserFromFile() throws IOException {
        File userFile = new File(userDbLocation);
        return mapper.readValue(userFile, new TypeReference<List<User>>() {});

    }

    public void updateUserList() throws IOException {
        for(User us: userList){
            if(user.getUserID().equals(us.getUserID())){
                us = user;
                break;
            }
        }
        writeUserToFile();
    }

    public void cancelTicket(String ticketID) throws IOException {
        boolean isFound = false;
        List<Ticket> lTicket = user.getTicketsBooked();
        for(Ticket ticket : lTicket){
            if(ticket.getTicketID().equals(ticketID)){
                lTicket.remove(ticket);
                int row = ticket.getSeatNo().charAt(0) - '0';
                int col = ticket.getSeatNo().charAt(1) - '0';
                ticket.getTrain().getSeats().get(row).set(col, 0);
                TrainService trainService = new TrainService();
                trainService.updateTrain(ticket.getTrain());
                isFound = true;
                break;
            }
        }
        if(!isFound){
            System.out.println("Ticket Not Found");
            return;
        }
        user.setTicketsBooked(lTicket);
        writeUserToFile();
    }

    public void viewTicket(Ticket ticket) {
        System.out.println("====================================");
        System.out.println("|           TRAIN TICKET           |");
        System.out.println("====================================");
        System.out.printf ("| %-15s : %-15s |\n", "Ticket ID", ticket.getTicketID());
        System.out.printf ("| %-15s : %-15s |\n", "Date", ticket.getDateOfTravel());
        System.out.printf ("| %-15s : %-15s |\n", "Train ID", ticket.getTrain().getTrainID());
        System.out.printf ("| %-15s : %-15s |\n", "Source", ticket.getSource());
        System.out.printf ("| %-15s : %-15s |\n", "Destination", ticket.getDestination());
        System.out.printf ("| %-15s : %-15s |\n", "Seat No", ticket.getSeatNo());
        System.out.println("====================================");
    }


    public void viewTickets(){
        for(Ticket ticket: user.getTicketsBooked()){
            viewTicket(ticket);
            System.out.println();
        }
    }





}
