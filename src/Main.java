import java.util.*;
public class Main{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter name of Candidate");
        String name=sc.next();
        System.out.println("Enter the percentage of Candidate");
        double percentage= sc.nextDouble();
        System.out.println("Enter the number of Active baclogs");
        int backlogs=sc.nextInt();
        System.out.println("Enter the graduation Year ");
        int graduationYear = sc.nextInt();
        
        System.out.println("Candidate: "+name);
        System.out.println("Percentage: "+percentage);
        System.out.println("Backlogs: "+backlogs);
        System.out.println("Graduation year: "+graduationYear);

        sc.close();
    }
}