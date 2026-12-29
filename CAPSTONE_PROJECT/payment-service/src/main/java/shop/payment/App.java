package shop.payment;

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

@Entity class Pay{@Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;public Long oid;public double amt;public String mode,status;}
interface Rp extends JpaRepository<Pay,Long>{}
@RestController @RequestMapping("/api/payments") class C{
 final Rp r;C(Rp r){this.r=r;}
 @GetMapping List<Pay> all(){return r.findAll();}
 @PostMapping Pay pay(@RequestParam Long oid,@RequestParam double amt,@RequestParam String m){if(!List.of("UPI","CARD","COD").contains(m))throw new ResponseStatusException(HttpStatus.PAYMENT_REQUIRED,"Payment failed");Pay p=new Pay();p.oid=oid;p.amt=amt;p.mode=m;p.status=m.equals("COD")?"DUE":"PAID";return r.save(p);}
}
