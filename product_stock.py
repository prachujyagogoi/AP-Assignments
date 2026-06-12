products = [
    {"name": "Pen", "stock": 25},
    {"name": "Notebook", "stock": 8},
    {"name": "Pencil", "stock": 5},
    {"name": "Eraser", "stock": 15},
    {"name": "Marker", "stock": 3}
]

print("Products with stock less than 10:")

for product in products:
    if product["stock"] < 10:
        print(product["name"], "-", product["stock"])
