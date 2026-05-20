package com.example.pony_wiki.model

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes

data class Pony(
    @StringRes val titleResourceId: Int,
    @StringRes val descriptionResourceId: Int,
    @DrawableRes val imageResourceId: Int
)