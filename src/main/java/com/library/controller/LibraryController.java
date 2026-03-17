package com.library.controller;

import com.library.model.Book;
import com.library.model.User;
import com.library.repository.BookRepository;
import com.library.repository.UserRepository;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LibraryController {

    private final UserRepository userRepository;
    private final BookRepository bookRepository;

    public LibraryController(UserRepository userRepository, BookRepository bookRepository) {
        this.userRepository = userRepository;
        this.bookRepository = bookRepository;
    }

    @GetMapping("/")
    public String index(HttpSession session) {
        if (session.getAttribute("user") != null) {
            return "redirect:/dashboard";
        }
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String username,
            @RequestParam String password,
            HttpSession session,
            HttpServletResponse response,
            Model model) {
        User user = userRepository.findByUsername(username);
        if (user != null && user.getPassword().equals(password)) {
            // Demonstrate Session Tracking
            session.setAttribute("user", user);

            // Demonstrate Cookie
            Cookie loginCookie = new Cookie("lastLogin", String.valueOf(System.currentTimeMillis()));
            loginCookie.setMaxAge(24 * 60 * 60);
            response.addCookie(loginCookie);

            return "redirect:/dashboard";
        }
        model.addAttribute("error", "Invalid username or password");
        return "login";
    }

    @GetMapping("/dashboard")
    public String dashboard(HttpSession session, Model model, HttpServletRequest request) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/";
        }

        model.addAttribute("user", user);
        model.addAttribute("books", bookRepository.findAll());

        // Demonstrate hidden form fields parsing
        String hiddenAction = request.getParameter("action");
        if ("showBooks".equals(hiddenAction)) {
            model.addAttribute("message", "Books loaded from hidden form parameter trigger.");
        }

        return "dashboard";
    }

    @PostMapping("/addBook")
    public String addBook(@RequestParam String title,
            @RequestParam String author,
            @RequestParam String isbn,
            HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"ADMIN".equals(user.getRole())) {
            return "redirect:/dashboard"; // Basic authorization
        }
        Book book = new Book(null, title, author, isbn, true);
        bookRepository.save(book);
        return "redirect:/dashboard";
    }

    @PostMapping("/deleteBook")
    public String deleteBook(@RequestParam Long id, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null || !"ADMIN".equals(user.getRole())) {
            return "redirect:/dashboard";
        }
        bookRepository.deleteById(id);
        return "redirect:/dashboard";
    }

    @GetMapping("/logout")
    public String logout(HttpServletRequest request, HttpServletResponse response, HttpSession session) {
        session.invalidate();
        Cookie[] cookies = request.getCookies();
        if (cookies != null) {
            for (Cookie cookie : cookies) {
                cookie.setMaxAge(0);
                cookie.setPath("/");
                response.addCookie(cookie);
            }
        }
        return "redirect:/";
    }
}
