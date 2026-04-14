package com.example.fooddeliveryapp.data.local

import com.example.fooddeliveryapp.data.model.AddOn
import com.example.fooddeliveryapp.data.model.Customization
import com.example.fooddeliveryapp.data.model.CustomizationOption
import com.example.fooddeliveryapp.data.model.DietaryType
import com.example.fooddeliveryapp.data.model.FoodItem

object FoodItemData {

    private val pizzaCustomization = Customization(
        name = "Size",
        options = listOf(
            CustomizationOption("Small (10\")", 0),
            CustomizationOption("Medium (12\")", 200),
            CustomizationOption("Large (14\")", 400)
        )
    )

    private val crustCustomization = Customization(
        name = "Crust",
        options = listOf(
            CustomizationOption("Thin Crust", 0),
            CustomizationOption("Regular", 0),
            CustomizationOption("Stuffed Crust", 200)
        )
    )

    private val burgerCustomization = Customization(
        name = "Size",
        options = listOf(
            CustomizationOption("Single", 0),
            CustomizationOption("Double", 300),
            CustomizationOption("Triple", 500)
        )
    )

    private val drinkSizeCustomization = Customization(
        name = "Size",
        options = listOf(
            CustomizationOption("Small", 0),
            CustomizationOption("Medium", 100),
            CustomizationOption("Large", 200)
        )
    )

    private val spiceLevelCustomization = Customization(
        name = "Spice Level",
        options = listOf(
            CustomizationOption("Mild", 0),
            CustomizationOption("Medium", 0),
            CustomizationOption("Hot", 0),
            CustomizationOption("Extra Hot", 0)
        )
    )

    private val pizzaAddOns = listOf(
        AddOn("Extra Cheese", 150),
        AddOn("Pepperoni", 200),
        AddOn("Mushrooms", 100),
        AddOn("Olives", 100),
        AddOn("Jalapeños", 75),
        AddOn("Bacon", 200)
    )

    private val burgerAddOns = listOf(
        AddOn("Extra Patty", 300),
        AddOn("Cheese", 100),
        AddOn("Bacon", 150),
        AddOn("Avocado", 200),
        AddOn("Fried Egg", 150),
        AddOn("Onion Rings", 125)
    )

    private val saladAddOns = listOf(
        AddOn("Grilled Chicken", 300),
        AddOn("Avocado", 200),
        AddOn("Feta Cheese", 150),
        AddOn("Croutons", 75),
        AddOn("Bacon Bits", 150)
    )

