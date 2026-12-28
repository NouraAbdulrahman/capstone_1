package com.example.webapplicationdevelopment.Service;

import com.example.webapplicationdevelopment.Model.Category;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class CategoryService {


        private final ArrayList<Category> categories = new ArrayList<>();

        // Return all categories
        public ArrayList<Category> getCategories() {
            return categories;
        }

        // Add a category if its ID is unique
        public boolean addCategory(Category category) {

            for (Category c : categories) {
                if (c.getId().equals(category.getId())) {
                    return false;
                }
            }

            categories.add(category);
            return true;
        }

        // Update category name using its ID
        public boolean updateCategory(String id, Category category) {

            for (Category c : categories) {
                if (c.getId().equals(id)) {
                    c.setName(category.getName());
                    return true;
                }
            }

            return false;
        }

        // Delete category by ID
        public boolean deleteCategory(String id) {

            for (Category c : categories) {
                if (c.getId().equals(id)) {
                    categories.remove(c);
                    return true;
                }
            }

            return false;
        }
    }