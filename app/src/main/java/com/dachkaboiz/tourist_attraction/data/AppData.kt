package com.dachkaboiz.tourist_attraction.data

import com.dachkaboiz.tourist_attraction.R
import com.dachkaboiz.tourist_attraction.models.TouristAttraction
import com.dachkaboiz.tourist_attraction.models.User

object AppData {

    val users: MutableList<User> = mutableListOf(
        User("Test",
            "User",
            "admin",
            "1234",
            "South Africa",
            "Adventure")
    )
    var loggedInUser: User? = null

    // Settings storage
    var preferredContinent: String = ""
    val attractions: List<TouristAttraction> = listOf(
        TouristAttraction(
            name = "Table Mountain",
            country = "South Africa",
            city = "Cape Town",
            description = "A flat-topped mountain overlooking Cape Town.",
            bestTimeToVisit = "March to May",
            travelTip = "Take the cable car early to avoid queues.",
            imageResId = R.drawable.table_mountain
        ),
        //2
        TouristAttraction(
            name = "Taj Mahal",
            country = "India",
            city = "Agra",
            description = "A breathtaking white marble mausoleum commissioned in the 17th century by Emperor Shah Jahan in memory of his wife.",
            bestTimeToVisit = "March to May",
            travelTip = "Avoid unauthorised tour guides.",
            imageResId = R.drawable.taj_mahal
        ),
        //3
        TouristAttraction(
            name = "Eiffel Tower",
            country = "France",
            city = "Paris",
            description = "An iconic wrought-iron lattice tower built for the 1889 World's Fair, offering unparalleled views of the City of Light.",
            bestTimeToVisit = "November to March",
            travelTip = "Keep emergency fund ready- it can get expensive here.",
            imageResId = R.drawable.eiffel_tower
        ),
        //4
        TouristAttraction(
            name = "Colosseum",
            country = "Italy",
            city = "Rome",
            description = "A massive ancient amphitheater that serves as an enduring symbol of the Roman Empire and a marvel of ancient engineering.",
            bestTimeToVisit = "June to August",
            travelTip = "This was Sparta, maybe?",
            imageResId = R.drawable.colloseum
        ),
        //5
        TouristAttraction(
            name = "Great Wall of China",
            country = "China",
            city = "Beijing",
            description = "Spanning thousands of kilometers, this ancient military defense structure offers majestic hikes across rugged mountain ranges.",
            bestTimeToVisit = "All Year",
            travelTip = "Peak Karate Kid.",
            imageResId = R.drawable.great_wall_of_china
        ),
        //6
        TouristAttraction(
            name = "Angkor Wat",
            country = "Cambodia",
            city = "Siem Reap",
            description = "Originally constructed as a Hindu temple complex for the Khmer Empire, it remains the largest religious monument in the world.",
            bestTimeToVisit = "November to March",
            travelTip = "Be respectful of the culture at temples.",
            imageResId = R.drawable.angkor_wat
        ),
        //7
        TouristAttraction(
            name = "Grand Canyon",
            country = "USA",
            city = "Arizona",
            description = "A steep-sided canyon carved by the Colorado River, showcasing billions of years of Earth's geological history.",
            bestTimeToVisit = "May to August",
            travelTip = "Watch out for the edge.",
            imageResId = R.drawable.grand_canyon
        ),
        //8
        TouristAttraction(
            name = "Great Barrier Reef",
            country = "Australia",
            city = "Queensland",
            description = "The world's largest coral reef system, visible from space and a premier destination for snorkeling and diving.",
            bestTimeToVisit = "December to March",
            travelTip = "Australian wildlife can be dangerous.",
            imageResId = R.drawable.great_barrier_reef
        ),
        //9
        TouristAttraction(
            name = "Iguazu Falls",
            country = "Argentina|Brazil",
            city = "-",
            description = "A massive, awe-inspiring system of hundreds of waterfalls spanning the border of two South American countries.",
            bestTimeToVisit = "December to March",
            travelTip = "Don't fall into the water.",
            imageResId = R.drawable.iguazu_falls
        ),
        //10
        TouristAttraction(
            name = "Empire State Building",
            country = "USA",
            city = "New York City",
            description = "A globally recognized 102-story Art Deco skyscraper providing iconic panoramic views of Manhattan.",
            bestTimeToVisit = "All Year",
            travelTip = "Don't go if you are afraid of heights",
            imageResId = R.drawable.empire_state_building
        ),
        //11
        TouristAttraction(
            name = "Disneyland",
            country = "USA",
            city = "California",
            description = "An immersive, magical theme park designed to bring beloved animated stories and fantasy worlds to life",
            bestTimeToVisit = "All Year",
            travelTip = "Say hi to Mickey Mouse",
            imageResId = R.drawable.disneyland
        ),
        //12
        TouristAttraction(
            name = "Gardens By the Bay",
            country = "Singapore",
            city = "-",
            description = "A futuristic, sprawling nature park featuring the iconic supertree structures and the world’s largest glass greenhouse.",
            bestTimeToVisit = "December to March",
            travelTip = "Touch Grass.",
            imageResId = R.drawable.gardens_by_the_bay
        ),
        //13
        TouristAttraction(
            name = "London Stadium",
            country = "England",
            city = "London",
            description = "Thrilling, multi-purpose entertainment and sports hub situated on an island in the Queen Elizabeth Olympic Park.",
            bestTimeToVisit = "All Year",
            travelTip = "Millwall and Spurs fans stay away!",
            imageResId = R.drawable.london_stadium
        ),
        //14
        TouristAttraction(
            name = "Stonehenge",
            country = "England",
            city = "Wiltshire",
            description = "Iconic, mysterious, and awe-inspiring prehistoric monument.",
            bestTimeToVisit = "December to March",
            travelTip = "Aliens?",
            imageResId = R.drawable.stonehenge
        ),
        //15
        TouristAttraction(
            name = "Machu Picchu",
            country = "Peru",
            city = "Cordillera",
            description = "5th-century Inca citadel perched high in the Andes of Peru.",
            bestTimeToVisit = "December to March",
            travelTip = "Ancestral home of the Inca people.",
            imageResId = R.drawable.machu_picchu
        )
    )
}