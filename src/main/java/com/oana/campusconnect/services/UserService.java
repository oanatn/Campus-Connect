package com.oana.campusconnect.services;

import com.oana.campusconnect.exceptions.InvalidCredentialsException;
import com.oana.campusconnect.exceptions.NotFoundException;
import com.oana.campusconnect.exceptions.UsernameAlreadyExistsException;
import com.oana.campusconnect.models.User;
import com.oana.campusconnect.repositories.UserRepository;
import org.springframework.stereotype.Service;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.LocalDateTime;

@Service
public class UserService {
     private final UserRepository rep;

     public UserService(UserRepository r) {
         this.rep=r;
     }

     private String hash(String password) {
         try {
             MessageDigest md = MessageDigest.getInstance("SHA-256");
             byte[] hashBytes = md.digest(password.getBytes());
             StringBuilder sb = new StringBuilder();
             for (byte b : hashBytes) {
                 sb.append(String.format("%02x", b));
             }
             return sb.toString();
         } catch (NoSuchAlgorithmException e) {
             throw new RuntimeException("SHA-256 not supported", e);
         }
     }

     public User register(String username, String email, String password, String studyProgram) throws UsernameAlreadyExistsException {
         if (rep.findByUsername(username).isPresent())
             throw new UsernameAlreadyExistsException(username);
         //checking for inputs to not be empty
         if (username.isBlank())
             throw new IllegalArgumentException("Username cannot be empty");
         if (email.isBlank())
             throw new IllegalArgumentException("Email cannot be empty");
         if (password.isBlank())
             throw new IllegalArgumentException("Password cannot be empty.");
         if (studyProgram.isBlank())
             throw new IllegalArgumentException("The study program must be provided.");
         //checking the password
         boolean hasDigit=password.chars().anyMatch(Character::isDigit);
         boolean hasCap=password.chars().anyMatch(Character::isUpperCase);
         if (!(hasCap && hasDigit && password.length()>=8))
             throw new IllegalArgumentException("Password must be at least 8 characters long, and it must contain at least one uppercase letter and one digit");
String hashedPass=hash(password);
         //checking email
         if (!email.contains("@") || !email.contains("."))
             throw new IllegalArgumentException("Invalid email format.");
         User u=new User(0, username, email, hashedPass, studyProgram, LocalDateTime.now(), 0);
         this.rep.save(u);
         return u;
     }

    public User login(String username, String password) throws InvalidCredentialsException {
        User u=rep.findByUsername(username).orElseThrow(InvalidCredentialsException::new);
        if (!u.getPassword().equals(password))
            throw new InvalidCredentialsException();
        return u;
    }


public String getUsername(long id) throws NotFoundException {
         User u=rep.findById(id).orElseThrow(NotFoundException::new);
         return u.getUsername();
}

public String getStudyProgram(long id) throws NotFoundException {
         User u=rep.findById(id).orElseThrow(NotFoundException::new);
         return u.getStudyProgram();
}

public User getById(long id) throws NotFoundException {
         return rep.findById(id).orElseThrow(NotFoundException::new);
}

public User getByUsername(String username) throws NotFoundException {
         return rep.findByUsername(username).orElseThrow(NotFoundException::new);
}

public void delete (long id, boolean isadmin) {
         if (!isadmin)
             throw new RuntimeException("Error: you cannot delete users.");
         rep.delete(id);
    }

}

