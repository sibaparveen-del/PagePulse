function auditWebsite() {

    let url = document.getElementById("url").value;

    let loading = document.getElementById("loading");
    let result = document.getElementById("result");

    if (url.trim() === "") {
        result.innerHTML = "<p class='error'>Please enter a website URL.</p>";
        return;
    }

    loading.innerHTML = "Auditing Website...";
    result.innerHTML = "";

    fetch("/api/audit?url=" + encodeURIComponent(url))
        .then(response => {
            if (!response.ok) {
                throw new Error("Request failed");
            }
            return response.json();
        })
        .then(data => {

            loading.innerHTML = "";

            result.innerHTML = `
                <div class="card">
                    <h2>Audit Report</h2>

                    <p><b>URL:</b> ${data.url}</p>
                    <p><b>Status:</b> <span class="success">${data.status}</span></p>
                    <p><b>Response Time:</b> ${data.responseTime} ms</p>
                    <p><b>Title:</b> ${data.title}</p>
                    <p><b>Meta Description:</b> ${data.metaDescription || "Not Available"}</p>
                    <p><b>Word Count:</b> ${data.wordCount}</p>
                    <p><b>H1 Count:</b> ${data.h1Count}</p>
                </div>
            `;
        })
        .catch(error => {

            loading.innerHTML = "";

            result.innerHTML = `
                <div class="card">
                    <h2 style="color:red;">Error</h2>
                    <p>Invalid Website URL or Website Not Reachable.</p>
                </div>
            `;
        });

}