package com.rkt.app.dto.requestDto.dashboardDto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserDashboardDto {

    private long myAssets;
    private double myMonthlyFeedbackAverage;
    private long myProjects;
    private WeeklyHoursDto weeklyHoursDto;
}
