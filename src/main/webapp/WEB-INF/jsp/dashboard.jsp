<%@ page contentType="text/html;charset=UTF-8" language="java" %>
    <%@ taglib uri="jakarta.tags.core" prefix="c" %>
        <!DOCTYPE html>
        <html>

        <head>
            <title>Library Dashboard</title>
            <style>
                body {
                    font-family: Arial, sans-serif;
                    margin: 20px;
                }

                table {
                    width: 100%;
                    border-collapse: collapse;
                    margin-top: 20px;
                }

                th,
                td {
                    border: 1px solid #ddd;
                    padding: 10px;
                    text-align: left;
                }

                th {
                    background-color: #f2f2f2;
                }

                .header {
                    display: flex;
                    justify-content: space-between;
                    align-items: center;
                }

                .logout {
                    text-decoration: none;
                    background: #dc3545;
                    color: white;
                    padding: 10px 15px;
                    border-radius: 4px;
                }

                .action-btn {
                    background: #28a745;
                    color: white;
                    border: none;
                    padding: 10px;
                    border-radius: 4px;
                    cursor: pointer;
                }
            </style>
        </head>

        <body>
            <div class="header">
                <h2>Welcome, ${user.username} (Role: ${user.role})</h2>
                <a href="/logout" class="logout">Logout</a>
            </div>

            <c:if test="${not empty message}">
                <p style="color: green; font-weight: bold;">${message}</p>
            </c:if>

            <!-- Hidden Form Field Example -->
            <form action="/dashboard" method="get" style="margin-top: 20px;">
                <input type="hidden" name="action" value="showBooks">
                <button type="submit" class="action-btn">Load Books with Hidden Field Trigger</button>
            </form>

            <c:if test="${user.role == 'ADMIN'}">
                <h3 style="margin-top: 30px; border-top: 1px solid #ccc; padding-top: 20px;">Add New Book</h3>
                <form action="/addBook" method="post"
                    style="display: flex; gap: 10px; align-items: center; margin-bottom: 20px;">
                    <input type="text" name="title" placeholder="Book Title" required style="padding: 8px;">
                    <input type="text" name="author" placeholder="Author" required style="padding: 8px;">
                    <input type="text" name="isbn" placeholder="ISBN" required style="padding: 8px;">
                    <button type="submit" class="action-btn">Add Book</button>
                </form>
            </c:if>

            <h3>Available Books</h3>
            <table>
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Title</th>
                        <th>Author</th>
                        <th>ISBN</th>
                        <th>Status</th>
                        <c:if test="${user.role == 'ADMIN'}">
                            <th>Actions</th>
                        </c:if>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach items="${books}" var="book">
                        <tr>
                            <td>${book.id}</td>
                            <td>${book.title}</td>
                            <td>${book.author}</td>
                            <td>${book.isbn}</td>
                            <td>
                                <c:choose>
                                    <c:when test="${book.available}">
                                        <span style="color: green;">Available</span>
                                    </c:when>
                                    <c:otherwise>
                                        <span style="color: red;">Checked Out</span>
                                    </c:otherwise>
                                </c:choose>
                            </td>
                            <c:if test="${user.role == 'ADMIN'}">
                                <td>
                                    <form action="/deleteBook" method="post" style="display:inline;">
                                        <input type="hidden" name="id" value="${book.id}">
                                        <button type="submit"
                                            style="background:#dc3545; color:white; border:none; padding:5px 10px; border-radius:3px; cursor:pointer;">Delete</button>
                                    </form>
                                </td>
                            </c:if>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </body>

        </html>