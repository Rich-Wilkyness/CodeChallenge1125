
## NAVIGATION
- Two screens: Entry Form and Summary Screen
- Use Navigation Compose for screen transitions
- Routes:
  1. "entry"
  2. "summary/{name}/{duration}/{difficulty}/{calories}"


## SCREEN 1 — Fitness Entry Form
1. Enter a fitness log 
    - exercise name
    - duration
    - difficulty
2. Validate the inputs
    - exercise name: non-empty
    - duration: positive integer
    - difficulty: one of [Easy, Medium, Hard]

    
## SCREEN 2 — Summary Screen
Must display:
- Title: "Daily Summary"
- Exercise: <name>
- Duration: <minutes>
- Difficulty: <difficulty>
- Calories: <calculated value>
- Color-highlighted Calories:
  - Easy → Green
  - Medium → Orange
  - Hard → Red
- Include one button:
  - "Add Another Entry" → Navigate back to the form

### Calories Calculation
Calories Burned = duration * difficultyMultiplier

difficultyMultipliers:
Easy = 4
Medium = 6
Hard = 8
