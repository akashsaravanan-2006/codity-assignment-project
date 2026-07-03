window.onload = function () {

    fetch("http://localhost:8080/dashboard")
        .then(response => response.json())
        .then(data => {

            document.getElementById("totalProjects").innerHTML = data.totalProjects;
            document.getElementById("totalQueues").innerHTML = data.totalQueues;
            document.getElementById("totalJobs").innerHTML = data.totalJobs;
            document.getElementById("totalWorkers").innerHTML = data.totalWorkers;
            document.getElementById("completedJobs").innerHTML = data.completedJobs;
            document.getElementById("failedJobs").innerHTML = data.failedJobs;

        })
        .catch(error => {
            console.error(error);
            alert("Unable to load dashboard.");
        });

};