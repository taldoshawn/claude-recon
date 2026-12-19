.class public final Lcom/anthropic/claude/app/l;
.super Lg51/f;
.source "SourceFile"

# interfaces
.implements Lp69/g;


# instance fields
.field public CH:Z

.field public final synthetic CJ:Lh29/b7;

.field public final synthetic CK:Ljava/lang/String;

.field public final synthetic CL:Lp69/g;


# direct methods
.method public constructor <init>(Lh29/b7;Ljava/lang/String;Lp69/g;)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/claude/app/l;->CJ:Lh29/b7;

    iput-object p2, p0, Lcom/anthropic/claude/app/l;->CK:Ljava/lang/String;

    iput-object p3, p0, Lcom/anthropic/claude/app/l;->CL:Lp69/g;

    const/4 v0, 0x1

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    invoke-static {p1}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p0, Lcom/anthropic/claude/app/l;->CH:Z

    if-eqz v0, :cond_0

    return-object p1

    :cond_0
    new-instance v3, Lb7/j;

    iget-object v0, p0, Lcom/anthropic/claude/app/l;->CL:Lp69/g;

    iget-object v2, p0, Lcom/anthropic/claude/app/l;->CJ:Lh29/b7;

    const/16 v1, 0x8

    invoke-direct {v3, v0, v2, v1}, Lb7/j;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/anthropic/claude/app/l;->CH:Z

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Lf66/b;

    const/16 v1, 0xf

    invoke-direct {v0, v2, p0, v1}, Lf66/b;-><init>(Ljava/lang/Object;Lp58/f;B)V

    iget-object p0, p0, Lcom/anthropic/claude/app/l;->CK:Ljava/lang/String;

    invoke-virtual {v2, p0, v3, v0}, Lh29/b7;->B7(Ljava/lang/String;Lb7/j;Lf66/b;)Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Lp59/b;->CF:Lp59/b;

    if-ne v0, v1, :cond_1

    return-object v1

    :cond_1
    return-object v0
.end method
