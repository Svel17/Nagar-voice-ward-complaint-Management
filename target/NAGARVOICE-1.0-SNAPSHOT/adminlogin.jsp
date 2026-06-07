<!DOCTYPE html>

<html>
<head>
    <title>Counselor Login</title>

<style>

body{
    font-family: Arial, sans-serif;
    background-image: url("images/counselor.jpg");
    background-size: cover;
    background-position: center;
    background-repeat: no-repeat;
    margin: 0;
}

.login-box{
    width: 450px;
    margin: 120px auto;
    background: rgba(255,255,255,0.90);
    padding: 40px;
    border-radius: 15px;
    text-align: center;
}

h2{
    color: black;
    margin-bottom: 25px;
}

input[type=text],
input[type=password]{
    width: 90%;
    padding: 12px;
    margin: 10px 0;
    border: 1px solid gray;
    border-radius: 5px;
    box-sizing: border-box;
    font-size: 16px;
}

input[type=submit]{
    background: black;
    color: white;
    border: none;
    padding: 12px 30px;
    border-radius: 5px;
    cursor: pointer;
    font-size: 16px;
}

input[type=submit]:hover{
    background: #004c99;
}

</style>

</head>
<body>

<div class="login-box">


<h2>Counselor Login</h2>

<form action="AdminLoginServlet" method="post">

    <input type="text"
           name="username"
           placeholder="Enter Username"
           required>

    <br>

    <input type="password"
           name="password"
           placeholder="Enter Password"
           required>

    <br><br>

    <input type="submit" value="Login">

</form>

</div>

</body>
</html>
