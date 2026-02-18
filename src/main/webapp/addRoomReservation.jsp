<%@ page language="java" %>
<!DOCTYPE html>
<html>
<head>
    <title>Add Room Reservation</title>
</head>
<body>

<h2>Add Room Reservation</h2>

<form action="MainServlet" method="post">

    <input type="hidden" name="operation" value="newRecord">

    Guest Name:
    <input type="text" name="guestName" required><br><br>

    Room Type:
    <select name="roomType">
        <option value="Single">Single</option>
        <option value="Double">Double</option>
        <option value="Deluxe">Deluxe</option>
    </select><br><br>

    Check-In Date:
    <input type="date" name="checkInDate" required><br><br>

    Check-Out Date:
    <input type="date" name="checkOutDate" required><br><br>

    Room Number:
    <input type="text" name="roomNo"><br><br>

    Remarks:
    <input type="text" name="remarks"><br><br>

    <input type="submit" value="Add Reservation">

</form>

</body>
</html>
