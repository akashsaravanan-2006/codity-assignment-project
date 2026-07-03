let queueId = 1;

function addQueue(){

    let queueName =
        document.getElementById("queueName").value;

    let priority =
        document.getElementById("priority").value;

    let concurrency =
        document.getElementById("concurrency").value;

    if(queueName===""){

        alert("Enter Queue Name");

        return;

    }

    let table =
        document.getElementById("queueTable");

    let row =
        table.insertRow(-1);

    row.insertCell(0).innerHTML=queueId++;

    row.insertCell(1).innerHTML=queueName;

    row.insertCell(2).innerHTML=priority;

    row.insertCell(3).innerHTML=concurrency;

    row.insertCell(4).innerHTML="Running";

    document.getElementById("queueName").value="";

    document.getElementById("concurrency").value="";

}