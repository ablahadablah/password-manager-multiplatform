package org.regrv.pstore.di

import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module
import org.regrv.pstore.data.db.DatabaseDriverFactory
import org.regrv.pstore.data.db.PasswordDatabase
import org.regrv.pstore.data.db.PasswordRecordRepository
import org.regrv.pstore.data.storage.AppDataStore
import org.regrv.pstore.domain.encryption.KeysManager
import org.regrv.pstore.domain.encryption.PasswordCipher
import org.regrv.pstore.domain.usecase.ImportUseCase
import org.regrv.pstore.domain.usecase.VerifyMasterPasswordUseCase
import org.regrv.pstore.viewmodel.AuthViewModel
import org.regrv.pstore.viewmodel.password.EditPasswordViewModel
import org.regrv.pstore.viewmodel.password.PasswordDetailsViewModel
import org.regrv.pstore.viewmodel.password.PasswordsListViewModel

val mainModule = module {
    single { KeysManager() }
    single { PasswordCipher(get()) }

    single { PasswordDatabase(DatabaseDriverFactory(androidContext())) }
    single { PasswordRecordRepository(get(), get()) }

    factory { VerifyMasterPasswordUseCase(get(), get(), get()) }
    factory { ImportUseCase(get()) }

    single { AppDataStore(androidContext()) }

    viewModelOf(::AuthViewModel)
    viewModelOf(::EditPasswordViewModel)
    viewModelOf(::PasswordDetailsViewModel)
    viewModelOf(::PasswordsListViewModel)
}