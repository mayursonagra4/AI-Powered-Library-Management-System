package com.mayur.service;

import com.mayur.exception.BookException;
import com.mayur.payload.dto.BookDTO;

public interface BookCacheService {
    BookDTO getBookDetailsOnly(Long bookId) throws BookException;
    BookDTO getBookByIsbn(String isbn) throws BookException;
    void evictBookCache(Long bookId);
    void evictAllBookIsbnCache();
}
