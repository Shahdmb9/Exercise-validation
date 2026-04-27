package org.example.eventtracker.Controller;


import jakarta.validation.Valid;
import org.example.eventtracker.ApiResponse.ApiResponse;
import org.example.eventtracker.Model.Event;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/event")
public class EventController {

    ArrayList<Event> events=new ArrayList<>();

    @GetMapping("/get-all-events")
    public ResponseEntity<?> getAllEvents() {
        return ResponseEntity.status(200).body(events);
    }

    @PostMapping("/add-event")
    public ResponseEntity<?> addEvent(@RequestBody @Valid Event event, Errors errors) {

        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        for (Event e:events){
            if(e.getId().equals(event.getId())){
                return ResponseEntity.status(400).body(new ApiResponse("Event already exists"));
            }
        }
        events.add(event);
        return ResponseEntity.status(200).body(new ApiResponse("Event added successfully"));
    }

    @DeleteMapping("/delete-event/{id}")
    public ResponseEntity<?> deleteEvent(@PathVariable String id){
        for(Event e:events){
            if(e.getId().equals(id)){
                events.remove(e);
                return  ResponseEntity.status(200).body(new ApiResponse("Event with id "+id+" deleted successfully"));
            }
        }
        return  ResponseEntity.status(400).body(new ApiResponse("Event not found"));
    }


    @PutMapping("/update-event/{id}")
    public ResponseEntity<?> updateEvent(@PathVariable String id,@RequestBody @Valid Event event,Errors errors){
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        for (int i = 0; i < events.size(); i++) {
            if (events.get(i).getId().equals(id)) {
                events.set(i, event);
                return  ResponseEntity.status(200).body(new ApiResponse("Event updated successfully"));
            }

        }
        return  ResponseEntity.status(400).body(new ApiResponse("Event not found"));
    }

    @PutMapping("/update-capacity/{id}/{capacity}")
    public ResponseEntity<?> updateCapacity(@PathVariable String id,@PathVariable int capacity){
        if(capacity<=25)
            return ResponseEntity.status(400).body(new ApiResponse("Invalid capacity,capacity should be more than 25"));

        for (Event e:events) {
            if (e.getId().equals(id)) {
                int oldCapacity = e.getCapacity();
                e.setCapacity(capacity);
                return  ResponseEntity.status(200).body(new ApiResponse("Event capacity updated from "+oldCapacity+" To "+capacity+ " successfully"));
            }
        }
        return  ResponseEntity.status(400).body(new ApiResponse("Event not found"));
    }

    @GetMapping("/get-event-by-id/{id}")
    public ResponseEntity<?> getEventById(@PathVariable String id){

        for (Event e:events) {
            if (e.getId().equals(id)) {
                return ResponseEntity.status(200).body(e);
            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("Event not found"));
    }
}

