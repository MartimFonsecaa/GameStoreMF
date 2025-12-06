package com.example.gamestoremf.ui.detail

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.gamestoremf.model.Game
import com.example.gamestoremf.model.SampleData
import com.example.gamestoremf.model.StoreItem
import com.example.gamestoremf.ui.theme.GameStoreMFTheme
import java.io.Serializable

class GameDetailActivity : ComponentActivity() {

    companion object {
        const val EXTRA_GAME = "extra_game"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val game = intent.getSerializableExtra(EXTRA_GAME) as? Game

        setContent {
            GameStoreMFTheme {
                if (game != null) {
                    GameDetailScreen(
                        game = game,
                        onBackClick = { finish() }
                    )
                } else {
                    Text(text = "Erro ao carregar o jogo")
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GameDetailScreen(
    game: Game,
    onBackClick: () -> Unit
) {
    val context = LocalContext.current
    var selectedItem by remember { mutableStateOf<StoreItem?>(null) }

    // ESTADO DO FAVORITO
    var isFavorite by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.Filled.ArrowBack,
                            contentDescription = "Voltar"
                        )
                    }
                },
                title = { Text(text = game.name) },
                actions = {
                    IconButton(onClick = { isFavorite = !isFavorite }) {
                        Icon(
                            imageVector = if (isFavorite)
                                Icons.Filled.Favorite
                            else
                                Icons.Filled.FavoriteBorder,
                            contentDescription = if (isFavorite)
                                "Remover dos favoritos"
                            else
                                "Adicionar aos favoritos",
                            tint = if (isFavorite)
                                MaterialTheme.colorScheme.error
                            else
                                MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

        Box(modifier = Modifier.fillMaxSize()) {
            GameDetailContent(
                modifier = Modifier.padding(innerPadding),
                game = game,
                onItemClick = { item -> selectedItem = item }
            )

            if (selectedItem != null) {
                ModalBottomSheet(
                    onDismissRequest = { selectedItem = null },
                    sheetState = sheetState
                ) {
                    val item = selectedItem!!
                    ItemBottomSheet(
                        item = item,
                        onBuyClick = {
                            val priceFormatted = String.format("%.2f", item.priceUsd)
                            Toast
                                .makeText(
                                    context,
                                    "Acabou de comprar o item ${item.name} por $$priceFormatted",
                                    Toast.LENGTH_LONG
                                )
                                .show()
                            selectedItem = null
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun GameDetailContent(
    modifier: Modifier = Modifier,
    game: Game,
    onItemClick: (StoreItem) -> Unit
) {
    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth()
            ) {
                Card(
                    modifier = Modifier.size(120.dp)
                ) {
                    Image(
                        painter = painterResource(id = game.imageResId),
                        contentDescription = "Imagem do jogo ${game.name}",
                        modifier = Modifier.fillMaxSize()
                    )
                }
                Spacer(modifier = Modifier.width(16.dp))
                Text(
                    text = game.description,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier
                        .weight(1f)
                        .align(Alignment.CenterVertically)
                )
            }
        }

        item {
            Text(
                text = "Purchasable Items",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
        }

        items(game.purchasableItems) { item ->
            StoreItemRow(
                item = item,
                onClick = { onItemClick(item) }
            )
        }
    }
}

@Composable
fun StoreItemRow(
    item: StoreItem,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Card(
            modifier = Modifier.size(64.dp)
        ) {
            Image(
                painter = painterResource(id = item.imageResId),
                contentDescription = "Imagem do item ${item.name}",
                modifier = Modifier.fillMaxSize()
            )
        }

        Spacer(modifier = Modifier.width(12.dp))

        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = item.name,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = item.shortDescription,
                style = MaterialTheme.typography.bodySmall,
                maxLines = 2
            )
        }

        val priceFormatted = String.format("%.2f", item.priceUsd)
        Text(
            text = "$$priceFormatted",
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.padding(start = 8.dp)
        )
    }
}

@Composable
fun ItemBottomSheet(
    item: StoreItem,
    onBuyClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = item.name,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )

        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Card(
                modifier = Modifier.size(72.dp)
            ) {
                Image(
                    painter = painterResource(id = item.imageResId),
                    contentDescription = "Imagem do item ${item.name}",
                    modifier = Modifier.fillMaxSize()
                )
            }
            Spacer(modifier = Modifier.width(16.dp))
            Text(
                text = item.longDescription,
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            val priceFormatted = String.format("%.2f", item.priceUsd)
            Text(
                text = "$$priceFormatted",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )

            Button(onClick = onBuyClick) {
                Text("Buy with 1-click")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GameDetailPreview() {
    GameStoreMFTheme {
        GameDetailScreen(
            game = SampleData.games.first(),
            onBackClick = {}
        )
    }
}
