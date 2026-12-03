package com.example.myprofileapp

data class ProfileUiState(
    val name: String = "Jundi Lamtara",
    val bio: String = "Informatics Engineering Student | Fullstack Developer Enthusiast",
    val email: String = "jundilamtara0103@gmail.com",
    val phone: String = "085266327028",
    val location: String = "Lampung, Indonesia",
    val showContact: Boolean = true,
    val isDarkMode: Boolean = false
)