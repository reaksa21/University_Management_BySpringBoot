document.addEventListener("DOMContentLoaded", () => {
    const toggle = document.getElementById("menuToggle");
    const sidebar = document.getElementById("sidebar");
    const backdrop = document.getElementById("sidebarBackdrop");

    if (!toggle || !sidebar || !backdrop) return;

    const closeMenu = () => {
        sidebar.classList.remove("open");
        backdrop.classList.remove("open");
    };

    toggle.addEventListener("click", () => {
        sidebar.classList.toggle("open");
        backdrop.classList.toggle("open");
    });

    backdrop.addEventListener("click", closeMenu);
});
