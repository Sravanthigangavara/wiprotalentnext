package shop.inventory;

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
 @Bean CommandLineRunner seed(Rp r){return a->{if(r.count()>0)return;for(long i=1;i<=4;i++){Inv x=new Inv();x.pid=i;x.qty=10;r.save(x);}};}
}

@Entity class Inv{@Id public Long pid;public int qty;}
interface Rp extends JpaRepository<Inv,Long>{}
@RestController @RequestMapping("/api/inventory") class C{
 final Rp r;C(Rp r){this.r=r;}
 @GetMapping List<Inv> all(){return r.findAll();}
 @PutMapping Inv set(@RequestBody Inv x){return r.save(x);}
 @PostMapping("/{p}/reserve") synchronized Inv reserve(@PathVariable Long p,@RequestParam int q){return move(p,-q);}
 @PostMapping("/{p}/release") synchronized Inv release(@PathVariable Long p,@RequestParam int q){return move(p,q);}
 Inv move(Long p,int d){Inv x=r.findById(p).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND));if(x.qty+d<0)throw new ResponseStatusException(HttpStatus.CONFLICT,"Out of stock");x.qty+=d;return r.save(x);}
}
