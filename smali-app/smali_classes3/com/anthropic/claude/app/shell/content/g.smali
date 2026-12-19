.class public final Lcom/anthropic/claude/app/shell/content/g;
.super Lg51/f;
.source "SourceFile"

# interfaces
.implements Lp69/g;


# instance fields
.field public CH:Z

.field public final synthetic CJ:Lcom/anthropic/claude/app/shell/content/h;

.field public final synthetic CK:Lcom/anthropic/claude/app/shell/content/CoworkDetail$CoworkScheduledTask;


# direct methods
.method public constructor <init>(Lcom/anthropic/claude/app/shell/content/h;Lcom/anthropic/claude/app/shell/content/CoworkDetail$CoworkScheduledTask;)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/claude/app/shell/content/g;->CJ:Lcom/anthropic/claude/app/shell/content/h;

    iput-object p2, p0, Lcom/anthropic/claude/app/shell/content/g;->CK:Lcom/anthropic/claude/app/shell/content/CoworkDetail$CoworkScheduledTask;

    const/4 v0, 0x1

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p0, Lcom/anthropic/claude/app/shell/content/g;->CH:Z

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/anthropic/claude/app/shell/content/g;->CJ:Lcom/anthropic/claude/app/shell/content/h;

    iget-object v1, v0, Lcom/anthropic/claude/app/shell/content/h;->F:Lp51/p;

    invoke-virtual {v1}, Lp51/p;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lf34/qv;

    iget-object v1, p0, Lcom/anthropic/claude/app/shell/content/g;->CK:Lcom/anthropic/claude/app/shell/content/CoworkDetail$CoworkScheduledTask;

    iget-object v4, v1, Lcom/anthropic/claude/app/shell/content/CoworkDetail$CoworkScheduledTask;->B:Ljava/lang/String;

    iget-object v0, v0, Lcom/anthropic/claude/app/shell/content/h;->B:Ld37/d6;

    iget-object v0, v0, Ld37/d6;->D:Lf86/k;

    invoke-virtual {v0}, Lf86/k;->G()Z

    move-result v0

    xor-int/lit8 v0, v0, 0x1

    const/4 v2, 0x1

    iput-boolean v2, p0, Lcom/anthropic/claude/app/shell/content/g;->CH:Z

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, Lf34/qn;

    invoke-direct {v1, v3, p0, v2}, Lf34/qn;-><init>(Lf34/qv;Lp58/f;B)V

    invoke-virtual {v3, v4, v0, v1}, Lf34/qv;->B6(Ljava/lang/String;ZLf34/qn;)Ljava/lang/Object;

    move-result-object p1

    sget-object v0, Lp59/b;->CF:Lp59/b;

    if-ne p1, v0, :cond_0

    return-object v0

    :cond_0
    check-cast p1, Lf34/p9;

    sget-object v0, Lcom/anthropic/claude/app/shell/content/d;->B:Lp51/p;

    sget-object v0, Lf34/p7;->CH:Lf34/p7;

    invoke-static {p1, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    sget-object v0, Lk58/c1;->CH:Lk58/c1;

    return-object v0

    :cond_1
    sget-object v0, Lf34/p8;->CH:Lf34/p8;

    invoke-static {p1, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    new-instance v0, Lk58/bx;

    const v2, 0x7f1421c9

    invoke-direct {v0, v2, v1}, Lk58/bx;-><init>(ILk58/c8;)V

    return-object v0

    :cond_2
    sget-object v0, Lf34/p5;->CH:Lf34/p5;

    invoke-static {p1, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    sget-object v0, Lk58/bz;->CH:Lk58/bz;

    return-object v0

    :cond_3
    sget-object v0, Lf34/p6;->CH:Lf34/p6;

    invoke-static {p1, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    sget-object v0, Lk58/c0;->CH:Lk58/c0;

    return-object v0

    :cond_4
    invoke-static {}, Lo80/k;->X()V

    return-object v1
.end method
