let jobId = 1;

function addJob(){

let jobName =
document.getElementById("jobName").value;

let jobType =
document.getElementById("jobType").value;

let priority =
document.getElementById("priority").value;

if(jobName===""){

alert("Enter Job Name");

return;

}

let table =
document.getElementById("jobTable");

let row =
table.insertRow(-1);

row.insertCell(0).innerHTML=jobId++;

row.insertCell(1).innerHTML=jobName;

row.insertCell(2).innerHTML=jobType;

row.insertCell(3).innerHTML=priority;

row.insertCell(4).innerHTML="Queued";

document.getElementById("jobName").value="";

}