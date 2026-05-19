package com.tsnu.roster.mapper;

import com.tsnu.roster.entity.Staff;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface StaffMapper {
    List<Staff> findAll();

    List<Staff> findByIds(@Param("ids") List<Long> ids);

    Staff findById(@Param("id") Long id);

    List<Staff> search(@Param("keyword") String keyword);

    int insert(Staff staff);

    int update(Staff staff);

    int deleteById(@Param("id") Long id);

    int deleteByIds(@Param("ids") List<Long> ids);

    void insertBatch(@Param("list") List<Staff> list);

    List<Staff> findFiltered(@Param("ids") List<Long> ids,
                             @Param("startDate") String startDate,
                             @Param("endDate") String endDate,
                             @Param("keyword") String keyword);

    List<Staff> findForStatistics(@Param("ids") List<Long> ids,
                                   @Param("startDate") String startDate,
                                   @Param("endDate") String endDate);
}