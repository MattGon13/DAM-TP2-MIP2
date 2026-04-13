# Architecture
The app follows the MVVM architecture pattern.

## Layers
- **Model:** Is responsible for the data and business logic of the app. It contains the data models and the repositories.
- **ViewModel:** Is responsible for the UI logic of the app. It contains the ViewModels and the Repositories.
- **View:** Is responsible for the UI of the app. It contains the Activities.

## Flow
- The View observes the ViewModel.
- The ViewModel observes the Model.
- The Model updates the ViewModel.
- The ViewModel updates the View.


