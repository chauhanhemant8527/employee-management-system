function loadPage(page) {
    fetch(`pages/${page}.html`)
        .then(response => {
            if(!response.ok) {
                throw new Error(`Could not load page: ${page}.html`);
            }
            return response.text();
        })
        .then(html => {
            document.getElementById("content").innerHTML = html;

            // Module specific JS init
            switch(page) {
                case "employee":
                    if(typeof loadEmployees === "function") loadEmployees();
                    break;
                case "department":
                    if(typeof loadDepartments === "function") loadDepartments();
                    break;
                case "attendance":
                    if(typeof loadAttendance === "function") loadAttendance();
                    break;
                case "payroll":
                    if(typeof loadPayroll === "function") loadPayroll();
                    break;
                case "leave":
                    if(typeof loadLeaves === "function") loadLeaves();
                    break;
                case "reports":
                    if(typeof loadReports === "function") loadReports();
                    break;
                case "notifications":
                    if(typeof loadNotifications === "function") loadNotifications();
                    break;
            }
        })
        .catch(error => {
            document.getElementById("content").innerHTML = `<h2 style="color:red;">${error}</h2>`;
            console.error(error);
        });
}

// Load default page
loadPage("dashboard");
