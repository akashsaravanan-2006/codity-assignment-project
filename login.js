document.getElementById("loginForm").addEventListener("submit", function (event) {

    event.preventDefault();

    const email = document.getElementById("email").value.trim();
    const password = document.getElementById("password").value;

    if (email === "" || password === "") {
        alert("Please enter Email and Password.");
        return;
    }

    fetch("http://localhost:8080/login", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify({
            email: email,
            password: password
        })
    })
    .then(response => response.text())
    .then(data => {

        if (data === "SUCCESS") {
            alert("Login Successful");
            window.location.href = "dashboard.html";
        } else {
            alert("Invalid Email or Password");
        }

    })
    .catch(error => {
        console.error(error);
        alert("Login Failed");
    });

});