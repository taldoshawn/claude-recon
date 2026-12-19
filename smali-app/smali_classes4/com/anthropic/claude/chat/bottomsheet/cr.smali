.class public final Lcom/anthropic/claude/chat/bottomsheet/cr;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp69/g;


# instance fields
.field public final synthetic CF:Ld98/mm;


# direct methods
.method public constructor <init>(Ld98/mm;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/chat/bottomsheet/cr;->CF:Ld98/mm;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    check-cast p1, Lf88/dl;

    iget-object v0, p1, Lf88/dl;->B:Ljava/lang/String;

    iget-object p0, p0, Lcom/anthropic/claude/chat/bottomsheet/cr;->CF:Ld98/mm;

    iget-object v1, p0, Ld98/mm;->B75:Le71/dr;

    invoke-virtual {v1}, Le71/dr;->B()Ljava/util/Map;

    move-result-object v1

    new-instance v2, Lf88/dl;

    invoke-direct {v2, v0}, Lf88/dl;-><init>(Ljava/lang/String;)V

    invoke-interface {v1, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Set;

    if-nez v0, :cond_0

    sget-object v0, Lp52/bc_;->CF:Lp52/bc_;

    :cond_0
    return-object v0
.end method
