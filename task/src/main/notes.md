Enter task details

Validate the input

Navigate to a summary screen showing the task


## SCREEN 1 — Add Task Screen
### UI Requirements
- Title text: “Add New Task”
- TextField: Task Name
- TextField: Estimated Time (minutes) → numeric only
- Button: “Save Task”

- Error message text (shown only if validation fails)

### Layout Rules:
- Use Column
- Add spacing using Spacer
- Align content neatly (padding required)

### Validation Rules:
- Task Name cannot be empty
- Time must be a positive number

- If validation fails:
  - Show error message in red
  - Do not navigate
- If validation passes:
  - Navigate to Screen 2

## ===SCREEN 2 — Task Summary Screen
### UI Requirements
Title text: “Task Summary”
Display:
Task Name
Estimated Time
Button: “Back”

Navigation:
Back button should return to Add Task Screen
Navigation Rules
Use Jetpack Compose Navigation

Routes:
"addTask"
"summary/{taskName}/{time}"