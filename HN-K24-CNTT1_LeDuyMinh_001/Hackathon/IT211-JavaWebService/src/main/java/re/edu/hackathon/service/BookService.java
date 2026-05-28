package re.edu.hackathon.service;

import java.util.List;

import org.springframework.transaction.annotation.Transactional;
import re.edu.hackathon.dto.request.BookCreateRequest;
import re.edu.hackathon.dto.request.BookPatchRequest;
import re.edu.hackathon.dto.request.BookUpdateRequest;
import re.edu.hackathon.dto.response.BookResponseDto;

public interface BookService {
    @Transactional(readOnly = true)
    List<BookResponseDto> getAllProducts();

    BookResponseDto createProduct(BookCreateRequest request);

    BookResponseDto updateProduct(String productCode, BookUpdateRequest request);

    @Transactional(readOnly = true)
    List<BookResponseDto> getAllBooks();

    BookResponseDto createBook(BookCreateRequest request);

    BookResponseDto updateBook(String bookCode, BookUpdateRequest request);

    BookResponseDto patchBook(String bookCode, BookPatchRequest request);

    BookResponseDto patchProduct(String productCode, BookPatchRequest request);

    void softDeleteBook(String bookCode);

    void hardDeleteBook(String bookCode);

}
