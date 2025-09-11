package com.arquitectura.bookshop.Infra.Adapters.Input.Rest.request;

import lombok.Data;

import java.util.HashMap;
import java.util.Map;

@Data
public class PatchUserRequest {
    private String name;
    private String email;
    private String status;

    public Map<String,Object> toMap(){
        Map<String,Object> m = new HashMap<>();
        if (name != null) m.put("name", name);
        if (email != null) m.put("email", email);
        if (status != null) m.put("status", status);
        return m;
    }
}
