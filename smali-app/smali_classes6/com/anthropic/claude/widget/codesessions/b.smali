.class public final Lcom/anthropic/claude/widget/codesessions/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp69/g;


# static fields
.field public static final CF:Lcom/anthropic/claude/widget/codesessions/b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/anthropic/claude/widget/codesessions/b;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lcom/anthropic/claude/widget/codesessions/b;->CF:Lcom/anthropic/claude/widget/codesessions/b;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    check-cast p1, Lj93/x;

    iget-object v0, p1, Lj93/x;->B:Lj93/s;

    invoke-interface {v0}, Lj93/s;->CG()J

    move-result-wide v0

    new-instance v2, Lk3/b1;

    invoke-direct {v2, v0, v1}, Lk3/b1;-><init>(J)V

    return-object v2
.end method
