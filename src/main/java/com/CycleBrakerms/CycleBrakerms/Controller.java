package com.CycleBrakerms.CycleBrakerms;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/helper")
public class Controller {


    private helperService helperService;
    public Controller(helperService helperService) {
        this.helperService = helperService;
    }
    @GetMapping("/get-companyId")
    public Long getCompanyIdByUsername(@RequestParam("companyusername") String username){
        return helperService.getCompanyIdByUsername(username);
    }
    @GetMapping("/get-userId")
    public Long getUserIdByUsername(@RequestParam ("userusername") String username){
        return helperService.getUserIdByUsername(username);
    }



    @GetMapping("/get-IdBytoken")
    public Long getIdByToken(@RequestParam ("token") String token){
        return helperService.getIdByToken(token);

    }
    @GetMapping("/get-username-from-token")
    public String getUsernameFromToken(@RequestParam ("token") String token){
        return helperService.getUsernameByToken(token);
    }









}
