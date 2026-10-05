# musicBrainz-kt

Kotlin-библиотека для работы с API MusicBrainz.
(Обновляется по мере развития моего приложения Garden, если тут чего-то нету, то оно скоро будет)

Чтобы начать работу, создайте MusicBrainzClient(), в нём находятся все функции, например MusicBrainzClient().search.searchArtists(artistName, limit)

ВАЖНО: При создании клиента библиотеки указывайте осмысленный User-Agent, это требование api MusicBrainz!
ОЧЕНЬ ВАЖНО: В httpClient указывайте json → ignoreUnknownKeys = true