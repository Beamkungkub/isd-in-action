package tacos.web;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import java.util.Optional;
import java.math.BigDecimal;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import tacos.Ingredient;
import tacos.Ingredient.Type;
import tacos.data.IngredientRepository;

public class IngredientByIdConverterTest {

  private IngredientByIdConverter converter;

  @BeforeEach
  public void setup() {
    IngredientRepository ingredientRepo = mock(IngredientRepository.class);
    when(ingredientRepo.findById("AAAA"))
<<<<<<< HEAD
        .thenReturn(Optional.of(new Ingredient("AAAA", "TEST INGREDIENT", Type.CHEESE, new BigDecimal("1.00"))));
=======
        .thenReturn(Optional.of(new Ingredient("AAAA", "TEST INGREDIENT", Type.CHEESE, BigDecimal.valueOf(0.75))));
>>>>>>> a3a44c001c9401a2dcd2b041b1e0944a7139bdf9
    when(ingredientRepo.findById("ZZZZ"))
        .thenReturn(Optional.empty());
    
    this.converter = new IngredientByIdConverter(ingredientRepo);
  }
  
  @Test
  public void shouldReturnValueWhenPresent() {
    assertThat(converter.convert("AAAA"))
<<<<<<< HEAD
        .isEqualTo(new Ingredient("AAAA", "TEST INGREDIENT", Type.CHEESE, new BigDecimal("1.00")));
=======
        .isEqualTo(new Ingredient("AAAA", "TEST INGREDIENT", Type.CHEESE, BigDecimal.valueOf(0.75)));
>>>>>>> a3a44c001c9401a2dcd2b041b1e0944a7139bdf9
  }

  @Test
  public void shouldReturnNullWhenMissing() {
    assertThat(converter.convert("ZZZZ")).isNull();
  }

}
