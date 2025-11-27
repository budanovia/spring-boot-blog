package com.example.blog;

import java.util.List;

import org.springframework.web.bind.annotation.*;

@RestController
class ArticleController {

    private final ArticleRepository repository;

    ArticleController(ArticleRepository repository) {
        this.repository = repository;
    }

    public List<Article> findByTagEquals(String tag) {
        return repository.findByTagEquals(tag);
    }


    @GetMapping("/articles")
    List<Article> all(@RequestParam(required = false) String tag) {
        //return repository.findAll();
        if(tag != null) {
            return repository.findByTagEquals(tag);
        }
        else {
            return repository.findAll();
        }
    }

    @GetMapping("/articles/{id}")
    Article one(@PathVariable Long id) throws ArticleNotFoundException {

        return repository.findById(id)
                .orElseThrow(() -> new ArticleNotFoundException(id));
    }

    @PostMapping("/articles")
    Article newArticle(@RequestBody Article newArticle) {
        return repository.save(newArticle);
    }

    @PutMapping("/articles/{id}")
    Article replaceArticle(@RequestBody Article newArticle, @PathVariable Long id) {

        return repository.findById(id)
                .map(article -> {
                    article.setTitle(newArticle.getTitle());
                    article.setContent(newArticle.getContent());
                    return repository.save(article);
                })
                .orElseGet(() -> {
                    return repository.save(newArticle);
                });
    }

    @DeleteMapping("/articles/{id}")
    void deleteArticle(@PathVariable Long id) {
        repository.deleteById(id);
    }
}