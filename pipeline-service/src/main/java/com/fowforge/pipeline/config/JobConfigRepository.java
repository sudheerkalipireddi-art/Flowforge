package com.flowforge.pipeline.config;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface JobConfigRepository extends JpaRepository<JobConfig, Long> {
    List<JobConfig> findByPipelineId(String pipelineId);
}
