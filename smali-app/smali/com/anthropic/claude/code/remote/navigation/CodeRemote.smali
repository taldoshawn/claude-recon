.class public final Lcom/anthropic/claude/code/remote/navigation/CodeRemote;
.super Lg51/b;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/code/remote/navigation/CodePage;
.implements Lk58/l;
.implements Lk58/d0;


# static fields
.field public static final INSTANCE:Lcom/anthropic/claude/code/remote/navigation/CodeRemote;

.field public static final a:Ljava/lang/String; = "com.anthropic.claude.code.remote.navigation.CodeRemote\no"


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lcom/anthropic/claude/code/remote/navigation/CodeRemote;

    const v1, 0x6cd3ad05

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lg51/b;-><init>(ILjava/lang/String;)V

    sput-object v0, Lcom/anthropic/claude/code/remote/navigation/CodeRemote;->INSTANCE:Lcom/anthropic/claude/code/remote/navigation/CodeRemote;

    return-void
.end method


# virtual methods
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

    const-string v0, "CodeRemote"

    return-object v0
.end method
