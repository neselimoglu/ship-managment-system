
package back;

import classes.Region;
import functions.RegionFunctions;
import database.DataSeeder;
import gui.LoginScreen;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class master {

    public static void main(String[] args) {

        // Verileri ön yüklemek isterseniz alttakini açın;
        // DataSeeder.main(args);

        LoginScreen screen = new LoginScreen();

        screen.setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        screen.setLocationRelativeTo(null);
        screen.setVisible(true);
    }
}
