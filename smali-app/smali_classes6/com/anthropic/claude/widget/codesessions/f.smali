.class public final Lcom/anthropic/claude/widget/codesessions/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp69/g;


# instance fields
.field public final synthetic CF:Lcom/anthropic/claude/widget/codesessions/q$b;


# direct methods
.method public constructor <init>(Lcom/anthropic/claude/widget/codesessions/q$b;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/widget/codesessions/f;->CF:Lcom/anthropic/claude/widget/codesessions/q$b;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    check-cast p1, Lj93/x;

    iget-object p0, p0, Lcom/anthropic/claude/widget/codesessions/f;->CF:Lcom/anthropic/claude/widget/codesessions/q$b;

    iget-object v0, p0, Lcom/anthropic/claude/widget/codesessions/q$b;->J:Lk89/b7;

    sget-object v1, Lk89/b7;->CH:Lk89/b7;

    if-ne v0, v1, :cond_0

    iget-object v0, p1, Lj93/x;->B:Lj93/s;

    invoke-interface {v0}, Lj93/s;->X()J

    move-result-wide v0

    goto :goto_0

    :cond_0
    iget-wide v0, p1, Lj93/x;->D4:J

    :goto_0
    new-instance v2, Lk3/b1;

    invoke-direct {v2, v0, v1}, Lk3/b1;-><init>(J)V

    return-object v2
.end method
