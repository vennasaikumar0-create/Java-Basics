package com.www.nt;

	import java.util.Random;

	class NumberGenerator {
	    static int staticCount = 0;  // static → shared by all objects
	    int instanceCount = 0;       // non-static → separate for each object

	    static Random rand = new Random(); // shared random generator
	    static int lastNumber = -1;        // store last generated number
	    static int repeatCount = 0;        // track repeat times

	    public void generateRandom() {
	        int num = rand.nextInt(10);  // generate number from 0–9

	        // check repetition
	        if (num == lastNumber) {
	            repeatCount++;
	        } else {
	            repeatCount = 1;
	            lastNumber = num;
	        }

	        staticCount++;   // count total calls (shared)
	        instanceCount++; // count per-object calls

	        System.out.println("Generated: " + num +
	                " | Repeat Count: " + repeatCount +
	                " | StaticCount: " + staticCount +
	                " | InstanceCount: " + instanceCount);
	    }
	}

	public class StaticNonStaticDemo {
	    public static void main(String[] args) {
	        NumberGenerator ng1 = new NumberGenerator();
	        NumberGenerator ng2 = new NumberGenerator();

	        System.out.println("---- Object 1 ----");
	        for (int i = 0; i < 5; i++) {
	            ng1.generateRandom();
	        }

	        System.out.println("---- Object 2 ----");
	        for (int i = 0; i < 5; i++) {
	            ng2.generateRandom();
	        }
	    }
	}
