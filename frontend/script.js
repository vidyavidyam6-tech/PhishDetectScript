document.getElementById("emailForm").addEventListener("submit", async function (event) {

    event.preventDefault();

    const email = new URLSearchParams();

    email.append("sender", document.getElementById("sender").value);
    email.append("subject", document.getElementById("subject").value);
    email.append("body", document.getElementById("body").value);
    email.append("link", document.getElementById("link").value);
    email.append("attachment", document.getElementById("attachment").value);

    try {
        const response = await fetch("https://phishdetectscript.onrender.com/analyze", {
            method: "POST",
            headers: {
                "Content-Type": "application/x-www-form-urlencoded"
            },
            body: email.toString()
        });

        const result = await response.json();

        const status = document.getElementById("resultStatus");
        const message = document.getElementById("resultMessage");
        const warningList = document.getElementById("warningList");

        warningList.innerHTML = "";

        if (result.status === "Safe") {
            status.textContent = "SAFE EMAIL";
            message.textContent = "No phishing rules matched.";
            status.style.color = "green";
        } else {
            status.textContent = "PHISHING DETECTED";
            message.textContent = "Suspicious patterns were found.";
            status.style.color = "red";

            result.warnings.forEach(function (warning) {
                const item = document.createElement("p");
                item.textContent = "⚠ " + warning;
                warningList.appendChild(item);
            });
        }

        drawGraph(result.warnings.length);

    } catch (error) {
        alert("Cannot connect to Java backend.");
        console.error(error);
    }
});

function drawGraph(detected) {

    const canvas = document.getElementById("detectionChart");
    const ctx = canvas.getContext("2d");

    ctx.clearRect(0, 0, canvas.width, canvas.height);

    const safe = 3 - detected;

    ctx.font = "14px Arial";
    ctx.fillStyle = "black";
    ctx.fillText("Detection Summary", 10, 20);

    ctx.fillText("Matched rules", 10, 65);
    ctx.fillStyle = "red";
    ctx.fillRect(130, 48, detected * 60, 25);

    ctx.fillStyle = "black";
    ctx.fillText("Unmatched rules", 10, 110);
    ctx.fillStyle = "green";
    ctx.fillRect(130, 93, safe * 60, 25);

    ctx.fillStyle = "black";
    ctx.fillText("Matched: " + detected, 10, 155);
    ctx.fillText("Unmatched: " + safe, 10, 180);
}
