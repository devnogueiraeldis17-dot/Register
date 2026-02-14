package view;

import java.util.Scanner;
import controller.RegisterController;

public class RegisterView {
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        RegisterController controller = new RegisterController();
        int rep = 1;
            do {
                controller.viewMenu();
                int op = scan.nextInt();
                scan.nextLine();
                controller.validation(op, scan);
            }while(rep != 0);

        scan.close();
    }
}
