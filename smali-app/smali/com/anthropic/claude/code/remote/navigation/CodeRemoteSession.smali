.class public final Lcom/anthropic/claude/code/remote/navigation/CodeRemoteSession;
.super Lg51/c;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/code/remote/navigation/OpensBesideProjectChat;
.implements Lk58/m;
.implements Lk58/cv;
.implements Lk58/dn;
.implements Lk58/c5;


# static fields
.field public static final a:Ljava/lang/String; = "com.anthropic.claude.code.remote.navigation.CodeRemoteSession\nparams\nbesideItsChat\nc:MzZ"


# instance fields
.field public final B:Lf16/w6;

.field public final C:Z


# direct methods
.method public constructor <init>(Lf16/w6;Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/code/remote/navigation/CodeRemoteSession;->B:Lf16/w6;

    iput-boolean p2, p0, Lcom/anthropic/claude/code/remote/navigation/CodeRemoteSession;->C:Z

    return-void
.end method

.method public static B38(Lcom/anthropic/claude/code/remote/navigation/CodeRemoteSession;Lf16/w6;ZI)Lcom/anthropic/claude/code/remote/navigation/CodeRemoteSession;
    .locals 1

    and-int/lit8 v0, p3, 0x1

    if-eqz v0, :cond_0

    iget-object p1, p0, Lcom/anthropic/claude/code/remote/navigation/CodeRemoteSession;->B:Lf16/w6;

    :cond_0
    and-int/lit8 v0, p3, 0x2

    if-eqz v0, :cond_1

    iget-boolean p2, p0, Lcom/anthropic/claude/code/remote/navigation/CodeRemoteSession;->C:Z

    :cond_1
    new-instance v0, Lcom/anthropic/claude/code/remote/navigation/CodeRemoteSession;

    invoke-direct {v0, p1, p2}, Lcom/anthropic/claude/code/remote/navigation/CodeRemoteSession;-><init>(Lf16/w6;Z)V

    return-object v0
.end method


# virtual methods
.method public final B35()Ljava/lang/String;
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/navigation/CodeRemoteSession;->B:Lf16/w6;

    invoke-virtual {p0}, Lf16/w6;->W2()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final BD()I
    .locals 1

    const/4 v0, 0x2

    return v0
.end method

.method public final K2()I
    .locals 1

    invoke-virtual {p0}, Lcom/anthropic/claude/code/remote/navigation/CodeRemoteSession;->SD()I

    move-result v0

    return v0
.end method

.method public final SD()I
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/navigation/CodeRemoteSession;->B:Lf16/w6;

    invoke-virtual {v0}, Lf16/w6;->W2()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_0

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/navigation/CodeRemoteSession;->B:Lf16/w6;

    invoke-virtual {p0}, Lf16/w6;->B40()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x3

    return v0
.end method

.method public final T7(Z)Lcom/anthropic/claude/code/remote/navigation/OpensBesideProjectChat;
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-static {p0, v0, p1, v1}, Lcom/anthropic/claude/code/remote/navigation/CodeRemoteSession;->B38(Lcom/anthropic/claude/code/remote/navigation/CodeRemoteSession;Lf16/w6;ZI)Lcom/anthropic/claude/code/remote/navigation/CodeRemoteSession;

    move-result-object v0

    return-object v0
.end method

.method public final VM()Z
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/navigation/CodeRemoteSession;->B:Lf16/w6;

    invoke-virtual {p0}, Lf16/w6;->VM()Z

    move-result v0

    return v0
.end method

.method public final VT()Z
    .locals 1

    iget-boolean v0, p0, Lcom/anthropic/claude/code/remote/navigation/CodeRemoteSession;->C:Z

    return v0
.end method

.method public final VX(Lcom/anthropic/router/model/Destination;)Z
    .locals 2

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/navigation/CodeRemoteSession;->B:Lf16/w6;

    invoke-virtual {v0}, Lf16/w6;->W2()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_3

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/navigation/CodeRemoteSession;->B:Lf16/w6;

    invoke-virtual {v0}, Lf16/w6;->B41()Z

    move-result v0

    if-nez v0, :cond_3

    instance-of v0, p1, Lcom/anthropic/claude/code/remote/navigation/CodeRemoteSession;

    if-eqz v0, :cond_3

    check-cast p1, Lcom/anthropic/claude/code/remote/navigation/CodeRemoteSession;

    iget-object v0, p1, Lcom/anthropic/claude/code/remote/navigation/CodeRemoteSession;->B:Lf16/w6;

    invoke-virtual {v0}, Lf16/w6;->VM()Z

    move-result v0

    if-nez v0, :cond_3

    iget-object v0, p1, Lcom/anthropic/claude/code/remote/navigation/CodeRemoteSession;->B:Lf16/w6;

    invoke-virtual {v0}, Lf16/w6;->B44()Lj18/dq0;

    move-result-object v0

    iget-object v1, p0, Lcom/anthropic/claude/code/remote/navigation/CodeRemoteSession;->B:Lf16/w6;

    invoke-virtual {v1}, Lf16/w6;->B44()Lj18/dq0;

    move-result-object v1

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    iget-object v0, p1, Lcom/anthropic/claude/code/remote/navigation/CodeRemoteSession;->B:Lf16/w6;

    invoke-virtual {v0}, Lf16/w6;->B43()Ljava/lang/String;

    move-result-object v0

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/navigation/CodeRemoteSession;->B:Lf16/w6;

    invoke-virtual {p0}, Lf16/w6;->B43()Ljava/lang/String;

    move-result-object v1

    if-nez v0, :cond_1

    const/4 v0, 0x1

    if-eqz v1, :cond_2

    :cond_0
    const/4 v0, 0x0

    goto :goto_0

    :cond_1
    if-eqz v1, :cond_0

    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    :cond_2
    :goto_0
    if-eqz v0, :cond_3

    const/4 v0, 0x1

    return v0

    :cond_3
    const/4 v0, 0x0

    return v0
.end method

.method public final XM(Lcom/anthropic/router/model/Destination;)Z
    .locals 1

    instance-of v0, p1, Lcom/anthropic/claude/code/remote/navigation/CodeRemoteSession;

    if-eqz v0, :cond_0

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/navigation/CodeRemoteSession;->B:Lf16/w6;

    check-cast p1, Lcom/anthropic/claude/code/remote/navigation/CodeRemoteSession;

    iget-object v0, p1, Lcom/anthropic/claude/code/remote/navigation/CodeRemoteSession;->B:Lf16/w6;

    invoke-virtual {p0, v0}, Lf16/w6;->B45(Lf16/w6;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final getKey()Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/navigation/CodeRemoteSession;->B:Lf16/w6;

    invoke-virtual {v0}, Lf16/w6;->W2()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-static {v0}, Lj77/z;->C0(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    new-instance v1, Lk32/f5;

    invoke-direct {v1, v0}, Lk32/f5;-><init>(Ljava/lang/String;)V

    return-object v1

    :cond_0
    iget-object v0, p0, Lcom/anthropic/claude/code/remote/navigation/CodeRemoteSession;->B:Lf16/w6;

    invoke-virtual {v0}, Lf16/w6;->B40()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_1

    new-instance v1, Lk32/d9;

    invoke-direct {v1, v0}, Lk32/d9;-><init>(Ljava/lang/String;)V

    return-object v1

    :cond_1
    iget-object v0, p0, Lcom/anthropic/claude/code/remote/navigation/CodeRemoteSession;->B:Lf16/w6;

    return-object v0
.end method
