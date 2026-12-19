import { getCurrentUser, login, logout, listBooks, borrowBook, returnBook } from "./books.js";

const loginSection = document.getElementById("loginSection");
const appSection = document.getElementById("appSection");
const loginForm = document.getElementById("loginForm");
const loginError = document.getElementById("loginError");
const userDisplay = document.getElementById("userDisplay");
const categorySelect = document.getElementById("categorySelect");
const onlyAvailable = document.getElementById("onlyAvailable");
const bookTableBody = document.getElementById("bookTableBody");
const statusText = document.getElementById("statusText");

async function refreshBooks() {
    statusText.textContent = "加载中...";
    try {
        const books = await listBooks(categorySelect.value, onlyAvailable.checked);
        renderTable(books);
        statusText.textContent = `已加载 ${books.length} 本`;
    } catch (err) {
        if (err.status === 401) showLogin();
        else statusText.textContent = `${err.message} (${err.code || err.status})`;
    }
}

function renderTable(books) {
    if (books.length === 0) {
        bookTableBody.innerHTML = `<tr><td colspan="6">暂无图书</td></tr>`;
        return;
    }
    bookTableBody.innerHTML = books.map(book => `
        <tr>
            <td>${book.isbn}</td>
            <td>${book.title}</td>
            <td>${book.author}</td>
            <td>${book.category}</td>
            <td>${book.availableCopies > 0 ? `可借（${book.availableCopies}）` : `<span style="color:gray">已借完</span>`}</td>
            <td>
                <button data-action="borrow" data-isbn="${book.isbn}" ${book.availableCopies <= 0 ? "disabled" : ""}>借 1 本</button>
                <button data-action="return" data-isbn="${book.isbn}">还 1 本</button>
            </td>
        </tr>
    `).join("");
}

function showApp(user) {
    loginSection.style.display = "none";
    appSection.style.display = "block";
    userDisplay.textContent = `${user.displayName}（${user.username}）`;
    refreshBooks();
}

function showLogin() {
    appSection.style.display = "none";
    loginSection.style.display = "block";
}

loginForm.addEventListener("submit", async (e) => {
    e.preventDefault();
    loginError.textContent = "";
    const username = document.getElementById("usernameInput").value.trim();
    const password = document.getElementById("passwordInput").value;
    try {
        const user = await login(username, password);
        showApp(user);
    } catch (err) {
        loginError.textContent = err.message;
    }
});

document.getElementById("logoutBtn").addEventListener("click", async () => {
    await logout();
    showLogin();
});

bookTableBody.addEventListener("click", async (e) => {
    const btn = e.target.closest("button[data-action]");
    if (!btn) return;
    const { action, isbn } = btn.dataset;
    try {
        statusText.textContent = "处理中...";
        if (action === "borrow") await borrowBook(isbn);
        else await returnBook(isbn);
        await refreshBooks();
    } catch (err) {
        statusText.textContent = `${err.message} (${err.code || err.status})`;
    }
});

categorySelect.addEventListener("change", refreshBooks);
onlyAvailable.addEventListener("change", refreshBooks);

// 启动时检查当前是否已登录
getCurrentUser().then(showApp).catch(showLogin);