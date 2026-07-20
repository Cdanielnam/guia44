/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sv.org.arrupe.www.managedbeans;

/**
 *
 * @author ce449
 */
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;

@Named
@RequestScoped
public class Login {
    
    private String username;
    private String password;
    private String message;
    
    private final String STATIC_USERNAME = "Cisar";
    private final String STATIC_PASSWORD = "ELPEPE";
    
    public String getUsername(){
        return username;
    }
    
    public void setUsername(String username){
        this.username = username;
        
    }
    
    public String getPassword(){
        return password;
        
    }
    
    public void setPassword(String password){
        this.password = password;
    }
    
    public String getMessage(){
        return message;
    }
    
    public void setMessage(String message){
        this.message = message;
        
    }
    
    public String login(){
        if(STATIC_USERNAME.equals(username) && STATIC_PASSWORD.equals(password)){
            message = "Login successful!";
            return "home";
        }else{
            message = "Invalid username or password!";
            return null;
        }
    }    
    
    
}
