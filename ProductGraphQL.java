
package com.example.graphqlcatalogjava.graphql;
import com.example.graphqlcatalogjava.model.Product; import com.example.graphqlcatalogjava.repo.ProductRepo;
import org.springframework.graphql.data.method.annotation.*; import org.springframework.stereotype.Controller;
import java.math.BigDecimal; import java.util.List;
@Controller
public class ProductGraphQL {
  private final ProductRepo repo; public ProductGraphQL(ProductRepo repo){ this.repo = repo; }
  @QueryMapping public List<Product> products(){ return repo.findAll(); }
  @QueryMapping public List<Product> productsByCategory(@Argument String category){ return repo.findByCategory(category); }
  @MutationMapping public Product addProduct(@Argument String name, @Argument String category, @Argument BigDecimal price){
    Product p = Product.builder().name(name).category(category).price(price).build(); return repo.save(p);
  }
}
