.class public final Lcom/anthropic/claude/app/main/loggedin/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp69/g;


# instance fields
.field public final synthetic CF:Lj63/bb;

.field public final synthetic CG:Ll08/j;

.field public final synthetic CH:Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen;

.field public final synthetic CJ:Ljava/lang/String;

.field public final synthetic CK:Lg69/j;

.field public final synthetic CL:Lg53/m;


# direct methods
.method public constructor <init>(Lj63/bb;Ll08/j;Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen;Ljava/lang/String;Lg69/j;Lg53/m;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/app/main/loggedin/h;->CF:Lj63/bb;

    iput-object p2, p0, Lcom/anthropic/claude/app/main/loggedin/h;->CG:Ll08/j;

    iput-object p3, p0, Lcom/anthropic/claude/app/main/loggedin/h;->CH:Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen;

    iput-object p4, p0, Lcom/anthropic/claude/app/main/loggedin/h;->CJ:Ljava/lang/String;

    iput-object p5, p0, Lcom/anthropic/claude/app/main/loggedin/h;->CK:Lg69/j;

    iput-object p6, p0, Lcom/anthropic/claude/app/main/loggedin/h;->CL:Lg53/m;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    check-cast p1, Lk32/dg;

    iget-object v4, p1, Lk32/dg;->B:Ljava/lang/String;

    sget-object v0, Lg59/b1;->B:Lg59/b1;

    const/4 v5, 0x0

    new-array v0, v5, [Lg59/b2;

    const-string v1, "Log"

    const-string v2, "Opening the organization the person picked"

    invoke-static {v2, v0, v1}, Lg59/b1;->C(Ljava/lang/String;[Lg59/b2;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/anthropic/claude/app/main/loggedin/h;->CF:Lj63/bb;

    invoke-virtual {v0}, Lj63/bb;->BB()V

    new-instance v3, Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen$NeedsBootstrap;

    iget-object v0, p0, Lcom/anthropic/claude/app/main/loggedin/h;->CH:Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen;

    check-cast v0, Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen$NeedsBootstrap;

    iget-object v0, v0, Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen$NeedsBootstrap;->C:Lc67/p;

    invoke-direct {v3, v4, v0}, Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen$NeedsBootstrap;-><init>(Ljava/lang/String;Lc67/p;)V

    iget-object v0, p0, Lcom/anthropic/claude/app/main/loggedin/h;->CK:Lg69/j;

    iget-object v1, p0, Lcom/anthropic/claude/app/main/loggedin/h;->CL:Lg53/m;

    iget-object v2, p0, Lcom/anthropic/claude/app/main/loggedin/h;->CJ:Ljava/lang/String;

    invoke-static {v4, v2, v0, v1}, Lcom/anthropic/claude/app/main/loggedin/m;->S(Ljava/lang/String;Ljava/lang/String;Lg69/j;Lg53/m;)Lg66/b4;

    move-result-object v0

    invoke-static {v3, v0}, Lcom/anthropic/claude/app/main/loggedin/b;->B(Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen;Lg66/b4;)V

    const/4 v0, 0x1

    new-array v0, v0, [Lcom/anthropic/claude/app/main/loggedin/BootstrapScreen;

    aput-object v3, v0, v5

    new-instance v1, Lc08/g;

    const/16 v2, 0xf

    invoke-direct {v1, v0, v2}, Lc08/g;-><init>([Ljava/lang/Object;B)V

    new-instance v0, Ld48/cb;

    const/4 v2, 0x2

    invoke-direct {v0, v2}, Ld48/cb;-><init>(B)V

    iget-object p0, p0, Lcom/anthropic/claude/app/main/loggedin/h;->CG:Ll08/j;

    invoke-virtual {p0, v0, v1}, Ll08/j;->H(Lp69/j;Lp69/g;)V

    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method
