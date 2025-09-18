package com.example.lab2_20203266_iot.utils;

import com.example.lab2_20203266_iot.models.AccessPoint;
import com.example.lab2_20203266_iot.models.Router;
import com.example.lab2_20203266_iot.models.Switch;

import java.util.ArrayList;
import java.util.List;

public class DataManager {
    private static DataManager instance;
    private List<Router> routers;

    private DataManager() {
        routers = new ArrayList<>();
    }

    public static DataManager getInstance() {
        if (instance == null) {
            instance = new DataManager();
        }
        return instance;
    }

    public List<Router> getRouters() {
        return routers;
    }

    public void addRouter(Router r) {
        routers.add(r);
    }

    public void updateRouter(int index, Router r) {
        routers.set(index, r);
    }

    public void deleteRouter(int index) {
        routers.remove(index);
    }

    private List<Switch> switches = new ArrayList<>();
    private List<AccessPoint> accessPoints = new ArrayList<>();

    // Métodos para Switch
    public List<Switch> getSwitches() { return switches; }
    public void addSwitch(Switch s) { switches.add(s); }
    public void updateSwitch(int index, Switch s) { switches.set(index, s); }
    public void deleteSwitch(int index) { switches.remove(index); }

    // Métodos para Access Point
    public List<AccessPoint> getAccessPoints() { return accessPoints; }
    public void addAccessPoint(AccessPoint ap) { accessPoints.add(ap); }
    public void updateAccessPoint(int index, AccessPoint ap) { accessPoints.set(index, ap); }
    public void deleteAccessPoint(int index) { accessPoints.remove(index); }

}
