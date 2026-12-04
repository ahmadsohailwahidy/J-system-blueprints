What is the benifits of Command Design Pattern?

- Decoupling
For example: details of devices and actions are separeted from invoker

- Flexibilty
We can change the behavior of an object by delegating it to a different command

- Easy Extention
In simple word for a new operation we add a concerete command without changing any line of invoker

- Support Powerful features like Macro, Undo/Redo, Logging and Scheduling



What is the pruposes of Task Scheduling Service?
A task scheduling service can perform a command in a specific data, or time or even every hour without knowing what is the command information



What is the Undo/Redo funciton?
Every action store in a list and every action has execution method and return method. A pointer specify the last performed action. Undo returns the current action and pointer moves one step back, Redo moves one step forward and perform the action

Then what is Macro?
Macro records and executes several action in one command



When Command Desgin Pattern is not useful?
In a simple program that do one or two simple and static action like add() or subtract(), making individual classes for each action it creates more unnecessary complexity. 