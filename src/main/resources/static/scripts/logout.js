// Clear localStorage
localStorage.removeItem("loggedInUser");

// Redirect to login page after 3 seconds
setTimeout(() => {
  window.location.href = "login.html";
}, 3000);
