/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package spc.edu;
import java.util.Scanner;
/**
 *
 * @author Administrator
 */
public class BAI7 {
     public static void main(String[] args) {

         try (Scanner scanner = new Scanner(System.in)) {
             System.out.print("Nhap chieu dai cua hinh chu nhat: ");
             double chieuDai = scanner.nextDouble();
             System.out.print("Nhap chieu rong cua hinh chu nhat: ");
             double chieuRong = scanner.nextDouble();
             
             
             double dienTich = chieuDai * chieuRong;
             double chuVi = 2 * (chieuDai + chieuRong);
             
             
             System.out.println("Dien tich hinh chu nhat la: " + dienTich);
             System.out.println("Chu vi hinh chu nhat la: " + chuVi);
         }
    }
}
