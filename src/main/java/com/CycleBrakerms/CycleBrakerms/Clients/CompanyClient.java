package com.CycleBrakerms.CycleBrakerms.Clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@FeignClient(name ="COMPANYMS")
public interface CompanyClient {



        @GetMapping("/company/companyId")
        Long getCompanyId(@RequestParam("username") String username);

}
