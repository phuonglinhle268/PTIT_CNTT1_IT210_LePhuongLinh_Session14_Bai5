package org.example.java_web_session14_bai5;

import org.example.java_web_session14_bai5.ui.PaymentUI;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class JavaWebSession14Bai5Application {

    public static void main(String[] args) {

        SpringApplication.run(JavaWebSession14Bai5Application.class, args);
        new PaymentUI().start();
    }

}
