package org.example.lab7.Daos;

import org.example.lab7.Beans.Dueno;
import org.example.lab7.Beans.Especie;
import org.example.lab7.Beans.Mascota;
import org.example.lab7.Beans.Veterinario;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

public class MascotaDao extends DaoBase{

    public ArrayList<Mascota> listarMascotas() {

        ArrayList<Mascota> listaMascotas = new ArrayList<>();

        String sql="select m.idmascota, " +
                   "m.nombre, " +
                   "m.edad, " +
                   "m.peso, " +
                   "e.nombre, " +
                   "v.nombre, " +
                   "d.nombre " +
                   "from mascota m " +
                   "left join especie e on e.idespecie=m.especie_id " +
                   "left join veterinario v on v.idveterinario = m.veterinario_id " +
                   "left join dueno d on d.iddueno=m.dueno_id";

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {

                Mascota mascotaActual=new Mascota();

                mascotaActual.setMascotaId(rs.getInt(1));
                mascotaActual.setMascotaNombre(rs.getString(2));
                mascotaActual.setMascotaEdad(rs.getInt(3));
                mascotaActual.setMascotaPeso(rs.getFloat(4));

                Especie especieActual=new Especie();
                especieActual.setEspecieNombre(rs.getString(5));

                Veterinario veterinarioActual=new Veterinario();
                veterinarioActual.setVetNombre(rs.getString(6));

                Dueno duenoActual=new Dueno();
                duenoActual.setDuenoNombre(rs.getString(7));

                mascotaActual.setEspecie(especieActual);
                mascotaActual.setVeterinario(veterinarioActual);
                mascotaActual.setDueno(duenoActual);


                listaMascotas.add(mascotaActual);
            }


        } catch (SQLException ex) {
            ex.printStackTrace();
        }

        return listaMascotas;

    }


    @Override
    public void crear(){

    }

    @Override
    public void borrar(){

    }

}
