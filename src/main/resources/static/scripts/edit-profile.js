document.addEventListener("DOMContentLoaded", async () => {
  const user = JSON.parse(localStorage.getItem("loggedInUser"));
  if (!user) return window.location.href = "login.html";

  // Load user details
  try {
    const res = await fetch(`http://localhost:8084/users/${user.id}`);
    const data = await res.json();

    document.getElementById("editName").value = data.name;
    document.getElementById("editEmail").value = data.email;
    document.getElementById("editGenre").value = data.favGenre || "";

    document.getElementById("avatarPreview").src = data.avatar
      ? `uploads/${data.avatar}`
      : "uploads/default.png";
  } catch (error) {
    console.error("Failed to fetch user:", error);
    alert("Could not load profile.");
  }

  // Preview image live
  document.getElementById("avatarInput").addEventListener("change", (event) => {
    const file = event.target.files[0];
    if (file) {
      const reader = new FileReader();
      reader.onload = (e) => {
        document.getElementById("avatarPreview").src = e.target.result;
      };
      reader.readAsDataURL(file);
    }
  });

  // Submit form
  document.getElementById("editForm").addEventListener("submit", async (e) => {
    e.preventDefault();

    const formData = new FormData();
    formData.append("name", document.getElementById("editName").value);
    formData.append("email", document.getElementById("editEmail").value);
    formData.append("favGenre", document.getElementById("editGenre").value);

    const avatarFile = document.getElementById("avatarInput").files[0];
    if (avatarFile) {
      formData.append("avatar", avatarFile);
    }

    try {
      const res = await fetch(`http://localhost:8084/users/${user.id}`, {
        method: "PUT",
        body: formData,
      });

      if (res.ok) {
        const updated = await res.json();
        localStorage.setItem("loggedInUser", JSON.stringify(updated));
        alert("Profile updated!");
        window.location.href = "profile.html";
      } else {
        alert("Failed to update profile.");
      }
    } catch (err) {
      console.error("Error:", err);
      alert("Server error. Please try again.");
    }
  });
});
