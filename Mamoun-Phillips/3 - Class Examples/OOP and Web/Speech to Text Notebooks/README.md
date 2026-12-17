# Speech to Text Notebooks

| Notebook | What it does |
| --- | --- |
| [Testing recording Mamoun1.ipynb](Testing%20recording%20Mamoun1.ipynb) | Lists every microphone with its Device ID, then records 5 seconds to `my_voice.wav`. Run this first to find your microphone's ID. |
| [Mamoun S2T Example-1.ipynb](Mamoun%20S2T%20Example-1.ipynb) | Listens on the default microphone, turns the speech into text, and prints it. Type **Q** to stop. |
| [Mamoun S2T Example-v2.ipynb](Mamoun%20S2T%20Example-v2.ipynb) | Same, but uses the microphone set in `MICROPHONE_ID` and stops waiting after a timeout. |

The handout [Python Speech-to-Text application without a GUI.pdf](Python%20Speech-to-Text%20application%20without%20a%20GUI.pdf) explains the program.

<!-- vscode-run:start -->
## Run

Open a notebook, pick the **.venv** kernel (top right), and click **Run All**. They need a microphone (allow VS Code to use it), and the speech-to-text ones need internet. One-time setup, in the terminal from the CSC-20 folder:

```sh
python3 -m venv .venv
source .venv/bin/activate
pip install -r requirements.txt
brew install portaudio
pip install PyAudio
```
<!-- vscode-run:end -->
