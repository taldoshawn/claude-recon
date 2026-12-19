.class public final Lcom/anthropic/claude/app/main/n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp69/g;


# instance fields
.field public final synthetic CF:Lp69/j;

.field public final synthetic CG:Lcom/anthropic/claude/app/main/MainAppScreens;


# direct methods
.method public constructor <init>(Lp69/j;Lcom/anthropic/claude/app/main/MainAppScreens;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/app/main/n;->CF:Lp69/j;

    iput-object p2, p0, Lcom/anthropic/claude/app/main/n;->CG:Lcom/anthropic/claude/app/main/MainAppScreens;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    check-cast p1, Lk32/dg;

    iget-object v2, p1, Lk32/dg;->B:Ljava/lang/String;

    iget-object v0, p0, Lcom/anthropic/claude/app/main/n;->CG:Lcom/anthropic/claude/app/main/MainAppScreens;

    check-cast v0, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;

    iget-object v0, v0, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;->B:Ljava/lang/String;

    new-instance v1, Lk32/c;

    invoke-direct {v1, v0}, Lk32/c;-><init>(Ljava/lang/String;)V

    new-instance v0, Lk32/dg;

    invoke-direct {v0, v2}, Lk32/dg;-><init>(Ljava/lang/String;)V

    iget-object p0, p0, Lcom/anthropic/claude/app/main/n;->CF:Lp69/j;

    invoke-interface {p0, v1, v0}, Lp69/j;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    return-object v0
.end method
