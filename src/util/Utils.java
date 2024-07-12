package util;

import java.util.Scanner;

public interface Utils {
    Scanner scanner = new Scanner(System.in);
    Scanner strScanner = new Scanner(System.in);

    static int getInt(String msg) {
        try {
            System.out.println(msg);
            return scanner.nextInt();
        }catch (Exception e){
            scanner.reset();
            return getInt(msg);
        }
    }
    static String getString(String msg) {
        System.out.println(msg);
        return strScanner.nextLine();
    }
}
