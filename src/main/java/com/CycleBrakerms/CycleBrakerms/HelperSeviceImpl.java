package com.CycleBrakerms.CycleBrakerms;

import com.CycleBrakerms.CycleBrakerms.Clients.CompanyClient;
import com.CycleBrakerms.CycleBrakerms.Clients.UserClient;
import com.CycleBrakerms.CycleBrakerms.util.JWTutil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class HelperSeviceImpl implements helperService {

    @Autowired
    JWTutil jwtutil;
    CompanyClient companyClient;
    UserClient userClient;
    public HelperSeviceImpl(CompanyClient companyClient, UserClient userClient) {
        this.companyClient = companyClient;
        this.userClient = userClient;
    }
    @Override
        public Long getCompanyIdByUsername(String username) {
      return  companyClient.getCompanyId(username);
    }
    @Override
    public Long getUserIdByUsername(String username) {
        return userClient.getUserId(username);
    }
    @Override
    public Long getIdByToken(String token) {
       String username=  jwtutil.extractUserName(token);
       if(jwtutil.extractRole(token).equals("ROLE_COMPANY")){
           return companyClient.getCompanyId(username);
       }
       else if(jwtutil.extractRole(token).equals("ROLE_USER")){
           return userClient.getUserId(username);
       }
       return null;
    }

    public String getUsernameByToken(String token) {
        String username=  jwtutil.extractUserName(token);
         return  username;

        }





}
