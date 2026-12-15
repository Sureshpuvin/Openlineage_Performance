# OpenLineage Performance Work

This repository brings together local performance and compatibility changes for Marquez and the
OpenLineage Hive hook. The two projects remain in separate directories:

- [`marquez/`](marquez/) — Marquez API query and OpenLineage ingestion changes.
- [`hive-hook/`](hive-hook/) — OpenLineage Hive hook build support for Cloudera CDP 7.3.2.

These are local development changes based on the upstream projects, not an official release.

## Marquez

The Marquez changes page job and dataset rows before aggregating facets and tags, and process
OpenLineage events on a bounded, configurable executor. Requests are rejected with HTTP `503` and
`Retry-After` when the queue is full. See [`marquez/README.local-changes.md`](marquez/README.local-changes.md)
for configuration and validation status.

## Hive hook and CDP

The Hive hook build can optionally compile against a directory containing Hive and Hadoop JARs
from the target CDP parcel. See [`hive-hook/README.local-changes.md`](hive-hook/README.local-changes.md)
for the CDP 7.3.2 component versions and build command. Use the exact parcel build installed on
your cluster.

## Upstream projects

- [Marquez](https://github.com/MarquezProject/marquez)
- [OpenLineage](https://github.com/OpenLineage/OpenLineage)

## Validation

The Marquez Java tests and the CDP-specific Hive build have not yet been run in this environment.
The Marquez throughput target also requires a representative load test against the intended
database and deployment.
