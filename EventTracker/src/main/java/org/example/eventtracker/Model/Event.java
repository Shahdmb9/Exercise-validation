package org.example.eventtracker.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class Event {
    @NotNull(message = "id can not be null")
    @Size(min = 3,message = "id should be more then 2")
    private String id;
    @NotNull(message = " description can not be null")
    @Size(min = 16,message = "description should be more then 15")
    private String description;
    @NotNull(message = "capacity can not be null")
    @Min(value = 26,message = "capacity should be more then 25")
    private int capacity;
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Past
    private LocalDate startDate;
    @Future
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate endDate;
}
