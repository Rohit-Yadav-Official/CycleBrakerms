package com.CycleBrakerms.CycleBrakerms.Clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name ="FETCHUSER")
public interface UserClient {

    @GetMapping("/api/user/getId")
    Long getUserId(@RequestParam("username") String username);
}
