/*
 * Copyright 2018-2023 contributors to the Marquez project
 * SPDX-License-Identifier: Apache-2.0
 */

package marquez;

import com.fasterxml.jackson.annotation.JsonProperty;
import javax.validation.constraints.Min;
import lombok.Getter;

@Getter
public class LineageExecutorConfig {
  @Min(1)
  @JsonProperty
  private int threads = 8;

  @Min(1)
  @JsonProperty
  private int queueCapacity = 1000;
}
