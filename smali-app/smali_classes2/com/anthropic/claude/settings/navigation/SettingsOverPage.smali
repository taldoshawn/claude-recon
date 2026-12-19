.class public final Lcom/anthropic/claude/settings/navigation/SettingsOverPage;
.super Lg51/b;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/router/model/Destination;
.implements Lk58/bw;


# static fields
.field public static final INSTANCE:Lcom/anthropic/claude/settings/navigation/SettingsOverPage;

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.settings.navigation.SettingsOverPage\no"


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/settings/navigation/SettingsOverPage;

    const v1, -0x46830faa

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/settings/navigation/SettingsOverPage;->INSTANCE:Lcom/anthropic/claude/settings/navigation/SettingsOverPage;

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

    const/4 v0, 0x2

    return v0
.end method

.method public final SD()I
    .locals 1

    const/4 v0, 0x3

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    const-string v0, "SettingsOverPage"

    return-object v0
.end method
