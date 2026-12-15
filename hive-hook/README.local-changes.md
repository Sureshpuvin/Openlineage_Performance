# OpenLineage Hive Hook: CDP Compatibility

This local OpenLineage fork adds an option to compile the Hive hook against the Hive and Hadoop
JARs supplied by a Cloudera Runtime parcel.

## Target runtime

For the base CDP Private Cloud Base 7.3.2 release, Cloudera lists:

- Apache Hive `3.1.3000.7.3.2.0-957`
- Apache Hadoop `3.4.2.7.3.2.0-957`

Use the matching component build installed on the cluster. The hook needs the parcel's Hive
`hive-exec`, `hive-service`, `hive-common`, and `hive-metastore` JARs, plus `hadoop-common` and
their matching transitive client JARs. Do not mix artifacts from different parcel builds.

See [Cloudera Runtime component versions](https://docs.cloudera.com/cdp-private-cloud-base/7.3.2/private-release-notes/topics/rt-runtime-component-versions_732.html).

## Build

From `integration/hive`, stage the cluster's matching JARs in a local directory and pass that
directory to the Hive project Gradle wrapper:

```powershell
.\gradlew.bat :hive-openlineage-hook:shadowJar '-PcdpHiveClasspathDir=C:\path\to\cdp-jars'
```

The supplied JARs are used only as compile-time dependencies; they are not bundled into the hook.
Without `cdpHiveClasspathDir`, the existing Apache Hive and Hadoop dependency configuration is
used.

## Validation status

The CDP-specific build has not yet been run. It requires Java and the matching CDP JARs.
