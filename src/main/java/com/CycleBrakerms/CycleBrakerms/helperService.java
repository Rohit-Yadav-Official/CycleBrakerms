package com.CycleBrakerms.CycleBrakerms;

public interface helperService {

  Long  getCompanyIdByUsername(String username);
    Long  getUserIdByUsername(String username);
    Long getIdByToken(String token);
    String getUsernameByToken(String token);


}
