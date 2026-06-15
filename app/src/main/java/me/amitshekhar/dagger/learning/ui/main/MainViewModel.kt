package me.amitshekhar.dagger.learning.ui.main

import android.content.Context
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import me.amitshekhar.dagger.learning.R
import me.amitshekhar.dagger.learning.data.remote.dto.HerosDtoItem
import me.amitshekhar.dagger.learning.data.remote.util.Resource
import me.amitshekhar.dagger.learning.di.ApplicationContext
import me.amitshekhar.dagger.learning.domain.HerosRepository
import javax.inject.Inject
import javax.inject.Singleton


@Singleton
class MainViewModel @Inject constructor(
    private val repository: HerosRepository,
    @ApplicationContext private val context: Context
) : ViewModel() {
    private val _heroState = mutableStateOf(HeroState())
    val heroState: State<HeroState> = _heroState

    init {
        getHeroApi()
    }

    private fun getHeroApi() {
        viewModelScope.launch {
            repository.getHearoes().collect { result->
                when(result){
                    is Resource.Success -> {
                        _heroState.value = _heroState.value.copy(
                            listOfHeros = result.data ?: emptyList(),
                            error = "",
                            isLoading = false
                        )
                    }
                    is Resource.Error -> {
                        _heroState.value = _heroState.value.copy(
                            listOfHeros = emptyList(),
                            error = result.message ?: context.getString(R.string.oops_something_went_wrong),
                            isLoading = false
                        )
                    }
                    is Resource.Loading -> {
                        _heroState.value = _heroState.value.copy(
                            listOfHeros = emptyList(),
                            error = "",
                            isLoading = true
                        )
                    }
                }

            }
        }
    }

}

@Immutable
data class HeroState(
    val listOfHeros: List<HerosDtoItem> = emptyList(),
    val isLoading: Boolean = false,
    val error: String = ""
)
