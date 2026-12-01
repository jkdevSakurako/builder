# Builder - INF461

Le depot suit l'organisation du depot de reference : une classe Java par fichier, dans le
package `builder`. L'exemple du cours construit une pizza Reine ou une pizza piquante en
ordonnant la preparation de la pate, de la sauce et de la garniture. La variante ajoute une
pizza vegetarienne.

## Executer les deux versions

Depuis ce dossier, dans PowerShell :

```powershell
$sources = Get-ChildItem course-example\src -Recurse -Filter *.java
javac -d course-example\out $sources.FullName
java -cp course-example\out builder.Client

$sources = Get-ChildItem modified-example\src -Recurse -Filter *.java
javac -d modified-example\out $sources.FullName
java -cp modified-example\out builder.Client
```

Le dossier `diagrams` contiendra les modeles UML des deux versions.
