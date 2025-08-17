package ticket.booking.services;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import ticket.booking.entities.Ticket;
import ticket.booking.entities.User;
import ticket.booking.util.UserServiceUtil;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;
import java.util.stream.Collectors;

public class UserBookingService{
    private User user;

    private List<User> userList;


    //using jackson library by adding to dependecies in gradle for serializing and deserializing the data
    //serialization = java object to json
    //deserialization = json to java object

    private static final ObjectMapper objectMapper = new ObjectMapper();

    private static final String USERS_PATH = "app/src/main/java/ticket/booking/localDB/users.json"; //path for json file


    public UserBookingService(User user) throws IOException
    {
        this.user = user;
        loadUsersData();
    }

    public UserBookingService() throws IOException{
       loadUsersData();
    }

    private void loadUsersData() throws IOException{
        File users = new File(USERS_PATH);
        //deserialization
        this.userList = objectMapper.readValue(users, new TypeReference<List<User>>() {} );
    }

    // what are streams, filters and maps
    // filter,maps,... are part of Java Streams API
    //stream acts like a pipe to filter/transform,sort,perform operations on the data
    // it does not store data only performs operations on it
    // filter - selects specific elements
    // map - transform the elements
    // collect - gather results
    // forEach - loop over each item
    // List<String>newlist
    // newlist.stream()
    //         .filter(n -> n%2 ==0).collect(Collections.toList());

    public Boolean loginUser(String username,String password){
        Optional<User> foundUser = userList.stream().filter(
                user1 -> {
            return user1.getName().equals(username) && UserServiceUtil.checkPassword(password, user1.getPassword());}
        ).findFirst();
        foundUser.ifPresent(userData -> this.user = userData);
        return foundUser.isPresent();
    }

    public Boolean signUp(User user1){
        try{
            userList.add(user1);
            saveUserListToFile();
            return Boolean.TRUE;
        }catch(IOException ex){
            return Boolean.FALSE;
        }
    }

    public Boolean checkLogin(){
        return this.user!=null;
    }

    private void saveUserListToFile() throws IOException{
        File usersFile = new File(USERS_PATH);
        // serialization
        objectMapper.writeValue(usersFile,userList);
    }

    public void fetchBooking(){
        user.printTickets();
    }

    public Boolean cancelBooking(String ticketId){
        //TODO
    }

    public Boolean BookSeat(String trainNum) throws IOException{
          if(this.user==null){
              System.out.println("PLEASE LOGIN TO BOOK A SEAT");
              return false;
          }

          String userId = this.user.getUserId();
        Scanner scan = new Scanner(System.in);
          int nos = scan.nextInt();
          TrainService ts = new TrainService();
          if(ts.bookSeats(trainNum,userId,nos)==true){
              this.user.
          }
    }
}