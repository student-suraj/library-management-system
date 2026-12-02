package com.suraj.library.dto;

public class DashboardResponse {

    private long totalBooks;
    private long totalUsers;
    private long totalIssuedBooks;
    private long totalReservations;
    private long totalContactMessages;
    private long totalPendingFines;

    public DashboardResponse() {
    }

    public DashboardResponse(long totalBooks,
            long totalUsers,
            long totalIssuedBooks,
            long totalReservations,
            long totalContactMessages,
            long totalPendingFines) {

        this.totalBooks = totalBooks;
        this.totalUsers = totalUsers;
        this.totalIssuedBooks = totalIssuedBooks;
        this.totalReservations = totalReservations;
        this.totalContactMessages = totalContactMessages;
        this.totalPendingFines = totalPendingFines;
    }

    public long getTotalBooks() {
        return totalBooks;
    }

    public void setTotalBooks(long totalBooks) {
        this.totalBooks = totalBooks;
    }

    public long getTotalUsers() {
        return totalUsers;
    }

    public void setTotalUsers(long totalUsers) {
        this.totalUsers = totalUsers;
    }

    public long getTotalIssuedBooks() {
        return totalIssuedBooks;
    }

    public void setTotalIssuedBooks(long totalIssuedBooks) {
        this.totalIssuedBooks = totalIssuedBooks;
    }

    public long getTotalReservations() {
        return totalReservations;
    }

    public void setTotalReservations(long totalReservations) {
        this.totalReservations = totalReservations;
    }

    public long getTotalContactMessages() {
        return totalContactMessages;
    }

    public void setTotalContactMessages(long totalContactMessages) {
        this.totalContactMessages = totalContactMessages;
    }

    public long getTotalPendingFines() {
        return totalPendingFines;
    }

    public void setTotalPendingFines(long totalPendingFines) {
        this.totalPendingFines = totalPendingFines;
    }
}