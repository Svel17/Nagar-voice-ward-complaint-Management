<!DOCTYPE html>

<html>
<head>
    <title>Counselor Dashboard</title>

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
    width: 260px;
    height: 170px;
    margin: 20px;
    background: rgba(255,255,255,0.9);
    border-radius: 15px;
    padding: 20px;
    box-shadow: 2px 2px 10px gray;
}

.card h3{
    color: black;
}

.card p{
    color: #444;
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
    <h1>Counselor Dashboard</h1>
    <h3>Ward Complaint Management</h3>
</div>

<div class="container">

    
<div class="card">
    <h3>View Complaints</h3>
    <p>Monitor and update citizen complaints.</p>
    <a class="btn" href="ViewComplaintsServlet">Open</a>
</div>

<div class="card">
    <h3>Request Fund</h3>
    <p>Request funds from MLA for development work.</p>
    <a class="btn" href="RequestFund.jsp">Open</a>
</div>

    
<div class="card">
    <h3>Complaint Status</h3>
    <p>Update complaint status and priority.</p>
    <a class="btn" href="ViewComplaintsServlet">Open</a>
    <a class="btn" href="LogoutServlet">
    Logout
</a>
</div>


</div>

</body>
</html>
