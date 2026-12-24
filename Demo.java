public class Demo{
public static void main(String args[]){

MediaPlayer  []m1=new MediaPlayer[2];
m1[0]=new VideoPlayer();
m1[1]=new AudioPlayer();

for(MediaPlayer mm:m1){
mm.play();
mm.pause();

}
MediaPlayer m2=new AudioPlayer();
m2.dis();

System.out.println(MediaPlayer.VALUE);
/*
Multiply m5=()->System.out.println("hy");
m5.mul();
*/

//Multiply m5=(h,v)->{return h*v;};
Multiply m5=(h,v)->h*v;
System.out.println(m5.multiply(6,7));

Multiply m6=new Multiply(){
public int multiply(int a,int b){
	return a*b;
}
};
System.out.println(m6.multiply(9,7));
}
}