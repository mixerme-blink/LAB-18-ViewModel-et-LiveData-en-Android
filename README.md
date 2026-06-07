# ViewModelLiveDataDemoEnrichi

Projet Android Java pour comparer une variable classique d'Activity avec une
valeur geree par `ViewModel`, `LiveData` et `SavedStateHandle`.

## Ouverture dans Android Studio

1. Ouvrir Android Studio.
2. Choisir `File > Open`.
3. Selectionner le dossier `ViewModelLiveDataDemoEnrichi`.
4. Attendre la synchronisation Gradle.
5. Lancer l'application sur un emulateur ou un telephone.

## Ce que le projet montre

- Une variable d'instance dans `MainActivity` doit etre restauree manuellement
  avec `onSaveInstanceState`.
- `CounterViewModel` survit automatiquement aux changements de configuration
  comme la rotation.
- `LiveData` met a jour l'interface uniquement quand l'Activity est active.
- `MutableLiveData` reste prive dans le ViewModel, tandis que l'Activity ne voit
  que `LiveData`.
- `setValue()` est utilise depuis le thread principal.
- `postValue()` est utilise depuis un thread background.
- `SavedStateHandle` restaure le compteur apres une recreation plus forte que la
  simple rotation, lorsque l'etat sauvegarde est disponible.

## Fichiers importants

- `app/src/main/java/com/example/viewmodellivedatademoenrichi/MainActivity.java`
- `app/src/main/java/com/example/viewmodellivedatademoenrichi/CounterViewModel.java`
- `app/src/main/res/layout/activity_main.xml`
- `app/build.gradle`

## Tests rapides

1. Incrementez le compteur vert.
2. Tournez l'ecran.
3. La valeur reste presente grace au `ViewModel`.
4. Testez le bouton background : il utilise `postValue()`.
5. Comparez avec le compteur bleu, qui represente l'ancienne approche avec
   sauvegarde manuelle dans un `Bundle`.

## Remarque importante

Un `ViewModel` ne survit pas a lui seul a un vrai arret du processus. Il survit
aux changements de configuration. Pour restaurer une valeur apres process death,
on ajoute `SavedStateHandle`, comme dans ce projet.
