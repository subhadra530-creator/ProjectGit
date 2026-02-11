package org.phone;
//child class
public class Internalstorage {
	
	public void processName() {
		System.out.println("documents,photos, videos");
	}
	public void ramsize() {
		System.out.println("8gb");
		}
	
	public static void main(String[] args) {
		
		Externalstorage e=new Externalstorage();
		e.size();
		
		Internalstorage i=new Internalstorage();
		i.processName();
		i.ramsize();
	}

}
