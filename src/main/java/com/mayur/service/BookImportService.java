package com.mayur.service;

import com.mayur.exception.BookException;
import com.mayur.payload.dto.BookImportJobDTO;
import com.mayur.payload.request.BookImportRequest;
import org.springframework.web.multipart.MultipartFile;

public interface BookImportService {

    BookImportJobDTO startCsvImport(MultipartFile file, BookImportRequest request) throws BookException;

    BookImportJobDTO getImportJob(String jobId) throws BookException;
}
