package com.example.demo.model;

public class Cybersecurity extends ClubMember implements ProjectWork, Codingable {
    private String cyberTool;
    private String certificateName;

    public Cybersecurity(String code, String name, int course, String department, String skill,
                         String language, String cyberTool, String certificateName) {
        super(code, name, course, department, skill, language);
        this.cyberTool = cyberTool;
        this.certificateName = certificateName;
    }

    public String getCyberTool() { return cyberTool; }
    public void setCyberTool(String cyberTool) { this.cyberTool = cyberTool; }
    public String getCertificateName() { return certificateName; }
    public void setCertificateName(String certificateName) { this.certificateName = certificateName; }

    @Override public String getDirection() { return "Cybersecurity"; }
    @Override public String getExtra1() { return cyberTool; }
    @Override public String getExtra2() { return certificateName; }
    @Override public String learnSkill() { return getName() + " knows Fundamental " + cyberTool; }
    @Override public String doProject() { return "Project is doing by " + cyberTool; }
    @Override public String showProject() { return "Certificate: " + certificateName + ", Tool: " + cyberTool; }
    @Override public String knowCoding() { return getName() + " obtain " + getLanguage(); }
}
