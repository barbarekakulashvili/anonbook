let postId = new URLSearchParams(window.location.search).get("id");

async function createPost() {
    let content = document.getElementById("content");
    let image = document.getElementById("image");

    let formData = new FormData();
    formData.append("content", content.value);

    if (image.files[0]) {
        formData.append("image", image.files[0]);
    }

    await fetch("/post", {
        method: "POST",
        body: formData
    });

    content.value = "";
    image.value = "";
}

async function loadPost() {
    if (!postId) return;

    let res = await fetch("/post/" + postId);
    let p = await res.json();

    document.body.innerHTML = `
        <header>ANONBOOK</header>

        <div class="container">

            <div class="card">
                <h2>${p.content}</h2>
                ${p.imageName ? `<img src="/uploads/${p.imageName}" style="width:100%; border-radius:10px;">` : ""}
                <small>${p.creationTime ? new Date(p.creationTime).toLocaleString() : ""}</small>
            </div>

            <div class="card" style="margin-top:15px;">
                <h3>Comments</h3>

                <div id="comments"></div>

                <input id="commentText" placeholder="Write comment"
                    style="width:100%; padding:10px; margin-top:10px; border-radius:8px; border:1px solid #ccc;">

                <button onclick="addComment()"
                    style="width:100%; margin-top:10px; padding:10px; background:#2196f3; color:white; border:none; border-radius:8px;">
                    Add Comment
                </button>

                <button onclick="window.location.href='index.html'"
                    style="width:100%; margin-top:10px; padding:10px; border:1px solid #3f51b5; background:white; color:#3f51b5; border-radius:8px;">
                    View Posts
                </button>
            </div>

        </div>
    `;

    loadComments();
}

async function loadComments() {
    let res = await fetch("/comment/" + postId);
    let data = await res.json();

    let container = document.getElementById("comments");
    container.innerHTML = "";

    data.forEach(c => {
        let div = document.createElement("div");
        div.style.padding = "8px";
        div.style.borderBottom = "1px solid #eee";
        div.innerText = c.content;
        container.appendChild(div);
    });
}

async function addComment() {
    let text = document.getElementById("commentText").value;

    await fetch("/comment", {
        method: "POST",
        headers: { "Content-Type": "application/x-www-form-urlencoded" },
        body: `postId=${postId}&content=${encodeURIComponent(text)}`
    });

    document.getElementById("commentText").value = "";
    loadComments();
}

if (postId) {
    loadPost();
}