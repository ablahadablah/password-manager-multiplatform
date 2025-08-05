package org.regrv.pstore.data.db

import org.regrv.pstore.db.AppDatabase


class PasswordDatabase(driverFactory: DatabaseDriverFactory) {
    val database = AppDatabase(driverFactory.createDriver())
}