<%@ page import="java.util.*,com.parking.*" %>
<%@ page session="true" %>
<%
    String admin = (String) session.getAttribute("admin");
    if(admin == null){
        response.sendRedirect("admin-login.html");
        return;
    }
    List<ParkingSpot> spots = (List<ParkingSpot>) request.getAttribute("spots");
    List<User> users = (List<User>) request.getAttribute("users");
    List<Booking> bookings = (List<Booking>) request.getAttribute("bookings");
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8">
    <title>Admin Dashboard</title>
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
  <div class="container">
    <h2>Admin Dashboard</h2>
    <a href="LogoutServlet" class="btn">Logout</a>

    <h3>Add New Slot</h3>
    <form method="post" action="AddSlotServlet">
      <input type="text" name="spotNumber" placeholder="Spot Number (e.g. A1)" required>
      <button type="submit">Add Slot</button>
    </form>

    <h3>All Spots</h3>
    <div class="slots">
      <%
        for(ParkingSpot s : spots){
            String cls = s.isAvailable() ? "available" : "booked";
            out.println("<div class='slot "+cls+"'><strong>"+s.getSpotNumber()+"</strong></div>");
        }
      %>
    </div>

    <h3>All Bookings</h3>
    <table>
      <tr><th>Booking ID</th><th>User</th><th>User Email</th><th>Spot</th><th>Time</th></tr>
      <%
        for(Booking b : bookings){
            User u = new UserDAO().getAllUsers().stream().filter(x->x.getId()==b.getUserId()).findFirst().orElse(null);
            ParkingSpot p = new ParkingSpotDAO().getSpotById(b.getSpotId());
      %>
        <tr>
          <td><%= b.getId() %></td>
          <td><%= u != null ? u.getName() : b.getUserId() %></td>
          <td><%= u != null ? u.getEmail() : "" %></td>
          <td><%= p != null ? p.getSpotNumber() : b.getSpotId() %></td>
          <td><%= b.getBookingTime() %></td>
        </tr>
      <%
        }
      %>
    </table>

    <h3>Users</h3>
    <table>
      <tr><th>ID</th><th>Name</th><th>Phone</th><th>Email</th></tr>
      <%
        for(User u : users){
            out.println("<tr><td>"+u.getId()+"</td><td>"+u.getName()+"</td><td>"+u.getPhone()+"</td><td>"+u.getEmail()+"</td></tr>");
        }
      %>
    </table>
  </div>
</body>
</html>
