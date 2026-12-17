package com.example.spring3.Controller;

import com.example.spring3.ApiResponse.ApiResponse;
import com.example.spring3.Model.Task;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/task")
public class tasksController {
    ArrayList<Task>taskArrayList=new ArrayList<>();

//    Display all tasks .
    @GetMapping("/gettask")
    public ArrayList<Task> getTask(){

        return taskArrayList ;
    }
//    Create a new task (title, description, status)
    @PostMapping("/add")
    public ApiResponse addTask(@RequestBody Task task){
        taskArrayList.add(task);
        return new ApiResponse("Task is added ");
    }
    @PutMapping("/update/{index}")
    public ApiResponse updateTask(@PathVariable int index,@RequestBody Task task){
        taskArrayList.set(index, task);
        return new ApiResponse("Task is updated");
    }
//    Delete a task
    @DeleteMapping("/delete/{index}")
    public ApiResponse deleteTask(@PathVariable int index){
        taskArrayList.remove(index);
return new ApiResponse("Task deleted");
    }
    @PutMapping("/change-task/{status}/{index}")
    public ArrayList<Task>changeTask(@PathVariable int index, @PathVariable boolean status){
for (Task task1:taskArrayList){
    if(taskArrayList.get(index)== task1){
        task1.setStatus(status);

    }
}
return taskArrayList;

    }
    //if title  not unique
@GetMapping("/search-arraylist/{title}")
    public ArrayList<Task> searchArraylist(@PathVariable String title){

    ArrayList<Task>searchArraylist=new ArrayList<>();
        for(int i=0;i<taskArrayList.size();i++){
            if(taskArrayList.get(i).getTitle().equals(title)) {
                searchArraylist.add(taskArrayList.get(i));

            }
        }
    return searchArraylist;
}
//if title unique
    @GetMapping("/search/{title}")
public Task search(@PathVariable String title){
        for(Task task:taskArrayList){
            if(task.getTitle().equals(title)){
                return task;
            }
        }
        return null;
}

}
