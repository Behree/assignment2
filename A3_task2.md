# Assignment 3, Task 2: MVC

## Question 1
Which deviations from the MVC ideal can you identify in the original user interface? What should have been smarter, dumber or thinner?

The original code broke MVC in six places: the controller did the model's work, and the view knew too much.

1. The controller (should have been thinner):
   Before, the controller did everything: it checked the walls, it did checks on the view, and it
   controlled almost everything. It was even connected to the new cars, and this broke the OCP
   principle. So the controller had taken the role of the model, which is a violation.
2. The model and the cars (should have been smarter):
   The cars were dumb because they had no rule about the walls. The model (which is the
   smartest) should take this role, and it should not depend on anyone, neither the view nor the
   controller.
3. The view (should have been dumber):
   The view knew the pictures of the cars, Volvo and Saab, and this makes it smart, but we want it
   dumb, which means it only shows things.The view also kept the positions of the cars, which is the model's job →
   every new car means changing the view.

4. Wall check: a model rule that took the picture size from the view (frame.drawPanel.volvoImage.getWidth()), and used the Volvo size for the Saab too.

5. Timer: it was in the controller, but it isn't user input. It can't go in the model, because it's Swing. So it belongs in the Application.

6. Application and main: startup was mixed into the controller. The comment // Instance of this class shows main used to be there. M, V and C should be reusable like libraries; only the Application belongs to this program.

## Question 2
Which of these deviations did your new design in Assignment 2 address? Which did they not address?

A2 fixed who does what. It did not fix how the view finds out that the model changed.

Part 1: what our design fixed?:
Part 1 fixed who does what...
1. The controller did everything:
   Now there is a model that holds the rules, and the controller only translates the inputs into commands for the model.
2. The cars and the model were dumb:
   Now the model is smart: it is the brain that checks the walls and the cars.
3. The view knew the car types:
   Now the view uses a note (CarRenderState) that it reads the positions of the cars from.
4. The wall check took the picture size from the view:
   Now the wall check is separate, in the model.
   Note: the model now keeps the size of the area and the size of each car itself, so it no longer
   asks the view.
5. The Timer was in the controller:
   Now we put the Timer in the Application and removed it from the controller.
   The reason is that the Timer is not user input so it doesn't belong in the controller; and the
   model must not depend on Swing.
6. main and the startup were mixed with the controller:
   Now we separated main on its own in the Application.
   Note: the startup is also in the Application now (it creates the parts, connects them and starts
   the Timer); the controller has nothing to do with the startup.

Part 2: what our design did not fix?
Part 2 is about how the view finds out that the model changed. That part was not fixed...
1. Who tells the view to draw again?
   The one that calls refresh is CarApplication. Every 50 ms its Timer does two things:
   model.step() (the cars move), then view.refresh() (the picture is drawn again).
2. Which of the three ways from the lecture do we use?
   We follow option 2, but it is not the most suitable, because there is constant change.
   Small fix: in option 2 the controller changes the model and tells the view. In our design
   CarApplication does it, not the controller, but the idea is the same. Our cars move
   by themselves every 50 ms, so it doesn't fit well.
3. Adding a new view:
   If we want to add another view, we have to change CarApplication: which is against OCP.
   And maybe the render state.
4. The model can't announce a change:
   The model can't tell anyone that it changed. It doesn't know the views (that part is good), but it
   also has no way to announce a change. So someone outside (CarApplication) has to keep
   telling every view. 

## Question 3
Formulate a new design that is an improvement with respect to MVC, and update your UML diagram to reflect these changes.

Observer: the model announces its changes, and the views sign up to listen.

1. New interface `CarModelListener` with `onModelChanged()`, on the model side.

2. CarModel keeps `List<CarModelListener>`, has `addListener` and `removeListener`, and calls `notifyListeners()` at the end of `step()`.

3. CarView implements `CarModelListener`. `refresh()` is gone.

4. CarApplication: the Timer only calls `model.step()`, and main calls `model.addListener(view)`.

5. Better because: the model only knows the interface (DIP), and a new view is a new class plus one line (OCP).

6. UML: dashed line with a hollow triangle from CarView to the interface, and a solid arrow with * from CarModel to it. The changes are in blue.


UML:
![As3Task2UML.png](As3Task2UML.png) 