package com.corejava.creational;

import java.io.Serial;
import java.io.Serializable;

/** Eagerly initialised singleton that also defends against cloning and deserialisation. */
class Pattern implements Cloneable, Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private static final Pattern INSTANCE = new Pattern();

    private volatile String name;

    private Pattern() {
    }

    public static Pattern getInstance() {
        return INSTANCE;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public Object clone() throws CloneNotSupportedException {
        throw new CloneNotSupportedException("Cloning a singleton is not supported");
    }

    /** Without this, deserialisation would create a second instance. */
    @Serial
    private Object readResolve() {
        return INSTANCE;
    }
}
