package com.example.demo.entity;

import java.util.Date;

public class Intern {
    private String tel;
    private String name;
    private Boolean gender;
    private String identity;
    private Integer emergencyTel;
    private String college;
    private String major;
    private Integer grade;
    private Integer department;
    private String mentor;
    private Integer park;
    private Date startTime;
    private Date endTime;
    private Date remoteStartTime;
    private Date remoteEndTime;
    private Boolean areaAccess;

    private Boolean buildingAccess;
    private Boolean network;
    private Boolean station;
    private String task;
    private String detailTask;
    private String note;


    public String getTel() { return tel; }
    public void setTel(String tel) { this.tel = tel; }



    public Boolean getBuildingAccess() { return buildingAccess; }
    public void setBuildingAccess(Boolean buildingAccess) {
        this.buildingAccess = buildingAccess;
    }
}