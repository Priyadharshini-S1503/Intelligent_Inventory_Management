const API_BASE = "http://localhost:8080/api";

// 🔐 Token
function getToken() {
    return localStorage.getItem("inventra_token");
}

// 👤 Get User (FIXED)
function getUser() {
    const user = localStorage.getItem("inventra_user");
    return user ? JSON.parse(user) : null;
}

// 💾 Save Auth
function setAuth(token, user) {
    localStorage.setItem("inventra_token", token);
    localStorage.setItem("inventra_user", JSON.stringify(user));
}

// ❌ Clear Auth
function clearAuth() {
    localStorage.removeItem("inventra_token");
    localStorage.removeItem("inventra_user");
}

// ✅ Check Login
function isLoggedIn() {
    return !!getToken();
}

// 🔑 Headers
function authHeaders() {
    return {
        "Content-Type": "application/json",
        "Authorization": "Bearer " + getToken()
    };
}

// 🌐 API Call
async function api(method, path, body) {
    const opts = {
        method,
        headers: authHeaders()
    };
    if (body) opts.body = JSON.stringify(body);

    const res = await fetch(API_BASE + path, opts);
    return res.json();
}

// 🔒 Protect Pages
function requireAuth() {
    if (!isLoggedIn()) {
        window.location.href = "login.html";
    }
}

// 🚪 Logout
function logout() {
    clearAuth();
    window.location.href = "login.html";
}

// 🔁 Redirect (IMPORTANT)
function redirectByRole(role) {
    if (role === "ADMIN") {
        window.location.href = "admindashboard.html";
    } else if (role === "EMPLOYEE") {
        window.location.href = "employee.html";
    } else if (role === "CUSTOMER") {
        window.location.href = "customer.html";
    } else {
        window.location.href = "login.html";
    }
}

// 🔔 Toast
function showToast(msg, type = "success") {
    const t = document.getElementById("toast");
    if (!t) return;

    t.textContent = msg;
    t.className = "toast show " + type;

    setTimeout(() => {
        t.className = "toast";
    }, 3000);
}