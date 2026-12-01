(HW1)

Part A Python:

Python doesn't have private constructors, so a singleton would not be possible to be fully enforced. I have __instance for name mangling but anyone can still call the constructor and make another object before get_instance() is called.

Part B

There is a disadvantage as with @log I had to change the AdminUser code itself, but with the pattern (like LoggingUser in Java) you don't have to touch AdminUser, which would be important if the class is from a library that you're not allowed to change anything. @log also makes every AdminUser object log, but pattern would let you pick what can get logged.