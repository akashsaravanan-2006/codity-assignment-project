let workerId = 1;

function addWorker(){

let workerName =
document.getElementById("workerName").value;

let workerStatus =
document.getElementById("workerStatus").value;

let runningJobs =
document.getElementById("runningJobs").value;

if(workerName===""){

alert("Enter Worker Name");

return;

}

let table =
document.getElementById("workerTable");

let row =
table.insertRow(-1);

row.insertCell(0).innerHTML=workerId++;

row.insertCell(1).innerHTML=workerName;

row.insertCell(2).innerHTML=workerStatus;

row.insertCell(3).innerHTML=runningJobs;

document.getElementById("workerName").value="";
document.getElementById("runningJobs").value="";

}