package me.amitshekhar.dagger.learning.data.repository

import android.content.Context
import com.bumptech.glide.integration.ktx.ExperimentGlideFlows
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import me.amitshekhar.dagger.learning.R
import me.amitshekhar.dagger.learning.data.remote.MarvelApi
import me.amitshekhar.dagger.learning.data.remote.dto.HerosDtoItem
import me.amitshekhar.dagger.learning.data.remote.util.Resource
import me.amitshekhar.dagger.learning.di.ApplicationContext
import me.amitshekhar.dagger.learning.domain.HerosRepository
import javax.inject.Inject

@ExperimentGlideFlows
class HerosRepositoryImpl @Inject constructor(
    private val api: MarvelApi,
    @ApplicationContext private val context: Context
): HerosRepository {

    override fun getHearoes(): Flow<Resource<List<HerosDtoItem>>> {
        return flow<Resource<List<HerosDtoItem>>> {
            emit(Resource.Loading())
            try {
                val result = api.getHeroes()
                emit(Resource.Success(result))
            } catch (e: Exception) {
                e.printStackTrace()
                emit(Resource.Error(message = context.getString(R.string.oops_something_went_wrong), data = null))
            }
        }.flowOn(Dispatchers.IO)
    }
}