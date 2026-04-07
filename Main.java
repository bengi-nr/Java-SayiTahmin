import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        
        int gizliSayi = random.nextInt(100) + 1; // 1 ile 100 arası sayı üretir
        int hak = 5;
        boolean kazandiMi = false;

        System.out.println("=== Java Sayı Tahmin Oyununa Hoş Geldin! ===");
        System.out.println("1 ile 100 arasında bir sayı tuttum. Bakalım 5 hakkında bilecek misin?");

        for (int i = 1; i <= hak; i++) {
            System.out.print("\n" + i + ". Tahminin: ");
            int tahmin = scanner.nextInt();

            if (tahmin == gizliSayi) {
                System.out.println("TEBRİKLER! " + i + ". denemede doğru bildin. 🎉");
                kazandiMi = true;
                break;
            } else if (tahmin < gizliSayi) {
                System.out.println("Daha YÜKSEK bir sayı söylemelisin.");
            } else {
                System.out.println("Daha DÜŞÜK bir sayı söylemelisin.");
            }
            
            if (i < hak) {
                System.out.println("Kalan hakkın: " + (hak - i));
            }
        }

        if (!kazandiMi) {
            System.out.println("\nMaalesef hakkın bitti... Tuttuğum sayı: " + gizliSayi);
        }
        
        scanner.close(); 
    }
}