import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;

public class writefile {
    public static void main(String[] args){
        String path ="C:\\Users\\subha\\OneDrive\\Desktop\\test.txt";
        String textcontent= """
                I like to play games 
                like red and redmution2
                gta5 and etc
                """;

        try(FileWriter writer = new FileWriter(path)){
        writer.write(textcontent);
        System.out.println("file has been written");
        }
        catch (FileNotFoundException e){
            System.out.println("Could not locate file loaction");
        }
        catch(IOException e){
        System.out.println("Could not write file");
        }

    }
}
