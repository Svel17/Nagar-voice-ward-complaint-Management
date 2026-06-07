<!DOCTYPE html>

<html>
<head>
    <title>User Dashboard</title>

<style>

body{
    font-family: Arial, sans-serif;
    background-image: url("images/user.png");
    background-size: cover;
    background-position: center;
    background-repeat: no-repeat;
    margin: 0;
}

.header{
    background: black;
    color: white;
    text-align: center;
    padding: 20px;
}

.container{
    width: 80%;
    margin: 40px auto;
    text-align: center;
}

.card{
    display: inline-block;
    width: 250px;
    height: 150px;
    margin: 20px;
    background: rgba(255,255,255,0.9);
    border-radius: 15px;
    padding: 20px;
    box-shadow: 2px 2px 10px gray;
}

.card h3{
    color: black;
}

.btn{
    text-decoration: none;
    background: black;
    color: white;
    padding: 10px 20px;
    border-radius: 5px;
}

.btn:hover{
    background: #004c99;
}

</style>

</head>

<body>

<div class="header">
    <h1>Welcome to NAGARVOICE</h1>
    <h3>Your Voice, Our Responsibility</h3>
</div>

<div class="container">


<div class="card">
    <h3>Raise Complaint</h3>
    <a class="btn" href="Raisecomplaints.jsp">Open</a>
</div>

<div class="card">
    <h3>My Complaints</h3>
    <a class="btn" href="MyComplaintsServlet">Open</a>
</div>

<div class="card">
    <h3>Counselor Details</h3>
    <a class="btn" href="counselordetails.jsp">Open</a>
</div>

<div class="card">
    <h3>About NagarVoice</h3>
    <a class="btn" href="about.jsp">Open</a>
</div>

<div class="card">
    <h3>Contact Us</h3>
    <a class="btn" href="contact.jsp">Open</a>
    <a class="btn" href="LogoutServlet">
    Logout
</a>
</div>

</div>

</body>
</html>
