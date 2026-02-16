package com.sammy.bookbackend.controllers;

import com.sammy.bookbackend.entities.AuthorEntity;
import com.sammy.bookbackend.services.AuthorService;
import com.sammy.bookbackend.util.TestDataUtil;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;
import tools.jackson.databind.ObjectMapper;

@SpringBootTest
@ExtendWith(SpringExtension.class)
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@AutoConfigureMockMvc
public class AuthorControllerIntegrationTests {

    private MockMvc mockMvc;

    private ObjectMapper objectMapper;

    private AuthorService authorService;

    @Autowired
    public AuthorControllerIntegrationTests(MockMvc mockMvc, AuthorService authorService) {
        this.mockMvc = mockMvc;
        this.objectMapper = new ObjectMapper();
        this.authorService = authorService;
    }

    @Test
    public void testThatCreateAuthorSuccessfullyReturnsHttp201Created() throws Exception {
        AuthorEntity authorA = TestDataUtil.createTestAuthorA();
        String authorAJson = objectMapper.writeValueAsString(authorA);
        mockMvc.perform(
                MockMvcRequestBuilders
                        .post("/authors")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(authorAJson)
        ).andExpect(
                MockMvcResultMatchers.status().isCreated()
        );
    }

    @Test
    public void testThatCreateAuthorSuccessfullyReturnsSavedAuthor() throws Exception {
        AuthorEntity authorA = TestDataUtil.createTestAuthorA();
        String authorAJson = objectMapper.writeValueAsString(authorA);
        mockMvc.perform(
                MockMvcRequestBuilders
                        .post("/authors")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(authorAJson)
        ).andExpect(
                MockMvcResultMatchers.jsonPath("$.id").isNumber()
        ).andExpect(
                MockMvcResultMatchers.jsonPath("$.name").value(authorA.getName())
        ).andExpect(
                MockMvcResultMatchers.jsonPath("$.age").value(authorA.getAge())
        );
    }

    @Test
    public void testThatListAuthorsReturnsHttpStatus200OK() throws Exception{
        mockMvc.perform(
                MockMvcRequestBuilders
                        .get("/authors")
                        .contentType(MediaType.APPLICATION_JSON)
        ).andExpect(
                MockMvcResultMatchers.status().isOk()
        );
    }

    @Test
    public void testThatListAuthorsReturnsListOfAuthors() throws Exception{
        AuthorEntity authorA = TestDataUtil.createTestAuthorA();
        authorService.saveAuthor(authorA);
        mockMvc.perform(
                MockMvcRequestBuilders
                        .get("/authors")
                        .contentType(MediaType.APPLICATION_JSON)
        ).andExpect(
                MockMvcResultMatchers.jsonPath("$[0].id").isNumber()
        ).andExpect(
                MockMvcResultMatchers.jsonPath("$[0].name").value(authorA.getName())
        ).andExpect(
                MockMvcResultMatchers.jsonPath("$[0].age").value(authorA.getAge())
        );
    }

    @Test
    public void testThatFindAuthorByIdReturnsHttpStatus200OKIfExists() throws Exception{
        AuthorEntity authorA = TestDataUtil.createTestAuthorA();
        authorService.saveAuthor(authorA);
        mockMvc.perform(
                MockMvcRequestBuilders
                        .get("/authors/1")
                        .contentType(MediaType.APPLICATION_JSON)
        ).andExpect(
                MockMvcResultMatchers.status().isOk()
        );
    }

    @Test
    public void testThatFindAuthorByIdReturnsHttpStatus404NotFoundIfDoesntExist() throws Exception{
        mockMvc.perform(
                MockMvcRequestBuilders
                        .get("/authors/1")
                        .contentType(MediaType.APPLICATION_JSON)
        ).andExpect(
                MockMvcResultMatchers.status().isNotFound()
        );
    }

    @Test
    public void testThatFindAuthorByIdReturnsAuthorIfExists() throws Exception{
        AuthorEntity authorA = TestDataUtil.createTestAuthorA();
        authorService.saveAuthor(authorA);
        mockMvc.perform(
                MockMvcRequestBuilders
                        .get("/authors/1")
                        .contentType(MediaType.APPLICATION_JSON)
        ).andExpect(
                MockMvcResultMatchers.jsonPath("$.id").isNumber()
        ).andExpect(
                MockMvcResultMatchers.jsonPath("$.name").value(authorA.getName())
        ).andExpect(
                MockMvcResultMatchers.jsonPath("$.age").value(authorA.getAge())
        );
    }

