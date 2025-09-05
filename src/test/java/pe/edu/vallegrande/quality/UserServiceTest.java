package pe.edu.vallegrande.quality;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import pe.edu.vallegrande.quality.model.User;
import pe.edu.vallegrande.quality.repository.UserRepository;
import pe.edu.vallegrande.quality.service.UserService;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UserServiceTest {

    private UserRepository userRepository;
    private UserService userService;

    @BeforeEach
    void setUp() {
        userRepository = Mockito.mock(UserRepository.class);
        userService = new UserService(userRepository);
    }

    // Prueba para obtener todos los usuarios
    @Test
    void testGetAll() {
        System.out.println("Ejecutando prueba: Obtener todos los usuarios");
        // Simula el comportamiento del repositorio para devolver una lista de usuarios
        when(userRepository.getUsers()).thenReturn(List.of(new User("1", "John", "john@example.com", 30)));
        // Llama al método del servicio y verifica la respuesta
        List<User> users = userService.getAll();
        assertEquals(1, users.size());
        assertEquals("John", users.get(0).getName());
        System.out.println("Prueba ejecutada correctamente: Obtener todos los usuarios");
    }

    // Prueba para crear un usuario
    @Test
    void testCreate() {
        System.out.println("Ejecutando prueba: Crear un usuario");
        // Crea un objeto de usuario para la prueba
        User user = new User(null, "Jane", "jane@example.com", 25);
        // Simula el comportamiento del repositorio para guardar el usuario
        when(userRepository.save(any(User.class))).thenReturn(user);
        // Llama al método del servicio y verifica la respuesta
        User createdUser = userService.create(user);
        assertNotNull(createdUser);
        assertEquals("Jane", createdUser.getName());
        System.out.println("Prueba ejecutada correctamente: Crear un usuario");
    }

    // Prueba para encontrar un usuario por su ID
    @Test
    void testFind() {
        System.out.println("Ejecutando prueba: Encontrar usuario por ID");
        // Simula el comportamiento del repositorio para encontrar un usuario por ID
        User user = new User("1", "John", "john@example.com", 30);
        when(userRepository.findById("1")).thenReturn(Optional.of(user));
        // Llama al método del servicio y verifica la respuesta
        Optional<User> foundUser = userService.find("1");
        assertTrue(foundUser.isPresent());
        assertEquals("John", foundUser.get().getName());
        System.out.println("Prueba ejecutada correctamente: Encontrar usuario por ID");
    }

    // Prueba para eliminar un usuario
    @Test
    void testRemove() {
        System.out.println("Ejecutando prueba: Eliminar un usuario");
        // Simula el comportamiento del repositorio para eliminar un usuario
        when(userRepository.delete("1")).thenReturn(true);
        // Llama al método del servicio y verifica la respuesta
        boolean result = userService.remove("1");
        assertTrue(result);
        System.out.println("Prueba ejecutada correctamente: Eliminar un usuario");
    }
}
