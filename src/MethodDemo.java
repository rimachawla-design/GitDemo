public class MethodDemo extends MethodDemo2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		MethodDemo d= new MethodDemo();
		             String name= d.getData();
		             System.out.println(name);
		             MethodDemo2 d1 = new MethodDemo2();
		             d1.getUserData();
		             getData2();
		
	}

	public String getData() {
				// TODO Auto-generated method stub
		System.out.println("hello world");
		return "rahul shetty";
	}

	public static String getData2()
	{
		System.out.println("hello world");
		return "rahul shetty";
	}
	}
	
	

