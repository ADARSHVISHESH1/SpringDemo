package com.pack2;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

public interface ATM {
	void pay();
	
}
@Component
@Primary
class SBI implements ATM{
	@Override
	public void pay() {
		System.out.println("Paid by SBI-Card");
	}
}
@Component
class ICICI implements ATM{
	@Override
	public void pay() {
		System.out.println("Paid by ICICI-Card");
	}
}
@Component
class card{
	@Autowired
	ATM a;

	public ATM getA() {
		return a;
	}

	public void setA(ATM a) {
		this.a = a;
	}
	public void payment() {
		a.pay();
	}
	
}