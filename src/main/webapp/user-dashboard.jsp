<%@ page import="java.util.*,com.parking.ParkingSpot,com.parking.ParkingSpotDAO,com.parking.BookingDAO,com.parking.Booking" %>
<%
    com.parking.User loggedUser = (com.parking.User) session.getAttribute("user");
    if (loggedUser == null) {
        response.sendRedirect("login.html");
        return;
    }

    ParkingSpotDAO spotDAO = new ParkingSpotDAO();
    List<ParkingSpot> spots = spotDAO.getAllSpots();

    BookingDAO bookingDAO = new BookingDAO();
    List<Booking> myBookings = bookingDAO.getBookingsByUserId(loggedUser.getId());

    // Convert my bookings into a Set for easy lookup
    Set<Integer> myBookedSpotIds = new HashSet<>();
    for (Booking b : myBookings) {
        myBookedSpotIds.add(b.getSpotId());
    }
%>
<html>
<head>
  <title>User Dashboard</title>
  <style>
    .available { background: green; color: white; padding: 10px; margin: 5px; display:inline-block; }
    .booked { background: red; color: white; padding: 10px; margin: 5px; display:inline-block; }
  </style>
</head>
<body>
  <h2>Welcome, <%= loggedUser.getName() %></h2>
  <a href="LogoutServlet">Logout</a>

  <h3>Parking Slots</h3>
  <div>
    <% for(ParkingSpot s : spots){ %>
      <div class="<%= s.isAvailable() ? "available" : "booked" %>">
        <%= s.getSpotNumber() %>
        <% if(s.isAvailable()){ %>
          <!-- Show book button if available -->
          <form action="BookSpotServlet" method="post" style="display:inline;">
            <input type="hidden" name="spotId" value="<%= s.getId() %>">
            <button type="submit">Book</button>
          </form>
        <% } else if(myBookedSpotIds.contains(s.getId())) { %>
          <!-- Show cancel button only for THIS user’s booking -->
          <form action="CancelBookingServlet" method="post" style="display:inline;">
            <input type="hidden" name="spotId" value="<%= s.getId() %>">
            <button type="submit">Cancel</button>
          </form>
        <% } else { %>
          <!-- Booked by someone else -->
          <span>(Booked)</span>
        <% } %>
      </div>
    <% } %>
  </div>
</body>
</html>
