
document.addEventListener("DOMContentLoaded", () => {

    /*Get Cart Items From Local Storage*/
   const cart = JSON.parse(localStorage.getItem("cart")) || [];
    console.log("Cart on payment page:", cart);

    /*Get Amount*/
    const urlParams = new URLSearchParams(window.location.search);
    const amount = urlParams.get("amount") || 0;

    document.getElementById("amount").value = amount;

    /* Confirm Order Button*/
    const confirmBtn = document.getElementById("pay-now");

    if (confirmBtn) {
        confirmBtn.addEventListener("click", async () => {

            // ❌ EMPTY CART CHECK
            if (!cart || cart.length === 0) {
                alert("Cart is empty!");
                return;
            }

            /* Get Address Featuring*/
           const fullName = document.getElementById("name").value;
            const address = document.getElementById("address").value;
            const city = document.getElementById("city").value;
            const state = document.getElementById("state").value;
           const zip = document.getElementById("zipcode").value;

            const fullAddress = `${fullName}, ${address}, ${city}, ${state} - ${zip}`;

            /*Build Order Data*/
			const orderData = {
			    address: fullAddress,
			    totalAmount: parseFloat(amount), 
				items: cart.map(item => ({
				    productName: item.title,
				    price: parseFloat(item.price.toString().replace("₹", "")),
				    quantity: item.quantity,
				    imagePath: item.imagePath  
				}))
			};
			
			console.log("Sending order:", orderData);
           console.log("Final Order Data:", orderData);

            try {
                const response = await fetch("/api/orders/place", {
                    method: "POST",
                    headers: {
                        "Content-Type": "application/json"
                    },
                    credentials: "include",
                    body: JSON.stringify(orderData)
                });

                if (response.ok) {
                    /* Clear Cart */
                    localStorage.removeItem("cart");

                    // Optional: clear backend cart also
                    await fetch("/cart/clear", { method: "DELETE" });

                   /*  Redirect  To Order Page */
                    window.location.href = "/paymentsuccess";

                } else {
                    alert("Order failed!");
                }

            } catch (error) {
                console.error("Error:", error);
                alert("Something went wrong!");
            }

        });
    }

});
