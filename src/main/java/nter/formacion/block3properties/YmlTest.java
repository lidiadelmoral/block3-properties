package nter.formacion.block3properties;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.EnvironmentAware;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

@Component
public class YmlTest implements EnvironmentAware, CommandLineRunner {
    public String myUrl;
    @Value("${MYURL2:NO_tengo_valor}")
    public String myUrl2;
    @Override
    public void run(String... args) throws Exception {
        System.out.println("Mi url es: " + this.myUrl);
        System.out.println("La segunda url es: " + myUrl2);
    }

    @Override
    public void setEnvironment(Environment environment) {
    this.myUrl = environment.getProperty("MYURL");
    }
}
