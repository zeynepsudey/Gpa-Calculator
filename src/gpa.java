import java.util.Scanner;
public class gpa {
    public static void main(String[] args) {

        int mat, fizik, kimya, turkce, muzik;

        Scanner input = new Scanner(System.in);


        System.out.print("Matematik notunuz : ");
        mat = input.nextInt();

        if(mat < 0 || mat > 100){
            System.out.println("Not 0 ile 100 arasında bir sayı olmalıdır.");
        return; }

        System.out.print("Fizik notunuz : ");
        fizik = input.nextInt();

        if(fizik < 0 || fizik > 100){
            System.out.println("Not 0 ile 100 arasında bir sayı olmalıdır.");
        return; }

        System.out.print("Kimya notunuz : ");
        kimya = input.nextInt();

        if(kimya < 0 || kimya > 100){
            System.out.println("Not 0 ile 100 arasında bir sayı olmalıdır.");
        return; }

        System.out.print("Türkçe notunuz : ");
        turkce = input.nextInt();

        if(turkce < 0 || turkce > 100){
            System.out.println("Not 0 ile 100 arasında bir sayı olmalıdır.");
        return; }

        System.out.print("Müzik notunuz : ");
        muzik = input.nextInt();

        if(muzik < 0 || muzik > 100){
            System.out.println("Not 0 ile 100 arasında bir sayı olmalıdır.");
        return; }


        double avarage = (mat + fizik + kimya + turkce + muzik) / 5;


        if(avarage < 55){
            System.out.println("Ortalamanız : " + avarage + "\nSınıfı geçemediniz.");
        }
        else if(avarage > 55){
            System.out.println("Ortalamanız : " + avarage + "\nSınıfı geçtiniz.");
        }



    }
}
