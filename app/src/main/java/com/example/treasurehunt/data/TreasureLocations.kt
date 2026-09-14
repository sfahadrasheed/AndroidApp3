package com.example.treasurehunt.data

import com.example.treasurehunt.model.TreasureLocation

/**
 * Contains the 20 locations used in the Treasure Hunt.
 *
 * The participant starts at Brampton City Hall and
 * progresses through local businesses in order.
 */
object TreasureLocations {

    val locations = listOf(

        // Starting point
        TreasureLocation(
            id = 1,
            name = "Brampton City Hall",
            address = "2 Wellington Street West, Brampton, ON",
            latitude = 43.6858,
            longitude = -79.7599,
            clue = "Your hunt begins here. Start at Brampton City Hall and get ready to explore local businesses."
        ),

        TreasureLocation(
            id = 2,
            name = "Segovia Coffee Co.",
            address = "8 Queen Street East, Brampton, ON",
            latitude = 43.68633,
            longitude = -79.75968,
            clue = "Find this downtown coffee shop on Queen Street East."
        ),

        TreasureLocation(
            id = 3,
            name = "9 Queen Chinese",
            address = "9 Queen Street East, Brampton, ON",
            latitude = 43.68609,
            longitude = -79.75950,
            clue = "Your next stop serves Chinese cuisine in the heart of downtown Brampton."
        ),

        TreasureLocation(
            id = 4,
            name = "Blackstone Steakhouse & Grill",
            address = "31 George Street North, Brampton, ON",
            latitude = 43.685998,
            longitude = -79.762421,
            clue = "Head to George Street North and find this local steakhouse."
        ),

        TreasureLocation(
            id = 5,
            name = "Fanzorelli's Restaurant & Wine Bar",
            address = "50 Queen Street West, Brampton, ON",
            latitude = 43.685050,
            longitude = -79.761211,
            clue = "Your next clue leads to a downtown restaurant and wine bar."
        ),

        TreasureLocation(
            id = 6,
            name = "Dum Dums Sports Bar",
            address = "67 George Street South, Brampton, ON",
            latitude = 43.684319,
            longitude = -79.759869,
            clue = "Find this sports bar on George Street South."
        ),

        TreasureLocation(
            id = 7,
            name = "FlowerTown Laundry & Dry Cleaners",
            address = "135 Main Street North, Brampton, ON",
            latitude = 43.687913,
            longitude = -79.762916,
            clue = "Your next destination helps Brampton residents with laundry and garment care."
        ),

        TreasureLocation(
            id = 8,
            name = "Bijou Nails and Spa",
            address = "131 Main Street North, Brampton, ON",
            latitude = 43.687747,
            longitude = -79.762436,
            clue = "Look for this beauty and nail salon near Brampton's city core."
        ),

        TreasureLocation(
            id = 9,
            name = "Pho Viet Nam Restaurant",
            address = "14 Main Street South, Brampton, ON",
            latitude = 43.685608,
            longitude = -79.759329,
            clue = "Your next stop is a local Vietnamese restaurant on Main Street South."
        ),

        TreasureLocation(
            id = 10,
            name = "Dr. K. W. Waters",
            address = "5 McMurchy Avenue North, Brampton, ON",
            latitude = 43.681608,
            longitude = -79.766180,
            clue = "Continue to this local professional business on McMurchy Avenue."
        ),

        TreasureLocation(
            id = 11,
            name = "Clark West Cleaners",
            address = "155 Clark Boulevard, Brampton, ON",
            latitude = 43.705011,
            longitude = -79.725950,
            clue = "Your next clue takes you to a local cleaning business on Clark Boulevard."
        ),

        TreasureLocation(
            id = 12,
            name = "Commons Dry Cleaners",
            address = "10 Gillingham Drive, Brampton, ON",
            latitude = 43.703177,
            longitude = -79.784752,
            clue = "Find this local dry-cleaning business on Gillingham Drive."
        ),

        TreasureLocation(
            id = 13,
            name = "Brampton Cleaners & Tailoring",
            address = "10086 Hurontario Street, Brampton, ON",
            latitude = 43.707316,
            longitude = -79.789142,
            clue = "Your next stop provides cleaning and tailoring services."
        ),

        TreasureLocation(
            id = 14,
            name = "ASA Meats & West Indian Groceries",
            address = "10086 Hurontario Street, Brampton, ON",
            latitude = 43.706960,
            longitude = -79.790230,
            clue = "Find this local grocery and meat business on Hurontario Street."
        ),

        TreasureLocation(
            id = 15,
            name = "Mount Pleasant Dry Cleaners",
            address = "5 Sidford Road, Brampton, ON",
            latitude = 43.675859,
            longitude = -79.822702,
            clue = "Head toward Mount Pleasant and find this local dry-cleaning business."
        ),

        TreasureLocation(
            id = 16,
            name = "That Italian Place",
            address = "470 Chrysler Drive, Brampton, ON",
            latitude = 43.747634,
            longitude = -79.713829,
            clue = "Your next destination is an Italian food business in Brampton."
        ),

        TreasureLocation(
            id = 17,
            name = "Antica Osteria Italian Eatery",
            address = "3088 Mayfield Road, Brampton, ON",
            latitude = 43.736366,
            longitude = -79.822858,
            clue = "Find this Italian eatery on Mayfield Road."
        ),

        TreasureLocation(
            id = 18,
            name = "Tandoori Flame Brampton",
            address = "8150 Dixie Road, Brampton, ON",
            latitude = 43.701605,
            longitude = -79.711601,
            clue = "Your next clue leads to a major Brampton Indian restaurant."
        ),

        TreasureLocation(
            id = 19,
            name = "Brar's Trinity Common",
            address = "140 Great Lakes Drive, Brampton, ON",
            latitude = 43.729966,
            longitude = -79.765278,
            clue = "Continue to Brar's at Trinity Common."
        ),

        TreasureLocation(
            id = 20,
            name = "National Sweets & Restaurant",
            address = "20 Dewside Drive, Brampton, ON",
            latitude = 43.756746,
            longitude = -79.762686,
            clue = "Congratulations! Find this local sweets and restaurant business to complete the hunt."
        )
    )
}