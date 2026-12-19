.class public interface abstract Lcom/anthropic/router/model/Destination;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lg32/j;
.implements Ll04/d;


# virtual methods
.method public B30()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public BD()I
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public CM(Lcom/anthropic/router/model/Destination;)Lcom/anthropic/router/model/Destination;
    .locals 0

    return-object p0
.end method

.method public CT()Ll04/c;
    .locals 1

    sget-object v0, Ll04/b;->CH:Ll04/b;

    return-object v0
.end method

.method public FB()Z
    .locals 2

    invoke-interface {p0}, Lcom/anthropic/router/model/Destination;->BD()I

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    return v1

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public JD(Lcom/anthropic/router/model/Destination;)Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public K2()I
    .locals 1

    const/4 v0, 0x3

    return v0
.end method

.method public P5()I
    .locals 1

    invoke-interface {p0}, Lcom/anthropic/router/model/Destination;->SD()I

    move-result v0

    return v0
.end method

.method public SD()I
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public TH()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public VM()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public VX(Lcom/anthropic/router/model/Destination;)Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public getKey()Ljava/lang/Object;
    .locals 0

    return-object p0
.end method

.method public getParent()Lcom/anthropic/router/model/Destination;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method
