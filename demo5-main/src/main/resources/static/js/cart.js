document.addEventListener('DOMContentLoaded', () => {

    const cartItemsContainer = document.getElementById('cart-items');
    const totalItemsElement = document.getElementById('total-items');
    const totalPriceElement = document.getElementById('total-price');
    const checkoutButton = document.getElementById('checkout-button');
    const applyBtn = document.getElementById("apply-coupon-btn");

    let discount = 0;
    let cartData = [];

    /*Fewtch Card From The Backend*/ 
    fetch('/cart/items')
        .then(response => response.json())
        .then(items => {

            cartItemsContainer.innerHTML = '';
            let totalPrice = 0;
            let totalItems = 0;

            if (items.length === 0) {
                cartItemsContainer.innerHTML = '<p>Your cart is empty.</p>';
                return;
            }

			cartData = items.map(item => ({
			    id: item.id,
			    title: item.title,
			    price: item.price,
			    quantity: item.quantity || 1,
			    imagePath: item.imagePath   // 🔥 ADD THIS
			}));

            items.forEach((item, index) => {

                const price = parseFloat(item.price.toString().replace('₹', ''));
                const qty = item.quantity || 1;

                const cartItem = document.createElement('div');
                cartItem.className = 'cart-item';

                cartItem.innerHTML = `
                    <img src="${item.imagePath}" class="cart-item-image">

                    <div class="cart-item-details">
                        <h3>${item.title}</h3>
                        <p>Price: ₹${price}</p>
                    </div>

                    <div class="qty-controls">
                        <button class="qty-btn minus" data-index="${index}">-</button>
                        <span id="qty-${index}">${qty}</span>
                        <button class="qty-btn plus" data-index="${index}">+</button>
                    </div>

                    <button class="remove-button" data-id="${item.id}">Remove</button>
                `;

                cartItemsContainer.appendChild(cartItem);

                totalPrice += price * qty;   // ✅ FIXED
                totalItems += qty;           // ✅ FIXED
            });

            totalItemsElement.innerText = totalItems;      // ✅ FIXED
            totalPriceElement.innerText = totalPrice.toFixed(2);

            updateFinalPrice();
            attachEvents();
        });

    /*Button Events*/
    function attachEvents() {

        document.querySelectorAll(".plus").forEach(btn => {
            btn.onclick = async function () {

                const index = this.dataset.index;
                const id = cartData[index].id;

                let qty = parseInt(document.getElementById(`qty-${index}`).innerText);
                qty++;

                await fetch(`/cart/update/${id}`, {
                    method: "PUT",
                    headers: {
                        "Content-Type": "application/json"
                    },
                    body: JSON.stringify({ quantity: qty })
                });

                location.reload();
            };
        });

        document.querySelectorAll(".minus").forEach(btn => {
            btn.onclick = async function () {

                const index = this.dataset.index;
                const id = cartData[index].id;

                let qty = parseInt(document.getElementById(`qty-${index}`).innerText);

                if (qty > 1) {
                    qty--;

                    await fetch(`/cart/update/${id}`, {
                        method: "PUT",
                        headers: {
                            "Content-Type": "application/json"
                        },
                        body: JSON.stringify({ quantity: qty })
                    });

                    location.reload();
                }
            };
        });

        document.querySelectorAll('.remove-button').forEach(button => {
            button.onclick = (e) => {
                const itemId = e.target.dataset.id;
                deleteCartItem(itemId);
            };
        });
    }

    // =========================
    // DELETE ITEM
    // =========================
    function deleteCartItem(itemId) {
        fetch(`/cart/items/${itemId}`, { method: 'DELETE' })
            .then(res => {
                if (res.ok) {
                    location.reload();
                } else {
                    alert('Failed to remove');
                }
            });
    }

    /*Price Calculation*/
    function updateFinalPrice() {
        const total = parseFloat(totalPriceElement.innerText) || 0;
        const discountAmount = (total * discount) / 100;
        const final = Math.max(0, total - discountAmount);

        document.getElementById("discount").innerText =
            discount + "% (-₹" + discountAmount.toFixed(2) + ")";

        document.getElementById("final-price").innerText = final.toFixed(2);
        document.getElementById("final-price-value").value = final.toFixed(2);
    }

    /* coupon application*/
    async function applyCoupon() {
        const code = document.getElementById("coupon-code").value.trim();

        if (!code) {
            alert("Enter coupon code");
            return;
        }

        const response = await fetch(`/cart/apply-coupon?code=${encodeURIComponent(code)}`);
        const data = await response.json();

        if (data.valid) {
            discount = data.discount;
			document.getElementById("coupon-message").innerText =
			    `✅ ${discount}% discount applied`;
        } else {
            discount = 0;
            alert("Invalid Coupon");
        }

        updateFinalPrice();
    }

    if (applyBtn) {
        applyBtn.addEventListener("click", applyCoupon);
    }

    /*Checkout Button*/
	if (checkoutButton) {
	    checkoutButton.addEventListener('click', () => {

	        const totalItems = totalItemsElement.innerText;

	        if (totalItems === '0') {
	            alert('Add items first');
	            return;
	        }

	        const finalPrice = document.getElementById("final-price-value").value;

	        /* Save Cart before Redirect */
	        localStorage.setItem("cart", JSON.stringify(cartData));

	        console.log("Cart saved:", cartData);

	        setTimeout(() => {
	            window.location.href = `/payment?amount=${finalPrice}`;
	        }, 200);
	    });
	}
});