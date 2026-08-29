package constructor;

	public class Fan {
		String  color;
		String brand;
		int price;

		//no arguments
		Fan(){
			color="blue";
			brand="anchor";
			price=500;
				
		}
		//parameterized
		Fan(String color,String brand,int price)
		{
			this.color=color;
			this.brand=brand;
			this.price=price;
		}
		}

		class FanDriver{
			public static void main(String[] args) {
				//create object
				Fan f=new Fan("blue","anchor",3500);
				System.out.println(f.brand);
				System.out.println(f.color);
				System.out.println(f.price);
				System.out.println("===================================");
				
				//create object
						Fan f1=new Fan("red","bajaj",4500);
						System.out.println(f1.brand);
						System.out.println(f1.color);
						System.out.println(f1.price);
						System.out.println("===================================");
				
			}
		}

