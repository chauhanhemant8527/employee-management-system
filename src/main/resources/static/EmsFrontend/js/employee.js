function loadEmployees(){
    fetch("http://localhost:8080/api/employees")
        .then(res => res.json())
        .then(data => {
            const tbody = document.querySelector("#employeeTable tbody");
            tbody.innerHTML = "";
            data.forEach(emp => {
                tbody.innerHTML += `<tr>
                    <td>${emp.id}</td>
                    <td>${emp.name}</td>
                    <td>${emp.email}</td>
                    <td>${emp.mobile}</td>
                    <td>${emp.department}</td>
                    <td>${emp.status}</td>
                    <td>
                        <button onclick="editEmployee(${emp.id})">Edit</button>
                        <button onclick="deleteEmployee(${emp.id})">Delete</button>
                    </td>
                </tr>`;
            });
        });
}

// Modal controls
function openEmployeeModal(){ document.getElementById("employeeModal").style.display="flex"; }
function closeEmployeeModal(){ document.getElementById("employeeModal").style.display="none"; }

// Add Employee to Backend
function addEmployee(){
    const name = document.getElementById("empName").value;
    const email = document.getElementById("empEmail").value;
    const mobile = document.getElementById("empMobile").value;
    const department = document.getElementById("empDepartment").value;
    const status = document.getElementById("empStatus").value;

    fetch("http://localhost:8080/api/employees", {
        method: "POST",
        headers: {'Content-Type':'application/json'},
        body: JSON.stringify({name,email,mobile,department,status})
    })
    .then(res=>{
        if(res.ok){
            closeEmployeeModal();
            loadEmployees(); // reload table
        } else {
            alert("Error saving employee!");
        }
    });
}

// Load employees on page load
loadEmployees();
