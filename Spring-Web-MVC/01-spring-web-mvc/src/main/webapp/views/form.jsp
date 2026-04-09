<!doctype html>
<html lang="en">
  <head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <title>Register Form</title>
    <style>
        .form{
            width: 100%;
        }
       
    </style>
    <link
      href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css"
      rel="stylesheet"
      integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB"
      crossorigin="anonymous"
    />
    
  </head>
  <body style="background-color: rgb(240, 235, 225);">
	<h1 style="color: blue; font-size:xx-large; font-family:Tahoma; text-align=center; margin:20px auto;">${form}</h1>
    <div style="width:25%; border:solid 2px rgb(109, 230, 117); margin: 50px auto; padding: 20px; background-color: rgb(231, 231, 223); border-radius: 10px;">
      <h3 class="text-primary">Register Form</h3>
      <form action="user" method="POST">
        <label for="">Name:</label>
        <input class="form form-control mb-3" type="text" placeholder="Enter Name"  name="name"/>
        <label for="">Age:</label>
        <input class="form form-control mb-3" type="number" placeholder="Enter Age"  name="age"/>
        <!--<label for="">Email-ID:</label>
        <input class="form form-control mb-3" type="email" placeholder="Enter mail id" name="email"/>-->
        <label for="" class="">Gender:</label>
        <input type="radio" name="gender" value="Male" class="" />
        <label for="">Male</label>
        <input type="radio" name="gender" value="Female" class=""/>
        <label for="" class="mb-3">Female</label>
        <br>
        <input class="btn btn-primary" type="submit" value="Submit" />
        <input class="btn btn-secondary" type="reset" value="Clear" />
      </form>
    </div>
  </body>
</html>