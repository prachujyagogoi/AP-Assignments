# Assignment 5

## Question 5

Create a simple React component that maintains a list of todos using useState. Allow the user to add a todo and display all added todos on the screen.

## File

- `TodoList.jsx`

## Features

- Uses React `useState`
- Allows user to enter a todo
- Adds the todo to the list
- Displays all added todos on the screen

## How to Use

Import the component in your React app:

```jsx
import TodoList from "./TodoList";

function App() {
  return (
    <div>
      <TodoList />
    </div>
  );
}

export default App;
