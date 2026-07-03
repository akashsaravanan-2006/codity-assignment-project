document.getElementById("registerForm").addEventListener("submit", function (event) {

    event.preventDefault();

    const name = document.getElementById("name").value.trim();
    const email = document.getElementById("email").value.trim();
    const password = document.getElementById("password").value;
    const confirmPassword = document.getElementById("confirmPassword").value;

    if (name === "" || email === "" || password === "" || confirmPassword === "") {
        alert("Please fill all fields.");
        return;
    }

    if (password !== confirmPassword) {
        alert("Password and Confirm Password must match.");
        return;
    }

    fetch("http://localhost:8080/register", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify({
            fullName: name,
            email: email,
            password: password
        })
    })
    .then(response => response.text())
    .then(data => {
        alert(data);

        if (data === "SUCCESS") {
            window.location.href = "login.html";
        }
    })
    .catch(error => {
        console.error(error);
        alert("Registration Failed");
    });

});