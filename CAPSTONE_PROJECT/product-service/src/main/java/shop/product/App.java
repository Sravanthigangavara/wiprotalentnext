package shop.product;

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
 @Bean CommandLineRunner seed(Pr r,Cr c){return a->{if(r.count()>0)return;for(String n:new String[]{"Electronics","Fashion"}){Cat x=new Cat();x.name=n;c.save(x);}String[][] d={{"Headphones","Electronics","1500"},{"Keyboard","Electronics","900"},{"T-Shirt","Fashion","500"},{"Shoes","Fashion","2000"}};for(String[] v:d){P p=new P();p.name=v[0];p.cat=v[1];p.price=Double.parseDouble(v[2]);r.save(p);}};}
}

@Entity class P{@Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;public String name,cat;public double price;}
@Entity class Cat{@Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;public String name;}
@Entity class Rv{@Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;public Long pid,uid;public int stars;public String msg;}
interface Pr extends JpaRepository<P,Long>{}
interface Cr extends JpaRepository<Cat,Long>{}
interface Rr extends JpaRepository<Rv,Long>{List<Rv> findByPid(Long p);}
@RestController @RequestMapping("/api") class C{
 final Pr p;final Cr c;final Rr v;C(Pr p,Cr c,Rr v){this.p=p;this.c=c;this.v=v;}
 @GetMapping("/products") List<P> all(@RequestParam(defaultValue="") String q,@RequestParam(defaultValue="") String cat,@RequestParam(defaultValue="1000000000") double max){return p.findAll().stream().filter(x->x.name.toLowerCase().contains(q.toLowerCase())&&(cat.isEmpty()||x.cat.equals(cat))&&x.price<=max).toList();}
 @GetMapping("/products/{id}") P one(@PathVariable Long id){return p.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND));}
 @PostMapping("/products") P add(@RequestBody P x){x.id=null;return p.save(x);}
 @PutMapping("/products/{id}") P up(@PathVariable Long id,@RequestBody P x){one(id);x.id=id;return p.save(x);}
 @DeleteMapping("/products/{id}") void del(@PathVariable Long id){p.deleteById(id);}
 @GetMapping("/categories") List<Cat> cats(){return c.findAll();}
 @PostMapping("/categories") Cat addc(@RequestBody Cat x){return c.save(x);}
 @GetMapping("/reviews/{pid}") List<Rv> revs(@PathVariable Long pid){return v.findByPid(pid);}
 @PostMapping("/reviews") Rv rev(@RequestBody Rv x){one(x.pid);if(x.stars<1||x.stars>5)throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Stars 1-5");x.id=null;return v.save(x);}
}
