import model.Apple;
import model.Food;
import model.Meat;
import model.constants.Colour;
import service.ShoppingCart;

public class Main {
    public static void main(String[] args){
        Food meat = new Meat(5, 100);
        Food redApple = new Apple(10, 50, Colour.RED);
        Food greenApple = new Apple(8, 60, Colour.GREEN);

        Food[] products = {meat, redApple, greenApple};

        ShoppingCart cart = new ShoppingCart(products);

        System.out.println("Общая сумма товаров без скидки:" + cart.sumWithoutDiscount());
        System.out.println("Общая сумма товаров со скидкой:" + cart.sumWithDiscount());
        System.out.println("Общая сумма вегетараинских продуктов без скидки:" + cart.sumVegetarianWithoutDiscount());
    }
}
