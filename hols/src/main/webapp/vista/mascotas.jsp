<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8" name="viewport" content="width=device-width, initial-scale=1.0">
<linkrel = "stylesheet" href="https://maxcdn.bootstrapcdn.com/bootstrap/5.3.7/css/bootstrap.min.css">
    <script src="https://ajax.googleapis.com/ajax/libs/jquery/3.5.1/jquery.min.js"></script>
    <script src="https://maxcdn.bootstrapcdn.com/bootstrap/5.3.7/js/bootstrap.min.js"></script>
<title>Mascota</title>
</head>
<body>
<h1>Agregar mascota</h1>
    <form action="MascotaServlet" method="post">
<div class= "container">
<label for = "nombre">Nombre de la mascota</label>
        <input type ="text"name ="nombre" id="nombre" placeholder = "nombre asignado a la mascota" maxlength="50" ><br><br/>

        <label for = "tipo">Tipo de mascota</label>
        <input type = "text" name = "tipo" id="tipo" placeholder = "clase de mascota (especie, ej: perro, gato...)" maxlength="50"><br><br/>
        
        <label for = "genero">Genero</label>
        <input type = "text" name = "genero" id="genero" placeholder = "masculino/femenino..." maxlength="30"><br><br/>

        <label for = "raza">Raza</label>
        <input type = "text" name = "raza" id="raza" placeholder = "raza perteneciente segun el tipo de mascota" maxlength="50"><br><br/>        
        <label for = "codigo">Codigo perteneciente</label>
        <input type = "number" name = "codigo" id="codigo" placeholder = "solo numeros"maxlength="10"><br><br/></div>       
         
        <input class = "button" type = "submit" name = "action" value = "Enviar">
        
        <input class = "button" href="lecturaMascota.jsp" value = "Registrar">
        <input class = "button" href="actualizarMascota.jsp" value = "Actualizar">
        <input class = "button" href="borrarMascota.jsp" value = "Borrar">
        <button type = "reset">Limpiar</button>
       </form>
</body>
</html>