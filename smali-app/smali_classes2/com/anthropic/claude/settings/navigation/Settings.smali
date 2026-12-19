.class public final Lcom/anthropic/claude/settings/navigation/Settings;
.super Lg51/b;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/router/model/Destination;
.implements Lk58/bw;
.implements Lk58/l;


# static fields
.field public static final INSTANCE:Lcom/anthropic/claude/settings/navigation/Settings;

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.settings.navigation.Settings\no"


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/settings/navigation/Settings;

    const v1, -0x3f899a4d

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/settings/navigation/Settings;->INSTANCE:Lcom/anthropic/claude/settings/navigation/Settings;

    return-void
.end method


# virtual methods
.method public final B()I
    .locals 1

    const/4 v0, 0x3

    return v0
.end method

.method public final BD()I
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public final VM()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    const-string v0, "Settings"

    return-object v0
.end method
