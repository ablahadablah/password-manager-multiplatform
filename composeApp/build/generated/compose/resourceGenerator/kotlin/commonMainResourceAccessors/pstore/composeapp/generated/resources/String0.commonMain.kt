@file:OptIn(InternalResourceApi::class)

package pstore.composeapp.generated.resources

import kotlin.OptIn
import kotlin.String
import kotlin.collections.MutableMap
import org.jetbrains.compose.resources.InternalResourceApi
import org.jetbrains.compose.resources.ResourceItem
import org.jetbrains.compose.resources.StringResource

private const val MD: String = "composeResources/pstore.composeapp.generated.resources/"

internal val Res.string.app_name_label: StringResource by lazy {
      StringResource("string:app_name_label", "app_name_label", setOf(
        ResourceItem(setOf(), "${MD}values/strings.commonMain.cvr", 10, 46),
      ))
    }

internal val Res.string.cancel_label: StringResource by lazy {
      StringResource("string:cancel_label", "cancel_label", setOf(
        ResourceItem(setOf(), "${MD}values/strings.commonMain.cvr", 57, 28),
      ))
    }

internal val Res.string.confirm_delete_message: StringResource by lazy {
      StringResource("string:confirm_delete_message", "confirm_delete_message", setOf(
        ResourceItem(setOf(), "${MD}values/strings.commonMain.cvr", 86, 86),
      ))
    }

internal val Res.string.create_account_label: StringResource by lazy {
      StringResource("string:create_account_label", "create_account_label", setOf(
        ResourceItem(setOf(), "${MD}values/strings.commonMain.cvr", 173, 52),
      ))
    }

internal val Res.string.delete_label: StringResource by lazy {
      StringResource("string:delete_label", "delete_label", setOf(
        ResourceItem(setOf(), "${MD}values/strings.commonMain.cvr", 226, 28),
      ))
    }

internal val Res.string.edit_label: StringResource by lazy {
      StringResource("string:edit_label", "edit_label", setOf(
        ResourceItem(setOf(), "${MD}values/strings.commonMain.cvr", 255, 26),
      ))
    }

internal val Res.string.email_label: StringResource by lazy {
      StringResource("string:email_label", "email_label", setOf(
        ResourceItem(setOf(), "${MD}values/strings.commonMain.cvr", 282, 27),
      ))
    }

internal val Res.string.enter_master_password_label: StringResource by lazy {
      StringResource("string:enter_master_password_label", "enter_master_password_label", setOf(
        ResourceItem(setOf(), "${MD}values/strings.commonMain.cvr", 310, 43),
      ))
    }

internal val Res.string.hidden_password_label: StringResource by lazy {
      StringResource("string:hidden_password_label", "hidden_password_label", setOf(
        ResourceItem(setOf(), "${MD}values/strings.commonMain.cvr", 354, 41),
      ))
    }

internal val Res.string.master_password_label: StringResource by lazy {
      StringResource("string:master_password_label", "master_password_label", setOf(
        ResourceItem(setOf(), "${MD}values/strings.commonMain.cvr", 396, 57),
      ))
    }

internal val Res.string.no_passwords_label: StringResource by lazy {
      StringResource("string:no_passwords_label", "no_passwords_label", setOf(
        ResourceItem(setOf(), "${MD}values/strings.commonMain.cvr", 454, 74),
      ))
    }

internal val Res.string.password_label: StringResource by lazy {
      StringResource("string:password_label", "password_label", setOf(
        ResourceItem(setOf(), "${MD}values/strings.commonMain.cvr", 529, 34),
      ))
    }

internal val Res.string.search_password_label: StringResource by lazy {
      StringResource("string:search_password_label", "search_password_label", setOf(
        ResourceItem(setOf(), "${MD}values/strings.commonMain.cvr", 564, 53),
      ))
    }

internal val Res.string.signin_incorrect_credentials_error_text: StringResource by lazy {
      StringResource("string:signin_incorrect_credentials_error_text", "signin_incorrect_credentials_error_text", setOf(
        ResourceItem(setOf(), "${MD}values/strings.commonMain.cvr", 618, 111),
      ))
    }

internal val Res.string.signin_label_description: StringResource by lazy {
      StringResource("string:signin_label_description", "signin_label_description", setOf(
        ResourceItem(setOf(), "${MD}values/strings.commonMain.cvr", 730, 68),
      ))
    }

internal val Res.string.signup_label: StringResource by lazy {
      StringResource("string:signup_label", "signup_label", setOf(
        ResourceItem(setOf(), "${MD}values/strings.commonMain.cvr", 799, 32),
      ))
    }

internal val Res.string.title_label: StringResource by lazy {
      StringResource("string:title_label", "title_label", setOf(
        ResourceItem(setOf(), "${MD}values/strings.commonMain.cvr", 832, 27),
      ))
    }

internal val Res.string.username_label: StringResource by lazy {
      StringResource("string:username_label", "username_label", setOf(
        ResourceItem(setOf(), "${MD}values/strings.commonMain.cvr", 860, 34),
      ))
    }

@InternalResourceApi
internal fun _collectCommonMainString0Resources(map: MutableMap<String, StringResource>) {
  map.put("app_name_label", Res.string.app_name_label)
  map.put("cancel_label", Res.string.cancel_label)
  map.put("confirm_delete_message", Res.string.confirm_delete_message)
  map.put("create_account_label", Res.string.create_account_label)
  map.put("delete_label", Res.string.delete_label)
  map.put("edit_label", Res.string.edit_label)
  map.put("email_label", Res.string.email_label)
  map.put("enter_master_password_label", Res.string.enter_master_password_label)
  map.put("hidden_password_label", Res.string.hidden_password_label)
  map.put("master_password_label", Res.string.master_password_label)
  map.put("no_passwords_label", Res.string.no_passwords_label)
  map.put("password_label", Res.string.password_label)
  map.put("search_password_label", Res.string.search_password_label)
  map.put("signin_incorrect_credentials_error_text", Res.string.signin_incorrect_credentials_error_text)
  map.put("signin_label_description", Res.string.signin_label_description)
  map.put("signup_label", Res.string.signup_label)
  map.put("title_label", Res.string.title_label)
  map.put("username_label", Res.string.username_label)
}
