package com.arlindolazaro.newsmanagement.services;

import com.arlindolazaro.newsmanagement.domain.auth.User;
import com.arlindolazaro.newsmanagement.domain.category.Category;
import com.arlindolazaro.newsmanagement.domain.news.News;
import com.arlindolazaro.newsmanagement.domain.news.NewsRequestDTO;
import com.arlindolazaro.newsmanagement.domain.news.NewsResponseDTO;
import com.arlindolazaro.newsmanagement.repositories.CategoryRepository;
import com.arlindolazaro.newsmanagement.repositories.NewsRepository;
import com.arlindolazaro.newsmanagement.repositories.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class NewsServiceTests {
    @Mock
    private NewsRepository newsRepository;

    @Mock
    private CategoryRepository categoryRepository;

    @Mock
    private UserRepository userRepository;

    private NewsService newsService;

    @BeforeEach
    void setUp() {
        newsService = new NewsService(newsRepository, categoryRepository, userRepository);
    }

    @Test
    void createAssociatesAuthorAndCategoryAndReturnsResponse() {
        User author = new User();
        author.setId(2L);
        author.setUsername("reporter");
        author.setEmail("reporter@example.com");

        Category category = new Category();
        category.setId(3L);
        category.setName("Culture");
        category.setDescription("Culture news");

        NewsRequestDTO request = new NewsRequestDTO(
                "Title", "Subtitle", "Body", "https://example.com/image.jpg", 2L, "Culture");
        when(userRepository.findById(2L)).thenReturn(Optional.of(author));
        when(categoryRepository.findByName("Culture")).thenReturn(Optional.of(category));
        when(newsRepository.save(any(News.class))).thenAnswer(invocation -> {
            News saved = invocation.getArgument(0);
            saved.setId("news-1");
            return saved;
        });

        NewsResponseDTO result = newsService.create(request);

        assertEquals("news-1", result.id());
        assertEquals("Title", result.title());
        assertEquals("reporter", result.author().username());
        assertEquals("Culture", result.category().name());
        verify(newsRepository).save(any(News.class));
    }
}
