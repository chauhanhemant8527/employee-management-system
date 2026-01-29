function loadLeaves() {
    fetch("http://localhost:8080/api/leaves")
        .then(res => res.json())
        .then(data => {
            const tbody = document.querySelector("#leaveTable tbody");
            tbody.innerHTML = "";

            data.forEach(l => {
                tbody.innerHTML += `
                    <tr>
                        <td>${l.employeeName || "N/A"}</td>
                        <td>${l.type}</td>
                        <td>${l.date}</td>
                        <td>${l.status || "PENDING"}</td>
                    </tr>
                `;
            });
        })
        .catch(err => console.error("Leave load error", err));
}

function showLeaveForm() {
    document.getElementById("leaveForm").style.display = "block";
}

function hideLeaveForm() {
    document.getElementById("leaveForm").style.display = "none";
}

function applyLeave() {
    const type = document.getElementById("leaveType").value;
    const date = document.getElementById("leaveDate").value;

    fetch("http://localhost:8080/api/leaves", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ type, date })
    })
    .then(() => {
        hideLeaveForm();
        loadLeaves();
    });
}

// 🔥 VERY IMPORTANT
document.addEventListener("DOMContentLoaded", loadLeaves);
