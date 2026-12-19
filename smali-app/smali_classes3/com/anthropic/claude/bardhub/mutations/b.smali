.class public final Lcom/anthropic/claude/bardhub/mutations/b;
.super Lg51/l;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public CF:B

.field public final synthetic CG:Lcom/anthropic/claude/bardhub/mutations/d;

.field public final synthetic CH:I

.field public final synthetic CJ:Lp90/bf;

.field public final synthetic CK:Lp80/g;


# direct methods
.method public constructor <init>(Lcom/anthropic/claude/bardhub/mutations/d;ILp90/bf;Lp80/g;Lp58/f;)V
    .locals 1

    iput-object p1, p0, Lcom/anthropic/claude/bardhub/mutations/b;->CG:Lcom/anthropic/claude/bardhub/mutations/d;

    iput p2, p0, Lcom/anthropic/claude/bardhub/mutations/b;->CH:I

    iput-object p3, p0, Lcom/anthropic/claude/bardhub/mutations/b;->CJ:Lp90/bf;

    iput-object p4, p0, Lcom/anthropic/claude/bardhub/mutations/b;->CK:Lp80/g;

    const/4 v0, 0x2

    invoke-direct {p0, v0, p5}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lp58/f;)Lp58/f;
    .locals 6

    new-instance v0, Lcom/anthropic/claude/bardhub/mutations/b;

    iget-object v3, p0, Lcom/anthropic/claude/bardhub/mutations/b;->CJ:Lp90/bf;

    iget-object v4, p0, Lcom/anthropic/claude/bardhub/mutations/b;->CK:Lp80/g;

    iget-object v1, p0, Lcom/anthropic/claude/bardhub/mutations/b;->CG:Lcom/anthropic/claude/bardhub/mutations/d;

    iget v2, p0, Lcom/anthropic/claude/bardhub/mutations/b;->CH:I

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, Lcom/anthropic/claude/bardhub/mutations/b;-><init>(Lcom/anthropic/claude/bardhub/mutations/d;ILp90/bf;Lp80/g;Lp58/f;)V

    return-object v0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-byte v0, p0, Lcom/anthropic/claude/bardhub/mutations/b;->CF:B

    iget-object v3, p0, Lcom/anthropic/claude/bardhub/mutations/b;->CG:Lcom/anthropic/claude/bardhub/mutations/d;

    sget-object v4, Lp59/b;->CF:Lp59/b;

    const/4 v2, 0x1

    if-eqz v0, :cond_0

    if-eq v0, v2, :cond_1

    goto :goto_0

    :cond_0
    iget-object v0, v3, Lcom/anthropic/claude/bardhub/mutations/d;->B:Ld87/b;

    iget-wide v0, v0, Ld87/b;->M:J

    iput-byte v2, p0, Lcom/anthropic/claude/bardhub/mutations/b;->CF:B

    invoke-static {v0, v1, p0}, Lp90/b9;->V(JLp58/f;)Ljava/lang/Object;

    move-result-object v0

    if-eq v0, v4, :cond_2

    :cond_1
    const/4 v0, 0x2

    iput-byte v0, p0, Lcom/anthropic/claude/bardhub/mutations/b;->CF:B

    new-instance v0, Ld87/bd;

    invoke-direct {v0, v3, p0, v2}, Ld87/bd;-><init>(Lcom/anthropic/claude/bardhub/mutations/d;Lp58/f;B)V

    iget v1, p0, Lcom/anthropic/claude/bardhub/mutations/b;->CH:I

    invoke-virtual {v3, v1, v0}, Lcom/anthropic/claude/bardhub/mutations/d;->D(ILd87/bd;)Ljava/lang/Enum;

    move-result-object p1

    if-ne p1, v4, :cond_3

    :cond_2
    return-object v4

    :cond_3
    :goto_0
    check-cast p1, Ld87/b5;

    new-instance v0, Lcom/anthropic/claude/bardhub/mutations/HubMutationQueue$HungAttemptCancelled;

    iget-object v1, p0, Lcom/anthropic/claude/bardhub/mutations/b;->CK:Lp80/g;

    invoke-interface {v1}, Lp80/t;->B()J

    move-result-wide v1

    invoke-static {v1, v2}, Lp80/j;->P(J)J

    move-result-wide v1

    invoke-direct {v0, p1, v1, v2}, Lcom/anthropic/claude/bardhub/mutations/HubMutationQueue$HungAttemptCancelled;-><init>(Ld87/b5;J)V

    iget-object p0, p0, Lcom/anthropic/claude/bardhub/mutations/b;->CJ:Lp90/bf;

    invoke-virtual {p0, v0}, Lp90/cm;->B1(Ljava/lang/Throwable;)V

    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method
