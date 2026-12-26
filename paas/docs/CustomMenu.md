
# CustomMenu

`org.thingsboard.client.model.CustomMenu`

## Properties

| Name | Type | Description | Notes |
|------------ | ------------- | ------------- | -------------|
| **id** | **CustomMenuId** |  | [optional] |
| **createdTime** | **Long** | Entity creation timestamp in milliseconds since Unix epoch | [optional] [readonly] |
| **tenantId** | **TenantId** | JSON object with Tenant Id that owns the menu. | [optional] [readonly] |
| **customerId** | **CustomerId** | JSON object with Customer Id that owns the menu. | [optional] [readonly] |
| **name** | **String** | Custom menu name | |
| **scope** | **CMScope** | Custom menu scope. Possible values: SYSTEM, TENANT, CUSTOMER | |
| **assigneeType** | **CMAssigneeType** | Custom menu assignee type. Possible values are: All (all users of specified scope), CUSTOMERS (specified customers), USERS (specified list of users), NO_ASSIGN (no assignees), USER_GROUPS (user groups) | |
| **userGroupNames** | **List\<String\>** | User group names menu is applied to | [optional] |
| **config** | **CustomMenuConfig** | Custom menu configuration | [optional] |



## Referenced Types

> **EntityId types** (`AdminSettingsId`, `AgentAppEventId`, `AgentAppProfileId`, `AgentAppUnitId`, `AgentApplicationId`, `AgentBulkActionId`, `AgentId`, `AgentProfileId`, `AiModelId`, `AlarmId`, `ApiKeyId`, `ApiUsageStateId`, `AssetId`, `AssetProfileId`, `BillingCustomerId`, `BlobEntityId`, `CalculatedFieldId`, `ConverterId`, `CouponId`, `CustomerId`, `DashboardId`, `DeviceId`, `DeviceProfileId`, `DomainId`, `EdgeId`, `EntityGroupId`, `EntityViewId`, `GroupPermissionId`, `IntegrationId`, `JobId`, `MobileAppBundleId`, `MobileAppId`, `NotificationId`, `NotificationRequestId`, `NotificationRuleId`, `NotificationTargetId`, `NotificationTemplateId`, `OAuth2ClientId`, `OtaPackageId`, `ProductId`, `QueueId`, `QueueStatsId`, `ReportId`, `ReportTemplateId`, `RoleId`, `RpcId`, `RuleChainId`, `RuleNodeId`, `SchedulerEventId`, `SecretId`, `SubscriptionAddonId`, `SubscriptionId`, `SubscriptionPlanId`, `TbResourceId`, `TenantId`, `TenantProfileId`, `UserId`, `WidgetTypeId`, `WidgetsBundleId`, etc.): `{entityType: EntityType, id: UUID}` — all EntityId subtypes share this structure.

#### CustomMenuId
| Name | Type | Description | Notes |
|------|------|-------------|-------|
| id | UUID | string |  |

#### CMScope (enum)
`SYSTEM` | `TENANT` | `CUSTOMER`

#### CMAssigneeType (enum)
`NO_ASSIGN` | `ALL` | `CUSTOMERS` | `USERS` | `USER_GROUPS`

#### CustomMenuConfig
| Name | Type | Description | Notes |
|------|------|-------------|-------|
| items | List<MenuItem> |  | [optional] |

#### MenuItem
| Name | Type | Description | Notes |
|------|------|-------------|-------|
| pages | List<DefaultMenuItemAllOfPages> |  | [optional] |
| type | MenuItemType | Menu item type |  |
| visible | Boolean |  | [optional] |

#### CustomMenuItem  *(extends MenuItem, type=`CUSTOM`)*
| Name | Type | Description | Notes |
|------|------|-------------|-------|
| name | String | Name of the menu item |  |
| icon | String | URL of the menu item icon. Overrides 'materialIcon' | [optional] |
| menuItemType | CMItemType | Type of menu item (LINK or SECTION). LINK type means item has no child items, SECTION type should have at least one child |  |
| linkType | CMItemLinkType | Type of menu item (URL or DASHBOARD) | [optional] |
| dashboardId | String | Id of the Dashboard to open, when user clicks the menu item | [optional] |
| hideDashboardToolbar | Boolean | Hide the dashboard toolbar | [optional] |
| url | String | URL to open in the iframe, when user clicks the menu item | [optional] |
| setAccessToken | Boolean | Set the access token of the current user to a new dashboard | [optional] |
| visible | Boolean | Mark if menu item is visible for user | [optional] |
| pages | List<CustomMenuItemAllOfPages> | List of child menu items: built-in and custom pages may be mixed | [optional] |

