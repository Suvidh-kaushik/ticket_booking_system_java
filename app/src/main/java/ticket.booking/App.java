package ticket.booking;

import ticket.booking.entities.User;
import ticket.booking.services.UserBookingService;
import ticket.booking.util.UserServiceUtil;

import java.io.IOException;
import java.util.*;

public class App{
    public static void main(String [] args){
       System.out.println("Running the Train Booking Service");
       Scanner scan = new Scanner(System.in);
       int option = 0;
        UserBookingService userBookingService;
        try
        {
            userBookingService = new UserBookingService();
        }catch(IOException ex){
          return;
        }

        while(option!=7){
            System.out.println("Choose Option");
            option = scan.nextInt();
            switch(option){
                case 1:
                   String name = scan.next();
                   String password = scan.next();
                   boolean signup = userBookingService.signUp(new User(name,password, UserServiceUtil.hashPassword(password),new ArrayList<>(), UUID.randomUUID().toString()));
                   if(!signup){
                       System.out.println("Could not signup");
                       return;
                   }
                    break;
                case 2:
                    String name = scan.next();
                    String password = scan.next();
                    boolean isLogin = userBookingService.loginUser(name,password);
                    if(!isLogin){
                        System.out.println("Could not signup");
                        return;
                    }
                    System.out.println("Login successful");
                    break;
                case 3:
                    System.out.println("Fetch Bookings");
                    if(userBookingService.checkLogin()){
                        System.out.println("Not logged In");
                        return;
                    }
                    userBookingService.fetchBooking();
                  break;
                case 4:

            }
        }
    }
}