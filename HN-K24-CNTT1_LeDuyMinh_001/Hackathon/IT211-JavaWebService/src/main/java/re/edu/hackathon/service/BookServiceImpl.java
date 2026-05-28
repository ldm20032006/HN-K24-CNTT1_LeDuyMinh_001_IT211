package re.edu.hackathon.service;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import re.edu.hackathon.dto.request.BookCreateRequest;
import re.edu.hackathon.dto.request.BookPatchRequest;
import re.edu.hackathon.dto.request.BookUpdateRequest;
import re.edu.hackathon.dto.response.BookResponseDto;
import re.edu.hackathon.entity.Book;
import re.edu.hackathon.exception.BadRequestException;
import re.edu.hackathon.exception.ResourceNotFoundException;
import re.edu.hackathon.repository.BookRepository;

@Service
@RequiredArgsConstructor
@Transactional
public class BookServiceImpl implements BookService {
    private static final String DELETED_STATUS = "DELETED";
    private final BookRepository bookRepository;

    @Override
    public List<BookResponseDto> getAllProducts() {
        return List.of();
    }

    @Override
    public BookResponseDto createProduct(BookCreateRequest request) {
        return null;
    }

    @Override
    public BookResponseDto updateProduct(String productCode, BookUpdateRequest request) {
        return null;
    }

    @Transactional(readOnly = true)
    @Override
    public List<BookResponseDto> getAllBooks() {
        return bookRepository.findAllByStatusNot(DELETED_STATUS)
                .stream()
                .map(this::toResponseDto)
                .toList();
    }

    @Override
    public BookResponseDto createBook(BookCreateRequest request) {
        if (bookRepository.existsById(request.getBookCode())) {
            throw new BadRequestException("Product code already exists");
        }
        if (bookRepository.existsById(request.getID())) {
            throw new BadRequestException("SKU already exists");
        }
        Book book = Book.builder()
                .title(request.getTitle())
                .author(request.getAuthor())
                .id(request.getID())
                .salePrice(request.getSalePrice())
                .status(request.getStatus())
                .build();
        return toResponseDto(bookRepository.save(book));
    }

    @Override
    public BookResponseDto updateBook(String bookCode, BookUpdateRequest request) {
        Book book = getActiveProductOrThrow(bookCode);
        if (bookRepository.existsByIdAndBookCodeNot(request.getId(), bookCode)) {
            throw new BadRequestException("ID đã tồn tại");
        }
        book.setId((String) request.getId());
        book.setTitle(request.getTitle());
        book.setAuthor(request.getAuthor());
        book.setSalePrice(request.getSalePrice());
        book.setStatus(request.getStatus());
        return toResponseDto(bookRepository.save(book));
    }

    @Override
    public BookResponseDto patchBook(String bookCode, BookPatchRequest request) {
        return null;
    }

    @Override
    public BookResponseDto patchProduct(String bookCode, BookPatchRequest request) {
        Book book = getActiveProductOrThrow(bookCode);
        boolean hasUpdate = false;

        if (request.getAuthor() != null) {
            book.setAuthor(request.getAuthor());
            hasUpdate = true;
        }
        if (request.getId() != null) {
            if (bookRepository.existsByIdAndBookCodeNot(request.getId(), bookCode)) {
                throw new BadRequestException("Id đã tồn tại");
            }
            book.setId(request.getId());
            hasUpdate = true;
        }
        if (request.getSalePrice() != null) {
            book.setSalePrice(request.getSalePrice());
            hasUpdate = true;
        }
        if (request.getStatus() != null) {
            book.setStatus(request.getStatus());
            hasUpdate = true;
        }

        if (!hasUpdate) {
            throw new BadRequestException("Ít nhất một trường phải được cung cấp cho bản cập nhật vá lỗi");
        }

        return toResponseDto(bookRepository.save(book));
    }

    @Override
    public void softDeleteBook(String bookCode) {
        Book book = getActiveProductOrThrow(bookCode);
        book.setStatus(DELETED_STATUS);
        bookRepository.save(book);
    }

    @Override
    public void hardDeleteBook(String bookCode) {
        if (!bookRepository.existsById(bookCode)) {
            throw new ResourceNotFoundException("Không tìm thấy sản phẩm với mã: " + bookCode);
        }
        bookRepository.deleteById(bookCode);
    }

    private Book getActiveProductOrThrow(String productCode) {
        Book book = bookRepository.findById(productCode)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy sản phẩm với mã: " + productCode));
        if (DELETED_STATUS.equalsIgnoreCase(book.getStatus())) {
            throw new ResourceNotFoundException("Không tìm thấy sản phẩm với mã: " + productCode);
        }
        return book;
    }

    private BookResponseDto toResponseDto(Book book) {
        return BookResponseDto.builder()
                .author(book.getAuthor())
                .title(book.getTitle())
                .id(book.getId())
                .salePrice(book.getSalePrice())
                .status(book.getStatus())
                .build();
    }
}


