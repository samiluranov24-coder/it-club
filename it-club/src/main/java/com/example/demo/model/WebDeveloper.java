package com.example.demo.model;

public class WebDeveloper extends ClubMember implements ProjectWork, Codingable {
    private String designTool;
    private int projectCount;

    public WebDeveloper(String code, String name, int course, String department, String skill,
                        String language, String designTool, int projectCount) {
        super(code, name, course, department, skill, language);
        this.designTool = designTool;
        setProjectCount(projectCount);
    }

    public String getDesignTool() { return designTool; }
    public void setDesignTool(String designTool) { this.designTool = designTool; }
    public int getProjectCount() { return projectCount; }
    public void setProjectCount(int c) { if (c >= 0) this.projectCount = c; }

    @Override public String getDirection() { return "WebDeveloper"; }
    @Override public String getExtra1() { return designTool; }
    @Override public String getExtra2() { return String.valueOf(projectCount); }
    @Override public String learnSkill() { return getName() + " has Web developing skill in " + designTool; }
    @Override public String doProject() { projectCount++; return getName() + " now has " + projectCount + " projects"; }
    @Override public String showProject() { return getName() + " has " + projectCount + " projects"; }
    @Override public String knowCoding() { return getName() + " knows " + getLanguage() + " for web developing"; }
}
