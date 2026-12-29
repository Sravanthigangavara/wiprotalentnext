package shop.auth;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import java.util.*;
import org.springframework.boot.*;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.*;
import org.springframework.web.server.ResponseStatusException;

@SpringBootApplication
public class App{
 public static void main(String[] a){SpringApplication.run(App.class,a);}

}

@Entity(name="users") class U{@Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;public String name;@Column(unique=true) public String email;@JsonProperty(access=JsonProperty.Access.WRITE_ONLY) public String pass;}
interface Rp extends JpaRepository<U,Long>{U findByEmail(String e);}
@RestController @RequestMapping("/api/auth") class C{
 final Rp r;final BCryptPasswordEncoder en=new BCryptPasswordEncoder();C(Rp r){this.r=r;}
 @PostMapping("/register") U reg(@RequestBody U u){if(u.email==null||u.pass==null||r.findByEmail(u.email)!=null)throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Invalid or existing email");u.id=null;u.pass=en.encode(u.pass);return r.save(u);}
 @PostMapping("/login") U log(@RequestBody U u){U x=r.findByEmail(u.email);if(x==null||u.pass==null||!en.matches(u.pass,x.pass))throw new ResponseStatusException(HttpStatus.UNAUTHORIZED,"Wrong credentials");return x;}
}
