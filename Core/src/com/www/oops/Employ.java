package com.www.oops;

public class Employ {
Employ(int eno,String ename){
	this.eno=eno;
	this.ename=ename;
}
private int eno;
private String ename;
public int getEno() {
	return eno;
}
public void setEno(int eno) {
	this.eno = eno;
}
public String getEname() {
	return ename;
}
public void setEname(String ename) {
	this.ename = ename;
}
public void display() {
	System.out.println("Employee id:"+eno);
	System.out.println("Employee id:"+ename);
}
public static void main(String[] args) {
	Employ emp=new Employ(1,"sai");
	emp.display();
}
}
