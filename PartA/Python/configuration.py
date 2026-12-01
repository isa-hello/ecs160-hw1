class Configuration:
    __instance = None

    def __init__(self):
        if Configuration.__instance != None:
            raise Exception("Configuration already exists.")

        self.appName = "ECS160-HW1"
        self.logLevel = "INFO"
        self.maxConnections = 32
        self.debugMode = True

    @staticmethod
    def get_instance():
        if Configuration.__instance is None:
            Configuration.__instance = Configuration()
        return Configuration.__instance