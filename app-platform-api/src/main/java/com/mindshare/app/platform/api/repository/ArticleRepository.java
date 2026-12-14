package com.mindshare.app.platform.api.repository;

import com.mindshare.domain.board.entity.Article;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigInteger;
import java.util.Collection;
import java.util.List;

public interface ArticleRepository extends JpaRepository<Article, BigInteger>, ArticleCustomerRepository {
  Page<Article> findAllByParentIsNull(Pageable pageable);

  Long countAllByParentIsNull();

  Page<Article> findAllByParentIsNullAndCategory_Label(String label, Pageable pageable);

  Long countAllByParentIsNullAndCategory_Label(String label);

  // 원글별 직계 답글 수 (답글이 없는 원글은 결과에 없음)
  @Query("select a.parent.articleId as parentId, count(a) as childrenCount from Article a " +
      "where a.parent.articleId in :parentIds group by a.parent.articleId")
  List<ChildrenCount> countChildrenByParentIds(@Param("parentIds") Collection<BigInteger> parentIds);

  interface ChildrenCount {
    BigInteger getParentId();

    Long getChildrenCount();
  }
}
