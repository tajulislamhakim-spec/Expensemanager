    val options = if (isIncome) incomeSources else costCategories

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (isIncome) "Add earning" else "Add cost") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row {
                    FilterChip(selected = !isIncome, onClick = { isIncome = false; category = costCategories.first() }, label = { Text("Cost") })
                    Spacer(Modifier.width(8.dp))
                    FilterChip(selected = isIncome, onClick = { isIncome = true; category = incomeSources.first() }, label = { Text("Earning") })
                }
                ExposedDropdownMenuBox(expanded = expanded, onExpandedChange = { expanded = it }) {
                    OutlinedTextField(
                        value = category, onValueChange = {}, readOnly = true,
                        label = { Text(if (isIncome) "Source" else "Category") },
                        modifier = Modifier.menuAnchor()
                    )
                    ExposedDropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                        options.forEach { o ->
                            DropdownMenuItem(text = { Text(o) }, onClick = { category = o; expanded = false })
                        }
                    }
                }
                OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("Note (optional)") })
                OutlinedTextField(
                    value = amount, onValueChange = { amount = it }, label = { Text("Amount") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal)
                )
            }
        },
        confirmButton = {
            TextButton(onClick = {
                val a = amount.toDoubleOrNull()
                if (a != null && a > 0) onSave(title.ifBlank { category }, a, isIncome, category)
            }) { Text("Save") }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel") } }
    )
}
