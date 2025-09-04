<%--
  Created by IntelliJ IDEA.
  User: tarin
  Date: 5/27/2025
  Time: 4:11 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Luxury Auction | Home</title>
    <style>
        body {
            margin: 0;
            font-family: 'Segoe UI', sans-serif;
            background: linear-gradient(to right, #f2f2f2, #dbe6f6);
        }

        h1 {
            text-align: center;
            padding: 20px;
            color: #333;
        }

        .product-list {
            display: flex;
            flex-wrap: wrap;
            justify-content: center;
            padding: 20px;
            gap: 20px;
        }

        .product-card {
            background: #fff;
            border-radius: 16px;
            box-shadow: 0 10px 25px rgba(0, 0, 0, 0.1);
            width: 280px;
            overflow: hidden;
            transition: transform 0.3s;
            cursor: pointer;
            text-decoration: none;
            color: inherit;
        }

        .product-card:hover {
            transform: translateY(-5px);
        }

        .product-card img {
            width: 100%;
            height: 180px;
            object-fit: cover;
        }

        .product-card .details {
            padding: 15px;
        }

        .product-card h3 {
            margin: 0 0 10px;
            font-size: 18px;
            color: #222;
        }

        .product-card p {
            margin: 0;
            font-size: 14px;
            color: #555;
        }

        .product-card {
            background: #ffffff;
            border-radius: 20px;
            box-shadow: 0 12px 28px rgba(0, 0, 0, 0.15);
            width: 300px;
            text-decoration: none;
            color: inherit;
            transition: transform 0.3s, box-shadow 0.3s;
            display: flex;
            flex-direction: column;
            overflow: hidden;
        }

        .product-card:hover {
            transform: translateY(-8px);
            box-shadow: 0 16px 32px rgba(0, 0, 0, 0.2);
        }

        .image-container {
            width: 100%;
            height: 220px;
            background-color: #f9f9f9;
            display: flex;
            align-items: center;
            justify-content: center;
        }

        .product-card img {
            width: 100%;
            height: 100%;
            object-fit: cover;
            padding: 10px;
        }

        .product-card .details {
            padding: 16px;
            text-align: center;
        }

        .product-card h3 {
            font-size: 20px;
            margin-bottom: 8px;
            color: #2c3e50;
        }

        .product-card .model {
            font-size: 14px;
            color: #777;
            margin-bottom: 10px;
        }

        .starting-price {
            font-weight: bold;
            font-size: 15px;
            color: #2c3e50;
        }

        .starting-price span {
            color: #e67e22;
            font-size: 16px;
        }

    </style>
</head>
<body>

<h1>Luxury Watch Auction</h1>

<div class="product-list" id="auctionGrid">




</div>

<script src="https://cdn.jsdelivr.net/npm/luxon@3/build/global/luxon.min.js"></script>
<script src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>
<script src="js/auctionsLoad.js"></script>

</body>
</html>
