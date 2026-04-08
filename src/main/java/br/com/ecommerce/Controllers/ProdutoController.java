package br.com.ecommerce.Controllers;


import br.com.ecommerce.Models.Produto;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Controller
//@RestController("/")
public class ProdutoController {
    List<Produto> produtos = List.of(
            new Produto(1L,"Headfone Sony", 200.00, "headfone sony, usado poucas vezes", "https://cdn.gearnews.com/wp-content/uploads/2023/04/sony-mdr-mv1-01-1024x565.jpg"),
            new Produto(2L,"Controle PS4", 110.00, "controle PS4, usado poucas vezes", "https://tse1.mm.bing.net/th/id/OIP.uG7Ylvn_XC8ZLcNr8kKAyQHaE6?w=640&h=424&rs=1&pid=ImgDetMain&o=7&rm=3"),
            new Produto(3L,"Macbook Air M1", 3200.00, "256gb | 8 Ram", "https://st4.depositphotos.com/13349494/25311/i/450/depositphotos_253118878-stock-photo-laptop-blank-screen-dark-textured.jpg"),
            new Produto(4L,"Apple Homepad", 479.00, "Seminovo", "https://tse1.mm.bing.net/th/id/OIP.kANPbVsWciAkrw8m5vL9BgHaEK?rs=1&pid=ImgDetMain&o=7&rm=3"),
            new Produto(5L,"Canon DSLR", 100.200, "Exelente para fotografias", "https://tse2.mm.bing.net/th/id/OIP.RrTMzh-nmvIHhlzrLhJPjQHaE8?rs=1&pid=ImgDetMain&o=7&rm=3"),
            new Produto(6L,"Ipad 10th", 2000.00, "Seminovo, usado poucas vezes", "https://unblast.com/wp-content/uploads/2020/05/Tablet-with-Keyboard-Mockup-2-768x518.jpg")
    );

    @GetMapping("/")
    public String getProdutos(Model model) {
        model.addAttribute("produtos", produtos);
        return "myProducts";
    }

}
