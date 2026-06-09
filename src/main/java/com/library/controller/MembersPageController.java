package com.library.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.library.entity.Member;
import com.library.repository.BookIssueRepository;
import com.library.repository.MemberRepository;

@Controller
public class MembersPageController {

    @Autowired
    private MemberRepository memberRepository;

    @Autowired
    private BookIssueRepository issueRepository;

    @GetMapping("/members-ui")
    public String members(Model model) {

        model.addAttribute("member", new Member());
        model.addAttribute("members", memberRepository.findAll());

        return "members";
    }

    @PostMapping("/members-ui/save")
    public String saveMember(@ModelAttribute Member member,
                             RedirectAttributes redirectAttributes) {

        boolean isEdit = (member.getId() != null);

        memberRepository.save(member);

        if (isEdit) {

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Member updated successfully!");

        } else {

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Member added successfully!");
        }

        return "redirect:/members-ui";
    }

    @GetMapping("/members-ui/edit/{id}")
    public String editMember(@PathVariable Long id,
                             Model model) {

        Member member =
                memberRepository.findById(id)
                        .orElse(null);

        model.addAttribute("member", member);
        model.addAttribute("members",
                memberRepository.findAll());

        return "members";
    }

    @GetMapping("/members-ui/delete/{id}")
    public String deleteMember(@PathVariable Long id,
                               RedirectAttributes redirectAttributes) {

        Member member =
                memberRepository.findById(id)
                        .orElse(null);

        if (member != null) {

            issueRepository.deleteByMember(member);

            memberRepository.delete(member);

            redirectAttributes.addFlashAttribute(
                    "successMessage",
                    "Member deleted successfully!");
        }

        return "redirect:/members-ui";
    }
}