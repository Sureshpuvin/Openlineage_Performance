# Marquez Performance Changes

This local Marquez fork contains performance-focused changes for namespace browsing and
OpenLineage event ingestion.

## Changes

- Paginate job and dataset rows before aggregating facets and tags, reducing database work for
  records outside the requested page.
- Process each OpenLineage event in one sequential asynchronous task using a configurable,
  bounded executor. Defaults are 8 worker threads and a queue capacity of 1,000.
- Return HTTP `503 Service Unavailable` with `Retry-After: 1` when the processing queue is full,
  allowing clients to retry instead of accepting unbounded work.
- Expose executor queue size and active worker count as metrics.
- Add regression tests for dataset facet pagination and queue saturation.

## Configuration

Configure the worker pool in `marquez.yml`:

```yaml
lineageExecutor:
  threads: 8
  queueCapacity: 1000
```

Tune these values to suit the deployment and database connection pool. A representative load test
is required to determine sustainable throughput; the 500+ events-per-second target has not yet been
verified.

## Validation status

Regression tests have been added but have not yet been run because Java is unavailable in the
development environment.
