package com.company.ems.util;


import com.company.ems.repository.EmployeeRepository;
import org.springframework.data.domain.PageRequest;

import org.springframework.stereotype.Component;

import java.time.Year;
import java.util.Optional;

@Component
public class CodeGenerator {

    private final EmployeeRepository employeeRepository;
    private static final int SEQUENCE_LENGTH = 3;
    public CodeGenerator(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    public synchronized String generate(){
        String prefix = "E" + Year.now().getValue();

        Optional<String> lastCode = employeeRepository
                .findLatestCodesByPrefix(prefix, PageRequest.of(0, 1))
                .stream().findFirst();

        int nextSequence = lastCode
                .map(code -> Integer.parseInt(code.substring(prefix.length())) + 1)
                .orElse(1);

        return prefix + String.format("%0" + SEQUENCE_LENGTH + "d", nextSequence);
    }
}


