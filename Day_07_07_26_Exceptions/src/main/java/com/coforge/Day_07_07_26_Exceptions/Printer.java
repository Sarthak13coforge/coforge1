package com.coforge.Day_07_07_26_Exceptions;

import java.io.Closeable;
import java.io.IOException;

public class Printer implements Closeable{
	
	public void usePrinter() {
		// TODO Auto-generated method stub
		System.out.println("Printer is ready to use Start Printing....");

	}
	
	@Override
	public void close() throws IOException {
		// TODO Auto-generated method stub
		System.out.println("Printer Cloded by Tyr WITh Reources Automatickalluy");
		
	}

}
