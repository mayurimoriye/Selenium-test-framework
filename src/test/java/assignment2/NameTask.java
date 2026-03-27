package assignment2;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class NameTask {
	
	@Test
	 public void sender() throws Exception {

	        FileInputStream fis = new FileInputStream("C:\\selenium\\Name.xlsx");
	        Workbook wb = WorkbookFactory.create(fis);
	        Sheet sh = wb.getSheet("Sheet1");

	        int row = sh.getPhysicalNumberOfRows();
	        int column = sh.getRow(0).getPhysicalNumberOfCells();

	        System.out.println(row + "===" + column);
	        
	        for (int i = 0; i < row; i++) {
	            for (int j = 0; j < column; j++) {
	            
	            	String string = sh.getRow(i).getCell(j).toString();
	            	//System.out.println(string);
	            	
	            	//reverse a string................................................
	            	
//	            	String rev ="";
//	            	
//	            	for(int k=string.length()-1; k>=0; k--)
//	            	{
//	            		rev += string.charAt(k);
//	            	}
//	            	System.out.println(rev);
	            	
	            	
	            	
	            	//remove duplicate...............................................
	     
//         	        String result = "";
//
//         	        for (int m = 0; m < string.length(); m++) {
//         	            char ch = string.charAt(m);
//
//         	            if (result.indexOf(ch) == -1) {
//         	                result += ch;
//         	            }
//         	        }
//
//         	        System.out.println(result);
         	        
         	        
         	        //count the characters...........................................
         	        
	            	
	            	int count =0;
	            	for(int k=string.length()-1; k>=0; k--)
	            	{
	            		count++;
	            	}
	            	System.out.println(count);
	            	
         	        
	            }
	        }
	        
	        
	 }

}
