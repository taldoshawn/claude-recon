.class public final Lcom/anthropic/claude/chat/bottomsheet/c8;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lg82/p;


# instance fields
.field public final synthetic CF:Lb08/c1;


# direct methods
.method public constructor <init>(Lb08/c1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/chat/bottomsheet/c8;->CF:Lb08/c1;

    return-void
.end method


# virtual methods
.method public final WP(Lh9/m;I)V
    .locals 7

    .line 1
    check-cast p1, Lh9/bf;

    .line 2
    .line 3
    const v0, -0x1c562529

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, v0}, Lh9/bf;->CG(I)Lh9/m;

    .line 7
    .line 8
    .line 9
    and-int/lit8 v0, p2, 0x6

    .line 10
    .line 11
    move v1, p2

    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    invoke-virtual {p1, p0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    const/4 v1, 0x2

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    const/4 v1, 0x4

    .line 22
    :cond_0
    or-int/2addr v1, p2

    .line 23
    :cond_1
    and-int/lit8 v0, v1, 0x3

    .line 24
    .line 25
    const/4 v2, 0x0

    .line 26
    const/4 v3, 0x2

    .line 27
    if-eq v0, v3, :cond_2

    .line 28
    .line 29
    const/4 v2, 0x1

    .line 30
    :cond_2
    and-int/lit8 v0, v1, 0x1

    .line 31
    .line 32
    invoke-virtual {p1, v2, v0}, Lh9/bf;->C1(ZI)Z

    .line 33
    .line 34
    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_3

    .line 37
    .line 38
    sget-object v0, Lh14/g1;->B:Lh14/g1;

    .line 39
    .line 40
    iget-object v1, p0, Lcom/anthropic/claude/chat/bottomsheet/c8;->CF:Lb08/c1;

    .line 41
    .line 42
    iget-object v6, v1, Lb08/c1;->H:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v6, Ljava/lang/String;

    .line 45
    .line 46
    move-object v4, p1

    .line 47
    const/4 v1, 0x0

    .line 48
    const/16 v2, 0xc00

    .line 49
    .line 50
    const/4 v3, 0x6

    .line 51
    const/4 v5, 0x0

    .line 52
    invoke-virtual/range {v0 .. v6}, Lh14/g1;->C(IIILh9/m;Lj6/w;Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    goto :goto_0

    .line 56
    :cond_3
    invoke-virtual {p1}, Lh9/bf;->C4()V

    .line 57
    .line 58
    .line 59
    :goto_0
    invoke-virtual {p1}, Lh9/bf;->B5()Lh9/ct;

    .line 60
    .line 61
    .line 62
    move-result-object v0

    .line 63
    if-eqz v0, :cond_4

    .line 64
    .line 65
    new-instance v1, Le00/fs;

    .line 66
    .line 67
    const/4 v2, 0x0

    .line 68
    invoke-direct {v1, p0, p2, v2}, Le00/fs;-><init>(Ljava/lang/Object;IB)V

    .line 69
    .line 70
    .line 71
    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    .line 72
    .line 73
    :cond_4
    return-void
.end method
