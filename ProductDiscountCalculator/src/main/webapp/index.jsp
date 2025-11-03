<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Product Discount Calculator</title>
    <meta charset="UTF-8">
</head>
<body>
<h2>Product Discount Calculator</h2>
<form action="/display-discount" method="post">
    <label>Product Description:</label><br/>
    <input type="text" name="description" placeholder="Enter product description"/><br/><br/>

    <label>List Price:</label><br/>
    <input type="text" name="price" placeholder="Enter list price"/><br/><br/>

    <label>Discount Percent:</label><br/>
    <input type="text" name="discount" placeholder="Enter discount percent"/><br/><br/>

    <input type="submit" value="Calculate Discount"/>
</form>
</body>
</html>
