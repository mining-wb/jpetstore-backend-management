package org.csu.jpetstore.persistence;

import org.csu.jpetstore.domain.Category;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CategoryMapper {
    //用caegoryId查詢
    List<Category> getCategoryList();
    //取得category
    Category getCategory(String categoryId);

    Category findCategoryList(String categoryId);
}