package com.example.a30days.data

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.example.a30days.R


data class Post (
    @DrawableRes val imageResourceId: Int,
    @StringRes val title: Int,
    @StringRes val content: Int
)

val posts = listOf (
    Post(R.drawable.post1, R.string.title1, R.string.content1),
    Post(R.drawable.post2, R.string.title2, R.string.content2),
    Post(R.drawable.post3, R.string.title3, R.string.content3),
    Post(R.drawable.post4, R.string.title4, R.string.content4),
    Post(R.drawable.post5, R.string.title5, R.string.content5),
    Post(R.drawable.post6, R.string.title6, R.string.content6),
    Post(R.drawable.post7, R.string.title7, R.string.content7),
    Post(R.drawable.post8, R.string.title8, R.string.content8),
    Post(R.drawable.post9, R.string.title9, R.string.content9),
    Post(R.drawable.post10, R.string.title10, R.string.content10),
    Post(R.drawable.post11, R.string.title11, R.string.content11),
    Post(R.drawable.post12, R.string.title12, R.string.content12),
    Post(R.drawable.post13, R.string.title13, R.string.content13),
    Post(R.drawable.post14, R.string.title14, R.string.content14),
    Post(R.drawable.post15, R.string.title15, R.string.content15),
    Post(R.drawable.post16, R.string.title16, R.string.content16),
    Post(R.drawable.post17, R.string.title17, R.string.content17),
    Post(R.drawable.post18, R.string.title18, R.string.content18),
    Post(R.drawable.post19, R.string.title19, R.string.content19),
    Post(R.drawable.post20, R.string.title20, R.string.content20),
    Post(R.drawable.post21, R.string.title21, R.string.content21),
    Post(R.drawable.post22, R.string.title22, R.string.content22),
    Post(R.drawable.post23, R.string.title23, R.string.content23),
    Post(R.drawable.post24, R.string.title24, R.string.content24),
    Post(R.drawable.post25, R.string.title25, R.string.content25),
    Post(R.drawable.post26, R.string.title26, R.string.content26),
    Post(R.drawable.post27, R.string.title27, R.string.content27),
    Post(R.drawable.post28, R.string.title28, R.string.content28),
    Post(R.drawable.post29, R.string.title29, R.string.content29),
    Post(R.drawable.post30, R.string.title30, R.string.content30)
)