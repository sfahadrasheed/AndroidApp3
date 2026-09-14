# AI Reflection – Assignment 5

## 1. How Did You Use AI in This Assignment?

I used AI mainly as a learning and coding reference while building my Treasure Hunt Android application. I used it to understand Android concepts, review my code, troubleshoot errors, and help me connect different parts of the application.

For example, I asked AI how to use Android location services to get the user's current GPS location and how to calculate the distance between the user's location and a destination. I used this to implement the location verification feature in my Treasure Hunt app.

I also used AI to help me understand Jetpack Compose, ViewModel, StateFlow, Navigation Compose, and runtime location permissions. When I came across concepts that I was not completely comfortable with, I asked AI to explain them in smaller and simpler sections.

I did not use AI without checking the results. I reviewed the suggested code, adapted it to my project structure, built the application, and tested the functionality in the Android emulator.

One thing I chose not to use was Google Maps. The instructor example used mapping functionality, but I decided not to add Google Maps because it required Google Cloud configuration and billing. Instead, I focused on the GPS location functionality that was necessary for my Treasure Hunt app.

---

## 2. How Did You Understand, Verify, and Adapt the Code?

I tried to understand the purpose of the code before using it. I asked AI to explain different parts of the code and then looked at how those parts connected together.

For example, my `TreasureHuntViewModel` keeps track of the current location, the user's GPS location, whether the location has been verified, and whether the entire hunt has been completed. The `HuntScreen` observes these values and updates the interface based on the current state.

I verified the code by building the project in Android Studio. After making my changes, Android Studio showed `BUILD SUCCESSFUL`.

I also tested the GPS functionality using the Android emulator. I used ADB commands to simulate being at specific locations. For example, I simulated the coordinates for Brampton City Hall and then pressed the "Check My Location" button in the app.

The application successfully detected that I was within the required distance and displayed the "Next Location" button. I then moved to the second simulated location and confirmed that the application progressed from Location 1 to Location 2 and then to Location 3.

One important change I made was using a 100-metre distance requirement before allowing the participant to continue. This means the participant cannot simply press "Next Location" without first verifying their location.

I also changed the original location data so that the hunt uses local Brampton businesses rather than only public locations such as parks and recreation centres. This makes the application better match the assignment requirement of visiting local businesses.

---

## 3. What Did You Learn or Get Better At Through This Work?

This assignment helped me improve my understanding of Android location services and how different parts of an Android application work together.

I learned more about using GPS location data, checking the distance between two locations, requesting location permissions, and using a ViewModel to manage application state.

I also became more comfortable with Jetpack Compose and understanding how the user interface responds to changes in state. For example, the "Next Location" button only appears after the current location has been successfully verified.

Another skill I improved was debugging. I learned that a successful build does not always mean the application is working correctly. I needed to test the application in the emulator and investigate what was happening when the GPS coordinates were different from the destination.

One problem I encountered was that the application showed that I was hundreds of metres away when I tried to verify a location. I realized that the emulator was still using the coordinates from the previous location. After changing the emulator's GPS coordinates to the correct destination, the verification worked correctly.

Overall, I feel I improved at understanding existing code, making changes without breaking working functionality, testing Android applications, and using AI as a learning tool instead of relying on it to complete everything without understanding it.