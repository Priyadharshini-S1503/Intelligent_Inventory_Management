const BASE = "http://localhost:8081";


function loginAPI(u, p) {

    return fetch(BASE + "/auth/login", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({
            username: u,
            password: p
        })
    }).then(res => res.text());
}

function registerAPI(u, p, e) {

    return fetch(BASE + "/auth/register", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({
            username: u,
            password: p,
            email: e
        })
    }).then(res => res.text());
}

function forgotAPI(e) {

    return fetch(BASE + "/auth/forgot", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ email: e })
    }).then(res => res.text());
}

function resetAPI(t, p) {

    return fetch(BASE + "/auth/reset", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({
            token: t,
            password: p
        })
    }).then(res => res.text());
}
