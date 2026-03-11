import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Date;

public class dateandtime {
    public static void main (String[] args){
        LocalDateTime date = LocalDateTime.of(2025,8,20,12,0,1);
        LocalDateTime date1=LocalDateTime.of(2025,5,31,12,0,1);

        if(date1.isBefore(date)){
            System.out.println(date1+" is earlier than "+date);
        }


//        LocalDateTime datetime = LocalDateTime.now();
//        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MM yyyy HH:mm:ss");
//        String newDateTime=datetime.format(formatter);
//        System.out.println(newDateTime);

    }
}
