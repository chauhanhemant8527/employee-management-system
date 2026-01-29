function loadNotifications() {
    fetch("/api/notifications")
        .then(res => res.json())
        .then(data => {
            let list = "";
            data.forEach(n => list += `<li>${n.message}</li>`);
            document.getElementById("notiList").innerHTML = list;
        });
}
