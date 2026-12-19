.class public final Lcom/anthropic/claude/chat/input/images/b;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final B:Le38/fk;

.field public final C:Lg12/j;


# direct methods
.method public constructor <init>(Le38/fk;Lg12/j;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/chat/input/images/b;->B:Le38/fk;

    iput-object p2, p0, Lcom/anthropic/claude/chat/input/images/b;->C:Lg12/j;

    return-void
.end method

.method public static B(Lp90/b8;Lq41/bj;Lq41/m;J)V
    .locals 7

    const-wide/16 v3, 0x0

    :goto_0
    invoke-interface {p2}, Lq41/m;->B0()Lq41/l;

    move-result-object v0

    const-wide/32 v1, 0x10000

    invoke-virtual {p1, v0, v1, v2}, Lq41/bj;->CC(Lq41/l;J)J

    move-result-wide v0

    const-wide/16 v5, -0x1

    cmp-long v2, v0, v5

    if-nez v2, :cond_0

    return-void

    :cond_0
    add-long/2addr v3, v0

    cmp-long v0, v3, p3

    if-gtz v0, :cond_1

    invoke-interface {p2}, Lq41/m;->C0()Lq41/m;

    invoke-static {p0}, Lp90/b9;->Z(Lp90/b8;)V

    goto :goto_0

    :cond_1
    new-instance v0, Lcom/anthropic/claude/chat/input/images/ImageUploadFastPath$CopyCapExceeded;

    invoke-direct {v0}, Lcom/anthropic/claude/chat/input/images/ImageUploadFastPath$CopyCapExceeded;-><init>()V

    throw v0
.end method
