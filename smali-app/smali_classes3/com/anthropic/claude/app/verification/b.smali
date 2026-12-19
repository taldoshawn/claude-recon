.class public abstract Lcom/anthropic/claude/app/verification/b;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(ILh9/m;Lj6/w;Lp69/b;Lp69/b;)V
    .locals 6

    check-cast p1, Lh9/bf;

    const v0, -0xa5c9516

    invoke-virtual {p1, v0}, Lh9/bf;->CG(I)Lh9/m;

    invoke-static {p1, p3, p0, p0}, Lg51/d;->G5(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p1, p4, p0, v0}, Lg51/d;->G7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    const/4 v1, 0x0

    invoke-static {p1, p2, p0, v1, v0}, Lg51/d;->BN(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v0

    invoke-static {p1, v0}, Lg51/d;->JF(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    invoke-static {v1, p1, v1, v0}, Lf89/p;->J(Lj4/p;Lh9/m;II)V

    new-instance v0, Ld56/bq;

    invoke-direct {v0, p4, p2, p3}, Ld56/bq;-><init>(Lp69/b;Lj6/w;Lp69/b;)V

    const v1, -0x525b68d0

    invoke-static {v1, v0, p1}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v0

    const/4 v1, 0x6

    invoke-static {v0, p1, v1}, Lio/sentry/config/b;->R(Li9/d;Lh9/m;I)V

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Lh9/bf;->C4()V

    :goto_0
    invoke-virtual {p1}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_1

    new-instance v2, Ld56/j;

    move-object v3, p3

    move-object v4, p4

    move-object v5, p2

    const/4 p1, 0x1

    invoke-direct/range {v2 .. v7}, Ld56/j;-><init>(Lp69/b;Lp69/b;Lj6/w;IB)V

    iput-object v2, v0, Lh9/ct;->F:Lp69/j;

    :cond_1
    return-void
.end method

.method public static final C(Lcom/anthropic/claude/app/verification/VerificationScreens;Lp69/b;Lj6/w;Lh9/m;I)V
    .locals 11

    .line 1
    check-cast p3, Lh9/bf;

    .line 2
    .line 3
    const v0, 0x617b2384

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
    invoke-static {p3, p1, p4, v0}, Lg51/d;->G7(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const/4 v1, 0x4

    .line 18
    invoke-static {p3, p2, p4, v1, v0}, Lg51/d;->BN(Ljava/lang/Object;Ljava/lang/Object;III)I

    .line 19
    .line 20
    .line 21
    move-result v3

    .line 22
    invoke-static {p3, v3}, Lg51/d;->JF(Ljava/lang/Object;I)Z

    .line 23
    .line 24
    .line 25
    move-result v0

    .line 26
    if-eqz v0, :cond_1

    .line 27
    .line 28
    if-eqz p0, :cond_0

    .line 29
    .line 30
    instance-of v0, p0, Lcom/anthropic/claude/app/verification/VerificationScreens$EnterPhoneStep;

    .line 31
    .line 32
    xor-int/lit8 v0, v0, 0x1

    .line 33
    .line 34
    and-int/lit8 v1, v3, 0x70

    .line 35
    .line 36
    or-int/lit16 v8, v1, 0xc00

    .line 37
    .line 38
    shl-int/lit8 v1, v3, 0x6

    .line 39
    .line 40
    const v2, 0xe000

    .line 41
    .line 42
    .line 43
    and-int/2addr v1, v2

    .line 44
    or-int/2addr v8, v1

    .line 45
    sget-object p2, Lj6/s;->CF:Lj6/s;

    .line 46
    .line 47
    move-object v1, p1

    .line 48
    move-object v4, p2

    .line 49
    move-object v7, p3

    .line 50
    const/4 v2, 0x0

    .line 51
    const/4 v3, 0x0

    .line 52
    const/4 v5, 0x0

    .line 53
    const/4 v6, 0x0

    .line 54
    const/16 v9, 0x64

    .line 55
    .line 56
    invoke-static/range {v0 .. v9}, Lh75/bm;->K(ZLp69/b;Lp69/b;ZLj6/w;ZLp69/j;Lh9/m;II)V

    .line 57
    .line 58
    .line 59
    goto :goto_0

    .line 60
    :cond_0
    invoke-static {}, Lo80/k;->X()V

    .line 61
    .line 62
    .line 63
    return-void

    .line 64
    :cond_1
    invoke-virtual {p3}, Lh9/bf;->C4()V

    .line 65
    .line 66
    .line 67
    :goto_0
    invoke-virtual {p3}, Lh9/bf;->B5()Lh9/ct;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    if-eqz v0, :cond_2

    .line 72
    .line 73
    new-instance v10, Lb00/q;

    .line 74
    .line 75
    move p3, p4

    .line 76
    const/16 p4, 0xd

    .line 77
    .line 78
    invoke-direct/range {v10 .. v15}, Lb00/q;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IB)V

    .line 79
    .line 80
    .line 81
    iput-object v10, v0, Lh9/ct;->F:Lp69/j;

    .line 82
    .line 83
    :cond_2
    return-void
.end method
