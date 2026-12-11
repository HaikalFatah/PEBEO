# TUGAS PERTEMUAN 11: EXCEPTION HANDLING JAVA

## SOAL 1. Tebak Output

**Jawaban:**

Output program yang dihasilkan adalah:

```text
A
C
D
E
```

Output "B" tidak ikut muncul karena program mengalami error `ArrayIndexOutOfBoundsException` saat mengakses `angka[3]`, sedangkan indeks array hanya tersedia dari 0 sampai 2. Error tersebut ditangkap oleh blok `catch` sehingga "C" tercetak.

---

## SOAL 2. Identifikasi Jenis Exception

**Jawaban:**

1. `int hasil = 15 / 0;`  
   merupakan `ArithmeticException`, karena terjadi pembagian dengan angka nol.

2. `String nama = null; System.out.println(nama.length());`  
   merupakan `NullPointerException`, karena mencoba memanggil `length()` pada variabel yang bernilai `null`.

3. `int nilai = Integer.parseInt("sepuluh");`  
   merupakan `NumberFormatException`, karena teks "sepuluh" tidak bisa diubah menjadi angka integer.

4. `int[] data = {1, 2}; System.out.println(data[5]);`  
   merupakan `ArrayIndexOutOfBoundsException`, karena mengakses indeks array yang tidak tersedia.

---

## SOAL 3. Cari dan Perbaiki Bug (Debugging)

**Jawaban:**

Kesalahan pertama adalah urutan `catch`, yaitu `catch (Exception e)` diletakkan sebelum `catch (InputMismatchException e)`. Hal ini menyebabkan `InputMismatchException` tidak bisa dijalankan karena sudah ditangkap oleh `Exception`.

Kesalahan kedua adalah tidak adanya perintah `sc.next()` pada bagian `catch`. Akibatnya, input yang salah tidak terhapus dan program akan terus membaca input yang sama.

**Kode setelah diperbaiki:**

```java
import java.util.Scanner;
import java.util.InputMismatchException;

Scanner sc = new Scanner(System.in);

while (true) {
    try {
        System.out.print("Masukkan umur: ");
        int umur = sc.nextInt();

        System.out.println("Umur: " + umur);
        break;

    } catch (InputMismatchException e) {
        System.out.println("Harus berupa angka!");
        sc.next();

    } catch (Exception e) {
        System.out.println("Terjadi error lain.");
    }
}
```

---

## SOAL 4. Penggunaan throw dan throws

**Jawaban:**

**Kode Program:**

```java
public class Soal4 {

    public static void tarikSaldo(int saldo, int jumlah) throws Exception {
        if (jumlah <= 0) {
            throw new Exception("Jumlah penarikan harus lebih dari 0");
        }

        if (jumlah > saldo) {
            throw new Exception("Saldo tidak mencukupi");
        }

        System.out.println("Penarikan berhasil. Sisa saldo: " + (saldo - jumlah));
    }

    public static void main(String[] args) {
        try {
            tarikSaldo(50000, 100000);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
```

**Output:**

```text
Error: Saldo tidak mencukupi
```

---

## SOAL 5. Praktik Ngoding (Multi-catch + Loop + finally)

**Jawaban:**

**Kode Program:**

```java
import java.util.Scanner;
import java.util.InputMismatchException;

public class Soal5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan bilangan a: ");
                int a = sc.nextInt();

                System.out.print("Masukkan bilangan b: ");
                int b = sc.nextInt();

                int hasil = a / b;

                System.out.println("Hasil pembagian: " + hasil);
                break;

            } catch (InputMismatchException e) {
                System.out.println("Input harus berupa angka!");
                sc.next();

            } catch (ArithmeticException e) {
                System.out.println("Tidak bisa membagi dengan nol!");

            } finally {
                System.out.println("--- Proses pengecekan selesai ---");
            }
        }

        sc.close();
    }
}
```

Output jika berhasil:
```
Masukkan bilangan a: 20
Masukkan bilangan b: 4
Hasil pembagian: 5
--- Proses pengecekan selesai ---
```

Output jika input salah:
```
Masukkan bilangan a: sepuluh
Input harus berupa angka!
--- Proses pengecekan selesai ---
Masukkan bilangan a: 20
Masukkan bilangan b: 0
Tidak bisa membagi dengan nol!
--- Proses pengecekan selesai ---
Masukkan bilangan a: 20
Masukkan bilangan b: 4
Hasil pembagian: 5
--- Proses pengecekan selesai ---
```
