package re.edu.hackathon.controller;

import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import re.edu.hackathon.common.ApiResponse;
import re.edu.hackathon.dto.request.BookCreateRequest;
import re.edu.hackathon.dto.request.BookPatchRequest;
import re.edu.hackathon.dto.request.BookUpdateRequest;
import re.edu.hackathon.dto.response.BookResponseDto;
import re.edu.hackathon.service.BookService;

@RestController
@RequestMapping("/api/v1/books")
@RequiredArgsConstructor
public class BookController {
    private final BookService bookService;

    @GetMapping("/api/v1/books")
    public ResponseEntity<ApiResponse<List<BookResponseDto>>> getAllBooks() {
        return ResponseEntity.ok(
                ApiResponse.<List<BookResponseDto>>builder()
                        .statusCode(HttpStatus.OK.value())
                        .message("Lấy toàn bộ sách thành công")
                        .data(bookService.getAllBooks())
                        .error(null)
                        .timestamp(java.time.OffsetDateTime.now())
                        .build()
        );
    }

    @PostMapping("/api/v1/books")
    public ResponseEntity<ApiResponse<BookResponseDto>> createBook(
            @Valid @RequestBody BookCreateRequest request) {
        BookResponseDto created = bookService.createBook(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.<BookResponseDto>builder()
                        .statusCode(HttpStatus.CREATED.value())
                        .message("Thêm sách thành công")
                        .data(created)
                        .error(null)
                        .timestamp(java.time.OffsetDateTime.now())
                        .build());
    }

    @PutMapping("/api/v1/books/1")
    public ResponseEntity<ApiResponse<BookResponseDto>> updateBook(
            @PathVariable String bookCode,
            @Valid @RequestBody BookUpdateRequest request) {
        return ResponseEntity.ok(
                ApiResponse.<BookResponseDto>builder()
                        .statusCode(HttpStatus.OK.value())
                        .message("Cập nhật toàn bộ sách thành công")
                        .data(bookService.updateBook(bookCode, request))
                        .error(null)
                        .timestamp(java.time.OffsetDateTime.now())
                        .build()
        );
    }

    @PatchMapping("/api/v1/books/1")
    public ResponseEntity<ApiResponse<BookResponseDto>> patchBook(
            @PathVariable String bookCode,
            @RequestBody BookPatchRequest request) {
        return ResponseEntity.ok(
                ApiResponse.<BookResponseDto>builder()
                        .statusCode(HttpStatus.OK.value())
                        .message("Cập nhật một phần sách thành công")
                        .data(bookService.patchBook(bookCode, request))
                        .error(null)
                        .timestamp(java.time.OffsetDateTime.now())
                        .build()
        );
    }

    @DeleteMapping("/api/v1/books/1")
    public ResponseEntity<ApiResponse<Void>> softDeleteBook(@PathVariable String bookCode) {
        bookService.softDeleteBook(bookCode);
        return ResponseEntity.ok(
                ApiResponse.<Void>builder()
                        .statusCode(HttpStatus.OK.value())
                        .message("xoá mềm sach thành công")
                        .data(null)
                        .error(null)
                        .timestamp(java.time.OffsetDateTime.now())
                        .build()
        );
    }

    @DeleteMapping("/api/v1/books/1")
    public ResponseEntity<ApiResponse<Void>> hardDeleteBook(@PathVariable String bookCode) {
        bookService.hardDeleteBook(bookCode);
        return ResponseEntity.ok(
                ApiResponse.<Void>builder()
                        .statusCode(HttpStatus.OK.value())
                        .message("Xoá cứng sách thành công")
                        .data(null)
                        .error(null)
                        .timestamp(java.time.OffsetDateTime.now())
                        .build()
        );
    }
}
