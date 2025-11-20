document.getElementById("registerForm").addEventListener("submit", async function (e) {
  e.preventDefault();

  const name = document.getElementById("name").value.trim();
  const username = document.getElementById("username").value.trim();
  const email = document.getElementById("email").value.trim();
  const password = document.getElementById("password").value.trim();
  const registerMsg = document.getElementById("registerMsg");

  try {
    const response = await fetch("http://localhost:8084/users", {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({ name, username, email, password })
    });

    if (response.ok) {
      registerMsg.textContent = "Registered successfully! Redirecting...";
      registerMsg.style.color = "green";
      setTimeout(() => window.location.href = "login.html", 2000);
    } else {
      registerMsg.textContent = "Registration failed. Try again.";
    }
  } catch (err) {
    registerMsg.textContent = "Error. Try again later.";
    console.error("Registration error:", err);
  }
});
