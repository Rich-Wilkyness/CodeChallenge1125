

Fetch recipes → save locally → view ingredients

Store recipe title + cuisine + image in Room
- store image in Room db as ByteArray? 

MVVM + StateFlow
- define State data class for UI state

Screen 1: List of recipes
Screen 2: Detail screen (ingredients list)

Combine cached + network data
- move network -> room db -> ui
- don't fetch network directly to ui

Retrofit, Room, Compose, Compose Navigation


Example  recipe object:
https://dummyjson.com/recipes
recipes [
    {
        "id": 1,
        "name": "Classic Margherita Pizza",
        "ingredients": [
            "Pizza dough",
            "Tomato sauce",
            "Fresh mozzarella cheese",
            "Fresh basil leaves",
            "Olive oil",
            "Salt and pepper to taste"
        ],
        "instructions": [
            "Preheat the oven to 475°F (245°C).",
            "Roll out the pizza dough and spread tomato sauce evenly.",
            "Top with slices of fresh mozzarella and fresh basil leaves.",
            "Drizzle with olive oil and season with salt and pepper.",
            "Bake in the preheated oven for 12-15 minutes or until the crust is golden brown.",
            "Slice and serve hot."
        ],
        "prepTimeMinutes": 20,
        "cookTimeMinutes": 15,
        "servings": 4,
        "difficulty": "Easy",
        "cuisine": "Italian",
        "caloriesPerServing": 300,
        "tags": [
            "Pizza",
            "Italian"
        ],
        "userId": 166,
        "image": "https://cdn.dummyjson.com/recipe-images/1.webp",
        "rating": 4.6,
        "reviewCount": 98,
        "mealType": [
            "Dinner"
        ]
    }
]