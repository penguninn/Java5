package com.fpl.lab7.model;

import java.io.Serializable;

public interface Report {

    Serializable getGroup();

    Double getSum();

    Long getCount();
}
