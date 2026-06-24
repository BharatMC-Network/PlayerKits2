import os

search_dir = r"d:\BharatMC\BharatMC V5.0\Plugins"
keywords = ["order_fail", "broadcast", "subType"]

print("Searching for keywords in Java files...")
for root, dirs, files in os.walk(search_dir):
    for file in files:
        if file.endswith(".java"):
            file_path = os.path.join(root, file)
            try:
                with open(file_path, "r", encoding="utf-8", errors="ignore") as f:
                    content = f.read()
                    for kw in keywords:
                        if kw in content:
                            print(f"Match found for '{kw}' in {file_path}")
            except Exception as e:
                pass
