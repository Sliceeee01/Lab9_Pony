package com.example.pony_wiki.data

import com.example.pony_wiki.R
import com.example.pony_wiki.model.Pony

class Datasource {
    fun loadPonyList(): List<Pony> {
        return listOf(
            Pony(
                titleResourceId = R.string.pony1,
                descriptionResourceId = R.string.pony1_description,
                imageResourceId = R.drawable.pony1
            ),
            Pony(
                titleResourceId = R.string.pony2,
                descriptionResourceId = R.string.pony2_description,
                imageResourceId = R.drawable.pony2
            ),
            Pony(
                titleResourceId = R.string.pony3,
                descriptionResourceId = R.string.pony3_description,
                imageResourceId = R.drawable.pony3
            ),
            Pony(
                titleResourceId = R.string.pony4,
                descriptionResourceId = R.string.pony4_description,
                imageResourceId = R.drawable.pony4
            ),
            Pony(
                titleResourceId = R.string.pony5,
                descriptionResourceId = R.string.pony5_description,
                imageResourceId = R.drawable.pony5
            ),
            Pony(
                titleResourceId = R.string.pony6,
                descriptionResourceId = R.string.pony6_description,
                imageResourceId = R.drawable.pony6
            )
        )
    }
}