.class public final Lcom/anthropic/claude/app/main/c;
.super Lg51/f;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public CH:Z

.field public final synthetic CJ:Ll08/j;

.field public final synthetic CK:Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;

.field public final synthetic CL:Lh75/lp;


# direct methods
.method public constructor <init>(Ll08/j;Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;Lh75/lp;)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/claude/app/main/c;->CJ:Ll08/j;

    iput-object p2, p0, Lcom/anthropic/claude/app/main/c;->CK:Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;

    iput-object p3, p0, Lcom/anthropic/claude/app/main/c;->CL:Lh75/lp;

    const/4 v0, 0x2

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p0, Lcom/anthropic/claude/app/main/c;->CH:Z

    iget-object v3, p0, Lcom/anthropic/claude/app/main/c;->CJ:Ll08/j;

    const/4 v2, 0x1

    if-nez v0, :cond_0

    iput-boolean v2, p0, Lcom/anthropic/claude/app/main/c;->CH:Z

    new-instance v0, Lc67/bq;

    const/16 v1, 0xc

    invoke-direct {v0, p0, v1}, Lc67/bq;-><init>(Lp58/f;B)V

    iget-object v1, p0, Lcom/anthropic/claude/app/main/c;->CK:Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;

    invoke-static {v3, v1, v0}, Lcom/anthropic/claude/app/main/h;->G(Ll08/j;Lcom/anthropic/claude/app/main/MainAppScreens;Lc67/bq;)Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Lp59/b;->CF:Lp59/b;

    if-ne v0, v1, :cond_0

    return-object v1

    :cond_0
    new-instance v0, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedOut;

    iget-object p0, p0, Lcom/anthropic/claude/app/main/c;->CL:Lh75/lp;

    const/4 v1, 0x6

    const/4 v4, 0x0

    invoke-direct {v0, p0, v4, v1}, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedOut;-><init>(Lh75/lp;Ljava/lang/String;I)V

    new-array v1, v2, [Lcom/anthropic/claude/app/main/MainAppScreens;

    aput-object v0, v1, v4

    new-instance v0, Lc08/g;

    const/4 v4, 0x2

    invoke-direct {v0, v1, v4}, Lc08/g;-><init>([Ljava/lang/Object;B)V

    new-instance v1, Ld47/c;

    invoke-direct {v1, v2}, Ld47/c;-><init>(B)V

    invoke-virtual {v3, v1, v0}, Ll08/j;->H(Lp69/j;Lp69/g;)V

    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method
