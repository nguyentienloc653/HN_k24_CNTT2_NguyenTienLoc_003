import java.util.Scanner;

public class Cau1 {
    public static String chuanHoaChuoi(String s) {
        s = s.trim();

        String result = "";
        boolean vietHoa = true;

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (c == ' ') {
                vietHoa = true;
            } else {
                if (vietHoa) {
                    result += Character.toUpperCase(c);
                    vietHoa = false;
                } else {
                    result += Character.toLowerCase(c);
                }
            }
        }

        return result;
    }

    public static boolean laEmailHopLe(String s) {
        if (s.contains(" ")) return false;

        int demAt = 0;
        int viTriAt = -1;

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '@') {
                demAt++;
                viTriAt = i;
            }
        }

        if (demAt != 1) return false;

        for (int i = viTriAt + 1; i < s.length(); i++) {
            if (s.charAt(i) == '.') {
                return true;
            }
        }

        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();
        if (laEmailHopLe(input)) {
            System.out.println("Email hop le");
        } else {
            String ketQua = chuanHoaChuoi(input);
            System.out.println("Chuoi sau khi chuan hoa: " + ketQua);
        }

        sc.close();
    }
}


