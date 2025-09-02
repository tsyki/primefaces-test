package org.primefaces.test;

import java.io.Serializable;

import jakarta.annotation.PostConstruct;
import jakarta.faces.component.UIInput;
import jakarta.faces.event.AjaxBehaviorEvent;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import lombok.Data;

@Data
@Named
@ViewScoped
public class TestView implements Serializable {

    @PostConstruct
    public void init() {
    }

    public void onDateChangeFrom(AjaxBehaviorEvent event) {
        System.out.println("onDateChangeFrom. newValue=" + ((UIInput)event.getComponent()).getValue());
    }
    
    public void onDateChangeTo(AjaxBehaviorEvent event) {
        System.out.println("onDateChangeTo. newValue=" + ((UIInput)event.getComponent()).getValue());
    }
}
