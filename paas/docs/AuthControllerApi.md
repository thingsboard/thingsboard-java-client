# AuthControllerApi

`ThingsboardClient` methods:

> Every method that takes input also has a request-object overload — `<method>(<Method>Args args)`,
> built via `<Method>Args.builder()...build()`. The `*Args` classes are nested in `ThingsboardApi`,
> e.g. `import org.thingsboard.client.api.ThingsboardApi.SaveDeviceArgs;`. Prefer that overload in
> new code: adding an optional parameter to an endpoint changes the flat signatures documented
> below, but only adds a builder field to `*Args`.

```
JwtPair activateUser(@Nonnull ActivateUserRequest activateUserRequest, @Nullable Boolean sendActivationMail) // Activate User
JwtPair changePassword(@Nonnull ChangePasswordRequest changePasswordRequest) // Change password for current User (changePassword)
Object checkActivateToken(@Nonnull String activateToken) // Check Activate User Token (checkActivateToken)
Object checkResetToken(@Nonnull String resetToken) // Check password reset token (checkResetToken)
void deleteCurrentUser() // Delete current User account (deleteCurrentUser)
User getUser() // Get current User (getUser)
UserPasswordPolicy getUserPasswordPolicy() // Get the current User password policy (getUserPasswordPolicy)
void logout() // Logout (logout)
void requestCurrentUserDeletion() // Request current User account deletion (requestCurrentUserDeletion)
void requestResetPasswordByEmail(@Nonnull ResetPasswordEmailRequest resetPasswordEmailRequest) // Request reset password email (requestResetPasswordByEmail)
void resetPassword(@Nonnull ResetPasswordRequest resetPasswordRequest) // Reset password (resetPassword)
```


## activateUser

```
JwtPair activateUser(@Nonnull ActivateUserRequest activateUserRequest, @Nullable Boolean sendActivationMail)
```

**POST** `/api/noauth/activate`

Activate User

Checks the activation token and updates corresponding user password in the database. Now the user may start using his password to login. The response already contains the [JWT](https://jwt.io) activation and refresh tokens, to simplify the user activation flow and avoid asking user to input password again after activation. If token is valid, returns the object that contains [JWT](https://jwt.io/) access and refresh tokens. If token is not valid, returns '400 Bad Request'.


### Parameters

| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **activateUserRequest** | **ActivateUserRequest** |  | |
| **sendActivationMail** | **Boolean** |  | [optional] [default to true] |

### Return type

**JwtPair**


## changePassword

```
JwtPair changePassword(@Nonnull ChangePasswordRequest changePasswordRequest)
```

**POST** `/api/auth/changePassword`

Change password for current User (changePassword)

Change the password for the User which credentials are used to perform this REST API call. Be aware that previously generated [JWT](https://jwt.io/) tokens will be still valid until they expire.


### Parameters

| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **changePasswordRequest** | **ChangePasswordRequest** |  | |

### Return type

**JwtPair**


## checkActivateToken

```
Object checkActivateToken(@Nonnull String activateToken)
```

**GET** `/api/noauth/activate`

Check Activate User Token (checkActivateToken)

Checks the activation token and forwards user to 'Create Password' page. If token is valid, returns '303 See Other' (redirect) response code with the correct address of 'Create Password' page and same 'activateToken' specified in the URL parameters. If token is not valid, returns '409 Conflict'. If token is expired, redirects to error page.


### Parameters

| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **activateToken** | **String** | The activate token string. | |

### Return type

**Object**


## checkResetToken

```
Object checkResetToken(@Nonnull String resetToken)
```

**GET** `/api/noauth/resetPassword`

Check password reset token (checkResetToken)

Checks the password reset token and forwards user to 'Reset Password' page. If token is valid, returns '303 See Other' (redirect) response code with the correct address of 'Reset Password' page and same 'resetToken' specified in the URL parameters. If token is not valid, returns '409 Conflict'. If token is expired, redirects to error page.


### Parameters

| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **resetToken** | **String** | The reset token string. | |

### Return type

**Object**


## deleteCurrentUser

```
void deleteCurrentUser()
```

**DELETE** `/api/auth/user`

Delete current User account (deleteCurrentUser)

Deletes the User which credentials are used to perform this REST API call, its credentials and all the relations (from and to the User). Requires the 'WRITE' permission for the 'PROFILE' resource. Not available for system administrators, public users and API key authentication. The last active tenant administrator of the tenant can not be deleted.

### Return type

null (empty response body)


## getUser

```
User getUser()
```

**GET** `/api/auth/user`

Get current User (getUser)

Get the information about the User which credentials are used to perform this REST API call.

### Return type

**User**


## getUserPasswordPolicy

```
UserPasswordPolicy getUserPasswordPolicy()
```

**GET** `/api/noauth/userPasswordPolicy`

Get the current User password policy (getUserPasswordPolicy)

API call to get the password policy for the password validation form(s).

### Return type

**UserPasswordPolicy**


## logout

```
void logout()
```

**POST** `/api/auth/logout`

Logout (logout)

Special API call to record the 'logout' of the user to the Audit Logs. Since platform uses [JWT](https://jwt.io/), the actual logout is the procedure of clearing the [JWT](https://jwt.io/) token on the client side. 

### Return type

null (empty response body)


## requestCurrentUserDeletion

```
void requestCurrentUserDeletion()
```

**POST** `/api/auth/user/deletionRequest`

Request current User account deletion (requestCurrentUserDeletion)

Sends the account deletion request notification on behalf of the User which credentials are used to perform this REST API call. The recipients are the administrators of the User's customer. If there are none, the parent customers are checked, and then the tenant administrators are notified. Available only for users without the 'WRITE' permission for the 'PROFILE' resource, who can not delete the account on their own. Not available for system administrators, public users and API key authentication.

### Return type

null (empty response body)


## requestResetPasswordByEmail

```
void requestResetPasswordByEmail(@Nonnull ResetPasswordEmailRequest resetPasswordEmailRequest)
```

**POST** `/api/noauth/resetPasswordByEmail`

Request reset password email (requestResetPasswordByEmail)

Request to send the reset password email if the user with specified email address is present in the database. Always return '200 OK' status for security purposes.


### Parameters

| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **resetPasswordEmailRequest** | **ResetPasswordEmailRequest** |  | |

### Return type

null (empty response body)


## resetPassword

```
void resetPassword(@Nonnull ResetPasswordRequest resetPasswordRequest)
```

**POST** `/api/noauth/resetPassword`

Reset password (resetPassword)

Checks the password reset token and updates the password. If token is not valid, returns '400 Bad Request'.


### Parameters

| Name | Type | Description  | Notes |
|------------- | ------------- | ------------- | -------------|
| **resetPasswordRequest** | **ResetPasswordRequest** |  | |

### Return type

null (empty response body)

