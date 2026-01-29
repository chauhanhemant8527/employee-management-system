function loadAttendance(){
    fetch("http://localhost:8080/api/attendance")
        .then(res=>res.json())
        .then(data=>{
            const tbody=document.querySelector("#attendanceTable tbody");
            tbody.innerHTML="";
            data.forEach(a=>{
                tbody.innerHTML+=`<tr>
                    <td>${a.employeeName}</td>
                    <td>${a.date}</td>
                    <td>${a.checkIn}</td>
                    <td>${a.checkOut}</td>
                    <td>${a.status}</td>
                </tr>`;
            });
        });
}
