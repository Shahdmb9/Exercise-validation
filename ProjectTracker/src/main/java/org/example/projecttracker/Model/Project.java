package org.example.projecttracker.Model;


import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NonNull;
import org.springframework.validation.annotation.Validated;

@Data
@AllArgsConstructor

public class Project {
    @NotNull(message = "id can not be null")
    @Size(min = 3,message = "id most be more than 3 letters")
    private String id;
    @NotNull(message = "title can not be null")
    @Size(min = 9,message = "title most be more than 8 letters")
    private String title;
    @NotNull(message = "description can not be null")
    @Size(min = 16,message = "description most be more than 15 letters")
    private String description;
    @NotNull(message = "status can not be null")
    @Pattern(regexp = "(?i)^(Not Started|In Progress|Completed)$",
            message = "Must be 'Not Started', 'In Progress', or 'Completed'")
    private String status;
    @NotNull(message = "company name can not be null")
    @Size(min = 7,message = "companyName most be more than 6 letters")
    private String companyName;

}
