package com.app.model;

import java.util.Locale;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.oxm.Marshaller;
import org.springframework.web.servlet.View;
import org.springframework.web.servlet.ViewResolver;
import org.springframework.web.servlet.view.xml.MarshallingView;

public class Jaxb2MarshallingXmlViewResolver implements ViewResolver{
	public Marshaller marsh;
	 
    @Autowired
    public Jaxb2MarshallingXmlViewResolver(Marshaller marshaller) {
        this.marsh = marshaller;
    }
	@Override

    public View resolveViewName(String viewName, Locale locale) throws Exception {
        MarshallingView view = new MarshallingView();
        view.setMarshaller(marsh);
        return view;
    }

}
