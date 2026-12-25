import java.time.LocalDateTime;

public class Task {
    int id;
    String description;
    String status;
    LocalDateTime createdAt = LocalDateTime.now();
    LocalDateTime updatedAt = createdAt;

    Task(int id, String description, String status, LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.description = description;
        this.status = status;
        this.createdAt = createdAt;
        // this.updatedAt = createdAt;
        this.updatedAt = updatedAt; // Maybe problem
    }

    // String display(){
    public String toString() { // java calls this automatically
        return "\tID : " + id + "\n\tDescription : " + description + "\n\tStatus : " + status + "\n";
    }
}