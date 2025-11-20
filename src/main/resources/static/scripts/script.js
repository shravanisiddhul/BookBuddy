function handleSearch() {
  const query = document.getElementById("searchInput").value;
  if (query.trim()) {
    window.location.href = `Books.html?search=${encodeURIComponent(query)}`;
  }
}
