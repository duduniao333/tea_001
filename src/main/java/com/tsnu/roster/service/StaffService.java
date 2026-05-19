package com.tsnu.roster.service;

import com.tsnu.roster.dto.StatisticsRow;
import com.tsnu.roster.entity.Staff;
import com.tsnu.roster.mapper.StaffMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.Period;
import java.util.*;

@Service
public class StaffService {

    private final StaffMapper staffMapper;

    public StaffService(StaffMapper staffMapper) {
        this.staffMapper = staffMapper;
    }

    public List<Staff> findAll() {
        return staffMapper.findAll();
    }

    public List<Staff> findByIds(List<Long> ids) {
        if (ids == null || ids.isEmpty()) return findAll();
        return staffMapper.findByIds(ids);
    }

    public Staff findById(Long id) {
        return staffMapper.findById(id);
    }

    public List<Staff> search(String keyword) {
        return staffMapper.search(keyword);
    }

    public void save(Staff staff) {
        if (staff.getId() != null) {
            staffMapper.update(staff);
        } else {
            staffMapper.insert(staff);
        }
    }

    public void deleteById(Long id) {
        staffMapper.deleteById(id);
    }

    public void deleteByIds(List<Long> ids) {
        if (ids != null && !ids.isEmpty()) {
            staffMapper.deleteByIds(ids);
        }
    }

    @Transactional
    public void insertBatchFromMap(List<Map<String, Object>> mapList) {
        List<Staff> staffList = new ArrayList<>();

        for (Map<String, Object> map : mapList) {
            Staff s = new Staff();

            s.setUnit((String) map.get("unit"));
            s.setDepartment((String) map.get("department"));
            s.setName((String) map.get("name"));
            s.setGender((String) map.get("gender"));
            s.setEthnicity((String) map.get("ethnicity"));

            // 字符串 → LocalDate 安全转换
            s.setBirthDate(parseDate((String) map.get("birthDate")));
            s.setWorkDate(parseDate((String) map.get("workDate")));
            s.setTitleDate(parseDate((String) map.get("titleDate")));
            s.setPostDate(parseDate((String) map.get("postDate")));
            s.setLevelDate(parseDate((String) map.get("levelDate")));

            s.setEducation((String) map.get("education"));
            s.setGraduateSchool((String) map.get("graduateSchool"));
            s.setMajor((String) map.get("major"));
            s.setDegree((String) map.get("degree"));
            s.setTitle((String) map.get("title"));
            s.setPoliticalPost((String) map.get("politicalPost"));
            s.setAdminLevel((String) map.get("adminLevel"));
            s.setStaffType((String) map.get("staffType"));
            s.setPoliticalStatus((String) map.get("politicalStatus"));

            staffList.add(s);
        }
        insertBatch(staffList);
    }

    // 日期安全转换工具
    private LocalDate parseDate(String str) {
        try {
            return (str == null || str.isBlank()) ? null : LocalDate.parse(str);
        } catch (Exception e) {
            return null;
        }
    }

    @Transactional
    public void insertBatch(List<Staff> list) {
        staffMapper.insertBatch(list);
    }

    public List<Staff> findFiltered(List<Long> ids, String startDate, String endDate, String keyword) {
        return staffMapper.findFiltered(ids, startDate, endDate, keyword);
    }

    public List<StatisticsRow> getStatistics(List<Long> ids, String startDate, String endDate) {
        List<Staff> staffList = staffMapper.findForStatistics(ids, startDate, endDate);

        Map<String, StatisticsRow> rowMap = new LinkedHashMap<>();
        rowMap.put("正高级", createRow("正高级"));
        rowMap.put("副高级", createRow("副高级"));
        rowMap.put("中级", createRow("中级"));
        rowMap.put("其他", createRow("其他"));
        rowMap.put("总计", createRow("总计"));

        for (Staff s : staffList) {
            String title = s.getTitle();
            String level = classifyTitle(title);
            StatisticsRow row = rowMap.get(level);
            StatisticsRow total = rowMap.get("总计");

            row.setTotalCount(row.getTotalCount() + 1);
            total.setTotalCount(total.getTotalCount() + 1);

            int age = calculateAge(s.getBirthDate());
            addToAgeGroup(row, age);
            addToAgeGroup(total, age);

            String degree = s.getDegree();
            if (degree != null) {
                if (degree.contains("博士")) {
                    row.setDoctoralCount(row.getDoctoralCount() + 1);
                    total.setDoctoralCount(total.getDoctoralCount() + 1);
                } else if (degree.contains("硕士")) {
                    row.setMasterCount(row.getMasterCount() + 1);
                    total.setMasterCount(total.getMasterCount() + 1);
                }
            }
        }

        return new ArrayList<>(rowMap.values());
    }

    private String classifyTitle(String title) {
        if (title == null) return "其他";
        if (title.contains("教授")) return "正高级";
        if (title.contains("副教授")) return "副高级";
        if (title.contains("讲师")) return "中级";
        return "其他";
    }

    private int calculateAge(LocalDate birthDate) {
        if (birthDate == null) return 0;
        return Period.between(birthDate, LocalDate.now()).getYears();
    }

    private void addToAgeGroup(StatisticsRow row, int age) {
        if (age < 35) row.setAgeUnder35(row.getAgeUnder35() + 1);
        else if (age <= 39) row.setAge35to39(row.getAge35to39() + 1);
        else if (age <= 44) row.setAge40to44(row.getAge40to44() + 1);
        else if (age <= 49) row.setAge45to49(row.getAge45to49() + 1);
        else if (age <= 54) row.setAge50to54(row.getAge50to54() + 1);
        else if (age <= 59) row.setAge55to59(row.getAge55to59() + 1);
        else row.setAge60Plus(row.getAge60Plus() + 1);
    }

    private StatisticsRow createRow(String titleLevel) {
        StatisticsRow row = new StatisticsRow();
        row.setTitleLevel(titleLevel);
        return row;
    }
}