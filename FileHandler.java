import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.List;

public class FileHandler{    
    static void readFileMethod(Path filePath, List<Task> Tasks) {

            if(Files.notExists(filePath)){
                return;
        }

        try{
            String content = Files.readString(filePath);
            String[] blocks = content.split("\\}");
            for(String b : blocks){
                if(!b.contains("\"id\"")){
                    continue;
                }

                String idStr = getJsonValue(b,"id");
                if(idStr.isEmpty()){
                    continue;
                }
                int id = Integer.parseInt(idStr);
                String desc = getJsonValue(b, "description");
                String status = getJsonValue(b, "status");
                String createdStr = getJsonValue(b, "createdAt");
                String updatedStr = getJsonValue(b, "updatedAt");
                LocalDateTime createdAt = LocalDateTime.parse(createdStr);
                LocalDateTime updatedAt = updatedStr.equals("null") || updatedStr.isEmpty() ? null : LocalDateTime.parse(updatedStr);
                Tasks.add(new Task (id, desc, status, createdAt, updatedAt));
            }
        }
        catch(IOException e){
            System.out.println("Error loading file : " + e);
        }
    }   
    
    public static String getJsonValue(String block, String key) {
        int keyIndex = block.indexOf("\"" + key + "\":");
        if (keyIndex == -1) return ""; // -1 == Did not find

        int start = block.indexOf(":", keyIndex) + 1; // Find the colon and skip it
        int end = block.indexOf(",", start); // 2 parameters = 1 - look for a pattern 2 - begin from here
        if (end == -1) end = block.length(); // handles the last item with no comma

        return block.substring(start, end).trim().replace("\"", "");
    }
}