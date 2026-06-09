package com.library.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.library.repository.BookIssueRepository;
import com.library.repository.BookRepository;
import com.library.repository.MemberRepository;

@RestController
public class DashboardController {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private MemberRepository memberRepository;

    @Autowired
    private BookIssueRepository issueRepository;

    @GetMapping("/dashboard")
    public Map<String, Object> dashboard() {

        Map<String, Object> data = new HashMap<>();

        data.put("totalBooks", bookRepository.count());
        data.put("totalMembers", memberRepository.count());
        data.put("totalIssues", issueRepository.count());

        return data;
    }
}