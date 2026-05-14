package com.hp.springboot_demo.bean;

public class CartTotal {
    private CartOne cartOne=new CartOne();
    private TB_shoppingcar shoppingcar=new TB_shoppingcar();

    public CartTotal() {
    }

    public CartTotal(CartOne cartOne, TB_shoppingcar shoppingcar) {
        this.cartOne = cartOne;
        this.shoppingcar = shoppingcar;
    }

    public CartOne getCartOne() {
        return cartOne;
    }

    public void setCartOne(CartOne cartOne) {
        this.cartOne = cartOne;
    }

    public TB_shoppingcar getShoppingcar() {
        return shoppingcar;
    }

    public void setShoppingcar(TB_shoppingcar shoppingcar) {
        this.shoppingcar = shoppingcar;
    }

    @Override
    public String toString() {
        return "CartTotal{" +
                "cartOne=" + cartOne +
                ", shoppingcar=" + shoppingcar +
                '}';
    }
}
