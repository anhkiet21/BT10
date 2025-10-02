package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.config.FileUploadUtil;
import com.example.demo.entity.Category;
import com.example.demo.entity.Product;
import com.example.demo.entity.User;
import com.example.demo.entity.UserRole;
import com.example.demo.service.CategoryService;
import com.example.demo.service.ProductService;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private ProductService productService;

    @Autowired
    private FileUploadUtil fileUploadUtil;

    // Trang chủ admin
    @GetMapping("/home")
    public String adminHome(HttpSession session, Model model) {
        User loggedUser = (User) session.getAttribute("loggedUser");
        if (loggedUser == null || loggedUser.getRole() != UserRole.ADMIN) {
            return "redirect:/user/login";
        }
        model.addAttribute("user", loggedUser);
        return "admin/admin_home";
    }

    // ================= Category =================
    // Danh sách category
    @GetMapping("/categories")
    public String listCategories(Model model) {
        model.addAttribute("categories", categoryService.getAllCategories());
        return "admin/admin_categories";
    }

    // Form thêm category
    @GetMapping("/categories/add")
    public String showAddCategoryForm(Model model) {
        model.addAttribute("category", new Category());
        return "admin/category_form";
    }

    // Lưu category (thêm hoặc sửa)
    @PostMapping("/categories/save")
    public String saveCategory(@ModelAttribute Category category,
            @RequestParam("iconFile") MultipartFile iconFile,
            HttpSession session) {
        try {
            if (!iconFile.isEmpty()) {
                String filePath = fileUploadUtil.saveFile(iconFile);
                category.setIcon(filePath);
            }

            User loggedUser = (User) session.getAttribute("loggedUser");
            category.setUser(loggedUser); // set user trước khi save

            categoryService.saveCategory(category);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "redirect:/admin/categories";
    }

    // Form chỉnh sửa category
    @GetMapping("/categories/edit/{id}")
    public String showEditCategoryForm(@PathVariable("id") Long id, Model model) {
        Category category = categoryService.getCategoryById(id);
        model.addAttribute("category", category);
        return "admin/category_form";
    }
    // Xem sản phẩm theo category

    @GetMapping("/categories/{id}/products")
    public String listProductsByCategory(@PathVariable("id") Long categoryId, Model model) {
        model.addAttribute("products", productService.getProductsByCategoryId(categoryId));
        model.addAttribute("category", categoryService.getCategoryById(categoryId));
        return "admin/admin_products_by_category";
    }

    // Xóa category
    @GetMapping("/categories/delete/{id}")
    public String deleteCategory(@PathVariable("id") Long id) {
        categoryService.deleteCategory(id);
        return "redirect:/admin/categories";
    }

    // ================= Product =================
    // Danh sách product
    @GetMapping("/products")
    public String listProducts(Model model) {
        model.addAttribute("products", productService.getAllProducts());
        return "admin/admin_products";
    }

    // Form thêm product
    @GetMapping("/products/add")
    public String showAddProductForm(Model model) {
        model.addAttribute("product", new Product());
        model.addAttribute("categories", categoryService.getAllCategories());
        return "admin/product_form";
    }

    // Lưu product (thêm hoặc sửa)
    @PostMapping("/products/save")
    public String saveProduct(@ModelAttribute Product product,
            @RequestParam("imageFile") MultipartFile imageFile,
            @RequestParam("categoryId") Long categoryId) {
        try {
            // Lưu file ảnh nếu có
            if (!imageFile.isEmpty()) {
                String filePath = fileUploadUtil.saveFile(imageFile);
                product.setImageUrl(filePath);
            }

            // Set category từ categoryId
            Category category = categoryService.getCategoryById(categoryId);
            product.setCategory(category);

            // Lưu product
            productService.saveProduct(product);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return "redirect:/admin/products";
    }

    // Form chỉnh sửa product
    @GetMapping("/products/edit/{id}")
    public String showEditProductForm(@PathVariable("id") Long id, Model model) {
        Product product = productService.getProductById(id);
        model.addAttribute("product", product);
        model.addAttribute("categories", categoryService.getAllCategories());
        return "admin/product_form";
    }

    // Xóa product
    @GetMapping("/products/delete/{id}")
    public String deleteProduct(@PathVariable("id") Long id) {
        productService.deleteProduct(id);
        return "redirect:/admin/products";
    }
}
