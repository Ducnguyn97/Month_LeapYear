import java.util.Scanner;

public class Month_Date {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập vào năm của bạn");
        int year = sc.nextInt();
        System.out.println(" Nhập vào tháng của bạn");
        int month = sc.nextInt();
        boolean isLeapYear = false;
        if (year % 4 == 0) {
            if (year % 100 == 0) {
                if (year % 400 == 0) {
                    isLeapYear = true;
                }
            } else {
                isLeapYear = true;
            }
        }
        if(isLeapYear){
            System.out.println("Năm: " + year + " là năm nhuận.");
            switch(month){
                case 2:
                    System.out.println("tháng "+ month+ " có 29 ngày. ");
                    break;
                case 1:
                case 3:
                case 5:
                case 7:
                case 8:
                case 10:
                case 12:
                  System.out.println("tháng "+ month+ " có 31 ngày. ");
                  break;
                case 4:
                case 6:
                case 9:
                case 11:
                    System.out.println("tháng "+ month+ " có 30 ngày. ");
                    break;
                    default:
                        System.out.println("tháng không hợp lệ");
                        break;
            }
        }else{
            System.out.println("Năm: " + year + " không là năm nhuận.");
            switch(month){
                case 2:
                    System.out.println("tháng "+ month+ " có 28 ngày. ");
                    break;
                case 1:
                case 3:
                case 5:
                case 7:
                case 8:
                case 10:
                case 12:
                    System.out.println("tháng "+ month+ " có 31 ngày. ");
                    break;
                case 4:
                case 6:
                case 9:
                case 11:
                    System.out.println("tháng "+ month+ " có 30 ngày. ");
                    break;
                default:
                    System.out.println("Tháng không hợp lệ");
                    break;
            }
        }
    }
}
