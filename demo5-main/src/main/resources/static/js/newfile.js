// Category Selection Featuring
function normalizeCategory(cat, title = "") {
    if (!cat) return "";

    cat = cat.toLowerCase();
    title = title.toLowerCase();

    if (cat.includes("phone") || title.includes("iphone") || title.includes("smartphone")) return "smartphone";
    if (cat.includes("laptop") || title.includes("laptop") || title.includes("macbook")) return "laptop";
    if (title.includes("camera") || title.includes("canon") || cat.includes("camera")) return "camera";
    if (cat.includes("console") || title.includes("console")) return "console";

    if (
        title.includes("watch") ||
        title.includes("buds") ||
        title.includes("mouse") ||
        cat.includes("accessories")
    ) return "accessories";

    return "others";
}

let allProducts = [];
let currentCategory = null;
let searchQuery = "";


// Search Item
function filterItems() {
    searchQuery = document.getElementById('search-bar').value.toLowerCase();
    applyFilters();
}


// Category Selection Click
function addFilter(id, category) {
    currentCategory = category.toLowerCase().trim();

    document.querySelectorAll('.filterItem')
        .forEach(el => el.classList.remove('active'));

    const el = document.getElementById(id);
    if (el) el.classList.add('active');

    applyFilters();
	
	document.getElementById("heroBanner")
	.classList.add("hide-banner");
	
	document.getElementById("articles")
	.style.display = "block";
}


// Show all Option
function showAll() {
    currentCategory = null;

    document.querySelectorAll('.filterItem')
        .forEach(el => el.classList.remove('active'));

    const allBtn = document.getElementById("all");
    if (allBtn) allBtn.classList.add("active");

    applyFilters();
}


// Filter Application
function applyFilters() {

    const items = document.querySelectorAll('.item');
    let visible = 0;

    items.forEach(item => {

        const category = item.getAttribute('data-category');
        const name = item.querySelector('h3').innerText.toLowerCase();

        const matchCategory =
            !currentCategory || category === currentCategory;

        const matchSearch =
            name.includes(searchQuery);

        if (matchCategory && matchSearch) {
            item.style.display = "block";
            visible++;
        } else {
            item.style.display = "none";
        }
    });

    document.getElementById('count').innerText = `${visible} results`;
}


// Product Appears When clicked on SHOW ALL

function showProducts(){

    const products =
    document.getElementById("articles");

    products.style.opacity = "1";

    products.style.transform =
    "translateY(0px)";

    products.style.pointerEvents =
    "auto";

    products.scrollIntoView({
        behavior: "smooth"
    });
}


//  FETCH PRODUCTS FROM DASHBOARD
async function fetchProducts() {

    try {
        const res = await fetch('/products');   // ✅ FIXED

        if (!res.ok) throw new Error("API failed");

        const data = await res.json();

        const container = document.querySelector('.items');
        container.innerHTML = "";

        data.forEach(item => {

            const div = document.createElement('div');
            div.classList.add('item');

            div.setAttribute('data-category', item.category);

			div.innerHTML = `
			    <img src="${item.imagePath}" alt="${item.name}">
			    <h3>${item.name}</h3>
			    <p>₹${item.price}</p>
			    <p class="desc">${item.description || "No description added"}</p>

				<button class="add-cart-btn"
				    data-title="${item.name}"
				    data-price="${item.price}"
				    data-image="${item.imagePath || '/img/default.png'}"
				    onclick="addToCart(this)">
				    Add to Cart
				</button>
			`;

            container.appendChild(div);
        });

    } catch (error) {
        console.error("FETCH ERROR:", error);
    }
}

// LOAD
document.addEventListener('DOMContentLoaded', fetchProducts);

// 🛒 CART COUNT
function loadCartCount() {
	fetch('/cart/items', {
	    credentials: 'include'
	})
        .then(res => res.json())
        .then(items => {
            document.getElementById('cart-count').innerText = items.length;
        })
        .catch(err => console.error(err));
}


// Add To Cart Button
function addToCart(button) {

    const title = button.getAttribute("data-title");
    const price = button.getAttribute("data-price");
    const imagePath = button.getAttribute("data-image");

	fetch('/cart/add', {
	    method: 'POST',
	    credentials: 'include',
	    headers: {
	        'Content-Type': 'application/json'
	    },
        body: JSON.stringify({
            title: title,
            price: price,
            imagePath: imagePath,
            quantity: 1
        })
    })
    .then(res => {
        if (res.ok) {
            loadCartCount();
            button.innerText = "Added ✔";
            button.disabled = true;
        } else {
            alert("Failed to add item");
        }
    })
    .catch(err => console.error(err));
}
// Items Load
document.addEventListener('DOMContentLoaded', () => {

    loadCartCount();

    const username = localStorage.getItem("username") || "Guest";
    const userDisplay = document.getElementById("user-display");
    if (userDisplay) userDisplay.innerText = username;
});