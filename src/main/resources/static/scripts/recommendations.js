async function fetchRecommendations() {
  const userId = 1;

  try {
    const response = await fetch(`http://localhost:8084/recommendations?userId=${userId}`);
    const books = await response.json();

    const list = document.getElementById("recommendationsList");
    const message = document.querySelector(".no-recommendations");

    if (!books || books.length === 0) {
      message.style.display = "block";
      list.innerHTML = "";
    } else {
      message.style.display = "none";
      list.innerHTML = "";

      books.forEach(book => {
        const card = document.createElement("div");
        card.className = "book-card";
        card.innerHTML = `
          <div class="book-cover"></div>
          <div class="book-title">${book.title}</div>
          <div class="book-author">by ${book.author}</div>
          <div class="book-rating">⭐ ${book.averageRating}</div>
        `;
        list.appendChild(card);
      });
    }

  } catch (err) {
    console.error("Error fetching recommendations:", err);
  }
}

fetchRecommendations();
