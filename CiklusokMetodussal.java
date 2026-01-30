package main;

public class CiklusokMetodussal {
    /* psvm tab */
    public static void main(String[] args) {
        int dbsor=3;
        int dboszlop=10;
        int betudb= 7;
        char betu='a';
        String szoveg=""+betu;
        int i;
        
        
        
        if(betudb>dboszlop){
            int nagyobb=0;
            betudb=nagyobb;
            betudb=dboszlop;
            dboszlop=nagyobb;
        
            
            
        i=0;
        while(i<betudb-1){
        szoveg+=betu;}
        i++;
        
            while(i<dbsor){
                String form="%"+dboszlop+"s\n";
                System.out.printf(form, szoveg);
                i++;}
        
        
        
        
    }
}
