package com.amanda.WS_Uppgifter_l5.controller;
import com.amanda.WS_Uppgifter_l5.model.CustomUser;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@RestController
@RequestMapping("/v1/user")
public class UserController {

    List<CustomUser> userList = new ArrayList<>(
            List.of(
                    new CustomUser(1, "Lisa", "123", true),
                    new CustomUser(2, "Cedrik", "321", false),
                    new CustomUser(3, "Amanda", "456", true),
                    new CustomUser(4, "Lola", "654", true),
                    new CustomUser(5, "Kevin", "101", true)
            )
    );

    @DeleteMapping("/{username}")
    public ResponseEntity<String> deleteUser(@PathVariable("username") String username) {
        for (int i = 0; i < userList.size(); i++) {
            if (Objects.equals(userList.get(i).username(), username)) {
                userList.remove(i);
                return ResponseEntity.ok().build();
            }
        }
        return ResponseEntity.status(404).build();
    }
}
