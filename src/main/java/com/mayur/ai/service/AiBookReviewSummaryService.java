package com.mayur.ai.service;

import com.mayur.exception.BookException;
import com.mayur.payload.response.BookReviewAiSummaryResponse;

public interface AiBookReviewSummaryService {

    BookReviewAiSummaryResponse generateSummary(Long bookId) throws BookException;
}

