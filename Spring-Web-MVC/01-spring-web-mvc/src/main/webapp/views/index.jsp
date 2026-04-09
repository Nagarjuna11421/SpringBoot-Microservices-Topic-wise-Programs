
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>spring-web-mvc</title>
<style>
	body{
		background-color:#fff4f2; 
	}
	div{
		
		width:60%;
		background-color:gray;
		border: 2px wavy aqua;
		margin: 100px auto;
		padding: 20px;
		//outline: blue 15px groove;
		outline-offset: 10px;
	}
	h1{
		color: white;
	}
	h1:hover{
		color: yellow;	
	}
	h1::first-letter{
		font-size: 60px;
	//	color:yellow;
	}
	
		h2{
			color: white;
		}
	
	#dt{
		font-size:40px;
		font-family: verdana;
		color : red;
		
	}
	#dt:hover{
			font-size:45px;
			font-family: verdana;
			color : wight;
			
		}
	
	span{
		color: red;
		font-size:xxx-large
	}
	span:hover{
			color: green;
			font-size:xxxx-large
		}
	
	span::marker{
	//	color:yellow;
	}
</style>
</head>
<body>
	<div>
	<h1>${greet_message}</h1>
    <h1>${message}</h1>
	<h1>${msg}<h1>
	<h2>${mes}</h2>
	
	</div>
</body>
</html>