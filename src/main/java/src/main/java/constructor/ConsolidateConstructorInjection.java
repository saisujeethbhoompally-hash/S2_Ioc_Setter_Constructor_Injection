package src.main.java.constructor;

public class ConsolidateConstructorInjection {
private IIocConstructorInjection iioci;
ConsolidateConstructorInjection(IIocConstructorInjection iioci){
	this.iioci=iioci;
}
public void cInjection() {
	String cv=iioci.constructValue();
	System.out.println(cv);
}
}
