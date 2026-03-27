import java.util.Scanner;

public class test {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int count = 0;
        int sum = 0;
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        int even = 0;
        int odd = 0;

        System.out.print("กรุณากรอกตัวเลข-1เพื่อหยุ: ");
        int number = sc.nextInt();

        while (number != -1) {
            count++;
        if (number<min) {
            min = number;
        if (number < min) {
            min = number;
        if (number %2 == 0) {
            even++;
        }else {
            odd++;
        }
        System.out.print("กรอกตัวเลข-1 เพื่อหยุด: ");
        number = sc.nextInt();
        }
        if (count == 0) {
            System.out.println("ไม่มีข้อมูล");
        }else {
            double average = (double) sum / count;
        
        System.out.println("จํานวนตัวเลขทั้งหมด: " + count);
        System.out.println("ผลรวม: " + sum);
        System.out.println("ค่าเฉลี่ย: " + average);
        System.out.println("ค่าสูงสุด" + max);
        System.out.println("ค่าตํ่าสุด" + min);
        System.out.println("จํานวนเลขคู่" + even);
        System.out.println("จํานวนเลขขี่" + odd);
        }
            sc.close();
        }
        }
    }
}