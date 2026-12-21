document.addEventListener("DOMContentLoaded", () => {
  const router = "http://192.168.1.1";

  const button = document.getElementById("connect");

  if (button) {
    button.addEventListener("click", () => {
      window.location.href = router;
    });
  }
});
