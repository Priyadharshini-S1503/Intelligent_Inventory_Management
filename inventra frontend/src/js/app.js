function msg(t){
    document.getElementById("msg").innerText = t;
}

/* LOGIN */

function login(){

    let email = document.getElementById("email").value;
    let pass = document.getElementById("password").value;

    if(email=="" || pass==""){
        msg("Fill all fields");
        return;
    }

    if(pass.length < 8){
        msg("Minimum 8 characters");
        return;
    }

    window.location="dashboard.html";
}


/* REGISTER */

function register(){

    let name=document.getElementById("name").value;
    let email=document.getElementById("email").value;
    let pass=document.getElementById("password").value;
    let cpass=document.getElementById("cpassword").value;

    if(name==""||email==""||pass==""||cpass==""){
        msg("Fill all fields");
        return;
    }

    if(pass!=cpass){
        msg("Password not match");
        return;
    }

    alert("Registered Successfully");
    window.location="login.html";
}


/* FORGOT */

function forgot(){

    let email=document.getElementById("email").value;

    if(email==""){
        msg("Enter email");
        return;
    }

    alert("Reset link sent to mail");
}


/* RESET */

function reset(){

    let pass=document.getElementById("pass").value;
    let cpass=document.getElementById("cpass").value;

    if(pass==""||cpass==""){
        msg("Fill all fields");
        return;
    }

    if(pass!=cpass){
        msg("Password mismatch");
        return;
    }

    alert("Password Updated");

    window.location="login.html";
}


/* LOGOUT */

function logout(){
    window.location="login.html";
}
