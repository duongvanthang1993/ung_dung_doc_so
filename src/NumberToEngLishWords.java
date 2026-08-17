import java.util.Scanner;

public class NumberToEngLishWords {

    public static String readDigit(int n) {
        switch (n) {

            case 0:
                return "zero";
            case 1:
                return "one";
            case 2:
                return "two";
            case 3:
                return "three";
            case 4:
                return "four";
            case 5:
                return "five";
            case 6:
                return "six";
            case 7:
                return "seven";
            case 8:
                return "eight";
            case 9:
                return "nine";

            default:
                return "";
        }
    }

    public static String readTeens(int n) {
        switch (n) {
            case 10:
                return " ten";
            case 11:
                return "eleven";
            case 12:
                return "twelve";
            case 13:
                return "thirtenn";
            case 14:
                return "fourteen";
            case 15:
                return "fifteen";
            case 16:
                return "sixteen";
            case 17:
                return "sevemteen";
            case 18:
                return "eightteen";
            case 19:
                return "nineteen";
            default:
                return "";
        }
    }

    public static String readTens(int tens) {
        switch (tens) {
            case 2:
                return "twenty";
            case 3:
                return "thirty";
            case 4:
                return "forty";
            case 5:
                return "fifty";
            case 6:
                return "sixty";
            case 7:
                return "seventy";
            case 8:
                return "eighty";
            case 9:
                return "ninety";
            default:
                return "";

        }
    }

    public static String covertNumberToWords(int number) {
        if (number < 0 || number > 999) {
            return "out of ability";

        }
        if (number < 10) {
            return readDigit(number);
        }
        if (number < 20) {
            return readTeens(number);

        }
        if (number < 100) {
            int tenDigit = number / 10;
            int onesDigit = number % 10;

            String result = readTens(tenDigit);
            if (onesDigit > 0) {
                result += " " + readDigit(onesDigit);

            }
            return result;

        }
        int hundredsDigit = number / 100;
        int remainder = number % 100;

        String result = readDigit(hundredsDigit) + " hundred";

        if (remainder > 0) {
            if (remainder < 10) {
                result += " and " + readDigit(remainder);
            } else if (remainder < 20) {
                result += " and " + readTeens(remainder);

            } else {
                int tensDigit = remainder / 10;
                int onesDigit = remainder % 10;

                result += readTens(tensDigit);
                if (onesDigit > 0) {
                    result += " " + readDigit(onesDigit);
                }

            }

        }
        return result;

    }

    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);
        System.out.println("nhap mot so nguyen khong am(toi da 3 chu so)");
        if (scanner.hasNextInt()) {
            int number = scanner.nextInt();
            String words = covertNumberToWords(number);
            System.out.println("ket qua" + words);
        } else {
            System.out.println("vui long nhap so  nguye");
        }
        scanner.close();

    }
}
