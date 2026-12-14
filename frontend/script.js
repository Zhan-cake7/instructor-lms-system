
const API_URL = "http://localhost:5001/items";

const form = document.getElementById("instructorForm");
const table = document.getElementById("instructorTable");

// Load instructors from MongoDB
async function loadInstructors() {
    try {
        const response = await fetch(API_URL);
        const instructors = await response.json();

        table.innerHTML = "";

        instructors.forEach((instructor) => {
            const row = document.createElement("tr");

            row.innerHTML = `
                <td>${instructor.id}</td>
                <td>${instructor.firstName}</td>
                <td>${instructor.lastName}</td>
                <td>${instructor.email}</td>
                <td>${instructor.department}</td>
                <td>
                    <button onclick="editInstructor('${instructor.id}')">
                        Edit
                    </button>
                    <button onclick="deleteInstructor('${instructor.id}')">
                        Delete
                    </button>
                </td>
            `;

            table.appendChild(row);
        });

    } catch (error) {
        alert("Error loading instructors");
        console.error(error);
    }
}

// Add instructor
form.addEventListener("submit", async (event) => {
    event.preventDefault();

    const instructor = {
        id: document.getElementById("instructorId").value,
        firstName: document.getElementById("firstName").value,
        lastName: document.getElementById("lastName").value,
        email: document.getElementById("email").value,
        department: document.getElementById("department").value
    };

    try {
        const response = await fetch(API_URL, {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(instructor)
        });

        const result = await response.json();

        if (!response.ok) {
            throw new Error(result.error || "Could not add instructor");
        }

        form.reset();
        await loadInstructors();

        alert("Instructor added successfully!");

    } catch (error) {
        alert(error.message);
    }
});

// Edit instructor
async function editInstructor(id) {
    const newEmail = prompt("Enter new email:");
    if (!newEmail) return;

    const newDepartment = prompt("Enter new department:");
    if (!newDepartment) return;

    try {
        const response = await fetch(`${API_URL}/${id}`, {
            method: "PUT",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({
                email: newEmail,
                department: newDepartment
            })
        });

        const result = await response.json();

        if (!response.ok) {
            throw new Error(result.error || "Could not update instructor");
        }

        await loadInstructors();
        alert("Instructor updated successfully!");

    } catch (error) {
        alert(error.message);
    }
}

// Delete instructor
async function deleteInstructor(id) {
    if (!confirm("Are you sure you want to delete this instructor?")) {
        return;
    }

    try {
        const response = await fetch(`${API_URL}/${id}`, {
            method: "DELETE"
        });

        const result = await response.json();

        if (!response.ok) {
            throw new Error(result.error || "Could not delete instructor");
        }

        await loadInstructors();
        alert("Instructor deleted successfully!");

    } catch (error) {
        alert(error.message);
    }
}

// Load data when page opens
loadInstructors();
