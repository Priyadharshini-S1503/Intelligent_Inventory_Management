function load(){

 fetch("http://localhost:8080/battery/all")
 .then(r=>r.json())
 .then(d=>{

  let h="";

  d.forEach(b=>{

   if(b.stock<b.maxStock)
    alert.innerText="Low Stock: "+b.name;

   h+=`<tr>
    <td>${b.name}</td>
    <td>${b.stock}</td>
    <td>
     <button onclick="del(${b.id})">X</button>
    </td>
   </tr>`;
  });

  t.innerHTML=h;
 });
}

function add(){

 fetch("http://localhost:8080/battery/add",{

  method:"POST",
  headers:{"Content-Type":"application/json"},

  body:JSON.stringify({
   name:n.value,
   stock:s.value,
   maxStock:m.value
  })
 });

 load();
}

function del(id){

 fetch("http://localhost:8080/battery/delete/"+id,{
  method:"DELETE"
 });

 load();
}

load();