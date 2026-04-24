// ════════════════════════════════════════════
//  CART MODULE — localStorage-based cart
// ════════════════════════════════════════════

const Cart = {
  KEY: "hh_cart",

  // Get all cart items
  getAll: () => {
    const data = localStorage.getItem(Cart.KEY);
    return data ? JSON.parse(data) : [];
  },

  // Save cart
  save: (items) => {
    localStorage.setItem(Cart.KEY, JSON.stringify(items));
  },

  // Get restaurant ID of current cart
  getRestaurantId: () => {
    const items = Cart.getAll();
    return items.length > 0 ? items[0].restaurantId : null;
  },

  // Add item to cart
  add: (item) => {
    let items = Cart.getAll();

    // If cart has items from a different restaurant, clear it
    if (items.length > 0 && items[0].restaurantId !== item.restaurantId) {
      if (
        !confirm(
          "Your cart has items from another restaurant. Clear cart and add this item?",
        )
      ) {
        return false;
      }
      items = [];
    }

    // Check if item already exists (Matching ID AND Modifiers)
    const existing = items.find((i) => {
      if (i.menuItemId !== item.menuItemId) return false;
      
      // Compare modifiers
      const m1 = i.modifiers || [];
      const m2 = item.modifiers || [];
      if (m1.length !== m2.length) return false;
      
      return m1.every(mod => m2.some(m => m.name === mod.name));
    });

    if (existing) {
      existing.quantity += 1;
    } else {
      items.push({
        menuItemId: item.menuItemId,
        name: item.name,
        price: item.price,
        quantity: 1,
        restaurantId: item.restaurantId,
        restaurantName: item.restaurantName,
        modifiers: item.modifiers || []
      });
    }

    Cart.save(items);
    if (window.navigator && window.navigator.vibrate) {
        window.navigator.vibrate(20); // Quick haptic tap
    }
    return true;
  },

  // Update quantity
  updateQty: (menuItemId, delta) => {
    let items = Cart.getAll();
    const item = items.find((i) => i.menuItemId === menuItemId);

    if (item) {
      item.quantity += delta;
      if (item.quantity <= 0) {
        items = items.filter((i) => i.menuItemId !== menuItemId);
      }
      if (window.navigator && window.navigator.vibrate) {
          window.navigator.vibrate(10);
      }
    }

    Cart.save(items);
  },

  // Remove item
  remove: (menuItemId) => {
    let items = Cart.getAll().filter((i) => i.menuItemId !== menuItemId);
    Cart.save(items);
  },

  // Clear entire cart
  clear: () => {
    localStorage.removeItem(Cart.KEY);
  },

  // Get total price
  getTotal: () => {
    return Cart.getAll().reduce(
      (sum, item) => sum + item.price * item.quantity,
      0,
    );
  },

  // Get total items count
  getCount: () => {
    return Cart.getAll().reduce((sum, item) => sum + item.quantity, 0);
  },
};
