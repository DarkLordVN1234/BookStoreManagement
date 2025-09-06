package com.qlnv;

import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.core.io.ClassPathResource;

public class Main {
    public static void main(String[] args) {
        XmlBeanFactory factory = new XmlBeanFactory(new ClassPathResource("Beans.xml"));
        Person obj = (Person) factory.getBean("p1");
        int tiendien = obj.tinhTienDien();
        System.out.println("Tien dien la: " + tiendien);
    }
}