# **Observer**

_Is there any place where you are already using this pattern, whether intentionally or not?_ 
Yes, unintentionally through Java Swing. Both the "Timer" and the buttons in "CarView" use "ActionListener".

_Which design problems did you solve by using it?_
Swing components like "Timer" and "JButton" do not need to know anything about classes. They just notify their listeners when something happens. (Button click or a tick)

_Is there any place where you can improve your design by using this pattern? Which design problems would you solve by using it? If not, why would your design not be improved by using it?_
We can use the Observer pattern between "CarModel" and "CarView":
- Create a "CarModelListener" interface with the method "onModelChanged()".
- "CarModel" keeps a list of listeners and has "addListener()", "removeListener()", and calls "notifyListeners()" at the end of step().
- "CarView" implements "CarModelListener" and redraws itself whenever "onModelChanged()" is called.
- In "CarApplication", "main" registers the view using "model.addListener(view)", and the "Timer" only needs to call "model.step()".

Problems solved:
- "CarApplication" no longer has to manually tell the view to refresh every 50 milliseconds.
- "CarModel" stays independent of "CarView" and Swing because it only knows the "CarModelListener" interface.
- We can easily add new views later without changing "CarModel" - just a new class plus one line ("model.addListener(newView)") in "CarApplication" (Open closed principle).

# **Factory (Method)**

_Is there any place where you are already using this pattern, whether intentionally or not?_
No. Cars are created directly with "new Volvo240()", "new Saab95()" in "CarApplication".

_Where can we improve our design with it?_
We can create a "CarFactory" class with methods like "createVolvo240()", "createSaab95()" etc.

Problems solved:
- "CarApplication" (and "CarModel" when we add the "Add car" button in Task 5) no longer needs to depend directly on car classes - it only works with "Car" and "CarFactory".
- All creation logic is collected in one place. (SRP)
- Much easier to add new car types later without changing code in multiple places (OCP).

# **Bridge**

_Is there any place where you are already using this pattern, whether intentionally or not?_
No. Our car classes use inheritance, and the view only reads car positions through "CarRenderState", not through separate hierarchies connected by a bridge.

_Is there any place where you can improve your design by using this pattern? If not, why would your design not be improved by using it?_
No, using the Bridge pattern would not improve our design.

Why not:
- Bridge is useful when you have two different dimensions that both grow (for example, many car types and many different engine types).
- In our project, we only have one GUI (Swing) and a small number of car types.
- Adding Bridge here would only create complex problems and unnecessary lines of code.

UML: ![Assignment 3 Task 3 UML](A3task3UML.webp)