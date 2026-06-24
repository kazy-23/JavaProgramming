import java.util.Random;
class Karto{
  int n=100;
  int numbers[] =new int[n];
  int compare,exchange;	
  public void init(){
  	Random rand=new Random();
  	for(int i=0; i<n; i++){
  	    numbers[i] = rand.nextInt(200);
  	} 
  	compare=0;
  	exchange=0;
  }
  public void output(){
  	for(int i=0; i<n; i++){
		System.out.format("%4d",numbers[i]);
  	} 
  	System.out.println();
  }
  public int min_place(){
  		int place = 0;
  		for(int i=1;i<n;i++)
  			if (numbers[place]>numbers[i])place=i;
  		return place;	
  }
  public void swap(int i,int j){
  	int tmp=numbers[i];
  	numbers[i]=numbers[j];
  	numbers[j]=tmp;
  	exchange++;
  }
 public void outputCE(){
  	System.out.println("Nr of changes="+exchange+" Nr of compares="+compare);
  }
 public void naivais(){
	for(int j=0;j<n-1;j++){
		int minVieta=j;
		for(int i=j+1;i<n;i++){
			if(numbers[minVieta]>numbers[i]){
				minVieta=i;
			}
			compare++;
		}
		swap(minVieta,j);
	}
 }
 
  public static void main(String args[]) {
  	Karto karto=new Karto();
  	karto.init();
    karto.output();
    karto.naivais();
    //karto.burbulis();
    karto.output();
	karto.outputCE();
  }
}
