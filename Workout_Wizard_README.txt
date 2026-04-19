Workout Wizard

Overview:
Workout Wizard is a Java-based fitness application designed to help users (ages 18–29) quickly generate personalized workout plans. Users input basic information and receive a structured routine based on their selected intensity level.

Purpose:
- Reduce confusion when starting a workout plan
- Promote consistency and healthier habits
- Provide beginner-to-advanced workout options
- Practice Java programming concepts (OOP, ArrayLists, input/output)

Features:
- User input system (Name, Age, Weight, Workout Plan)
- Multiple workout intensity levels:
  L – Low Intensity
  M – Moderate Intensity
  I – Intense
  C – Custom
- Predefined workout plans with exercises and reps
- Custom workout builder
- Simple and beginner-friendly interface

Technologies Used:
- Java
- ArrayList
- Scanner (user input)
- Object-Oriented Programming (Inheritance & Classes)

Program Structure:
Parent Class:
- Workout

Child Classes:
- LowWorkout
- ModerateWorkout
- IntenseWorkout
- CustomWorkout

Inputs:
- Name
- Age
- Weight
- Workout Plan Choice (L, M, I, C)

Outputs:
- Workout type
- Purpose of the workout
- List of exercises
- Repetition counts

Example Workouts:

Low Intensity:
- Mile Walk (0.5 mile)
- Pushups (10 reps)
- Sit-ups (10 reps)
- Jumping Jacks (20 reps)

Moderate Intensity:
- Mile Walk (1 mile)
- Bench Press (3 x 8)
- Dumbbells (3 x 10)

Intense:
- Mile Run (1–2 miles)
- Bench Press (4 x 6 heavy)
- Leg Press (4 x 10)

Custom:
- User-defined reps, sets, and distances

Team:
- JJ – Input/Output & program flow
- Ron – Logic and conditions
- McCarty – Debugging and workout plans

Limitations:
- Data is not saved (resets after each run)
- Console-based program
- Limited input validation

Future Improvements:
- Add data saving (file or database)
- Build a GUI (JavaFX or Swing)
- Add progress tracking
- Expand workout categories

How to Run:
1. Open the project in a Java IDE
2. Run FitnessMenu.java
3. Follow on-screen prompts

License:
This project is for educational purposes.
