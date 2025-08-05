package org.regrv.pstore.db

import kotlin.Long
import kotlin.String

public data class Password_record(
  public val id: String,
  public val url: String,
  public val username: String,
  public val password: String,
  public val time_created: Long,
  public val time_password_changed: Long,
  public val time_last_used: Long,
  public val deleted_time: Long,
  public val time_last_synced: Long,
)
