<%--
  Created by IntelliJ IDEA.
  User: kawee
  Date: 5/26/2025
  Time: 11:55 AM
  To change this template use File | Settings | File Templates.
--%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%
  // Check if userId exists in session
  Object userId = request.getSession().getAttribute("userId");
  if (userId != null) {
    response.sendRedirect("home.jsp"); // Change to your appropriate redirect page
  }
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0"/>
    <title>Luxury Auction | Login & Register</title>
    <style>
        * {
            box-sizing: border-box;
            font-family: 'Segoe UI', sans-serif;
        }

        body {
            margin: 0;
            padding: 0;
            background: linear-gradient(135deg, #1e3c72, #2a5298);
            height: 100vh;
            display: flex;
            align-items: center;
            justify-content: center;
        }

        .container {
            background: #fff;
            width: 90%;
            max-width: 400px;
            border-radius: 16px;
            padding: 30px;
            box-shadow: 0 0 20px rgba(0, 0, 0, 0.2);
            position: relative;
            overflow: hidden;
        }

        .form-toggle {
            display: flex;
            justify-content: space-between;
            margin-bottom: 20px;
        }

        .form-toggle label {
            width: 50%;
            text-align: center;
            padding: 10px 0;
            background-color: #e0e0e0;
            cursor: pointer;
            transition: background 0.3s;
        }

        .form-toggle input {
            display: none;
        }

        .form-toggle input:checked + label {
            background-color: #2a5298;
            color: white;
            font-weight: bold;
        }

        .form {
            display: none;
            animation: fadeIn 0.5s ease;
        }

        #loginTab:checked ~ .forms #loginForm,
        #registerTab:checked ~ .forms #registerForm {
            display: block;
        }

        @keyframes fadeIn {
            from { opacity: 0; transform: translateY(20px); }
            to { opacity: 1; transform: translateY(0); }
        }

        .form input {
            width: 100%;
            padding: 12px;
            margin: 10px 0;
            border: 1px solid #ccc;
            border-radius: 8px;
        }

        .form button {
            width: 100%;
            padding: 12px;
            background-color: #2a5298;
            color: white;
            border: none;
            border-radius: 8px;
            font-size: 16px;
            cursor: pointer;
            transition: background 0.3s;
        }

        .form button:hover {
            background-color: #1e3c72;
        }

        .form p {
            text-align: center;
            margin-top: 10px;
            font-size: 14px;
        }
    </style>
</head>
<body>
<div class="container">
    <input type="radio" name="tab" id="loginTab" checked>
    <input type="radio" name="tab" id="registerTab">

    <div class="form-toggle">
        <label for="loginTab">Login</label>
        <label for="registerTab">Register</label>
    </div>

    <div class="forms">
        <form id="loginForm" class="form">
            <input type="email" placeholder="Email" required id="logInEmail">
            <input type="password" id="logInPassword" placeholder="Password" required>
            <button type="submit" id="loginAction">Login</button>
            <p>Forgot your password?</p>
        </form>

        <form id="registerForm" class="form">
            <input type="text" id="fullname" placeholder="Full Name" required>
            <input type="email" id="email" placeholder="Email" required>
            <input type="password" id="password" placeholder="Password" required>
            <button type="submit" id="register">Register</button>
            <p>Already have an account? Select Login above.</p>
        </form>
    </div>
</div>

<script src="https://ajax.googleapis.com/ajax/libs/jquery/3.7.1/jquery.min.js"></script>
<script src="js/userRegister.js"></script>
<script src="js/login.js"></script>
<script>


  // Form validation
  document.querySelector('form').addEventListener('submit', async function (e) {
    const password = document.getElementById('password').value;
    const confirmPassword = document.getElementById('confirmPassword').value;

    if (password !== confirmPassword) {
      e.preventDefault();
      alert('Passwords do not match!');
      document.getElementById('confirmPassword').focus();
    } else if (!document.getElementById('terms').checked) {
      e.preventDefault();
      alert('You must agree to the terms and conditions');
    }


  });
</script>
</body>
</html>
