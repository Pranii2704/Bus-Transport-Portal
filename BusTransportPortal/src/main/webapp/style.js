document.addEventListener("DOMContentLoaded", () => {
    // 1. Auto-fill Pass Fee (INR) based on selected Bus Route
    const routeSelect = document.getElementById("route");
    const feeInput = document.getElementById("fee");

    const routeFees = {
        "R01 - Gandhipuram": 12000,
        "R02 - Ukkadam": 11500,
        "R03 - Singanallur": 13000,
        "R04 - RS Puram": 12500,
        "R05 - Pollachi": 16000
    };

    if (routeSelect && feeInput) {
        routeSelect.addEventListener("change", () => {
            const selectedFee = routeFees[routeSelect.value];
            if (selectedFee !== undefined) {
                feeInput.value = selectedFee;
            } else {
                feeInput.value = "";
            }
        });
    }

    // 2. Show / Hide Password Toggle (works on both Login and Sign-up pages)
    const passwordInputs = document.querySelectorAll('input[type="password"]');

    passwordInputs.forEach((input) => {
        const wrapper = document.createElement("div");
        wrapper.className = "password-wrapper";

        input.parentNode.insertBefore(wrapper, input);
        wrapper.appendChild(input);

        const toggleBtn = document.createElement("button");
        toggleBtn.type = "button"; // Prevents accidental form submission
        toggleBtn.className = "toggle-password";
        toggleBtn.textContent = "Show";
        toggleBtn.setAttribute("aria-label", "Toggle password visibility");

        toggleBtn.addEventListener("click", () => {
            const isHidden = input.type === "password";
            input.type = isHidden ? "text" : "password";
            toggleBtn.textContent = isHidden ? "Hide" : "Show";
        });

        wrapper.appendChild(toggleBtn);
    });

    // 3. Client-side validation for Sign-up form
    const signupForm = document.querySelector('form[action="signup"]');

    if (signupForm) {
        signupForm.addEventListener("submit", (event) => {
            const username = document.getElementById("username").value.trim();
            const password = document.getElementById("password").value;
            const fee = parseFloat(document.getElementById("fee").value);

            let errorMessage = "";

            if (username.length < 3 || /\s/.test(username)) {
                errorMessage = "Username must be at least 3 characters with no spaces.";
            } else if (password.length < 6) {
                errorMessage = "Password must be at least 6 characters long.";
            } else if (isNaN(fee) || fee <= 0) {
                errorMessage = "Please enter a valid pass fee greater than 0.";
            }

            let alertBox = signupForm.querySelector(".client-error");

            if (errorMessage) {
                event.preventDefault();
                if (!alertBox) {
                    alertBox = document.createElement("div");
                    alertBox.className = "alert-error client-error";
                    signupForm.prepend(alertBox);
                }
                alertBox.textContent = errorMessage;
            } else {
                if (alertBox) alertBox.remove();
                const submitBtn = signupForm.querySelector('button[type="submit"]');
                if (submitBtn) {
                    submitBtn.disabled = true;
                    submitBtn.textContent = "Registering...";
                }
            }
        });
    }
});