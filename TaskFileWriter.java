import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Files;
import java.util.List;

public class TaskFileWriter{
    static void saveIntoJson(Path filePath, List<Task> Tasks){
        StringBuilder json = new StringBuilder("[\n");
        
        for(int i=0 ; i<Tasks.size() ; i++){
            Task t = Tasks.get(i);
        
            json.append(" {\n")
                .append(" \"id\": \"" ).append(t.id).append("\",\n")
                .append(" \"description\": \"").append(t.description).append("\",\n")
                .append(" \"status\": \"").append(t.status).append("\",\n")
                .append(" \"createdAt\": \"").append(t.createdAt).append("\",\n")
                // .append(" \"updatedAt\": \"").append(t.updatedAt).append("\",\n")
                // .append(" \"updatedAt\": \"").append(t.updatedAt == null ? "null" : "" + t.updatedAt + "\"").append("\n") // mistake
                // .append(" \"updatedAt\": \"").append(t.updatedAt == null ? "null" : t.updatedAt).append("\"\n")  // or
                .append(" \"updatedAt\": ").append(t.updatedAt == null ? "\"null\"" : "\"" + t.updatedAt + "\"").append("\n") // or
                .append(" }");
        
            //Adding a comma after everyline excep the last one
            if(i < Tasks.size() -1){
                json.append(",");
            }
            json.append("\n");
        }
        json.append("]");
        
        // Writing that string to tasks.json
        try{
            Files.writeString(filePath, json.toString());
            System.out.println("Saved to tasks.json!");
        }catch(IOException e){
            System.out.println(e);
        }
    }
}