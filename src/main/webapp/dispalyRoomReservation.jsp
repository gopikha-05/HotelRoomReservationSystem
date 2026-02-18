<%@ page import="com.wipro.hotel.bean.RoomReservationBean" %>

<!DOCTYPE html>
<html>
<head>
    <title>Reservation Details</title>
</head>
<body>

<%
RoomReservationBean bean = (RoomReservationBean) request.getAttribute("bean");

if(bean == null){
%>
    <h3>No matching records exists! Please try again!</h3>
<%
}else{
%>

<h3>Reservation Details</h3>

Record ID: <%= bean.getRecordId() %><br>
Guest Name: <%= bean.getGuestName() %><br>
Room Type: <%= bean.getRoomType() %><br>
Check-In Date: <%= bean.getCheckInDate() %><br>
Check-Out Date: <%= bean.getCheckOutDate() %><br>
Room Number: <%= bean.getRoomNo() %><br>
Remarks: <%= bean.getRemarks() %><br>

<%
}
%>

<br>
<a href="menu.html">Go Back to Menu</a>

</body>
</html>
