import java.util.Scanner;

public class Day76 {

    public static void main(String[] args) {
        Scanner n = new Scanner(System.in);
        System.out.print("masukkan kata: ");
        String kata = n.nextLine();
        
        System.out.print("masukkan kata pembanding: ");
        String pembanding = n.nextLine();
        
        System.out.println();
        System.out.println("== equals() ==");
        if(kata.equals(pembanding)){
            System.out.println("sama persis ");
        }else{
            System.out.println("tidak sama ");
        }System.out.println();
            
        System.out.println("==equalIgnoreCase()==");
        if(kata.equalsIgnoreCase(pembanding)){
            System.out.println("stringg seperti");
        } else{
            System.out.println("string berbeda ");
        }System.out.println();
        
        System.out.println("==contains()==");
        if(kata.contains(pembanding)){
            System.out.println("string 2 ada kata di string 1 ");
        }else{
            System.out.println("string 2 tidak ada kata di string 1");
        }System.out.println();
        
        System.out.println("==isEmpty()==");
        if(kata.isEmpty()){
            System.out.println("string 1 kosong ");
        }else{
            System.out.println("tidak kosong ");
        }System.out.println();
    }
    
}
