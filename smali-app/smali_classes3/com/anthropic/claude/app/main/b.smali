.class public final Lcom/anthropic/claude/app/main/b;
.super Lg51/f;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public CH:Z

.field public final synthetic CJ:Z

.field public final synthetic CK:Ld45/g;

.field public final synthetic CL:Lp69/g;

.field public final synthetic CM:Lg66/b4;

.field public final synthetic CN:Ll08/j;

.field public final synthetic CP:Lg56/d;

.field public final synthetic JX:Ld38/g9;

.field public final synthetic JZ:Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;

.field public final synthetic K0:Lp69/b;


# direct methods
.method public constructor <init>(ZLd45/g;Lp69/g;Lg66/b4;Ll08/j;Lg56/d;Ld38/g9;Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;Lp69/b;)V
    .locals 2

    iput-boolean p1, p0, Lcom/anthropic/claude/app/main/b;->CJ:Z

    iput-object p2, p0, Lcom/anthropic/claude/app/main/b;->CK:Ld45/g;

    iput-object p3, p0, Lcom/anthropic/claude/app/main/b;->CL:Lp69/g;

    iput-object p4, p0, Lcom/anthropic/claude/app/main/b;->CM:Lg66/b4;

    iput-object p5, p0, Lcom/anthropic/claude/app/main/b;->CN:Ll08/j;

    iput-object p6, p0, Lcom/anthropic/claude/app/main/b;->CP:Lg56/d;

    iput-object p7, p0, Lcom/anthropic/claude/app/main/b;->JX:Ld38/g9;

    iput-object p8, p0, Lcom/anthropic/claude/app/main/b;->JZ:Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;

    iput-object p9, p0, Lcom/anthropic/claude/app/main/b;->K0:Lp69/b;

    const/4 v0, 0x2

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p0, Lcom/anthropic/claude/app/main/b;->CH:Z

    iget-object v4, p0, Lcom/anthropic/claude/app/main/b;->CN:Ll08/j;

    const/4 v5, 0x0

    const/4 v6, 0x1

    if-nez v0, :cond_0

    new-instance v0, Lc09/b3;

    iget-object v1, p0, Lcom/anthropic/claude/app/main/b;->JZ:Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;

    iget-object v2, p0, Lcom/anthropic/claude/app/main/b;->K0:Lp69/b;

    const/16 v3, 0xb

    invoke-direct {v0, v4, v1, v2, v3}, Lc09/b3;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v0}, Lh9/j;->BX(Lp69/b;)Lp93/cg;

    move-result-object v0

    new-instance v1, Ld37/cm;

    const/16 v2, 0x8

    const/4 v3, 0x2

    invoke-direct {v1, v2, v3, v5}, Ld37/cm;-><init>(BILp58/f;)V

    iput-boolean v6, p0, Lcom/anthropic/claude/app/main/b;->CH:Z

    invoke-static {v0, v1, p0}, Lp93/v;->B7(Lp93/p;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Lp59/b;->CF:Lp59/b;

    if-ne v0, v1, :cond_0

    return-object v1

    :cond_0
    iget-boolean v0, p0, Lcom/anthropic/claude/app/main/b;->CJ:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/anthropic/claude/app/main/b;->CK:Ld45/g;

    invoke-virtual {v0}, Ld45/g;->B()V

    :cond_1
    iget-object v0, p0, Lcom/anthropic/claude/app/main/b;->CL:Lp69/g;

    iget-object v3, p0, Lcom/anthropic/claude/app/main/b;->CM:Lg66/b4;

    iget-object v1, v3, Lg66/b4;->C:Ljava/lang/Object;

    invoke-interface {v0, v1}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, v3, Lg66/b4;->C:Ljava/lang/Object;

    check-cast v0, Lk32/c;

    iget-object v0, v0, Lk32/c;->B:Ljava/lang/String;

    iget-object v1, p0, Lcom/anthropic/claude/app/main/b;->JX:Ld38/g9;

    iget-object p0, p0, Lcom/anthropic/claude/app/main/b;->CP:Lg56/d;

    invoke-static {p0, v0, v1}, Lcom/anthropic/claude/app/main/h;->N(Lg56/d;Ljava/lang/String;Ld38/g9;)Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;

    move-result-object v0

    invoke-virtual {v0, v3}, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;->C(Lg66/b4;)V

    new-array v1, v6, [Lcom/anthropic/claude/app/main/MainAppScreens;

    aput-object v0, v1, v5

    new-instance v0, Lc08/g;

    invoke-direct {v0, v1, v6}, Lc08/g;-><init>([Ljava/lang/Object;B)V

    new-instance v1, Ld47/c;

    invoke-direct {v1, v5}, Ld47/c;-><init>(B)V

    invoke-virtual {v4, v1, v0}, Ll08/j;->H(Lp69/j;Lp69/g;)V

    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method
