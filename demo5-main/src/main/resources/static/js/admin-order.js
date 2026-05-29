window.goToDashboard = function () {
    window.location.href = "/dashboard";
};
document.addEventListener("DOMContentLoaded", () => {
    fetch("/api/orders/all", {
        credentials: "include"
    })
    .then(res => res.json())
    .then(orders => {

        const container = document.getElementById("orders-container");
        container.innerHTML = "";

        orders.forEach(order => {

            const card = document.createElement("div");
            card.classList.add("order-card");

            const date = order.createdAt
                ? new Date(order.createdAt).toLocaleString()
                : "N/A";

				let itemsHTML = '<div class="items-box">';
				order.items.forEach(item => {
					itemsHTML += `
					    <div style="display:flex; align-items:center; gap:10px; margin-bottom:8px;">
					        
					        <img src="${item.imagePath}" 
					             style="width:45px; height:45px; object-fit:cover; border-radius:6px;">
					        
					        <span>
					            📦 ${item.productName} 
					            (x${item.quantity}) 
					            - ₹${item.price}
					        </span>

					    </div>
					`;
				});
				itemsHTML += '</div>';

				let buttonHTML = "";

				if (order.status === "PENDING") {
				    buttonHTML = `<button onclick="acceptOrder(${order.id})">Accept Order</button>`;
				} else {
				    buttonHTML = `<span class="accepted-tag">✔ Accepted</span>`;
				}

            card.innerHTML = `
                <h3>Order #${order.id}</h3>
                <p><strong>User:</strong> ${order.username}</p>
                <p><strong>Date:</strong> ${date}</p>
                <p><strong>Address:</strong><br>${order.address}</p>

                <div>${itemsHTML}</div>

                <p><strong>Total:</strong> ₹${order.totalPrice}</p>
                <p><strong>Status:</strong> ${order.status}</p>

                ${buttonHTML}
            `;

            container.appendChild(card);
        });

    })
    .catch(err => console.error("Error loading orders:", err));
});


// 🔥 ACCEPT ORDER FUNCTION
function acceptOrder(orderId) {

    fetch(`/api/orders/accept/${orderId}`, {
        method: "POST",
        credentials: "include"
    })
    .then(res => res.text())
    .then(msg => {
        alert(msg);
        location.reload(); // refresh page
    })
    .catch(err => console.error("Accept failed:", err));
}