package com.library.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.transaction.annotation.Transactional;

import com.library.entity.Book;
import com.library.entity.BookIssue;
import com.library.entity.Member;

public interface BookIssueRepository extends JpaRepository<BookIssue, Long> {

    List<BookIssue> findByStatus(String status);

    @Transactional
    @Modifying
    void deleteByMember(Member member);

    @Transactional
    @Modifying
    void deleteByBook(Book book);
}