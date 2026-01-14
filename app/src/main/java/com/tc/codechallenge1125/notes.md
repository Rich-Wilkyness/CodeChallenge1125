
1. create json fake data
2. create our own data class 
3. Write a Retrofit interface to fetch weather data from this endpoint 
  - GET https://api.example.com/weather?city=Atlanta
4. use compose to display weather data 
5. Add loading & error states while fetching weather.


API STEPS:
1. get dependencies -> retrofit, gson, coroutines, compose, 
2. create data class for weather response
3. create retrofit interface
4. create repository to fetch data
5. create use case to get weather data
6. create viewmodel to hold weather data state
7. create compose ui to display weather data with loading & error states

Story:
- Service: “I know HTTP paths and JSON.”
- Repository: “I know how to get data, not from where.”
- RepositoryImpl: “I get it from this specific service.”
- Usecase: “I know what the app wants to do with the data.”


Initial Load of Data:
1. LaunchedEffect in Compose UI calls ViewModel to load data on first composition, set key to true 
    - `productViewModel.loadProducts()`
2. Init in the viewmodel
    - advantage -> recomposition does not trigger multiple loads for the same data
    - disadvantage -> testing is harder because load is called automatically on init
3. Couple data to a Flow collection lifecycle
    - have full control for testing
```kotlin
private val _productUiState = MutableStateFlow(false)
val productUiState = _productUiState
    // onStart is called when the first subscriber appears -> `val productListUiState by productViewModel.productListUiState.collectAsStateWithLifecycle()`
    .onStart { loadProducts() }
    // stateIn to share the flow in viewmodel scope, because viewmodel is tied to lifecycle of the screen
    // initial value is false
    // SharingStarted.WhileSubscribed(5000L) means the flow will stay active for 5 seconds after the last subscriber disappears
    // this means if the user quickly navigates away and back, we don't have to reload the data immediately (configuration change, quick navigation, etc.)
    // if no subscribers for more than 5 secs, loadProducts() will be called again on next subscription
    .stateIn(viewModelScope, SharingStarted.WhileSubsribed(5000L) , false)
```


DI STEPS:
1. add hilt dependencies
   - project gradle - `id("com.google.dagger.hilt.android") version "2.52" apply false`
   - module/app gradle - kapt and hilt plugins, hilt dependencies
2. create app module for providing retrofit, repository, use case, viewmodel
3. annotate viewmodel with @HiltViewModel
4. annotate repository and use case with @Inject constructor
5. annotate application class with @HiltAndroidApp
6. add @AndroidEntryPoint to activity hosting compose ui
7. inject viewmodel in activity using hiltViewModel()


TESTING STEPS:
1. add junit, mockito, espresso dependencies
2. write unit tests for repository, use case, and viewmodel
   - mock retrofit service to return fake data
   - mock repository in use case tests
   - mock use case in viewmodel tests
3. write ui tests for compose ui using espresso
4. run tests and verify all pass