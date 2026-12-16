# Speech2TextPython OOP Example Mamoun

| Notebook | What it does |
| --- | --- |
| [Testing recording Mamoun1.ipynb](Testing%20recording%20Mamoun1.ipynb) | Lists audio input devices and records 5 seconds to `my_voice.wav` |
| [Mamoun S2T Example-1.ipynb](Mamoun%20S2T%20Example-1.ipynb) | Speech to text with the default microphone |
| [Mamoun S2T Example-v2.ipynb](Mamoun%20S2T%20Example-v2.ipynb) | Speech to text with a chosen microphone, timeouts, and more error handling |

The same three notebooks are also in folder 19.

<!-- vscode-run:start -->
## Run in VS Code

1. Install the **Python** and **Jupyter** extensions. Then install the libraries in the terminal: `pip install SpeechRecognition PyAudio` (on macOS run `brew install portaudio` first if PyAudio fails).
2. **File > Open Folder...** and open this folder.
3. Open `Testing recording Mamoun1.ipynb`, choose a Python 3 kernel, and run the first cell to list the microphones. Note your microphone's **Device ID**.
4. Set `DEVICE_ID` (in the second cell) and `MICROPHONE_ID` (in `Mamoun S2T Example-v2.ipynb`) to that ID.
5. Run `Mamoun S2T Example-v2.ipynb` (or `Mamoun S2T Example-1.ipynb` for the default microphone). Speak when it says **Speak now...**. Type **Q** in the input box at the top of VS Code to quit.

Allow VS Code to use the microphone when macOS asks. Speech recognition uses Google's web API, so it needs an internet connection.

See also the [VS Code guide](../../VSCODE_GUIDE.md).
<!-- vscode-run:end -->
