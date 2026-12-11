# Tpay Sample App for Java

Sample application for Tpay Java Integration built with the [Dropwizard Framework](http://www.dropwizard.io/1.0.2/docs/).

## Prerequisites

- Java JDK 8+
- Apache Maven 3+
- Tpay **Key ID** and **Key Secret** from [https://21t.cc/payment-gateway/apis/apikey](https://21t.cc/payment-gateway/apis/apikey)

## Steps to Run Sample App

1. Obtain your `apiKey` (Key ID) and `secretKey` (Key Secret) from [https://21t.cc/payment-gateway/apis/apikey](https://21t.cc/payment-gateway/apis/apikey).
2. Open `src/main/resources/index.ftl` and replace `YOUR_KEY_ID` in `data-key` with your Tpay Key ID. (The script points to `https://api.21t.cc/form/checkout.js`.)
3. Add your `apiKey` and `secretKey` in `server.yml`:
   ```yaml
   apiKey: your_api_key
   secretKey: your_api_secret
   ```
4. Build the project:
   ```bash
   mvn clean install
   ```
5. Run the server:
   ```bash
   java -jar target/tpay-java-testapp-1.0-SNAPSHOT.jar server server.yml
   ```

## Integration Flow

1. Render the checkout form using `https://api.21t.cc/form/checkout.js`.
2. Receive `tpay_payment_id` (and `tpay_signature`) in your `/payment/charge` form submission handler.
3. Verify the signature and capture the payment on your backend using your Tpay `apiKey` and `secretKey`.

## Support

Visit [https://support.21t.cc](https://support.21t.cc) or [https://21t.cc](https://21t.cc) for documentation and support.
