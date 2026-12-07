package com.scm.scm20.controller;

import com.scm.scm20.entities.User;
import com.scm.scm20.forms.UserForm;
import com.scm.scm20.helpers.Message;
import com.scm.scm20.helpers.MessageType;
import com.scm.scm20.services.UserService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class PageController {
    @Autowired
    private UserService userService;

    @GetMapping("/")
    public String index(){
        return "redirect:/home";
    }

    @GetMapping({ "/home"})
    public String home(Model model) {
        System.out.println("Home Page Handler");
        model.addAttribute("name", "Modern Technologies");
        model.addAttribute("youtubeChannel", "Learn with Somit");
        model.addAttribute("githubRepo", "https://github.com/Samruddhik28/");
        return "home";
    }

    @RequestMapping("/about")
    public String aboutPage(Model model) {
        model.addAttribute("islogin", true);
        System.out.println("About Page Loading");
        return "about";
    }

    @RequestMapping("/services")
    public String servicesPage() {
        System.out.println("Services Page loading");
        return "services";
    }

    @GetMapping("/contact")
    public String contact1() {
        return "contact";
    }


    //this is showing login page
    @GetMapping("/login")
    public String login() {
        return new String("login");
    }

    //registration page
    // Handles BOTH /signup and /register so clicking the navbar button never gives a 404
    @GetMapping({"/signup", "/register"})
    public String register(Model model) {
        UserForm userForm = new UserForm();
        model.addAttribute("userForm", userForm);
        return "register";
    }

    // Processing registration form submission
    @RequestMapping(value = "/do-register", method = RequestMethod.POST)
    public String processRegister(@Valid @ModelAttribute UserForm userForm, BindingResult rBindingResult, HttpSession session) {
        System.out.println("Processing Registration");

        //fetch form data
        //userform
        System.out.println(userForm);
        //validate form data
        if(rBindingResult.hasErrors()) {
            return "register";
        }

        // TODO: VALIDATE userForm

        // save to database
        User user = new User();
        user.setName(userForm.getName());
        user.setEmail(userForm.getEmail());
        user.setPassword(userForm.getPassword());
        user.setAbout(userForm.getAbout());
        user.setPhoneNumber(userForm.getPhoneNumber());
        user.setProfilePic("http://googleusercontent.com/image_collection/image_retrieval/5780874301397342357");

        User savedUser = userService.saveUser(user);
        System.out.println("User saved");

        // Add success message
        Message message = Message.builder().content("Register Successfully!").type(MessageType.green).build();
        session.setAttribute("message", message);

        return "redirect:/register";
    }
}