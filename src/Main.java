//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        class GCDemo {
            public static void main(String[] args) {
                // Sistem yaddaş məlumatları üçün obyekt
                Runtime runtime = Runtime.getRuntime();

                // 1) Order sinfi (1MB-lıq data ilə)
                class Order {
                    int id; // sadə id sahəsi
                    byte[] data = new byte[1024 * 1024]; // 1MB-lıq massiv, yaddaş doldurur
                }

                // 2) Sonsuz olmaya bilər, amma böyük dövr - 10000 dəfə obyekt yaradılır
                for (int i = 0; i < 10000; i++) {

                    // 3) Yeni Order obyektini yaradıb, heç bir yerdə saxlamırıq
                    new Order();
                    // Bu o deməkdir ki, obyekt referanssız qalır və GC tərəfindən silinməyə hazırdır.

                    // 4) Hər 100-cü obyekt üçün yaddaş məlumatını göstəririk
                    if (i % 100 == 0) {
                        long free = runtime.freeMemory() / (1024 * 1024);
                        long total = runtime.totalMemory() / (1024 * 1024);
                        System.out.println("Obyekt: " + i + " | Sərbəst Yaddaş: " + free + "MB | Ümumi Yaddaş: " + total + "MB");
                    }

                    // Kiçik gecikmə - GC-nin daha aydın işləməsi üçün
                    try { Thread.sleep(20); } catch (InterruptedException e) {}
                }
            }
        }
    }
}