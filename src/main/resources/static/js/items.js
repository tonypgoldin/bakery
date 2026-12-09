document.addEventListener("DOMContentLoaded", function () {

    var container = document.getElementById("pastries");

    if (!container) { return; }

    container.addEventListener("click", function (event) {

        var button = event.target.closest(".submit-item");

        if (!button) {
            return;
        }

        var itemSku = button.getAttribute("data-id");

        handleClick(itemSku);
    });
});

function handleClick(itemSku) {
    var xhr = new XMLHttpRequest();
    console.log("item :", itemSku);

    xhr.open("POST",
        "/basket/" + itemSku,
        true);

    xhr.setRequestHeader(
        "Content-Type",
        "application/json"
    );

    xhr.onload = function () {
        if (xhr.status >= 200 && xhr.status < 300) {
            console.log("Item successfully processed");
        } else {
            console.error("HTTP error: " + xhr.status);
        }
    };

    xhr.onerror = function () {
        console.error("Error processing item");
    };

    xhr.send();
}
