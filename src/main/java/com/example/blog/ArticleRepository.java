package com.example.blog;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

//import com.gfg.postgresql.model.geek_author;

@Repository
public interface ArticleRepository extends JpaRepository<Article, Long>{
    List<Article> findByTagEquals(String tag);
}
