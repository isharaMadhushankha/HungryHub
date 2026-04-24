// ════════════════════════════════════════════
//  AUTH MODULE — Login / Session management
// ════════════════════════════════════════════

const Auth = {
  getToken: () => localStorage.getItem("hh_token"),

  getUser: () => {
    const data = localStorage.getItem("hh_user");
    return data ? JSON.parse(data) : null;
  },

  setUser: (user, token) => {
    localStorage.setItem("hh_user", JSON.stringify(user));
    if (token) localStorage.setItem("hh_token", token);
  },

  isGold: () => {
    const user = Auth.getUser();
    return user && user.isGold === true;
  },

  toggleGold: () => {
    const user = Auth.getUser();
    if (user) {
        user.isGold = !user.isGold;
        Auth.setUser(user, Auth.getToken());
    }
  },

  logout: () => {
    localStorage.removeItem("hh_user");
    localStorage.removeItem("hh_token");
    localStorage.removeItem("hh_cart");
    window.location.href = "login.html";
  },

  requireLogin: () => {
    if (!Auth.getUser()) {
      window.location.href = "login.html";
      return false;
    }
    return true;
  },
};

// ── Update navbar based on login state ──
function updateNavbar() {
  const user = Auth.getUser();
  const userNav = document.getElementById("user-nav");
  if (!userNav) return;

  if (user) {
    userNav.innerHTML = `
            <a href="index.html">Restaurants</a>
            <a href="orders.html">My Orders</a>
            <div class="user-dropdown">
                <a href="profile.html" class="user-info">
                   <span style="font-size: 1.2rem;">👤</span> ${user.fullName || user.username}
                </a>
                <a href="#" class="logout-link" onclick="Auth.logout(); return false;">Logout</a>
            </div>
        `;
  } else {
    userNav.innerHTML = `
            <a href="index.html">Restaurants</a>
            <a href="login.html" class="btn btn-primary btn-sm">Login</a>
        `;
  }
}

document.addEventListener("DOMContentLoaded", updateNavbar);
