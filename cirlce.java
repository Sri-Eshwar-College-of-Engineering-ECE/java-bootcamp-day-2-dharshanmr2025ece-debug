package circle;

public class circle {
	
	    int radius;

	    void calculateArea() {
	        double pi = 3.14;
	        double area = pi * radius * radius;

	        System.out.println("Radius = " + radius);
	        System.out.println("Area = " + area);
	    }

	    public static void main(String[] args) {
	        circle c = new circle();

	        c.radius = 7;

	        c.calculateArea();
	    }
	}


