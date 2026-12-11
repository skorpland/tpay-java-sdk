package com.tpay;

import io.dropwizard.views.View;

public class PaymentView extends View {

  private int amount;
  private String tpayOrderId;

  public PaymentView(int amount, String tpayOrderId) {
    super("/index.ftl");
    this.amount = amount;
    this.tpayOrderId = tpayOrderId;
  }

  public int getAmount() {
    return amount;
  }

  public String getTpayOrderId() {
    return tpayOrderId;
  }
}
