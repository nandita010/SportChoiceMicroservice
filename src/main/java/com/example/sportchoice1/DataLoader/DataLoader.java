package com.example.sportchoice1.DataLoader;

import com.example.sportchoice1.repository.SportRepo;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {


    @Bean
    CommandLineRunner loadData(SportRepo sportRepo) {
        return args -> {
            if(sportRepo.count() > 0) {
                return;
            }
//            Reservation r1 = new Reservation();
//            r1.setEquipmentTag("CAM123");
//            r1.setStudentEmail("student1@atu.ie");
//            r1.setReservationDate(LocalDate.of(2026, 4, 20));
//            r1.setStartHour(10);
//            r1.setDurationHours(2);
//
//            Reservation r2 = new Reservation();
//            r2.setEquipmentTag("MIC222");
//            r2.setStudentEmail("student2@atu.ie");
//            r2.setReservationDate(LocalDate.of(2026, 4, 21));
//            r2.setStartHour(14);
//            r2.setDurationHours(1);
//
//            Reservation r3 = new Reservation();
//            r3.setEquipmentTag("LAP456");
//            r3.setStudentEmail("student3@atu.ie");
//            r3.setReservationDate(LocalDate.of(2026, 4, 22));
//            r3.setStartHour(9);
//            r3.setDurationHours(3);
//
//            reservationRepo.save(r1);
//            reservationRepo.save(r2);
//            reservationRepo.save(r3);
//            System.out.println("Dummy reservation data loaded.");

        };
    }


}
