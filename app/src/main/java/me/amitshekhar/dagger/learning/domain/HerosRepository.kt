package me.amitshekhar.dagger.learning.domain

import com.bumptech.glide.integration.ktx.ExperimentGlideFlows
import kotlinx.coroutines.flow.Flow
import me.amitshekhar.dagger.learning.data.remote.dto.HerosDtoItem
import me.amitshekhar.dagger.learning.data.remote.util.Resource

@OptIn(ExperimentGlideFlows::class)
interface HerosRepository {

    fun getHearoes(): Flow<Resource<List<HerosDtoItem>>>
}