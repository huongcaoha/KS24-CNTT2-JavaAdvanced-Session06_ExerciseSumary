package org.example.ExerciseSumary;

public class RepositoryTicket {
    public static int totalTicket = 10 ;

    public synchronized static void sellTicket(){
        totalTicket-- ;
        System.out.println("số lượng vé còn lại : " + totalTicket);
    }
}
