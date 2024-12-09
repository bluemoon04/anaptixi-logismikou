import java.util.*;
import java.time.*;
public class Generalacount {
    private String username;
    private String password;
    private String Type;
    private int id;
    private LocalDateTime time;
    private boolean verified;
    private String mail;

    Generalacount(String username,String password,String Tyrpe,int id,String mail){
        this.username=username;
        this.password=password;
        this.Type=Type;
        this.id=id;
        this.mail=mail;
        this.verified=false;
        
    }

    public String getusername(){
        return username;
    }

    public void setusername(String userna){
        this.username=userna;

    }
    public String getmail(){
        return mail;
    }

    public void setmail(String userna){
        this.mail=userna;

    }

    public String getpassword(){
        return this.password;
    }

    public void setpassword(String pass){
        this.password=pass;
    }

    public Stirng getType(){
        return Type;
    }

    public Stirng getid(){
        return id;
    }

    public String tostring(){
        return "username:"+username + "\n"+"password:"+password+"\n"+"Type:"+Type+"\n"+"Id:"+id;
    }

    public void verifiedAccount(){
        this.verified=true;
    }
    
}
