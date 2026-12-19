.class public final synthetic Lcom/anthropic/claude/chat/bottomsheet/df;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Le25/j;
.implements Lp70/k;


# instance fields
.field public final synthetic CF:Le25/m;


# direct methods
.method public constructor <init>(Le25/m;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/chat/bottomsheet/df;->CF:Le25/m;

    return-void
.end method


# virtual methods
.method public final F()Lp51/d;
    .locals 7

    new-instance v0, Lp70/n;

    const-string v5, "efb4592f266e"

    iget-object v2, p0, Lcom/anthropic/claude/chat/bottomsheet/df;->CF:Le25/m;

    const-string v4, ""

    const/4 v1, 0x3

    const/4 v3, 0x0

    const/4 v6, 0x0

    invoke-direct/range {v0 .. v6}, Lp70/m;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    instance-of v0, p1, Le25/j;

    if-eqz v0, :cond_0

    instance-of v0, p1, Lp70/k;

    if-eqz v0, :cond_0

    invoke-interface {p0}, Lp70/k;->F()Lp51/d;

    move-result-object p0

    check-cast p1, Lp70/k;

    invoke-interface {p1}, Lp70/k;->F()Lp51/d;

    move-result-object v0

    invoke-static {p0, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final hashCode()I
    .locals 1

    invoke-interface {p0}, Lp70/k;->F()Lp51/d;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    return v0
.end method
