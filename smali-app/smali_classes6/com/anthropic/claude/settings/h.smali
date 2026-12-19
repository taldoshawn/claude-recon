.class public abstract Lcom/anthropic/claude/settings/h;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final B:Lcom/anthropic/claude/settings/SettingsAppScreen$ProfileScreen;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/anthropic/claude/settings/SettingsAppScreen$ProfileScreen;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Lcom/anthropic/claude/settings/SettingsAppScreen$ProfileScreen;-><init>(Z)V

    sput-object v0, Lcom/anthropic/claude/settings/h;->B:Lcom/anthropic/claude/settings/SettingsAppScreen$ProfileScreen;

    return-void
.end method

.method public static final B(Lcom/anthropic/claude/settings/SettingsAppScreen;)Lcom/anthropic/claude/settings/SettingsAppScreen;
    .locals 1

    instance-of v0, p0, Lcom/anthropic/claude/settings/SettingsAppScreen$SettingsScreen;

    if-eqz v0, :cond_0

    check-cast p0, Lcom/anthropic/claude/settings/SettingsAppScreen$SettingsScreen;

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    if-eqz p0, :cond_1

    iget-object v0, p0, Lcom/anthropic/claude/settings/SettingsAppScreen$SettingsScreen;->C:Lcom/anthropic/claude/settings/SettingsAppScreen;

    return-object v0

    :cond_1
    const/4 v0, 0x0

    return-object v0
.end method

