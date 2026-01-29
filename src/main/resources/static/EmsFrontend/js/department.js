function loadDepartments(){
    fetch("http://localhost:8080/api/departments") // backend endpoint
        .then(res => res.json())
        .then(data => {
            const tbody = document.querySelector("#deptTable tbody");
            tbody.innerHTML = ""; // clear old rows
            data.forEach(d => {
                tbody.innerHTML += `<tr>
                    <td>${d.id}</td>
                    <td>${d.name}</td>
                    <td>
                        <button onclick="editDepartment(${d.id},'${d.name}')">Edit</button>
                        <button onclick="deleteDepartment(${d.id})">Delete</button>
                    </td>
                </tr>`;
            });
        })
        .catch(err => {
            console.error("Error loading departments:", err);
        });
}

// Load table on page load
loadDepartments();


// Modal controls
function openDeptModal(){ document.getElementById("deptModal").style.display="flex"; }
function closeDeptModal(){ document.getElementById("deptModal").style.display="none"; }

// Add department to backend
function addDepartment(){
    const name = document.getElementById("deptName").value;

    if(name.trim() === ""){
        alert("Department name cannot be empty!");
        return;
    }

    fetch("http://localhost:8080/api/departments", {
        method: "POST",
        headers: {'Content-Type':'application/json'},
        body: JSON.stringify({name})
    })
    .then(res => {
        if(res.ok){
            closeDeptModal();
            loadDepartments(); // reload table
        } else {
            alert("Error saving department!");
        }
    });
}

// Optional: load table on page load
loadDepartments();
