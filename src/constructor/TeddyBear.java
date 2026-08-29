package constructor;

public class TeddyBear {
	String name;
	String color;
	int price;
	TeddyBear(String name){
		this.name=name;
	}
	TeddyBear(String name,String color){
		this(name);
		this.color=color;
		
	}TeddyBear(String name,String color,int price){
		this(name,color);
		this.price=price;
		
	}

	}

