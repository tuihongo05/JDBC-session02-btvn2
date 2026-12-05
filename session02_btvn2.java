import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class session02_btvn2 {
    public static void main(String[] args) {
        // tao may nhap va khai bao bien
        Scanner sc = new Scanner(System.in);

        // Yeu cau nguoi dung nhap so nguyen
        System.out.println("Nhap so nguyen tu 1 den 7: ");
        int number = Integer.parseInt(sc.nextLine());

        // Su dung cau truc switch-case
        switch(number){
            case 1:
                System.out.println("Chu nhat");
                break;
            case 2:
                System.out.println("Thu hai");
                break;
            case 3:
                System.out.println("Thu ba");
                break;
            case 4:
                System.out.println("Thu tu");
                break;
            case 5:
                System.out.println("Thu nam");
                break;
            case 6:
                System.out.println("Thu sau");
                break;
            case 7:
                System.out.println("Thu bay");
                break;
            default:
                System.out.println("So nhap vao khong hop le");
        }
        //Dong may nhap
        sc.close();
    }
}