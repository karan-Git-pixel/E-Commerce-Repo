document.addEventListener("DOMContentLoaded", () => {

    console.log("CONTACT JS LOADED");

    const form = document.getElementById("contact-form");
    const msg = document.getElementById("msg");

    form.addEventListener("submit", async (e) => {
        e.preventDefault();

        const data = {
            name: document.getElementById("name").value.trim(),
            email: document.getElementById("email").value.trim(),
            message: document.getElementById("message").value.trim()
        };

        try {
            const response = await fetch("/api/contact", {
                method: "POST",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify(data)
            });

            if (response.ok) {
                msg.innerText = "Message sent successfully!";
                msg.style.color = "#00ff88";
                form.reset();
            } else {
                msg.innerText = "Failed to send message.";
                msg.style.color = "red";
            }

        } catch (error) {
            console.error("Error:", error);
            msg.innerText = "Something went wrong!";
            msg.style.color = "red";
        }

        setTimeout(() => {
            msg.innerText = "";
        }, 4000);
    });

});