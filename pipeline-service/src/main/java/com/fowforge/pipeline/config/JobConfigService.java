package com.flowforge.pipeline.config;

import com.flowforge.pipeline.common.NotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class JobConfigService {

    private final JobConfigRepository repository;

    public JobConfigService(JobConfigRepository repository) {
        this.repository = repository;
    }

    @Transactional
    public JobConfig create(JobConfigRequest req) {
        JobConfig c = new JobConfig();
        apply(c, req);
        return repository.save(c);
    }

    @Transactional(readOnly = true)
    public List<JobConfig> list(String pipelineId) {
        return pipelineId == null ? repository.findAll() : repository.findByPipelineId(pipelineId);
    }

    @Transactional(readOnly = true)
    public JobConfig get(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new NotFoundException("JobConfig " + id + " not found"));
    }

    @Transactional
    public JobConfig update(Long id, JobConfigRequest req) {
        JobConfig c = get(id);
        apply(c, req);
        c.setVersion(c.getVersion() + 1);
        c.touch();
        // TODO: write an audit-trail entry (who changed what)
        return repository.save(c);
    }

    @Transactional
    public void delete(Long id) {
        repository.delete(get(id));
    }

    private void apply(JobConfig c, JobConfigRequest req) {
        c.setName(req.name());
        c.setPipelineId(req.pipelineId());
        c.setCommand(req.command());
        c.setTimeoutSeconds(req.timeoutSeconds());
        c.setMaxRetries(req.maxRetries());
    }
}
