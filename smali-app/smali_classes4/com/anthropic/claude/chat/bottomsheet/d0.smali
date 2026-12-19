.class public final Lcom/anthropic/claude/chat/bottomsheet/d0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp69/g;


# instance fields
.field public final synthetic CF:Lp69/b;

.field public final synthetic CG:Lp69/g;


# direct methods
.method public constructor <init>(Lp69/b;Lp69/g;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/chat/bottomsheet/d0;->CF:Lp69/b;

    iput-object p2, p0, Lcom/anthropic/claude/chat/bottomsheet/d0;->CG:Lp69/g;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    check-cast p1, Lk32/cz;

    iget-object v0, p1, Lk32/cz;->B:Ljava/lang/String;

    iget-object v1, p0, Lcom/anthropic/claude/chat/bottomsheet/d0;->CF:Lp69/b;

    invoke-interface {v1}, Lp69/b;->invoke()Ljava/lang/Object;

    new-instance v1, Lk26/m;

    invoke-direct {v1, v0}, Lk26/m;-><init>(Ljava/lang/String;)V

    iget-object p0, p0, Lcom/anthropic/claude/chat/bottomsheet/d0;->CG:Lp69/g;

    invoke-interface {p0, v1}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method
