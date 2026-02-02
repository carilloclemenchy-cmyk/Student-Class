/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package classtudent;
/**
 *
 * @author DELL
 */
public class CLASSTUDENT {
    
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Student s = new Student();
        
        s.name = "CLEMENCHY";
        s.age = 18;
        s.course = "BSIT";
        
        Student s2 = new Student();
        
        s2.name = "Alex Martinez";
        s2.age = 23;
        s2.course = "BSCS";
        
        s.displayInfo();
        s2.displayInfo();
    }
}
