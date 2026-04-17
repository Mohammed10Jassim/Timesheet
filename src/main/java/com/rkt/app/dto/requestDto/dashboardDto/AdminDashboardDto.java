package com.rkt.app.dto.requestDto.dashboardDto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AdminDashboardDto {

    private long totalEmployees;
    private long totalActiveProjects;
}
