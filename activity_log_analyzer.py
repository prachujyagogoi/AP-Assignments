from collections import defaultdict
from functools import reduce
from typing import Dict, List, Set


def total_time_per_user(logs: list[dict]) -> dict[str, float]:
    """
    Returns total activity time for each user.
    Uses reduce() to compute total activity time.
    """

    def add_duration(result: dict[str, float], log: dict) -> dict[str, float]:
        user = log["user"]
        duration = log["duration"]
        result[user] = result.get(user, 0.0) + duration
        return result

    return reduce(add_duration, logs, {})


def most_active_users(logs: list[dict], k: int) -> list[str]:
    """
    Returns top k users based on total activity time.
    Uses sorted() with key.
    """

    user_times = total_time_per_user(logs)

    sorted_users = sorted(
        user_times.items(),
        key=lambda item: item[1],
        reverse=True
    )

    return [user for user, time in sorted_users[:k]]


def unique_actions(logs: list[dict]) -> set[str]:
    """
    Returns all unique actions from the activity logs.
    Uses set comprehension.
    """

    return {log["action"] for log in logs}


def main() -> None:
    logs: list[dict] = [
        {"user": "101", "action": "YouTube", "duration": 2.5},
        {"user": "102", "action": "Instagram", "duration": 1.2},
        {"user": "101", "action": "Google", "duration": 1.0},
        {"user": "103", "action": "WhatsApp", "duration": 3.0},
        {"user": "102", "action": "YouTube", "duration": 2.0},
        {"user": "104", "action": "Chrome", "duration": 0.8},
        {"user": "103", "action": "Instagram", "duration": 1.5},
    ]

    print("Total Time Per User:")
    print(total_time_per_user(logs))

    print("\nMost Active Users:")
    print(most_active_users(logs, 2))

    print("\nUnique Actions:")
    print(unique_actions(logs))

    print("\nComplexity Analysis:")
    print("1. Time complexity for computing top K users: O(n + u log u)")
    print("   n = number of logs, u = number of unique users")
    print("2. Space complexity of intermediate results: O(u + a)")
    print("   u = unique users, a = unique actions")


if __name__ == "__main__":
    main()
