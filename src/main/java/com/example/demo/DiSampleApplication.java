package com.example.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.example.demo.used.Greet;

@SpringBootApplication
public class DiSampleApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(DiSampleApplication.class, args);
	}
	
	
	
	private final Greet greet;
	
	public DiSampleApplication( Greet greet ) {
	  this.greet = greet;
	}
	
	
	
	@Override
	public void run( String... args ) throws Exception {
	  System.out.println( greet.greeting() );
	}

}
