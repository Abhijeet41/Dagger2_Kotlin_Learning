package me.amitshekhar.dagger.learning.data.remote.dto

import kotlinx.parcelize.Parcelize
import android.os.Parcelable
import com.google.gson.annotations.SerializedName

@Parcelize
data class HerosDto(

	@field:SerializedName("HerosDto")
	val herosDto: List<HerosDtoItem?>? = null
) : Parcelable

@Parcelize
data class HerosDtoItem(

	@field:SerializedName("createdby")
	val createdby: String? = null,

	@field:SerializedName("firstappearance")
	val firstappearance: String? = null,

	@field:SerializedName("imageurl")
	val imageurl: String? = null,

	@field:SerializedName("name")
	val name: String? = null,

	@field:SerializedName("publisher")
	val publisher: String? = null,

	@field:SerializedName("bio")
	val bio: String? = null,

	@field:SerializedName("team")
	val team: String? = null,

	@field:SerializedName("realname")
	val realname: String? = null
) : Parcelable
