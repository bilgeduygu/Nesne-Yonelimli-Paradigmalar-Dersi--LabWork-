package lab3;

public class Student 
{
    private String Name;
    private String Surname;
    private String Mail;
    private int ContactNumber;
    private String Department;
    private String ID; 
    static int counter1 = 0;
    static int counter2 = 0;
    static int counter3 = 0;
    static int counter4 = 0;
    static int counter5 = 0;

    

    public Student(String Name, String Surname, String Department, int ContactNumber, String Mail) {
        this.Name = Name;
        this.Surname = Surname;
        this.Mail = Mail;
        this.ContactNumber = ContactNumber;
        this.Department = Department;
        GenerateID();
    }

    public Student(String Name, String Surname, String Department) {
        this.Name = Name;
        this.Surname = Surname;
        this.Department = Department;
        GenerateID();
    }

    public String getName() {
        return Name;
    }

    public void setName(String Name) {
        this.Name = Name;
    }

    public String getSurname() {
        return Surname;
    }

    public void setSurname(String Surname) {
        this.Surname = Surname;
    }

    public String getMail() {
        return Mail;
    }

    public void setMail(String Mail) {
        this.Mail = Mail;
    }

    public int getContactNumber() {
        return ContactNumber;
    }

    public void setContactNumber(int ContactNumber) {
        this.ContactNumber = ContactNumber;
    }

    public String getDepartment() {
        return Department;
    }

    public void setDepartment(String Department) {
        this.Department = Department;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }
    
    private void GenerateID()
    {
       if(this.Department.equals("Computer Engineering")) 
       {
           this.ID = "1";
           if(counter1<10)
           {
               this.ID += "00";
           }
           else if(counter1>=10 && counter1<100)
           {
               this.ID += "0";
               
           }
           this.ID += counter1;
           counter1++;
           
       }
       else if(this.Department.equals("Electrical - Electronical Engineering"))
       {
           this.ID = "2";
           if(counter2<10)
           {
               this.ID += "00";
           }
           else if(counter2>=10 && counter2<100)
           {
               this.ID += "0";
               
           }
           this.ID += counter2;
           counter2++;
        }
        else if(this.Department.equals("Industrial Engineering"))
        {
            this.ID = "3";
            if(counter3<10)
            {
                this.ID += "00";
            }
            else if(counter3>=10 && counter3<100)
            {
                this.ID += "0";
               
            }
            this.ID += counter3;
            counter3++;
        }
        else if(this.Department.equals("Civil Engineering"))
        {
            this.ID = "4";
            if(counter4<10)
            {
                this.ID += "00";
            }
            else if(counter4>=10 && counter4<100)
            {
                this.ID += "0";
               
            }
            this.ID += counter4;
            counter4++;
        }
        else if(this.Department.equals("Mechanical Engineering"))
        {
            this.ID = "5";
            if(counter5<10)
            {
                this.ID += "00";
            }
            else if(counter5>=10 && counter5<100)
            {
                this.ID += "0";
               
            }
            this.ID += counter5;
            counter5++;
        }
    }
    @Override
    public String toString()
    {
        return "\nName:"+this.Name
                +"\nSurname:"+this.Surname
                +"\nDepartment:"+this.Department
                +"\nContact Number:"+this.ContactNumber
                +"\nMail:"+this.Mail
                +"\nSchool Number:"+this.ID;
    }
}
