package pe.edu.vallegrande.quality;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pe.edu.vallegrande.quality.model.User;
import pe.edu.vallegrande.quality.repository.UserRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class UserRepositoryTest {

    private UserRepository userRepository;

    @BeforeEach
    void setUp() {
        userRepository = new UserRepository();
    }

    // Prueba para guardar un usuario
    @Test
    void testSaveUser() {
        System.out.println("Ejecutando prueba: Guardar un usuario");
        // Crea un objeto de usuario para la prueba
        User user = new User("1", "John", "john@example.com", 30);
        // Llama al método del repositorio para guardar el usuario
        User savedUser = userRepository.save(user);
        // Verifica que el usuario se haya guardado correctamente
        assertEquals("John", savedUser.getName());
        System.out.println("Prueba ejecutada correctamente: Guardar un usuario");
    }

    // Prueba para obtener todos los usuarios
    @Test
    void testGetUsers() {
        System.out.println("Ejecutando prueba: Obtener todos los usuarios");
        // Guarda un usuario en el repositorio
        userRepository.save(new User("1", "John", "john@example.com", 30));
        // Llama al método del repositorio para obtener la lista de usuarios
        List<User> users = userRepository.getUsers();
        // Verifica que la lista contenga el usuario guardado
        assertEquals(1, users.size());
        assertEquals("John", users.get(0).getName());
        System.out.println("Prueba ejecutada correctamente: Obtener todos los usuarios");
    }

    // Prueba para encontrar un usuario por su ID
    @Test
    void testFindById() {
        System.out.println("Ejecutando prueba: Encontrar usuario por ID");
        // Guarda un usuario en el repositorio
        userRepository.save(new User("1", "John", "john@example.com", 30));
        // Llama al método del repositorio para encontrar el usuario por ID
        Optional<User> user = userRepository.findById("1");
        // Verifica que el usuario se haya encontrado correctamente
        assertTrue(user.isPresent());
        assertEquals("John", user.get().getName());
        System.out.println("Prueba ejecutada correctamente: Encontrar usuario por ID");
    }

    // Prueba para eliminar un usuario
    @Test
    void testDeleteUser() {
        System.out.println("Ejecutando prueba: Eliminar un usuario");
        // Guarda un usuario en el repositorio
        userRepository.save(new User("1", "John", "john@example.com", 30));
        // Llama al método del repositorio para eliminar el usuario
        boolean deleted = userRepository.delete("1");
        // Verifica que el usuario se haya eliminado correctamente
        assertTrue(deleted);
        assertTrue(userRepository.getUsers().isEmpty());
        System.out.println("Prueba ejecutada correctamente: Eliminar un usuario");
    }
}
