.class public abstract Lcom/anthropic/claude/project/details/d;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Li75/c1;Ljava/lang/String;Ll08/j;Lh9/m;I)V
    .locals 8

    .line 1
    check-cast p3, Lh9/bf;

    .line 2
    .line 3
    const v0, 0x66253c97

    .line 4
    .line 5
    .line 6
    invoke-virtual {p3, v0}, Lh9/bf;->CG(I)Lh9/m;

    .line 7
    .line 8
    .line 9
    invoke-static {p3, p0, p4, p4}, Lg51/d;->H4(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-static {p3, p1, p4, v0}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    invoke-static {p3, p2, p4, v0}, Lg51/d;->HB(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    invoke-static {p3, v0}, Lg51/d;->JF(Ljava/lang/Object;I)Z

    .line 22
    .line 23
    .line 24
    move-result v1

    .line 25
    if-eqz v1, :cond_0

    .line 26
    .line 27
    new-instance v1, Li50/cb;

    .line 28
    .line 29
    const/4 v2, 0x6

    .line 30
    invoke-direct {v1, p2, p0, p1, v2}, Li50/cb;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 31
    .line 32
    .line 33
    const v2, 0x36d12b50

    .line 34
    .line 35
    .line 36
    invoke-static {v2, v1, p3}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    .line 37
    .line 38
    .line 39
    move-result-object v3

    .line 40
    shr-int/lit8 v0, v0, 0x6

    .line 41
    .line 42
    and-int/lit8 v0, v0, 0xe

    .line 43
    .line 44
    or-int/lit16 v5, v0, 0xc00

    .line 45
    .line 46
    move-object v0, p2

    .line 47
    move-object v4, p3

    .line 48
    const/4 v1, 0x0

    .line 49
    const/4 v2, 0x0

    .line 50
    const/4 v6, 0x6

    .line 51
    invoke-static/range {v0 .. v6}, Lk26/b4;->F(Ll08/j;Lj6/w;Ll43/b0;Li9/d;Lh9/m;II)V

    .line 52
    .line 53
    .line 54
    goto :goto_0

    .line 55
    :cond_0
    invoke-virtual {p3}, Lh9/bf;->C4()V

    .line 56
    .line 57
    .line 58
    :goto_0
    invoke-virtual {p3}, Lh9/bf;->B5()Lh9/ct;

    .line 59
    .line 60
    .line 61
    move-result-object v0

    .line 62
    if-eqz v0, :cond_1

    .line 63
    .line 64
    new-instance v7, Li63/c;

    .line 65
    .line 66
    move p3, p4

    .line 67
    const/16 p4, 0x8

    .line 68
    .line 69
    invoke-direct/range {v7 .. v12}, Li63/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IB)V

    .line 70
    .line 71
    .line 72
    iput-object v7, v0, Lh9/ct;->F:Lp69/j;

    .line 73
    .line 74
    :cond_1
    return-void
.end method
