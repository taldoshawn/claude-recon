.class public final Lcom/anthropic/claude/settings/SettingsAppScreen$UsageScreen;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/settings/SettingsAppScreen;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/anthropic/claude/settings/SettingsAppScreen;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "UsageScreen"
.end annotation


# static fields
.field public static final a:Ljava/lang/String; = "com.anthropic.claude.settings.SettingsAppScreen.UsageScreen\nfromWidget\nczZ"


# instance fields
.field public final B:Z


# direct methods
.method public constructor <init>(Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, Lcom/anthropic/claude/settings/SettingsAppScreen$UsageScreen;->B:Z

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    instance-of v0, p1, Lcom/anthropic/claude/settings/SettingsAppScreen$UsageScreen;

    return v0
.end method

.method public final hashCode()I
    .locals 1

    const-class v0, Lcom/anthropic/claude/settings/SettingsAppScreen$UsageScreen;

    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v0

    invoke-virtual {v0}, Lp70/h;->hashCode()I

    move-result v0

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    const-string v0, "UsageScreen"

    return-object v0
.end method
