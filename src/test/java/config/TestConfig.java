package config;

import org.aeonbits.owner.Config;

@Config.LoadPolicy(Config.LoadType.MERGE)
@Config.Sources({
        "system:properties",
        "classpath:config/${env}.properties",
        "classpath:config/default.properties",
})
public interface TestConfig extends Config {

    @DefaultValue("https://autotests.ai/stack/backend-java-spring/frontend-typescript-react")
    String baseUrl();

    @DefaultValue("chrome")
    String browser();

    @DefaultValue("1920x1080")
    String browserSize();

    @DefaultValue("false")
    boolean headless();

    @DefaultValue("5000")
    long timeout();

    @DefaultValue("true")
    boolean enableVnc();

    @DefaultValue("true")
    boolean enableVideo();

    @DefaultValue("true")
    boolean enableLog();

    @DefaultValue("true")
    boolean enableHar();

}
