package com.rkt.app.repository;

import com.rkt.app.entity.CustomerEntity;
import com.rkt.app.entity.ProjectEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProjectRepository extends JpaRepository<ProjectEntity, Long> {
    @Query(value = """
                select p.project_name
                from projects p
                where p.id = ?1
            """, nativeQuery = true)
    String getProjectNameByProjectId(long projectId);

    boolean existsByCustomerEntity(CustomerEntity customerEntity);

    @Query(value = """
            select count(*)
            from projects p
            where p.active = 1
    """,nativeQuery = true)
    Long countAllActiveProjects();

    @Query(value="""
            select count(*)
            from user_assigned_project uap
            join projects p on p.id = uap.project_id
            where uap.user_id = :userId
            and p.active = 1
    """,nativeQuery = true)
    Long countActiveProjectsForUser(@Param("userId") Long userId);
}
