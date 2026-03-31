package com.nt;

public class BootProj04ValueAnnotationSpelApplication {
public static <ApplictionContext> void main(String[] args) {
	ApplictionContext ctx=SpringAppliction.run(BootProj04valueAnnotationSpelAppliction.class,Hotel hotel=ctx.getBean("hotel",Hotel.class);
	System.out.println(hotel);
	
	((ConfigurableApplictionContext)ctx).close();
	
}
}
