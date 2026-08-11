<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Registro de Personas</title>
</head>
<body>

    <h2>Registrar Persona</h2>
    
    <form action="PersonaServlet" method="POST">
        <label>Documento:</label><br>
        <input type="text" name="txtDocumento" required><br><br>
        
        <label>Nombre:</label><br>
        <input type="text" name="txtNombre" required><br><br>
        
        <button type="submit">Guardar</button>
    </form>

    <hr>

    <h2>Listado de Personas</h2>
    
    <table border="1" cellpadding="5">
        <thead>
            <tr>
                <th>Documento</th>
                <th>Nombre</th>
            </tr>
        </thead>
        <tbody>
            <c:forEach var="persona" items="${listaPersonas}">
                <tr>
                    <td>${persona.documento}</td>
                    <td>${persona.nombre}</td>
                </tr>
            </c:forEach>
        </tbody>
    </table>

</body>
</html>