    val foodItems = listOf(
        FoodItem("p1", "Margherita Pizza", "Classic pizza with fresh mozzarella, tomatoes, and basil on our signature sauce", 1299, "https://images.unsplash.com/photo-1574071318508-1cdbab80d002?w=400", "Pizza", 4.7f, 234, 850, listOf("Gluten", "Dairy"), listOf(DietaryType.VEGETARIAN), "25-35 min", isPopular = true, isFeatured = true, customizations = listOf(pizzaCustomization, crustCustomization), addOns = pizzaAddOns),
        FoodItem("p2", "Pepperoni Feast", "Loaded with pepperoni slices, mozzarella, and our zesty marinara", 1499, "https://images.unsplash.com/photo-1628840042765-356cda07504e?w=400", "Pizza", 4.6f, 189, 980, listOf("Gluten", "Dairy"), emptyList(), "25-35 min", isPopular = true, customizations = listOf(pizzaCustomization, crustCustomization), addOns = pizzaAddOns),
        FoodItem("p3", "BBQ Chicken Pizza", "Smoky BBQ sauce, grilled chicken, red onions, and cilantro", 1599, "https://images.unsplash.com/photo-1565299624946-b28f40a0ae38?w=400", "Pizza", 4.5f, 156, 920, listOf("Gluten", "Dairy"), emptyList(), "25-35 min", isFeatured = true, customizations = listOf(pizzaCustomization, crustCustomization), addOns = pizzaAddOns),
        FoodItem("p4", "Veggie Supreme", "Bell peppers, mushrooms, olives, onions, and tomatoes", 1399, "https://images.unsplash.com/photo-1571407970349-bc81e7e96d47?w=400", "Pizza", 4.4f, 98, 780, listOf("Gluten", "Dairy"), listOf(DietaryType.VEGETARIAN), "25-35 min", customizations = listOf(pizzaCustomization, crustCustomization), addOns = pizzaAddOns),
        FoodItem("p5", "Hawaiian Paradise", "Ham, pineapple, and mozzarella with sweet chili drizzle", 1449, "https://images.unsplash.com/photo-1594007654729-407eedc4be65?w=400", "Pizza", 4.3f, 112, 870, listOf("Gluten", "Dairy"), emptyList(), "25-35 min", customizations = listOf(pizzaCustomization, crustCustomization), addOns = pizzaAddOns),
        FoodItem("p6", "Four Cheese", "Mozzarella, parmesan, gorgonzola, and ricotta", 1549, "https://images.unsplash.com/photo-1513104890138-7c749659a591?w=400", "Pizza", 4.8f, 201, 950, listOf("Gluten", "Dairy"), listOf(DietaryType.VEGETARIAN), "25-35 min", isPopular = true, isFeatured = true, customizations = listOf(pizzaCustomization, crustCustomization), addOns = pizzaAddOns),
        FoodItem("p7", "Meat Lovers", "Pepperoni, sausage, ham, bacon, and ground beef", 1699, "https://images.unsplash.com/photo-1590947132387-155cc02f3212?w=400", "Pizza", 4.5f, 167, 1100, listOf("Gluten", "Dairy"), emptyList(), "30-40 min", customizations = listOf(pizzaCustomization, crustCustomization), addOns = pizzaAddOns),
        FoodItem("p8", "Buffalo Chicken", "Spicy buffalo sauce, chicken, blue cheese crumbles", 1549, "https://images.unsplash.com/photo-1604382354936-07c5d9983bd3?w=400", "Pizza", 4.4f, 88, 920, listOf("Gluten", "Dairy"), emptyList(), "25-35 min", spiceLevel = 3, customizations = listOf(pizzaCustomization, crustCustomization), addOns = pizzaAddOns),
        FoodItem("p9", "Truffle Mushroom", "Truffle oil, mixed mushrooms, fontina, and arugula", 1799, "https://images.unsplash.com/photo-1574071318508-1cdbab80d002?w=400", "Pizza", 4.9f, 76, 820, listOf("Gluten", "Dairy"), listOf(DietaryType.VEGETARIAN), "25-35 min", isFeatured = true, customizations = listOf(pizzaCustomization, crustCustomization), addOns = pizzaAddOns),
        FoodItem("p10", "Pesto Chicken", "Basil pesto, grilled chicken, sun-dried tomatoes, feta", 1599, "https://images.unsplash.com/photo-1565299624946-b28f40a0ae38?w=400", "Pizza", 4.5f, 93, 880, listOf("Gluten", "Dairy", "Nuts"), emptyList(), "25-35 min", customizations = listOf(pizzaCustomization, crustCustomization), addOns = pizzaAddOns),
        FoodItem("p11", "Mediterranean", "Olives, artichoke hearts, roasted red peppers, feta", 1499, "https://images.unsplash.com/photo-1571407970349-bc81e7e96d47?w=400", "Pizza", 4.3f, 72, 790, listOf("Gluten", "Dairy"), listOf(DietaryType.VEGETARIAN), "25-35 min", customizations = listOf(pizzaCustomization, crustCustomization), addOns = pizzaAddOns),
        FoodItem("p12", "Spicy Sausage", "Italian sausage, cherry peppers, garlic, and mozzarella", 1549, "https://images.unsplash.com/photo-1628840042765-356cda07504e?w=400", "Pizza", 4.4f, 105, 970, listOf("Gluten", "Dairy"), emptyList(), "25-35 min", spiceLevel = 2, customizations = listOf(pizzaCustomization, crustCustomization), addOns = pizzaAddOns),
        FoodItem("p13", "White Pizza", "Ricotta, garlic, olive oil, fresh herbs, no red sauce", 1449, "https://images.unsplash.com/photo-1513104890138-7c749659a591?w=400", "Pizza", 4.6f, 89, 810, listOf("Gluten", "Dairy"), listOf(DietaryType.VEGETARIAN), "25-35 min", customizations = listOf(pizzaCustomization, crustCustomization), addOns = pizzaAddOns),

        FoodItem("b1", "Classic Cheeseburger", "Angus beef patty with cheddar, lettuce, tomato, and special sauce", 1199, "https://images.unsplash.com/photo-1568901346375-23c9450c58cd?w=400", "Burgers", 4.6f, 312, 720, listOf("Gluten", "Dairy"), emptyList(), "15-25 min", isPopular = true, isFeatured = true, customizations = listOf(burgerCustomization), addOns = burgerAddOns),
        FoodItem("b2", "Bacon BBQ Burger", "Smoky bacon, BBQ sauce, crispy onion rings, and cheddar", 1399, "https://images.unsplash.com/photo-1553979459-d2229ba7433b?w=400", "Burgers", 4.7f, 245, 890, listOf("Gluten", "Dairy"), emptyList(), "15-25 min", isPopular = true, customizations = listOf(burgerCustomization), addOns = burgerAddOns),
        FoodItem("b3", "Mushroom Swiss", "Sautéed mushrooms, Swiss cheese, garlic aioli", 1349, "https://images.unsplash.com/photo-1572802419224-296b0aeee0d9?w=400", "Burgers", 4.5f, 178, 780, listOf("Gluten", "Dairy"), emptyList(), "15-25 min", customizations = listOf(burgerCustomization), addOns = burgerAddOns),
        FoodItem("b4", "Spicy Jalapeño", "Pepper jack cheese, jalapeños, chipotle mayo", 1299, "https://images.unsplash.com/photo-1594212699903-ec8a3eca50f5?w=400", "Burgers", 4.4f, 156, 760, listOf("Gluten", "Dairy"), emptyList(), "15-25 min", spiceLevel = 3, customizations = listOf(burgerCustomization), addOns = burgerAddOns),
        FoodItem("b5", "Veggie Burger", "Black bean patty with avocado, sprouts, and tahini", 1199, "https://images.unsplash.com/photo-1585238342024-78d387f4132e?w=400", "Burgers", 4.3f, 134, 520, listOf("Gluten"), listOf(DietaryType.VEGETARIAN), "15-25 min", customizations = listOf(burgerCustomization), addOns = burgerAddOns),
        FoodItem("b6", "Truffle Burger", "Truffle aioli, gruyère, caramelized onions, arugula", 1699, "https://images.unsplash.com/photo-1568901346375-23c9450c58cd?w=400", "Burgers", 4.8f, 98, 830, listOf("Gluten", "Dairy"), emptyList(), "15-25 min", isFeatured = true, customizations = listOf(burgerCustomization), addOns = burgerAddOns),
        FoodItem("b7", "Double Smash Burger", "Two smashed patties, American cheese, pickles, onions", 1499, "https://images.unsplash.com/photo-1553979459-d2229ba7433b?w=400", "Burgers", 4.7f, 267, 950, listOf("Gluten", "Dairy"), emptyList(), "15-25 min", isPopular = true, customizations = listOf(burgerCustomization), addOns = burgerAddOns),
        FoodItem("b8", "Hawaiian Burger", "Grilled pineapple, teriyaki glaze, Swiss cheese", 1399, "https://images.unsplash.com/photo-1572802419224-296b0aeee0d9?w=400", "Burgers", 4.4f, 89, 800, listOf("Gluten", "Dairy"), emptyList(), "15-25 min", customizations = listOf(burgerCustomization), addOns = burgerAddOns),
        FoodItem("b9", "Blue Cheese Burger", "Blue cheese crumbles, caramelized onions, arugula", 1449, "https://images.unsplash.com/photo-1594212699903-ec8a3eca50f5?w=400", "Burgers", 4.5f, 112, 820, listOf("Gluten", "Dairy"), emptyList(), "15-25 min", customizations = listOf(burgerCustomization), addOns = burgerAddOns),
        FoodItem("b10", "Fish Burger", "Crispy cod fillet, tartar sauce, lettuce, pickles", 1299, "https://images.unsplash.com/photo-1585238342024-78d387f4132e?w=400", "Burgers", 4.3f, 76, 680, listOf("Gluten", "Fish"), emptyList(), "15-25 min", customizations = listOf(burgerCustomization), addOns = burgerAddOns),

        FoodItem("s1", "Salmon Nigiri Set", "8 pieces of fresh Atlantic salmon nigiri", 1899, "https://images.unsplash.com/photo-1579871494447-9811cf80d66c?w=400", "Sushi", 4.8f, 189, 380, listOf("Fish"), listOf(DietaryType.GLUTEN_FREE), "20-30 min", isPopular = true, isFeatured = true),
        FoodItem("s2", "Rainbow Roll", "Tuna, salmon, yellowtail, avocado, and crab", 1699, "https://images.unsplash.com/photo-1617196034796-73dfa7b1fd56?w=400", "Sushi", 4.7f, 167, 420, listOf("Fish", "Shellfish"), emptyList(), "20-30 min", isPopular = true),
        FoodItem("s3", "Dragon Roll", "Shrimp tempura, eel, avocado, cucumber", 1599, "https://images.unsplash.com/photo-1553621042-f6e147245754?w=400", "Sushi", 4.6f, 145, 450, listOf("Fish", "Shellfish", "Gluten"), emptyList(), "20-30 min"),
        FoodItem("s4", "Spicy Tuna Roll", "Fresh tuna with spicy mayo, cucumber, and sesame", 1399, "https://images.unsplash.com/photo-1579871494447-9811cf80d66c?w=400", "Sushi", 4.5f, 198, 350, listOf("Fish"), emptyList(), "20-30 min", spiceLevel = 2),
        FoodItem("s5", "California Roll", "Crab, avocado, cucumber, and mayo", 1199, "https://images.unsplash.com/photo-1617196034796-73dfa7b1fd56?w=400", "Sushi", 4.4f, 234, 320, listOf("Shellfish"), emptyList(), "20-30 min"),
        FoodItem("s6", "Tempura Roll", "Shrimp tempura, avocado, spicy mayo drizzle", 1499, "https://images.unsplash.com/photo-1553621042-f6e147245754?w=400", "Sushi", 4.5f, 123, 480, listOf("Shellfish", "Gluten"), emptyList(), "20-30 min"),
        FoodItem("s7", "Sashimi Platter", "Assorted fresh fish sashimi, 15 pieces", 2499, "https://images.unsplash.com/photo-1579871494447-9811cf80d66c?w=400", "Sushi", 4.9f, 87, 290, listOf("Fish"), listOf(DietaryType.GLUTEN_FREE), "20-30 min", isFeatured = true),
        FoodItem("s8", "Veggie Roll", "Sweet potato tempura, avocado, cucumber", 1099, "https://images.unsplash.com/photo-1617196034796-73dfa7b1fd56?w=400", "Sushi", 4.2f, 89, 340, listOf("Gluten"), listOf(DietaryType.VEGETARIAN, DietaryType.VEGAN), "20-30 min"),
        FoodItem("s9", "Eel Avocado Roll", "Grilled freshwater eel with avocado and teriyaki", 1599, "https://images.unsplash.com/photo-1553621042-f6e147245754?w=400", "Sushi", 4.6f, 95, 410, listOf("Fish"), emptyList(), "20-30 min"),
        FoodItem("s10", "Chirashi Bowl", "Assorted sashimi over seasoned sushi rice", 2199, "https://images.unsplash.com/photo-1579871494447-9811cf80d66c?w=400", "Sushi", 4.7f, 78, 450, listOf("Fish"), listOf(DietaryType.GLUTEN_FREE), "20-30 min"),

        FoodItem("m1", "Chicken Tacos", "Three soft tacos with grilled chicken, pico de gallo, and lime crema", 1199, "https://images.unsplash.com/photo-1565299585323-38d6b0865b47?w=400", "Mexican", 4.6f, 213, 580, emptyList(), emptyList(), "15-25 min", isPopular = true, customizations = listOf(spiceLevelCustomization)),
        FoodItem("m2", "Carnitas Burrito", "Slow-cooked pork, rice, beans, guacamole, sour cream", 1399, "https://images.unsplash.com/photo-1626700051175-6818013e1d4f?w=400", "Mexican", 4.7f, 187, 890, listOf("Gluten", "Dairy"), emptyList(), "15-25 min", isPopular = true, isFeatured = true, customizations = listOf(spiceLevelCustomization)),
        FoodItem("m3", "Loaded Nachos", "Tortilla chips with cheese, jalapeños, guac, sour cream, and beans", 1099, "https://images.unsplash.com/photo-1565299585323-38d6b0865b47?w=400", "Mexican", 4.5f, 156, 720, listOf("Dairy"), listOf(DietaryType.VEGETARIAN), "10-20 min", customizations = listOf(spiceLevelCustomization)),
        FoodItem("m4", "Quesadilla Grande", "Large flour tortilla with cheese, chicken, peppers, and onions", 1249, "https://images.unsplash.com/photo-1626700051175-6818013e1d4f?w=400", "Mexican", 4.4f, 145, 680, listOf("Gluten", "Dairy"), emptyList(), "15-25 min"),
        FoodItem("m5", "Fish Tacos", "Battered cod, cabbage slaw, chipotle mayo, lime", 1299, "https://images.unsplash.com/photo-1565299585323-38d6b0865b47?w=400", "Mexican", 4.6f, 112, 520, listOf("Fish", "Gluten"), emptyList(), "15-25 min"),
        FoodItem("m6", "Enchiladas Rojas", "Three cheese enchiladas in red sauce with rice and beans", 1349, "https://images.unsplash.com/photo-1626700051175-6818013e1d4f?w=400", "Mexican", 4.3f, 98, 750, listOf("Gluten", "Dairy"), listOf(DietaryType.VEGETARIAN), "20-30 min", spiceLevel = 2),
        FoodItem("m7", "Churros", "Cinnamon sugar churros with chocolate dipping sauce", 799, "https://images.unsplash.com/photo-1565299585323-38d6b0865b47?w=400", "Mexican", 4.5f, 167, 380, listOf("Gluten", "Dairy"), listOf(DietaryType.VEGETARIAN), "10-15 min"),
        FoodItem("m8", "Guacamole & Chips", "Fresh made guacamole with warm tortilla chips", 899, "https://images.unsplash.com/photo-1626700051175-6818013e1d4f?w=400", "Mexican", 4.7f, 198, 420, emptyList(), listOf(DietaryType.VEGAN, DietaryType.GLUTEN_FREE), "10-15 min"),
        FoodItem("m9", "Steak Fajitas", "Sizzling steak with peppers, onions, rice, and tortillas", 1599, "https://images.unsplash.com/photo-1565299585323-38d6b0865b47?w=400", "Mexican", 4.8f, 134, 780, listOf("Gluten"), emptyList(), "20-30 min", isFeatured = true),
        FoodItem("m10", "Elote Bowl", "Mexican street corn bowl with cotija, chili, lime", 999, "https://images.unsplash.com/photo-1626700051175-6818013e1d4f?w=400", "Mexican", 4.4f, 76, 350, listOf("Dairy"), listOf(DietaryType.VEGETARIAN, DietaryType.GLUTEN_FREE), "10-20 min"),

        FoodItem("n1", "Pad Thai", "Stir-fried rice noodles with shrimp, peanuts, bean sprouts", 1399, "https://images.unsplash.com/photo-1569718212165-3a8278d5f624?w=400", "Noodles", 4.7f, 256, 650, listOf("Shellfish", "Peanuts"), emptyList(), "15-25 min", isPopular = true, isFeatured = true, customizations = listOf(spiceLevelCustomization)),
        FoodItem("n2", "Tonkotsu Ramen", "Rich pork bone broth, chashu, soft egg, nori", 1599, "https://images.unsplash.com/photo-1557872943-16a5ac26437e?w=400", "Noodles", 4.8f, 201, 720, listOf("Gluten", "Eggs"), emptyList(), "20-30 min", isPopular = true),
        FoodItem("n3", "Chicken Chow Mein", "Stir-fried egg noodles with chicken and vegetables", 1249, "https://images.unsplash.com/photo-1569718212165-3a8278d5f624?w=400", "Noodles", 4.5f, 178, 580, listOf("Gluten", "Soy"), emptyList(), "15-25 min"),
        FoodItem("n4", "Pho Bo", "Vietnamese beef noodle soup with herbs and lime", 1399, "https://images.unsplash.com/photo-1557872943-16a5ac26437e?w=400", "Noodles", 4.7f, 189, 480, listOf("Soy"), listOf(DietaryType.GLUTEN_FREE), "20-30 min", isFeatured = true),
        FoodItem("n5", "Dan Dan Noodles", "Spicy Sichuan noodles with minced pork and chili oil", 1299, "https://images.unsplash.com/photo-1569718212165-3a8278d5f624?w=400", "Noodles", 4.6f, 145, 620, listOf("Gluten", "Peanuts", "Soy"), emptyList(), "15-25 min", spiceLevel = 4),
        FoodItem("n6", "Udon Stir Fry", "Thick udon noodles with beef and teriyaki sauce", 1349, "https://images.unsplash.com/photo-1557872943-16a5ac26437e?w=400", "Noodles", 4.4f, 112, 590, listOf("Gluten", "Soy"), emptyList(), "15-25 min"),
        FoodItem("n7", "Laksa", "Coconut curry noodle soup with shrimp and vegetables", 1449, "https://images.unsplash.com/photo-1569718212165-3a8278d5f624?w=400", "Noodles", 4.6f, 98, 550, listOf("Shellfish", "Coconut"), emptyList(), "20-30 min", spiceLevel = 3),
        FoodItem("n8", "Japchae", "Korean glass noodles with vegetables and sesame", 1199, "https://images.unsplash.com/photo-1557872943-16a5ac26437e?w=400", "Noodles", 4.3f, 87, 420, listOf("Soy", "Sesame"), listOf(DietaryType.VEGETARIAN), "15-25 min"),
        FoodItem("n9", "Lo Mein", "Soft egg noodles with mixed vegetables in oyster sauce", 1199, "https://images.unsplash.com/photo-1569718212165-3a8278d5f624?w=400", "Noodles", 4.4f, 134, 540, listOf("Gluten", "Soy"), listOf(DietaryType.VEGETARIAN), "15-25 min"),
        FoodItem("n10", "Singapore Noodles", "Curry-flavored rice vermicelli with shrimp and char siu", 1349, "https://images.unsplash.com/photo-1557872943-16a5ac26437e?w=400", "Noodles", 4.5f, 112, 510, listOf("Shellfish", "Soy"), emptyList(), "15-25 min", spiceLevel = 2),

        FoodItem("sa1", "Caesar Salad", "Romaine, parmesan, croutons, classic Caesar dressing", 1099, "https://images.unsplash.com/photo-1512621776951-a57141f2eefd?w=400", "Salads", 4.4f, 189, 380, listOf("Dairy", "Gluten", "Eggs"), listOf(DietaryType.VEGETARIAN), "10-15 min", isPopular = true, addOns = saladAddOns),
        FoodItem("sa2", "Greek Salad", "Tomatoes, cucumbers, olives, feta, red onion, oregano", 1099, "https://images.unsplash.com/photo-1540420773420-3366772f4999?w=400", "Salads", 4.5f, 167, 320, listOf("Dairy"), listOf(DietaryType.VEGETARIAN, DietaryType.GLUTEN_FREE), "10-15 min", addOns = saladAddOns),
        FoodItem("sa3", "Cobb Salad", "Chicken, bacon, egg, blue cheese, avocado, tomato", 1399, "https://images.unsplash.com/photo-1512621776951-a57141f2eefd?w=400", "Salads", 4.6f, 145, 520, listOf("Dairy", "Eggs"), listOf(DietaryType.GLUTEN_FREE), "10-15 min", isFeatured = true, addOns = saladAddOns),
        FoodItem("sa4", "Quinoa Power Bowl", "Quinoa, roasted sweet potato, kale, chickpeas, tahini", 1299, "https://images.unsplash.com/photo-1540420773420-3366772f4999?w=400", "Salads", 4.7f, 123, 450, listOf("Sesame"), listOf(DietaryType.VEGAN, DietaryType.GLUTEN_FREE), "10-15 min", isFeatured = true, addOns = saladAddOns),
        FoodItem("sa5", "Asian Sesame Salad", "Edamame, mandarin, crispy wonton, sesame ginger dressing", 1199, "https://images.unsplash.com/photo-1512621776951-a57141f2eefd?w=400", "Salads", 4.3f, 98, 380, listOf("Soy", "Sesame", "Gluten"), listOf(DietaryType.VEGETARIAN), "10-15 min", addOns = saladAddOns),
        FoodItem("sa6", "Mediterranean Bowl", "Hummus, falafel, tabbouleh, pickled turnips, pita", 1299, "https://images.unsplash.com/photo-1540420773420-3366772f4999?w=400", "Salads", 4.5f, 112, 480, listOf("Gluten", "Sesame"), listOf(DietaryType.VEGAN), "10-15 min", addOns = saladAddOns),
        FoodItem("sa7", "Nicoise Salad", "Tuna, green beans, potatoes, olives, egg, anchovies", 1399, "https://images.unsplash.com/photo-1512621776951-a57141f2eefd?w=400", "Salads", 4.4f, 67, 420, listOf("Fish", "Eggs"), listOf(DietaryType.GLUTEN_FREE), "10-15 min", addOns = saladAddOns),
        FoodItem("sa8", "Kale & Avocado", "Massaged kale, avocado, apple, pecans, lemon vinaigrette", 1199, "https://images.unsplash.com/photo-1540420773420-3366772f4999?w=400", "Salads", 4.6f, 89, 350, listOf("Nuts"), listOf(DietaryType.VEGAN, DietaryType.GLUTEN_FREE), "10-15 min", addOns = saladAddOns),

        FoodItem("co1", "Cappuccino", "Double espresso with steamed milk foam", 499, "https://images.unsplash.com/photo-1509042239860-f550ce710b93?w=400", "Coffee", 4.7f, 312, 120, listOf("Dairy"), listOf(DietaryType.VEGETARIAN), "5-10 min", isPopular = true, customizations = listOf(drinkSizeCustomization)),
        FoodItem("co2", "Iced Caramel Latte", "Espresso, caramel, milk over ice", 599, "https://images.unsplash.com/photo-1461023058943-07fcbe16d735?w=400", "Coffee", 4.6f, 245, 250, listOf("Dairy"), listOf(DietaryType.VEGETARIAN), "5-10 min", isPopular = true, customizations = listOf(drinkSizeCustomization)),
        FoodItem("co3", "Matcha Latte", "Premium matcha green tea with oat milk", 649, "https://images.unsplash.com/photo-1509042239860-f550ce710b93?w=400", "Coffee", 4.5f, 178, 180, listOf("Dairy"), listOf(DietaryType.VEGETARIAN), "5-10 min", isFeatured = true, customizations = listOf(drinkSizeCustomization)),
        FoodItem("co4", "Cold Brew", "Slow-steeped cold brew coffee, smooth and bold", 549, "https://images.unsplash.com/photo-1461023058943-07fcbe16d735?w=400", "Coffee", 4.4f, 156, 5, emptyList(), listOf(DietaryType.VEGAN), "5-10 min", customizations = listOf(drinkSizeCustomization)),
        FoodItem("co5", "Mocha Frappuccino", "Blended mocha with whipped cream and chocolate drizzle", 699, "https://images.unsplash.com/photo-1509042239860-f550ce710b93?w=400", "Coffee", 4.5f, 198, 350, listOf("Dairy"), listOf(DietaryType.VEGETARIAN), "5-10 min", customizations = listOf(drinkSizeCustomization)),
        FoodItem("co6", "Espresso", "Double shot of premium espresso", 349, "https://images.unsplash.com/photo-1461023058943-07fcbe16d735?w=400", "Coffee", 4.3f, 89, 5, emptyList(), listOf(DietaryType.VEGAN), "5-10 min"),
        FoodItem("co7", "Chai Tea Latte", "Spiced chai with steamed milk and cinnamon", 549, "https://images.unsplash.com/photo-1509042239860-f550ce710b93?w=400", "Coffee", 4.6f, 134, 190, listOf("Dairy"), listOf(DietaryType.VEGETARIAN), "5-10 min", customizations = listOf(drinkSizeCustomization)),
        FoodItem("co8", "Vanilla Sweet Cream Nitro", "Nitrogen-infused cold brew with vanilla sweet cream", 649, "https://images.unsplash.com/photo-1461023058943-07fcbe16d735?w=400", "Coffee", 4.7f, 112, 180, listOf("Dairy"), listOf(DietaryType.VEGETARIAN), "5-10 min"),

        FoodItem("d1", "Chocolate Lava Cake", "Warm chocolate cake with molten center, vanilla ice cream", 999, "https://images.unsplash.com/photo-1551024601-bec78aea704b?w=400", "Desserts", 4.8f, 267, 580, listOf("Dairy", "Eggs", "Gluten"), listOf(DietaryType.VEGETARIAN), "15-20 min", isPopular = true, isFeatured = true),
        FoodItem("d2", "Tiramisu", "Classic Italian dessert with mascarpone and espresso", 899, "https://images.unsplash.com/photo-1571877227200-a0d98ea607e9?w=400", "Desserts", 4.7f, 198, 420, listOf("Dairy", "Eggs", "Gluten"), listOf(DietaryType.VEGETARIAN), "10-15 min", isPopular = true),
        FoodItem("d3", "Cheesecake", "New York style cheesecake with strawberry topping", 899, "https://images.unsplash.com/photo-1551024601-bec78aea704b?w=400", "Desserts", 4.6f, 189, 480, listOf("Dairy", "Eggs", "Gluten"), listOf(DietaryType.VEGETARIAN), "10-15 min"),
        FoodItem("d4", "Crème Brûlée", "Vanilla custard with caramelized sugar top", 849, "https://images.unsplash.com/photo-1571877227200-a0d98ea607e9?w=400", "Desserts", 4.7f, 145, 350, listOf("Dairy", "Eggs"), listOf(DietaryType.VEGETARIAN, DietaryType.GLUTEN_FREE), "15-20 min", isFeatured = true),
        FoodItem("d5", "Mochi Ice Cream", "Assorted flavors of Japanese rice cake ice cream", 799, "https://images.unsplash.com/photo-1551024601-bec78aea704b?w=400", "Desserts", 4.5f, 134, 280, listOf("Dairy"), listOf(DietaryType.VEGETARIAN), "5-10 min"),
        FoodItem("d6", "Apple Pie", "Warm apple pie with cinnamon and vanilla ice cream", 849, "https://images.unsplash.com/photo-1571877227200-a0d98ea607e9?w=400", "Desserts", 4.4f, 112, 420, listOf("Dairy", "Gluten"), listOf(DietaryType.VEGETARIAN), "15-20 min"),
        FoodItem("d7", "Brownie Sundae", "Warm brownie with ice cream, hot fudge, whipped cream", 999, "https://images.unsplash.com/photo-1551024601-bec78aea704b?w=400", "Desserts", 4.6f, 167, 650, listOf("Dairy", "Eggs", "Gluten", "Nuts"), listOf(DietaryType.VEGETARIAN), "10-15 min"),
        FoodItem("d8", "Fruit Sorbet Trio", "Three scoops: mango, raspberry, lemon", 699, "https://images.unsplash.com/photo-1571877227200-a0d98ea607e9?w=400", "Desserts", 4.3f, 89, 180, emptyList(), listOf(DietaryType.VEGAN, DietaryType.GLUTEN_FREE), "5-10 min"),
        FoodItem("d9", "Panna Cotta", "Italian cream dessert with berry compote", 849, "https://images.unsplash.com/photo-1551024601-bec78aea704b?w=400", "Desserts", 4.5f, 98, 320, listOf("Dairy"), listOf(DietaryType.VEGETARIAN, DietaryType.GLUTEN_FREE), "10-15 min"),
        FoodItem("d10", "Churros with Chocolate", "Cinnamon sugar churros with rich chocolate sauce", 749, "https://images.unsplash.com/photo-1571877227200-a0d98ea607e9?w=400", "Desserts", 4.6f, 156, 380, listOf("Gluten", "Dairy"), listOf(DietaryType.VEGETARIAN), "10-15 min"),

        FoodItem("i1", "Butter Chicken", "Tender chicken in creamy tomato-butter sauce with naan", 1499, "https://images.unsplash.com/photo-1585937421612-70a008356fbe?w=400", "Indian", 4.8f, 289, 680, listOf("Dairy"), emptyList(), "20-30 min", isPopular = true, isFeatured = true, customizations = listOf(spiceLevelCustomization)),
        FoodItem("i2", "Chicken Biryani", "Fragrant basmati rice with spiced chicken and raita", 1599, "https://images.unsplash.com/photo-1563379091339-03b21ab4a4f8?w=400", "Indian", 4.7f, 234, 720, listOf("Dairy"), emptyList(), "25-35 min", isPopular = true, customizations = listOf(spiceLevelCustomization)),
        FoodItem("i3", "Palak Paneer", "Creamy spinach curry with Indian cottage cheese", 1299, "https://images.unsplash.com/photo-1585937421612-70a008356fbe?w=400", "Indian", 4.6f, 178, 450, listOf("Dairy"), listOf(DietaryType.VEGETARIAN), "20-30 min", customizations = listOf(spiceLevelCustomization)),
        FoodItem("i4", "Lamb Rogan Josh", "Kashmiri lamb curry with aromatic spices", 1799, "https://images.unsplash.com/photo-1563379091339-03b21ab4a4f8?w=400", "Indian", 4.7f, 145, 620, emptyList(), listOf(DietaryType.HALAL), "25-35 min", spiceLevel = 3, customizations = listOf(spiceLevelCustomization)),
        FoodItem("i5", "Chana Masala", "Chickpea curry with tomatoes and aromatic spices", 1099, "https://images.unsplash.com/photo-1585937421612-70a008356fbe?w=400", "Indian", 4.5f, 167, 380, emptyList(), listOf(DietaryType.VEGAN, DietaryType.GLUTEN_FREE), "15-25 min", customizations = listOf(spiceLevelCustomization)),
        FoodItem("i6", "Tandoori Chicken", "Yogurt marinated chicken cooked in clay oven", 1399, "https://images.unsplash.com/photo-1563379091339-03b21ab4a4f8?w=400", "Indian", 4.6f, 156, 520, listOf("Dairy"), listOf(DietaryType.GLUTEN_FREE), "20-30 min", customizations = listOf(spiceLevelCustomization)),
        FoodItem("i7", "Samosa Plate", "Crispy potato-filled pastries with chutneys", 799, "https://images.unsplash.com/photo-1585937421612-70a008356fbe?w=400", "Indian", 4.4f, 198, 320, listOf("Gluten"), listOf(DietaryType.VEGETARIAN), "10-15 min"),
        FoodItem("i8", "Dal Makhani", "Creamy black lentils slow-cooked with butter and cream", 1199, "https://images.unsplash.com/photo-1563379091339-03b21ab4a4f8?w=400", "Indian", 4.5f, 112, 420, listOf("Dairy"), listOf(DietaryType.VEGETARIAN), "20-30 min"),
        FoodItem("i9", "Chicken Tikka Masala", "Grilled chicken chunks in rich masala sauce", 1499, "https://images.unsplash.com/photo-1585937421612-70a008356fbe?w=400", "Indian", 4.8f, 213, 580, listOf("Dairy"), emptyList(), "20-30 min", isFeatured = true, customizations = listOf(spiceLevelCustomization)),
        FoodItem("i10", "Paneer Tikka", "Grilled paneer cubes with vegetables and mint chutney", 1199, "https://images.unsplash.com/photo-1563379091339-03b21ab4a4f8?w=400", "Indian", 4.4f, 98, 380, listOf("Dairy"), listOf(DietaryType.VEGETARIAN, DietaryType.GLUTEN_FREE), "15-25 min"),
        FoodItem("i11", "Mango Lassi", "Sweet yogurt drink with Alphonso mango", 499, "https://images.unsplash.com/photo-1585937421612-70a008356fbe?w=400", "Indian", 4.6f, 156, 220, listOf("Dairy"), listOf(DietaryType.VEGETARIAN), "5-10 min"),

        FoodItem("ch1", "Crispy Fried Chicken", "Southern-style fried chicken, 3 pieces with coleslaw", 1299, "https://images.unsplash.com/photo-1532550907401-a500c9a57435?w=400", "Chicken", 4.6f, 267, 780, listOf("Gluten"), emptyList(), "15-25 min", isPopular = true, customizations = listOf(spiceLevelCustomization)),
        FoodItem("ch2", "Grilled Chicken Plate", "Herb-marinated grilled chicken with roasted vegetables", 1399, "https://images.unsplash.com/photo-1598515214211-89d3c73ae83b?w=400", "Chicken", 4.5f, 189, 480, emptyList(), listOf(DietaryType.GLUTEN_FREE), "20-30 min", isFeatured = true),
        FoodItem("ch3", "Chicken Wings", "Dozen wings with choice of sauce: buffalo, BBQ, or garlic parmesan", 1299, "https://images.unsplash.com/photo-1532550907401-a500c9a57435?w=400", "Chicken", 4.7f, 234, 680, listOf("Dairy"), emptyList(), "15-25 min", isPopular = true),
        FoodItem("ch4", "Chicken Caesar Wrap", "Grilled chicken, romaine, parmesan in a flour tortilla", 1099, "https://images.unsplash.com/photo-1598515214211-89d3c73ae83b?w=400", "Chicken", 4.3f, 145, 520, listOf("Gluten", "Dairy", "Eggs"), emptyList(), "10-15 min"),
        FoodItem("ch5", "Nashville Hot Chicken", "Spicy crispy chicken with pickles on brioche bun", 1399, "https://images.unsplash.com/photo-1532550907401-a500c9a57435?w=400", "Chicken", 4.8f, 198, 720, listOf("Gluten"), emptyList(), "15-25 min", spiceLevel = 4, isFeatured = true),
        FoodItem("ch6", "Chicken Shawarma", "Slow-roasted chicken with garlic sauce and pickles in pita", 1199, "https://images.unsplash.com/photo-1598515214211-89d3c73ae83b?w=400", "Chicken", 4.6f, 167, 580, listOf("Gluten", "Dairy"), listOf(DietaryType.HALAL), "15-25 min"),
        FoodItem("ch7", "Teriyaki Chicken Bowl", "Grilled teriyaki chicken with rice, edamame, pickled ginger", 1299, "https://images.unsplash.com/photo-1532550907401-a500c9a57435?w=400", "Chicken", 4.5f, 123, 620, listOf("Soy"), emptyList(), "15-25 min"),
        FoodItem("ch8", "Chicken Tenders", "Hand-breaded chicken tenders with honey mustard", 1099, "https://images.unsplash.com/photo-1598515214211-89d3c73ae83b?w=400", "Chicken", 4.4f, 213, 580, listOf("Gluten"), emptyList(), "10-20 min"),
        FoodItem("ch9", "Lemon Herb Chicken", "Roasted chicken with lemon, herbs, garlic mashed potatoes", 1499, "https://images.unsplash.com/photo-1532550907401-a500c9a57435?w=400", "Chicken", 4.6f, 98, 550, listOf("Dairy"), listOf(DietaryType.GLUTEN_FREE), "20-30 min"),

        FoodItem("cn1", "Orange Chicken", "Crispy chicken in sweet orange glaze with steamed rice", 1299, "https://images.unsplash.com/photo-1563245372-f21724e3856d?w=400", "Chinese", 4.5f, 234, 680, listOf("Gluten", "Soy"), emptyList(), "15-25 min", isPopular = true),
        FoodItem("cn2", "Kung Pao Chicken", "Spicy diced chicken with peanuts and chili peppers", 1349, "https://images.unsplash.com/photo-1525755662778-989d0524087e?w=400", "Chinese", 4.6f, 189, 580, listOf("Peanuts", "Soy"), emptyList(), "15-25 min", spiceLevel = 3, isFeatured = true, customizations = listOf(spiceLevelCustomization)),
        FoodItem("cn3", "Beef and Broccoli", "Tender beef slices with broccoli in savory sauce", 1399, "https://images.unsplash.com/photo-1563245372-f21724e3856d?w=400", "Chinese", 4.5f, 167, 520, listOf("Soy"), listOf(DietaryType.GLUTEN_FREE), "15-25 min"),
        FoodItem("cn4", "Mapo Tofu", "Soft tofu in spicy doubanjiang sauce with ground pork", 1199, "https://images.unsplash.com/photo-1525755662778-989d0524087e?w=400", "Chinese", 4.4f, 134, 380, listOf("Soy"), emptyList(), "15-25 min", spiceLevel = 4, customizations = listOf(spiceLevelCustomization)),
        FoodItem("cn5", "Dim Sum Platter", "Assorted steamed and fried dumplings, 12 pieces", 1599, "https://images.unsplash.com/photo-1563245372-f21724e3856d?w=400", "Chinese", 4.7f, 198, 620, listOf("Gluten", "Shellfish", "Soy"), emptyList(), "20-30 min", isPopular = true),
        FoodItem("cn6", "Sweet and Sour Pork", "Crispy pork in tangy sweet and sour sauce", 1299, "https://images.unsplash.com/photo-1525755662778-989d0524087e?w=400", "Chinese", 4.3f, 123, 650, listOf("Gluten", "Soy"), emptyList(), "15-25 min"),
        FoodItem("cn7", "Peking Duck", "Roasted duck with pancakes, hoisin, scallions", 2499, "https://images.unsplash.com/photo-1563245372-f21724e3856d?w=400", "Chinese", 4.9f, 87, 780, listOf("Gluten", "Soy"), emptyList(), "30-40 min", isFeatured = true),
        FoodItem("cn8", "General Tso's Chicken", "Crispy chicken in sweet-spicy sauce with broccoli", 1299, "https://images.unsplash.com/photo-1525755662778-989d0524087e?w=400", "Chinese", 4.5f, 178, 720, listOf("Gluten", "Soy"), emptyList(), "15-25 min", spiceLevel = 2),
        FoodItem("cn9", "Fried Rice Special", "Egg fried rice with shrimp, chicken, and vegetables", 1199, "https://images.unsplash.com/photo-1563245372-f21724e3856d?w=400", "Chinese", 4.4f, 213, 580, listOf("Eggs", "Soy", "Shellfish"), emptyList(), "15-25 min"),
        FoodItem("cn10", "Spring Rolls", "Crispy vegetable spring rolls with sweet chili sauce", 799, "https://images.unsplash.com/photo-1525755662778-989d0524087e?w=400", "Chinese", 4.3f, 156, 280, listOf("Gluten"), listOf(DietaryType.VEGETARIAN), "10-15 min"),
        FoodItem("cn11", "Hot and Sour Soup", "Traditional spicy and sour soup with tofu and mushrooms", 799, "https://images.unsplash.com/photo-1563245372-f21724e3856d?w=400", "Chinese", 4.4f, 112, 180, listOf("Soy", "Eggs"), emptyList(), "10-15 min", spiceLevel = 2),

        FoodItem("j1", "Chicken Teriyaki Bento", "Grilled chicken, rice, miso soup, sides", 1499, "https://images.unsplash.com/photo-1580822184713-fc5400e7fe10?w=400", "Japanese", 4.6f, 189, 620, listOf("Soy"), emptyList(), "20-30 min", isPopular = true),
        FoodItem("j2", "Katsu Curry", "Crispy chicken cutlet with Japanese curry and rice", 1399, "https://images.unsplash.com/photo-1569050467447-ce54b3bbc37d?w=400", "Japanese", 4.7f, 167, 780, listOf("Gluten", "Soy"), emptyList(), "20-30 min", isFeatured = true),
        FoodItem("j3", "Gyoza Set", "8 pan-fried pork dumplings with dipping sauce", 999, "https://images.unsplash.com/photo-1580822184713-fc5400e7fe10?w=400", "Japanese", 4.5f, 145, 380, listOf("Gluten", "Soy"), emptyList(), "15-20 min"),
        FoodItem("j4", "Wagyu Don", "Premium wagyu beef bowl with onsen egg and rice", 2299, "https://images.unsplash.com/photo-1569050467447-ce54b3bbc37d?w=400", "Japanese", 4.9f, 98, 720, listOf("Eggs", "Soy"), emptyList(), "20-30 min", isFeatured = true),
        FoodItem("j5", "Okonomiyaki", "Japanese savory pancake with cabbage and pork belly", 1299, "https://images.unsplash.com/photo-1580822184713-fc5400e7fe10?w=400", "Japanese", 4.5f, 112, 580, listOf("Gluten", "Eggs", "Soy"), emptyList(), "15-25 min"),
        FoodItem("j6", "Yakitori Plate", "Assorted grilled chicken skewers with tare sauce", 1199, "https://images.unsplash.com/photo-1569050467447-ce54b3bbc37d?w=400", "Japanese", 4.6f, 134, 420, listOf("Soy"), listOf(DietaryType.GLUTEN_FREE), "15-25 min"),
        FoodItem("j7", "Tempura Set", "Assorted shrimp and vegetable tempura with dipping sauce", 1399, "https://images.unsplash.com/photo-1580822184713-fc5400e7fe10?w=400", "Japanese", 4.4f, 89, 580, listOf("Shellfish", "Gluten", "Soy"), emptyList(), "15-25 min"),
        FoodItem("j8", "Matcha Parfait", "Layered matcha ice cream, mochi, red bean, whipped cream", 899, "https://images.unsplash.com/photo-1569050467447-ce54b3bbc37d?w=400", "Japanese", 4.7f, 76, 380, listOf("Dairy"), listOf(DietaryType.VEGETARIAN), "5-10 min"),
        FoodItem("j9", "Onigiri Set", "Three rice balls: salmon, tuna mayo, umeboshi", 899, "https://images.unsplash.com/photo-1580822184713-fc5400e7fe10?w=400", "Japanese", 4.3f, 87, 320, listOf("Fish"), emptyList(), "10-15 min"),
        FoodItem("j10", "Miso Ramen", "Soybean paste broth with corn, butter, chashu, nori", 1499, "https://images.unsplash.com/photo-1569050467447-ce54b3bbc37d?w=400", "Japanese", 4.8f, 201, 680, listOf("Soy", "Gluten", "Dairy"), emptyList(), "20-30 min", isPopular = true)
    )
}
