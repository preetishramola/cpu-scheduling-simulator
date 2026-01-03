let processCount = 0;

// Add process row
function addProcess() {
    const tbody = document.querySelector("#processTable tbody");

    const row = document.createElement("tr");
    row.innerHTML = `
        <td>P${processCount + 1}</td>
        <td><input type="number" min="0" value="0"></td>
        <td><input type="number" min="1" value="1"></td>
    `;

    tbody.appendChild(row);
    processCount++;
}

// Collect input + call backend
function simulate() {
    const algorithm = document.getElementById("algorithm").value;
    const quantum = parseInt(document.getElementById("quantum").value || 0);

    const processes = [];
    const rows = document.querySelectorAll("#processTable tbody tr");

    rows.forEach(row => {
        const cells = row.querySelectorAll("td");
        processes.push({
            name: cells[0].innerText,
            arrivalTime: parseInt(cells[1].querySelector("input").value),
            serviceTime: parseInt(cells[2].querySelector("input").value),
            priority: 1
        });
    });

    fetch("http://localhost:8080/api/schedule/simulate", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({
            algorithm,
            quantum,
            processes
        })
    })
    .then(res => {
        if (!res.ok) throw new Error("HTTP error");
        return res.json();
    })
    .then(data => renderTimeline(data.timeline))
    .catch(err => alert("Backend error: " + err.message));
}

// Convert backend timeline → Gantt blocks
function renderTimeline(timeline) {
    const gantt = document.getElementById("gantt");
    gantt.innerHTML = "";

    if (!timeline || timeline.length === 0) return;

    let start = timeline[0].time;
    let current = timeline[0].process;

    for (let i = 1; i <= timeline.length; i++) {
        if (i === timeline.length || timeline[i].process !== current) {
            const end = timeline[i - 1].time + 1;

            const block = document.createElement("div");
            block.className = "gantt-block";
            block.style.width = (end - start) * 45 + "px";
            block.style.backgroundColor = getColor(current);
            block.textContent = current;

            const time = document.createElement("div");
            time.className = "gantt-time";
            time.textContent = `${start} – ${end}`;

            block.appendChild(time);
            gantt.appendChild(block);

            if (i < timeline.length) {
                start = timeline[i].time;
                current = timeline[i].process;
            }
        }
    }
}

// Stable colors
function getColor(process) {
    const colors = {
        P1: "#1abc9c",
        P2: "#3498db",
        P3: "#9b59b6",
        P4: "#e67e22",
        P5: "#e74c3c"
    };
    return colors[process] || "#34495e";
}

// Initial rows
addProcess();
addProcess();
addProcess();
addProcess();
