package rectangle;

public class rectangle {
	
	    int length;
	    int breadth;

	    void findArea() {
	        int area = length * breadth;

	        System.out.println("Length = " + length);
	        System.out.println("Breadth = " + breadth);
	        System.out.println("Area = " + area);
	    }

	    public static void main(String[] args) {
	        rectangle r = new rectangle();

	        r.length = 10;
	        r.breadth = 5;

	        r.findArea();
	    }
	}


