package com.example.demo.service;

import com.example.demo.entity.Company;
import com.example.demo.repository.CompanyRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CompanyServiceTest {

    @Mock
    private CompanyRepository companyRepository;

    @InjectMocks
    private CompanyService companyService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testCreateCompany() {
        Company company = new Company();
        company.setName("Test Company");

        when(companyRepository.save(company)).thenReturn(company);

        Company createdCompany = companyService.createCompany(company);

        assertNotNull(createdCompany);
        assertEquals("Test Company", createdCompany.getName());
        verify(companyRepository, times(1)).save(company);
    }

    @Test
    void testGetCompanyById() {
        Company company = new Company();
        company.setId(1L);
        company.setName("Test Company");

        when(companyRepository.findById(1L)).thenReturn(Optional.of(company));

        Company foundCompany = companyService.getCompanyById(1L);

        assertNotNull(foundCompany);
        assertEquals(1L, foundCompany.getId());
        assertEquals("Test Company", foundCompany.getName());
        verify(companyRepository, times(1)).findById(1L);
    }

    @Test
    void testUpdateCompany() {
        Company existingCompany = new Company();
        existingCompany.setId(1L);
        existingCompany.setName("Old Name");

        Company updatedCompany = new Company();
        updatedCompany.setId(1L);
        updatedCompany.setName("New Name");

        when(companyRepository.findById(1L)).thenReturn(Optional.of(existingCompany));
        when(companyRepository.save(existingCompany)).thenReturn(updatedCompany);

        Company result = companyService.updateCompany(1L, updatedCompany);

        assertNotNull(result);
        assertEquals("New Name", result.getName());
        verify(companyRepository, times(1)).findById(1L);
        verify(companyRepository, times(1)).save(existingCompany);
    }

    @Test
    void testDeleteCompany() {
        Company company = new Company();
        company.setId(1L);

        when(companyRepository.findById(1L)).thenReturn(Optional.of(company));

        companyService.deleteCompany(1L);

        verify(companyRepository, times(1)).findById(1L);
        verify(companyRepository, times(1)).delete(company);
    }

    @Test
    void testGetCompanyById_NotFound() {
        when(companyRepository.findById(1L)).thenReturn(Optional.empty());

        Exception exception = assertThrows(RuntimeException.class, () -> {
            companyService.getCompanyById(1L);
        });

        assertEquals("Company not found", exception.getMessage());
        verify(companyRepository, times(1)).findById(1L);
    }
}