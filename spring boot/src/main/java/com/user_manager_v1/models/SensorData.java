package com.user_manager_v1.models;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;
import java.util.Date;
import java.util.*;


@Entity
@Table(name = "data")
public class SensorData {

    @Id
    private int data_id;
    private String fumee;
    private String ultrason1;
    private String ultrason2;

    public String getUltrason1() {
        return ultrason1;
    }

    public void setUltrason1(String ultrason1) {
        this.ultrason1 = ultrason1;
    }

    public String getUltrason2() {
        return ultrason2;
    }

    public void setUltrason2(String ultrason2) {
        this.ultrason2 = ultrason2;
    }

    public int getData_id() {
        return data_id;
    }

    public void setData_id(int data_id) {
        this.data_id = data_id;
    }

    public String getFumee() {
        return fumee;
    }

    public void setFumee(String fumee) {
        this.fumee = fumee;
    }




}
