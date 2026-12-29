package shop.order;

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

@Entity class Ord{@Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id;public Long uid;public String items,status;public double total;}
interface Rp extends JpaRepository<Ord,Long>{List<Ord> findByUid(Long u);}
@RestController @RequestMapping("/api/orders") class C{
 final Rp r;final RestClient h=RestClient.create();C(Rp r){this.r=r;}
 @GetMapping("/{u}") List<Ord> list(@PathVariable Long u){return r.findByUid(u);}
 @PostMapping("/{u}") Ord place(@PathVariable Long u,@RequestParam String m){
  Map[] c=h.get().uri("http://localhost:8083/api/cart/"+u).retrieve().body(Map[].class);
  if(c.length==0)throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Cart is empty");
  Ord o=new Ord();o.uid=u;o.items="";List<Map> done=new ArrayList<>();
  try{
   for(Map i:c){
    Map p=h.get().uri("http://localhost:8082/api/products/"+i.get("pid")).retrieve().body(Map.class);
    stock(i,"reserve");done.add(i);
    o.total+=((Number)p.get("price")).doubleValue()*((Number)i.get("qty")).intValue();
    o.items+=p.get("name")+" x"+i.get("qty")+"; ";
   }
   o.status="PENDING";r.save(o);
   h.post().uri("http://localhost:8085/api/payments?oid={o}&amt={a}&m={m}",o.id,o.total,m).retrieve().toBodilessEntity();
  }catch(RestClientException e){
   done.forEach(i->stock(i,"release"));
   if(o.id!=null){o.status="FAILED";r.save(o);}
   throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Order failed: check stock or payment");
  }
  h.post().uri("http://localhost:8087/api/delivery/"+o.id).retrieve().toBodilessEntity();
  h.delete().uri("http://localhost:8083/api/cart/user/"+u).retrieve().toBodilessEntity();
  o.status="CONFIRMED";return r.save(o);
 }
 void stock(Map i,String a){h.post().uri("http://localhost:8086/api/inventory/{p}/{a}?q={q}",i.get("pid"),a,i.get("qty")).retrieve().toBodilessEntity();}
}
