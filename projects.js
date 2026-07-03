let id = 1;

function addProject(){

let name =
document.getElementById("projectName").value;

let description =
document.getElementById("projectDescription").value;

if(name===""){

alert("Enter Project Name");

return;

}

let table =
document.getElementById("projectTable");

let row =
table.insertRow(-1);

row.insertCell(0).innerHTML=id++;

row.insertCell(1).innerHTML=name;

row.insertCell(2).innerHTML=description;

row.insertCell(3).innerHTML="Active";

document.getElementById("projectName").value="";

document.getElementById("projectDescription").value="";

}