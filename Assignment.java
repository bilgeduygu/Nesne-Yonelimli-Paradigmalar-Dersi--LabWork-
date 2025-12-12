package lab3;

import java.util.Random;

public class Assignment {
    
    String [] randomName = {"Bilge","Nihan","Aybeniz","Simay","Büşra"};
    String [] randomSurname = {"Duygu","Yürüten","Yalçın","Aydın","Inceoğlu"};
    String [] randomDepartment = {"Computer Engineering","Electrical - Electronical Engineering",
                                  "Industrial Engineering","Civil Engineering","Mechanical Engineering"};
    Student [] Students = new Student[20];
    int [][] StudentsandGrades = new int[20][5];
    
    public void Simulate()
    {
        for (int i = 0; i < 20; i++) 
        {
            Random rnd = new Random();
            String RandName = randomName[rnd.nextInt(randomName.length)];
            String RandSurname = randomSurname[rnd.nextInt(randomSurname.length)];
            String RandDepartment = randomDepartment[rnd.nextInt(randomDepartment.length)]; 
            int RandContactNumber = rnd.nextInt(999999999)+111111111;
            String RandMail = RandName+RandSurname+"@"+"stu."+"yasar."+"edu."+"tr";
            
            Students[i] = new Student(RandName, RandSurname, RandDepartment,RandContactNumber,RandMail);
            for(int j = 0; j < 5; j++)
            {
               int RandGrade = rnd.nextInt(100)+1;
               StudentsandGrades[i][j] = RandGrade;
            }
        }
    }
    int totalGrades[] = new int[20];
    int num;
    public void report()
    {
        for (int i = 0; i < 20; i++) {
            int total=0;
            for (int j = 0; j < 5; j++) {
                total += StudentsandGrades[i][j];
                
            }
            totalGrades[i] = total/5;
        }
        int max = totalGrades[0];
        for(int i=0;i<20;i++)
        {
            if(totalGrades[i]>max)
            {
                max=totalGrades[i];
                num = i;
            }           
        }
        System.out.print("Most Succesful Student: ");
        System.out.println(Students[num]);
        System.out.print("Average: ");
        System.out.println(max);
    }
}
