let currentPage = 0; // pageIndex starts at 0 in Spring Boot
const pageSize = 10;

async function fetchBooks() {
  const search = document.getElementById("searchInput").value;
  const genre = document.getElementById("genreFilter").value;
  const sortBy = document.getElementById("sortBy").value;

  const url = new URL("http://localhost:8084/books");
  url.searchParams.append("page", currentPage);
  url.searchParams.append("size", pageSize);
  url.searchParams.append("sortBy", sortBy);
  url.searchParams.append("direction", "asc");

  if (search) url.searchParams.append("search", search);
  if (genre) url.searchParams.append("genre", genre);

  try {
    const response = await fetch(url);
    const data = await response.json();

    renderBooks(data.content);
    updatePagination(data.number, data.totalPages);
  } catch (error) {
    console.error("Error fetching books:", error);
  }
}

function renderBooks(books) {
  const list = document.getElementById("booksList");
  list.innerHTML = "";

  const user = JSON.parse(localStorage.getItem("loggedInUser"));
  if (!user) {
    list.innerHTML = "<p>Please login to save books.</p>";
    return;
  }

  books.forEach(book => {
    const cover = book.isbn
      ? `https://covers.openlibrary.org/b/isbn/${book.isbn}-L.jpg`
      : "assets/fallback.png";

    const bookCard = document.createElement("div");
    bookCard.className = "book-card";
    bookCard.innerHTML = `
      <div class="book-cover">
        <a href="${book.bookLink || '#'}" target="_blank">
          <img src="${cover}" alt="${book.title}" />
        </a>
      </div>
      <div class="book-title">${book.title}</div>
      <div class="book-author">by ${book.author}</div>
      <div class="book-rating">⭐ ${book.averageRating}</div>
      <button class="save-btn" data-bookid="${book.id}">➕ Save to Profile</button>
    `;

    list.appendChild(bookCard);
  });
}

document.addEventListener("click", async (e) => {
  if (e.target.classList.contains("save-btn")) {
    const bookId = e.target.getAttribute("data-bookid");
    const user = JSON.parse(localStorage.getItem("loggedInUser"));
    if (!user) return alert("Please log in first!");

    try {
      const res = await fetch(`http://localhost:8084/users/${user.id}/save-book/${bookId}`, {
        method: "POST"
      });
      if (res.ok) {
        alert("✅ Book added to your profile!");
      } else {
        alert("❌ Failed to save the book.");
      }
    } catch (err) {
      console.error(err);
      alert("⚠️ Error saving the book.");
    }
  }
});


function updatePagination(page, totalPages) {
  currentPage = page;
  document.getElementById("pageInfo").textContent = `Page ${page + 1} of ${totalPages}`;
  document.getElementById("prevPage").disabled = page <= 0;
  document.getElementById("nextPage").disabled = page >= totalPages - 1;
}

// Event Listeners
document.getElementById("prevPage").onclick = () => {
  if (currentPage > 0) {
    currentPage--;
    fetchBooks();
  }
};

document.getElementById("nextPage").onclick = () => {
  currentPage++;
  fetchBooks();
};

document.getElementById("searchInput").addEventListener("input", () => {
  currentPage = 0;
  fetchBooks();
});

document.getElementById("genreFilter").addEventListener("change", () => {
  currentPage = 0;
  fetchBooks();
});

document.getElementById("sortBy").addEventListener("change", () => {
  currentPage = 0;
  fetchBooks();
});

// ⭐ Detect genre from URL on load and trigger fetch
window.onload = () => {
  const params = new URLSearchParams(window.location.search);
  const genreFromURL = params.get("genre");
  const searchFromURL = params.get("search");

  if (genreFromURL) {
    document.getElementById("genreFilter").value = genreFromURL;
  }
  if (searchFromURL) {
    document.getElementById("searchInput").value = searchFromURL;
  }
  fetchBooks();
};

