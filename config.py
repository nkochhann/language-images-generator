from pathlib import Path

# Configurações visuais
# Fonte embutida no projeto (não precisa estar instalada no sistema)
FONT_NAME = str(Path(__file__).parent / "fonts" / "JetBrainsMonoNLNerdFontMono-Regular.ttf")
FONT_SIZE = 16
IMAGE_PADDING = 20

# Resize as imagens para 640px por 640px
TRANSFORM_SIZE = (640, 640)