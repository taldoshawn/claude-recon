.class public final Lcom/anthropic/claude/settings/SettingsAppScreen$ProfileScreen;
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
    name = "ProfileScreen"
.end annotation


# static fields
.field public static final a:Ljava/lang/String; = "com.anthropic.claude.settings.SettingsAppScreen.ProfileScreen\nopenedByTwoPanes\nczZ"


# instance fields
.field public final B:Z


# direct methods
.method public synthetic constructor <init>()V
    .locals 1

    .line 64
    const/4 v0, 0x0

    .line 65
    invoke-direct {p0, v0}, Lcom/anthropic/claude/settings/SettingsAppScreen$ProfileScreen;-><init>(Z)V

    return-void
.end method

.method public constructor <init>(Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, Lcom/anthropic/claude/settings/SettingsAppScreen$ProfileScreen;->B:Z

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    instance-of v0, p1, Lcom/anthropic/claude/settings/SettingsAppScreen$ProfileScreen;

    return v0
.end method

.method public final hashCode()I
    .locals 1

    const-class v0, Lcom/anthropic/claude/settings/SettingsAppScreen$ProfileScreen;

    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v0

    invoke-virtual {v0}, Lp70/h;->hashCode()I

    move-result v0

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    const-string v0, "ProfileScreen"

    return-object v0
.end method
