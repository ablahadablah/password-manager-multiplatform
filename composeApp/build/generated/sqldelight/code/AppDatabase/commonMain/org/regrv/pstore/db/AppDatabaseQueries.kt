package org.regrv.pstore.db

import app.cash.sqldelight.Query
import app.cash.sqldelight.TransacterImpl
import app.cash.sqldelight.db.QueryResult
import app.cash.sqldelight.db.SqlCursor
import app.cash.sqldelight.db.SqlDriver
import kotlin.Any
import kotlin.Long
import kotlin.String

public class AppDatabaseQueries(
  driver: SqlDriver,
) : TransacterImpl(driver) {
  public fun <T : Any> selectAllPasswordsInfo(mapper: (
    id: String,
    url: String,
    username: String,
    password: String,
    time_created: Long,
    time_password_changed: Long,
    time_last_used: Long,
    deleted_time: Long,
    time_last_synced: Long,
  ) -> T): Query<T> = Query(589_456_396, arrayOf("password_record"), driver, "AppDatabase.sq",
      "selectAllPasswordsInfo",
      "SELECT password_record.id, password_record.url, password_record.username, password_record.password, password_record.time_created, password_record.time_password_changed, password_record.time_last_used, password_record.deleted_time, password_record.time_last_synced FROM password_record WHERE deleted_time = 0") {
      cursor ->
    mapper(
      cursor.getString(0)!!,
      cursor.getString(1)!!,
      cursor.getString(2)!!,
      cursor.getString(3)!!,
      cursor.getLong(4)!!,
      cursor.getLong(5)!!,
      cursor.getLong(6)!!,
      cursor.getLong(7)!!,
      cursor.getLong(8)!!
    )
  }

  public fun selectAllPasswordsInfo(): Query<Password_record> = selectAllPasswordsInfo { id, url,
      username, password, time_created, time_password_changed, time_last_used, deleted_time,
      time_last_synced ->
    Password_record(
      id,
      url,
      username,
      password,
      time_created,
      time_password_changed,
      time_last_used,
      deleted_time,
      time_last_synced
    )
  }

  public fun <T : Any> selectUnsyncedPasswords(time_last_synced: Long, mapper: (
    id: String,
    url: String,
    username: String,
    password: String,
    time_created: Long,
    time_password_changed: Long,
    time_last_used: Long,
    deleted_time: Long,
    time_last_synced: Long,
  ) -> T): Query<T> = SelectUnsyncedPasswordsQuery(time_last_synced) { cursor ->
    mapper(
      cursor.getString(0)!!,
      cursor.getString(1)!!,
      cursor.getString(2)!!,
      cursor.getString(3)!!,
      cursor.getLong(4)!!,
      cursor.getLong(5)!!,
      cursor.getLong(6)!!,
      cursor.getLong(7)!!,
      cursor.getLong(8)!!
    )
  }

  public fun selectUnsyncedPasswords(time_last_synced: Long): Query<Password_record> =
      selectUnsyncedPasswords(time_last_synced) { id, url, username, password, time_created,
      time_password_changed, time_last_used, deleted_time, time_last_synced_ ->
    Password_record(
      id,
      url,
      username,
      password,
      time_created,
      time_password_changed,
      time_last_used,
      deleted_time,
      time_last_synced_
    )
  }

  public fun <T : Any> findById(id: String, mapper: (
    id: String,
    url: String,
    username: String,
    password: String,
    time_created: Long,
    time_password_changed: Long,
    time_last_used: Long,
    deleted_time: Long,
    time_last_synced: Long,
  ) -> T): Query<T> = FindByIdQuery(id) { cursor ->
    mapper(
      cursor.getString(0)!!,
      cursor.getString(1)!!,
      cursor.getString(2)!!,
      cursor.getString(3)!!,
      cursor.getLong(4)!!,
      cursor.getLong(5)!!,
      cursor.getLong(6)!!,
      cursor.getLong(7)!!,
      cursor.getLong(8)!!
    )
  }

  public fun findById(id: String): Query<Password_record> = findById(id) { id_, url, username,
      password, time_created, time_password_changed, time_last_used, deleted_time,
      time_last_synced ->
    Password_record(
      id_,
      url,
      username,
      password,
      time_created,
      time_password_changed,
      time_last_used,
      deleted_time,
      time_last_synced
    )
  }

  public fun <T : Any> selectAllByString(string: String, mapper: (
    id: String,
    url: String,
    username: String,
    password: String,
    time_created: Long,
    time_password_changed: Long,
    time_last_used: Long,
    deleted_time: Long,
    time_last_synced: Long,
  ) -> T): Query<T> = SelectAllByStringQuery(string) { cursor ->
    mapper(
      cursor.getString(0)!!,
      cursor.getString(1)!!,
      cursor.getString(2)!!,
      cursor.getString(3)!!,
      cursor.getLong(4)!!,
      cursor.getLong(5)!!,
      cursor.getLong(6)!!,
      cursor.getLong(7)!!,
      cursor.getLong(8)!!
    )
  }

  public fun selectAllByString(string: String): Query<Password_record> = selectAllByString(string) {
      id, url, username, password, time_created, time_password_changed, time_last_used,
      deleted_time, time_last_synced ->
    Password_record(
      id,
      url,
      username,
      password,
      time_created,
      time_password_changed,
      time_last_used,
      deleted_time,
      time_last_synced
    )
  }

  /**
   * @return The number of rows updated.
   */
  public fun updatePassword(
    id: String,
    url: String,
    username: String,
    password: String,
    time_created: Long,
    time_password_changed: Long,
    time_last_used: Long,
    deleted_time: Long,
  ): QueryResult<Long> {
    val result = driver.execute(-72_097_137, """
        |INSERT OR REPLACE INTO password_record(
        |id, url, username, password, time_created, time_password_changed, time_last_used, deleted_time)
        |VALUES (?, ?, ?, ?, ?, ?, ?, ?)
        """.trimMargin(), 8) {
          bindString(0, id)
          bindString(1, url)
          bindString(2, username)
          bindString(3, password)
          bindLong(4, time_created)
          bindLong(5, time_password_changed)
          bindLong(6, time_last_used)
          bindLong(7, deleted_time)
        }
    notifyQueries(-72_097_137) { emit ->
      emit("password_record")
    }
    return result
  }

  /**
   * @return The number of rows updated.
   */
  public fun removePassword(dt: Long, id: String): QueryResult<Long> {
    val result = driver.execute(1_758_246_730,
        """UPDATE password_record SET deleted_time = ? WHERE id = ?""", 2) {
          bindLong(0, dt)
          bindString(1, id)
        }
    notifyQueries(1_758_246_730) { emit ->
      emit("password_record")
    }
    return result
  }

  /**
   * @return The number of rows updated.
   */
  public fun purgePasswords(dt: Long): QueryResult<Long> {
    val result = driver.execute(1_215_266_008,
        """DELETE FROM password_record WHERE deleted_time < ?""", 1) {
          bindLong(0, dt)
        }
    notifyQueries(1_215_266_008) { emit ->
      emit("password_record")
    }
    return result
  }

  private inner class SelectUnsyncedPasswordsQuery<out T : Any>(
    public val time_last_synced: Long,
    mapper: (SqlCursor) -> T,
  ) : Query<T>(mapper) {
    override fun addListener(listener: Query.Listener) {
      driver.addListener("password_record", listener = listener)
    }

    override fun removeListener(listener: Query.Listener) {
      driver.removeListener("password_record", listener = listener)
    }

    override fun <R> execute(mapper: (SqlCursor) -> QueryResult<R>): QueryResult<R> =
        driver.executeQuery(-1_871_110_946,
        """SELECT password_record.id, password_record.url, password_record.username, password_record.password, password_record.time_created, password_record.time_password_changed, password_record.time_last_used, password_record.deleted_time, password_record.time_last_synced FROM password_record WHERE time_last_synced < ?""",
        mapper, 1) {
      bindLong(0, time_last_synced)
    }

    override fun toString(): String = "AppDatabase.sq:selectUnsyncedPasswords"
  }

  private inner class FindByIdQuery<out T : Any>(
    public val id: String,
    mapper: (SqlCursor) -> T,
  ) : Query<T>(mapper) {
    override fun addListener(listener: Query.Listener) {
      driver.addListener("password_record", listener = listener)
    }

    override fun removeListener(listener: Query.Listener) {
      driver.removeListener("password_record", listener = listener)
    }

    override fun <R> execute(mapper: (SqlCursor) -> QueryResult<R>): QueryResult<R> =
        driver.executeQuery(-793_032_330,
        """SELECT password_record.id, password_record.url, password_record.username, password_record.password, password_record.time_created, password_record.time_password_changed, password_record.time_last_used, password_record.deleted_time, password_record.time_last_synced FROM password_record WHERE id = ?""",
        mapper, 1) {
      bindString(0, id)
    }

    override fun toString(): String = "AppDatabase.sq:findById"
  }

  private inner class SelectAllByStringQuery<out T : Any>(
    public val string: String,
    mapper: (SqlCursor) -> T,
  ) : Query<T>(mapper) {
    override fun addListener(listener: Query.Listener) {
      driver.addListener("password_record", listener = listener)
    }

    override fun removeListener(listener: Query.Listener) {
      driver.removeListener("password_record", listener = listener)
    }

    override fun <R> execute(mapper: (SqlCursor) -> QueryResult<R>): QueryResult<R> =
        driver.executeQuery(-1_697_971_838,
        """SELECT password_record.id, password_record.url, password_record.username, password_record.password, password_record.time_created, password_record.time_password_changed, password_record.time_last_used, password_record.deleted_time, password_record.time_last_synced FROM password_record WHERE deleted_time = 0 AND (url LIKE ('%' || ? || '%') OR username LIKE ('%' || ? || '%'))""",
        mapper, 2) {
      bindString(0, string)
      bindString(1, string)
    }

    override fun toString(): String = "AppDatabase.sq:selectAllByString"
  }
}
