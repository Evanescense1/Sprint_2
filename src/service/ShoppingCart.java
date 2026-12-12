package service;

import model.Food;


public class ShoppingCart {

    private Food[] food;


    public ShoppingCart(Food[] food) {
        this.food = food;
    }

    public double sumWithoutDiscount(){
        double sum = 0;

        for (int i = 0; i < food.length; i++){
            sum = sum + food[i].getAmount() * food[i].getPrice();
        }
        return sum;
    }

    public double sumWithDiscount(){
        double sum = 0;

        for (int i = 0; i < food.length; i++){
            sum = sum + (food[i].getAmount() * food[i].getPrice() * (100 - food[i].getDiscount()) / 100);
        }
        return sum;

    }

    public double sumVegetarianWithoutDiscount(){
        double sum = 0;

        for (int i = 0; i < food.length; i++){
            if (food[i].isVegetarian()){
                sum = sum + food[i].getAmount() * food[i].getPrice();
            }
        }
        return sum;
    }
}
