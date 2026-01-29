let employees = [];
let departments = [];
let attendance = [];

function showPage(id) {
    document.querySelectorAll('.page').forEach(p => p.classList.add('hidden'));
    document.getElementById(id).classList.remove('hidden');
    renderAll();
}

// EMPLOYEE
function addEmployee() {
    const name = empName.value;
    const dept = empDept.value;
    if (!name || !dept) return;

    employees.push({ name, dept });
    empName.value = empDept.value = "";
    renderAll();
}

// DEPARTMENT
function addDepartment() {
    const d = deptName.value;
    if (!d) return;
    departments.push(d);
    deptName.value = "";
    renderAll();
}

// ATTENDANCE
function markAttendance() {
    attendance.push({
        emp: attEmp.value,
        status: attStatus.value
    });
    renderAll();
}

// RENDER
function renderAll() {
    employeeList.innerHTML = employees.map(e => `<li>${e.name} - ${e.dept}</li>`).join("");
    departmentList.innerHTML = departments.map(d => `<li>${d}</li>`).join("");

    attEmp.innerHTML = employees.map(e => `<option>${e.name}</option>`).join("");
    attendanceList.innerHTML = attendance.map(a => `<li>${a.emp} - ${a.status}</li>`).join("");

    empCount.innerText = employees.length;
    deptCount.innerText = departments.length;
    presentCount.innerText = attendance.filter(a => a.status === "Present").length;
}
