Register API

@Entity
public class User {

    @Id
    @GeneratedValue
    Private Long id;

    Private String username;
    Private string password;


}

POST /login – Authenticate user and generate JWT token

public class JwtUtil {
    @PostMapping("/login")
    public String login(){
      return "JWT Token Generated";
    }
}

Encrypt passwords using BCrypt

@Bean
public passwordEncoder passwordEncoder(){
    return new BCryptPasswordEncoder();
}

 Implement role-based access control (ADMIN, USER)

 @PreAuthorize("hasRole('ADMIN')")
 @PostMapping("/products")
 public Product create(){
     return "created";
 }


Product Management Module
@RestController
@Requestmapping("/products")
public class productController {

    @PostMapping
    public String create(){
        return  "product created ";
    }

     @GetMapping
    public String list(){
        return  "product list";
    }

    @PutMapping("/{id}")
    public String update(@PathVarible int id){
        return "product update " + id;
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVarible int id){
         return "product delete " + id;
    }

}

public class ProductDTO {
    public String name;
    public double price;

}


class ResourceNotFoundException extends Runtimeexception{
    ResourceNotFoundException(String message){
        super(message);
    }
}


class InvalidRequestexception extends Runtimeexception{
    InvalidRequestexception(String message){
        super(message);
    }
}
  

@RestControllerAdvice
public class GlobalHandler {

    @ExceptionHandler(Exception.class)
    public String handle(){
        return "error occured";

    }
}



@Entity
@Tablename("users")
class User{
    @Id
    @GeneratedValue
    Long id;
    String username;
    String password;
    @ManyToOne
    Role role

}

@Entity
class Role{
    @Id
    @GeneratedValue
    Long id;
    String name;
    @OneToMany(mappedBy = "role")
  List<User> users;

}
@Entity
class Products{
    @Id
    @GeneratedValue
    Long id;
    String username;
    double price;

    @ManyToOne
    User createdBy;


}

Package Structure

controller
service
repository
entity


@Entity
class Products{
    @Id
    @GeneratedValue
    int id;
    String name;

}
//Repository
interface ProductRepo extends jpaRepository<Product,Long>
{

}


//Service
@service
public class  ProductService{
    
    @AutoWired
    ProductRepo repo;

    public Product save(Product prd){
        return repo.save(prd);

    }

}

//RestController

@RestController
@Requestmapping("/products")
public class productController {

    @PostMapping
    public String create(){
        return  "product created ";
    }

     @GetMapping
    public String list(){
        return  "product list";
    }

   

}


// Expected Deliverables

project
 1)controller
 2)service
 3)repository
 4)entity
 5)exception
 6)config


 //PostMan API

 POST/auth/register
 Body:
 {
    "username" : "test",
    "password" : "123"
 }


 //Login API

 POST/auth/login


 //Product API

 GET/products
 POST/products
 PUT/product/{id}
 DELETE/product/{id}


@RestController
class AuthController {

    @PostMapping("/login")
    public String login(){
      retrun "token number";
    }
    
}

@RestController
class TestController {
    
    @GetMapping("/secure")
    public string secure(@RequestHeader("Authrization") String token){
        if(!token.equals("Bearer token")){
            throw new RuntimeException("unautharized");

        }
        retrun "access success"
    }

}