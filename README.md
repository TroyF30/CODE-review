# Project #: Stardew Valley (Priority Queues)

* Author: Troy Fowers
* Class: CS321 Section #001
* Semester: SP 2026

## Overview

This program uses Max heaps and Priority queues to simulate the game Stardew Valley. Each node in the MaxHeap will 
contain a Task Object, so we can compare it to other tasks within the heapusing their assigned priority and the 
hours that they are created to properly set up the heap. When these Task objects are arranged, that represents 
the scheduling system that is like the day cycle in the Stardew Valley game.

## Reflection

This project was really fun. Having the Heap class written in pseudocode on the reading and in class was super helpful.
Something that went really well was getting the TaskGenerator class written and working enough to get the "smoke 
testing" done. The biggest problem I ran into regarding it however, was getting the output to match exactly what was 
expected in the run-tests.sh command. this is because i didn't fully understand what I was trying to see in the diff.txt's, 
because I thought that my output was resulting in two run through of each hour / day. It took me a good hour of tinkering
with the classes I wrote before I really looked at the diff.txt and realized that the < and > symbols on the sides 
represented the expected output and what I was outputting. 

Anopther problem I ran into was my Task.java file not having a toString method, which I didn't realize we needed until 
I got some outside help (more on that in Sources used). I also had a problem with my original compareTo logic, which I had 
to change in order to incorporate a check to make sure that the priority of the tasks I was comparing was not 0. After I 
completed that I was able to pass the given tests.

## Compiling and Using

To compile the code so it is ready, first open a terminal and change directories until in the directory containing the 
project files.

Once there, compile the files: Using 'javac [filenames]', or javac MyLifeInStardew.java. Doing just javac MyLifeInStardew.java 
should compile the rest of the necessary files, but if not, manually compile each file.

After compiling, .class files of the filenames should be created, which means that the compiling worked. 
Then, to use the MyLifeInStardew simulation, type - 
'java MyLifeInStardew [max-priority-level] [time-to-increment-priority] [total-simulation-time (in days)] [task-generation-probability] [seed-(optional)]' 
in the same terminal that you compiled in.

As an example:'java MyLifeInStardew 10 10 5 10 12345'

## Results 

$ ./run-tests.sh
===============================================================================
Running Test 1: java MyLifeInStardew 5 1 1 0.5 123
 ---- Test 1 output matches! ----
===============================================================================
Running Test 2: java MyLifeInStardew 10 1 5 0.5 1234
 ---- Test 2 output matches! ----
===============================================================================
Running Test 3: java MyLifeInStardew 10 1 5 0.75 -1234
 ---- Test 3 output matches! ----
===============================================================================
Running Test 4: java MyLifeInStardew 10 5 5 0.75 1
 ---- Test 4 output matches! ----
===============================================================================
Running Test 5: java MyLifeInStardew 100 1 10 0.9 123456789
 ---- Test 5 output matches! ----
===============================================================================
Running Test 6: java MyLifeInStardew 100 5 10 0.99 -12345
 ---- Test 6 output matches! ----
===============================================================================


## Sources used

The first source I used would be Reagan from the CS 321 class that I am in. We both had similar problems, and she was 
really helpful with explaining the problem that she had, as well as how she went about fixing it. She also helped me 
out with a couple of quesitons that i had regarding the getUnlucky method in the TaskGenerator.java. 

I also used ChatGPT to aid me in figuring out why my tests weren't working, even if in the end the help I was recieving wasn't correct, 
so I decided to scrap using it for the testing. I did have it look over my MaxHeapTest class to make sure that I wasn't accidently 
testing incorrect information, and it actually showed me that for a couple of my test cases I was using, I got my priority counts messed 
up so it wasn't returning the correct value when I would test the JUnit.

