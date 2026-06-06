<%@ page import="org.example.lab7.Beans.Mascota" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<jsp:useBean type="java.util.ArrayList<org.example.lab7.Beans.Mascota>" scope="request" id="lista"/>

<!DOCTYPE html>
<html>
<head>
  <jsp:include page="../includes/bootstrap_header.jsp"/>
  <title>Listar Trabajos</title>
</head>
<body>
<div class='container'>

  <h1 class='mb-3'>Lista de Mascotas</h1>

  <a class="btn btn-primary mb-3" href="<%=request.getContextPath()%>/MascotasServlet?action=formCrear">
    Nueva mascota
  </a>

  <table class="table">
    <tr>
      <th>ID</th>
      <th>Nombre</th>
      <th>Edad</th>
      <th>Peso</th>
      <th>Especie</th>
      <th>Veterinario</th>
      <th>Dueño</th>
      <th>Acción</th>
    </tr>

    <%
      for (Mascota mascota : lista) {
    %>

    <tr>
      <td><%=mascota.getMascotaId()%>
      </td>
      <td><%=mascota.getMascotaNombre()%>
      </td>
      <td><%=mascota.getMascotaEdad()%>
      </td>
      <td><%=mascota.getMascotaPeso()%>
      </td>
      <td><%=mascota.getEspecie()%>
      </td>
      <td><%=mascota.getVeterinario()%>
      </td>
      <td><%=mascota.getDueno()%>
      </td>
      <td>
        <a class="btn btn-danger">
          <i class="bi">Borrar</i>
        </a>
      </td>

    </tr>


    <%
      }
    %>
  </table>
</div>
<jsp:include page="../includes/bootstrap_footer.jsp"/>
</body>
</html>