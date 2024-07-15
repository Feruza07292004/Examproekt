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
            scanner.nextLine();
            return getInt(msg);
        }
    }

    static double getDouble(String msg) {
        try {
            System.out.println(msg);
            return scanner.nextDouble();
        }catch (Exception e){
            scanner.nextLine();
            return getDouble(msg);
        }
    }
    static String getString(String msg) {
        System.out.println(msg);
        return strScanner.nextLine();
    }
}
