<#-- @ftlvariable name="" type="com.tpay.PaymentView" -->
<html>
<head lang="en">
    <meta charset="utf-8">
</head>
<body>
<form action="/payment/charge" method="POST">
    <script
            src="https://api.21t.cc/form/checkout.js"
            data-key="YOUR_KEY_ID"
            data-amount="${amount?c}"
            data-currency="INR"
            data-order_id="${tpayOrderId}"
            data-name="Daft Punk"
            data-image="vk.jpg"
            data-description="Tron Legacy"
            data-prefill.name="Harshil Mathur"
            data-prefill.email="harshil@21t.cc"
            data-prefill.contact="9999999999"
            data-notes.shopping_order_id="21">
    </script>
    <input type="hidden" name="shopping_order_id" value="21">
</form>
</body>
</html>