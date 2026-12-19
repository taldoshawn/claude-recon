.class public final Lcom/anthropic/claude/chat/bottomsheet/f1;
.super Lg51/f;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public CH:Z

.field public final synthetic CJ:Ld98/mm;

.field public final synthetic CK:Ld98/g7;

.field public final synthetic CL:Ld98/bb2;


# direct methods
.method public constructor <init>(Ld98/mm;Ld98/g7;Ld98/bb2;)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/claude/chat/bottomsheet/f1;->CJ:Ld98/mm;

    iput-object p2, p0, Lcom/anthropic/claude/chat/bottomsheet/f1;->CK:Ld98/g7;

    iput-object p3, p0, Lcom/anthropic/claude/chat/bottomsheet/f1;->CL:Ld98/bb2;

    const/4 v0, 0x2

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p0, Lcom/anthropic/claude/chat/bottomsheet/f1;->CH:Z

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/f1;->CK:Ld98/g7;

    iget-object v8, v0, Ld98/g7;->B:Lf88/f3;

    new-instance v0, Le00/fr;

    iget-object v2, p0, Lcom/anthropic/claude/chat/bottomsheet/f1;->CL:Ld98/bb2;

    const-string v4, ""

    const-string v5, "a9618266263b"

    const/4 v1, 0x0

    const/4 v3, 0x0

    const/4 v6, 0x0

    const/16 v7, 0x15

    invoke-direct/range {v0 .. v7}, Le00/fr;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    const/4 v1, 0x1

    iput-boolean v1, p0, Lcom/anthropic/claude/chat/bottomsheet/f1;->CH:Z

    new-instance v1, Ld98/n9;

    const/4 v2, 0x3

    invoke-direct {v1, p0, v2}, Ld98/n9;-><init>(Lp58/f;B)V

    iget-object p0, p0, Lcom/anthropic/claude/chat/bottomsheet/f1;->CJ:Ld98/mm;

    invoke-static {p0, v8, v0, v1}, Ld98/c39;->BL(Ld98/mm;Lf88/f3;Lp69/b;Ld98/n9;)Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Lp59/b;->CF:Lp59/b;

    if-ne v0, v1, :cond_0

    return-object v1

    :cond_0
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method
