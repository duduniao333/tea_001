package com.tsnu.roster.dto;

public class StatisticsRow {
    private String titleLevel;
    private int totalCount;
    private int ageUnder35;
    private int age35to39;
    private int age40to44;
    private int age45to49;
    private int age50to54;
    private int age55to59;
    private int age60Plus;
    private int doctoralCount;
    private int masterCount;

    public String getTitleLevel() { return titleLevel; }
    public void setTitleLevel(String titleLevel) { this.titleLevel = titleLevel; }
    public int getTotalCount() { return totalCount; }
    public void setTotalCount(int totalCount) { this.totalCount = totalCount; }
    public int getAgeUnder35() { return ageUnder35; }
    public void setAgeUnder35(int ageUnder35) { this.ageUnder35 = ageUnder35; }
    public int getAge35to39() { return age35to39; }
    public void setAge35to39(int age35to39) { this.age35to39 = age35to39; }
    public int getAge40to44() { return age40to44; }
    public void setAge40to44(int age40to44) { this.age40to44 = age40to44; }
    public int getAge45to49() { return age45to49; }
    public void setAge45to49(int age45to49) { this.age45to49 = age45to49; }
    public int getAge50to54() { return age50to54; }
    public void setAge50to54(int age50to54) { this.age50to54 = age50to54; }
    public int getAge55to59() { return age55to59; }
    public void setAge55to59(int age55to59) { this.age55to59 = age55to59; }
    public int getAge60Plus() { return age60Plus; }
    public void setAge60Plus(int age60Plus) { this.age60Plus = age60Plus; }
    public int getDoctoralCount() { return doctoralCount; }
    public void setDoctoralCount(int doctoralCount) { this.doctoralCount = doctoralCount; }
    public int getMasterCount() { return masterCount; }
    public void setMasterCount(int masterCount) { this.masterCount = masterCount; }
}