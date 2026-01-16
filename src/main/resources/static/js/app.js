export const SUBJECTS = [
  "Calculus",
  "Algebra",
  "Java",
  "C/C++",
  "Python",
  "Databases",
  "Graph Theory",
  "Probability theory",
  "Operating Systems",
  "Computer architecture",
  "General",
];

export const CATEGORIES = [
  "question",
  "resource",
  "announcement",
  "other",
];

// ---------------------------------------------------------------------
// Utility
// ---------------------------------------------------------------------

export function escapeHtml(text) {
  const s = String(text ?? "");
  return s
    .replace(/&/g, "&amp;")
    .replace(/</g, "&lt;")
    .replace(/>/g, "&gt;")
    .replace(/"/g, "&quot;")
    .replace(/'/g, "&#39;");
}

export function formatDateTime(value) {
  if (!value) return "";
  const d = new Date(value);
  if (Number.isNaN(d.getTime())) return String(value);
  return d.toLocaleString();
}

export function setLiveRegion(message, element) {
  if (!element) return;
  element.textContent = message || "";
}

// ---------------------------------------------------------------------
// Query parameters & title
// ---------------------------------------------------------------------

export function getQueryParam(name) {
  const url = new URL(window.location.href);
  return url.searchParams.get(name);
}

export function setPageTitle(text) {
  document.title = text ? `${text} | CampusConnect` : "CampusConnect";
}

export function focusFirstInvalid(formEl) {
  const invalid = formEl.querySelector(":invalid");
  if (invalid) invalid.focus();
}

// ---------------------------------------------------------------------
// API wrapper  (FIXED)
// ---------------------------------------------------------------------

export async function apiFetch(url, options = {}) {
  const finalOptions = {
    credentials: "include",
    ...options,
  };

  const res = await fetch(url, finalOptions);
  const contentType = (res.headers.get("content-type") || "").toLowerCase();

  if (!res.ok) {
    let msg = `Request failed with status ${res.status}`;

    if (contentType.includes("application/json")) {
      try {
        const body = await res.json();
        if (body) {
          if (typeof body.message === "string") msg = body.message;
          else if (typeof body.error === "string") msg = body.error;
        }
      } catch {}
    } else {
      try {
        const text = await res.text();
        if (text) msg = text;
      } catch {}
    }

    const err = new Error(msg);
    err.status = res.status;
    throw err;
  }

  // SUCCESS CASE — properly parse JSON if JSON, otherwise text
  if (contentType.includes("application/json")) {
    return await res.json();
  }

  return await res.text();
}

// ---------------------------------------------------------------------
// Current user + admin detection
// ---------------------------------------------------------------------

export async function getCurrentUser() {
  try {
    const user = await apiFetch("/auth/me");
    try {
      await apiFetch("/admin/reports");
      user.isAdmin = true;
    } catch (e) {
      if (e && (e.status === 403 || e.status === 401)) user.isAdmin = false;
      else {
        console.error("Admin check failed:", e);
        user.isAdmin = false;
      }
    }
    return user;
  } catch (e) {
    if (e && e.status !== 401) {
      console.error("getCurrentUser failed, assuming anonymous:", e);
    }
    return null;
  }
}

// ---------------------------------------------------------------------
// Select builders
// ---------------------------------------------------------------------

export function buildSubjectOptions(selectEl, selectedSubject) {
  if (!selectEl) return;
  selectEl.innerHTML = "";
  for (const subject of SUBJECTS) {
    const opt = document.createElement("option");
    opt.value = subject;
    opt.textContent = subject;
    if (subject === selectedSubject) opt.selected = true;
    selectEl.appendChild(opt);
  }
}

export function buildCategoryOptions(selectEl, selectedCategory) {
  if (!selectEl) return;
  selectEl.innerHTML = "";
  for (const cat of CATEGORIES) {
    const opt = document.createElement("option");
    opt.value = cat;
    opt.textContent = cat;
    if (cat === selectedCategory) opt.selected = true;
    selectEl.appendChild(opt);
  }
}

// ---------------------------------------------------------------------
// Navigation rendering
// ---------------------------------------------------------------------

export function renderNav(navEl, user) {
  if (!navEl) return;

  const ul = document.createElement("ul");

  function addLink(href, label) {
    const li = document.createElement("li");
    const a = document.createElement("a");
    a.href = href;
    a.textContent = label;
    li.appendChild(a);
    ul.appendChild(li);
  }

  addLink("/index.html", "Home");

  if (!user) {
    addLink("/login.html", "Login");
    addLink("/register.html", "Register");
  } else {
    addLink("/create-post.html", "Create post");
    addLink("/messages.html", "View messages");

    if (user.isAdmin) addLink("/reports.html", "View reports");

    const li = document.createElement("li");
    const btn = document.createElement("button");
    btn.type = "button";
    btn.textContent = "Log out";
    btn.addEventListener("click", async () => {
      try {
        await apiFetch("/auth/logout", { method: "POST" });
        window.location.href = "/index.html";
      } catch (e) {
        alert(e.message || "Failed to log out.");
      }
    });

    li.appendChild(btn);
    ul.appendChild(li);
  }

  navEl.innerHTML = "";
  navEl.appendChild(ul);
}
