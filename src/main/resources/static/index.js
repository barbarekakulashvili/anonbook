async function loadPosts() {
    let res = await fetch("/post");
    let data = await res.json();

    let container = document.getElementById("posts");
    container.innerHTML = "";

    data.forEach(p => {
        let div = document.createElement("div");

        div.className = "post";

        div.innerHTML = `
            <p>${p.content}</p>
            <small>${p.creationTime ? new Date(p.creationTime).toLocaleString() : ""}</small>
            ${p.imageName ? `<img src="/uploads/${p.imageName}">` : ""}
            <button class="view-btn" onclick="viewPost(${p.id})">View Post</button>
        `;

        container.appendChild(div);
    });
}

function viewPost(id) {
    window.location.href = "post.html?id=" + id;
}

loadPosts();