.class public final Lcom/anthropic/claude/app/m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lj08/g;


# instance fields
.field public final synthetic C:Lj08/p;

.field public final synthetic D:Lc68/b1;

.field public final synthetic F:Lp69/g;

.field public final synthetic G:Ld55/k5;

.field public final synthetic H:Lp90/b8;

.field public final synthetic J:Lg66/b2;

.field public final synthetic K:Lh9/c6;

.field public final synthetic L:Ljava/lang/String;

.field public final synthetic M:Lh9/c6;

.field public final synthetic N:Lh29/b7;

.field public final synthetic P:Lh9/c6;


# direct methods
.method public constructor <init>(Lj08/p;Lc68/b1;Lp69/g;Ld55/k5;Lp90/b8;Lg66/b2;Lh9/c6;Ljava/lang/String;Lh9/c6;Lh29/b7;Lh9/c6;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/app/m;->C:Lj08/p;

    iput-object p2, p0, Lcom/anthropic/claude/app/m;->D:Lc68/b1;

    iput-object p3, p0, Lcom/anthropic/claude/app/m;->F:Lp69/g;

    iput-object p4, p0, Lcom/anthropic/claude/app/m;->G:Ld55/k5;

    iput-object p5, p0, Lcom/anthropic/claude/app/m;->H:Lp90/b8;

    iput-object p6, p0, Lcom/anthropic/claude/app/m;->J:Lg66/b2;

    iput-object p7, p0, Lcom/anthropic/claude/app/m;->K:Lh9/c6;

    iput-object p8, p0, Lcom/anthropic/claude/app/m;->L:Ljava/lang/String;

    iput-object p9, p0, Lcom/anthropic/claude/app/m;->M:Lh9/c6;

    iput-object p10, p0, Lcom/anthropic/claude/app/m;->N:Lh29/b7;

    iput-object p11, p0, Lcom/anthropic/claude/app/m;->P:Lh9/c6;

    return-void
.end method


# virtual methods
.method public final B(Lj08/q;Lp58/f;)Ljava/lang/Object;
    .locals 13

    new-instance v0, Ld37/c8;

    iget-object v1, p0, Lcom/anthropic/claude/app/m;->D:Lc68/b1;

    iget-object v3, p0, Lcom/anthropic/claude/app/m;->F:Lp69/g;

    iget-object v4, p0, Lcom/anthropic/claude/app/m;->G:Ld55/k5;

    iget-object v5, p0, Lcom/anthropic/claude/app/m;->C:Lj08/p;

    iget-object v6, p0, Lcom/anthropic/claude/app/m;->H:Lp90/b8;

    iget-object v7, p0, Lcom/anthropic/claude/app/m;->J:Lg66/b2;

    iget-object v8, p0, Lcom/anthropic/claude/app/m;->K:Lh9/c6;

    iget-object v9, p0, Lcom/anthropic/claude/app/m;->L:Ljava/lang/String;

    iget-object v10, p0, Lcom/anthropic/claude/app/m;->M:Lh9/c6;

    iget-object v11, p0, Lcom/anthropic/claude/app/m;->N:Lh29/b7;

    iget-object v12, p0, Lcom/anthropic/claude/app/m;->P:Lh9/c6;

    move-object v2, p1

    invoke-direct/range {v0 .. v12}, Ld37/c8;-><init>(Lc68/b1;Lj08/q;Lp69/g;Ld55/k5;Lj08/p;Lp90/b8;Lg66/b2;Lh9/c6;Ljava/lang/String;Lh9/c6;Lh29/b7;Lh9/c6;)V

    iget-object v4, v5, Lj08/p;->B:Lp69/j;

    iget-object v6, v5, Lj08/p;->D:Lp69/j;

    iget-object v7, v5, Lj08/p;->F:Lp69/j;

    iget-object v8, v5, Lj08/p;->G:Lp69/g;

    iget-object v9, v5, Lj08/p;->H:Lp69/j;

    iget-object v10, v5, Lj08/p;->J:Lp69/b;

    iget-object v11, v5, Lj08/p;->K:Lp69/g;

    iget-object v12, v5, Lj08/p;->L:Lp69/g;

    new-instance v3, Lj08/p;

    move-object v5, v0

    invoke-direct/range {v3 .. v12}, Lj08/p;-><init>(Lp69/j;Lp69/g;Lp69/j;Lp69/j;Lp69/g;Lp69/j;Lp69/b;Lp69/g;Lp69/g;)V

    invoke-static {p1, v3, p2}, Lj08/s;->J(Lj08/q;Lj08/p;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method
