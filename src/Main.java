import java.util.*;
public class Main{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter name of Candidate: ");
        String name=sc.next();
        System.out.print("Enter the percentage of Candidate: ");
        double percentage= sc.nextDouble();
        System.out.print("Enter the number of Active baclogs: ");
        int backlogs=sc.nextInt();
        System.out.print("Enter the graduation Year: ");
        int graduationYear = sc.nextInt();
        
        Candidate candidate= new Candidate(name, percentage, backlogs, graduationYear);

        Job job = new Job("Google","Java",78.0,0,2026);

        System.out.println();

        System.out.println("Candidate: "+candidate.getName());
        System.out.println("Company: "+job.getCompany());
        System.out.println("Role: "+job.getRole());
        System.out.println("Minmum Percentage: "+job.getMinimumPercentage());
        System.out.println("Maximum Backlogs: "+job.getMaximumBacklogs());
        System.out.println("Required Graduation Year: "+job.getRequiredGraduationYear());
       
        sc.close();
    }
}