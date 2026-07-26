import java.util.*;
public class First{
    public static void main(String ar[]){
        Scanner sc=new Scanner(System.in);
        ArrayList<String>names=new ArrayList<>();
        ArrayList<String>sim=new ArrayList<>();
        ArrayList<String>jio=new ArrayList<>();
        ArrayList<String>bsnl=new ArrayList<>();
        ArrayList<String>airtel=new ArrayList<>();
        System.out.println("Enter 4 names");
        for(int i=0;i<4;i++){
            String s=sc.next();
            names.add(s);
        }
        ArrayList<Long>phones=new ArrayList<>();
        System.out.println("Enter 4 phone numbers");
        for(int i=0;i<4;i++){
            long a=sc.nextLong();
            phones.add(a);
        }
        for(int i=0;i<4;i++){
            System.out.println("Enter sim name for "+names.get(i));
            String simname=sc.next();
            if(simname.equals("jio")||simname.equals("bsnl")||simname.equals("airtel")){
            sim.add(simname);
        }
        else{
            System.out.println("not valid re enter sim name ");
            String c=sc.next();
            sim.add(c);
        }
    }
        System.out.println(names);
        System.out.println(phones);
        System.out.println(sim);
        while(true){
        System.out.println("----------------------------------");
        System.out.println("             MENU");
        System.out.println("----------------------------------"); 
        System.out.println("\u001B[31m1.Add New Contact");
        System.out.println("\u001B[32m2.Edit Contact");
        System.out.println("\u001B[33m3.Delete Contact");
        System.out.println("\u001B[34m4.Search Contact");
        System.out.println("\u001B[35m5.Display Contacts");
        System.out.println("\u001B[36m6.Exit");
        System.out.println("\u001B[0m----------------------------------");
        System.out.print("\u001B[36mEnter Choice:");
        System.out.print("\u001B[0m");
        int n=sc.nextInt();
        switch (n) {
            case 1:
                System.out.println("ADD NEW CONTACT");
                System.out.println("Enter name: ");
                String s1=sc.next();
                names.add(s1);
                System.out.println("Enter Mobile no: ");
                long n1=sc.nextLong();
                phones.add(n1);
                System.out.println("Enter sim name for "+s1);
                String simn=sc.next();
                if(simn.equals("jio")||simn.equals("bsnl")||simn.equals("airtel"))
                {
                sim.add(simn);
                }
                else{
                    System.out.println("Invalid sim re enter sim name:");
                    String s=sc.next();
                    sim.add(s);
                }
                System.out.println(names);
                System.out.println(phones);
                System.out.println(sim);
                System.out.println("ADDED SUCCESSFULLY");
                break;
            case 2:
                ListIterator<String>iterator=names.listIterator();
                System.out.println("Edit");
                System.out.println("which contact edit: ");
                String b1=sc.next();
                if(!names.contains(b1)){
                    System.out.println("Contact not found ");
                    break;
                }
                System.out.println("enter contact name & mobile no &sim name");
                String c1=sc.next();
                long c2=sc.nextLong();
                sc.nextLine();
                String si=sc.next();
                if((si.equals("jio"))||(si.equals("bsnl"))||(si.equals("airtel"))){
                int index=0;
                while(iterator.hasNext()){
                    if(iterator.next().equals(b1)){
                        iterator.set(c1);
                        phones.set(index,c2);
                        sim.set(index,si);
                        System.out.println("EDITED SUCCESSFULLY");
                    }index++;
                }
                }else
                {
                    System.out.println("Invalid sim re enter sim name:");
                    String m=sc.next();
                    int inde=0;
                    while(iterator.hasNext()){
                        if(iterator.next().equals(b1)){
                            iterator.set(c1);
                        phones.set(inde,c2);
                        sim.set(inde,m);
                  
                } 
                inde++;
                }
                }
                        
                        
                System.out.println(names);
                System.out.println(phones);
                System.out.println(sim);
                break;
            case 3:
                System.out.println("Delete the Contact");
                System.out.println("Enter the contact name to delete");
                String d1=sc.next();
                if(!names.contains(d1)){
                    System.out.println("Contact not found ");
                    break;
                }
                else{
                int i=0;
                for(String nam:names){
                    if(nam.equals(d1)){
                        names.remove(i);
                        phones.remove(i);
                        sim.remove(i);
                        break;
                    }
                   i++; 
                }
            }
                System.out.println(names);
                System.out.println(phones);
                System.out.println(sim);
                System.out.println("DELETED SUCCESSFULLY");
                break;
            case 4:
                System.out.println("Search the Contact");
                System.out.println("Enter the contact name to search");
                String se=sc.next();
                int j=0;
                int res=0;
                for(String sear: names){
                    if(sear.equals(se)){
                        System.out.println("contact name:"+names.get(j));
                        System.out.println("phone number:"+phones.get(j));
                        System.out.println("sim name : "+sim.get(j));
                        res=1;
                        break;
                    }
                    j++;
                }
                if(res==0){
                    System.out.println("Not Found");
                }
                else{
                    System.out.println("Found");
                }
                break; 
            case 5:
                System.out.println("Display ");
                System.out.println(names);
                System.out.println(phones);
                for(int i=0;i<sim.size();i++){
                    if(sim.get(i).equals("jio")){
                        jio.add(names.get(i));
                    }
                    if(sim.get(i).equals("bsnl")){
                        bsnl.add(names.get(i));
                    }
                    if(sim.get(i).equals("airtel")){
                        airtel.add(names.get(i));
                    }
                }
                    System.out.println("jio sim users: "+jio);
                    System.out.println("bsnl sim users: "+bsnl);
                    System.out.println("airtel sim users: "+airtel); 
                
                break;
            case 6:
                System.out.println("Exit");
                System.out.println("Thank You!");
                System.exit(0);
                break;
            default:
                System.out.println("Invalid option");
                break;
            }
        }
    }
}