package shop.delivery;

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

@Entity class Dl{@Id public Long oid;public String stage;}
interface Rp extends JpaRepository<Dl,Long>{}
@RestController @RequestMapping("/api/delivery") class C{
 static final List<String> ST=List.of("PLACED","PACKED","SHIPPED","OUT_FOR_DELIVERY","DELIVERED");
 final Rp r;C(Rp r){this.r=r;}
 @GetMapping("/{o}") Dl get(@PathVariable Long o){return r.findById(o).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND));}
 @PostMapping("/{o}") Dl create(@PathVariable Long o){Dl d=new Dl();d.oid=o;d.stage=ST.get(0);return r.save(d);}
 @PostMapping("/{o}/next") Dl next(@PathVariable Long o){Dl d=get(o);d.stage=ST.get(Math.min(ST.indexOf(d.stage)+1,ST.size()-1));return r.save(d);}
}
