package baker.lee.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import java.util.concurrent.Future;

import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.AsyncResult;
import org.springframework.stereotype.Service;

@Service
public class AsyncExampleService {

    private static final Logger log = LoggerFactory.getLogger(AsyncExampleService.class);

    @Async("appTaskExecutor")
    public void runAsyncJob(String requestId) {
        MDC.put("requestId", requestId);
        try {
            log.info("async job started");
            // do work
            log.info("async job finished");
        } finally {
            MDC.remove("requestId");
        }
    }

    @Async("appTaskExecutor")
    public Future<String> runAsyncJobWithResult(String requestId) {
        MDC.put("requestId", requestId);
        try {
            log.info("async job started");
            // do work
            log.info("async job finished");
            return new AsyncResult<>("OK");
        } finally {
            MDC.remove("requestId");
        }
    }
}
