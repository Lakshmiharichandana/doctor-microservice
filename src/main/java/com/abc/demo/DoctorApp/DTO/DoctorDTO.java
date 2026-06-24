package com.abc.demo.DoctorApp.DTO;

public class DoctorDTO {

    private Integer doctorId;
    private String doctorName;
    private int doctorAge;
    private String doctorSpeciality;

    private HospitalDTO hospitalDetails;

    public DoctorDTO() {
    }

    public Integer getDoctorId() {
        return doctorId;
    }

    public void setDoctorId(Integer doctorId) {
        this.doctorId = doctorId;
    }

    public String getDoctorName() {
        return doctorName;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
    }

    public int getDoctorAge() {
        return doctorAge;
    }

    public void setDoctorAge(int doctorAge) {
        this.doctorAge = doctorAge;
    }

    public String getDoctorSpeciality() {
        return doctorSpeciality;
    }

    public void setDoctorSpeciality(String doctorSpeciality) {
        this.doctorSpeciality = doctorSpeciality;
    }

    public HospitalDTO getHospitalDetails() {
        return hospitalDetails;
    }

    public void setHospitalDetails(HospitalDTO hospitalDetails) {
        this.hospitalDetails = hospitalDetails;
    }
}