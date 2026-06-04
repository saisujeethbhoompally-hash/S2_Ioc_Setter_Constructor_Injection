package src.main.java.setter;

public class ConsolidatedIocSetter {
private IIocSetterInjection iocsi;
public IIocSetterInjection getIocsi() {
	return iocsi;
}
public void setIocsi(IIocSetterInjection iocsi) {
	this.iocsi=iocsi;
}
public String cValue() {
	iocsi.value();
	String St= "This is just for verifying IOC Setter Injection through Setter Injection";
	return St;
}
}
