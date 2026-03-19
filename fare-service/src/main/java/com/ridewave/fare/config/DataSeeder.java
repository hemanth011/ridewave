package com.ridewave.fare.config;

import com.ridewave.fare.entity.FareRule;
import com.ridewave.fare.repository.FareRuleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final FareRuleRepository fareRuleRepository;

    @Override
    public void run(String... args) {
        if (fareRuleRepository.count() == 0) {
            fareRuleRepository.save(FareRule.builder()
                    .vehicleType("BIKE")
                    .baseFare(20.0)
                    .perKmRate(8.0)
                    .perMinuteRate(1.0)
                    .surgeMultiplier(1.0)
                    .build());

            fareRuleRepository.save(FareRule.builder()
                    .vehicleType("AUTO")
                    .baseFare(30.0)
                    .perKmRate(12.0)
                    .perMinuteRate(1.5)
                    .surgeMultiplier(1.0)
                    .build());

            fareRuleRepository.save(FareRule.builder()
                    .vehicleType("CAR")
                    .baseFare(50.0)
                    .perKmRate(18.0)
                    .perMinuteRate(2.0)
                    .surgeMultiplier(1.0)
                    .build());
        }
    }
}