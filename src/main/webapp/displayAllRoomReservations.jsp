<%@ page import="java.util.List" %>
<%@ page import="com.wipro.hotel.bean.RoomReservationBean" %>

<!DOCTYPE html>
<html>
<head>
    <title>All Reservations</title>
</head>
<body>

<h2>All Room Reservations</h2>

<%
List<RoomReservationBean> list =
    (List<RoomReservationBean>) request.getAttribute("list");

if(list == null || list.isEmpty()){
%>
    <h3>No records available!</h3>
<%
}else{
    for(RoomReservationBean bean : list){
%>

<hr>
Record ID: <%= bean.getRecordId() %><br>
Guest Name: <%= bean.getGuestName() %><br>
Room Type: <%= bean.getRoomType() %><br>
Check-In Date: <%= bean.getCheckInDate() %><br>
Check-Out Date: <%= bean.getCheckOutDate() %><br>
Room Number: <%= bean.getRoomNo() %><br>
Remarks: <%= bean.getRemarks() %><br>

<%
    }
}
%>

<br>
<a href="menu.html">Go Back to Menu</a>

</body>
</html>
