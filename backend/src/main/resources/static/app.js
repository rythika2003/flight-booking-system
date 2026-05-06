// Call backend API
fetch("http://localhost:8081/api")
    .then(res => res.text())
    .then(data => {
        document.getElementById("message").innerText = data;
    })
    .catch(err => {
        console.error(err);
    });