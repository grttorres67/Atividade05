package com.example.atividade05jetpack.ui.ListasAnimações

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.animateContentSize
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.atividade05jetpack.Message
import com.example.atividade05jetpack.R
import com.example.atividade05jetpack.ui.theme.Atividade05JetPackTheme

/**
 * Lição 4: listas e animações
 */
@Composable
fun MessageCard(msg: Message) {
    Row(modifier = Modifier.padding(all = 8.dp)) {
        Image(
            painter = painterResource(R.drawable.ic_launcher_foreground),
            contentDescription = null,
            modifier = Modifier
                .size(40.dp)
                .clip(CircleShape)
                .border(1.5.dp, MaterialTheme.colorScheme.secondary, CircleShape)
        )
        Spacer(modifier = Modifier.width(8.dp))

        // Monitoramos se a mensagem está expandida ou não nesta variável
        var isExpanded by remember { mutableStateOf(false) }
        // surfaceColor será atualizada gradualmente de uma cor para outra
        val surfaceColor by animateColorAsState(
            if (isExpanded) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.surface,
            label = "surfaceColorAnimation"
        )

        // Alternamos a variável isExpanded quando clicamos nesta Column
        Column(modifier = Modifier.clickable { isExpanded = !isExpanded }) {
            Text(
                text = msg.author,
                color = MaterialTheme.colorScheme.secondary,
                style = MaterialTheme.typography.titleSmall
            )

            Spacer(modifier = Modifier.height(4.dp))

            Surface(
                shape = MaterialTheme.shapes.medium,
                shadowElevation = 1.dp,
                // a cor de surfaceColor mudará gradualmente de primary para surface
                color = surfaceColor,
                // animateContentSize mudará o tamanho da Surface gradualmente
                modifier = Modifier.animateContentSize().padding(1.dp)
            ) {
                Text(
                    text = msg.body,
                    modifier = Modifier.padding(all = 4.dp),
                    // Se a mensagem estiver expandida, exibimos todo o seu conteúdo
                    // caso contrário, exibimos apenas a primeira linha
                    maxLines = if (isExpanded) Int.MAX_VALUE else 1,
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}

@Composable
fun Conversation(messages: List<Message>) {
    LazyColumn {
        items(messages) { message ->
            MessageCard(message)
        }
    }
}

@Preview
@Composable
fun PreviewConversation() {
    Atividade05JetPackTheme {
        Conversation(SampleData.conversationSample)
    }
}

/**
 * Dados de exemplo para a conversa
 */
object SampleData {
    val conversationSample = listOf(
        Message("Lexi", "Testando o Jetpack Compose!"),
        Message("Lexi", "Layouts, Material Design, Listas e Animações."),
        Message("Lexi", "É muito fácil criar interfaces declarativas."),
        Message("Lexi", "E as animações são muito fluidas."),
        Message("Lexi", "Gostou do tutorial?"),
        Message("Lexi", "Vamos continuar aprendendo mais sobre Android."),
        Message("Lexi", "Compose é o futuro do desenvolvimento UI no Android."),
        Message("Lexi", "Até a próxima lição!")
    )
}
