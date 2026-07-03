let retryId = 1;

function savePolicy(){

let strategy =
document.getElementById("strategy").value;

let retryCount =
document.getElementById("retryCount").value;

let interval =
document.getElementById("interval").value;

if(retryCount==="" || interval===""){

alert("Fill all fields");

return;

}

let table =
document.getElementById("policyTable");

let row =
table.insertRow(-1);

row.insertCell(0).innerHTML=retryId++;

row.insertCell(1).innerHTML=strategy;

row.insertCell(2).innerHTML=retryCount;

row.insertCell(3).innerHTML=interval;

document.getElementById("retryCount").value="";

document.getElementById("interval").value="";

}