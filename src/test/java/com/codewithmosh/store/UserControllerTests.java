package com.codewithmosh.store;

import com.codewithmosh.store.controllers.UserController;
import com.codewithmosh.store.entities.User;
import com.codewithmosh.store.mappers.UserMapper;
import org.mapstruct.factory.Mappers;
import com.codewithmosh.store.repositories.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.withSettings;
import static org.mockito.MockMakers.PROXY;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class UserControllerTests {
    private final UserRepository repository = mock(UserRepository.class, withSettings().mockMaker(PROXY));
    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
    private final MockMvc mvc = MockMvcBuilders.standaloneSetup(
            new UserController(repository, Mappers.getMapper(UserMapper.class), passwordEncoder)
    ).build();

    @Test
    void getsUserByIdUnderUsersPath() throws Exception {
        User user = new User();
        user.setId(1L);
        user.setName("Test User");
        when(repository.findById(1L)).thenReturn(Optional.of(user));

        mvc.perform(get("/users/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").doesNotHaveJsonPath())
                .andExpect(jsonPath("$.name").value("Test User"));
    }

    @Test
    void listsUsersUnderUsersPath() throws Exception {
        User user = new User();
        user.setId(1L);
        user.setEmail("user1@domain.com");
        when(repository.findAll()).thenReturn(List.of(user));

        mvc.perform(get("/users"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].email").value("user1@domain.com"))
                .andExpect(jsonPath("$[0].id").doesNotHaveJsonPath());
    }
}
