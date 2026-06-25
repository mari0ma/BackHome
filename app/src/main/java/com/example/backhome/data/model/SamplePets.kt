package com.example.backhome.data.model


/**
 * TEMPORARY sample data — only for testing navigation and UI before
 * RescueGroupsApi / PetRepository is wired up. Delete this file once
 * HomeViewModel / SearchViewModel are pulling real data from the API.
 *
 * Field values mirror what the RescueGroups v5 API would actually return
 * (ageString, sizeGroup, sex, descriptionText, statuses.name, etc.)
 */
val samplePets = listOf(
    Pet(
        id                = "1",
        name              = "Max",
        breed             = "Golden Retriever",
        age               = "2 years",
        ageGroup          = "Young Adult",
        gender            = "Male",
        sizeGroup         = "Large",
        species           = "Dog",
        location          = "Maadi, Cairo",
        description       = "Max is a friendly, energetic dog who loves walks and belly rubs. Great with kids.",
        imageUrl          = null,
        status            = "Available",
        isAdoptionPending = false,
        isSpecialNeeds    = false
    ),
    Pet(
        id                = "2",
        name              = "Luna",
        breed             = "Tabby Cat",
        age               = "1 year",
        ageGroup          = "Young Adult",
        gender            = "Female",
        sizeGroup         = "Small",
        species           = "Cat",
        location          = "Heliopolis, Cairo",
        description       = "Luna is a calm, affectionate cat who enjoys sunny windowsills and quiet company.",
        imageUrl          = null,
        status            = "Available",
        isAdoptionPending = false,
        isSpecialNeeds    = false
    ),
    Pet(
        id                = "3",
        name              = "Rocky",
        breed             = "Beagle",
        age               = "3 years",
        ageGroup          = "Young Adult",
        gender            = "Male",
        sizeGroup         = "Medium",
        species           = "Dog",
        location          = "Zamalek, Cairo",
        description       = "Rocky is playful and curious, always ready for an adventure or a good sniff around the park.",
        imageUrl          = null,
        status            = "Adopted",
        isAdoptionPending = false,
        isSpecialNeeds    = false
    )
)