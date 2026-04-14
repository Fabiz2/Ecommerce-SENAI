package br.com.ecommerce.controllers;


import br.com.ecommerce.models.Produto;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/")
public class ecommerceController {
    private List<Produto> produtos = List.of(
            new Produto(1L, "Headfone SONY", 200.00, "Headfone sony usado poucas vezes", "https://m.media-amazon.com/images/I/61ddahpESML._AC_SY300_SX300_QL70_ML2_.jpg"),
            new Produto(2L, "Controle PS5", 200.00, "Controle PS5 usado poucas vezes", "https://m.media-amazon.com/images/I/51PmeLGEkML._AC_SX342_SY445_QL70_ML2_.jpg"),
            new Produto(3L, "Macbook AIR M1", 320.00, "256gb | 8 Ram","https://http2.mlstatic.com/D_NQ_NP_2X_998070-MLA99367674280_112025-F.webp"),
            new Produto(4L, "Apple Homepad", 479.00, "Seminovo", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRWM1nXrz2TEFxwA_p6I4dmaR_9Dbz3AX9Jww&s"),
            new Produto(5L, "Canon DSLR", 10200.00, "Excelente para fotografias", "https://www.loja.canon.com.br/wcsstore/CDBCatalogAssetStore/01_EOS_T7_NOVAFOTO_thumb.jpg"),
            new Produto(5L, "Ipad 10th", 2000.00, "Seminovo, usado poucas vezes", "https://http2.mlstatic.com/D_NQ_NP_2X_967247-MLA96145680653_102025-F.webp")
    );

    @GetMapping
    public String getProdutos(Model model){
    model.addAttribute("produtos", produtos);
    return "paginaPrincipal";
    }


}
