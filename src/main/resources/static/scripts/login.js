document.getElementById("loginForm").addEventListener("submit", async function (e) {
  e.preventDefault();

  const email = document.getElementById("email").value;
  const password = document.getElementById("password").value;

  try {
    const response = await fetch("http://localhost:8084/users/login", {
      method: "POST",
      headers: {
        "Content-Type": "application/json",
      },
      body: JSON.stringify({ email, password }),
    });

    if (response.ok) {
      const user = await response.json();
      
      // ✅ Save logged-in user to localStorage
      localStorage.setItem("loggedInUser", JSON.stringify(user));
      
      alert("Login successful! Welcome " + user.name);
      window.location.href = "profile.html"; // ✅ go to profile page directly
    } else {
      alert("Invalid credentials. Try again.");
    }
  } catch (error) {
    console.error("Login failed:", error);
    alert("Server error. Please try again later.");
  }
});
