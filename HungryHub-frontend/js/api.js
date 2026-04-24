const API_BASE = "http://localhost:8081/api";

const Api = {
    // Helper for fetch with Auth
    _fetch: (url, options = {}) => {
        const token = Auth.getToken();
        const headers = { 
            "Content-Type": "application/json",
            ...options.headers 
        };
        if (token) {
            headers["Authorization"] = `Bearer ${token}`;
        }
        return fetch(url, { ...options, headers }).then(r => {
            if (!r.ok) throw new Error(`HTTP error! status: ${r.status}`);
            return r.json();
        });
    },

    // ── Restaurants ──
    getRestaurants: () => Api._fetch(`${API_BASE}/restaurants`),

    getRestaurant: (id) => Api._fetch(`${API_BASE}/restaurants/${id}`),

    searchRestaurants: (keyword) =>
        Api._fetch(`${API_BASE}/restaurants/search?keyword=${encodeURIComponent(keyword)}`),

    getRestaurantsByCuisine: (cuisine) =>
        Api._fetch(`${API_BASE}/restaurants/cuisine?type=${encodeURIComponent(cuisine)}`),

    getOpenRestaurants: () => Api._fetch(`${API_BASE}/restaurants/open`),

    // ── Menu ──
    getMenu: (restaurantId) => Api._fetch(`${API_BASE}/menu/restaurant/${restaurantId}`),

    getMenuItem: (id) => Api._fetch(`${API_BASE}/menu/${id}`),

    // ── Orders ──
    placeOrder: (order) =>
        Api._fetch(`${API_BASE}/orders`, {
            method: "POST",
            body: JSON.stringify(order)
        }),

    getOrders: (userId) => Api._fetch(`${API_BASE}/orders/user/${userId}`),

    getOrder: (id) => Api._fetch(`${API_BASE}/orders/${id}`),

    cancelOrder: (id) =>
        Api._fetch(`${API_BASE}/orders/${id}/cancel`, { method: "PATCH" }),

    updateOrderStatus: (id, status) =>
        Api._fetch(`${API_BASE}/orders/${id}/status`, {
            method: "PATCH",
            body: JSON.stringify({ status })
        }),

    // ── Payments ──
    payCash: (orderId) =>
        Api._fetch(`${API_BASE}/payments/cash`, {
            method: "POST",
            body: JSON.stringify({ orderId })
        }),

    payCard: (orderId, cardNumber, cardHolderName, expiryDate, cvv) =>
        Api._fetch(`${API_BASE}/payments/card`, {
            method: "POST",
            body: JSON.stringify({ orderId, cardNumber, cardHolderName, expiryDate, cvv })
        }),

    payOnline: (orderId, provider) =>
        Api._fetch(`${API_BASE}/payments/online`, {
            method: "POST",
            body: JSON.stringify({ orderId, provider })
        }),

    getPayment: (orderId) => Api._fetch(`${API_BASE}/payments/order/${orderId}`),

    getPaymentHistory: (userId) => Api._fetch(`${API_BASE}/payments/user/${userId}`),

    refundPayment: (orderId) =>
        Api._fetch(`${API_BASE}/payments/refund/${orderId}`, { method: "POST" }),

    // ── Auth ──
    login: (username, password) =>
        Api._fetch(`${API_BASE}/users/login`, {
            method: "POST",
            body: JSON.stringify({ username, password })
        }),

    register: (user) =>
        Api._fetch(`${API_BASE}/users/register`, {
            method: "POST",
            body: JSON.stringify(user)
        }),
};
