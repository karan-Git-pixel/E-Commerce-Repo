document.addEventListener("DOMContentLoaded", () => {

    loadProducts();
    loadMessages();
    loadOrdersCount();

    // Global Button Handeling
    document.addEventListener("click", function (e) {

        if (e.target.classList.contains("add-btn")) {
            addToCart(e.target);
        }

        if (e.target.classList.contains("remove-btn")) {
            removeFromCart(e.target);
        }

        if (e.target.classList.contains("message-icon")) {
            toggleMessages();
        }

        if (e.target.classList.contains("clear-btn")) {
            clearMessages();
        }

        if (e.target.id === "order-btn") {
            goToAdminOrders();
        }
    });
});



function goToCustomize() {
    window.location.href = "/api/admin-customize";
}

function goToAddProduct() {
    window.location.href = "/api/add-product-page";
}

/*Load Products From The DataBase */
async function loadProducts() {
    try {
        const res = await fetch("/products/all");   // ✅ CHANGED
        const products = await res.json();

        const container = document.querySelector(".items");
        if (!container) return;

        container.innerHTML = "";

        products.forEach(product => {

            const item = document.createElement("div");
			item.setAttribute("data-id", product.id);
            item.className = "item";
            item.setAttribute("data-category", product.category);

            item.innerHTML = `
                <img src="${product.imagePath}" alt="${product.name}">
                <h3>${product.name}</h3>
                <p class="price">₹${product.price}</p>
                <p class="desc">${product.description || "No description added"}</p>

                <div class="btn-group">
                    <button class="btn add-btn">Add to Shop</button>
                    <button class="btn remove-btn">Remove from Shop</button>
                </div>
            `;

            container.appendChild(item);
        });

    } catch (err) {
        console.error("Error loading products:", err);
    }
}

/* Add Item To The Dashboard */
window.addToCart = function (button) {

    const item = button.closest('.item');
    if (!item) return;

    if (item.classList.contains('added')) {
        alert('Item already added!');
        return;
    }

    const title = item.querySelector('h3')?.innerText || "";
    const price = item.querySelector('.price')?.innerText.replace(/[₹\s]/g, '') || "0";
    const imagePath = item.querySelector('img')?.getAttribute("src") || "";
    const category = item.getAttribute('data-category');
    const description = item.querySelector('.desc')?.innerText || "";

    const cartItem = {
        title,
        price,
        imagePath,
        category,
        description
    };

    console.log("SENDING:", cartItem);

	const id = item.getAttribute("data-id");   
	fetch(`/products/add/${id}`, {             
	    method: 'PUT'                          
	})
    .then(res => {
        if (res.ok) {
            item.classList.add('added');
            button.innerText = "Added ✔";
            button.disabled = true;
        } else {
            alert("Failed to add");
        }
    })
    .catch(err => console.error(err));
};

/* Remove The Product From User Home Page */
window.removeFromCart = function (button) {

    const item = button.closest('.item');
    if (!item) return;

    const title = item.querySelector('h3')?.innerText || "";

	const id = item.getAttribute("data-id");   // 🔥 ADD THIS LINE ABOVE fetch

	fetch(`/products/remove/${id}`, {          // 🔥 CHANGE URL
	    method: 'PUT'                          // 🔥 CHANGE METHOD
	})
    .then(res => {
        if (res.ok) {
            item.classList.remove('added');

            const addBtn = item.querySelector('.add-btn');
            if (addBtn) {
                addBtn.innerText = "Add to Shop";
                addBtn.disabled = false;
            }

            alert('Item removed!');
        } else {
            alert('Failed to remove item.');
        }
    })
    .catch(err => console.error(err));
};

/* Message Handeler */
let messages = [];

async function loadMessages() {
    try {
        const res = await fetch("/api/messages");
        messages = await res.json();

        const countEl = document.getElementById("message-count");
        const container = document.getElementById("messages-list");

        if (!countEl || !container) return;

        countEl.innerText = messages.length;
        container.innerHTML = "";

        messages.forEach(msg => {
            container.innerHTML += `
                <div class="msg-item">
                    <h4>${msg.name}</h4>
                    <p>${msg.email}</p>
                    <p>${msg.message}</p>
                    <button onclick="replyToUser('${msg.email}')" style=color:white;background:#6366f1;>Reply</button>
                </div>
            `;
        });

    } catch (err) {
        console.error(err);
    }
}

window.toggleMessages = function () {
    const dropdown = document.getElementById("message-dropdown");
    if (!dropdown) return;

    dropdown.style.display =
        dropdown.style.display === "block" ? "none" : "block";
};

window.replyToUser = function (email) {
    const subject = encodeURIComponent("Regarding your query");
    const body = encodeURIComponent("Hi, we received your message.");

    window.open(
        `https://mail.google.com/mail/?view=cm&fs=1&to=${email}&su=${subject}&body=${body}`,
        "_blank"
    );
};

window.clearMessages = async function () {
    if (!confirm("Delete all messages?")) return;

    const res = await fetch("/api/messages", { method: "DELETE" });

    if (res.ok) {
        alert("Messages cleared!");
        loadMessages();
    }
};

/* Order Count Featuring */
async function loadOrdersCount() {
    try {
        const res = await fetch("/api/orders/all", {
            credentials: "include"
        });

        const orders = await res.json();

        const countEl = document.getElementById("order-count");
        if (!countEl) return;

        const pending = orders.filter(o => o.status === "PENDING");
        countEl.innerText = pending.length;

    } catch (err) {
        console.error(err);
    }
}

window.goToAdminOrders = function () {
    window.location.href = "/api/admin-orders";
};

window.goToCustomizePage = function () {
    window.location.href = "/customize";
};