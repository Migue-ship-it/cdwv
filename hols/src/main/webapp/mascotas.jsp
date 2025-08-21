<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<linkrel = "stylesheet" href="https://maxcdn.bootstrapcdn.com/bootstrap/5.3.7/css/bootstrap.min.css">
    <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.5.1/jquery.min.js"></script>
    <script src="https://maxcdn.bootstrapcdn.com/bootstrap/5.3.7/js/bootstrap.min.js"></script>
<title>Mascota</title>
</head>
<body>
<h1>Agregar mascota</h1>
    <form action="MascotaServlet" method="get">
<div class= "container">
<label for = "nombre">Nombre de la mascota</label>
        <input type = "text" name = "nombre" id="nombre" maxlength="50"><br><br/>

        <label for = "tipo">Tipo de mascota</label>
        <input type = "text" name = "tipo" id="tipo" maxlength="50" ><br><br/>

        <label for = "genero">Genero</label>
        <input type = "text" name = "genero" id="genero" maxlength="30" ><br><br/>

        <label for = "raza">Raza</label>
        <input type = "text" name = "raza" id="raza" maxlength="50" ><br><br/>

        <label for = "codigo">Codigo perteneciente</label>
        <input type = "number" name = "codigo" id="codigo" maxlength="10" ><br><br/>

        <input class = "button" type = "submit" value = "Enviar">
        <input class = "button" type = "reset" value = "Limpiar">
       </form>
</body>
</html>