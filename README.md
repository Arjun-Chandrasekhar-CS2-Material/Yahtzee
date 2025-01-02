# Abstract Data Types (ADTs)

In this lab we will explore the concept of Abstract Data Types (ADTs) and data structures. An ADT is a blueprint that specifies what actions the data structure ought to be able to carry out, without specifying how those actions will be carried out. A data structure is an implementation of a specific ADT; it implements all of the desired actions. Note that different data structures can implement the same ADT; they simply differ in what implementation choices they make to achieve the actions that the ADT requires them to be able to perform.

One data structure that you are already familiar with is a String. We will pretend that we don't actually know anything about Java's built-in String data type, and instead treat it like an ADT. We will work with an ADT called the CustomString.

Take a look at the class `CustomString.java`. It specifies all of the actions that a CustomString must be able to carry out. Hopefully you will recognize all of these methods - they are same as some of Java's built-in String methods.

## Code to Write

In the `src/main/java/CustomString` folder there are two classes that you need to fill in: `ArrayCustomString.java` and `ArrayListCustomString.java`. All of the constructors and methods that you need to fill in have javadoc comments explaining what each method should do. The main difference between these two classes is that one of them uses a `char[]` to hold the characters of the String, and one of them uses an `ArrayList<Character>`. This means that the way you implement each method will be different the two classes - but at the end of the day, the method should produce the correct output for a desired input regardless of implementation details.

This is a preview of a lot of what we will study in this class. We will learn about an ADT, explore different ways to implement the ADT, and compare the benefits and drawbacks of each approach.

## Unit Testing

To test the functionality of your code, type the following in the console and press enter:
```
gradle test
```

## Running Without Unit Testing

Sometimes a test won't pass, and you don't understand why. In these situations, it can be helpful to run the code without testing it.
Perhaps you want to add print statements to the code that output the values of variables for the sake of troubleshooting. There is a
`main` method inside of the class `CustomStringMain.java` that is empty. You can add any code here that you want. In order to compile and run that main method in the terminal, execute this command:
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
