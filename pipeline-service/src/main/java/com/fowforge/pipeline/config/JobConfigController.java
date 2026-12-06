package com.flowforge.pipeline.config;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/job-configs")
public class JobConfigController {

    private final JobConfigService service;

    public JobConfigController(JobConfigService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public JobConfig create(@Valid @RequestBody JobConfigRequest req) {
        return service.create(req);
    }

    @GetMapping
    public List<JobConfig> list(@RequestParam(required = false) String pipelineId) {
        return service.list(pipelineId);
    }

    @GetMapping("/{id}")
    public JobConfig get(@PathVariable Long id) {
        return service.get(id);
    }

    @PutMapping("/{id}")
    public JobConfig update(@PathVariable Long id, @Valid @RequestBody JobConfigRequest req) {
        return service.update(id, req);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
