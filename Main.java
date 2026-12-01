import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner input = new Scanner(new File("bottles.txt"));
        int total = 0;

        while (input.hasNextLine()) {
            Scanner line = new Scanner(input.nextLine());
            Bottle bottle = new Bottle(line.nextInt());

            while (line.hasNextDouble()) {
                bottle.updateAmount(line.nextInt());
            }

            total += bottle.getAmount();
            line.close();
        }

        input.close();
        System.out.println(total);
    }
}
