package com.example.flavorvault.data.remote

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.example.flavorvault.data.remote.dto.RecipeDto

class RecipePagingSource(
    private val api: RecipeApiService,
    private val query: String
) : PagingSource<Int, RecipeDto>() {

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, RecipeDto> {
        return try {
            val position = params.key ?: 0
            val response = api.searchRecipes(query).meals ?: emptyList()

            // Slice the list to simulate real pagination
            val pagedData = response.drop(position).take(params.loadSize)

            LoadResult.Page(
                data = pagedData,
                prevKey = if (position == 0) null else position - params.loadSize,
                nextKey = if (pagedData.isEmpty() || response.size <= position + params.loadSize) null else position + params.loadSize
            )
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, RecipeDto>): Int? = state.anchorPosition
}