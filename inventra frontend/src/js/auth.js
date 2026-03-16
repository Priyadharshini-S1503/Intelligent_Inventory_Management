function login(){

 let email=document.getElementById("email").value;
 let pass=document.getElementById("pass").value;

 if(email && pass){

  localStorage.setItem("login","true");
  window.location="dashboard.html";

 }else{
  document.getElementById("msg").innerText="Invalid login";
 }

}