const BASE_URL = "http://localhost:8080/api/auth";

// LOGIN
function login(){

    const username = document.getElementById("username").value;
    const password = document.getElementById("password").value;

    fetch(BASE_URL + "/signin", {
        method:"POST",
        headers:{
            "Content-Type":"application/json"
        },
        body:JSON.stringify({username,password})
    })
    .then(res=>res.text())
    .then(data=>{

        if(data.startsWith("Invalid")){
            document.getElementById("msg").innerText = data;
        }
        else{
            localStorage.setItem("token",data);
            window.location.href="dashboard.html";
        }

    });
}


// REGISTER
function register(){

    const username=document.getElementById("username").value;
    const email=document.getElementById("email").value;
    const password=document.getElementById("password").value;
    const role=document.getElementById("role").value;

    if(password.length < 8){
        alert("Password must be 8 characters");
        return;
    }

    fetch(BASE_URL+"/signup",{

        method:"POST",
        headers:{
            "Content-Type":"application/json"
        },

        body:JSON.stringify({
            username,password,email,role
        })

    })
    .then(res=>res.text())
    .then(data=>{
        document.getElementById("msg").innerText=data;
    });
}
