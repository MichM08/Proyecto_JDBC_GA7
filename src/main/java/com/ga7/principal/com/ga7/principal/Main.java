package com.ga7.principal;

import com.ga7.dao.UsuarioDAO;
import com.ga7.modelo.Usuario;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        UsuarioDAO usuarioDAO = new UsuarioDAO();

        System.out.println(">>> INICIANDO PRUEBAS CRUD PARA EVIDENCIA GA7-220501096 <<<");

        // 1. PRUEBA DE INSERCIÓN
        System.out.println("\n1. Probando Inserción...");
        Usuario nuevoUsuario = new Usuario(0, "Michell Aprendiz", "michell@correo.com");
        usuarioDAO.insertar(nuevoUsuario);

        // 2. PRUEBA DE CONSULTA (LISTAR)
        System.out.println("\n2. Lista de usuarios en la base de datos:");
        List<Usuario> lista = usuarioDAO.listar();
        for (Usuario u : lista) {
            System.out.println("ID: " + u.getId() + " | Nombre: " + u.getNombre() + " | Correo: " + u.getCorreo());
        }

        if (!lista.isEmpty()) {
            Usuario usuarioAEditar = lista.get(lista.size() - 1); // Tomamos el último creado

            // 3. PRUEBA DE ACTUALIZACIÓN
            System.out.println("\n3. Probando Actualización del ID: " + usuarioAEditar.getId());
            usuarioAEditar.setNombre("Michell Actualizada");
            usuarioDAO.actualizar(usuarioAEditar);

            // 4. PRUEBA DE ELIMINACIÓN
            System.out.println("\n4. Probando Eliminación del ID: " + usuarioAEditar.getId());
            usuarioDAO.eliminar(usuarioAEditar.getId());
        }

        System.out.println("\n>>> PRUEBAS FINALIZADAS EXITOSAMENTE <<<");
    }
}