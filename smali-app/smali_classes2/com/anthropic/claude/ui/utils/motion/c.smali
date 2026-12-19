.class public abstract Lcom/anthropic/claude/ui/utils/motion/c;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Lh9/m;)Z
    .locals 7

    .line 1
    check-cast p0, Lh9/bf;

    .line 2
    .line 3
    const v0, 0x159e614c

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0, v0}, Lh9/bf;->CD(I)V

    .line 7
    .line 8
    .line 9
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 10
    .line 11
    const/16 v1, 0x21

    .line 12
    .line 13
    const/4 v6, 0x0

    .line 14
    if-lt v0, v1, :cond_1

    .line 15
    .line 16
    sget-object v0, Lcom/anthropic/claude/ui/utils/motion/AnimatorScale;->CF:Lcom/anthropic/claude/ui/utils/motion/AnimatorScale;

    .line 17
    .line 18
    invoke-virtual {v0}, Lcom/anthropic/claude/ui/utils/motion/AnimatorScale;->BH()F

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    cmpg-float v0, v0, v6

    .line 23
    .line 24
    const/4 v1, 0x1

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    const/4 v1, 0x0

    .line 28
    :cond_0
    invoke-virtual {p0, v6}, Lh9/bf;->Z(Z)V

    .line 29
    .line 30
    .line 31
    return v1

    .line 32
    :cond_1
    sget-object v0, Lz9/v;->ON_RESUME:Lz9/v;

    .line 33
    .line 34
    invoke-virtual {p0}, Lh9/bf;->BV()Ljava/lang/Object;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    sget-object v1, Lh9/l;->B:Lh9/bs;

    .line 39
    .line 40
    if-ne v2, v1, :cond_2

    .line 41
    .line 42
    new-instance v2, Lk67/dk;

    .line 43
    .line 44
    const/16 v1, 0x10

    .line 45
    .line 46
    invoke-direct {v2, v1}, Lk67/dk;-><init>(B)V

    .line 47
    .line 48
    .line 49
    invoke-virtual {p0, v2}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    .line 50
    .line 51
    .line 52
    :cond_2
    check-cast v2, Lp69/b;

    .line 53
    .line 54
    move-object v3, p0

    .line 55
    const/4 v1, 0x0

    .line 56
    const/16 v4, 0x186

    .line 57
    .line 58
    const/4 v5, 0x2

    .line 59
    invoke-static/range {v0 .. v5}, Lh47/d;->M(Lz9/v;Lz9/b4;Lp69/b;Lh9/m;II)V

    .line 60
    .line 61
    .line 62
    sget-object v0, Lk68/v;->CF:Lk68/v;

    .line 63
    .line 64
    invoke-virtual {v0}, Lk68/v;->BH()F

    .line 65
    .line 66
    .line 67
    move-result v0

    .line 68
    cmpg-float v0, v0, v6

    .line 69
    .line 70
    const/4 v1, 0x1

    .line 71
    if-eqz v0, :cond_3

    .line 72
    .line 73
    const/4 v1, 0x0

    .line 74
    :cond_3
    invoke-virtual {p0, v6}, Lh9/bf;->Z(Z)V

    .line 75
    .line 76
    .line 77
    return v1
.end method

.method public static final C(Landroid/view/View;)Lj6/x;
    .locals 2

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x21

    if-lt v0, v1, :cond_0

    sget-object v0, Lcom/anthropic/claude/ui/utils/motion/AnimatorScale;->CF:Lcom/anthropic/claude/ui/utils/motion/AnimatorScale;

    return-object v0

    :cond_0
    sget-object v0, Lk68/v;->CF:Lk68/v;

    invoke-virtual {v0, p0}, Lk68/v;->C(Landroid/view/View;)V

    return-object v0
.end method
