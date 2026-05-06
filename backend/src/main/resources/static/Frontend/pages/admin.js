

// ---------------- INIT ----------------
window.onload = () => {
    loadAll();
};

function loadAll() {
    loadStats();
    loadUsers();
}

// ---------------- LOAD STATS ---------------->
async function loadStats() {
    try {
        const res = await fetch("http://localhost:8081/api/admin/stats");

        if (!res.ok) throw new Error("Failed to fetch stats");

        const data = await res.json();

        document.getElementById("totalUsers").innerText = data.totalUsers ?? 0;
        document.getElementById("activeUsers").innerText = data.activeUsers ?? 0;
        document.getElementById("blockedUsers").innerText = data.blockedUsers ?? 0;

    } catch (err) {
        console.error("Error loading stats:", err);
    }
}

// ---------------- LOAD USERS ----------------
async function loadUsers() {
    try {
        const res = await fetch("http://localhost:8081/api/admin/users");

        if (!res.ok) throw new Error("Failed to fetch users");

        const data = await res.json();

        const rows = data.map(user => `
            <tr>
                <td>${user.id}</td>
                <td>${user.username}</td>
                <td>${user.email}</td>

                <td>
                    <span class="badge ${
                        user.status === 'ACTIVE' ? 'bg-success' : 'bg-danger'
                    }">
                        ${user.status}
                    </span>
                </td>

                <td>
                    <button class="btn btn-danger btn-sm"
                        onclick="blockUser(${user.id})">
                        Block
                    </button>

                    <button class="btn btn-success btn-sm"
                        onclick="unblockUser(${user.id})">
                        Unblock
                    </button>
                </td>
            </tr>
        `).join("");

        document.getElementById("userTable").innerHTML = rows;

    } catch (err) {
        console.error("Error loading users:", err);
    }
}

// ---------------- BLOCK USER ----------------
async function blockUser(id) {
    try {
        const res = await fetch(`http://localhost:8081/api/admin/block/${id}`, {
            method: "PUT"
        });

        if (!res.ok) throw new Error("Failed to block user");

        loadAll();

    } catch (err) {
        console.error("Block error:", err);
    }
}

// ---------------- UNBLOCK USER ----------------
async function unblockUser(id) {
    try {
        const res = await fetch(`http://localhost:8081/api/admin/unblock/${id}`, {
            method: "PUT"
        });

        if (!res.ok) throw new Error("Failed to unblock user");

        loadAll();

    } catch (err) {
        console.error("Unblock error:", err);
    }
}