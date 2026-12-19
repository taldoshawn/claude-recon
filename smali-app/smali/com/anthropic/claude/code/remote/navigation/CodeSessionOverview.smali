.class public final Lcom/anthropic/claude/code/remote/navigation/CodeSessionOverview;
.super Lg51/c;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/code/remote/navigation/OpensBesideProjectChat;
.implements Lk58/m;


# static fields
.field public static final a:Ljava/lang/String; = "com.anthropic.claude.code.remote.navigation.CodeSessionOverview\nparams\nbesideItsChat\nc:MzZ"


# instance fields
.field public final B:Lf16/dg0;

.field public final C:Z


# direct methods
.method public constructor <init>(Lf16/dg0;Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/code/remote/navigation/CodeSessionOverview;->B:Lf16/dg0;

    iput-boolean p2, p0, Lcom/anthropic/claude/code/remote/navigation/CodeSessionOverview;->C:Z

    return-void
.end method


# virtual methods
.method public final BD()I
    .locals 1

    const/4 v0, 0x3

    return v0
.end method

.method public final JD(Lcom/anthropic/router/model/Destination;)Z
    .locals 3

    instance-of v0, p1, Lcom/anthropic/claude/code/remote/navigation/CodeRemoteSession;

    if-eqz v0, :cond_2

    check-cast p1, Lcom/anthropic/claude/code/remote/navigation/CodeRemoteSession;

    iget-object v0, p1, Lcom/anthropic/claude/code/remote/navigation/CodeRemoteSession;->B:Lf16/w6;

    invoke-virtual {v0}, Lf16/w6;->W2()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-static {v0}, Lj77/z;->C0(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    :cond_0
    iget-object p0, p0, Lcom/anthropic/claude/code/remote/navigation/CodeSessionOverview;->B:Lf16/dg0;

    invoke-virtual {p0}, Lf16/dg0;->B38()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lj77/z;->C0(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/4 v2, 0x0

    if-eqz v1, :cond_1

    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    :cond_1
    if-eqz v2, :cond_2

    const/4 v0, 0x1

    return v0

    :cond_2
    const/4 v0, 0x0

    return v0
.end method

.method public final T7(Z)Lcom/anthropic/claude/code/remote/navigation/OpensBesideProjectChat;
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/navigation/CodeSessionOverview;->B:Lf16/dg0;

    new-instance v0, Lcom/anthropic/claude/code/remote/navigation/CodeSessionOverview;

    invoke-direct {v0, p0, p1}, Lcom/anthropic/claude/code/remote/navigation/CodeSessionOverview;-><init>(Lf16/dg0;Z)V

    return-object v0
.end method

.method public final VT()Z
    .locals 1

    iget-boolean v0, p0, Lcom/anthropic/claude/code/remote/navigation/CodeSessionOverview;->C:Z

    return v0
.end method

.method public final getKey()Ljava/lang/Object;
    .locals 2

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/navigation/CodeSessionOverview;->B:Lf16/dg0;

    invoke-virtual {p0}, Lf16/dg0;->B38()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lj77/z;->C0(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    new-instance v1, Lk32/f5;

    invoke-direct {v1, v0}, Lk32/f5;-><init>(Ljava/lang/String;)V

    return-object v1
.end method

.method public final getParent()Lcom/anthropic/router/model/Destination;
    .locals 11

    new-instance v10, Lcom/anthropic/claude/code/remote/navigation/CodeRemoteSession;

    new-instance v0, Lf16/w6;

    iget-object v1, p0, Lcom/anthropic/claude/code/remote/navigation/CodeSessionOverview;->B:Lf16/dg0;

    invoke-virtual {v1}, Lf16/dg0;->B38()Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/16 v9, 0x1fe

    invoke-direct/range {v0 .. v9}, Lf16/w6;-><init>(Ljava/lang/String;ZLf16/bq2;Ljava/lang/String;Lj18/dq0;Lf16/c43;Ljava/lang/String;ZI)V

    iget-object p0, p0, Lcom/anthropic/claude/code/remote/navigation/CodeSessionOverview;->B:Lf16/dg0;

    invoke-virtual {p0}, Lf16/dg0;->B21()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lf16/w6;->B47(Ljava/lang/String;)Lf16/w6;

    move-result-object v0

    invoke-direct {v10, v0, v2}, Lcom/anthropic/claude/code/remote/navigation/CodeRemoteSession;-><init>(Lf16/w6;Z)V

    return-object v10
.end method
