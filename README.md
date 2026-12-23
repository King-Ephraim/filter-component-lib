# filter-component-lib

[![](https://jitpack.io/v/King-Ephraim/filter-component-lib.svg)](https://jitpack.io/#King-Ephraim/filter-component-lib)

Composant de filtrage dynamique réutilisable pour **Jakarta Faces (Jakarta EE 10+ / Java 17+)**.

**Démo interactive & documentation :** [https://king-ephraim.github.io/filter-component-lib/](https://king-ephraim.github.io/filter-component-lib/)

<img width="1326" height="740" alt="image" src="https://github.com/user-attachments/assets/7ec1c7c8-dd3e-429b-b8a3-35988ffc7702" />


Il fournit le tag composite **`<e:filter>`**, l'API fluide **`FilterableFields`**, le moteur de filtrage **`FilterService`** et ses ressources autonomes (CSS, JS, convertisseur `OperationConverter` et templates XHTML), sans dépendance Tailwind ni CDN.

---

## Prérequis

- **Java 17+** et **Jakarta EE 10+** (testé sur **Payara Server 6**).
- `WEB-INF/beans.xml` configuré (`bean-discovery-mode="annotated"`).
- `FacesServlet` mappé sur `*.xhtml` dans `WEB-INF/web.xml`.
- Vues hôtes structurées avec **`<h:head>`** et **`<h:body>`** (requis pour l'injection automatique du CSS/JS embarqués).

---

## Installation

### Maven via JitPack (recommandé)

```xml
<repositories>
    <repository>
        <id>jitpack.io</id>
        <url>https://jitpack.io</url>
    </repository>
</repositories>

<dependencies>
    <dependency>
        <groupId>com.github.King-Ephraim</groupId>
        <artifactId>filter-component-lib</artifactId>
        <version>v1.0.0</version>
    </dependency>
</dependencies>
```

### Téléchargement direct

Récupérez **`filter-component-lib-1.0.0.jar`** dans la section **Releases** du dépôt et ajoutez-le à votre projet (`WEB-INF/lib`).

---

## Intégration en 3 étapes

### 1. Déclarer les champs filtrables (`FilterableFields`)

Utilisez le builder fluide `FilterableFields.nouveau()` puis récupérez la liste via `.getFields()`. Les opérateurs sont des singletons accessibles via `.getINSTANCE()`.

```java
FilterableFields champs = FilterableFields.nouveau()
        .text("marque", "Marque", OperatorNotEqual.getINSTANCE())
        .number("prix", "Prix")
        .bool("disponible", "Disponible")
        .date("dateCreation", "Date de création",
                OperatorBetween.getINSTANCE(),
                LocalDate.of(2025, 1, 1), LocalDate.of(2025, 12, 31))
        .enumeration("statut", "Statut", StatutProduit.class)
        .radio("categorie", "Catégorie", categories, "nom", "id");

this.champsDisponibles = champs.getFields();
```

#### Surcharges utiles par type de champ

| Méthode | Paramètres |
| :--- | :--- |
| `.text(...)` | `(name, displayName)` · `(..., defaultOp)` · `(..., defaultOp, defaultValue)` · `(..., defaultOp, defaultValue, Operation... ops)` |
| `.number(...)` | `(name, displayName)` · `(..., defaultOp)` · `(..., defaultOp, Double val1, Double val2)` · `(..., defaultOp, Double val, Operation... ops)` |
| `.date(...)` | `(name, displayName)` · `(..., defaultOp)` · `(..., defaultOp, LocalDate d1, LocalDate d2)` · `(..., defaultOp, LocalDate d, Operation... ops)` |
| `.bool(...)` | `(name, displayName)` · `(..., defaultOp)` · `(..., defaultOp, Boolean defaultValue)` · `(..., defaultOp, Boolean val, Operation... ops)` |
| `.enumeration(...)` | `(name, displayName, enumClass)` · `(..., defaultOp)` · `(..., defaultOp, String defaultValue)` · `(..., defaultOp, String val, Operation... ops)` |
| `.dropDown(...)` | `(name, displayName, List<T> values, itemLabel, itemValue)` · `(..., defaultOp)` · `(..., defaultOp, T defaultValue)` |
| `.radio(...)` | `(name, displayName, List<T> values, itemLabel, itemValue)` |
| `.dropDown(...)` | `(name, displayName, List<T> values, itemLabel, itemValue)` · `(..., defaultOp)` · `(..., defaultOp, T defaultValue)` · `(..., defaultOp, T defaultValue, Operation... ops)` |
| `.checkBox(...)` | `(name, displayName, List<T> values, itemLabel, itemValue)` · `(..., defaultOp)` · `(..., defaultOp, List<T> defaultValue)` · `(..., defaultOp, List<T> defaultValue, Operation... ops)` |
| `.radio(...)` | `(name, displayName, List<T> values, itemLabel, itemValue)` · `(..., defaultOp)` · `(..., defaultOp, T defaultValue)` · `(..., defaultOp, T defaultValue, Operation... ops)` |
| `.multiSelect(...)` | `(name, displayName, List<T> values, itemLabel, itemValue)` · `(..., defaultOp)` · `(..., defaultOp, List<T> defaultValue)` · `(..., defaultOp, List<T> defaultValue, Operation... ops)` |

> **Note :** `dropDown` et `radio` prennent une valeur par défaut simple (`T`), tandis que `checkBox` et `multiSelect` attendent une liste (`List<T>`). Le paramètre `Operation... ops` restreint la liste des opérateurs proposés à `defaultOp` suivi des opérateurs passés (validés et dédupliqués automatiquement).



#### Opérateurs disponibles (`com.artemis.filter.Operateurs`)

- **Texte / Égalité** : `OperatorEqual`, `OperatorNotEqual`, `OperatorContains`, `OperatorStartsWith`, `OperatorEndsWith`
- **Nombres / Plages** : `OperatorGreaterThan`, `OperatorGreaterOrEqual`, `OperatorLessThan`, `OperatorLessOrEqual`, `OperatorBetween`
- **Dates** : `OperatorBefore`, `OperatorAfter`, `OperatorBetween`
- **Booléens** : `OperatorIsTrue`, `OperatorIsFalse`
- **Listes / Sélections multiples** : `OperatorIn`, `OperatorNotIn`

---

### 2. Brancher sa source de données et appeler `FilterService`

Dans un bean **`@Named` + `@ViewScoped`** implémentant `Serializable`, conservez **3 listes** : `champsDisponibles`, `lignesFiltres` (gérées par le composant) et la liste filtrée affichée dans votre vue (`produitsAffiches`).

```java
@Named("filterBean")
@ViewScoped
public class FilterBean implements Serializable {

    private List<FilterableField> champsDisponibles;
    private List<FilterLine> lignesFiltres;
    private List<Produit> produitsAffiches;

    private transient ProduitService produitService;
    private transient FilterService<Produit> filterService;

    @PostConstruct
    public void init() {
        this.produitService = ProduitService.getINSTANCE();
        this.filterService = new FilterService<>();

        this.champsDisponibles = FilterableFields.nouveau()
                // ... vos champs (voir étape 1)
                .getFields();

        this.lignesFiltres = new ArrayList<>();
        // Source initiale complète affichée avant tout filtrage
        this.produitsAffiches = this.produitService.getProduits();
    }

    // Appelée par le bouton "Appliquer" du composant <e:filter>
    public void appliquerFiltre() {
        if (this.produitService == null) {
            this.produitService = ProduitService.getINSTANCE();
        }
        if (this.filterService == null) {
            this.filterService = new FilterService<>();
        }
        // Toujours passer la source COMPLÈTE en 1er argument
        this.produitsAffiches = this.filterService.filter(
                this.produitService.getProduits(),
                this.lignesFiltres
        );
    }

    // Getters / setters requis pour les 3 listes (setters sur champsDisponibles et lignesFiltres)
}
```

> **Comment remplacer par votre propre source de données :** remplacez simplement `this.produitService.getProduits()` par votre liste source (service métier, résultat de requête BDD, cache, etc.). Passez toujours la **liste complète non filtrée** à `filterService.filter(sourceComplete, lignesFiltres)`, sinon la suppression d'un critère ne restaurera pas les lignes masquées.

---

### 3. Intégrer `<e:filter>` dans la vue XHTML

Déclarez le namespace `xmlns:e="jakarta.faces.composite/e"` puis placez `<e:filter>` à l'intérieur d'un **`<h:form>`** :

```xml
<html xmlns="[http://www.w3.org/1999/xhtml](http://www.w3.org/1999/xhtml)"
      xmlns:h="jakarta.faces.html"
      xmlns:e="jakarta.faces.composite/e">
    <h:head>...</h:head>
    <h:body>
        <h:form id="formList">
            <e:filter fields="#{filterBean.champsDisponibles}"
                      value="#{filterBean.lignesFiltres}"
                      action="#{filterBean.appliquerFiltre()}" />

            <!-- Votre tableau lié à #{filterBean.produitsAffiches} -->
        </h:form>
    </h:body>
</html>
```

| Attribut | Type | Rôle |
| :--- | :--- | :--- |
| `fields` | `List<FilterableField>` | Champs proposés dans le sélecteur d'ajout |
| `value` | `List<FilterLine>` | Lignes de filtre actives (mutée automatiquement par ajout/suppression) |
| `action` | `void action()` | Méthode déclenchée au clic sur **Appliquer** |

---

## Points d'attention

- **Noms de propriétés** : le premier paramètre `name` (ainsi que `itemLabel` et `itemValue` pour les listes de choix) doit correspondre **exactement** aux getters Java de vos classes (lecture par introspection `PropertyDescriptor`).
- **Objets de choix (`radio`, `dropDown`, `checkBox`, `multiSelect`)** : implémentez `Serializable`, `equals` et `hashCode` sur vos classes (ex. `Categorie`).
- **Bean `@ViewScoped`** : les champs `transient` (services non sérialisables) doivent être réinitialisés s'ils sont `null` dans `appliquerFiltre()`.
- **Champ booléen** : aucune saisie de valeur n'est requise, le filtrage passe uniquement par l'opérateur (`OperatorIsTrue` / `OperatorIsFalse`).
