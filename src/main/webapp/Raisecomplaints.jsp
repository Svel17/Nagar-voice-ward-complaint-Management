<!DOCTYPE html>

<html>
<head>
<title>Raise Complaint</title>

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
textarea,
select{
    width:100%;
    padding:10px;
    margin-top:5px;
    margin-bottom:15px;
    border:1px solid #ccc;
    border-radius:5px;
    box-sizing:border-box;
}

input[type=file]{
    margin-top:10px;
    margin-bottom:15px;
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
    <p>Raise a Civic Complaint</p>
</div>

<div class="form-box">

<h2>Complaint Registration</h2>

<form action="Raisecomplaintservlet"
      method="post"
      enctype="multipart/form-data">

<label>Ward Number</label>
<input type="number" name="ward_no" required>

<label>Description</label>
<textarea name="description"
          rows="5"
          required></textarea>

<label>Upload Image</label>
<input type="file" name="image" required>

<label>Category</label>

<select name="category">
    <option>Road Damage</option>
    <option>Water Leakage</option>
    <option>Garbage Issue</option>
    <option>Street Light Issue</option>
    <option>Drainage Problem</option>
    <option>Other</option>
</select>

<input type="submit"
       value="Submit Complaint">


</form>

</div>

</body>
</html>
