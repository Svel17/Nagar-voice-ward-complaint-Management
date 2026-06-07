<!DOCTYPE html>

<html>
<head>
<title>Request Fund</title>

<style>

body{
    font-family: Arial, sans-serif;
    background: linear-gradient(to right,#e3f2fd,#f5f5f5);
    margin:0;
}

.header{
    background:#003366;
    color:white;
    text-align:center;
    padding:20px;
}

.form-box{
    width:500px;
    margin:40px auto;
    background:white;
    padding:30px;
    border-radius:15px;
    box-shadow:0 0 15px rgba(0,0,0,0.2);
}

h2{
    text-align:center;
    color:#003366;
}

label{
    font-weight:bold;
}

input[type=number],
input[type=text]{
    width:100%;
    padding:10px;
    margin-top:5px;
    margin-bottom:15px;
    border:1px solid #ccc;
    border-radius:5px;
    box-sizing:border-box;
}

input[type=submit]{
    width:100%;
    background:#003366;
    color:white;
    padding:12px;
    border:none;
    border-radius:5px;
    font-size:16px;
    cursor:pointer;
}

input[type=submit]:hover{
    background:#0055aa;
}

</style>

</head>

<body>

<div class="header">
    <h1>NAGARVOICE</h1>
    <p>Fund Request Management</p>
</div>

<div class="form-box">

<h2>Request Fund</h2>

<form action="RequestFundServlet" method="post">

```
<label>Complaint ID</label>
<input type="number" name="complaintId" required>

<label>Ward Number</label>
<input type="number" name="wardNo" required>

<label>Amount Required (?)</label>
<input type="number" name="amount" required>

<label>Reason</label>
<input type="text" name="reason" required>

<input type="submit" value="Send Fund Request">
```

</form>

</div>

</body>
</html>