.method public static final C(Ll06/b;)Z
    .locals 4

    iget-object p0, p0, Ll06/b;->CG:Lh9/cj;

    invoke-virtual {p0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ll05/b;

    iget-object v0, v2, Ll05/b;->JZ:Ljava/util/List;

    invoke-static {v0}, Lp52/b2;->D9(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll39/b;

    if-eqz v0, :cond_1

    iget-object v3, v0, Ll39/b;->B:Ljava/lang/Object;

    check-cast v3, Lcom/anthropic/claude/settings/SettingsAppScreen;

    if-eqz v3, :cond_1

    iget-object v0, v2, Ll05/b;->JX:Ljava/util/List;

    invoke-static {v0}, Lp52/b2;->CF(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll39/b;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    iget-object v0, v0, Ll39/b;->B:Ljava/lang/Object;

    check-cast v0, Lcom/anthropic/claude/settings/SettingsAppScreen;

    if-eqz v0, :cond_0

    invoke-static {v0}, Lcom/anthropic/claude/settings/h;->B(Lcom/anthropic/claude/settings/SettingsAppScreen;)Lcom/anthropic/claude/settings/SettingsAppScreen;

    move-result-object v1

    :cond_0
    invoke-virtual {v3, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_1

    return v1

    :cond_1
    const/4 v0, 0x0

    return v0
.end method

.method public static final D(Lcom/anthropic/claude/settings/SettingsAppScreen;)Z
    .locals 1

    instance-of v0, p0, Lcom/anthropic/claude/settings/SettingsAppScreen$ProfileScreen;

    if-nez v0, :cond_1

    sget-object v0, Lcom/anthropic/claude/settings/SettingsAppScreen$BillingScreen;->INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$BillingScreen;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    instance-of v0, p0, Lcom/anthropic/claude/settings/SettingsAppScreen$UsageScreen;

    if-nez v0, :cond_1

    sget-object v0, Lcom/anthropic/claude/settings/SettingsAppScreen$CapabilitiesScreen;->INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$CapabilitiesScreen;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    sget-object v0, Lcom/anthropic/claude/settings/SettingsAppScreen$CodeSettingsScreen;->INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$CodeSettingsScreen;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    instance-of v0, p0, Lcom/anthropic/claude/settings/SettingsAppScreen$ConnectorsScreen;

    if-nez v0, :cond_1

    sget-object v0, Lcom/anthropic/claude/settings/SettingsAppScreen$VoiceSettingsScreen;->INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$VoiceSettingsScreen;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    instance-of v0, p0, Lcom/anthropic/claude/settings/SettingsAppScreen$AppearanceScreen;

    if-nez v0, :cond_1

    sget-object v0, Lcom/anthropic/claude/settings/SettingsAppScreen$AppSettingsScreen;->INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$AppSettingsScreen;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    instance-of v0, p0, Lcom/anthropic/claude/settings/SettingsAppScreen$YourClaudeScreen;

    if-nez v0, :cond_1

    sget-object v0, Lcom/anthropic/claude/settings/SettingsAppScreen$WellbeingScreen;->INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$WellbeingScreen;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    sget-object v0, Lcom/anthropic/claude/settings/SettingsAppScreen$NotificationSettingsScreen;->INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$NotificationSettingsScreen;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    instance-of v0, p0, Lcom/anthropic/claude/settings/SettingsAppScreen$ReflectScreen;

    if-nez v0, :cond_1

    sget-object v0, Lcom/anthropic/claude/settings/SettingsAppScreen$TimeLimitsScreen;->INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$TimeLimitsScreen;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    sget-object v0, Lcom/anthropic/claude/settings/SettingsAppScreen$PrivacyScreen;->INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$PrivacyScreen;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    sget-object v0, Lcom/anthropic/claude/settings/SettingsAppScreen$BrowserAllowedSitesScreen;->INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$BrowserAllowedSitesScreen;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    sget-object v0, Lcom/anthropic/claude/settings/SettingsAppScreen$SharingScreen;->INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$SharingScreen;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    sget-object v0, Lcom/anthropic/claude/settings/SettingsAppScreen$ExternalLinksScreen;->INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$ExternalLinksScreen;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    sget-object v0, Lcom/anthropic/claude/settings/SettingsAppScreen$ThisComputerScreen;->INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$ThisComputerScreen;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    sget-object v0, Lcom/anthropic/claude/settings/SettingsAppScreen$MobileAppFeedbackScreen;->INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$MobileAppFeedbackScreen;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    instance-of v0, p0, Lcom/anthropic/claude/settings/SettingsAppScreen$SettingsScreen;

    if-nez v0, :cond_0

    instance-of v0, p0, Lcom/anthropic/claude/settings/SettingsAppScreen$AddCustomConnectorWebScreen;

    if-nez v0, :cond_0

    instance-of v0, p0, Lcom/anthropic/claude/settings/SettingsAppScreen$ConnectDirectoryEntryWebScreen;

    if-nez v0, :cond_0

    sget-object v0, Lcom/anthropic/claude/settings/SettingsAppScreen$ConnectorDirectory;->INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$ConnectorDirectory;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    instance-of v0, p0, Lcom/anthropic/claude/settings/SettingsAppScreen$ConnectorDirectoryDetail;

    if-nez v0, :cond_0

    instance-of v0, p0, Lcom/anthropic/claude/settings/SettingsAppScreen$ConnectorDirectoryDetailById;

    if-nez v0, :cond_0

    instance-of v0, p0, Lcom/anthropic/claude/settings/SettingsAppScreen$ConnectorDirectoryNames;

    if-nez v0, :cond_0

    sget-object v0, Lcom/anthropic/claude/settings/SettingsAppScreen$CalendarPermissionScreen;->INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$CalendarPermissionScreen;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    sget-object v0, Lcom/anthropic/claude/settings/SettingsAppScreen$LocationPermissionScreen;->INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$LocationPermissionScreen;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    sget-object v0, Lcom/anthropic/claude/settings/SettingsAppScreen$HealthPermissionScreen;->INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$HealthPermissionScreen;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    sget-object v0, Lcom/anthropic/claude/settings/SettingsAppScreen$AppUsagePermissionScreen;->INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$AppUsagePermissionScreen;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    sget-object v0, Lcom/anthropic/claude/settings/SettingsAppScreen$LicensesScreen;->INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$LicensesScreen;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    instance-of v0, p0, Lcom/anthropic/claude/settings/SettingsAppScreen$LicenseTextScreen;

    if-nez v0, :cond_0

    sget-object v0, Lcom/anthropic/claude/settings/SettingsAppScreen$SharedLinksScreen;->INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$SharedLinksScreen;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    instance-of v0, p0, Lcom/anthropic/claude/settings/SettingsAppScreen$McpServerToolsScreen;

    if-nez v0, :cond_0

    sget-object v0, Lcom/anthropic/claude/settings/SettingsAppScreen$TrainingSettingWebScreen;->INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$TrainingSettingWebScreen;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    sget-object v0, Lcom/anthropic/claude/settings/SettingsAppScreen$UsageTransactionsScreen;->INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$UsageTransactionsScreen;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    sget-object v0, Lcom/anthropic/claude/settings/SettingsAppScreen$TwoStepVerificationSetUpScreen;->INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$TwoStepVerificationSetUpScreen;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    sget-object v0, Lcom/anthropic/claude/settings/SettingsAppScreen$AccountPhoneScreen;->INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$AccountPhoneScreen;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    instance-of v0, p0, Lcom/anthropic/claude/settings/SettingsAppScreen$MemoryFilesScreen;

    if-nez v0, :cond_0

    sget-object v0, Lcom/anthropic/claude/settings/SettingsAppScreen$DomainAllowlistScreen;->INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$DomainAllowlistScreen;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    sget-object v0, Lcom/anthropic/claude/settings/SettingsAppScreen$SavedLoginsScreen;->INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$SavedLoginsScreen;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    sget-object v0, Lcom/anthropic/claude/settings/SettingsAppScreen$PasskeysScreen;->INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$PasskeysScreen;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    sget-object v0, Lcom/anthropic/claude/settings/SettingsAppScreen$CloudEnvironmentsScreen;->INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$CloudEnvironmentsScreen;

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    instance-of p0, p0, Lcom/anthropic/claude/settings/SettingsAppScreen$MemoryFileDetailScreen;

    if-nez p0, :cond_0

    invoke-static {}, Lo80/k;->X()V

    :cond_0
    const/4 v0, 0x0

    return v0

    :cond_1
    const/4 v0, 0x1

    return v0
.end method

.method public static final F(Ll01/bd;)V
    .locals 3

    iget-object p0, p0, Ll01/bd;->B:Ll39/f;

    invoke-interface {p0}, Ll39/f;->B()Ll55/b;

    move-result-object v0

    sget-object v1, Lj20/n;->CH:Lj20/n;

    invoke-virtual {v0, v1}, Ll55/b;->C(Ljava/lang/Object;)Ll55/c;

    move-result-object v2

    if-nez v2, :cond_0

    invoke-virtual {v0, v1, v1}, Ll55/b;->D(Ljava/lang/Object;Ll55/c;)V

    :cond_0
    return-void
.end method

.method public static final G(Ll06/b;)V
    .locals 1

    iget-object p0, p0, Ll06/b;->CG:Lh9/cj;

    invoke-virtual {p0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll05/b;

    iget-object v0, v0, Ll05/b;->JZ:Ljava/util/List;

    invoke-static {v0}, Lp52/b2;->CF(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll39/b;

    if-eqz v0, :cond_0

    iget-object v0, v0, Ll39/b;->C:Ljava/lang/Object;

    check-cast v0, Ll01/bd;

    if-eqz v0, :cond_0

    invoke-static {v0}, Lcom/anthropic/claude/settings/h;->F(Ll01/bd;)V

    :cond_0
    return-void
.end method

.method public static final H(Lj20/br;)Ljava/util/ArrayList;
    .locals 3

    iget-object v0, p0, Lj20/br;->JX:Ljava/util/List;

    new-instance p0, Ljava/util/ArrayList;

    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_0
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Lcom/anthropic/claude/settings/SettingsAppScreen;

    instance-of v1, v1, Lcom/anthropic/claude/settings/SettingsAppScreen$SettingsScreen;

    if-nez v1, :cond_0

    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    return-object p0
.end method

.method public static final J(Ll01/bd;Lj20/br;)V
    .locals 6

    invoke-static {p1}, Lcom/anthropic/claude/settings/h;->H(Lj20/br;)Ljava/util/ArrayList;

    move-result-object v3

    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_3

    iget-boolean v0, p1, Lj20/br;->JZ:Z

    if-nez v0, :cond_3

    iget-boolean v0, p1, Lj20/br;->K1:Z

    sget-object p1, Ll05/c;->CF:Ll05/c;

    if-eqz v0, :cond_1

    invoke-static {p0, p1}, Lcom/anthropic/claude/settings/h;->K(Ll01/bd;Ll05/c;)Ll06/b;

    move-result-object v0

    iget-object v0, v0, Ll06/b;->CG:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll05/b;

    iget-object v0, v0, Ll05/b;->JZ:Ljava/util/List;

    new-instance v4, Ljava/util/ArrayList;

    const/16 v1, 0xa

    invoke-static {v0, v1}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {v4, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_0
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll39/b;

    iget-object v0, v0, Ll39/b;->B:Ljava/lang/Object;

    check-cast v0, Lcom/anthropic/claude/settings/SettingsAppScreen;

    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    invoke-virtual {v3, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    return-void

    :cond_1
    invoke-static {p0, p1}, Lcom/anthropic/claude/settings/h;->K(Ll01/bd;Ll05/c;)Ll06/b;

    move-result-object v0

    invoke-static {v0}, Lcom/anthropic/claude/settings/h;->P(Ll06/b;)V

    sget-object v0, Lcom/anthropic/claude/settings/SettingsAppScreen$ConnectorDirectory;->INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$ConnectorDirectory;

    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-static {p0, p1}, Lcom/anthropic/claude/settings/h;->K(Ll01/bd;Ll05/c;)Ll06/b;

    move-result-object v0

    new-instance v1, Lj18/bk1;

    const/16 v2, 0xc

    invoke-direct {v1, v2}, Lj18/bk1;-><init>(B)V

    invoke-static {v0, v1}, Lj77/b0;->BN(Ll05/r;Lp69/g;)V

    :cond_2
    invoke-static {p0, p1}, Lcom/anthropic/claude/settings/h;->K(Ll01/bd;Ll05/c;)Ll06/b;

    move-result-object v0

    new-instance v1, Lg8/c5;

    const/16 v2, 0x8

    invoke-direct {v1, v3, v2}, Lg8/c5;-><init>(Ljava/util/ArrayList;B)V

    invoke-static {v0, v1}, Lj77/b0;->BN(Ll05/r;Lp69/g;)V

    invoke-static {p0, p1}, Lcom/anthropic/claude/settings/h;->K(Ll01/bd;Ll05/c;)Ll06/b;

    move-result-object p0

    invoke-static {p0}, Lcom/anthropic/claude/settings/h;->G(Ll06/b;)V

    return-void

    :cond_3
    invoke-static {p0, p1}, Lcom/anthropic/claude/settings/h;->M(Ll01/bd;Lj20/br;)V

    return-void
.end method

.method public static final K(Ll01/bd;Ll05/c;)Ll06/b;
    .locals 23

    .line 1
    const-class v16, Lcom/anthropic/claude/settings/SettingsAppScreen;

    .line 2
    .line 3
    new-instance v9, Li99/cj;

    .line 4
    .line 5
    move-object/from16 v0, p1

    .line 6
    .line 7
    const/16 v1, 0x11

    .line 8
    .line 9
    invoke-direct {v9, v0, v1}, Li99/cj;-><init>(Ljava/lang/Object;B)V

    .line 10
    .line 11
    .line 12
    sget-object v7, Lj20/bz;->CF:Lj20/bz;

    .line 13
    .line 14
    move-object/from16 v0, p0

    .line 15
    .line 16
    iget-object v8, v0, Ll01/bd;->C:Ljava/util/HashMap;

    .line 17
    .line 18
    const-string v11, "SettingsApp.panes.router"

    .line 19
    .line 20
    invoke-virtual {v8, v11}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Ll06/b;

    .line 25
    .line 26
    if-nez v0, :cond_5

    .line 27
    .line 28
    new-instance v10, Lk07/fk;

    .line 29
    .line 30
    const/16 v0, 0x9

    .line 31
    .line 32
    invoke-direct {v10, v0}, Lk07/fk;-><init>(B)V

    .line 33
    .line 34
    .line 35
    new-instance v2, Lp70/b7;

    .line 36
    .line 37
    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    .line 38
    .line 39
    .line 40
    new-instance v1, Ld72/d1;

    .line 41
    .line 42
    invoke-direct {v1, v2, v0}, Ld72/d1;-><init>(Lp70/b7;B)V

    .line 43
    .line 44
    .line 45
    new-instance v0, Ll04/b4;

    .line 46
    .line 47
    const/4 v3, 0x3

    .line 48
    invoke-direct {v0, v3}, Ll04/b4;-><init>(B)V

    .line 49
    .line 50
    .line 51
    new-instance v21, Ll04/b4;

    .line 52
    .line 53
    move-object/from16 v4, v21

    .line 54
    .line 55
    const/4 v3, 0x4

    .line 56
    invoke-direct {v4, v3}, Ll04/b4;-><init>(B)V

    .line 57
    .line 58
    .line 59
    new-instance v22, Ll04/b4;

    .line 60
    .line 61
    move-object/from16 v4, v22

    .line 62
    .line 63
    const/4 v3, 0x5

    .line 64
    invoke-direct {v4, v3}, Ll04/b4;-><init>(B)V

    .line 65
    .line 66
    .line 67
    new-instance v18, Ll04/b4;

    .line 68
    .line 69
    move-object/from16 v3, v18

    .line 70
    .line 71
    const/4 v12, 0x1

    .line 72
    invoke-direct {v3, v12}, Ll04/b4;-><init>(B)V

    .line 73
    .line 74
    .line 75
    :try_start_0
    invoke-static/range {v16 .. v16}, Lg51/p;->C(Ljava/lang/Class;)Lq09/d;

    .line 76
    .line 77
    .line 78
    move-result-object v3

    .line 79
    move-object v4, v3

    .line 80
    check-cast v4, Lq09/d;

    .line 81
    .line 82
    instance-of v4, v4, Lq09/f;

    .line 83
    .line 84
    if-eqz v4, :cond_0

    .line 85
    .line 86
    const/4 v3, 0x0

    .line 87
    :cond_0
    check-cast v3, Lq09/d;
    :try_end_0
    .catch Lkotlinx/serialization/SerializationException; {:try_start_0 .. :try_end_0} :catch_0

    .line 88
    .line 89
    goto :goto_0

    .line 90
    :catch_0
    const/4 v3, 0x0

    .line 91
    :goto_0
    :try_start_1
    invoke-static/range {v16 .. v16}, Lg51/p;->C(Ljava/lang/Class;)Lq09/d;

    .line 92
    .line 93
    .line 94
    move-result-object v4

    .line 95
    move-object v5, v4

    .line 96
    check-cast v5, Lq09/d;

    .line 97
    .line 98
    instance-of v5, v5, Lq09/f;

    .line 99
    .line 100
    if-eqz v5, :cond_1

    .line 101
    .line 102
    const/4 v4, 0x0

    .line 103
    :cond_1
    check-cast v4, Lq09/d;
    :try_end_1
    .catch Lkotlinx/serialization/SerializationException; {:try_start_1 .. :try_end_1} :catch_1

    .line 104
    .line 105
    goto :goto_1

    .line 106
    :catch_1
    const/4 v4, 0x0

    .line 107
    :goto_1
    :try_start_2
    invoke-static/range {v16 .. v16}, Lg51/p;->C(Ljava/lang/Class;)Lq09/d;

    .line 108
    .line 109
    .line 110
    move-result-object v5

    .line 111
    move-object v6, v5

    .line 112
    check-cast v6, Lq09/d;

    .line 113
    .line 114
    instance-of v6, v6, Lq09/f;

    .line 115
    .line 116
    if-eqz v6, :cond_2

    .line 117
    .line 118
    const/4 v5, 0x0

    .line 119
    :cond_2
    check-cast v5, Lq09/d;
    :try_end_2
    .catch Lkotlinx/serialization/SerializationException; {:try_start_2 .. :try_end_2} :catch_2

    .line 120
    .line 121
    goto :goto_2

    .line 122
    :catch_2
    const/4 v5, 0x0

    .line 123
    :goto_2
    const/4 v6, 0x0

    .line 124
    if-eqz v3, :cond_3

    .line 125
    .line 126
    if-eqz v4, :cond_3

    .line 127
    .line 128
    if-eqz v5, :cond_3

    .line 129
    .line 130
    new-instance v6, Lp51/q;

    .line 131
    .line 132
    invoke-direct {v6, v3, v4, v5}, Lp51/q;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 133
    .line 134
    .line 135
    :cond_3
    const/4 v5, 0x0

    .line 136
    if-eqz v6, :cond_4

    .line 137
    .line 138
    iget-object v3, v6, Lp51/q;->CF:Ljava/lang/Object;

    .line 139
    .line 140
    check-cast v3, Lq09/d;

    .line 141
    .line 142
    iget-object v4, v6, Lp51/q;->CG:Ljava/lang/Object;

    .line 143
    .line 144
    check-cast v4, Lq09/d;

    .line 145
    .line 146
    iget-object v5, v6, Lp51/q;->CH:Ljava/lang/Object;

    .line 147
    .line 148
    check-cast v5, Lq09/d;

    .line 149
    .line 150
    sget-object v6, Ll05/n;->K2:[Lp51/h;

    .line 151
    .line 152
    new-instance v6, Ll05/m;

    .line 153
    .line 154
    invoke-direct {v6, v3, v4, v5}, Ll05/m;-><init>(Lq09/d;Lq09/d;Lq09/d;)V

    .line 155
    .line 156
    .line 157
    new-instance v5, Lp51/k;

    .line 158
    .line 159
    invoke-direct {v5, v6, v3}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 160
    .line 161
    .line 162
    :cond_4
    new-instance v3, Lh0/ch;

    .line 163
    .line 164
    invoke-direct {v3, v5, v12}, Lh0/ch;-><init>(Lp51/k;B)V

    .line 165
    .line 166
    .line 167
    new-instance v4, Lh0/ch;

    .line 168
    .line 169
    const/4 v6, 0x2

    .line 170
    invoke-direct {v4, v5, v6}, Lh0/ch;-><init>(Lp51/k;B)V

    .line 171
    .line 172
    .line 173
    new-instance v12, Lk87/cg;

    .line 174
    .line 175
    const/16 v5, 0x1b

    .line 176
    .line 177
    invoke-direct {v12, v7, v9, v5}, Lk87/cg;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 178
    .line 179
    .line 180
    new-instance v13, Lk84/b5;

    .line 181
    .line 182
    const/16 v5, 0x14

    .line 183
    .line 184
    invoke-direct {v13, v3, v5}, Lk84/b5;-><init>(Ljava/lang/Object;B)V

    .line 185
    .line 186
    .line 187
    new-instance v14, Lk84/b5;

    .line 188
    .line 189
    const/16 v3, 0x15

    .line 190
    .line 191
    invoke-direct {v14, v4, v3}, Lk84/b5;-><init>(Ljava/lang/Object;B)V

    .line 192
    .line 193
    .line 194
    new-instance v15, Ld71/dm;

    .line 195
    .line 196
    const/16 v3, 0x18

    .line 197
    .line 198
    invoke-direct {v15, v7, v3}, Ld71/dm;-><init>(Lp69/g;B)V

    .line 199
    .line 200
    .line 201
    new-instance v16, Ll04/b4;

    .line 202
    .line 203
    move-object/from16 v3, v16

    .line 204
    .line 205
    invoke-direct {v3, v6}, Ll04/b4;-><init>(B)V

    .line 206
    .line 207
    .line 208
    new-instance v17, Lg94/n;

    .line 209
    .line 210
    move-object/from16 v3, v17

    .line 211
    .line 212
    move-object/from16 v5, v18

    .line 213
    .line 214
    const/16 v4, 0x1c

    .line 215
    .line 216
    invoke-direct {v3, v5, v4}, Lg94/n;-><init>(Lp69/j;B)V

    .line 217
    .line 218
    .line 219
    new-instance v18, Lk78/s;

    .line 220
    .line 221
    move-object/from16 v3, v18

    .line 222
    .line 223
    const/4 v4, 0x3

    .line 224
    invoke-direct {v3, v4}, Lk78/s;-><init>(B)V

    .line 225
    .line 226
    .line 227
    new-instance v19, Le00/gb;

    .line 228
    .line 229
    move-object/from16 v3, v19

    .line 230
    .line 231
    const/16 v4, 0xf

    .line 232
    .line 233
    invoke-direct {v3, v7, v1, v4}, Le00/gb;-><init>(Lp69/g;Lp69/b;B)V

    .line 234
    .line 235
    .line 236
    new-instance v20, Lk47/v;

    .line 237
    .line 238
    move-object/from16 v1, v20

    .line 239
    .line 240
    move-object/from16 v4, v21

    .line 241
    .line 242
    move-object/from16 v5, v22

    .line 243
    .line 244
    const/16 v3, 0x17

    .line 245
    .line 246
    invoke-direct {v1, v0, v4, v5, v3}, Lk47/v;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 247
    .line 248
    .line 249
    move-object/from16 v9, p0

    .line 250
    .line 251
    invoke-static/range {v9 .. v20}, Lk26/b0;->Q(Ll39/f;Ll49/w;Ljava/lang/String;Lp69/b;Lp69/g;Lp69/g;Lp69/j;Lp69/j;Lp69/j;Lp69/k;Lp69/g;Lp69/j;)Ld54/r3;

    .line 252
    .line 253
    .line 254
    move-result-object v0

    .line 255
    iget-object v1, v9, Ll01/bd;->B:Ll39/f;

    .line 256
    .line 257
    invoke-interface {v1}, Ll39/f;->getLifecycle()Ll56/f;

    .line 258
    .line 259
    .line 260
    move-result-object v1

    .line 261
    invoke-static {v0, v1}, Lf89/t;->N(Ld54/r3;Ll56/f;)Lh9/cj;

    .line 262
    .line 263
    .line 264
    move-result-object v0

    .line 265
    new-instance v1, Ll06/b;

    .line 266
    .line 267
    invoke-direct {v1, v10, v0}, Ll06/b;-><init>(Lk07/fk;Lh9/cj;)V

    .line 268
    .line 269
    .line 270
    iput-object v1, v2, Lp70/b7;->CF:Ljava/lang/Object;

    .line 271
    .line 272
    invoke-virtual {v8, v11, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 273
    .line 274
    .line 275
    return-object v1

    .line 276
    :cond_5
    return-object v0
.end method

.method public static synthetic L(Ll01/bd;)Ll06/b;
    .locals 1

    sget-object v0, Ll05/c;->CF:Ll05/c;

    invoke-static {p0, v0}, Lcom/anthropic/claude/settings/h;->K(Ll01/bd;Ll05/c;)Ll06/b;

    move-result-object v0

    return-object v0
.end method

.method public static final M(Ll01/bd;Lj20/br;)V
    .locals 5

    sget-object v0, Ll05/c;->CF:Ll05/c;

    invoke-static {p0, v0}, Lcom/anthropic/claude/settings/h;->K(Ll01/bd;Ll05/c;)Ll06/b;

    move-result-object p0

    iget-object v0, p1, Lj20/br;->K0:Ll05/c;

    const/4 v4, 0x1

    if-eqz v0, :cond_0

    new-instance v1, Ll04/b4;

    invoke-direct {v1, v4}, Ll04/b4;-><init>(B)V

    new-instance v2, Lj20/bx;

    const/4 v3, 0x2

    invoke-direct {v2, v0, v3}, Lj20/bx;-><init>(Ll05/c;B)V

    invoke-virtual {p0, v1, v2}, Ll06/b;->H(Lp69/j;Lp69/g;)V

    :cond_0
    invoke-static {p1}, Lcom/anthropic/claude/settings/h;->H(Lj20/br;)Ljava/util/ArrayList;

    move-result-object v3

    new-instance v0, Lcom/anthropic/claude/settings/SettingsAppScreen$SettingsScreen;

    invoke-direct {v0}, Lcom/anthropic/claude/settings/SettingsAppScreen$SettingsScreen;-><init>()V

    new-instance v1, Ll04/b4;

    invoke-direct {v1, v4}, Ll04/b4;-><init>(B)V

    new-instance v2, Lk84/b5;

    const/16 v4, 0x16

    invoke-direct {v2, v0, v4}, Lk84/b5;-><init>(Ljava/lang/Object;B)V

    invoke-virtual {p0, v1, v2}, Ll06/b;->H(Lp69/j;Lp69/g;)V

    iget-boolean v0, p1, Lj20/br;->JZ:Z

    if-nez v0, :cond_1

    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_2

    :cond_1
    new-instance v0, Lj10/d;

    const/16 v1, 0xe

    invoke-direct {v0, p1, v3, v1}, Lj10/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {p0, v0}, Lj77/b0;->BN(Ll05/r;Lp69/g;)V

    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_2

    invoke-static {p0}, Lcom/anthropic/claude/settings/h;->G(Ll06/b;)V

    :cond_2
    return-void
.end method

.method public static final N(Ll06/b;Ljava/util/List;Lp69/b;)Ljava/util/List;
    .locals 4

    iget-object p0, p0, Ll06/b;->CG:Lh9/cj;

    invoke-virtual {p0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v3

    move-object v0, v3

    check-cast v0, Ll05/b;

    iget-object v1, v0, Ll05/b;->K1:Ll05/c;

    iget-object v0, v0, Ll05/b;->JX:Ljava/util/List;

    invoke-static {v1}, Lj77/z;->B9(Ll05/c;)Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_0

    invoke-static {v0}, Lp52/b2;->CC(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll39/b;

    iget-object v0, v0, Ll39/b;->B:Ljava/lang/Object;

    check-cast v0, Lcom/anthropic/claude/settings/SettingsAppScreen;

    invoke-static {v0}, Lcom/anthropic/claude/settings/h;->B(Lcom/anthropic/claude/settings/SettingsAppScreen;)Lcom/anthropic/claude/settings/SettingsAppScreen;

    move-result-object v0

    if-eqz v0, :cond_1

    :cond_0
    const/4 v3, 0x0

    :cond_1
    check-cast v3, Ll05/b;

    const/4 v2, 0x0

    if-eqz v3, :cond_2

    iget-object v2, v3, Ll05/b;->JZ:Ljava/util/List;

    :cond_2
    sget-object p0, Lp52/b9;->CF:Lp52/b9;

    if-nez v2, :cond_3

    move-object v2, p0

    :cond_3
    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v0

    const/4 v1, 0x2

    if-lt v0, v1, :cond_9

    invoke-static {v2}, Lp52/b2;->CC(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll39/b;

    iget-object v0, v0, Ll39/b;->D:Ljava/lang/String;

    invoke-interface {p1, v0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_9

    invoke-interface {p2}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_9

    const/4 v0, 0x1

    invoke-static {v2, v0}, Lp52/b2;->BV(Ljava/util/List;I)Ljava/util/List;

    move-result-object p2

    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_7

    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result v0

    invoke-interface {p2, v0}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    move-result-object p1

    :cond_4
    invoke-interface {p1}, Ljava/util/ListIterator;->hasPrevious()Z

    move-result v0

    if-eqz v0, :cond_6

    invoke-interface {p1}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll39/b;

    iget-object v2, v0, Ll39/b;->C:Ljava/lang/Object;

    check-cast v2, Ll01/bd;

    iget-object v0, v2, Ll01/bd;->B:Ll39/f;

    invoke-interface {v0}, Ll39/f;->B()Ll55/b;

    move-result-object v0

    sget-object v1, Lj20/m;->CH:Lj20/m;

    invoke-virtual {v0, v1}, Ll55/b;->C(Ljava/lang/Object;)Ll55/c;

    move-result-object v0

    if-eqz v0, :cond_5

    invoke-static {v2}, Ll01/bt;->D(Ll01/bd;)Z

    move-result v0

    if-eqz v0, :cond_4

    :cond_5
    invoke-interface {p1}, Ljava/util/ListIterator;->next()Ljava/lang/Object;

    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result v0

    invoke-interface {p1}, Ljava/util/ListIterator;->nextIndex()I

    move-result v1

    sub-int/2addr v0, v1

    if-eqz v0, :cond_7

    new-instance p0, Ljava/util/ArrayList;

    invoke-direct {p0, v0}, Ljava/util/ArrayList;-><init>(I)V

    :goto_0
    invoke-interface {p1}, Ljava/util/ListIterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_7

    invoke-interface {p1}, Ljava/util/ListIterator;->next()Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_6
    invoke-static {p2}, Lp52/b2;->DT(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object p0

    :cond_7
    new-instance v2, Ljava/util/ArrayList;

    const/16 v0, 0xa

    invoke-static {p0, v0}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v0

    invoke-direct {v2, v0}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_8

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll39/b;

    iget-object v0, v0, Ll39/b;->D:Ljava/lang/String;

    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_8
    return-object v2

    :cond_9
    return-object p0
.end method

.method public static final P(Ll06/b;)V
    .locals 3

    iget-object v0, p0, Ll06/b;->CG:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll05/b;

    iget-object v0, v0, Ll05/b;->JX:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_1

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll39/b;

    iget-object v0, v0, Ll39/b;->B:Ljava/lang/Object;

    check-cast v0, Lcom/anthropic/claude/settings/SettingsAppScreen;

    invoke-static {v0}, Lcom/anthropic/claude/settings/h;->B(Lcom/anthropic/claude/settings/SettingsAppScreen;)Lcom/anthropic/claude/settings/SettingsAppScreen;

    move-result-object v0

    if-eqz v0, :cond_0

    new-instance v0, Lj18/bk1;

    const/16 v1, 0xd

    invoke-direct {v0, v1}, Lj18/bk1;-><init>(B)V

    invoke-static {p0, v0}, Lj77/b0;->BN(Ll05/r;Lp69/g;)V

    :cond_1
    return-void
.end method

.method public static final Q(Ll06/b;Ll05/c;)V
    .locals 2

    invoke-static {p0}, Lcom/anthropic/claude/settings/h;->C(Ll06/b;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-static {p0}, Lcom/anthropic/claude/settings/h;->P(Ll06/b;)V

    return-void

    :cond_0
    new-instance v0, Lj20/bx;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, Lj20/bx;-><init>(Ll05/c;B)V

    invoke-static {p0, v0}, Lj77/b0;->BN(Ll05/r;Lp69/g;)V

    return-void
.end method

.method public static final R(Ll06/b;Ll05/c;)V
    .locals 3

    invoke-static {p0, p1}, Lcom/anthropic/claude/settings/h;->Q(Ll06/b;Ll05/c;)V

    iget-object v0, p0, Ll06/b;->CG:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll05/b;

    iget-object v0, v0, Ll05/b;->JZ:Ljava/util/List;

    invoke-static {v0}, Lp52/b2;->D9(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ll39/b;

    if-eqz v2, :cond_0

    invoke-static {p1}, Lj77/z;->B9(Ll05/c;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, v2, Ll39/b;->B:Ljava/lang/Object;

    sget-object v1, Lcom/anthropic/claude/settings/h;->B:Lcom/anthropic/claude/settings/SettingsAppScreen$ProfileScreen;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, v2, Ll39/b;->C:Ljava/lang/Object;

    check-cast v0, Ll01/bd;

    invoke-static {v0}, Ll01/bt;->D(Ll01/bd;)Z

    move-result v0

    if-nez v0, :cond_0

    new-instance v0, Lj20/bx;

    const/4 v1, 0x1

    invoke-direct {v0, p1, v1}, Lj20/bx;-><init>(Ll05/c;B)V

    invoke-static {p0, v0}, Lj77/b0;->BN(Ll05/r;Lp69/g;)V

    :cond_0
    return-void
.end method

.method public static final S(Ljava/util/List;Ljava/util/List;)Ljava/util/List;
    .locals 3

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/anthropic/claude/settings/SettingsAppScreen;

    invoke-interface {p0, v0}, Ljava/util/List;->lastIndexOf(Ljava/lang/Object;)I

    move-result v1

    if-ltz v1, :cond_0

    invoke-static {p0, v1}, Lp52/b2;->DJ(Ljava/lang/Iterable;I)Ljava/util/List;

    move-result-object v0

    add-int/lit8 v2, v1, 0x1

    invoke-static {p0, v2}, Lp52/b2;->BT(Ljava/lang/Iterable;I)Ljava/util/List;

    move-result-object v2

    invoke-static {v0, v2}, Lp52/b2;->CZ(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/ArrayList;

    move-result-object v0

    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    invoke-static {v0, v1}, Lp52/b2;->D0(Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object p0

    goto :goto_0

    :cond_0
    invoke-static {p0, v0}, Lp52/b2;->D0(Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object p0

    goto :goto_0

    :cond_1
    return-object p0
.end method
