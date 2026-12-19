.class public final Lcom/anthropic/claude/settings/navigation/SettingsPageHint;
.super Lg51/c;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/settings/navigation/SettingsHint;


# instance fields
.field public final B:Ljava/lang/String;

.field public final C:Lh64/b;

.field public final D:Lh64/f;

.field public final F:Z


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Lh64/b;Lh64/f;)V
    .locals 1

    .line 64
    const/4 v0, 0x0

    .line 65
    invoke-direct {p0, p1, p2, p3, v0}, Lcom/anthropic/claude/settings/navigation/SettingsPageHint;-><init>(Ljava/lang/String;Lh64/b;Lh64/f;Z)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lh64/b;Lh64/f;Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/settings/navigation/SettingsPageHint;->B:Ljava/lang/String;

    iput-object p2, p0, Lcom/anthropic/claude/settings/navigation/SettingsPageHint;->C:Lh64/b;

    iput-object p3, p0, Lcom/anthropic/claude/settings/navigation/SettingsPageHint;->D:Lh64/f;

    iput-boolean p4, p0, Lcom/anthropic/claude/settings/navigation/SettingsPageHint;->F:Z

    return-void
.end method


# virtual methods
.method public final B38()Lh64/b;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/settings/navigation/SettingsPageHint;->C:Lh64/b;

    return-object v0
.end method

.method public final B39()Lh64/f;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/settings/navigation/SettingsPageHint;->D:Lh64/f;

    return-object v0
.end method

.method public final B40()Z
    .locals 1

    iget-boolean v0, p0, Lcom/anthropic/claude/settings/navigation/SettingsPageHint;->F:Z

    return v0
.end method

.method public final B41()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/settings/navigation/SettingsPageHint;->B:Ljava/lang/String;

    return-object v0
.end method

.method public final B42(Ljava/lang/String;)Lcom/anthropic/claude/settings/navigation/SettingsPageHint;
    .locals 4

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    const-string v0, "Widget"

    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    :cond_0
    iget-object v1, p0, Lcom/anthropic/claude/settings/navigation/SettingsPageHint;->B:Ljava/lang/String;

    iget-object v2, p0, Lcom/anthropic/claude/settings/navigation/SettingsPageHint;->C:Lh64/b;

    iget-object p0, p0, Lcom/anthropic/claude/settings/navigation/SettingsPageHint;->D:Lh64/f;

    new-instance v3, Lcom/anthropic/claude/settings/navigation/SettingsPageHint;

    invoke-direct {v3, v1, v2, p0, v0}, Lcom/anthropic/claude/settings/navigation/SettingsPageHint;-><init>(Ljava/lang/String;Lh64/b;Lh64/f;Z)V

    return-object v3
.end method
