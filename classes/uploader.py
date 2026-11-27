from roboflow import Roboflow

from dotenv import load_dotenv
import os
from pathlib import Path
import random

# load_dotenv()

EXTENSIONS = {".png"}
API_KEY = os.getenv("API_KEY")
WORKSPACE = os.getenv("WORKSPACE")
PROJECT = os.getenv("PROJECT")

class Uploader(Roboflow):
    def __init__(self):
        super()

        self.api_key = API_KEY
        self.project = None
        self.listthemes = []

        self.loadProject()

    def loadProject(self):
        self.project = self.workspace(WORKSPACE).project(PROJECT)

    def isSupportedExtension(self, suffix: str):
            return suffix in EXTENSIONS

    def uploadImage(self, image: Path, class_name: str, split: str):
        self.project.upload(
            image_path=str(image),
            annotation_path=class_name,
            split=split
        )

    def uploadImagesFromListThemes(self, languages):
        for language in languages:

            listthemes = [
                lt for lt in self.listthemes
                if lt.language == language
            ]

            if len(listthemes) == 0: continue

            random.shuffle(listthemes)

            train = listthemes[:10]
            valid = listthemes[10:12]
            test = listthemes[12:15]

            for split, group in [
                ("train", train),
                ("valid", valid),
                ("test", test)
            ]:
                for listtheme in group:
                    for path in listtheme.list:
                        self.uploadImage(
                            path,
                            listtheme.language,
                            split
                        )