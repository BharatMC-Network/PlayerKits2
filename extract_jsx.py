import os

file_path = os.path.join('bmc', 'frontend', 'src', 'pages', 'CheckoutPage.tsx')
with open(file_path, 'r', encoding='utf-8') as f:
    code = f.read().replace('\r\n', '\n')

marker = '    if (cartItems.length === 0) {\n        return null;\n    }\n\n    return (\n'
idx = code.find(marker)
end_marker = '\nexport default CheckoutPage;\n'
idx_end = code.rfind(end_marker)

print(f"Indices: {idx} to {idx_end}")

jsx = code[idx + len(marker):idx_end]
with open('extracted_jsx.txt', 'w', encoding='utf-8') as f:
    f.write(jsx)

print("Extracted JSX successfully, lines:", len(jsx.splitlines()))

