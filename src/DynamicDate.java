
import java.time.format.DateTimeFormatter;
import java.time.LocalDateTime;
public class DynamicDate {
    public static void main(String args[]){
        //date = "2023-09-15";
        String date = "today minus 2";
        System.out.println("new date is: " + solution(date));
    }

    public static String solution(String date){
        if(date.contains("today")){
            String[] sections = date.split(" ");
            DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy-MM-dd");
            LocalDateTime now = LocalDateTime.now();
            switch (sections[1].toUpperCase()){
                case "PLUS":
                    date = dtf.format(now.plusDays(Integer.parseInt(sections[2])));
                    break;
                case "MINUS":
                    date = dtf.format(now.minusDays(Integer.parseInt(sections[2])));
                    break;
                default:
                    System.out.println("Invalid data");

            }
        }
        return date;
    }
}
