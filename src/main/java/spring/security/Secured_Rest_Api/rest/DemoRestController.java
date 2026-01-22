package spring.security.Secured_Rest_Api.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoRestController {

    @GetMapping("/admin/home")
    public String adminHome(){
        return "This is admin Home Page";
    }

    @GetMapping("/manager/home")
    public String managerHome(){
        return "This is Manager Home Page";
    }

    @GetMapping("/student/home")
    public String studentHome(){
        return "This is Student Home Page";
    }

    @GetMapping("/public/contact-us")
    public String getContactUsMsg(){
        return "Contact us at: +91 87222-875-76";
    }

    @GetMapping("/public/about")
    public String getAboutMsg(){
        return "Kashif IT is IT service provider";
    }
}
