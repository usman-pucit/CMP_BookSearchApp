package org.example.project.book.domain.presentation.components

import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import org.example.project.book.domain.Book

@Composable
fun BookList(
    books: List<Book>,
    onItemClick: (Book) -> Unit,
    modifier: Modifier = Modifier,
    scrollState: LazyListState = rememberLazyListState()
) {
    LazyColumn() {
        items(
           items = books,
            key = {it.id}
        ) { book ->
            BookListItem(
                book = book,
                onItemClick = onItemClick,
                modifier = modifier
            )
        }
    }
}