#### DefaultMenuItem  *(extends MenuItem, type=`DEFAULT`)*
| Name | Type | Description | Notes |
|------|------|-------------|-------|
| id | String | Unique identifier for predefined menu items | [optional] [readonly] |
| name | String | Name of the menu item | [optional] |
| icon | String | URL of the menu item icon. Overrides 'materialIcon' | [optional] |
| visible | Boolean | Mark if menu item is visible for user | [optional] |
| pages | List<DefaultMenuItemAllOfPages> | List of child menu items: built-in and custom pages may be mixed | [optional] |

#### HomeMenuItem  *(extends MenuItem, type=`HOME`)*
| Name | Type | Description | Notes |
|------|------|-------------|-------|
| id | String | Unique identifier for predefined menu items | [optional] [readonly] |
| name | String | Name of the menu item | [optional] |
| icon | String | URL of the menu item icon. Overrides 'materialIcon' | [optional] |
| homeType | HomeMenuItemType | DEFAULT or DASHBOARD. DASHBOARD means default home page presentation changed to refer to dashboard | [optional] |
| dashboardId | String | Id of the Dashboard to open, when user clicks the menu item | [optional] |
| hideDashboardToolbar | Boolean | Hide the dashboard toolbar | [optional] |

#### EntityType (enum)
`TENANT` | `CUSTOMER` | `USER` | `DASHBOARD` | `ASSET` | `DEVICE` | `ALARM` | `ENTITY_GROUP` | `CONVERTER` | `INTEGRATION` | … (59 values total)

#### DefaultMenuItemAllOfPages
| Name | Type | Description | Notes |
|------|------|-------------|-------|
| pages | List<DefaultMenuItemAllOfPages> |  | [optional] |
| type | MenuItemType | Menu item type |  |
| visible | Boolean |  | [optional] |
| name | String | Name of the menu item |  |
| icon | String | URL of the menu item icon. Overrides 'materialIcon' | [optional] |
| menuItemType | CMItemType | Type of menu item (LINK or SECTION). LINK type means item has no child items, SECTION type should have at least one child |  |
| linkType | CMItemLinkType | Type of menu item (URL or DASHBOARD) | [optional] |
| dashboardId | String | Id of the Dashboard to open, when user clicks the menu item | [optional] |
| hideDashboardToolbar | Boolean | Hide the dashboard toolbar | [optional] |
| url | String | URL to open in the iframe, when user clicks the menu item | [optional] |
| setAccessToken | Boolean | Set the access token of the current user to a new dashboard | [optional] |
| id | String | Unique identifier for predefined menu items | [optional] [readonly] |
| homeType | HomeMenuItemType | DEFAULT or DASHBOARD. DASHBOARD means default home page presentation changed to refer to dashboard | [optional] |

#### MenuItemType (enum)
`HOME` | `DEFAULT` | `CUSTOM`

#### CMItemType (enum)
`LINK` | `SECTION`

#### CMItemLinkType (enum)
`URL` | `DASHBOARD`

#### HomeMenuItemType (enum)
`DEFAULT` | `DASHBOARD`

#### CustomMenuItemAllOfPages
| Name | Type | Description | Notes |
|------|------|-------------|-------|
| pages | List<DefaultMenuItemAllOfPages> |  | [optional] |
| type | MenuItemType | Menu item type |  |
| visible | Boolean |  | [optional] |
| name | String | Name of the menu item |  |
| icon | String | URL of the menu item icon. Overrides 'materialIcon' | [optional] |
| menuItemType | CMItemType | Type of menu item (LINK or SECTION). LINK type means item has no child items, SECTION type should have at least one child |  |
| linkType | CMItemLinkType | Type of menu item (URL or DASHBOARD) | [optional] |
| dashboardId | String | Id of the Dashboard to open, when user clicks the menu item | [optional] |
| hideDashboardToolbar | Boolean | Hide the dashboard toolbar | [optional] |
| url | String | URL to open in the iframe, when user clicks the menu item | [optional] |
| setAccessToken | Boolean | Set the access token of the current user to a new dashboard | [optional] |
| id | String | Unique identifier for predefined menu items | [optional] [readonly] |
| homeType | HomeMenuItemType | DEFAULT or DASHBOARD. DASHBOARD means default home page presentation changed to refer to dashboard | [optional] |

---

### Conventions

- **Package:** `org.thingsboard.client.model`
- **Getter pattern:** `get<PropertyName>()` — e.g., `getId()`, `getName()`
- **Setter pattern:** `set<PropertyName>(value)` — e.g., `setId(value)`, `setName(value)`
- **Null fields:** Getters return `null` for unset optional fields; they do not throw exceptions

