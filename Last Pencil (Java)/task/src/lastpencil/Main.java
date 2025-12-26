package lastpencil;

import java.util.Random;
import java.util.Scanner;

public class Main {
    public static Scanner scanner = new Scanner(System.in);
    public static String name;
    public static int num;


    public static void draw(int num) {
        for (int i = 0; i < num; i++) {
            System.out.print("|");
        }
        System.out.println();
    }

    public static boolean isNumeric(String str) {
        return str.matches("\\d+");
    }

    public static void pancilsInput() {
        System.out.println("How many pencils would you like to use:");
        boolean flag = true;

        while (flag) {
            String str = scanner.nextLine();
            if (!isNumeric(str)) {
                System.out.println("The number of pencils should be numeric");
                continue;
            }
            num = Integer.parseInt(str);
            if (num <= 0) {
                System.out.println("The number of pencils should be positive");
            } else {
                flag = false;
            }
        }
    }

    public static void playerInfo() {
        System.out.println(name + "'s turn!");
    }

    public static void changePlayer() {
        if (name.equals("John")) {
            name = "Jack";
        } else {
            name = "John";
        }
    }

    public static void nameInput() {
        System.out.println("Who will be the first (John, Jack):");
        name = scanner.nextLine().trim();

        while (!(name.equals("John") || name.equals("Jack"))) {
            System.out.println("Choose between 'John' and 'Jack'");
            name = scanner.nextLine().trim();
        }
    }

    public static void playerLogic() {
        int x;
        for (;;) {
            String str = scanner.nextLine().trim();
            if (str.isEmpty()) {
                continue;
            }
            if (!isNumeric(str)) {
                System.out.println("Possible values: '1', '2' or '3'");
                continue;
            }
            x = Integer.parseInt(str);
            if (x < 1 || x > 3) {
                System.out.println("Possible values: '1', '2' or '3'");
                continue;
            }

            if (x > num) {
                System.out.println("Too many pencils were taken");
                continue;
            }

            break;
        }

        num -= x;
    }

    public static void botLogic() {
        int x = 0;

        if (num == 1) {
            x = 1;
        } else if ((num - 1) % 4 == 0) {
            Random rand = new Random();
            x = rand.nextInt(3) + 1;
        } else if (num % 4 == 0) {
            x = 3;
        } else if ((num + 1) % 4 == 0) {
            x = 2;
        } else if ((num + 2) % 4 == 0) {
            x = 1;
        }

        System.out.println(x);

        num -= x;
    }

    public static boolean isWinner() {
        if (num == 0) {
            System.out.println(name + "won!");
            return true;
        }
        return false;
    }

    public static void main(String[] args) {
        pancilsInput();
        nameInput();
        draw(num);

        for(;;) {
            playerInfo();

            if (name.equals("John")) {
                playerLogic();
            } else if (name.equals("Jack")) {
                botLogic();
            }

            changePlayer();

            if (isWinner()) {
                break;
            }

            draw(num);
        }
    }
}