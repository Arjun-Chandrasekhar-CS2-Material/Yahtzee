# Yahtzee

In this project you will write Java code to simulate the game of Yahtzee. This project will serve as a review of what you learned in CS 1, and way to gauge your preparedness for CS 2.

Here is the [project writeup](https://docs.google.com/document/d/1EIpxgfEyJ_8zET8LN_iE-k_DyEztA5jq032KVm34RkU/edit?usp=sharing).

## Code to Write

You will need to fill in the methods in the `Die` class and the `Yahtzee` class. You will also need to fill in the `main` method of the `YahtzeeGame` class. The code that you need to write is described in the project writeup, as well as the javadoc comments.

## Unit Testing

To test the functionality of your code, type the following in the console and press enter:
```
gradle test
```

## Running Without Unit Testing

Sometimes a test won't pass, and you don't understand why. In these situations, it can be helpful to run the code without testing it.
Perhaps you want to add print statements to the code that output the values of variables for the sake of troubleshooting. There is a
`main` method inside of the class `YahtzeeGame.java` that is empty. You can add any code here that you want. In order to compile and run that main method in the terminal, execute this command:
```
bash run.bash
```
This command still uses `gradle`, so you'll see a message about the build succeeding before seeing any output from your
code. Of course, this assumes your code has no syntax errors and successfully compiles. It cannot run if it cannot compile.

## Saving your work

Changes to files in a GitHub codespace are saved within that codespace automatically, but they are not saved to your repository automatically. You will only be able to see the changes in the codespace itself and not within the associated repository, but codespaces eventually get deleted after being inactive for too long. To save your work permanently, you need to commit and push your changes using command line `git` commands. This will present a bit of a technical hurdle, but hopefully you will become used to it in time.

You will learn a lot about using GitHub in future classes, but for this one you simply need to know some basic commands to get by. Whenever you want to save your work and save your most up-to-date changes to your GitHub repo, execute the following sequence of three commands by typing them in the terminal and pressing enter after each one.

```
git add *
git commit -m "Updated code"
git push
```

If these three commands do not all succeed, then your code is not in the repository yet. If any of these commands give errors indicating that the code cannot be added, committed, or pushed, then let me know so that I can help.
