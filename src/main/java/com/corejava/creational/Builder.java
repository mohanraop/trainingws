package com.corejava.creational;

/** Builder pattern: an immutable object assembled step by step through a fluent builder. */
public class Builder {

    public static void main(String[] args) {
        Pizza pizza = new Pizza.PizzaBuilder("large").cheese(true).topping("mushroom").build();
        System.out.println(pizza);
    }
}

final class Pizza {
    private final String size;
    private final boolean cheese;
    private final String topping;

    private Pizza(PizzaBuilder builder) {
        this.size = builder.size;
        this.cheese = builder.cheese;
        this.topping = builder.topping;
    }

    @Override
    public String toString() {
        return "Pizza[size=" + size + ", cheese=" + cheese + ", topping=" + topping + "]";
    }

    static final class PizzaBuilder {
        private final String size;
        private boolean cheese;
        private String topping = "none";

        PizzaBuilder(String size) {
            if (size == null || size.isBlank()) {
                throw new IllegalArgumentException("size is required");
            }
            this.size = size;
        }

        PizzaBuilder cheese(boolean cheese) {
            this.cheese = cheese;
            return this;
        }

        PizzaBuilder topping(String topping) {
            this.topping = topping;
            return this;
        }

        Pizza build() {
            return new Pizza(this);
        }
    }
}
