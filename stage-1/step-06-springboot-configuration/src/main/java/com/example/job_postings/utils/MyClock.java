package com.example.job_postings.utils;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Clock;

@Configuration
public class MyClock {
    @Bean
    public Clock clock () { return Clock.systemUTC(); }
}
