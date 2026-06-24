package com.abc.demo.DoctorApp.SERVICE;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
// import org.springframework.web.client.RestTemplate;

import com.abc.demo.DoctorApp.DTO.DoctorDTO;
import com.abc.demo.DoctorApp.DTO.HospitalDTO;
import com.abc.demo.DoctorApp.ENTITY.DoctorEntity;
import com.abc.demo.DoctorApp.REPOSITORY.DoctorRepository;

@Service
public class DoctorService{

    @Autowired
    private DoctorRepository doctorRepository;
    
    @Autowired
    private WebClient webClient;

    public void createDoctor(DoctorEntity doctorDetails) {

        doctorRepository.save(doctorDetails);
    }

    public List<DoctorEntity> readAllDoctors() {

        return doctorRepository.findAll();
    }

   // public DoctorDTO readParticularDoctor(Integer doctorId) {
//
       // DoctorEntity doctorInfo =
              //  doctorRepository.findById(doctorId).get();

      //  Integer receivedHospitalId =
              //  doctorInfo.getHospitalId();

      //  RestTemplate template = new RestTemplate();

       // HospitalDTO hospitalDetail =
              //  template.getForObject(
                 //       "http://localhost:8081/hospital/" + receivedHospitalId,
                     //   HospitalDTO.class);

      //  DoctorDTO dto = new DoctorDTO();

   //     dto.setDoctorId(doctorInfo.getDoctorId());
     //   dto.setDoctorName(doctorInfo.getDoctorName());
      //  dto.setDoctorAge(doctorInfo.getDoctorAge());
      //  dto.setDoctorSpeciality(doctorInfo.getDoctorSpeciality());

      //  dto.setHospitalDetails(hospitalDetail);

      //  return dto;
 //   }

 //   public String deleteParticularDoctor(Integer doctorId) {

     //   doctorRepository.deleteById(doctorId);

       // return "Doctor Deleted Successfully";
   // }
    
    
    public DoctorDTO readParticularDoctor(Integer doctorId) {

        DoctorEntity doctorInfo =
                doctorRepository.findById(doctorId).get();

        Integer receivedHospitalId =
                doctorInfo.getHospitalId();

        HospitalDTO hospitalDetails =
                webClient.get()
                        .uri("http://localhost:8081/hospital/{id}",
                                receivedHospitalId)
                        .retrieve()
                        .bodyToMono(HospitalDTO.class)
                        .block();

        DoctorDTO dto = new DoctorDTO();

        dto.setDoctorId(doctorInfo.getDoctorId());
        dto.setDoctorName(doctorInfo.getDoctorName());
        dto.setDoctorAge(doctorInfo.getDoctorAge());
        dto.setDoctorSpeciality(doctorInfo.getDoctorSpeciality());

        dto.setHospitalDetails(hospitalDetails);

        return dto;
    }

    // Delete Particular Doctor
    public String deleteParticularDoctor(Integer doctorId) {

        doctorRepository.deleteById(doctorId);

        return "Doctor Deleted Successfully";
    }
}