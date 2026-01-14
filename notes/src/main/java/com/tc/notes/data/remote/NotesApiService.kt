package com.tc.notes.data.remote

import com.tc.notes.data.Note
import retrofit2.Call
import retrofit2.http.GET


interface NotesApiService {

    @GET("notes")
    fun fetchNotes(): Call<List<Note>> // TODO: not sure which Call to import

    /*
Retrofit's Call<T> (from retrofit2.Call) is an object that represents a single HTTP request/response pair. It’s generic over the expected response body type T. Key points:
You can execute it synchronously with execute() (returns Response<T>).
Or asynchronously with enqueue(Callback<T>).
It supports cancel(), clone(), request(), isExecuted(), isCanceled().
In Kotlin, preferring suspend service methods (coroutines) is often cleaner than using Call.

     Notice this is an old way of doing things before Retrofit supported suspend coroutines.
     used with a Thread that you can see in the view model

     */


}

