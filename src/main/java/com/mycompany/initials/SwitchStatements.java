
package com.mycompany.initials;


public class SwitchStatements {

    private static int daysoftheweek;
    
    
    public static void main(String[]args){
        
                switch(daysoftheweek){
            
            case 1:
                System.out.print("sunday");
                break;
                
               case 2:
                System.out.print("monday");      
            break;
                  case 3:
                    System.out.print("teusday");
            break;
                  case 4:
                  System.out.print("wednesday");
                break;
                case 5:
                System.out.print("thursday");
                break;
               case 6:
               System.out.print("friday");
                
            case 7:
           System.out.print("saturday");
        break;
        
            default:
                System.out.println("invalid selection");
        }
        
    }
    
}
