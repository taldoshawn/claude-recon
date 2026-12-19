.class public final Lcom/anthropic/claude/settings/SettingsAppScreen$ReflectScreen;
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
    name = "ReflectScreen"
.end annotation


# static fields
.field public static final a:Ljava/lang/String; = "com.anthropic.claude.settings.SettingsAppScreen.ReflectScreen\nentry\nck0M"


# instance fields
.field public final B:Lj20/t;


# direct methods
.method public constructor <init>(Lj20/t;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/settings/SettingsAppScreen$ReflectScreen;->B:Lj20/t;

    return-void
.end method

.method public static a(ILjava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, Lcom/anthropic/claude/settings/SettingsAppScreen$ReflectScreen;

    sget-object v0, Lj20/t;->CF:Lj20/t;

    return-object v0
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    instance-of v0, p1, Lcom/anthropic/claude/settings/SettingsAppScreen$ReflectScreen;

    return v0
.end method

.method public final hashCode()I
    .locals 1

    const-class v0, Lcom/anthropic/claude/settings/SettingsAppScreen$ReflectScreen;

    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v0

    invoke-virtual {v0}, Lp70/h;->hashCode()I

    move-result v0

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    const-string v0, "ReflectScreen"

    return-object v0
.end method
