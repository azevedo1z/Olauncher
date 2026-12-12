package app.olauncher.helper

import java.text.Normalizer

private val diacriticsRegex = Regex("\\p{InCombiningDiacriticalMarks}+")
private val separatorsRegex = Regex("[-_+,.`'\\s\\p{Z}]")

/**
 * True if [appLabel] matches [query] for the app-drawer search: either a plain
 * case-insensitive substring match, or a match once both sides are normalised
 * (diacritics stripped, separator characters removed) — e.g. "cafe" matches
 * "Café", and "googlemaps" matches "Google Maps".
 */
fun appLabelMatches(appLabel: String, query: CharSequence): Boolean =
    AppSearchQuery(query).matches(appLabel, appLabel.normalizeForSearch())

/**
 * A search query normalised once, so filtering the whole app list per keystroke does not
 * re-normalise the query for every app. Pass each label's cached [normalizeForSearch] form.
 */
class AppSearchQuery(query: CharSequence) {
    private val trimmedQuery = query.trim()
    private val normalizedQuery = query.normalizeForSearch()

    fun matches(appLabel: String, normalizedAppLabel: String): Boolean =
        appLabel.contains(trimmedQuery, true)
                || (normalizedQuery.isNotEmpty() && normalizedAppLabel.contains(normalizedQuery, true))
}

fun CharSequence.normalizeForSearch(): String =
    Normalizer.normalize(this, Normalizer.Form.NFD)
        .replace(diacriticsRegex, "")
        .replace(separatorsRegex, "")
