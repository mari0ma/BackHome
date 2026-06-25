package com.example.backhome.ui.theme.components



import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import com.example.backhome.R


@Composable
fun SearchBar(
    query: String,
    onQueryChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    OutlinedTextField(
        value         = query,
        onValueChange = onQueryChange,
        placeholder   = { Text(stringResource(R.string.search)) },
        leadingIcon   = {
            Icon(
                Icons.Default.Search,
                contentDescription = stringResource(R.string.search),
                tint = colorResource(R.color.text_secondary)
            )
        },
        singleLine = true,
        shape      = RoundedCornerShape(50),
        modifier   = modifier.fillMaxWidth(),
        colors     = OutlinedTextFieldDefaults.colors(
            focusedBorderColor      = colorResource(R.color.dark_green),
            unfocusedBorderColor    = colorResource(R.color.border_light),
            focusedContainerColor   = colorResource(R.color.card_background),
            unfocusedContainerColor = colorResource(R.color.card_background),
            focusedTextColor        = colorResource(R.color.text_primary),
            unfocusedTextColor      = colorResource(R.color.text_primary)
        )
    )
}



