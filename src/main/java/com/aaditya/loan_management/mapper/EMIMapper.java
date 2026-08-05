package com.aaditya.loan_management.mapper;

import com.aaditya.loan_management.dto.response.EMIResponse;
import com.aaditya.loan_management.entity.EMI;
import org.springframework.stereotype.Component;

    @Component
    public class EMIMapper {

        public EMIResponse toResponse(EMI emi) {

            return EMIResponse.builder()
                    .id(emi.getId())
                    .emiNumber(emi.getEmiNumber())
                    .dueDate(emi.getDueDate())
                    .emiAmount(emi.getEmiAmount())
                    .principalComponent(emi.getPrincipalComponent())
                    .interestComponent(emi.getInterestComponent())
                    .remainingPrincipal(emi.getRemainingPrincipal())
                    .emiStatus(emi.getEmiStatus())
                    .build();
        }

    }


