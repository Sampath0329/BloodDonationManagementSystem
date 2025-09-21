function logout(event) {
    event.preventDefault();

    // ✅ Clear all localStorage
    localStorage.clear();

    // (Optional) If you also use sessionStorage:
    // sessionStorage.clear();

    // ✅ Redirect to login page
    window.location.href = "SignIn.html"; // change to your login page
}