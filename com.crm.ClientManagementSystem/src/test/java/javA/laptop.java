package javA;

public class laptop 
{
String name;
String os;
int value;
laptop(String name){
	this.name=name;
}
laptop(String name,String os){
	this( name);
	this.os=os;
	
}
laptop(String name,String os,int value){
	this( name,os);
	this.value=value;
	
}
public static void main(String[] args) {
	laptop l1=new laptop("dell","w1",12);
System.out.println(l1.name);
System.out.println(l1.os);
System.out.println(l1.value);
	
}
}
