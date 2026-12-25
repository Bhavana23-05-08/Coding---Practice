class Solution {
    public String reformatDate(String date) {
        String[] parts = date.split(" ");
        String dayStr = parts[0];
        String monStr = parts[1];
        String yearStr = parts[2];
        String month = switch(monStr){
            case "Jan"->"-01";
           
            case "Feb"->"-02";
            
            case "Mar"->"-03";
          
            case "Apr"->"-04";
            
            case "May"->"-05";
          
            case "Jun"->"-06";
        
            case "Jul"->"-07";
            case "Aug"->"-08";
  
            case "Sep"->"-09";
 
            case "Oct"->"-10";

            case "Nov"->"-11";
   
            case "Dec"->"-12";
            default->"";
   
        };
        String day = dayStr.substring(0,dayStr.length()-2);
        if(day.length()==1){
            day = "0"+day;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(yearStr);
        sb.append("");
        sb.append(month);
        sb.append("-");
        sb.append(day);
        return sb.toString();
    }
}