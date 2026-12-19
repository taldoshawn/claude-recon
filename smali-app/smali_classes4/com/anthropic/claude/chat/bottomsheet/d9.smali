.class public abstract Lcom/anthropic/claude/chat/bottomsheet/d9;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Ld98/mm;Ll08/j;Le52/fd;Le92/gt;Lh9/bf;)V
    .locals 11

    .line 1
    invoke-virtual {p0}, Ld98/mm;->TM()Le32/pp;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    const v0, 0x1daf11ca

    .line 9
    .line 10
    .line 11
    invoke-virtual {p4, v0}, Lh9/bf;->CD(I)V

    .line 12
    .line 13
    .line 14
    const/4 p0, 0x0

    .line 15
    :goto_0
    invoke-virtual {p4, v1}, Lh9/bf;->Z(Z)V

    .line 16
    .line 17
    .line 18
    goto :goto_1

    .line 19
    :cond_0
    const v2, 0x1db0327b

    .line 20
    .line 21
    .line 22
    invoke-virtual {p4, v2}, Lh9/bf;->CD(I)V

    .line 23
    .line 24
    .line 25
    invoke-static {p2, v0, p4, v1}, Le52/fj;->C(Le52/fd;Le32/pp;Lh9/m;I)Le52/f8;

    .line 26
    .line 27
    .line 28
    move-result-object p2

    .line 29
    if-nez p2, :cond_1

    .line 30
    .line 31
    const/4 p0, 0x0

    .line 32
    goto :goto_0

    .line 33
    :cond_1
    invoke-virtual {p0}, Ld98/mm;->PV()Lc78/d;

    .line 34
    .line 35
    .line 36
    move-result-object p0

    .line 37
    const/4 v0, 0x0

    .line 38
    if-eqz p0, :cond_2

    .line 39
    .line 40
    iget-object v0, p0, Lc78/d;->G:Ljava/lang/String;

    .line 41
    .line 42
    :cond_2
    invoke-static {p2, v0}, Le52/f8;->B(Le52/f8;Ljava/lang/String;)Le52/f8;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    goto :goto_0

    .line 47
    :goto_1
    iget-object v8, p3, Le92/gt;->D:Lh0/jh;

    .line 48
    .line 49
    invoke-virtual {p4, p3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 50
    .line 51
    .line 52
    move-result v0

    .line 53
    new-instance v1, Ld98/dq8;

    .line 54
    .line 55
    const/16 v2, 0xd

    .line 56
    .line 57
    invoke-direct {v1, p3, v2}, Ld98/dq8;-><init>(Ljava/lang/Object;B)V

    .line 58
    .line 59
    .line 60
    invoke-static {p4, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v9

    .line 64
    check-cast v9, Lp69/g;

    .line 65
    .line 66
    invoke-virtual {p4, p1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 67
    .line 68
    .line 69
    move-result v10

    .line 70
    new-instance v0, Le00/fr;

    .line 71
    .line 72
    const-string v4, ""

    .line 73
    .line 74
    const-string v5, "c1bebb4ca5f4"

    .line 75
    .line 76
    move-object v2, p1

    .line 77
    const/4 v1, 0x0

    .line 78
    const/4 v3, 0x0

    .line 79
    const/4 v6, 0x1

    .line 80
    const/16 v7, 0xc

    .line 81
    .line 82
    invoke-direct/range {v0 .. v7}, Le00/fr;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    .line 83
    .line 84
    .line 85
    invoke-static {p4, v10, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 86
    .line 87
    .line 88
    move-result-object v10

    .line 89
    check-cast v10, Lp70/m;

    .line 90
    .line 91
    check-cast v10, Lp69/b;

    .line 92
    .line 93
    move-object v5, p0

    .line 94
    move-object p0, p4

    .line 95
    const/4 v7, 0x0

    .line 96
    const/16 p1, 0x1b0

    .line 97
    .line 98
    invoke-static/range {v5 .. v12}, Ld72/nh;->W(Le52/f8;ZZLh0/jh;Lp69/g;Lp69/b;Lh9/m;I)V

    .line 99
    .line 100
    .line 101
    return-void
.end method
