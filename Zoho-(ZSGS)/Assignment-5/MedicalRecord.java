/*1. Design a Java program to maintain hospital medical records.
Create a base class named MedicalRecord that includes common attributes:
--- recordId, patientName, dateOfVisit, and diagnosis.
--- inputRecordDetails() – to input common record information.
--- override displayRecord() – to display the common record details. 
‌
Create a subclass InPatientRecord that extends MedicalRecord and adds:
--- roomNumber, numberOfDaysAdmitted, roomCharges.
--- calculateTotalCharges() – to compute and return total inpatient cost.
--- displayRecord() – to include all details, including total charges.
‌
Create another subclass OutPatientRecord that extends MedicalRecord and adds:
--- doctorName, consultationFee.
--- override displayRecord() – to include all outpatient-specific details.
Include all the necessary classes if its needed*/





// baseClass
import java.util.Scanner;
public class MedicalRecord{
      static int count=101;
      static{
        System.out.println("\n..........Medical Records in java Program ..........\n");
      
      } 
      public static void main(String args[])
      {
       MedicalRecord p1=new MedicalRecord();
       p1.inputRecordDetails();
       p1.displayRecord();
       InPatientrecord  In1=new InPatientrecord(p1);
       In1.displayRecord();
       OutPatientRecord out1=new  OutPatientRecord(p1);
       out1.displayRecord();
      }

      int recodId;
      String patientName;
      String dateOfVisit;
      String diagnosis;
      Scanner sc=new Scanner(System.in);

    void inputRecordDetails()
     {
     recodId=count++;
     System.out.println("Patient recordId : \n"+recodId);
     System.out.println("Enter the patient Name : ");
     patientName=sc.next();
     System.out.println("Enter the Date of Visit (ex.09-09-2025) : ");
     dateOfVisit=sc.next();
     System.out.println("Type of diagnosis : ");
     diagnosis=sc.next();
     System.out.println("-------------Successfully----------------");
     }
    void displayRecord(){
      System.out.println("Patient "+patientName+"    Details");
      System.out.println("----------------------------------------");
      System.out.printf("%-15s%-15s%-15s%-15s\n ","recodId","patientName","dateOfVisit", "diagnosis");
      System.out.printf("%-15d%-15s%-15s%-15s\n "
      ,this.recodId,this.patientName,this.dateOfVisit, this.diagnosis);
    }
}
 

//sub class
class InPatientrecord extends MedicalRecord
{
  int roomNumber;
  int numberOfDaysAdmitted;
  int roomCharges;

  InPatientrecord(MedicalRecord obj){
      recodId =obj.recodId ;
      patientName =obj.patientName;
      dateOfVisit=obj.dateOfVisit;
      diagnosis=obj.diagnosis;

      System.out.println("\nEnter the RoomNumber : ");
      roomNumber=sc.nextInt();
      System.out.println("Number of Days Admitted : ");
      numberOfDaysAdmitted=sc.nextInt();
      System.out.println("Room Charges : ");
      roomCharges=sc.nextInt();
     System.out.println();
  }

  public int calculateTotalCharges()
  {
    return numberOfDaysAdmitted*roomCharges;
  }
  void displayRecord(){
       super.displayRecord(); 
      System.out.println("\nTotal Charges : "+calculateTotalCharges());
      System.out.println();
         
  }
}


//another subclass

class OutPatientRecord extends  MedicalRecord
{
    public String doctorName;
    public int  consultationFee;
    OutPatientRecord( MedicalRecord obj){

      recodId =obj.recodId ;
      patientName =obj.patientName;
      dateOfVisit=obj.dateOfVisit;
      diagnosis=obj.diagnosis;

    System.out.println("Enter the Doctor Name : ");
    doctorName=sc.next();
    System.out.println("ConsultationFee : ");
    consultationFee=sc.nextInt(); 
    System.out.println();
    }
    void displayRecord(){
     super.displayRecord();
     System.out.println("\nDoctor Name : "+doctorName);
     System.out.println("consultationFee : "+consultationFee); 
  }
}