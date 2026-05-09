import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner KeyB = new Scanner(System.in);
        int Tot = 0;
        int[] Hst = new int[50];
        int Cnt = 0;
        while (Tot < 100) {
            System.out.println("Somma: " + Tot);
            System.out.print("Tuo turno (puoi mettere tra 1-10): ");
            int PMv = KeyB.nextInt();
            if (PMv >= 1 && PMv <= 10) {
                Tot = Tot + PMv;
                Hst[Cnt] = PMv;
                Cnt = Cnt + 1;
                if (Tot >= 100) {
                    System.out.println("Hai vinto!");
                    break;
                } else {
                    int target = ((Tot / 12) + 1) * 12;
                    int BtMv = target - Tot;
                    if (BtMv < 1 || BtMv > 10) {
                        BtMv = 5;
                    }
                    System.out.println("Bot mette: " + BtMv);
                    Tot = Tot + BtMv;
                    Hst[Cnt] = BtMv;
                    Cnt = Cnt + 1;
                    if (Tot >= 100) {
                        System.out.println("Bot ha vinto!");
                        break;
                    }
                }
            } else {
                System.out.println("Bro... Scegli un numero 1 - 10: ");
            }
        }
        System.out.println("Turni:");
        for (int i = 0; i < Cnt; i++) {
            System.out.print(Hst[i] + " ");
        }
    }
}