// Fetch available spots dynamically
document.addEventListener("DOMContentLoaded", function () {
  const spotList = document.getElementById("spotList");
  if (spotList) {
    fetch("ParkingSystemWeb/SpotServlet")

      .then(response => response.json())
      .then(data => {
        spotList.innerHTML = "";
        data.forEach(spot => {
          let li = document.createElement("li");
          li.textContent = `ID: ${spot.id}, Spot Number: ${spot.spotNumber}`;
          spotList.appendChild(li);
        });
      });
  }
});

// Cancel booking
function cancelBooking(event) {
  event.preventDefault();
  const bookingId = document.getElementById("bookingId").value;

  fetch("BookingServlet?bookingId=" + bookingId, {
    method: "DELETE"
  }).then(() => {
    alert("Booking canceled!");
  });
}
