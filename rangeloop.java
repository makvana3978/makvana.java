class range{
  public static void main(String args[]){
	  
	  range username = new range();
	  username.add(1,15,12,2,5,6,4);
	  
	 }
	 void add(int...b){
		 int sum=0;
		 int item=0;
		 for(int a:b){
			 sum += a;
			 item++;
		 }
		 System.out.println(sum);
		 System.out.println(item);
	 }
}