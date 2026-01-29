function loadPayroll(){
    fetch("http://localhost:8080/api/payroll")
        .then(res=>res.json())
        .then(data=>{
            const tbody=document.querySelector("#payrollTable tbody");
            tbody.innerHTML="";
            data.forEach(p=>{
                tbody.innerHTML+=`<tr>
                    <td>${p.employeeName}</td>
                    <td>${p.salary}</td>
                    <td>${p.deductions}</td>
                    <td>${p.bonus}</td>
                    <td><button onclick="downloadSlip(${p.id})">Download</button></td>
                </tr>`;
            });
        });
}

function downloadSlip(id){
    window.open(`http://localhost:8080/api/payroll/${id}/pdf`, "_blank");
}
