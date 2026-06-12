# Assignment 7

## Activity Log Analyzer in Python

This assignment implements an activity log analyzer using Python built-in containers.

Each activity record contains:

- user
- action
- duration

Here, user represents the roll number of a student, action represents online activity such as apps or websites visited, and duration represents screen time for that activity.

## File

- activity_log_analyzer.py

## Functions Implemented

python def total_time_per_user(logs: list[dict]) -> dict[str, float] def most_active_users(logs: list[dict], k: int) -> list[str] def unique_actions(logs: list[dict]) -> set[str] 

## Concepts Used

- dict
- set
- list
- Comprehensions
- sorted() with key
- Type annotations
- reduce()

## Program Features

- Stores activity records using a list of dictionaries.
- Computes total screen time for each user.
- Finds the top K most active users.
- Displays all unique online activities.
- Uses type-safe function annotations.
- Performs complexity analysis.

## How to Run

bash python3 activity_log_analyzer.py 

## Complexity Analysis

### 1. Time Complexity for Computing Top K Users

The time complexity is:

text O(n + u log u) 

Where:

- n = number of activity logs
- u = number of unique users

Computing total time per user takes O(n). Sorting the users by total activity time takes O(u log u).

### 2. Space Complexity of Storing Intermediate Results

The space complexity is:

text O(u + a) 

Where:

- u = number of unique users
- a = number of unique actions

The dictionary stores total time for each unique user, and the set stores all unique actions.
