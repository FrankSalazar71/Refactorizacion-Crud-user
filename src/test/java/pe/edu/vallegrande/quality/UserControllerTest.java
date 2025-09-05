package pe.edu.vallegrande.quality;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.http.ResponseEntity;
import pe.edu.vallegrande.quality.controller.UserController;
import pe.edu.vallegrande.quality.model.User;
import pe.edu.vallegrande.quality.service.UserService;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UserControllerTest {

    private UserService userService;
    private UserController userController;

    @BeforeEach
    void setUp() {
        userService = Mockito.mock(UserService.class);
        userController = new UserController(userService);
    }

    // Prueba para obtener todos los usuarios
    @Test
    void testGetAllUsers() {
        System.out.println("Ejecutando prueba: Obtener todos los usuarios");
        // Simula el comportamiento del servicio para devolver una lista de usuarios
        when(userService.getAll()).thenReturn(List.of(new User("1", "John", "john@example.com", 30)));
        // Llama al método del controlador y verifica la respuesta
        ResponseEntity<List<User>> response = userController.getAllUsers();
        assertEquals(1, response.getBody().size());
        assertEquals("John", response.getBody().get(0).getName());
        System.out.println("Prueba ejecutada correctamente: Obtener todos los usuarios");
    }

    // Prueba para crear un usuario
    @Test
    void testCreateUser() {
        System.out.println("Ejecutando prueba: Crear un usuario");
        // Crea un objeto de usuario para la prueba
        User user = new User(null, "Jane", "jane@example.com", 25);
        // Simula el comportamiento del servicio para guardar el usuario
        when(userService.create(any(User.class))).thenReturn(user);
        // Llama al método del controlador y verifica la respuesta
        ResponseEntity<User> response = userController.createUser(user);
        assertNotNull(response.getBody());
        assertEquals("Jane", response.getBody().getName());
        System.out.println("Prueba ejecutada correctamente: Crear un usuario");
    }

    // Prueba para obtener un usuario por su ID
    @Test
    void testGetUserById() {
        System.out.println("Ejecutando prueba: Obtener usuario por ID");
        // Simula el comportamiento del servicio para encontrar un usuario por ID
        User user = new User("1", "John", "john@example.com", 30);
        when(userService.find("1")).thenReturn(Optional.of(user));
        // Llama al método del controlador y verifica la respuesta
        ResponseEntity<User> response = userController.getUserById("1");
        assertNotNull(response.getBody());
        assertEquals("John", response.getBody().getName());
        System.out.println("Prueba ejecutada correctamente: Obtener usuario por ID");
    }

    // Prueba para eliminar un usuario
    @Test
    void testDeleteUser() {
        System.out.println("Ejecutando prueba: Eliminar un usuario");
        // Simula el comportamiento del servicio para eliminar un usuario
        when(userService.remove("1")).thenReturn(true);
        // Llama al método del controlador y verifica la respuesta
        ResponseEntity<Void> response = userController.deleteUser("1");
        assertEquals(204, response.getStatusCode().value());
        System.out.println("Prueba ejecutada correctamente: Eliminar un usuario");
    }
}
