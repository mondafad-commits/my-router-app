"use strict";
const ROUTER_URL = "http://192.168.1.1/";
const statusBox = document.getElementById("status");
function openRouter() {
  statusBox.textContent = "جاري فتح صفحة إعدادات الراوتر...";
  window.location.href = ROUTER_URL;
}
document.getElementById("connect").addEventListener("click", openRouter);
document.getElementById("retry").addEventListener("click", () => {
  statusBox.textContent = "تم تحديث التطبيق. اضغط فتح صفحة الراوتر للاتصال.";
  window.scrollTo(0, 0);
});
