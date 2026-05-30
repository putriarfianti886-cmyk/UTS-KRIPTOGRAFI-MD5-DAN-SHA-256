import java.io.*;
import java.nio.file.*;
import java.security.*;

public class CekIntegritasFile {

    public static String generateHash(String filePath, String algoritma) throws Exception {
        MessageDigest md = MessageDigest.getInstance(algoritma);

        FileInputStream fis = new FileInputStream(filePath);
        byte[] buffer = new byte[1024];
        int bytesRead;

        while ((bytesRead = fis.read(buffer)) != -1) {
            md.update(buffer, 0, bytesRead);
        }

        fis.close();

        byte[] hashBytes = md.digest();

        StringBuilder sb = new StringBuilder();
        for (byte b : hashBytes) {
            sb.append(String.format("%02x", b));
        }

        return sb.toString();
    }

    public static void main(String[] args) {

        try {

            String fileAsli = "asli.txt";
            String fileModifikasi = "modifikasi.txt";

            String md5Asli = generateHash(fileAsli, "MD5");
            String shaAsli = generateHash(fileAsli, "SHA-256");

            String md5Mod = generateHash(fileModifikasi, "MD5");
            String shaMod = generateHash(fileModifikasi, "SHA-256");

            System.out.println("===== FILE ASLI =====");
            System.out.println("MD5     : " + md5Asli);
            System.out.println("SHA-256 : " + shaAsli);

            System.out.println("\n===== FILE MODIFIKASI =====");
            System.out.println("MD5     : " + md5Mod);
            System.out.println("SHA-256 : " + shaMod);

            System.out.println("\n===== HASIL PERBANDINGAN =====");

            if(md5Asli.equals(md5Mod))
                System.out.println("MD5 : File Sama");
            else
                System.out.println("MD5 : File Berubah");

            if(shaAsli.equals(shaMod))
                System.out.println("SHA-256 : File Sama");
            else
                System.out.println("SHA-256 : File Berubah");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}