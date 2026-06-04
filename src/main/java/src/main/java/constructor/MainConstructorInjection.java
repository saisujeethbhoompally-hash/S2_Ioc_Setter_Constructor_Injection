package src.main.java.constructor;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainConstructorInjection {
public static void main(String[] args) {
	ApplicationContext ac=new ClassPathXmlApplicationContext("ConstructorInjectionBean.xml");
	ConsolidateConstructorInjection cci=ac.getBean(ConsolidateConstructorInjection.class);
	cci.cInjection();
}
}
