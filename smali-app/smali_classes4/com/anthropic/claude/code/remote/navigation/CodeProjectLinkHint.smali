.class public final Lcom/anthropic/claude/code/remote/navigation/CodeProjectLinkHint;
.super Lg51/c;
.source "SourceFile"

# interfaces
.implements Ll04/d0;


# instance fields
.field public final JX:Lf16/c43;

.field public final JZ:Lc70/jt;


# direct methods
.method public constructor <init>(Lf16/c43;Lc70/jt;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/code/remote/navigation/CodeProjectLinkHint;->JX:Lf16/c43;

    iput-object p2, p0, Lcom/anthropic/claude/code/remote/navigation/CodeProjectLinkHint;->JZ:Lc70/jt;

    return-void
.end method


# virtual methods
.method public final B37()Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, Lcom/anthropic/claude/code/remote/navigation/CodeProjectLinkHint;->JZ:Lc70/jt;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    add-int/lit8 v0, v0, 0x1

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    :cond_0
    iget-object p0, p0, Lcom/anthropic/claude/code/remote/navigation/CodeProjectLinkHint;->JX:Lf16/c43;

    filled-new-array {p0, v1}, [Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method
