import java.nio.file.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class task_cli {

    static Path filePath = Path.of("tasks.json");

    public static void task_cli(String[] args) {

        List<Task> Tasks = new ArrayList<>();

        FileReader.readFileMethod(filePath, Tasks);

        String cmd = args[0];

        switch (cmd) {
            case "add":

                if (args.length < 2) {
                    // System.out.println("Not enough arguments, pass 2");
                    System.out.println("Usage : java task_cli `add` `description` ");
                    System.exit(1);
                }

                Task add = new Task(Tasks.size() + 1, args[1], "to-do", LocalDateTime.now(), null);
                Tasks.add(add);

                System.out.println(add + "\nTask added successfully, ID : " + Tasks.size() + ", " + args[1]);
                TaskFileWriter.saveIntoJson(filePath, Tasks);  // Save into file
                
                break;

            case "update":

                if (args.length < 3) {
                    // System.out.println("Pass 3 arguments !");
                    System.out.println("Usage : java task_cli `update` `ID` `description` ");
                    System.exit(1);
                }

                int ID = Integer.parseInt(args[1]);
                boolean found = false;

                for (Task T : Tasks) {
                    if (ID == T.id) {
                        found = true;
                        T.description = args[2];
                        T.updatedAt = LocalDateTime.now();
                    }
                }

                if (!found)
                    System.out.println("Did not find the ID, try again!");
                else{
                    TaskFileWriter.saveIntoJson(filePath, Tasks);  // Save into file
                    System.out.println("List Updated!");
                }

                break;

                case "delete":
                
                if (args.length < 2) {
                    // System.out.println("Not enough arguments, pass 2");
                    System.out.println("Usage : java task_cli `delete` `ID` ");
                    System.exit(1);
                }

                ID = Integer.parseInt(args[1]);

                found = false;
                System.out.println(Tasks);

                for (Task t : Tasks) { // Do not make changes in the loop as the list might crash
                    if (ID == t.id) {
                        found = true;
                    }
                }

                if (!found)
                    System.out.println("Did not find the ID, try again!");
                else {
                    Tasks.removeIf(t -> t.id == ID); // New change, Used Lambda
                    // Tasks.remove(ID); // Wrong
                    TaskFileWriter.saveIntoJson(filePath, Tasks);  // Save into file
                    System.out.println("Deleted Successfully.");
                }

                break;

            case "mark-in-progress":

            if (args.length < 2) {
                System.out.println("Usage : java task_cli `mark-in-progress` `ID` ");
                // System.out.println("Not enough arguments, pass 2");
                System.exit(1);
                }

                ID = Integer.parseInt(args[1]);
                found = false;

                for (Task t : Tasks) {
                    if (t.id == ID) {
                        t.status = "in-progress";
                        found = true;
                    }
                }

                if (!found) {
                    System.out.println("Wrong ID, try again.");
                } else {
                    TaskFileWriter.saveIntoJson(filePath, Tasks);  // Save into file
                    System.out.println("Status Updated.");
                }
                
                break;

            case "mark-done":
            
            if (args.length < 2) {
                // System.out.println("Not enough arguments, pass 2");
                System.out.println("Usage : java task_cli `mark-done` `ID` ");
                System.exit(1);
            }
            
                ID = Integer.parseInt(args[1]);
                found = false;
                
                for (Task t : Tasks) {
                    if (t.id == ID) {
                        t.status = "done";
                        found = true;
                    }
                }

                if (!found) {
                    System.out.println("Wrong ID, try again.");
                } else {
                    TaskFileWriter.saveIntoJson(filePath, Tasks);  // Save into file
                    System.out.println("Status Updated.");
                }

                break;

            case "list": // only prints no saving

            if (args.length == 1) {
                for (Task t : Tasks) {
                    System.out.println(t);
                }
                } else {

                    // if(args[1] == "done"){ // Compares the addresses not the values
                    if (args[1].equals("done")) {
                        
                        for (Task t : Tasks) {
                            if (t.status.equals("done")) {
                                System.out.println(t);
                            }
                        }
                    } else if (args[1].equals("to-do")) {
                        
                        for (Task t : Tasks) {
                            if (t.status.equals("to-do")) {
                                System.out.println(t);
                            }
                        }
                    } else if (args[1].equals("in-progress")) {

                        for (Task t : Tasks) {
                            if (t.status.equals("in-progress")) {
                                System.out.println(t);
                            }
                        }
                    }
                }

                break;
                
                case "help":
                    System.out.println("""
                            Task Tracker CLI - Usage Guide
                            ------------------------------
                            Commands:
                              add "<description>"          Add a new task
                              update <ID> "<description>"  Update an existing task's description
                              delete <ID>                  Delete a task by its ID
                              mark-in-progress <ID>        Mark a task as in-progress
                              mark-done <ID>               Mark a task as done
                              list [status]                List all tasks, or filter by status
                                                           (statuses: to-do, in-progress, done)
                              help                         Show this help menu

                            Examples:
                              java task_cli add "Buy groceries"
                              java task_cli update 1 "Buy groceries and cook dinner"
                              java task_cli mark-in-progress 1
                              java task_cli mark-done 1
                              java task_cli list done
                              java task_cli delete 1
                            """);
                    break;
                
                default:
                    System.out.println("Usage : java task_cli `help`  ");
                    break;

        }

    }
}