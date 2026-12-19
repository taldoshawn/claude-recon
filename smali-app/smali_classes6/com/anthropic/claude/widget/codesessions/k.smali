.class public final Lcom/anthropic/claude/widget/codesessions/k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp69/g;


# static fields
.field public static final CF:Lcom/anthropic/claude/widget/codesessions/k;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/anthropic/claude/widget/codesessions/k;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lcom/anthropic/claude/widget/codesessions/k;->CF:Lcom/anthropic/claude/widget/codesessions/k;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    check-cast p1, Lj93/x;

    iget-wide v0, p1, Lj93/x;->D4:J

    new-instance v2, Lk3/b1;

    invoke-direct {v2, v0, v1}, Lk3/b1;-><init>(J)V

    return-object v2
.end method
