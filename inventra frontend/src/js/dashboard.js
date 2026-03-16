window.onload=load;

/* Load Data */

function load(){

 fetch("http://localhost:8080/battery/all",{

  headers:{
   "Authorization":"Bearer "+localStorage.getItem("token")
  }

 })
 .then(r=>r.json())
 .then(d=>{

  let rows="";

  d.forEach(b=>{

   rows+=`
    <tr>
     <td>${b.id}</td>
     <td>${b.name}</td>
     <td>${b.stock}</td>
     <td>${b.price}</td>
    </tr>
   `;
  });

  document.getElementById("data").innerHTML=rows;

 });
}

/* Sidebar Toggle */

function toggle(){

 document.getElementById("sidebar")
  .classList.toggle("hide");
}