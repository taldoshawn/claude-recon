.class public final Lcom/anthropic/claude/code/remote/navigation/CodeOriginalChat;
.super Lg51/c;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/code/remote/navigation/OpensBesideProjectChat;


# static fields
.field public static final a:Ljava/lang/String; = "com.anthropic.claude.code.remote.navigation.CodeOriginalChat\nparams\nbesideItsChat\nc:MzZ"


# instance fields
.field public final B:Lf16/bx9;

.field public final C:Z


# direct methods
.method public constructor <init>(Lf16/bx9;Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/code/remote/navigation/CodeOriginalChat;->B:Lf16/bx9;

    iput-boolean p2, p0, Lcom/anthropic/claude/code/remote/navigation/CodeOriginalChat;->C:Z

    return-void
.end method


# virtual methods
.method public final BD()I
    .locals 1

    const/4 v0, 0x2

    return v0
.end method

.method public final T7(Z)Lcom/anthropic/claude/code/remote/navigation/OpensBesideProjectChat;
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/navigation/CodeOriginalChat;->B:Lf16/bx9;

    new-instance v0, Lcom/anthropic/claude/code/remote/navigation/CodeOriginalChat;

    invoke-direct {v0, p0, p1}, Lcom/anthropic/claude/code/remote/navigation/CodeOriginalChat;-><init>(Lf16/bx9;Z)V

    return-object v0
.end method

.method public final VT()Z
    .locals 1

    iget-boolean v0, p0, Lcom/anthropic/claude/code/remote/navigation/CodeOriginalChat;->C:Z

    return v0
.end method
