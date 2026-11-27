class ListTheme():
    def __init__(self, language, list = []):
        self.list = list
        self.language = language

    def add(self, path):
        self.list.append(path)