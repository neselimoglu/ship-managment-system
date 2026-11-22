package functions;

import classes.Cart;
import database.crud.CartCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CartFunctions {
    public CartFunctions() {}

    public int addCart(Cart obj) throws SQLException {
        return CartCRUD.addCart(obj);
    }

    public void deleteCart(int id) throws SQLException {
        CartCRUD.deleteCart(id);
    }

    public void unactivateCart(int id) throws SQLException {
        CartCRUD.unactivateCart(id);
    }

    public void activateCart(int id) throws SQLException {
        CartCRUD.activateCart(id);
    }

    public void updateCart(Cart obj) throws SQLException {
        CartCRUD.updateCart(obj);
    }

    public void updateCartStatus(int cartId, String status) throws SQLException {
        CartCRUD.updateCartStatus(cartId, status);
    }

    public Cart getCartById(int id) throws SQLException {
        return CartCRUD.getCartById(id);
    }

    public List<Cart> getAllCart() throws SQLException {
        return CartCRUD.getAllCart();
    }

    public List<Cart> getAllActiveCart() throws SQLException {
        return CartCRUD.getAllActiveCart();
    }

    public List<Cart> getAllInactiveCart() throws SQLException {
        return CartCRUD.getAllInactiveCart();
    }
    
    // TODO: Add specific business logic and prediction functions below
}
