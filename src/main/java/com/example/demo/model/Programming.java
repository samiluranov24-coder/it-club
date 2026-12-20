package com.example.demo.model;

public class Programming extends ClubMember implements ProjectWork, Codingable {
    private String specialization;
    private String githubName;

    public Programming(String code, String name, int course, String department, String skill,
                       String language, String specialization, String githubName) {
        super(code, name, course, department, skill, language);
        this.specialization = specialization;
        this.githubName = githubName;
    }

    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }
    public String getGithubName() { return githubName; }
    public void setGithubName(String githubName) { this.githubName = githubName; }

    @Override public String getDirection() { return "Programming"; }
    @Override public String getExtra1() { return specialization; }
    @Override public String getExtra2() { return githubName; }
    @Override public String learnSkill() { return getName() + " is learning for " + specialization; }
    @Override public String doProject() { return getName() + " is doing projects in " + specialization; }
    @Override public String showProject() { return getName() + " has projects in Github " + githubName; }
    @Override public String knowCoding() { return getName() + " obtains language for Programming in " + specialization; }
}
