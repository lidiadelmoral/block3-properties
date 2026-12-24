package nter.formacion.block3properties;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.EnvironmentAware;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

@Component
public class PropertiesTest implements EnvironmentAware,CommandLineRunner {

    public String greeting;
    public int number;
    public String newProperty;


    @Override
    public void run(String... args) {
        System.out.println("El saludo es: "+ greeting);
        System.out.println("El número es: " + number);
        System.out.println("Nueva propiedad: "+ (newProperty!=null?newProperty:"new property no tiene valor"));
    }

    @Override
    public void setEnvironment(Environment environment) {
        this.greeting = environment.getProperty("greeting");
        this.number = Integer.parseInt(environment.getProperty("my.number"));
        this.newProperty = environment.getProperty("new.property");
    }
}
