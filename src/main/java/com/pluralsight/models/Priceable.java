package com.pluralsight.models;

import java.math.BigDecimal;

//! An interface is a promise: "Any class that implements me will have getPrice()"
public interface Priceable {

    //! (); not () {} because an interface doesn't have / know a price. What it's handed to will have / know though.
    public BigDecimal getPrice();

}
