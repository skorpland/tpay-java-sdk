package com.tpay;

import javax.ws.rs.Consumes;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.MultivaluedMap;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.Response.Status;

import org.apache.commons.lang3.StringUtils;
import org.json.JSONObject;

import io.dropwizard.views.View;

@Path("/payment")
public class PaymentResource {

  private TpayClient client;
  private int amount = 500;

  private String apiKey;
  private String secretKey;
  
  public PaymentResource(String apiKey, String secretKey) {
    this.apiKey = apiKey;
    this.secretKey = secretKey;
    try {
      this.client = new TpayClient(this.apiKey, this.secretKey);
    } catch (TpayException e) {
      // TODO Auto-generated catch block
      e.printStackTrace();
    }
    
  }

  @GET
  @Produces(MediaType.TEXT_HTML)
  public View getPaymentForm() throws TpayException {
    JSONObject options = new JSONObject();
    options.put("amount", amount); // Note: The amount should be in paise.
    options.put("currency", "INR");
    options.put("order_id", "txn_123456");
    options.put("payment_capture", 1);
    Order order = client.Orders.create(options);
    return new PaymentView(amount, (String) order.get("id"));
  }

  @POST
  @Path("/charge")
  @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
  @Produces(MediaType.APPLICATION_JSON)
  public Response charge(MultivaluedMap<String, String> formParams) {
    String paymentId = formParams.getFirst("tpay_payment_id");
    String tpaySignature = formParams.getFirst("tpay_signature");
    String orderId = formParams.getFirst("tpay_order_id");
    JSONObject options = new JSONObject();

    if (StringUtils.isNotBlank(paymentId) && StringUtils.isNotBlank(tpaySignature)
        && StringUtils.isNotBlank(orderId)) {
      try {
        options.put("tpay_payment_id", paymentId);
        options.put("tpay_order_id", orderId);
        options.put("tpay_signature", tpaySignature);
        boolean isEqual = Utils.verifyPaymentSignature(options, this.secretKey);

        if (isEqual) {
          return Response.ok().build();
        }
      } catch (TpayException e) {
        System.out.println("Exception caused because of " + e.getMessage());
        return Response.status(Status.BAD_REQUEST).build();
      }
    }
    return Response.status(Status.BAD_REQUEST).build();
  }
}
