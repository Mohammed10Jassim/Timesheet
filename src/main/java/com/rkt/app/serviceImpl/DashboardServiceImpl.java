package com.rkt.app.serviceImpl;

import com.rkt.app.dto.requestDto.dashboardDto.AdminDashboardDto;
import com.rkt.app.dto.requestDto.dashboardDto.UserDashboardDto;
import com.rkt.app.dto.requestDto.dashboardDto.WeeklyHoursDto;
import com.rkt.app.dto.responseDto.dashboardResponse.DashboardResponseDto;
import com.rkt.app.entity.UserEntity;
import com.rkt.app.repository.*;
import com.rkt.app.service.DashboardService;
import com.rkt.app.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DashboardServiceImpl implements DashboardService {

    private final TaskRepository taskRepository;
    private final EmployeeRepository employeeRepository;
    private final ProjectRepository projectRepository;
    private final AppraisalFormRepository appraisalFormRepository;
    private final AssetRepository assetRepository;
    private final UserService userService;

    @Override
    public DashboardResponseDto getDashboardData() {

        UserEntity user = userService.getUserByToken();
        Long userId = user.getId();

        LocalDate today = LocalDate.now();
        int month = today.getMonthValue();
        int year = today.getYear();

        //Assets, Projects,Rating,WorkingHours
        Long myAssets = Optional.ofNullable(assetRepository.countSuccessfulAssets(userId)).orElse(0L);
        Long myProjects = Optional.ofNullable(projectRepository.countActiveProjectsForUser(userId)).orElse(0L);
        Double avgRating = Optional.ofNullable(appraisalFormRepository.getMonthlyAverageRating(userId,month,year)).orElse(0.0);
        
        WeeklyHoursDto weeklyHoursDto = buildWeeklyHours(userId);

        UserDashboardDto userDashboardDto = UserDashboardDto.builder()
                .myAssets(myAssets)
                .myProjects(myProjects)
                .myMonthlyFeedbackAverage(Math.round(avgRating * 100.0) / 100.0)
                .weeklyHoursDto(weeklyHoursDto)
                .build();

        boolean isAdmin = user.getSetOfRoles().stream().anyMatch(role -> role.getRole().equals("ADMINISTRATOR"));

        AdminDashboardDto adminDashboardDto = null;

        if(isAdmin){
            adminDashboardDto = AdminDashboardDto.builder()
                    .totalEmployees(Optional.ofNullable(employeeRepository.countAllEmployee()).orElse(0L))
                    .totalActiveProjects(Optional.ofNullable(projectRepository.countAllActiveProjects()).orElse(0L))
                    .build();
        }

        return DashboardResponseDto.builder()
                .userDashboardDto(userDashboardDto)
                .adminDashboardDto(adminDashboardDto)
                .build();
    }


    private WeeklyHoursDto buildWeeklyHours(Long userId) {

        LocalDate today = LocalDate.now();

        LocalDate monday = today.with(DayOfWeek.MONDAY);
        LocalDate saturday = monday.plusDays(5);

        List<Object[]> results =
                taskRepository.findWeeklyMinutes(userId, monday, saturday);

        Map<LocalDate, Integer> minutesMap = new HashMap<>();

        for (Object[] row : results) {

            LocalDate date = ((java.sql.Date) row[0]).toLocalDate();
            Integer minutes = ((Number) row[1]).intValue();

            minutesMap.put(date, minutes);
        }

        double totalMinutes = 0;

        double mon = getHours(minutesMap, monday);
        double tue = getHours(minutesMap, monday.plusDays(1));
        double wed = getHours(minutesMap, monday.plusDays(2));
        double thu = getHours(minutesMap, monday.plusDays(3));
        double fri = getHours(minutesMap, monday.plusDays(4));
        double sat = getHours(minutesMap, monday.plusDays(5));

        totalMinutes = mon + tue + wed + thu + fri + sat;

        return WeeklyHoursDto.builder()
                .monday(mon)
                .tuesday(tue)
                .wednesday(wed)
                .thursday(thu)
                .friday(fri)
                .saturday(sat)
                .totalHours(totalMinutes)
                .build();
    }

    private double getHours(Map<LocalDate, Integer> map, LocalDate date) {
        int minutes = map.getOrDefault(date, 0);
        return Math.round((minutes / 60.0) * 100.0) / 100.0;
    }

}
