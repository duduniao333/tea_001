package com.tsnu.roster.controller;

import com.tsnu.roster.dto.StatisticsRow;
import com.tsnu.roster.entity.Staff;
import com.tsnu.roster.service.StaffService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@Controller
public class StaffController {

    private final StaffService staffService;

    public StaffController(StaffService staffService) {
        this.staffService = staffService;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("staffList", staffService.findAll());
        return "index";
    }

    @GetMapping("/search")
    public String search(@RequestParam(required = false) String keyword, Model model) {
        if (keyword != null && !keyword.isBlank()) {
            model.addAttribute("staffList", staffService.search(keyword.trim()));
            model.addAttribute("keyword", keyword);
        } else {
            model.addAttribute("staffList", staffService.findAll());
        }
        return "index";
    }

    @GetMapping("/detail/{id}")
    public String detail(@PathVariable Long id, Model model) {
        Staff staff = staffService.findById(id);
        model.addAttribute("staff", staff);
        return "detail";
    }

    @PostMapping("/delete/{id}")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> delete(@PathVariable Long id) {
        staffService.deleteById(id);
        Map<String, Object> result = new HashMap<>();
        result.put("success", true);
        return ResponseEntity.ok(result);
    }

    @PostMapping("/batch-delete")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> batchDelete(@RequestBody Map<String, List<Long>> body) {
        List<Long> ids = body.get("ids");
        staffService.deleteByIds(ids);
        Map<String, Object> result = new HashMap<>();
        result.put("success", true);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("staff", new Staff());
        model.addAttribute("isEdit", false);
        return "form";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        Staff staff = staffService.findById(id);
        model.addAttribute("staff", staff);
        model.addAttribute("isEdit", true);
        return "form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Staff staff) {
        staffService.save(staff);
        return "redirect:/";
    }

    @PostMapping("/batch-insert")
    @ResponseBody
    public ResponseEntity<Map<String, Object>> batchInsert(@RequestBody List<Map<String, Object>> staffList) {
        staffService.insertBatchFromMap(staffList); // <-- 改这里
        Map<String, Object> result = new HashMap<>();
        result.put("success", true);
        result.put("count", staffList.size());
        return ResponseEntity.ok(result);
    }

    @GetMapping("/filter")
    public String filter(@RequestParam(required = false) String ids,
                         @RequestParam(required = false) String startDate,
                         @RequestParam(required = false) String endDate,
                         @RequestParam(required = false) String keyword,
                         Model model) {
        List<Long> idList = parseIds(ids);
        List<Staff> filtered = staffService.findFiltered(idList, startDate, endDate, keyword);
        model.addAttribute("staffList", filtered);
        model.addAttribute("selectedIds", ids);
        model.addAttribute("startDate", startDate);
        model.addAttribute("endDate", endDate);
        model.addAttribute("keyword", keyword);
        return "index";
    }

    @GetMapping("/statistics")
    public String statistics(@RequestParam(required = false) String ids,
                             @RequestParam(required = false) String startDate,
                             @RequestParam(required = false) String endDate,
                             Model model) {
        List<Long> idList = parseIds(ids);
        List<StatisticsRow> rows = staffService.getStatistics(idList, startDate, endDate);
        model.addAttribute("rows", rows);
        model.addAttribute("selectedIds", ids);
        model.addAttribute("startDate", startDate);
        model.addAttribute("endDate", endDate);
        return "statistics";
    }

    private List<Long> parseIds(String ids) {
        if (ids == null || ids.isBlank()) return null;
        List<Long> idList = new ArrayList<>();
        for (String s : ids.split(",")) {
            try {
                idList.add(Long.parseLong(s.trim()));
            } catch (NumberFormatException ignored) {}
        }
        return idList.isEmpty() ? null : idList;
    }
}