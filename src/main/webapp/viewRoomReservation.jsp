<%@ page language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>View Room Reservation</title>
</head>
<body>

<h2>View Room Reservation</h2>

<form action="MainServlet" method="post">

    <input type="hidden" name="operation" value="viewRecord">

    Guest Name:
    <input type="text" name="guestName" required><br><br>

    Check-In Date:
    <input type="date" name="checkInDate" required><br><br>

    <input type="submit" value="Search">

</form>

</body>
</html>
