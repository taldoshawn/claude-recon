.class public final Lcom/anthropic/claude/app/main/loggedin/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp69/g;


# instance fields
.field public final synthetic CF:Ld48/bm;

.field public final synthetic CG:Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen;

.field public final synthetic CH:Lp69/b;

.field public final synthetic CJ:Lj63/bb;

.field public final synthetic CK:Ll08/j;

.field public final synthetic CL:Lg69/j;

.field public final synthetic CM:Ljava/lang/String;

.field public final synthetic CN:Lg53/m;


# direct methods
.method public constructor <init>(Ld48/bm;Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen;Lp69/b;Lj63/bb;Ll08/j;Lg69/j;Ljava/lang/String;Lg53/m;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/app/main/loggedin/g;->CF:Ld48/bm;

    iput-object p2, p0, Lcom/anthropic/claude/app/main/loggedin/g;->CG:Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen;

    iput-object p3, p0, Lcom/anthropic/claude/app/main/loggedin/g;->CH:Lp69/b;

    iput-object p4, p0, Lcom/anthropic/claude/app/main/loggedin/g;->CJ:Lj63/bb;

    iput-object p5, p0, Lcom/anthropic/claude/app/main/loggedin/g;->CK:Ll08/j;

    iput-object p6, p0, Lcom/anthropic/claude/app/main/loggedin/g;->CL:Lg69/j;

    iput-object p7, p0, Lcom/anthropic/claude/app/main/loggedin/g;->CM:Ljava/lang/String;

    iput-object p8, p0, Lcom/anthropic/claude/app/main/loggedin/g;->CN:Lg53/m;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    check-cast p1, Lk32/dg;

    iget-object v4, p1, Lk32/dg;->B:Ljava/lang/String;

    iget-object v3, p0, Lcom/anthropic/claude/app/main/loggedin/g;->CG:Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen;

    check-cast v3, Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen$NeedsBootstrap;

    iget-object v0, v3, Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen$NeedsBootstrap;->B:Ljava/lang/String;

    iget-object v5, p0, Lcom/anthropic/claude/app/main/loggedin/g;->CF:Ld48/bm;

    if-eqz v0, :cond_0

    iget-object v1, v5, Ld48/bm;->B:Ljava/util/LinkedHashSet;

    new-instance v2, Lk32/dg;

    invoke-direct {v2, v0}, Lk32/dg;-><init>(Ljava/lang/String;)V

    invoke-interface {v1, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :goto_0
    iget-object v0, v5, Ld48/bm;->B:Ljava/util/LinkedHashSet;

    new-instance v1, Lk32/dg;

    invoke-direct {v1, v4}, Lk32/dg;-><init>(Ljava/lang/String;)V

    invoke-interface {v0, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    const/4 v9, 0x0

    if-eqz v0, :cond_1

    sget-object v0, Lg59/b1;->B:Lg59/b1;

    new-array v2, v9, [Lg59/b2;

    sget-object v0, Lg59/z;->CH:Lg59/z;

    const-string v1, "LoadingApp tried to change to an organization that already failed"

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/16 v5, 0x38

    invoke-static/range {v0 .. v5}, Lg59/b1;->K(Lg59/z;Ljava/lang/String;[Lg59/b2;Ljava/lang/Enum;Ljava/util/List;I)V

    iget-object p0, p0, Lcom/anthropic/claude/app/main/loggedin/g;->CH:Lp69/b;

    invoke-interface {p0}, Lp69/b;->invoke()Ljava/lang/Object;

    goto :goto_2

    :cond_1
    sget-object v0, Lg59/b1;->B:Lg59/b1;

    new-array v0, v9, [Lg59/b2;

    const-string v1, "Log"

    const-string v2, "Changing organization"

    invoke-static {v2, v0, v1}, Lg59/b1;->C(Ljava/lang/String;[Lg59/b2;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/anthropic/claude/app/main/loggedin/g;->CJ:Lj63/bb;

    invoke-virtual {v0}, Lj63/bb;->BB()V

    iget-object v7, v3, Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen$NeedsBootstrap;->C:Lc67/p;

    iget-object v5, v3, Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen$NeedsBootstrap;->B:Ljava/lang/String;

    iget-object v8, v3, Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen$NeedsBootstrap;->CF:Ljava/lang/String;

    iget-object v6, p0, Lcom/anthropic/claude/app/main/loggedin/g;->CL:Lg69/j;

    invoke-virtual {v6}, Lg66/b5;->B()Lg66/b4;

    move-result-object v3

    if-eqz v3, :cond_3

    iget-object v0, v3, Lg66/b4;->C:Ljava/lang/Object;

    check-cast v0, Lk32/dg;

    iget-object v0, v0, Lk32/dg;->B:Ljava/lang/String;

    const/4 v1, 0x0

    if-eqz v5, :cond_2

    invoke-static {v0, v5}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    :cond_2
    if-eqz v1, :cond_3

    iget-object v0, p0, Lcom/anthropic/claude/app/main/loggedin/g;->CM:Ljava/lang/String;

    iget-object v1, p0, Lcom/anthropic/claude/app/main/loggedin/g;->CN:Lg53/m;

    invoke-static {v4, v0, v6, v1}, Lcom/anthropic/claude/app/main/loggedin/m;->S(Ljava/lang/String;Ljava/lang/String;Lg69/j;Lg53/m;)Lg66/b4;

    move-result-object v3

    goto :goto_1

    :cond_3
    if-eqz v3, :cond_4

    iget-object v0, v3, Lg66/b4;->B:Ljava/lang/String;

    invoke-static {v0, v8}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_5

    :cond_4
    const/4 v3, 0x0

    :cond_5
    :goto_1
    new-instance v0, Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen$NeedsBootstrap;

    invoke-direct {v0, v4, v7}, Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen$NeedsBootstrap;-><init>(Ljava/lang/String;Lc67/p;)V

    invoke-static {v0, v3}, Lcom/anthropic/claude/app/main/loggedin/b;->B(Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen;Lg66/b4;)V

    const/4 v2, 0x1

    new-array v1, v2, [Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen;

    aput-object v0, v1, v9

    new-instance v0, Lc08/g;

    const/16 v3, 0xe

    invoke-direct {v0, v1, v3}, Lc08/g;-><init>([Ljava/lang/Object;B)V

    new-instance v1, Ld48/cb;

    invoke-direct {v1, v2}, Ld48/cb;-><init>(B)V

    iget-object p0, p0, Lcom/anthropic/claude/app/main/loggedin/g;->CK:Ll08/j;

    invoke-virtual {p0, v1, v0}, Ll08/j;->H(Lp69/j;Lp69/g;)V

    :goto_2
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method
