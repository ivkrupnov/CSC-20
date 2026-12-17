# Web Services - Client and Servers (OOP Web Application Concepts)

| Canvas item | What it covers |
| --- | --- |
| [Java Application to Call a Web Service Using GET and POST-1.pdf](Java%20Application%20to%20Call%20a%20Web%20Service%20Using%20GET%20and%20POST-1.pdf) | Follow a Java request from the client to a web service and back. |
| [Python_Flask_Server](CSC20_Web_Services/Python_Flask_Server/) | Add two numbers in Flask and return the sum and comment as JSON. |
| [Java_Client](CSC20_Web_Services/Java_Client/) | Send the same inputs as GET query parameters and a POST JSON body. |
| [Java_Local_Function](Java_Local_Function/) | Call a Java method directly to add 10 and 20 without starting a server. |
| [Java_SpringBoot_Server](Java_SpringBoot_Server/) | Handle GET and POST at `/add` with a Java Spring Boot controller. |
| [TypeScript_Node_Express_Server](TypeScript_Node_Express_Server/) | Validate the inputs and return the result from an Express server. |
| [Run the Java Client against any of the Servers for Web Services](CSC20_Web_Services/) | Run the Java client with Flask in VS Code and compare both responses with the saved output. |
| [Adding2NumbersWith Message.ipynb](Adding2NumbersWith%20Message.ipynb) | Run a separate Flask endpoint that returns the sum and a timestamped message. |
| [request.json](request.json) | Send 7, 2, and `Hello!` to the notebook. The expected answer is 9. |
| [slides13 Maps Set Hash TreeSet and TreeMap slides13.pptx-1.pdf](../../5%20-%20Slides%20and%20PDFs/slides13%20Maps%20Set%20Hash%20TreeSet%20and%20TreeMap%20slides13.pptx-1.pdf) | Review sets, maps, and how Java implements them with hash tables and trees. |
| [Convolutions CSC 20- CSC 130 .pdf](../../5%20-%20Slides%20and%20PDFs/Convolutions%20CSC%2020-%20CSC%20130%20.pdf) | Trace a 2 × 2 filter across a 5 × 5 matrix with a stride of 1. |

## Running the examples

**Java client** — Start one server at a time on port `3000`. The client sends `firstNumber`, `secondNumber`, and `comment` to `/add`. Both requests should return HTTP 200, a sum of 30, and the original comment. The [VS Code workspace](CSC20_Web_Services/CSC20.code-workspace) includes the client and Flask server used in the [recorded run](CSC20_Web_Services/execution-output.txt).

**Notebook** — Run the Flask cell, then send [request.json](request.json) from this folder in a separate terminal. This endpoint uses port `5000` and accepts `number1`, `number2`, and `message`.

```sh
curl --json @request.json http://127.0.0.1:5000/add
```
