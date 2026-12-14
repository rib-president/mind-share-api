package com.mindshare.app.platform.api.repository;

import com.mindshare.domain.board.entity.Article;
import com.mindshare.app.platform.api.dto.board.ArticleListRequestDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ArticleCustomerRepository {
  Page<Article> findManyWithCriteria(ArticleListRequestDto criteria, Pageable pageable);
}
