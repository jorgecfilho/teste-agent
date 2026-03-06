package com.example.demo.controller;

import com.example.demo.entity.Company;
import com.example.demo.repository.CompanyRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class CompanyControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private CompanyRepository companyRepository;

    @Autowired
    private ObjectMapper objectMapper;

    @BeforeEach
    void setUp() {
        companyRepository.deleteAll();
    }

    @Test
    @WithMockUser
    void testCreateCompany() throws Exception {
        Company company = new Company(null, "Test Company", "123 Test Street");

        mockMvc.perform(post("/api/companies")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(company)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.name").value("Test Company"))
                .andExpect(jsonPath("$.address").value("123 Test Street"));
    }

    @Test
    @WithMockUser
    void testGetAllCompanies() throws Exception {
        companyRepository.save(new Company(null, "Company A", "Address A"));
        companyRepository.save(new Company(null, "Company B", "Address B"));

        mockMvc.perform(get("/api/companies")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));
    }

    @Test
    @WithMockUser
    void testGetCompanyById() throws Exception {
        Company company = companyRepository.save(new Company(null, "Company A", "Address A"));

        mockMvc.perform(get("/api/companies/" + company.getId())
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Company A"))
                .andExpect(jsonPath("$.address").value("Address A"));
    }

    @Test
    @WithMockUser
    void testUpdateCompany() throws Exception {
        Company company = companyRepository.save(new Company(null, "Old Name", "Old Address"));
        Company updatedCompany = new Company(null, "New Name", "New Address");

        mockMvc.perform(put("/api/companies/" + company.getId())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(updatedCompany)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("New Name"))
                .andExpect(jsonPath("$.address").value("New Address"));
    }

    @Test
    @WithMockUser
    void testDeleteCompany() throws Exception {
        Company company = companyRepository.save(new Company(null, "Company A", "Address A"));

        mockMvc.perform(delete("/api/companies/" + company.getId())
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNoContent());
    }

    @Test
    void testUnauthorizedAccess() throws Exception {
        mockMvc.perform(get("/api/companies")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isUnauthorized());
    }
}