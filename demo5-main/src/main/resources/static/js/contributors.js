// Mock data for contributors
        const contributors = [
            { name: "Karan Dhanraj", role: "C.E.O", img: "img/change-the-persons-attire-to-a-formal-corporate-su%20(2).jpeg", link: "https://www.linkedin.com/in/karan-dhanraj-2182b4316" },
           
        ];

        // Populate contributors dynamically
        const contributorsContainer = document.getElementById('contributors');
        contributors.forEach(contributor => {
            const card = document.createElement('a');
            card.className = 'contributor-card';
            card.href = contributor.link;
            card.target = '_blank'; // Open link in a new tab
            card.innerHTML = `
                <img src="${contributor.img}" alt="${contributor.name}">
                <h3>${contributor.name}</h3>
                <p>${contributor.role}</p>
            `;
            contributorsContainer.appendChild(card);
        });