# Speech2TextPython OOP Example Mamoun

| Notebook | What it does |
| --- | --- |
| [Testing recording Mamoun1.ipynb](Testing%20recording%20Mamoun1.ipynb) | Lists audio input devices and records 5 seconds to `my_voice.wav` |
| [Mamoun S2T Example-1.ipynb](Mamoun%20S2T%20Example-1.ipynb) | Speech to text with the default microphone |
| [Mamoun S2T Example-v2.ipynb](Mamoun%20S2T%20Example-v2.ipynb) | Speech to text with a chosen microphone, timeouts, and more error handling |

The same three notebooks are also in folder 19.

<!-- vscode-run:start -->
## Run

Open the notebook, pick the **.venv** kernel (top right), and click **Run All**. Run `Testing recording Mamoun1.ipynb` first to find your microphone's **Device ID**, then set `DEVICE_ID` / `MICROPHONE_ID`. Needs a microphone and internet. One-time setup, from the CSC-20 folder:

```sh
python3 -m venv .venv
source .venv/bin/activate
pip install -r requirements.txt
brew install portaudio
pip install PyAudio
```
<!-- vscode-run:end -->
