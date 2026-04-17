package com.rkt.app.dto.responseDto.dashboardResponse;
import com.rkt.app.dto.requestDto.dashboardDto.AdminDashboardDto;
import com.rkt.app.dto.requestDto.dashboardDto.UserDashboardDto;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class DashboardResponseDto {
    private UserDashboardDto userDashboardDto;
    private AdminDashboardDto adminDashboardDto;
}
