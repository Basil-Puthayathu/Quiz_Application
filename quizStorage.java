public class quizStorage {




    //----------------------All questions answer and options are stored here---------------

    static String[] arraysQuestions = {
            "What is an array in Java?",
            "What is the index of the first element in an array?",
            "Which symbol is used to declare an array in Java?",
            "Which of the following correctly declares an integer array?",
            "What will be the length of the following array? int arr[] = new int[5];",
            "Which method/property is used to get the length of an array?",
            "Which loop is commonly used to access array elements?",
            "What happens if you access an index outside the array size?",
            "Which keyword is used to create an array object?",
            "Arrays in Java are stored in:"
    };

static String[][] arraysOptions = {
    {"A. A collection of different data types", "B. A collection of elements of the same type", "C. A loop structure", "D. A conditional statement"},
    {"A. 1", "B. -1", "C. 0", "D. 10"},
    {"A. ()", "B. {}", "C. []", "D. <>"},
    {"A. int arr[];", "B. array int arr;", "C. arr int[];", "D. int (arr);"},
    {"A. 4", "B. 5", "C. 6", "D. 10"},
    {"A. length()", "B. size()", "C. length", "D. getLength()"},
    {"A. while loop", "B. for loop", "C. do-while loop", "D. All of the above"},
    {"A. Program stops", "B. ArrayIndexOutOfBoundsException occurs", "C. Compiler error", "D. Nothing happens"},
    {"A. create", "B. new", "C. make", "D. array"},
    {"A. Stack memory", "B. Heap memory", "C. CPU register", "D. Disk memory"}
};

    static char[] arraysAnswers = {'B', 'C', 'C', 'A', 'B', 'C', 'D', 'B', 'B', 'B'};
    // LOOPS *************************
    static String[] loopsQuestions = {
            "What is the purpose of loops in programming?",
            "Which loop checks the condition before executing the body?",
            "Which loop executes at least once even if the condition is false?",
            "Which keyword is used to exit a loop?",
            "Which keyword skips the current iteration and moves to the next one?",
            "Which loop is commonly used when the number of iterations is known?",
            "Which of the following is a valid loop structure in Java?",
            "An infinite loop occurs when:",
            "Which loop is best for menu-driven programs?",
            "Which statement is used to repeat a block of code?"
    };

    static String[][] loopsOptions = {
    {"A. To store data", "B. To repeat a set of instructions", "C. To declare variables", "D. To define classes"},
    {"A. do-while loop", "B. for loop", "C. while loop", "D. Both B and C"},
    {"A. while loop", "B. do-while loop", "C. for loop", "D. switch statement"},
    {"A. stop", "B. break", "C. end", "D. continue"},
    {"A. break", "B. skip", "C. continue", "D. pass"},
    {"A. while loop", "B. do-while loop", "C. for loop", "D. switch loop"},
    {"A. for", "B. while", "C. do-while", "D. All of the above"},
    {"A. Condition never becomes false", "B. Condition becomes false", "C. Loop runs once", "D. Program ends"},
    {"A. if loop", "B. while loop", "C. switch loop", "D. class loop"},
    {"A. condition", "B. loop", "C. variable", "D. object"}
};

    static char[] loopsAnswers = {'B', 'D', 'B', 'B', 'C', 'C', 'D', 'A', 'B', 'B'};

    // CONDITIONAL STATEMENTS QUESTIONS ***************************+
    static String[] condQuestions = {
            "Conditional statements are used to:",
            "Which keyword is used for decision making?",
            "Which statement provides multiple conditions?",
            "Which statement is used to select one option from many choices?",
            "What symbol is used for equality comparison?",
            "Which operator represents 'not equal to'?",
            "Which logical operator means 'AND'?",
            "Which logical operator means 'OR'?",
            "Which block executes when the condition in an if statement is false?",
            "Which statement structure is correct?"
    };

    static String[][] condOptions = {
    {"A. Store data", "B. Make decisions in a program", "C. Repeat instructions", "D. Declare variables"},
    {"A. loop", "B. if", "C. class", "D. new"},
    {"A. if statement", "B. if-else statement", "C. else-if ladder", "D. loop statement"},
    {"A. if", "B. switch", "C. loop", "D. array"},
    {"A. =", "B. ==", "C. !=", "D. <>"},
    {"A. ==", "B. !=", "C. >=", "D. <="},
    {"A. &&", "B. ||", "C. !", "D. =="},
    {"A. &&", "B. ||", "C. !", "D. =="},
    {"A. if block", "B. else block", "C. loop block", "D. array block"},
    {"A. if(condition){ }", "B. if condition", "C. if{}", "D. condition if"}
};
    static char[] condAnswers = {'B', 'B', 'C', 'B', 'B', 'B', 'A', 'B', 'B', 'A'};

    //  FUNCTIONS / METHODS QUESTIONS ************************
    static String[] funcQuestions = {
            "What is a function (method) in Java?",
            "Which keyword is used to define a method in Java?",
            "Which of the following is a correct method declaration?",
            "Which keyword is used to return a value from a method?",
            "What is the purpose of methods in programming?",
            "What is the name of the method that starts execution of a Java program?",
            "Which of the following is the correct main method signature?",
            "What are parameters in a method?",
            "A method that does not return any value uses which keyword?",
            "What is the process of calling a method called?"
    };

    static String[][] funcOptions = {
    {"A. A variable", "B. A block of code that performs a specific task", "C. A loop structure", "D. An array element"},
    {"A. function", "B. method", "C. void or return type", "D. define"},
    {"A. void display()", "B. display void()", "C. method display()", "D. function display()"},
    {"A. break", "B. continue", "C. return", "D. exit"},
    {"A. To repeat code", "B. To store data", "C. To organize code into reusable blocks", "D. To declare arrays"},
    {"A. run()", "B. start()", "C. main()", "D. begin()"},
    {"A. public static void main(String args[])", "B. main()", "C. void main", "D. public main()"},
    {"A. Variables passed to a method", "B. Loop conditions", "C. Array elements", "D. Output values"},
    {"A. null", "B. void", "C. empty", "D. static"},
    {"A. Method declaration", "B. Method execution", "C. Method invocation", "D. Method storage"}
};

    static char[] funcAnswers = {'B', 'C', 'A', 'C', 'C', 'C', 'A', 'A', 'B', 'C'};

    //  OOP QUESTIONS*************************
    static String[] oopQuestions = {
            "What does OOP stand for?",
            "Which concept allows objects to have properties and behavior?",
            "What is a class in Java?",
            "An object is:",
            "Which keyword is used to create an object in Java?",
            "Which of the following is an example of encapsulation?",
            "Inheritance allows a class to:",
            "Which keyword is used for inheritance in Java?",
            "Polymorphism means:",
            "Which concept hides internal implementation details?"
    };

    static String[][] oopOptions = {
    {"A. Object-Oriented Programming", "B. Object Operating Program", "C. Operational Object Programming", "D. Organized Object Program"},
    {"A. Looping", "B. Encapsulation", "C. Compilation", "D. Iteration"},
    {"A. A variable", "B. A blueprint for creating objects", "C. A loop structure", "D. A conditional statement"},
    {"A. A function", "B. An instance of a class", "C. A loop", "D. A compiler"},
    {"A. create", "B. object", "C. new", "D. make"},
    {"A. Storing data and methods in one class", "B. Repeating a loop", "C. Writing conditional statements", "D. Declaring arrays"},
    {"A. Repeat code", "B. Use properties and methods of another class", "C. Store arrays", "D. Perform loops"},
    {"A. inherit", "B. extend", "C. extends", "D. implement"},
    {"A. Many variables", "B. Many forms of a method or object", "C. Many loops", "D. Many classes"},
    {"A. Encapsulation", "B. Looping", "C. Iteration", "D. Compilation"}
};

    static char[] oopAnswers = {'A', 'B', 'B', 'B', 'C', 'A', 'B', 'C', 'B', 'A'};

}

