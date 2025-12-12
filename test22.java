public class test22{
int n;
test22(){
n=10;
}
 void fabseries(){
int a=0,b=1;
 System.out.print("Fibonacci Series up to " + n + " terms: ");
for(int i=1;i<=n;i++){
 System.out.print(a+" ");
int c=a+b;
a=b;
b=c;
}
}
public static void main(String[] args){
test22 f=new test22();
f.fabseries();
}
}
