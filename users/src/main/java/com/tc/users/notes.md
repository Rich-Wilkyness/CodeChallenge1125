API : https://jsonplaceholder.typicode.com/users

Build a simple Android application that fetches a list of users from a public REST API and displays them on the screen.
The app must handle loading, success, and error states gracefully.
Data Models (Mon)

## Create Kotlin data classes to map the API response.

Each user should display:
    Name
    Email
    City (from address object)

## REST API Call using Retrofit (Tue)

Configure Retrofit with:
    Base URL
    Gson Converter
    Create an API service interface

Configure a Repository to handle data operations
    Fetch the user list asynchronously

Configure ViewModel and Compose UI (Wed)
- SUCCESS
  - Display the users in a LazyColumn
  - Each list item should show:
    - Name (bold)
    - Email
    - City
- LOADING
  - Show a CircularProgressIndicator while loading
- ERROR
  - Show an error message if the API call fails


# Task 2
Rate-Limited Button Click Tracker

You are given a sequence of user button tap events in an iOS app.

Each tap event contains:

timestamp: Int (in seconds)

Task

Implement a function that counts only valid taps based on the rules below.

Rules

A tap is valid only if it occurs at least 2 seconds after the previous valid tap

The first tap is always valid

Invalid taps are ignored but do not reset the timer

Return the total number of valid taps
let taps = [1, 2, 3, 5, 6, 8]