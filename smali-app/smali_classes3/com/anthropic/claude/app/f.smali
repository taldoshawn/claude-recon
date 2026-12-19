.class public final Lcom/anthropic/claude/app/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp69/g;


# instance fields
.field public final synthetic CF:Lp69/j;

.field public final synthetic CG:Lp69/b;


# direct methods
.method public constructor <init>(Lp69/b;Lp69/j;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lcom/anthropic/claude/app/f;->CF:Lp69/j;

    iput-object p1, p0, Lcom/anthropic/claude/app/f;->CG:Lp69/b;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, Lg65/m;

    iget-object v0, p1, Lg65/m;->B:Ljava/lang/String;

    iget-object v0, p0, Lcom/anthropic/claude/app/f;->CF:Lp69/j;

    iget-object p0, p0, Lcom/anthropic/claude/app/f;->CG:Lp69/b;

    invoke-interface {v0, p1, p0}, Lp69/j;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method
