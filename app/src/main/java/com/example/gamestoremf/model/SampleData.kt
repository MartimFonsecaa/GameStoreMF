package com.example.gamestoremf.model

import com.example.gamestoremf.R

object SampleData {

    val games: List<Game> = listOf(
        eaSports26(),
        clashRoyale()
    )

    private fun eaSports26(): Game {
        val items = listOf(
            StoreItem(
                id = 1,
                name = "FIFA Points 2200",
                shortDescription = "Pack de 2200 FIFA Points para gastar em packs e modos online.",
                longDescription = "Pack de 2200 FIFA Points para utilizares em modos online, como Ultimate Team. " +
                        "Perfeito para abrir vários packs promocionais ou participar em drafts especiais.",
                priceUsd = 19.99,
                imageResId = R.drawable.fifapoints_removebg_preview
            ),
            StoreItem(
                id = 2,
                name = "Carta Cristiano Ronaldo",
                shortDescription = "Carta especial do Cristiano Ronaldo para o teu Ultimate Team.",
                longDescription = "Carta de alta classificação do Cristiano Ronaldo, uma das cartas mais " +
                        "desejadas para melhorar o ataque da tua equipa no Ultimate Team.",
                priceUsd = 29.99,
                imageResId = R.drawable.ronaldo_removebg_preview
            ),
            StoreItem(
                id = 3,
                name = "Pack de Jogadores Premium",
                shortDescription = "Pack com vários jogadores raros para reforçar o plantel.",
                longDescription = "Um pack premium com vários jogadores raros de diferentes ligas. " +
                        "Ideal para reforçar o plantel rapidamente e testar novas táticas.",
                priceUsd = 12.99,
                imageResId = R.drawable.pack_removebg_preview
            )
        )

        return Game(
            id = 1,
            name = "EA SPORTS 26",
            companyName = "Mega Game Store",
            description = "EA SPORTS 26 é o simulador de futebol de nova geração, " +
                    "com modos competitivos online, Ultimate Team e jogabilidade realista.",
            imageResId = R.drawable.fifacover,
            purchasableItems = items
        )
    }

    private fun clashRoyale(): Game {
        val items = listOf(
            StoreItem(
                id = 4,
                name = "Moedas de Ouro",
                shortDescription = "Pacote grande de moedas para fazer upgrades às tuas cartas.",
                longDescription = "Pacote de moedas de ouro suficiente para melhorares várias cartas " +
                        "e subires o nível das tuas tropas principais.",
                priceUsd = 9.99,
                imageResId = R.drawable.moedas_clash
            ),
            StoreItem(
                id = 5,
                name = "Gemas",
                shortDescription = "Gemas para acelerar baús e comprar ofertas especiais.",
                longDescription = "Pack de gemas que podes utilizar para acelerar baús, comprar emotes, " +
                        "ofertas especiais e muito mais dentro do Clash Royale.",
                priceUsd = 14.99,
                imageResId = R.drawable.gemas_removebg_preview
            ),
            StoreItem(
                id = 6,
                name = "Pass Royale",
                shortDescription = "Passe de temporada com recompensas exclusivas.",
                longDescription = "O Pass Royale desbloqueia recompensas exclusivas, pistas de prémios, " +
                        "baús especiais e boosters durante toda a temporada.",
                priceUsd = 10.99,
                imageResId = R.drawable.pass_royale500x500
            )
        )

        return Game(
            id = 2,
            name = "Clash Royale",
            companyName = "Mega Game Store",
            description = "Clash Royale é um jogo de estratégia em tempo real com batalhas 1v1 e 2v2, " +
                    "coleção de cartas e arenas competitivas.",
            imageResId = R.drawable.clashcover,
            purchasableItems = items
        )
    }
}
