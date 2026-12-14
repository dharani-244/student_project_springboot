const BASE_URL = "http://localhost:8080";

// POST
function addStudent() {

    const student = {
        id: Number(document.getElementById("id").value),
        name: document.getElementById("name").value,
        age: Number(document.getElementById("age").value),
        department: document.getElementById("department").value
    };

    fetch(BASE_URL, {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(student)
    })
    .then(response => response.json())
    .then(data => {
        document.getElementById("output").innerText =
            JSON.stringify(data, null, 2);
    });
}

// GET ALL
function getStudents() {

    fetch(BASE_URL + "/getStudent")
    .then(response => response.json())
    .then(data => {
        document.getElementById("output").innerText =
            JSON.stringify(data, null, 2);
    });
}

// GET BY ID
function getStudentById() {

    let id = document.getElementById("id").value;

    fetch(BASE_URL + "/getStudent/" + id)
    .then(response => response.json())
    .then(data => {
        document.getElementById("output").innerText =
            JSON.stringify(data, null, 2);
    });
}

// UPDATE
function updateStudent() {

    let id = document.getElementById("id").value;

    const student = {
        id: Number(id),
        name: document.getElementById("name").value,
        age: Number(document.getElementById("age").value),
        department: document.getElementById("department").value
    };

    fetch(BASE_URL + "/update/" + id, {
        method: "PUT",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(student)
    })
    .then(response => response.json())
    .then(data => {
        document.getElementById("output").innerText =
            JSON.stringify(data, null, 2);
    });
}

// DELETE
function deleteStudent() {

    let id = document.getElementById("id").value;

    fetch(BASE_URL + "/delete/" + id, {
        method: "DELETE"
    })
    .then(response => response.text())
    .then(data => {
        document.getElementById("output").innerText = data;
    });
}