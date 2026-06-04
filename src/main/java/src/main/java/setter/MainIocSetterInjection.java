package src.main.java.setter;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainIocSetterInjection {
public static void main(String[] args) {
	ApplicationContext ac=new ClassPathXmlApplicationContext("SetterInjectionBean.xml");
	ConsolidatedIocSetter cios=ac.getBean(ConsolidatedIocSetter.class);
	String sv=cios.cValue();
	System.out.println(sv);
}
}
