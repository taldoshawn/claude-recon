.class public final Lcom/anthropic/claude/app/main/d;
.super Lg51/f;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public CH:Z

.field public final synthetic CJ:Ll08/j;

.field public final synthetic CK:Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;

.field public final synthetic CL:Ld45/g;

.field public final synthetic CM:Lp69/g;

.field public final synthetic CN:Lg56/d;

.field public final synthetic CP:Ld38/g9;

.field public final synthetic JX:Lg66/b4;


# direct methods
.method public constructor <init>(Ll08/j;Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;Ld45/g;Lp69/g;Lg56/d;Ld38/g9;Lg66/b4;)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/claude/app/main/d;->CJ:Ll08/j;

    iput-object p2, p0, Lcom/anthropic/claude/app/main/d;->CK:Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;

    iput-object p3, p0, Lcom/anthropic/claude/app/main/d;->CL:Ld45/g;

    iput-object p4, p0, Lcom/anthropic/claude/app/main/d;->CM:Lp69/g;

    iput-object p5, p0, Lcom/anthropic/claude/app/main/d;->CN:Lg56/d;

    iput-object p6, p0, Lcom/anthropic/claude/app/main/d;->CP:Ld38/g9;

    iput-object p7, p0, Lcom/anthropic/claude/app/main/d;->JX:Lg66/b4;

    const/4 v0, 0x2

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p0, Lcom/anthropic/claude/app/main/d;->CH:Z

    iget-object v4, p0, Lcom/anthropic/claude/app/main/d;->CJ:Ll08/j;

    iget-object v3, p0, Lcom/anthropic/claude/app/main/d;->CK:Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;

    const/4 v6, 0x1

    if-nez v0, :cond_0

    iput-boolean v6, p0, Lcom/anthropic/claude/app/main/d;->CH:Z

    new-instance v0, Lc67/bq;

    const/16 v1, 0xc

    invoke-direct {v0, p0, v1}, Lc67/bq;-><init>(Lp58/f;B)V

    invoke-static {v4, v3, v0}, Lcom/anthropic/claude/app/main/h;->G(Ll08/j;Lcom/anthropic/claude/app/main/MainAppScreens;Lc67/bq;)Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Lp59/b;->CF:Lp59/b;

    if-ne v0, v1, :cond_0

    return-object v1

    :cond_0
    iget-object v0, p0, Lcom/anthropic/claude/app/main/d;->CL:Ld45/g;

    invoke-virtual {v0}, Ld45/g;->B()V

    iget-object v0, v3, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;->B:Ljava/lang/String;

    new-instance v1, Lk32/c;

    invoke-direct {v1, v0}, Lk32/c;-><init>(Ljava/lang/String;)V

    iget-object v0, p0, Lcom/anthropic/claude/app/main/d;->CM:Lp69/g;

    invoke-interface {v0, v1}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v5, v3, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;->B:Ljava/lang/String;

    iget v0, v3, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;->F:I

    add-int/2addr v0, v6

    new-instance v3, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;

    iget-object v1, p0, Lcom/anthropic/claude/app/main/d;->CN:Lg56/d;

    iget-object v2, p0, Lcom/anthropic/claude/app/main/d;->CP:Ld38/g9;

    invoke-static {v1, v5, v2}, Lcom/anthropic/claude/app/main/h;->H(Lg56/d;Ljava/lang/String;Ld38/g9;)Ljava/lang/String;

    move-result-object v1

    sget-object v2, Lc67/p;->CP:Lc67/p;

    invoke-direct {v3, v5, v1, v2, v0}, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;-><init>(Ljava/lang/String;Ljava/lang/String;Lc67/p;I)V

    iget-object p0, p0, Lcom/anthropic/claude/app/main/d;->JX:Lg66/b4;

    invoke-virtual {v3, p0}, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;->C(Lg66/b4;)V

    new-array v0, v6, [Lcom/anthropic/claude/app/main/MainAppScreens;

    const/4 v1, 0x0

    aput-object v3, v0, v1

    new-instance v1, Lc08/g;

    const/4 v2, 0x3

    invoke-direct {v1, v0, v2}, Lc08/g;-><init>([Ljava/lang/Object;B)V

    new-instance v0, Ld47/c;

    const/4 v2, 0x2

    invoke-direct {v0, v2}, Ld47/c;-><init>(B)V

    invoke-virtual {v4, v0, v1}, Ll08/j;->H(Lp69/j;Lp69/g;)V

    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method
