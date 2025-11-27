package com.www.oops;
public class Emp_Details{
	public static void main(String[] args) {
		Employee emp=new Employee();
		emp.setEid(101);
		emp.setEname("Sai");
		emp.setDesg("Dev");
		emp.setAddrs("Hyd");
		emp.setSal(6565.5);
		System.out.println(emp.getEid());
		System.out.println(emp.getEname());
		System.out.println(emp.getAddrs());
		System.out.println(emp.getDesg());
		System.out.println(emp.getSal());
		System.out.println(emp.getClass());
		System.out.println(Emp_Details.class);
	}
}
class Employee{
	private int eid;
	private String ename;
	private String addrs;
	private String desg;
	private double sal;
	public int getEid() {
		return eid;
	}
	public void setEid(int eid) {
		this.eid = eid;
	}
	public String getEname() {
		return ename;
	}
	public void setEname(String ename) {
		this.ename = ename;
	}
	public String getAddrs() {
		return addrs;
	}
	public void setAddrs(String addrs) {
		this.addrs = addrs;
	}
	public String getDesg() {
		return desg;
	}
	public void setDesg(String desg) {
		this.desg = desg;
	}
	public double getSal() {
		return sal;
	}
	public void setSal(double sal) {
		this.sal = sal;
	}
}