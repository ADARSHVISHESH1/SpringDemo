package com.pack1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Person {

    String name = "Sonisha";
    int age = 24;

    public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	@Autowired
    Aadhar a;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Aadhar getA() {
        return a;
    }

    @Override
	public String toString() {
		return "Person [name=" + name + ", age=" + age + ", a=" + a + "]";
	}
}

@Component
class Aadhar {

    public String getAadhar() {
        return "2746-1110-8878";
    }
    @Override
    public String toString() {
        return getAadhar();
    }
}