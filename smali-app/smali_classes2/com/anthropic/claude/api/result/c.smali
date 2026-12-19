.class public abstract Lcom/anthropic/claude/api/result/c;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final B:J


# direct methods
.method static constructor <clinit>()V
    .locals 2

    sget-object v0, Lp80/j;->CG:Lp80/h;

    sget-object v0, Lp80/m;->CK:Lp80/m;

    const/16 v1, 0x1e

    invoke-static {v1, v0}, Lp80/l;->W(ILp80/m;)J

    move-result-wide v0

    sput-wide v0, Lcom/anthropic/claude/api/result/c;->B:J

    return-void
.end method

.method public static final B(Ld27/d;)Z
    .locals 1

    instance-of v0, p0, Ld27/c;

    if-eqz v0, :cond_0

    check-cast p0, Ld27/c;

    iget-object v0, p0, Ld27/c;->B:Ljava/lang/Throwable;

    instance-of v0, v0, Lcom/anthropic/claude/api/result/DeleteUnansweredException;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public static final C(Lp69/g;Lp69/g;Lp58/f;)Ljava/lang/Object;
    .locals 2

    new-instance v0, Ld27/x;

    const/4 v1, 0x0

    invoke-direct {v0, p1, p0, v1}, Ld27/x;-><init>(Lp69/g;Lp69/g;B)V

    invoke-static {v0, p2}, Lp90/b9;->T(Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method
