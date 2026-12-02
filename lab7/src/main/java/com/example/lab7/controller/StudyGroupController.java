package com.example.lab7.controller;

import com.example.lab7.dao.StudyGroupRepository;
import com.example.lab7.entity.StudyGroup;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.view.RedirectView;

/**
 * Контроллер для работы с учебными группами.
 */
@Slf4j
@Controller
public class StudyGroupController {

    @Autowired
    private StudyGroupRepository studyGroupRepository;

    @GetMapping("/groups")
    public ModelAndView getAllGroups() {
        ModelAndView mav = new ModelAndView("list-groups");
        mav.addObject("groups", studyGroupRepository.findAll());
        return mav;
    }

    @GetMapping("/addGroupForm")
    public ModelAndView addGroupForm() {
        ModelAndView mav = new ModelAndView("add-group-form");
        StudyGroup group = new StudyGroup();
        mav.addObject("group", group);
        return mav;
    }

    @PostMapping("/saveGroup")
    public RedirectView saveGroup(@ModelAttribute StudyGroup group) {
        studyGroupRepository.save(group);
        log.info("Сохранена учебная группа: {}", group);
        return new RedirectView("/groups");
    }

    @GetMapping("/showUpdateGroupForm")
    public ModelAndView showUpdateGroupForm(@RequestParam int groupId) {
        ModelAndView mav = new ModelAndView("add-group-form");
        StudyGroup group = studyGroupRepository.findById(groupId).orElse(new StudyGroup());
        mav.addObject("group", group);
        return mav;
    }

    @GetMapping("/deleteGroup")
    public RedirectView deleteGroup(@RequestParam int groupId) {
        studyGroupRepository.deleteById(groupId);
        log.info("Удалена учебная группа с id {}", groupId);
        return new RedirectView("/groups");
    }
}
