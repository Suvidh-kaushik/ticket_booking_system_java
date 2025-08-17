package ticket.booking.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import ticket.booking.entities.Train;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class TrainService{
    private Train train;
    private List<Train> trainList;

    private static final ObjectMapper objectMapper = new ObjectMapper();

    private static final String TRAINS_PATH = "app/src/main/java/ticket/booking/localDB/trains.json"; //path for json file


    private void loadTrainsData() throws IOException{
        File trains = new File(TRAINS_PATH);

        this.trainList = objectMapper.readValue(trains,new TypeReference<List<Train>>(){});
    }

    private void updateTrainsData() throws IOException {
        File trains = new File(TRAINS_PATH);
        objectMapper.writeValue(trains,trainList);
    }

    TrainService() throws IOException{
      loadTrainsData();
    }

    TrainService(Train newTrain) throws IOException{
        this.train = newTrain;
        loadTrainsData();
    }

    public boolean addNewTrain(Train newTrain) throws IOException{
        this.trainList.add(newTrain);
        updateTrainsData();
    }

    public List<Train> searchTrains(String startLocation,String endLocation){
        Optional<List<Train>> result = trainList.stream().filter(train1-> train1.getStations().contains(startLocation) && train1.getStations().contains(endLocation)).toList();
        return result.isPresent().get();
    }

    public Boolean bookSeats(String trainNum, String userId, int nos) throws IOException{
        this.train = trainList.stream()
                .filter(train1 -> train1.getTrainNo().equals(trainNum))
                .findFirst()
                .orElse(null);

        if (this.train == null) {
            System.out.println("Unable to locate train");
            return false;
        }

        List<List<Integer>> seats = this.train.getSeats();

        int booked = 0;

        for (int i = 0; i < seats.size() && booked < nos; i++) {
            for (int j = 0; j < seats.get(i).size() && booked < nos; j++) {
                if (seats.get(i).get(j) == 0) {
                    seats.get(i).set(j, 1);  // mark seat as booked
                    booked++;
                }
            }
        }

        if (booked == nos) {
            this.train.setSeats(seats);
            for(int i=0;i<trainList.size();i++){
                if(trainList.get(i).getTrainNo().equals(trainNum)){
                    trainList.set(i,this.train);
                    break;
                }
            }
            updateTrainsData();
            System.out.println("Successfully booked " + nos + " seat(s)");
            return true;
        } else {
            System.out.println("Only " + booked + " seat(s) available. Booking failed.");
            return false;
        }
    }
}