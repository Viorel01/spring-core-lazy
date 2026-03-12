package pixel.academy.spring_core_ioc.rest.common;

import org.springframework.stereotype.Component;

@Component
public class FrenchChef implements Chef {

    public FrenchChef() {
        System.out.println("In constructor: "  + getClass().getSimpleName());
    }

    @Override
    public String getDailyRecipe() {
        return "Preparez un Beuf Bourguignon avec vin rouge et herbes";
    }
}
