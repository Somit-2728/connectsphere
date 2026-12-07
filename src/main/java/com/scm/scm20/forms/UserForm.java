package com.scm.scm20.forms;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class UserForm {

    @NotBlank(message = "Username is required")
    @Size(min =3 ,message= "Min 3 Characters is required")
    private String name;
    @Email(message = "Invalid Email adddress")
    @NotBlank(message = "Email is required")
    private String email;

    @NotBlank(message = "Password is required")
    @Size(min=6, message = "Min 6 characters required")
    private String password;
    @NotBlank(message = "About is required")
    private String about;
    @Size(min = 8 , max= 12, message = "Invalid phone number")
    private String phoneNumber;
}
