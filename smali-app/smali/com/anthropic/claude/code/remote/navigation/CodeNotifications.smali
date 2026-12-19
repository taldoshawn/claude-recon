.class public final Lcom/anthropic/claude/code/remote/navigation/CodeNotifications;
.super Lg51/b;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/code/remote/navigation/CodePage;
.implements Lk58/l;


# static fields
.field public static final INSTANCE:Lcom/anthropic/claude/code/remote/navigation/CodeNotifications;

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.code.remote.navigation.CodeNotifications\no"


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/code/remote/navigation/CodeNotifications;

    const v1, -0x2d2424b7

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/code/remote/navigation/CodeNotifications;->INSTANCE:Lcom/anthropic/claude/code/remote/navigation/CodeNotifications;

    return-void
.end method


# virtual methods
.method public final BD()I
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    const-string v0, "CodeNotifications"

    return-object v0
.end method
