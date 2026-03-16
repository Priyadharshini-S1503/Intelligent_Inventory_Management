let user = JSON.parse(localStorage.getItem("currentUser"));

if(!user){
    window.location.href="login.html";
}

let sidebar = document.querySelector(".sidebar");

sidebar.innerHTML = `
<h2>Inventra</h2>
<a href="dashboard.html">Dashboard</a>
`;

if(user.role==="ADMIN"){
    sidebar.innerHTML+=`
    <a href="inventory.html">Inventory</a>
    <a href="orders.html">Orders</a>
    <a href="profile.html">Profile</a>
    <a href="#" onclick="logout()">Logout</a>
    `;
}

else if(user.role==="EMPLOYEE"){
    sidebar.innerHTML+=`
    <a href="orders.html">Orders</a>
    <a href="profile.html">Profile</a>
    <a href="#" onclick="logout()">Logout</a>
    `;
}

else{
    sidebar.innerHTML+=`
    <a href="orders.html">My Orders</a>
    <a href="profile.html">Profile</a>
    <a href="#" onclick="logout()">Logout</a>
    `;
}

function logout(){
    localStorage.removeItem("currentUser");
    window.location.href="login.html";
}