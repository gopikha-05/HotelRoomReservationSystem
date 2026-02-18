package com.wipro.hotel.servlets;

import java.io.IOException;
import java.text.SimpleDateFormat;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import com.wipro.hotel.bean.RoomReservationBean;
import com.wipro.hotel.service.Administrator;


public class MainServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    Administrator admin = new Administrator();

    protected void doPost(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String operation = req.getParameter("operation");

        try {
            if ("newRecord".equals(operation)) {

                RoomReservationBean bean = new RoomReservationBean();

                bean.setGuestName(req.getParameter("guestName"));
                bean.setRoomType(req.getParameter("roomType"));

                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                bean.setCheckInDate(sdf.parse(req.getParameter("checkInDate")));
                bean.setCheckOutDate(sdf.parse(req.getParameter("checkOutDate")));

                bean.setRoomNo(req.getParameter("roomNo"));
                bean.setRemarks(req.getParameter("remarks"));

                String result = admin.addRecord(bean);

                if ("FAIL".equals(result))
                    res.sendRedirect("error.html");
                else
                    res.sendRedirect("success.html");
            }

        } catch (Exception e) {
            res.sendRedirect("error.html");
        }
    }
}