    @Test
    public void testThatUpdateAuthorReturnsHttpStatus200OKIfExists() throws Exception{
        AuthorEntity authorA = TestDataUtil.createTestAuthorA();
        String authorAJson = objectMapper.writeValueAsString(authorA);
        AuthorEntity savedAuthor = authorService.saveAuthor(authorA);
        mockMvc.perform(
                MockMvcRequestBuilders
                        .put("/authors/" + savedAuthor.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(authorAJson)
        ).andExpect(
                MockMvcResultMatchers.status().isOk()
        );
    }

    @Test
    public void testThatUpdateAuthorReturnsHttpStatus404NotFoundIfDoesntExist() throws Exception{
        AuthorEntity authorB = TestDataUtil.createTestAuthorB();
        String authorBJson = objectMapper.writeValueAsString(authorB);
        mockMvc.perform(
                MockMvcRequestBuilders
                        .put("/authors/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(authorBJson)
        ).andExpect(
                MockMvcResultMatchers.status().isNotFound()
        );
    }

    @Test
    public void testThatUpdateAuthorReturnsUpdatedAuthor() throws Exception{
        AuthorEntity authorA = TestDataUtil.createTestAuthorA();
        AuthorEntity savedAuthor = authorService.saveAuthor(authorA);
        AuthorEntity authorB = TestDataUtil.createTestAuthorB();
        String authorBJson = objectMapper.writeValueAsString(authorB);
        mockMvc.perform(
                MockMvcRequestBuilders
                        .put("/authors/" + savedAuthor.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(authorBJson)
        ).andExpect(
                MockMvcResultMatchers.jsonPath("$.id").value(savedAuthor.getId())
        ).andExpect(
                MockMvcResultMatchers.jsonPath("$.name").value(authorB.getName())
        ).andExpect(
                MockMvcResultMatchers.jsonPath("$.age").value(authorB.getAge())
        );
    }

    @Test
    public void testThatPartialUpdateAuthorReturnsHttpStatus200OKIfExists() throws Exception{
        AuthorEntity authorA = TestDataUtil.createTestAuthorA();
        AuthorEntity savedAuthor = authorService.saveAuthor(authorA);
        AuthorEntity authorB = TestDataUtil.createTestAuthorB();
        String authorBJson = objectMapper.writeValueAsString(authorB);
        mockMvc.perform(
                MockMvcRequestBuilders
                        .patch("/authors/" + savedAuthor.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(authorBJson)
        ).andExpect(
                MockMvcResultMatchers.status().isOk()
        );
    }

    @Test
    public void testThatParitalUpdateAuthorReturnsHttpStatus404NotFoundIfDoesntExist() throws Exception{
        AuthorEntity authorB = TestDataUtil.createTestAuthorB();
        String authorBJson = objectMapper.writeValueAsString(authorB);
        mockMvc.perform(
                MockMvcRequestBuilders
                        .put("/authors/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(authorBJson)
        ).andExpect(
                MockMvcResultMatchers.status().isNotFound()
        );
    }

    @Test
    public void testThatPartialUpdateAuthorReturnsUpdatedAuthor() throws Exception{
        AuthorEntity authorA = TestDataUtil.createTestAuthorA();
        AuthorEntity savedAuthor = authorService.saveAuthor(authorA);
        AuthorEntity authorB = TestDataUtil.createTestAuthorB();
        String authorBJson = objectMapper.writeValueAsString(authorB);
        mockMvc.perform(
                MockMvcRequestBuilders
                        .patch("/authors/" + savedAuthor.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(authorBJson)
        ).andExpect(
                MockMvcResultMatchers.jsonPath("$.id").value(savedAuthor.getId())
        ).andExpect(
                MockMvcResultMatchers.jsonPath("$.name").value(authorB.getName())
        ).andExpect(
                MockMvcResultMatchers.jsonPath("$.age").value(authorB.getAge())
        );
    }

    @Test
    public void testThatDeleteAuthorReturnsHttpStatus404NotFoundIfDoesntExist() throws Exception{
        mockMvc.perform(
                MockMvcRequestBuilders
                        .delete("/authors/1")
                        .contentType(MediaType.APPLICATION_JSON)
        ).andExpect(
                MockMvcResultMatchers.status().isNotFound()
        );
    }

    @Test
    public void testThatDeleteAuthorReturnsHttpStatus204NoContent() throws Exception{
        AuthorEntity authorA = TestDataUtil.createTestAuthorA();
        AuthorEntity savedAuthor = authorService.saveAuthor(authorA);
        mockMvc.perform(
                MockMvcRequestBuilders
                        .delete("/authors/"+savedAuthor.getId())
                        .contentType(MediaType.APPLICATION_JSON)
        ).andExpect(
                MockMvcResultMatchers.status().isNoContent()
        );
    }
}
