package com.spring.core.beans;

public class Car {

	private Engine eng;
	
	private Engine en;

	/*
	 * public Car(Engine eng) { this.eng = eng; }
	 * 
	 */
	public void setEng(Engine eng) {
		this.eng = eng;
	}
	
	Car(){
		System.out.println("Car :: Constructor");
	}
	
	
	Car(Engine engine){
		en=engine;
	}
	
	/*
	 * public void setEn(Engine en) { this.en=en; }
	 */
	public void drive() {

	System.out.println(eng.start());
		System.out.println(en.start());

			System.out.println("Car is started to drive and let's make a journey.");
//			System.out.println("Might be engine got Trouble. Journey is cancelled right now.");
		
	}

}
