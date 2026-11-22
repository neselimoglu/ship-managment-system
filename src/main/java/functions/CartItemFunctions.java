package functions;

import classes.CartItem;
import database.crud.CartItemCRUD;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CartItemFunctions {
    public CartItemFunctions() {}

    public void addCartItem(CartItem obj) throws SQLException {
        CartItemCRUD.addCartItem(obj);
    }

    public void deleteCartItem(int id) throws SQLException {
        CartItemCRUD.deleteCartItem(id);
    }

    public void unactivateCartItem(int id) throws SQLException {
        CartItemCRUD.unactivateCartItem(id);
    }

    public void activateCartItem(int id) throws SQLException {
        CartItemCRUD.activateCartItem(id);
    }

    public void updateCartItem(CartItem obj) throws SQLException {
        CartItemCRUD.updateCartItem(obj);
    }

    public CartItem getCartItemById(int id) throws SQLException {
        return CartItemCRUD.getCartItemById(id);
    }

    public List<CartItem> getAllCartItem() throws SQLException {
        return CartItemCRUD.getAllCartItem();
    }

    public List<CartItem> getAllActiveCartItem() throws SQLException {
        return CartItemCRUD.getAllActiveCartItem();
    }

    public List<CartItem> getAllInactiveCartItem() throws SQLException {
        return CartItemCRUD.getAllInactiveCartItem();
    }
    
    // TODO: Add specific business logic and prediction functions below
}
