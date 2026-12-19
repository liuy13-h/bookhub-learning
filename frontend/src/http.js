const API_BASE = "http://localhost:8080";

export async function requestJSON(path, options = {}) {
    const response = await fetch(`${API_BASE}${path}`, {
        method: options.method || "GET",
        credentials: "include", // 跨源携带 Session Cookie（CH09 P57）
        headers: {
            "Accept": "application/json, application/problem+json",
            ...(options.body ? { "Content-Type": "application/json" } : {}),
            ...options.headers
        },
        body: options.body ? JSON.stringify(options.body) : undefined
    });

    if (!response.ok) {
        const problem = await response.json().catch(() => ({}));
        const err = new Error(problem.detail || `HTTP ${response.status}`);
        err.status = response.status;
        err.code = problem.code;
        throw err;
    }

    return response.status === 204 ? null : await response.json();
}