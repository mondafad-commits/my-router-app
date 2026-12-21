
const ROUTER_URL = "http://192.168.1.1";

function openRouter() {
  document.getElementById("status").textContent =
    "جاري فتح إعدادات الراوتر...";

  window.location.href = ROUTER_URL;
}

async function checkRouter() {
  const status = document.getElementById("status");

  status.textContent = "جاري فحص الاتصال...";

  try {
    const response = await fetch(ROUTER_URL, {
      mode: "no-cors",
      cache: "no-store"
    });

    status.textContent = "تم إرسال طلب الاتصال بالراوتر.";
  } catch (error) {
    status.textContent =
      "تعذر الفحص. تأكد من اتصال الهاتف بشبكة الراوتر.";
  }
}
