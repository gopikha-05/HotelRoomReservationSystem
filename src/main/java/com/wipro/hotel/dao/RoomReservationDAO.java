package com.wipro.hotel.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.SQLException;

import java.text.SimpleDateFormat;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.wipro.hotel.bean.RoomReservationBean;
import com.wipro.hotel.util.DBUtil;

public class RoomReservationDAO {

    public boolean recordExists(String guestName, Date checkInDate) {
        boolean exists = false;

        try {
            Connection con = DBUtil.getDBConnection();

            PreparedStatement ps = con.prepareStatement(
                    "SELECT RECORDID FROM ROOMRES_TB WHERE GUESTNAME=? AND CHECKIN_DATE=?");

            ps.setString(1, guestName);
            ps.setDate(2, new java.sql.Date(checkInDate.getTime()));

            ResultSet rs = ps.executeQuery();
            exists = rs.next();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return exists;
    }

    public String generateRecordID(String guestName, Date checkInDate) {

        String recordId = "";

        try {
            Connection con = DBUtil.getDBConnection();

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT ROOMRES_SEQ.NEXTVAL FROM DUAL");

            rs.next();
            int seq = rs.getInt(1);

            SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");

            recordId = sdf.format(checkInDate)
                    + guestName.substring(0, 2).toUpperCase()
                    + seq;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return recordId;
    }

    public String createRecord(RoomReservationBean bean) {

        try {
            Connection con = DBUtil.getDBConnection();

            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO ROOMRES_TB VALUES(?,?,?,?,?,?,?)");

            ps.setString(1, bean.getRecordId());
            ps.setString(2, bean.getGuestName());
            ps.setString(3, bean.getRoomType());
            ps.setDate(4, new java.sql.Date(bean.getCheckInDate().getTime()));
            ps.setDate(5, new java.sql.Date(bean.getCheckOutDate().getTime()));
            ps.setString(6, bean.getRoomNo());
            ps.setString(7, bean.getRemarks());

            int rows = ps.executeUpdate();

            if (rows > 0)
                return bean.getRecordId();
            else
                return "FAIL";

        } catch (Exception e) {
            e.printStackTrace();
            return "FAIL";
        }
    }

    public RoomReservationBean fetchRecord(String guestName, Date checkInDate) {

        RoomReservationBean bean = null;

        try {
            Connection con = DBUtil.getDBConnection();

            PreparedStatement ps = con.prepareStatement(
                    "SELECT * FROM ROOMRES_TB WHERE GUESTNAME=? AND CHECKIN_DATE=?");

            ps.setString(1, guestName);
            ps.setDate(2, new java.sql.Date(checkInDate.getTime()));

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                bean = new RoomReservationBean();

                bean.setRecordId(rs.getString(1));
                bean.setGuestName(rs.getString(2));
                bean.setRoomType(rs.getString(3));
                bean.setCheckInDate(rs.getDate(4));
                bean.setCheckOutDate(rs.getDate(5));
                bean.setRoomNo(rs.getString(6));
                bean.setRemarks(rs.getString(7));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return bean;
    }

    public List<RoomReservationBean> fetchAllRecords() {

        List<RoomReservationBean> list = new ArrayList<>();

        try {
            Connection con = DBUtil.getDBConnection();

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM ROOMRES_TB");

            while (rs.next()) {

                RoomReservationBean bean = new RoomReservationBean();

                bean.setRecordId(rs.getString(1));
                bean.setGuestName(rs.getString(2));
                bean.setRoomType(rs.getString(3));
                bean.setCheckInDate(rs.getDate(4));
                bean.setCheckOutDate(rs.getDate(5));
                bean.setRoomNo(rs.getString(6));
                bean.setRemarks(rs.getString(7));

                list.add(bean);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}
