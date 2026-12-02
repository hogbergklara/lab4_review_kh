import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Search {

    public static void main(String[] args)
    {
        if(args.length != 3) {
            throw new IllegalArgumentException(
                "Invalid count of arguments"
            );
        }
         
        String command = args[0];

        if(!command.strip().equals("search")) {
            System.out.println("Not a search request. " + command);
            return;
        }

        String pattern = args[1].strip();
        String file = args[2].strip();

        try (BufferedReader r = new BufferedReader(new FileReader(file))) {
            String line;
            while((line = r.readLine()) != null){
                if(line.contains(pattern)) {
                    System.out.println(line);
                }
            }

        } catch (IOException e) {
            System.out.println("Error reading file:" + e.getMessage());
        }
    }
    
}

