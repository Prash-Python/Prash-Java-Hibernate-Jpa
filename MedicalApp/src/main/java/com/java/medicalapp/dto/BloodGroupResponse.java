package com.java.medicalapp.dto;

import com.java.medicalapp.entity.type.BloodGroupType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class BloodGroupResponse {
    private BloodGroupType bloodGroupType;
    private Long count;
}
