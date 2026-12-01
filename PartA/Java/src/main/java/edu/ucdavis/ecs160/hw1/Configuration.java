package edu.ucdavis.ecs160.hw1;

public class Configuration {
    // hold one and only config object
    private static Configuration instance = null;

    private String appName;
    private String logLevel;
    private int maxConnections;
    private boolean debugMode;

    private Configuration(){
        appName = "ECS160-HW1";
        logLevel = "INFO";
        maxConnections = 32;
        debugMode = true;
    }

    public static Configuration getInstance(){
        if (instance == null){
            instance = new Configuration();
        }
        return instance;
    }
}