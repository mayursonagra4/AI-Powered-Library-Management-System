package com.mayur.service;

public interface ReservationQueueService {

    int processNextReservation(Long bookId);
}
