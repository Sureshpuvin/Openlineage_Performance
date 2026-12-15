# OpenLineage Hive Hook

The OpenLineage Hive Agent uses jvm instrumentation to emit OpenLineage metadata.

Please refer to [https://openlineage.io/docs/integrations/hive/](https://openlineage.io/docs/integrations/hive/)
for more details.

## Building against Cloudera CDP 7.3.2

The default build uses Apache Hive 3.1.3 and Hadoop 2.10.2. To compile against CDP, stage the
matching Hive and Hadoop JARs from the installed Cloudera Runtime parcel in one local directory.
The hook directly uses `hive-exec`, `hive-service`, and `hadoop-common`; its compile classpath also
needs matching Hive dependencies such as `hive-common` and `hive-metastore`. Using the parcel's
Hive and Hadoop client classpath avoids mixing patched CDP JARs with upstream Apache versions.

For the base CDP 7.3.2 runtime, Cloudera lists Hive `3.1.3000.7.3.2.0-957` and Hadoop
`3.4.2.7.3.2.0-957`. Use the exact component build installed on your cluster if it differs.
See [Cloudera Runtime component versions](https://docs.cloudera.com/cdp-private-cloud-base/7.3.2/private-release-notes/topics/rt-runtime-component-versions_732.html).

The core artifacts are `hive-exec`, `hive-service`, `hive-common`, `hive-metastore`, and
`hadoop-common`, all from that same parcel. Include their matching transitive Hive and Hadoop
client JARs as well; the names above are not a complete standalone runtime classpath.

From `integration/hive`, build the hook with the directory containing the CDP JARs:

```powershell
.\gradlew.bat :hive-openlineage-hook:shadowJar '-PcdpHiveClasspathDir=C:\cloudera\cdp-7.3.2.0-957\jars'
```

The CDP JARs are used only for compilation and are not bundled into the hook; Hive supplies them
when loading the hook on the cluster. Omit `cdpHiveClasspathDir` to use the normal Apache
dependencies.

Quick Links:
* [Installation](https://openlineage.io/docs/integrations/hive/installation)
* [Configuration](https://openlineage.io/docs/integrations/spark/configuration)

----
SPDX-License-Identifier: Apache-2.0\
Copyright 2018-2026 contributors to the OpenLineage project