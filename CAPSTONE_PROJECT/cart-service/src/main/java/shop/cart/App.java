package shop.cart;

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

@Entity class It{@Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;public Long uid,pid;public int qty;public boolean wish;}
interface Rp extends JpaRepository<It,Long>{List<It> findByUidAndWish(Long u,boolean w);}
@RestController @RequestMapping("/api") class C{
 final Rp r;C(Rp r){this.r=r;}
 @GetMapping("/cart/{u}") List<It> cart(@PathVariable Long u){return r.findByUidAndWish(u,false);}
 @GetMapping("/wishlist/{u}") List<It> wish(@PathVariable Long u){return r.findByUidAndWish(u,true);}
 @PostMapping("/cart") It add(@RequestBody It x){if(!x.wish&&x.qty<1)throw new ResponseStatusException(HttpStatus.BAD_REQUEST);It o=r.findByUidAndWish(x.uid,x.wish).stream().filter(i->i.pid.equals(x.pid)).findFirst().orElse(null);if(o==null){x.id=null;return r.save(x);}if(!x.wish)o.qty+=x.qty;return r.save(o);}
 @DeleteMapping("/cart/{id}") void del(@PathVariable Long id){r.deleteById(id);}
 @DeleteMapping("/cart/user/{u}") void clear(@PathVariable Long u){r.deleteAll(cart(u));}
}
