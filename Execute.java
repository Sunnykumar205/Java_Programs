abstract class Account {
	public abstract boolean validadPhotoProof(String proof);
	public abstract boolean validAddressProof(String proof);
	public void openAccount(String phtoproof, String addressProof, int amount){
		if(amount>=1000){
			if(validAddressProof(addressProof) && validadPhotoProof(addressProof)){
				System.out.println("account opened ");
			}else{
				System.out.println("account not opened ");
			}
		}else{
			System.out.println("abount is less ");
		}
	}
}
class MumbaiBranch extends Account{
	public boolean validadPhotoProof(String proof){
		if(proof.equalsIgnoreCase("pan card")){
			return true;
		}return false;
	}
	public boolean validAddressProof(String proof){
		if(proof.equalsIgnoreCase("ration card")){
			return true;
		}return false;
	}
}
public class Execute{
	public static void main(String[] args) {
		Account mumbaiBranch = new MumbaiBranch();
		System.out.println(mumbaiBranch.validadPhotoProof("pan card"));
		System.out.println(mumbaiBranch.validAddressProof("ration card"));
		
		mumbaiBranch.openAccount("pan card","ration card",12800);
	}
}



//   enum DAY{
//     SUNDAY(1),MONDAY(2),TUESDAY(3),WEDNESDAY(4),THURSDAY(5),FRIDAY(6),SATURDAY(7);
//     private int value;
//     private DAY(int value){
//       this.value=value;
//     }
//     public int getValue(){
//       return this.value;
//     }
//   }
//   public class Account{
//     public static void main(String[] args){
//     //printing all constants of an enum
//       for(DAY day:DAY.values())
//         System.out.println("Day:"+day.name()+" Value:"+day.getValue());
//     }
//   }
  
  




// public class Account {
	
// void display(int accountId, int... amount){
// 		int sum=0;
// 		for(int x:amount){
// 			sum+=x;
// 		}
// 		int sumof=accountId+sum;
// 	System.out.println("The sum is: "+accountId+sum +sumof);
// 	}

// 	public static void main(String[] args) {
// 		 Account account=new Account();
// 		 account.display(1001,20,30,40,60,80);
// 	}
// }



// class Person {
// 	static String name;
// 	private static int age;
// 	static {
// 		name = "john"; // line 1
// 	}

// 	Person(int age) {
// 		age = 20; // line 2
// 		System.out.println("i am " + age + " year old");
// 	}

// 	public int getAge() {
// 		return age; //line 3
// 	}
// }

// public class Account {
// 	public static void main(String[] args) {
// 		Person per = new Person(10);
// 		// System.out.println(per);
// 		// System.out.println(new Person().getAge());
// 	}
// }




// class AccessPoint{
// 	static int x1;
// 	static int y1;
// 	void calculates(int a, int b){
// 		x1+=a;
// 		y1+=b;
// 	}
// }

// public class JavaApplications6{
// 	public static void main(String[] args){
// 		AccessPoint obj1= new AccessPoint();
// 		AccessPoint obj2= new AccessPoint();
// 		obj1.x1=0;
// 		obj1.y1=0;
// 		obj1.calculates(1,6);
// 		obj2.calculates(5, 3);
// 		System.out.println(obj2.x1);
// 		System.out.println(obj2.y1);
// 		// obj2.x1=0;
// 		// obj2.calculates(2,3);
// 		// System.out.println(obj1.x1+" "+obj2.y1);
// 	}
// }



// public class JavaApplication6{
// 	static int mfunc1()
// 	{
// 		System.out.println("Inside Func1");
// 		return 10;
// 	}

// 	static int mfunc2()
// 	{
// 		System.out.println("Inside Func2");
// 		return 20;
// 	}

// 	static int mfunc3(){
// 		System.out.println("Inside Func3");
// 		return mfunc1()+mfunc2();
// 	}

// 	public static void main(String[] args){
// 		System.out.println(mfunc3());
// 	}
// }




// public class reverse_a_number{
//     public static void main(String[]args){
//         // int n=12836;
//         String[] names = {"sunny","shijo","sujal"};
//         // String newName;
//         for(int j=0;j<names.length;j++){
//             System.out.println(names[j]);
//         }
//         for(int i=names.length-1;i>=0;i--){
//             System.out.println(names[i]);
//         }
//         // System.out.println(newName);
//         // int remainder,reverse=0;
//         // while(n>0){
//         //     remainder = n%10;
//         //     reverse =(10*reverse) +remainder;
//         //     n/=10; 
//         // }
//         // System.out.print(reverse);
//     }
// }