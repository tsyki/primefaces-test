package org.primefaces.test;

import java.io.Serializable;

import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import lombok.Data;

@Data
@Named
@ViewScoped
public class TestView implements Serializable {

    private String radioValue;

    @PostConstruct
    public void init() {
    }

    public void onRadioChange() {
    	System.out.println("radio changed:" + radioValue);
    }
}
