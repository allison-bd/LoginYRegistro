<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form"%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Login y Registro</title>
</head>
<body>

    <h1>Registro</h1>
    <form:form action="/procesa/registro" method="post" modelAttribute="nuevoUsuario">

        <p>
            <form:label path="nombreUsuario">Nombre de usuario:</form:label>
            <form:input path="nombreUsuario"/>
            <form:errors path="nombreUsuario" style="color:red"/>
        </p>
        <p>
            <form:label path="correo">Correo:</form:label>
            <form:input path="correo"/>
            <form:errors path="correo" style="color:red"/>
        </p>
        <p>
            <form:label path="nombre">Nombre:</form:label>
            <form:input path="nombre"/>
            <form:errors path="nombre" style="color:red"/>
        </p>
        <p>
            <form:label path="apellido">Apellido:</form:label>
            <form:input path="apellido"/>
            <form:errors path="apellido" style="color:red"/>
        </p>
        <p>
            <form:label path="fechaDeNacimiento">Fecha de nacimiento:</form:label>
            <form:input type="date" path="fechaDeNacimiento"/>
            <form:errors path="fechaDeNacimiento" style="color:red"/>
        </p>
        <p>
            <form:label path="contrasena">Contraseña:</form:label>
            <form:password path="contrasena"/>
            <form:errors path="contrasena" style="color:red"/>
        </p>
        <p>
            <form:label path="confirmacionContrasena">Confirmar contraseña:</form:label>
            <form:password path="confirmacionContrasena"/>
            <form:errors path="confirmacionContrasena" style="color:red"/>
        </p>

        <input type="submit" value="Registrarse"/>
    </form:form>

    <hr>

    <h1>Login</h1>
    <form:form action="/procesa/login" method="post" modelAttribute="loginUsuario">

        <p>
            <form:label path="nombreUsuarioLogin">Nombre de usuario:</form:label>
            <form:input path="nombreUsuarioLogin"/>
            <form:errors path="nombreUsuarioLogin" style="color:red"/>
        </p>
        <p>
            <form:label path="contrasenaLogin">Contraseña:</form:label>
            <form:password path="contrasenaLogin"/>
            <form:errors path="contrasenaLogin" style="color:red"/>
        </p>

        <input type="submit" value="Iniciar sesión"/>
    </form:form>

</body>
</html>