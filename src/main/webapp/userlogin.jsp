<!DOCTYPE html>

<html>
<head>
    <title>User Login</title>


<style>

body{
    font-family: Arial, sans-serif; 
    background-image: url("images/userhome.jpg");
    background-size: cover;
    background-position: center;
    background-repeat: no-repeat;
    margin: 0;
}

.login-box{
    width: 400px;
    margin: 120px auto;
    background: rgba(255,255,255,0.9);
    padding: 30px;
    border-radius: 10px;
    text-align: center;
}

h2{
    color: black;
}

input[type=email],
input[type=password]{
    width: 90%;
    padding: 10px;
    margin: 10px 0;
    border: 1px solid gray;
    border-radius: 5px;
}

input[type=submit]{
    background: black;
    color: white;
    border: none;
    padding: 12px 25px;
    border-radius: 5px;
    cursor: pointer;
    font-size: 16px;
}

input[type=submit]:hover{
    background: green;
}

</style>


</head>
<body>

<div class="login-box">


<h2>User Login</h2>

<form action="UserLoginServlet" method="post">

    <input type="email"
           name="email"
           placeholder="Enter Email"
           color="black";
           required>

    <br>

    <input type="password"
           name="password"
           placeholder="Enter Password"
           color="black";
           required>

    <br><br>

    <input type="submit" value="Login">

</form>

</div>

</body>
</html>
