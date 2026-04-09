<!doctype html>
<html lang="en">
  <head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <title>Admission Form</title>
 
    <link
      rel="stylesheet"
      href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css"
    />
       <style>
        body{
            background-color: rgb(163, 176, 141);
        }
    </style>
    <script>
function confirmReset() {
  // Show a confirmation dialog
  let userResponse = confirm("Are you sure you want to reset the form? All data will be lost.");
  
  // If the user clicks "OK" (userResponse is true), the form will reset.
  // If the user clicks "Cancel" (userResponse is false), the reset is stopped.
  return userResponse;
}
</script>
  </head>
  <body>
	<div style="width:1000px; margin: 10px auto; padding:5px; background-color:lightblue;" >
		<p style="color:white;"> ${message}</p>
	</div>
    <div class="w-25 border border-info rounded mx-auto bg-info-subtle m-5"  >
      <form action="enrole" method="POST" id="studentForm" class="bg-info-subtle">
        <div class="row m-3">
            <h3 class="text-bg-primary">Admission Form</h3>
            <label class="col">Name:</label>
            <input class="col form form-control" type="text" name="sName">
        </div>
        <div class="row m-3">
          <label for="" class="col">Class: </label>
          <input class="col form form-control" type="text" name="sClass" />
        </div>
        <div class="row m-3">
          <label class="col" for="">Age:</label>
          <input class="col form form-control" type="number" name="age" />
        </div>
        <div class="row m-3">
          <label class="col" for="">Gender:</label>
          <input class="col " type="radio" name="gender" value="Male" />Male
          <input class="col " type="radio" name="gender" value="Female"/>Female
        </div>
        <div class="row m-3">
          <label class="col" for=""  aria-rowspan="5">Address:</label>
          <textarea class="col form form-control" id="" name="address"></textarea>
        </div>
        <div class="row m-3">
          <label class="col" for="">State:</label>
          <select class="col form form-control " name="state" id="">
            <option class="text-bg-info mb-2 " value="">--Select State--</option>
            <option class="text-bg-info mb-2 " value="Andaman Nicomar">Andaman Nicomar</option>
            <option class="text-bg-info mb-2 " value="Andhra Pradesh">Andhra Pradesh</option>
            <option  class="text-bg-info mb-2 " value="Bihar">Bihar</option>
            <option class="text-bg-info mb-2 " value="Jarkhand">Jarkhand</option>
            <option class="text-bg-info mb-2 " value="Maharastra">Maharastra</option>
            <option class="text-bg-info mb-2 " value="Telangana">Telangana</option>
            <option class="text-bg-info mb-2 " value="Sikkim">Sikkim</option>
          </select>
        </div>
        <div class="row m-3">
          <button  type="submit" class="btn btn-outline-primary mb-2">Submmit</button>
          <button  type="reset" class="btn btn-outline-secondary" onclick="return confirmReset()">Clear</button>
        </div>
      </form>
    </div>
  </body>
</html>
