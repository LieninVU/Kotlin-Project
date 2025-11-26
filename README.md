# Spaceflight News

A simple Android application for browsing spaceflight news articles, built with XML and Fragments according to the principles of Clean Architecture.

## Features

*   **Browse Articles:** View a list of the latest articles from the Spaceflight News API.
*   **Favorites:** Add and remove articles from your personal favorites list.
*   **Offline Access:** Your favorite articles are saved locally on your device for offline viewing, and the favorite status is synced with the main articles list.

## Architecture

The application follows the principles of **Clean Architecture**. The code is divided into three main layers:

*   **Presentation (UI):** This layer is built with **XML and Fragments**. It uses the **MVVM (Model-View-ViewModel)** pattern to separate UI logic from business logic. `ViewBinding` is used for safe access to views, and `Jetpack Navigation` handles screen transitions.

*   **Domain:** This layer contains the core business logic of the application, encapsulated in **UseCases**. It is a pure Kotlin module with no dependencies on the Android framework.

*   **Data:** This layer is responsible for providing data to the application. It includes a **Repository** that fetches data from a remote data source (**Retrofit**) and a local data source (**Room**).

## Technologies Used

*   **Kotlin:** The primary programming language.
*   **XML & Fragments:** For building the user interface.
*   **ViewBinding:** To safely access views in XML layouts.
*   **Koin:** For Dependency Injection.
*   **Retrofit:** For making network requests to the Spaceflight News API.
*   **Room:** For local database storage of favorite articles, with **KSP** for annotation processing.
*   **Coil:** For asynchronous image loading.
*   **Jetpack Navigation Component:** For navigating between screens.
*   **Coroutines & Flow:** For managing asynchronous operations.
