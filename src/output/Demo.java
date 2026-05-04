package output;

public class Demo {
    public static void main(String[] args) {
        //1.In ra caaubky, in xg con trỏ ở cuối dòng
        System.out.print("v");
        //2.In ra caaubky, in xg con trỏ ở xg dòng
        System.out.println("cc");
        /*
        *3.in chuỗi có định dnag
        * -các định dạng
        *   int: %d
        *   float,double:%f
        *   String: %s
        *   char :%c
        * -cú pháp
        * System.out.printf("control string",value)
         */
        //In ra thông tin sinh viên
        System.out.printf("\tma sv: %s - ten sv: %s -tuoi :%d - gioitinh: %b\n","SV001","Nguyen van A",22,true);
        //4.
    }
}
