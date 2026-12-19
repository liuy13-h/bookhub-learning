import { requestJSON } from "./http.js";

export function getCurrentUser() {
    return requestJSON("/api/auth/me");
}

export function login(username, password) {
    return requestJSON("/api/auth/login", {
        method: "POST",
        body: { username, password }
    });
}

export function logout() {
    return requestJSON("/api/auth/logout", { method: "POST" });
}

export function listBooks(category, onlyAvailable) {
    const params = new URLSearchParams();
    if (category) params.set("category", category);
    if (onlyAvailable) params.set("minCopies", "1");
    const qs = params.toString();
    return requestJSON("/api/books" + (qs ? `?${qs}` : ""));
}

export function borrowBook(isbn) {
    return requestJSON(`/api/books/${isbn}/borrow`, { method: "POST" });
}

export function returnBook(isbn) {
    return requestJSON(`/api/books/${isbn}/return`, { method: "POST" });
}