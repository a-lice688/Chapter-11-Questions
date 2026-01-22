
public class Ch11Date {
    
    private int year;
    private int month;
    private int day;

    public Ch11Date() {            
        
        this(1970, 1, 1);
        
    }
    
    public Ch11Date(int year, int month, int day) {
        
        this.year = year;
        this.month = month;
        this.day = day;
        
    }

    public int getYear() { 
        return year;  
    }
    
    public int getMonth() { 
        return month; 
    }
    
    public int getDay() {
        return day; 
    }

    public void setYear(int y) { 
        this.year  = y; 
    }
    
    public void setMonth(int m) {
        this.month = m; 
    }
    
    public void setDay(int d) {
        this.day = d; 
    }

    @Override
    public String toString() {
        return year + "-" + month + "-" + day;
    }

    @Override
    public boolean equals(Object obj) {
        
        if (this == obj) return true;
        
        if (!(obj instanceof Date)) return false;
        
        Ch11Date other = (Ch11Date) obj;
        
        return year == other.year && month == other.month && day == other.day;
        
    }

    public static void main(String[] args) {
        
        Ch11Date birthday = new Ch11Date(2009, 01, 16); 
        
        System.out.println("Birthday: " + birthday);
        
    }
    
}
