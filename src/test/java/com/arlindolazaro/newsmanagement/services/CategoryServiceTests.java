package com.arlindolazaro.newsmanagement.services;

import com.arlindolazaro.newsmanagement.domain.category.Category;
import com.arlindolazaro.newsmanagement.domain.category.CategoryDTO;
import com.arlindolazaro.newsmanagement.repositories.CategoryRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CategoryServiceTests {
    @Mock
    private CategoryRepository categoryRepository;

    private CategoryService categoryService;

    @BeforeEach
    void setUp() {
        categoryService = new CategoryService(categoryRepository);
    }

    @Test
    void createPersistsAndReturnsTheCategory() {
        CategoryDTO request = new CategoryDTO("Culture", "News about culture");
        when(categoryRepository.existsByName(request.name())).thenReturn(false);
        when(categoryRepository.save(any(Category.class))).thenAnswer(invocation -> invocation.getArgument(0));

        CategoryDTO result = categoryService.create(request);

        assertEquals(request, result);
        verify(categoryRepository).save(any(Category.class));
    }

    @Test
    void createRejectsDuplicateNames() {
        CategoryDTO request = new CategoryDTO("Culture", "News about culture");
        when(categoryRepository.existsByName(request.name())).thenReturn(true);

        assertThrows(RuntimeException.class, () -> categoryService.create(request));
        verify(categoryRepository, never()).save(any(Category.class));
    }

    @Test
    void getByIdRejectsMissingCategories() {
        when(categoryRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> categoryService.getById(1L));
    }
}
