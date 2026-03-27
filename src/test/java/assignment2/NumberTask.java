package assignment2;

import java.io.FileInputStream;


import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import org.testng.annotations.Test;




public class NumberTask {

    @Test
    public void sender() throws Exception {

        FileInputStream fis = new FileInputStream("C:\\selenium\\Number.xlsx");
        Workbook wb = WorkbookFactory.create(fis);
        Sheet sh = wb.getSheet("Sheet1");

        int row = sh.getPhysicalNumberOfRows();
        int column = sh.getRow(0).getPhysicalNumberOfCells();

        System.out.println(row + "===" + column);

        int num=0;
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < column; j++) {
            
            	 num= (int)sh.getRow(i).getCell(j).getNumericCellValue();
               System.out.println(num);
               
            	 //even...................................................
//            	 if(num%2==0)
//            	 {
//            		 System.out.println(num);
//            	 }
   
               
               
            	 //odd......................................................
//            	 if(num%2!=0)
//            	 {
//            		 System.out.println(num);
//            	 }
            	 
            	//prime.....................................................
             
               int count = 0;

               for (int k = 1; k <= num; k++) {
                   if (num % k == 0) {
                       count++;
                   }
               }

               if (count == 2) {
                   System.out.println(num + " is Prime Number");
               } 
            }
         
        }     
    }
}
	

