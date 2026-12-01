import functools

def log(func):
    @functools.wraps(func)
    def wrapper(self, *args):
        # bulid the part inside the parentheses
        arg_text = ""
        for arg in args:
            if arg_text != "":
                arg_text = arg_text + ", "
            arg_text = arg_text + '"' + str(arg) + '"'

        print("[LOG] AdminUser." + func.__name__ + "(" + arg_text + ")")
        return func(self, *args) # run method
    return wrapper
class User():
    def get_name(self):
        pass

    def get_email(self):
        pass

    def set_email(self, email):
        pass


class AdminUser(User):
    def __init__(self, name, email):
        self._name = name
        self._email = email

    @log
    def get_name(self):
        return self._name

    @log
    def get_email(self):
        return self._email

    @log
    def set_email(self, email):
        self._email = email
