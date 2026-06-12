from abc import ABC, abstractmethod


class LibraryItem(ABC):
    item_count = 0

    def __init__(self, title: str = "Unknown Title", year: int = 0):
        self.title = title
        self.year = year
        LibraryItem.item_count += 1

    @abstractmethod
    def displayInfo(self) -> None:
        pass

    @staticmethod
    def get_item_count() -> int:
        return LibraryItem.item_count


class Book(LibraryItem):
    def __init__(self, title: str = "Unknown Title", year: int = 0, author: str = "Unknown Author"):
        super().__init__(title, year)
        self.author = author

    def displayInfo(self) -> None:
        print("Item Type: Book")
        print("Title:", self.title)
        print("Year:", self.year)
        print("Author:", self.author)
        print("------------------------")


class DVD(LibraryItem):
    def __init__(
        self,
        title: str = "Unknown Title",
        year: int = 0,
        duration: int = 0,
        genre: str = "Unknown Genre"
    ):
        super().__init__(title, year)
        self.duration = duration
        self.genre = genre

    def displayInfo(self) -> None:
        print("Item Type: DVD")
        print("Title:", self.title)
        print("Year:", self.year)
        print("Duration:", self.duration, "minutes")
        print("Genre:", self.genre)
        print("------------------------")


def main() -> None:
    items: list[LibraryItem] = []

    book1 = Book("The Alchemist", 1988, "Paulo Coelho")
    book2 = Book("Clean Code", 2008, "Robert C. Martin")
    dvd1 = DVD("Inception", 2010, 148, "Science Fiction")
    dvd2 = DVD("Interstellar", 2014, 169, "Science Fiction")

    default_book = Book()

    items.append(book1)
    items.append(book2)
    items.append(dvd1)
    items.append(dvd2)
    items.append(default_book)

    print("Library Items:")
    print("========================")

    for item in items:
        item.displayInfo()

    print("Total Library Items:", LibraryItem.get_item_count())


if __name__ == "__main__":
    main()
