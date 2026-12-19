.class public abstract Lcom/anthropic/claude/settings/f;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final B:Ljava/util/Map;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    sget-object v0, Lf51/h;->B:Lp51/k;

    invoke-static {v0}, Lp52/bl;->B8(Lp51/k;)Ljava/util/Map;

    move-result-object v0

    sput-object v0, Lcom/anthropic/claude/settings/f;->B:Ljava/util/Map;

    return-void
.end method

.method public static final B(Lh64/l;Lg68/b;Lp69/b;Lp69/b;Lp69/b;Lp69/g;)Lj20/br;
    .locals 10

    iget-object v3, p0, Lh64/l;->B:Ljava/lang/String;

    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    move-result v0

    const/4 v2, 0x2

    const/16 v4, 0x1f

    const/4 v5, 0x3

    const/16 v6, 0x16

    const/4 v7, 0x0

    const/16 v8, 0x1e

    const/4 v9, 0x1

    sparse-switch v0, :sswitch_data_0

    goto/16 :goto_2

    :sswitch_0
    const-string v0, "connectors/directory"

    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_d

    iget-object v0, p0, Lh64/l;->G:Lh64/f;

    instance-of v1, v0, Lh64/d;

    if-eqz v1, :cond_0

    check-cast v0, Lh64/d;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    const/4 v3, 0x0

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lh64/d;->B38()Ljava/lang/String;

    move-result-object v0

    invoke-interface {p5, v0}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ld08/x;

    if-eqz v0, :cond_1

    new-instance v3, Lcom/anthropic/claude/settings/SettingsAppScreen$ConnectorDirectoryDetail;

    invoke-direct {v3, v0}, Lcom/anthropic/claude/settings/SettingsAppScreen$ConnectorDirectoryDetail;-><init>(Ld08/x;)V

    :cond_1
    new-array v0, v5, [Lcom/anthropic/claude/settings/SettingsAppScreen;

    sget-object v1, Lcom/anthropic/claude/settings/SettingsAppScreen$ConnectorsScreen;->INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$ConnectorsScreen;

    aput-object v1, v0, v7

    sget-object v1, Lcom/anthropic/claude/settings/SettingsAppScreen$ConnectorDirectory;->INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$ConnectorDirectory;

    aput-object v1, v0, v9

    aput-object v3, v0, v2

    invoke-static {v0}, Lp52/t;->C0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    new-instance v1, Lj20/br;

    invoke-direct {v1, v8, v0, v7}, Lj20/br;-><init>(ILjava/util/List;Z)V

    return-object v1

    :sswitch_1
    const-string v0, "notifications"

    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_d

    new-instance v0, Lj20/br;

    sget-object v1, Lcom/anthropic/claude/settings/SettingsAppScreen$NotificationSettingsScreen;->INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$NotificationSettingsScreen;

    invoke-static {v1}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-direct {v0, v8, v1, v7}, Lj20/br;-><init>(ILjava/util/List;Z)V

    return-object v0

    :sswitch_2
    const-string v0, "reflect"

    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_d

    invoke-interface {p4}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_2

    new-instance v0, Lj20/br;

    new-instance v1, Lcom/anthropic/claude/settings/SettingsAppScreen$ReflectScreen;

    sget-object v2, Lj20/t;->CG:Lj20/t;

    invoke-direct {v1, v2}, Lcom/anthropic/claude/settings/SettingsAppScreen$ReflectScreen;-><init>(Lj20/t;)V

    invoke-static {v1}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-direct {v0, v8, v1, v7}, Lj20/br;-><init>(ILjava/util/List;Z)V

    return-object v0

    :cond_2
    new-instance v0, Lj20/br;

    invoke-direct {v0, v4, v7, v7}, Lj20/br;-><init>(ILjava/util/List;Z)V

    return-object v0

    :sswitch_3
    const-string v0, "capabilities?memory"

    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_d

    new-instance v0, Lj20/br;

    new-instance v1, Lcom/anthropic/claude/settings/SettingsAppScreen$YourClaudeScreen;

    invoke-direct {v1, v5}, Lcom/anthropic/claude/settings/SettingsAppScreen$YourClaudeScreen;-><init>(I)V

    invoke-static {v1}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-direct {v0, v8, v1, v7}, Lj20/br;-><init>(ILjava/util/List;Z)V

    return-object v0

    :sswitch_4
    const-string v0, "usage"

    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_d

    iget-object v0, p0, Lh64/l;->B:Ljava/lang/String;

    invoke-static {v0, p2, p3}, Lcom/anthropic/claude/settings/f;->C(Ljava/lang/String;Lp69/b;Lp69/b;)I

    move-result p2

    if-nez p2, :cond_3

    new-instance v0, Lj20/br;

    new-instance v1, Lcom/anthropic/claude/settings/SettingsAppScreen$UsageScreen;

    iget-boolean p0, p0, Lh64/l;->F:Z

    invoke-direct {v1, p0}, Lcom/anthropic/claude/settings/SettingsAppScreen$UsageScreen;-><init>(Z)V

    invoke-static {v1}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-direct {v0, v8, v1, v7}, Lj20/br;-><init>(ILjava/util/List;Z)V

    return-object v0

    :cond_3
    new-instance v0, Lj20/br;

    invoke-direct {v0, v4, v7, v7}, Lj20/br;-><init>(ILjava/util/List;Z)V

    return-object v0

    :sswitch_5
    const-string v0, "capabilities?memory-apps-or-web"

    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_a

    goto/16 :goto_2

    :sswitch_6
    const-string v0, "billing"

    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_d

    new-instance v0, Lj20/br;

    sget-object v1, Lcom/anthropic/claude/settings/SettingsAppScreen$BillingScreen;->INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$BillingScreen;

    invoke-static {v1}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-direct {v0, v8, v1, v7}, Lj20/br;-><init>(ILjava/util/List;Z)V

    return-object v0

    :sswitch_7
    const-string v0, "capabilities/memory-files"

    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_d

    invoke-virtual {p1}, Lg68/b;->G()Lc78/dh;

    move-result-object p1

    invoke-static {p1}, Lf07/t;->BH(Lc78/dh;)Z

    move-result v0

    if-eqz v0, :cond_8

    new-instance v4, Lj20/br;

    new-instance v0, Lcom/anthropic/claude/settings/SettingsAppScreen$YourClaudeScreen;

    invoke-direct {v0, v5}, Lcom/anthropic/claude/settings/SettingsAppScreen$YourClaudeScreen;-><init>(I)V

    invoke-static {v0}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v6

    iget-object v3, p0, Lh64/l;->C:Lh64/k;

    sget-object v0, Lh64/h;->CH:Lh64/h;

    invoke-static {v3, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    new-instance v0, Lcom/anthropic/claude/settings/SettingsAppScreen$MemoryFilesScreen;

    sget-object v1, Lc70/pf;->CJ:Lc70/pf;

    invoke-direct {v0, v1}, Lcom/anthropic/claude/settings/SettingsAppScreen$MemoryFilesScreen;-><init>(Lc70/pf;)V

    invoke-static {v0}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    goto :goto_1

    :cond_4
    instance-of v0, v3, Lh64/j;

    if-eqz v0, :cond_5

    new-instance v0, Lcom/anthropic/claude/settings/SettingsAppScreen$MemoryFilesScreen;

    check-cast v3, Lh64/j;

    invoke-virtual {v3}, Lh64/j;->B38()Ljava/lang/String;

    move-result-object v1

    sget-object v2, Lc70/pf;->CK:Lc70/pf;

    invoke-direct {v0, v2, v1}, Lcom/anthropic/claude/settings/SettingsAppScreen$MemoryFilesScreen;-><init>(Lc70/pf;Ljava/lang/String;)V

    invoke-static {v0}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    goto :goto_1

    :cond_5
    instance-of v0, v3, Lh64/g;

    sget-object v1, Lc70/pf;->CG:Lc70/pf;

    if-eqz v0, :cond_6

    new-instance v5, Lcom/anthropic/claude/settings/SettingsAppScreen$MemoryFilesScreen;

    invoke-direct {v5, v1}, Lcom/anthropic/claude/settings/SettingsAppScreen$MemoryFilesScreen;-><init>(Lc70/pf;)V

    new-instance v0, Lcom/anthropic/claude/settings/SettingsAppScreen$MemoryFileDetailScreen;

    check-cast v3, Lh64/g;

    invoke-virtual {v3}, Lh64/g;->B38()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Lcom/anthropic/claude/settings/SettingsAppScreen$MemoryFileDetailScreen;-><init>(Ljava/lang/String;)V

    new-array v1, v2, [Lcom/anthropic/claude/settings/SettingsAppScreen;

    aput-object v5, v1, v7

    aput-object v0, v1, v9

    invoke-static {v1}, Lp52/v;->T([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    goto :goto_1

    :cond_6
    if-nez v3, :cond_7

    new-instance v0, Lcom/anthropic/claude/settings/SettingsAppScreen$MemoryFilesScreen;

    invoke-direct {v0, v1}, Lcom/anthropic/claude/settings/SettingsAppScreen$MemoryFilesScreen;-><init>(Lc70/pf;)V

    invoke-static {v0}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    :goto_1
    invoke-static {v6, v0}, Lp52/b2;->CZ(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/ArrayList;

    move-result-object v0

    invoke-direct {v4, v8, v0, v7}, Lj20/br;-><init>(ILjava/util/List;Z)V

    return-object v4

    :cond_7
    invoke-static {}, Lo80/k;->X()V

    return-object v7

    :cond_8
    new-instance v0, Lj20/br;

    new-instance v1, Lcom/anthropic/claude/settings/SettingsAppScreen$YourClaudeScreen;

    invoke-direct {v1, v5}, Lcom/anthropic/claude/settings/SettingsAppScreen$YourClaudeScreen;-><init>(I)V

    invoke-static {v1}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-direct {v0, v8, v1, v7}, Lj20/br;-><init>(ILjava/util/List;Z)V

    return-object v0

    :sswitch_8
    const-string v0, "connectors"

    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_d

    iget-object p0, p0, Lh64/l;->D:Lh64/b;

    const/4 v3, 0x0

    if-eqz p0, :cond_9

    new-instance v3, Lcom/anthropic/claude/settings/SettingsAppScreen$AddCustomConnectorWebScreen;

    sget-object v0, Lf52/b8;->CN:Lf52/b8;

    invoke-virtual {p0}, Lh64/b;->B38()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v3, v0, v1}, Lcom/anthropic/claude/settings/SettingsAppScreen$AddCustomConnectorWebScreen;-><init>(Lf52/b8;Ljava/lang/String;)V

    :cond_9
    new-array v0, v2, [Lcom/anthropic/claude/settings/SettingsAppScreen;

    sget-object v1, Lcom/anthropic/claude/settings/SettingsAppScreen$ConnectorsScreen;->INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$ConnectorsScreen;

    aput-object v1, v0, v7

    aput-object v3, v0, v9

    invoke-static {v0}, Lp52/t;->C0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    new-instance v1, Lj20/br;

    invoke-direct {v1, v8, v0, v7}, Lj20/br;-><init>(ILjava/util/List;Z)V

    return-object v1

    :sswitch_9
    const-string v0, "capabilities?memory-apps"

    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_d

    :cond_a
    new-instance v0, Lj20/br;

    new-instance v1, Lcom/anthropic/claude/settings/SettingsAppScreen$YourClaudeScreen;

    invoke-direct {v1, v9}, Lcom/anthropic/claude/settings/SettingsAppScreen$YourClaudeScreen;-><init>(I)V

    invoke-static {v1}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-direct {v0, v8, v1, v7}, Lj20/br;-><init>(ILjava/util/List;Z)V

    return-object v0

    :sswitch_a
    const-string v0, "account"

    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_d

    new-instance v0, Lj20/br;

    new-instance v1, Lcom/anthropic/claude/settings/SettingsAppScreen$ProfileScreen;

    invoke-direct {v1}, Lcom/anthropic/claude/settings/SettingsAppScreen$ProfileScreen;-><init>()V

    invoke-static {v1}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-direct {v0, v8, v1, v7}, Lj20/br;-><init>(ILjava/util/List;Z)V

    return-object v0

    :sswitch_b
    const-string v0, "data-privacy-controls"

    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_d

    new-instance v0, Lj20/br;

    sget-object v1, Lcom/anthropic/claude/settings/SettingsAppScreen$PrivacyScreen;->INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$PrivacyScreen;

    invoke-static {v1}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-direct {v0, v8, v1, v7}, Lj20/br;-><init>(ILjava/util/List;Z)V

    return-object v0

    :sswitch_c
    const-string v0, "account/passkeys"

    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_d

    iget-boolean p0, p0, Lh64/l;->H:Z

    if-eqz p0, :cond_b

    new-instance v0, Lj20/br;

    sget-object v1, Lcom/anthropic/claude/settings/SettingsAppScreen$PasskeysScreen;->INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$PasskeysScreen;

    invoke-static {v1}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-direct {v0, v6, v1, v7}, Lj20/br;-><init>(ILjava/util/List;Z)V

    return-object v0

    :cond_b
    new-instance v3, Lj20/br;

    new-instance v0, Lcom/anthropic/claude/settings/SettingsAppScreen$ProfileScreen;

    invoke-direct {v0}, Lcom/anthropic/claude/settings/SettingsAppScreen$ProfileScreen;-><init>()V

    new-array v1, v2, [Lcom/anthropic/claude/settings/SettingsAppScreen;

    aput-object v0, v1, v7

    sget-object v0, Lcom/anthropic/claude/settings/SettingsAppScreen$PasskeysScreen;->INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$PasskeysScreen;

    aput-object v0, v1, v9

    invoke-static {v1}, Lp52/v;->T([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-direct {v3, v8, v0, v7}, Lj20/br;-><init>(ILjava/util/List;Z)V

    return-object v3

    :sswitch_d
    const-string v0, "capabilities"

    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_d

    new-instance v0, Lj20/br;

    sget-object v1, Lcom/anthropic/claude/settings/SettingsAppScreen$CapabilitiesScreen;->INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$CapabilitiesScreen;

    invoke-static {v1}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-direct {v0, v8, v1, v7}, Lj20/br;-><init>(ILjava/util/List;Z)V

    return-object v0

    :sswitch_e
    const-string v0, "capabilities/saved-logins"

    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_d

    iget-boolean p0, p0, Lh64/l;->H:Z

    if-eqz p0, :cond_c

    new-instance v0, Lj20/br;

    sget-object v1, Lcom/anthropic/claude/settings/SettingsAppScreen$SavedLoginsScreen;->INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$SavedLoginsScreen;

    invoke-static {v1}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-direct {v0, v6, v1, v7}, Lj20/br;-><init>(ILjava/util/List;Z)V

    return-object v0

    :cond_c
    new-instance v3, Lj20/br;

    new-array v0, v2, [Lcom/anthropic/claude/settings/SettingsAppScreen;

    sget-object v1, Lcom/anthropic/claude/settings/SettingsAppScreen$CapabilitiesScreen;->INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$CapabilitiesScreen;

    aput-object v1, v0, v7

    sget-object v1, Lcom/anthropic/claude/settings/SettingsAppScreen$SavedLoginsScreen;->INSTANCE:Lcom/anthropic/claude/settings/SettingsAppScreen$SavedLoginsScreen;

    aput-object v1, v0, v9

    invoke-static {v0}, Lp52/v;->T([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-direct {v3, v8, v0, v7}, Lj20/br;-><init>(ILjava/util/List;Z)V

    return-object v3

    :sswitch_f
    const-string v0, "guest-pass"

    invoke-virtual {v3, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_e

    :cond_d
    :goto_2
    new-instance v0, Lj20/br;

    invoke-direct {v0, v4, v7, v7}, Lj20/br;-><init>(ILjava/util/List;Z)V

    return-object v0

    :cond_e
    new-instance v3, Lj20/br;

    iget-object p0, p0, Lh64/l;->B:Ljava/lang/String;

    invoke-static {p0, p2, p3}, Lcom/anthropic/claude/settings/f;->C(Ljava/lang/String;Lp69/b;Lp69/b;)I

    move-result p2

    const/4 v0, 0x1

    if-eqz p2, :cond_f

    const/4 v0, 0x0

    :cond_f
    const/16 v1, 0x1d

    invoke-direct {v3, v1, v7, v0}, Lj20/br;-><init>(ILjava/util/List;Z)V

    return-object v3

    nop

    :sswitch_data_0
    .sparse-switch
        -0x6b48c11a -> :sswitch_f
        -0x61544217 -> :sswitch_e
        -0x58aaf04a -> :sswitch_d
        -0x537ae4d9 -> :sswitch_c
        -0x49ffc0e2 -> :sswitch_b
        -0x462c75d3 -> :sswitch_a
        -0x3b22f72b -> :sswitch_9
        -0x2e3b6a3a -> :sswitch_8
        -0x11291f9c -> :sswitch_7
        -0x68bdd85 -> :sswitch_6
        0x835c62 -> :sswitch_5
        0x6a67da1 -> :sswitch_4
        0x2f2d498a -> :sswitch_3
        0x40afd6bd -> :sswitch_2
        0x4bd694e8 -> :sswitch_1
        0x51cc7964 -> :sswitch_0
    .end sparse-switch
.end method

.method public static final C(Ljava/lang/String;Lp69/b;Lp69/b;)I
    .locals 2

    const-string v0, "guest-pass"

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    invoke-interface {p1}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    return v1

    :cond_1
    const-string v0, "usage"

    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_2

    invoke-interface {p2}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_2

    const/4 v0, 0x2

    return v0

    :cond_2
    return v1
.end method
