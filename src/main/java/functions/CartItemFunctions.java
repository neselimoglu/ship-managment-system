package functions;

import classes.CartItem;
import database.crud.CartItemCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CartItemFunctions {
    public CartItemFunctions() {}

    public void addCartItem(CartItem obj) {
        try {
            CartItemCRUD.addCartItem(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deleteCartItem(int id) {
        try {
            CartItemCRUD.deleteCartItem(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void unactivateCartItem(int id) {
        try {
            CartItemCRUD.unactivateCartItem(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void activateCartItem(int id) {
        try {
            CartItemCRUD.activateCartItem(id);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void updateCartItem(CartItem obj) {
        try {
            CartItemCRUD.updateCartItem(obj);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public CartItem getCartItemById(int id) {
        try {
            return CartItemCRUD.getCartItemById(id);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<CartItem> getAllCartItem() {
        try {
            return CartItemCRUD.getAllCartItem();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<CartItem> getAllActiveCartItem() {
        try {
            return CartItemCRUD.getAllActiveCartItem();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public List<CartItem> getAllInactiveCartItem() {
        try {
            return CartItemCRUD.getAllInactiveCartItem();
        } catch (SQLException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
    
    // TODO: Add specific business logic and prediction functions below
}
