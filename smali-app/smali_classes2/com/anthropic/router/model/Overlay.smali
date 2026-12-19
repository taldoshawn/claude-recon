.class public interface abstract Lcom/anthropic/router/model/Overlay;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lg32/j;
.implements Ll04/t;


# virtual methods
.method public BH()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public C4()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public CH()Z
    .locals 1

    invoke-interface {p0}, Lcom/anthropic/router/model/Overlay;->CK()Z

    move-result v0

    xor-int/lit8 v0, v0, 0x1

    return v0
.end method

.method public CK()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public DW()Z
    .locals 1

    invoke-interface {p0}, Lcom/anthropic/router/model/Overlay;->CH()Z

    move-result v0

    return v0
.end method

.method public F3(Lcom/anthropic/router/model/Destination;)Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public JT()Z
    .locals 1

    invoke-interface {p0}, Lcom/anthropic/router/model/Overlay;->BH()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-interface {p0}, Lcom/anthropic/router/model/Overlay;->CK()Z

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public K0()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public LZ()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method
