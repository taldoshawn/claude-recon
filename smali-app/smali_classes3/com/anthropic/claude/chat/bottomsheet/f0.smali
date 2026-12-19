.class public final Lcom/anthropic/claude/chat/bottomsheet/f0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp69/k;


# instance fields
.field public final synthetic CF:Lp69/l;

.field public final synthetic CG:Lc70/hm;


# direct methods
.method public constructor <init>(Lp69/l;Lc70/hm;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/chat/bottomsheet/f0;->CF:Lp69/l;

    iput-object p2, p0, Lcom/anthropic/claude/chat/bottomsheet/f0;->CG:Lc70/hm;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    check-cast p1, Lk32/c2;

    iget-object v0, p1, Lk32/c2;->B:Ljava/lang/String;

    check-cast p2, Ljava/lang/String;

    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, Lk32/c2;

    invoke-direct {v1, v0}, Lk32/c2;-><init>(Ljava/lang/String;)V

    iget-object v0, p0, Lcom/anthropic/claude/chat/bottomsheet/f0;->CG:Lc70/hm;

    iget-object p0, p0, Lcom/anthropic/claude/chat/bottomsheet/f0;->CF:Lp69/l;

    invoke-interface {p0, v1, p2, p3, v0}, Lp69/l;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method
