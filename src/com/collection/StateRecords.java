package com.collection;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

class State{
	private String state;
	private String capital;
	private String population;
	
	
	
	public State() {
		super();
	}
	public State(String state, String capital, String population) {
		super();
		this.state = state;
		this.capital = capital;
		this.population = population;
	}
	public String getState() {
		return state;
	}
	public void setState(String state) {
		this.state = state;
	}
	public String getCapital() {
		return capital;
	}
	public void setCapital(String capital) {
		this.capital = capital;
	}
	public String getPopulation() {
		return population;
	}
	public void setPopulation(String population) {
		this.population = population;
	}
	@Override
	public String toString() {
		return "State [state=" + state + ", capital=" + capital + ", population=" + population + "]";
	}
	
	
	
	
	
}


public class StateRecords {
	
	static Scanner scanner = new Scanner(System.in);
	
	public static void main(String[] args) {
		
		Map<String, State> stateCapital = new HashMap<>();
		while(Boolean.TRUE) {
			
			System.out.println("Enter state:");
			String state = scanner.nextLine();
			
			System.out.println("Enter capital:");
			String capital = scanner.nextLine();
			
			System.out.println("Enter population:");
			String population = scanner.nextLine();
			
			
			
			
			stateCapital.put(state, new State(state, capital, population));
			
			
			System.out.println("e To EXIT");
			String choice = scanner.nextLine();
			if("e".equalsIgnoreCase(choice)) {
				System.out.println("Thank You!! Printing records.....");
				break;
			}
			
		}
		
		System.out.println(stateCapital);
		System.out.println("Exit");
		
		
	}

}
