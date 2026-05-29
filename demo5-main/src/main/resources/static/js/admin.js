
	
	document.getElementById("loginForm").addEventListener("submit", async function (event) {
	    event.preventDefault();

	    const formData = new FormData(event.target);
	    const data = {
	        username: formData.get("username"),
	        password: formData.get("password")
	    };

	    // Open new tab FIRST (to avoid popup block)
	    const newTab = window.open("", "_blank");

	    try {
	        const response = await fetch(event.target.action, {
	            method: "POST",
	            headers: { "Content-Type": "application/x-www-form-urlencoded" },
	            body: new URLSearchParams(data)
	        });

	        const message = await response.text();

	        if (message === "success") {

	            newTab.location.href = "/dashboard";


	        } else {
	            if (newTab) newTab.close();
	            document.getElementById("error-message").style.display = "block";
	        }

	    } catch (error) {
	        if (newTab) newTab.close();
	        console.error("Error during login:", error);
	    }
	});