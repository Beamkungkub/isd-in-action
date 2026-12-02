package tacos.web;

import org.springframework.stereotype.Controller;
<<<<<<< HEAD
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.SessionAttributes;
import org.springframework.web.bind.annotation.ModelAttribute;

import tacos.TacoOrder;

=======
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;

import lombok.extern.slf4j.Slf4j;
import tacos.TacoOrder;

@Slf4j
>>>>>>> a3a44c001c9401a2dcd2b041b1e0944a7139bdf9
@Controller
@RequestMapping("/cart")
@SessionAttributes("tacoOrder")
public class CartController {

<<<<<<< HEAD
  @GetMapping
  public String showCart(Model model) {
    return "cart";
  }

  @PostMapping("/remove/{index}")
  public String removeTaco(@PathVariable("index") int index,
                           @ModelAttribute TacoOrder tacoOrder) {
    if (index >= 0 && index < tacoOrder.getTacos().size()) {
      tacoOrder.getTacos().remove(index);
    }
=======
  @ModelAttribute(name = "tacoOrder")
  public TacoOrder order() {
    return new TacoOrder();
  }

  @GetMapping
  public String showCart(@ModelAttribute("tacoOrder") TacoOrder tacoOrder) {
    log.info("Viewing cart with {} tacos", tacoOrder.getTacos().size());
    return "cart";
  }

  @PostMapping("/remove")
  public String removeTaco(
      @RequestParam("index") int index,
      @ModelAttribute("tacoOrder") TacoOrder tacoOrder) {
    tacoOrder.removeTaco(index);
    log.info("Removed taco at index {}. Remaining: {}", index, tacoOrder.getTacos().size());
>>>>>>> a3a44c001c9401a2dcd2b041b1e0944a7139bdf9
    return "redirect:/cart";
  }
}