document.addEventListener("DOMContentLoaded", async () => {
  const user = JSON.parse(localStorage.getItem("loggedInUser"));
  if (!user) return window.location.href = "login.html";

  try {
    const res = await fetch(`http://localhost:8084/users/${user.id}`);
    const data = await res.json();

    // Set profile text
	document.getElementById("avatarImg").src = data.avatar
	  ? `uploads/${data.avatar}`
	  : "uploads/default.png";

    document.getElementById("username").textContent = data.name;
    document.getElementById("email").textContent = data.email;
    document.getElementById("totalRead").textContent = data.savedBooks?.length || 0;
    document.getElementById("favGenre").textContent = data.favGenre || "Not Set";

    // ✅ Dynamically set profile picture
    document.getElementById("avatarImg").src = data.avatar
      ? `uploads/${data.avatar}`
      : "uploads/default.png";

    // Display saved books
    const bookGrid = document.getElementById("bookGrid");
    bookGrid.innerHTML = "";

    if (data.savedBooks && data.savedBooks.length > 0) {
      data.savedBooks.forEach(book => {
        const div = document.createElement("div");
        div.className = "book-card";
        div.innerHTML = `
          <a href="${book.bookLink || '#'}" target="_blank">
            <img src="https://covers.openlibrary.org/b/isbn/${book.isbn}-L.jpg" alt="${book.title}" />
          </a>
          <div class="book-title">${book.title}</div>
        `;
        bookGrid.appendChild(div);
      });
    } else {
      bookGrid.innerHTML = "<p style='color: #777;'>No saved books yet 📭</p>";
    }

    // ➕ Add Book Card
    const addDiv = document.createElement("div");
    addDiv.className = "book-card add-card";
    addDiv.innerHTML = `➕`;
    addDiv.title = "Add Book";
    addDiv.onclick = () => window.location.href = "books.html";
    bookGrid.appendChild(addDiv);

  } catch (err) {
    console.error("Failed to load profile:", err);
    alert("Error loading profile. Please try again.");
  }
});
