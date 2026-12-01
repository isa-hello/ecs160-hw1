#include "Configuration.h"

Configuration* Configuration::instance = nullptr;

Configuration::Configuration(){
    appName = "ECS160-HW1";
    logLevel = "INFO";
    maxConnections = 32;
    debugMode = true;
}

Configuration& Configuration::getInstance(){
    if (instance == nullptr){
        instance = new Configuration();
    }
    return *instance;
}