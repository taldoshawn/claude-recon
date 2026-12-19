.class public interface abstract Lcom/anthropic/claude/code/remote/navigation/OpensBesideProjectChat;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/anthropic/claude/code/remote/navigation/CodePage;


# virtual methods
.method public CM(Lcom/anthropic/router/model/Destination;)Lcom/anthropic/router/model/Destination;
    .locals 1

    instance-of v0, p1, Lcom/anthropic/claude/code/remote/navigation/OpensBesideProjectChat;

    if-eqz v0, :cond_0

    check-cast p1, Lcom/anthropic/claude/code/remote/navigation/OpensBesideProjectChat;

    invoke-interface {p1}, Lcom/anthropic/claude/code/remote/navigation/OpensBesideProjectChat;->VT()Z

    move-result v0

    invoke-interface {p0, v0}, Lcom/anthropic/claude/code/remote/navigation/OpensBesideProjectChat;->T7(Z)Lcom/anthropic/claude/code/remote/navigation/OpensBesideProjectChat;

    move-result-object p0

    :cond_0
    return-object p0
.end method

.method public FB()Z
    .locals 1

    invoke-interface {p0}, Lcom/anthropic/claude/code/remote/navigation/OpensBesideProjectChat;->VT()Z

    move-result v0

    return v0
.end method

.method public abstract T7(Z)Lcom/anthropic/claude/code/remote/navigation/OpensBesideProjectChat;
.end method

.method public abstract VT()Z
.end method
