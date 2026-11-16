package functions;

import classes.Cart;
import database.crud.CartCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CartFunctions {
    public CartFunctions() {}

    public void addCart(Cart obj) {
        try {
            CartCRUD.addCart(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteCart(int id) {
        try {
            CartCRUD.deleteCart(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void unactivateCart(int id) {
        try {
            CartCRUD.unactivateCart(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void activateCart(int id) {
        try {
            CartCRUD.activateCart(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateCart(Cart obj) {
        try {
            CartCRUD.updateCart(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public Cart getCartById(int id) {
        try {
            return CartCRUD.getCartById(id);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<Cart> getAllCart() {
        try {
            return CartCRUD.getAllCart();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<Cart> getAllActiveCart() {
        try {
            return CartCRUD.getAllActiveCart();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<Cart> getAllInactiveCart() {
        try {
            return CartCRUD.getAllInactiveCart();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
    
    // TODO: Add specific business logic and prediction functions below
}
