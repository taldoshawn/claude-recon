.class public abstract Lcom/anthropic/claude/settings/g;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Lj20/c1;)Lcom/anthropic/claude/settings/SettingsAppScreen;
    .locals 2

    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    move-result p0

    const/4 v1, 0x0

    packed-switch p0, :pswitch_data_0

    sget-object v0, Lcom/anthropic/claude/settings/SettingsAppScreen$MobileAppFeedbackScreen;->INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$MobileAppFeedbackScreen;

    return-object v0

    :pswitch_0
    sget-object v0, Lcom/anthropic/claude/settings/SettingsAppScreen$ThisComputerScreen;->INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$ThisComputerScreen;

    return-object v0

    :pswitch_1
    sget-object v0, Lcom/anthropic/claude/settings/SettingsAppScreen$ExternalLinksScreen;->INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$ExternalLinksScreen;

    return-object v0

    :pswitch_2
    new-instance v0, Lcom/anthropic/claude/settings/SettingsAppScreen$AppearanceScreen;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Lcom/anthropic/claude/settings/SettingsAppScreen$AppearanceScreen;-><init>(Z)V

    return-object v0

    :pswitch_3
    sget-object v0, Lcom/anthropic/claude/settings/SettingsAppScreen$AppSettingsScreen;->INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$AppSettingsScreen;

    return-object v0

    :pswitch_4
    new-instance v0, Lcom/anthropic/claude/settings/SettingsAppScreen$AppearanceScreen;

    invoke-direct {v0, v1}, Lcom/anthropic/claude/settings/SettingsAppScreen$AppearanceScreen;-><init>(Z)V

    return-object v0

    :pswitch_5
    sget-object v0, Lcom/anthropic/claude/settings/SettingsAppScreen$VoiceSettingsScreen;->INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$VoiceSettingsScreen;

    return-object v0

    :pswitch_6
    sget-object v0, Lcom/anthropic/claude/settings/SettingsAppScreen$ConnectorsScreen;->INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$ConnectorsScreen;

    return-object v0

    :pswitch_7
    sget-object v0, Lcom/anthropic/claude/settings/SettingsAppScreen$CodeSettingsScreen;->INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$CodeSettingsScreen;

    return-object v0

    :pswitch_8
    sget-object v0, Lcom/anthropic/claude/settings/SettingsAppScreen$CapabilitiesScreen;->INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$CapabilitiesScreen;

    return-object v0

    :pswitch_9
    sget-object v0, Lcom/anthropic/claude/settings/SettingsAppScreen$WellbeingScreen;->INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$WellbeingScreen;

    return-object v0

    :pswitch_a
    new-instance v0, Lcom/anthropic/claude/settings/SettingsAppScreen$YourClaudeScreen;

    const/4 v1, 0x3

    invoke-direct {v0, v1}, Lcom/anthropic/claude/settings/SettingsAppScreen$YourClaudeScreen;-><init>(I)V

    return-object v0

    :pswitch_b
    sget-object v0, Lcom/anthropic/claude/settings/SettingsAppScreen$SharingScreen;->INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$SharingScreen;

    return-object v0

    :pswitch_c
    sget-object v0, Lcom/anthropic/claude/settings/SettingsAppScreen$BrowserAllowedSitesScreen;->INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$BrowserAllowedSitesScreen;

    return-object v0

    :pswitch_d
    sget-object v0, Lcom/anthropic/claude/settings/SettingsAppScreen$PrivacyScreen;->INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$PrivacyScreen;

    return-object v0

    :pswitch_e
    sget-object v0, Lcom/anthropic/claude/settings/SettingsAppScreen$TimeLimitsScreen;->INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$TimeLimitsScreen;

    return-object v0

    :pswitch_f
    new-instance v0, Lcom/anthropic/claude/settings/SettingsAppScreen$ReflectScreen;

    sget-object v1, Lj20/t;->CF:Lj20/t;

    invoke-direct {v0, v1}, Lcom/anthropic/claude/settings/SettingsAppScreen$ReflectScreen;-><init>(Lj20/t;)V

    return-object v0

    :pswitch_10
    sget-object v0, Lcom/anthropic/claude/settings/SettingsAppScreen$NotificationSettingsScreen;->INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$NotificationSettingsScreen;

    return-object v0

    :pswitch_11
    new-instance v0, Lcom/anthropic/claude/settings/SettingsAppScreen$UsageScreen;

    invoke-direct {v0, v1}, Lcom/anthropic/claude/settings/SettingsAppScreen$UsageScreen;-><init>(Z)V

    return-object v0

    :pswitch_12
    sget-object v0, Lcom/anthropic/claude/settings/SettingsAppScreen$BillingScreen;->INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$BillingScreen;

    return-object v0

    :pswitch_13
    new-instance v0, Lcom/anthropic/claude/settings/SettingsAppScreen$ProfileScreen;

    invoke-direct {v0, v1}, Lcom/anthropic/claude/settings/SettingsAppScreen$ProfileScreen;-><init>(Z)V

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static final C(Lh9/m;)Ljava/util/List;
    .locals 15

    sget-object v0, Lg17/b;->B:Lh9/b0;

    check-cast p0, Lh9/bf;

    invoke-virtual {p0, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lg16/b2;

    invoke-virtual {p0, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {p0}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v6

    sget-object v11, Lh9/l;->B:Lh9/bs;

    if-nez v0, :cond_0

    if-ne v6, v11, :cond_1

    :cond_0
    new-instance v6, Lj20/bk;

    invoke-static {v3}, Lj20/bt;->B(Lg16/b2;)Lj20/bs;

    move-result-object v0

    invoke-direct {v6, v0}, Lj20/bk;-><init>(Lj20/bw;)V

    invoke-virtual {p0, v6}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1
    check-cast v6, Lj20/bk;

    const-class v0, Lg14/b;

    invoke-static {v0, p0}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg14/b;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const v0, 0x417fbdac

    invoke-virtual {p0, v0}, Lh9/bf;->CD(I)V

    sget-object v0, Lj20/c1;->KG:Lp61/c;

    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v3, Lp52/d;

    const/4 v1, 0x0

    invoke-direct {v3, v0, v1}, Lp52/d;-><init>(Ljava/lang/Object;B)V

    :cond_2
    :goto_0
    invoke-virtual {v3}, Lp52/d;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-virtual {v3}, Lp52/d;->next()Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Lj20/c1;

    const/4 v2, 0x1

    invoke-virtual {v6, v1, v2}, Lj20/bk;->D(Lj20/c1;Z)Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-virtual {v7, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_3
    new-instance v8, Ljava/util/ArrayList;

    const/16 v0, 0xa

    invoke-static {v7, v0}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v0

    invoke-direct {v8, v0}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    move-result v12

    const/4 v9, 0x0

    :goto_1
    const/4 v13, 0x0

    if-ge v9, v12, :cond_d

    invoke-virtual {v7, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    add-int/lit8 v9, v9, 0x1

    check-cast v5, Lj20/c1;

    sget-object v4, Lj20/c1;->K0:Lj20/c1;

    const v0, 0x7f14233d

    if-eq v5, v4, :cond_4

    iget-object v0, v6, Lj20/bk;->CF:Lj20/bw;

    invoke-interface {v0, v5}, Lj20/bw;->B(Lj20/c1;)I

    move-result v0

    :cond_4
    invoke-virtual {v5}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, p0}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v2

    iget-object v3, v5, Lj20/c1;->CF:Lg98/d;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v10, v6, Lj20/bk;->CF:Lj20/bw;

    sget-object v0, Lj20/c1;->JX:Lj20/c1;

    const/4 v14, 0x1

    if-ne v5, v0, :cond_5

    invoke-interface {v10, v0, v14}, Lj20/bw;->D(Lj20/c1;Z)Z

    move-result v0

    if-nez v0, :cond_5

    iget-object v0, v4, Lj20/c1;->CH:Lg35/h;

    goto :goto_2

    :cond_5
    sget-object v0, Lj20/c1;->K7:Lj20/c1;

    if-ne v5, v0, :cond_6

    sget-object v0, Lj20/c1;->K4:Lj20/c1;

    invoke-interface {v10, v0, v14}, Lj20/bw;->D(Lj20/c1;Z)Z

    move-result v0

    if-eqz v0, :cond_6

    new-instance v0, Lg35/h;

    const v4, 0x7f14133d

    invoke-direct {v0, v4}, Lg35/h;-><init>(I)V

    goto :goto_2

    :cond_6
    iget-object v0, v5, Lj20/c1;->CH:Lg35/h;

    :goto_2
    if-nez v0, :cond_7

    const v0, 0x21f298b3

    invoke-virtual {p0, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {p0, v13}, Lh9/bf;->Z(Z)V

    const/4 v4, 0x0

    goto :goto_3

    :cond_7
    const v4, 0x21f298b4

    invoke-virtual {p0, v4}, Lh9/bf;->CD(I)V

    iget v0, v0, Lg35/h;->B:I

    invoke-static {v0, p0}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p0, v13}, Lh9/bf;->Z(Z)V

    :goto_3
    invoke-virtual {v6, v5}, Lj20/bk;->C(Lj20/c1;)Lj20/c1;

    move-result-object v0

    const/4 v10, 0x0

    if-eqz v0, :cond_8

    invoke-static {v0}, Lcom/anthropic/claude/settings/g;->B(Lj20/c1;)Lcom/anthropic/claude/settings/SettingsAppScreen;

    move-result-object v10

    :cond_8
    invoke-virtual {v6, v5}, Lj20/bk;->F(Lj20/c1;)Ljava/util/ArrayList;

    move-result-object v0

    invoke-static {v0}, Lp52/b2;->D9(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    move-object v13, v0

    check-cast v13, Lj20/c1;

    sget-object v13, Lj20/c1;->K2:Lj20/c1;

    if-eq v5, v13, :cond_9

    const/4 v0, 0x0

    :cond_9
    check-cast v0, Lj20/c1;

    if-eqz v0, :cond_a

    move-object v5, v0

    :cond_a
    invoke-static {v5}, Lcom/anthropic/claude/settings/g;->B(Lj20/c1;)Lcom/anthropic/claude/settings/SettingsAppScreen;

    move-result-object v5

    instance-of v0, v5, Lcom/anthropic/claude/settings/SettingsAppScreen$ReflectScreen;

    if-eqz v0, :cond_b

    new-instance v5, Lcom/anthropic/claude/settings/SettingsAppScreen$ReflectScreen;

    sget-object v0, Lj20/t;->CH:Lj20/t;

    invoke-direct {v5, v0}, Lcom/anthropic/claude/settings/SettingsAppScreen$ReflectScreen;-><init>(Lj20/t;)V

    :cond_b
    const/4 v14, 0x0

    if-eqz v10, :cond_c

    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v13

    if-eq v0, v13, :cond_c

    move-object v14, v10

    :cond_c
    const/4 v0, 0x2

    new-array v0, v0, [Lcom/anthropic/claude/settings/SettingsAppScreen;

    const/4 v13, 0x0

    aput-object v14, v0, v13

    const/4 v10, 0x1

    aput-object v5, v0, v10

    invoke-static {v0}, Lp52/t;->C0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    new-instance v5, Lj20/br;

    const/16 v10, 0x1e

    invoke-direct {v5, v10, v0, v13}, Lj20/br;-><init>(ILjava/util/List;Z)V

    new-instance v0, Lj20/bv;

    invoke-direct/range {v0 .. v5}, Lj20/bv;-><init>(Ljava/lang/String;Ljava/lang/String;Lg98/d;Ljava/lang/String;Lj20/br;)V

    invoke-virtual {v8, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_1

    :cond_d
    invoke-virtual {p0, v13}, Lh9/bf;->Z(Z)V

    invoke-virtual {p0, v8}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {p0}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v1

    if-nez v0, :cond_e

    if-ne v1, v11, :cond_f

    :cond_e
    invoke-virtual {p0, v8}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    move-object v1, v8

    :cond_f
    check-cast v1, Ljava/util/List;

    return-object v1
.end method
