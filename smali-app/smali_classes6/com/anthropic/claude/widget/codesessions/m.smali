.class public abstract Lcom/anthropic/claude/widget/codesessions/m;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final B:Lk92/cd;

.field public static final C:Lk92/cd;

.field public static final D:F

.field public static final F:F

.field public static final G:F

.field public static final H:F

.field public static final J:F

.field public static final K:F

.field public static final L:F

.field public static final M:F

.field public static final N:F

.field public static final P:F

.field public static final Q:F

.field public static final R:F

.field public static final S:F

.field public static final T:F

.field public static final V:J

.field public static final W:J

.field public static final X:J

.field public static final Z:J


# direct methods
.method static constructor <clinit>()V
    .locals 33

    new-instance v0, Lk92/cd;

    const v6, 0x42b6cccd    # 91.4f

    const/high16 v7, 0x41600000    # 14.0f

    invoke-static {v6, v7}, Lo6/p;->D(FF)J

    move-result-wide v4

    const v1, 0x7f0800bc

    const v2, 0x7f140f4b

    const/16 v3, 0x400

    invoke-direct/range {v0 .. v5}, Lk92/cd;-><init>(IIIJ)V

    sput-object v0, Lcom/anthropic/claude/widget/codesessions/m;->B:Lk92/cd;

    new-instance v0, Lk92/cd;

    invoke-static {v6, v7}, Lo6/p;->D(FF)J

    move-result-wide v4

    const/16 v3, 0x38

    invoke-direct/range {v0 .. v5}, Lk92/cd;-><init>(IIIJ)V

    sput-object v0, Lcom/anthropic/claude/widget/codesessions/m;->C:Lk92/cd;

    const/high16 v0, 0x438c0000    # 280.0f

    sput v0, Lcom/anthropic/claude/widget/codesessions/m;->D:F

    const/high16 v1, 0x41c00000    # 24.0f

    sput v1, Lcom/anthropic/claude/widget/codesessions/m;->F:F

    const/high16 v0, 0x42680000    # 58.0f

    sput v0, Lcom/anthropic/claude/widget/codesessions/m;->G:F

    const/high16 v0, 0x41200000    # 10.0f

    sput v0, Lcom/anthropic/claude/widget/codesessions/m;->H:F

    const/high16 v2, 0x3f800000    # 1.0f

    sput v2, Lcom/anthropic/claude/widget/codesessions/m;->J:F

    sput v1, Lcom/anthropic/claude/widget/codesessions/m;->K:F

    const/high16 v1, 0x41a00000    # 20.0f

    sput v1, Lcom/anthropic/claude/widget/codesessions/m;->L:F

    const v1, 0x4195999a    # 18.7f

    sput v1, Lcom/anthropic/claude/widget/codesessions/m;->M:F

    const/high16 v1, 0x41800000    # 16.0f

    sput v1, Lcom/anthropic/claude/widget/codesessions/m;->N:F

    sput v1, Lcom/anthropic/claude/widget/codesessions/m;->P:F

    const/high16 v1, 0x40800000    # 4.0f

    sput v1, Lcom/anthropic/claude/widget/codesessions/m;->Q:F

    sput v0, Lcom/anthropic/claude/widget/codesessions/m;->R:F

    const/high16 v0, 0x41000000    # 8.0f

    sput v0, Lcom/anthropic/claude/widget/codesessions/m;->S:F

    sput v0, Lcom/anthropic/claude/widget/codesessions/m;->T:F

    const/16 v2, 0xd

    invoke-static {v2}, Lo6/p;->T(I)J

    move-result-wide v0

    sput-wide v0, Lcom/anthropic/claude/widget/codesessions/m;->V:J

    const/16 v0, 0xb

    invoke-static {v0}, Lo6/p;->T(I)J

    move-result-wide v0

    sput-wide v0, Lcom/anthropic/claude/widget/codesessions/m;->W:J

    const/16 v0, 0xf

    invoke-static {v0}, Lo6/p;->T(I)J

    move-result-wide v0

    sput-wide v0, Lcom/anthropic/claude/widget/codesessions/m;->X:J

    invoke-static {v2}, Lo6/p;->T(I)J

    move-result-wide v0

    sput-wide v0, Lcom/anthropic/claude/widget/codesessions/m;->Z:J

    sget-object v0, Lp80/n;->CH:Lp80/n;

    const-string v0, "2026-11-30T17:00:00Z"

    invoke-static {v0}, Lp80/h;->F(Ljava/lang/CharSequence;)Lp80/n;

    move-result-object v8

    new-instance v11, Lcom/anthropic/claude/widget/codesessions/q$b;

    sget-object v0, Lp80/j;->CG:Lp80/h;

    sget-object v9, Lp80/m;->CL:Lp80/m;

    const/4 v0, 0x2

    invoke-static {v0, v9}, Lp80/l;->W(ILp80/m;)J

    move-result-wide v0

    invoke-virtual {v8, v0, v1}, Lp80/n;->D(J)Lp80/n;

    move-result-object v17

    const-string v12, "session_1"

    const-string v13, "Pick a cache policy for avatars"

    const-string v14, "birdhouse-web"

    sget-object v16, Lk89/b8;->CF:Lk89/b8;

    sget-object v18, Lk89/b7;->CH:Lk89/b7;

    const/4 v15, 0x0

    invoke-direct/range {v11 .. v18}, Lcom/anthropic/claude/widget/codesessions/q$b;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lk89/b8;Lp80/n;Lk89/b7;)V

    new-instance v0, Lcom/anthropic/claude/widget/codesessions/q$b;

    const/16 v1, 0x9

    invoke-static {v1, v9}, Lp80/l;->W(ILp80/m;)J

    move-result-wide v1

    invoke-virtual {v8, v1, v2}, Lp80/n;->D(J)Lp80/n;

    move-result-object v6

    const-string v1, "session_2"

    const-string v2, "Speed up photo uploads"

    const-string v3, "birdhouse-ios"

    const-string v4, "upload-queue"

    sget-object v5, Lk89/b8;->CG:Lk89/b8;

    sget-object v7, Lk89/b7;->CF:Lk89/b7;

    invoke-direct/range {v0 .. v7}, Lcom/anthropic/claude/widget/codesessions/q$b;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lk89/b8;Lp80/n;Lk89/b7;)V

    new-instance v19, Lcom/anthropic/claude/widget/codesessions/q$b;

    sget-object v10, Lp80/m;->CM:Lp80/m;

    const/4 v1, 0x1

    invoke-static {v1, v10}, Lp80/l;->W(ILp80/m;)J

    move-result-wide v1

    invoke-virtual {v8, v1, v2}, Lp80/n;->D(J)Lp80/n;

    move-result-object v25

    const-string v20, "session_3"

    const-string v21, "Move invoices to the new API"

    const-string v22, "birdhouse-api"

    const-string v23, "invoices-v2"

    sget-object v24, Lk89/b8;->CJ:Lk89/b8;

    move-object/from16 v26, v7

    invoke-direct/range {v19 .. v26}, Lcom/anthropic/claude/widget/codesessions/q$b;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lk89/b8;Lp80/n;Lk89/b7;)V

    new-instance v20, Lcom/anthropic/claude/widget/codesessions/q$b;

    const/4 v1, 0x3

    invoke-static {v1, v10}, Lp80/l;->W(ILp80/m;)J

    move-result-wide v1

    invoke-virtual {v8, v1, v2}, Lp80/n;->D(J)Lp80/n;

    move-result-object v26

    const-string v21, "session_4"

    const-string v22, "Add dark mode to Settings"

    const-string v23, "birdhouse-ios"

    const-string v24, "settings-dark"

    sget-object v25, Lk89/b8;->CK:Lk89/b8;

    move-object/from16 v27, v7

    invoke-direct/range {v20 .. v27}, Lcom/anthropic/claude/widget/codesessions/q$b;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lk89/b8;Lp80/n;Lk89/b7;)V

    new-instance v3, Lcom/anthropic/claude/widget/codesessions/q$b;

    const/4 v4, 0x5

    invoke-static {v4, v10}, Lp80/l;->W(ILp80/m;)J

    move-result-wide v1

    invoke-virtual {v8, v1, v2}, Lp80/n;->D(J)Lp80/n;

    move-result-object v31

    const-string v26, "session_5"

    const-string v27, "Write the spring release notes"

    const-string v28, "birdhouse-docs"

    const-string v29, "spring-notes"

    move-object/from16 v30, v25

    move-object/from16 v25, v3

    move-object/from16 v32, v18

    invoke-direct/range {v25 .. v32}, Lcom/anthropic/claude/widget/codesessions/q$b;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lk89/b8;Lp80/n;Lk89/b7;)V

    move-object/from16 v1, v19

    move-object/from16 v2, v20

    filled-new-array {v11, v0, v1, v2, v3}, [Lcom/anthropic/claude/widget/codesessions/q$b;

    move-result-object v0

    invoke-static {v0}, Lp52/v;->T([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    invoke-static {v4, v9}, Lp80/l;->W(ILp80/m;)J

    move-result-wide v0

    invoke-virtual {v8, v0, v1}, Lp80/n;->D(J)Lp80/n;

    invoke-static {v4, v9}, Lp80/l;->W(ILp80/m;)J

    move-result-wide v0

    invoke-virtual {v8, v0, v1}, Lp80/n;->D(J)Lp80/n;

    const/4 v0, 0x2

    invoke-interface {v3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/anthropic/claude/widget/codesessions/q$b;

    const/16 v1, 0x6f

    invoke-static {v0, v1}, Lcom/anthropic/claude/widget/codesessions/q$b;->B38(Lcom/anthropic/claude/widget/codesessions/q$b;I)Lcom/anthropic/claude/widget/codesessions/q$b;

    move-result-object v4

    invoke-interface {v3, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/anthropic/claude/widget/codesessions/q$b;

    const/16 v1, 0x7b

    invoke-static {v0, v1}, Lcom/anthropic/claude/widget/codesessions/q$b;->B38(Lcom/anthropic/claude/widget/codesessions/q$b;I)Lcom/anthropic/claude/widget/codesessions/q$b;

    move-result-object v0

    const/4 v1, 0x4

    invoke-interface {v3, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/anthropic/claude/widget/codesessions/q$b;

    const/16 v2, 0x73

    invoke-static {v1, v2}, Lcom/anthropic/claude/widget/codesessions/q$b;->B38(Lcom/anthropic/claude/widget/codesessions/q$b;I)Lcom/anthropic/claude/widget/codesessions/q$b;

    move-result-object v1

    filled-new-array {v4, v0, v1}, [Lcom/anthropic/claude/widget/codesessions/q$b;

    move-result-object v0

    invoke-static {v0}, Lp52/v;->T([Ljava/lang/Object;)Ljava/util/List;

    return-void
.end method

.method public static final B(Lcom/anthropic/claude/widget/codesessions/q;Lp80/n;Lb05/b6;Lp69/j;Lh9/m;I)V
    .locals 12

    move-object v10, p1

    move-object/from16 p1, p4

    move-object/from16 p4, p2

    move-object p2, p0

    move-object p0, p3

    check-cast p1, Lh9/bf;

    const v0, -0x1d76db42

    invoke-virtual {p1, v0}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v1, p5

    invoke-static {p1, p2, v1, v1}, Lg51/d;->G5(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p1, v10, v1, v0}, Lg51/d;->G7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v2, p4

    invoke-static {p1, v2, v1, v0}, Lg51/d;->HB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p1, p3, v1, v0}, Lg51/d;->GF(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p1, v0}, Lg51/d;->JC(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_4

    sget-object v0, Lu4/j;->B:Lh9/b7;

    invoke-virtual {p1, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lo6/k;

    iget-wide v5, v0, Lo6/k;->B:J

    sget-object v0, Lu4/j;->C:Lh9/b7;

    invoke-virtual {p1, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Landroid/content/Context;

    sget-object v0, Lk92/t;->F:Lh9/b7;

    invoke-virtual {p1, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/util/Locale;

    sget-object v0, Lk88/b5;->B:Lh9/b7;

    invoke-virtual {p1, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    const/high16 v3, 0x41300000    # 11.0f

    if-eqz v1, :cond_0

    const/high16 v3, 0x41500000    # 13.0f

    :cond_0
    invoke-virtual {v9}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v0

    iget v0, v0, Landroid/content/res/Configuration;->fontScale:F

    new-instance v4, Lk92/cc;

    const/high16 v2, 0x3fc00000    # 1.5f

    cmpl-float v2, v0, v2

    const/high16 v7, 0x3fc00000    # 1.5f

    if-gtz v2, :cond_1

    move v7, v0

    :cond_1
    invoke-direct {v4, v7, v0, v3}, Lk92/cc;-><init>(FFF)V

    invoke-static {v5, v6}, Lo6/k;->D(J)F

    move-result v0

    sget v2, Lcom/anthropic/claude/widget/codesessions/m;->D:F

    invoke-static {v0, v2}, Lo6/h;->D(FF)I

    move-result v0

    const/4 v8, 0x0

    if-ltz v0, :cond_2

    const/4 v8, 0x1

    :cond_2
    const/high16 v7, 0x41800000    # 16.0f

    if-eqz v1, :cond_3

    sget v7, Lcom/anthropic/claude/widget/codesessions/m;->K:F

    :cond_3
    sget-object v0, Lu4/n;->B:Lu4/n;

    invoke-static {v0}, Lv3/w;->H(Lu4/q;)Lu4/q;

    move-result-object v0

    sget v2, Lcom/anthropic/claude/widget/codesessions/m;->H:F

    const/high16 v3, 0x41800000    # 16.0f

    invoke-static {v0, v7, v2, v7, v3}, Lv3/w;->N(Lu4/q;FFFF)Lu4/q;

    move-result-object p3

    new-instance v0, Lh14/gq;

    move-object v2, p2

    move-object/from16 v3, p4

    invoke-direct/range {v0 .. v12}, Lh14/gq;-><init>(ZLcom/anthropic/claude/widget/codesessions/q;Lb05/b6;Lk92/cc;JFZLandroid/content/Context;Lp80/n;Ljava/util/Locale;Lp69/j;)V

    const v1, 0x445f22b4

    invoke-static {v1, v0, p1}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v3

    move-object v0, p3

    move-object v4, p1

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/16 v5, 0xc00

    const/4 v6, 0x6

    invoke-static/range {v0 .. v6}, Lv3/w;->C(Lu4/q;IILp69/k;Lh9/m;II)V

    goto :goto_0

    :cond_4
    invoke-virtual {p1}, Lh9/bf;->C4()V

    :goto_0
    invoke-virtual {p1}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_5

    new-instance v11, Lk73/gq;

    move-object p1, v10

    move-object p3, p0

    move-object p0, p2

    move-object/from16 p2, p4

    move/from16 p4, p5

    const/16 p5, 0x7

    invoke-direct/range {v11 .. v17}, Lk73/gq;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IB)V

    iput-object v11, v0, Lh9/ct;->F:Lp69/j;

    :cond_5
    return-void
.end method

.method public static final C(Lk89/s;Lp80/n;Lb05/b6;Ljava/util/Locale;Lh9/m;I)V
    .locals 9

    .line 1
    check-cast p4, Lh9/bf;

    .line 2
    .line 3
    const v0, -0xd10959c

    .line 4
    .line 5
    .line 6
    invoke-virtual {p4, v0}, Lh9/bf;->CG(I)Lh9/m;

    .line 7
    .line 8
    .line 9
    invoke-static {p4, p0, p5, p5}, Lg51/d;->H4(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-static {p4, p1, p5, v0}, Lg51/d;->G7(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    invoke-static {p4, p2, p5, v0}, Lg51/d;->HB(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    invoke-static {p4, p3, p5, v0}, Lg51/d;->BT(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    invoke-static {p4, v3}, Lg51/d;->JC(Ljava/lang/Object;I)Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_0

    .line 30
    .line 31
    sget-object v0, Lu4/j;->C:Lh9/b7;

    .line 32
    .line 33
    invoke-virtual {p4, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    .line 34
    .line 35
    .line 36
    move-result-object v5

    .line 37
    check-cast v5, Landroid/content/Context;

    .line 38
    .line 39
    sget-object v0, Lh59/c;->CK:Lh59/c;

    .line 40
    .line 41
    sget-object v1, Lc70/x3;->CK:Lc70/x3;

    .line 42
    .line 43
    invoke-static {v5, v0, v1}, Lk88/c4;->Z(Landroid/content/Context;Lh59/c;Lc70/x3;)Landroid/content/Intent;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-static {v0}, Lu7/g;->B(Landroid/content/Intent;)Lu7/d;

    .line 48
    .line 49
    .line 50
    move-result-object v4

    .line 51
    invoke-virtual {p4, v5}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    new-instance v1, Ld71/g;

    .line 56
    .line 57
    const/4 v2, 0x2

    .line 58
    invoke-direct {v1, v5, v2}, Ld71/g;-><init>(Landroid/content/Context;B)V

    .line 59
    .line 60
    .line 61
    invoke-static {p4, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    .line 62
    .line 63
    .line 64
    move-result-object v5

    .line 65
    check-cast v5, Lp69/j;

    .line 66
    .line 67
    and-int/lit8 v0, v3, 0x7e

    .line 68
    .line 69
    or-int/lit16 v0, v0, 0x200

    .line 70
    .line 71
    and-int/lit16 v1, v3, 0x380

    .line 72
    .line 73
    or-int/2addr v0, v1

    .line 74
    and-int/lit16 v7, v3, 0x1c00

    .line 75
    .line 76
    or-int/2addr v7, v0

    .line 77
    move-object v0, p0

    .line 78
    move-object v1, p1

    .line 79
    move-object v2, p2

    .line 80
    move-object v3, p3

    .line 81
    move-object v6, p4

    .line 82
    invoke-static/range {v0 .. v7}, Lcom/anthropic/claude/widget/codesessions/m;->D(Lk89/s;Lp80/n;Lb05/b6;Ljava/util/Locale;Lu7/d;Lp69/j;Lh9/m;I)V

    .line 83
    .line 84
    .line 85
    goto :goto_0

    .line 86
    :cond_0
    invoke-virtual {p4}, Lh9/bf;->C4()V

    .line 87
    .line 88
    .line 89
    :goto_0
    invoke-virtual {p4}, Lh9/bf;->B5()Lh9/ct;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    if-eqz v0, :cond_1

    .line 94
    .line 95
    new-instance v8, Lk73/gq;

    .line 96
    .line 97
    move p4, p5

    .line 98
    const/4 p5, 0x6

    .line 99
    invoke-direct/range {v8 .. v14}, Lk73/gq;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IB)V

    .line 100
    .line 101
    .line 102
    iput-object v8, v0, Lh9/ct;->F:Lp69/j;

    .line 103
    .line 104
    :cond_1
    return-void
.end method

.method public static final D(Lk89/s;Lp80/n;Lb05/b6;Ljava/util/Locale;Lu7/d;Lp69/j;Lh9/m;I)V
    .locals 8

    .line 1
    check-cast p6, Lh9/bf;

    .line 2
    .line 3
    const v0, -0x14c4264c

    .line 4
    .line 5
    .line 6
    invoke-virtual {p6, v0}, Lh9/bf;->CG(I)Lh9/m;

    .line 7
    .line 8
    .line 9
    invoke-static {p6, p0, p7, p7}, Lg51/d;->H4(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-static {p6, p1, p7, v0}, Lg51/d;->G7(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    invoke-static {p6, p2, p7, v0}, Lg51/d;->HB(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    invoke-static {p6, p3, p7, v0}, Lg51/d;->BT(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    invoke-static {p6, p4, p7, v0}, Lg51/d;->HJ(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    invoke-static {p6, p5, p7, v0}, Lg51/d;->GM(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    invoke-static {p6, v0}, Lg51/d;->J5(Ljava/lang/Object;I)Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_0

    .line 38
    .line 39
    new-instance v0, Lj49/h3;

    .line 40
    .line 41
    move-object v1, p4

    .line 42
    move-object v2, p3

    .line 43
    move-object v3, p0

    .line 44
    move-object v4, p1

    .line 45
    move-object v5, p2

    .line 46
    move-object v6, p5

    .line 47
    const/16 v7, 0x12

    .line 48
    .line 49
    invoke-direct/range {v0 .. v7}, Lj49/h3;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 50
    .line 51
    .line 52
    const v1, -0x7b2e8186

    .line 53
    .line 54
    .line 55
    invoke-static {v1, v0, p6}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    move-object v3, p6

    .line 60
    const/4 v0, 0x0

    .line 61
    const/4 v1, 0x1

    .line 62
    const/16 v4, 0x1b0

    .line 63
    .line 64
    const/4 v5, 0x1

    .line 65
    invoke-static/range {v0 .. v5}, Lj78/cf;->G(IZLi9/d;Lh9/m;II)V

    .line 66
    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_0
    invoke-virtual {p6}, Lh9/bf;->C4()V

    .line 70
    .line 71
    .line 72
    :goto_0
    invoke-virtual {p6}, Lh9/bf;->B5()Lh9/ct;

    .line 73
    .line 74
    .line 75
    move-result-object v0

    .line 76
    if-eqz v0, :cond_1

    .line 77
    .line 78
    new-instance v7, Lk16/w;

    .line 79
    .line 80
    move p6, p7

    .line 81
    invoke-direct/range {v7 .. v14}, Lk16/w;-><init>(Lk89/s;Lp80/n;Lb05/b6;Ljava/util/Locale;Lu7/d;Lp69/j;I)V

    .line 82
    .line 83
    .line 84
    iput-object v7, v0, Lh9/ct;->F:Lp69/j;

    .line 85
    .line 86
    :cond_1
    return-void
.end method

.method public static final F(Lcom/anthropic/claude/widget/codesessions/q$b;Lb23/b3;Lu4/q;Lh9/m;I)V
    .locals 8

    .line 1
    check-cast p3, Lh9/bf;

    .line 2
    .line 3
    const v0, 0x7773ad5b

    .line 4
    .line 5
    .line 6
    invoke-virtual {p3, v0}, Lh9/bf;->CG(I)Lh9/m;

    .line 7
    .line 8
    .line 9
    invoke-static {p3, p0, p4, p4}, Lg51/d;->G5(Ljava/lang/Object;Ljava/lang/Object;II)I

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
    invoke-static {p3, p2, p4, v0}, Lg51/d;->BB(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 18
    .line 19
    .line 20
    move-result v4

    .line 21
    invoke-static {p3, v4}, Lg51/d;->JF(Ljava/lang/Object;I)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    sget-object v0, Lk88/b5;->B:Lh9/b7;

    .line 28
    .line 29
    invoke-virtual {p3, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Ljava/lang/Boolean;

    .line 34
    .line 35
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    new-instance v1, Lk73/cw;

    .line 40
    .line 41
    invoke-direct {v1, v0, p0, p1}, Lk73/cw;-><init>(ZLcom/anthropic/claude/widget/codesessions/q$b;Lb23/b3;)V

    .line 42
    .line 43
    .line 44
    const v0, -0x6d749a89

    .line 45
    .line 46
    .line 47
    invoke-static {v0, v1, p3}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    shr-int/lit8 v0, v4, 0x6

    .line 52
    .line 53
    and-int/lit8 v0, v0, 0xe

    .line 54
    .line 55
    or-int/lit16 v5, v0, 0xc00

    .line 56
    .line 57
    move-object v0, p2

    .line 58
    move-object v4, p3

    .line 59
    const/4 v1, 0x0

    .line 60
    const/4 v2, 0x1

    .line 61
    const/4 v6, 0x2

    .line 62
    invoke-static/range {v0 .. v6}, Lv3/w;->D(Lu4/q;IILp69/k;Lh9/m;II)V

    .line 63
    .line 64
    .line 65
    goto :goto_0

    .line 66
    :cond_0
    invoke-virtual {p3}, Lh9/bf;->C4()V

    .line 67
    .line 68
    .line 69
    :goto_0
    invoke-virtual {p3}, Lh9/bf;->B5()Lh9/ct;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    if-eqz v0, :cond_1

    .line 74
    .line 75
    new-instance v7, Lk89/d;

    .line 76
    .line 77
    move p3, p4

    .line 78
    const/4 p4, 0x0

    .line 79
    invoke-direct/range {v7 .. v12}, Lk89/d;-><init>(Lcom/anthropic/claude/widget/codesessions/q$b;Lb23/b3;Lu4/q;IB)V

    .line 80
    .line 81
    .line 82
    iput-object v7, v0, Lh9/ct;->F:Lp69/j;

    .line 83
    .line 84
    :cond_1
    return-void
.end method

.method public static final G(Lcom/anthropic/claude/widget/codesessions/q$b;Lp80/n;Lb23/b3;FLu4/q;Lh9/m;I)V
    .locals 8

    .line 1
    check-cast p5, Lh9/bf;

    .line 2
    .line 3
    const v0, -0x18805d89

    .line 4
    .line 5
    .line 6
    invoke-virtual {p5, v0}, Lh9/bf;->CG(I)Lh9/m;

    .line 7
    .line 8
    .line 9
    invoke-static {p5, p0, p6, p6}, Lg51/d;->G5(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-static {p5, p1, p6, v0}, Lg51/d;->G7(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    invoke-static {p5, p2, p6, v0}, Lg51/d;->BB(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    invoke-static {p5, p3, p6, v0}, Lg51/d;->BQ(Ljava/lang/Object;FII)I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    invoke-static {p5, p4, p6, v0}, Lg51/d;->CB(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 26
    .line 27
    .line 28
    move-result v6

    .line 29
    invoke-static {p5, v6}, Lg51/d;->J8(Ljava/lang/Object;I)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_0

    .line 34
    .line 35
    new-instance v0, Lk89/f;

    .line 36
    .line 37
    move-object v1, p0

    .line 38
    move-object v2, p2

    .line 39
    move-object v3, p1

    .line 40
    move v4, p3

    .line 41
    const/4 v5, 0x0

    .line 42
    invoke-direct/range {v0 .. v5}, Lk89/f;-><init>(Lcom/anthropic/claude/widget/codesessions/q$b;Lb23/b3;Lp80/n;FB)V

    .line 43
    .line 44
    .line 45
    const v1, 0x5a2216c1

    .line 46
    .line 47
    .line 48
    invoke-static {v1, v0, p5}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    shr-int/lit8 v0, v6, 0xc

    .line 53
    .line 54
    and-int/lit8 v0, v0, 0xe

    .line 55
    .line 56
    or-int/lit16 v5, v0, 0xc00

    .line 57
    .line 58
    move-object v0, p4

    .line 59
    move-object v4, p5

    .line 60
    const/4 v1, 0x1

    .line 61
    const/4 v2, 0x0

    .line 62
    const/4 v6, 0x4

    .line 63
    invoke-static/range {v0 .. v6}, Lv3/w;->C(Lu4/q;IILp69/k;Lh9/m;II)V

    .line 64
    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_0
    invoke-virtual {p5}, Lh9/bf;->C4()V

    .line 68
    .line 69
    .line 70
    :goto_0
    invoke-virtual {p5}, Lh9/bf;->B5()Lh9/ct;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    if-eqz v0, :cond_1

    .line 75
    .line 76
    new-instance v7, Lk89/g;

    .line 77
    .line 78
    move p5, p6

    .line 79
    const/4 p6, 0x0

    .line 80
    invoke-direct/range {v7 .. v14}, Lk89/g;-><init>(Lcom/anthropic/claude/widget/codesessions/q$b;Lp80/n;Lb23/b3;FLu4/q;IB)V

    .line 81
    .line 82
    .line 83
    iput-object v7, v0, Lh9/ct;->F:Lp69/j;

    .line 84
    .line 85
    :cond_1
    return-void
.end method

.method public static final H(Lcom/anthropic/claude/widget/codesessions/q$b;Lh9/m;I)V
    .locals 6

    .line 1
    check-cast p1, Lh9/bf;

    .line 2
    .line 3
    const v0, 0x3094ba07

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, v0}, Lh9/bf;->CG(I)Lh9/m;

    .line 7
    .line 8
    .line 9
    invoke-static {p1, p0, p2, p2}, Lg51/d;->G5(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-static {p1, v0}, Lg51/d;->J9(Ljava/lang/Object;I)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const/4 v5, 0x0

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    sget v0, Lcom/anthropic/claude/widget/codesessions/m;->L:F

    .line 21
    .line 22
    invoke-static {v0}, Lv3/w;->Q(F)Lu4/q;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    new-instance v1, Lk89/h;

    .line 27
    .line 28
    invoke-direct {v1, p0, v5}, Lk89/h;-><init>(Lcom/anthropic/claude/widget/codesessions/q$b;B)V

    .line 29
    .line 30
    .line 31
    const v2, 0x281ee2e5

    .line 32
    .line 33
    .line 34
    invoke-static {v2, v1, p1}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    sget-object v1, Lv3/d;->G:Lv3/d;

    .line 39
    .line 40
    move-object v3, p1

    .line 41
    const/16 v4, 0x180

    .line 42
    .line 43
    invoke-static/range {v0 .. v5}, Lv3/w;->B(Lu4/q;Lv3/d;Lp69/j;Lh9/m;II)V

    .line 44
    .line 45
    .line 46
    goto :goto_0

    .line 47
    :cond_0
    invoke-virtual {p1}, Lh9/bf;->C4()V

    .line 48
    .line 49
    .line 50
    :goto_0
    invoke-virtual {p1}, Lh9/bf;->B5()Lh9/ct;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    if-eqz v0, :cond_1

    .line 55
    .line 56
    new-instance v1, Lk89/j;

    .line 57
    .line 58
    invoke-direct {v1, p0, p2, v5}, Lk89/j;-><init>(Lcom/anthropic/claude/widget/codesessions/q$b;IB)V

    .line 59
    .line 60
    .line 61
    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    .line 62
    .line 63
    :cond_1
    return-void
.end method

.method public static final J(Lcom/anthropic/claude/widget/codesessions/q$b;Lh9/m;I)V
    .locals 5

    check-cast p1, Lh9/bf;

    const v0, 0x42750108

    invoke-virtual {p1, v0}, Lh9/bf;->CG(I)Lh9/m;

    invoke-static {p1, p0, p2, p2}, Lg51/d;->G5(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {p1, v0}, Lg51/d;->J9(Ljava/lang/Object;I)Z

    move-result v0

    const/4 v2, 0x2

    if-eqz v0, :cond_3

    iget-object v0, p0, Lcom/anthropic/claude/widget/codesessions/q$b;->J:Lk89/b7;

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    const v4, 0x7f08009f

    if-eqz v0, :cond_0

    const/4 v1, 0x1

    const v4, 0x7f0800ac

    if-eq v0, v1, :cond_0

    const v4, 0x7f0800a8

    if-eq v0, v2, :cond_0

    const v4, 0x7f0800a9

    :cond_0
    sget-object v0, Lk91/d;->B:Lv2/b;

    invoke-virtual {p1, p0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {p1}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_1

    sget-object v0, Lh9/l;->B:Lh9/bs;

    if-ne v3, v0, :cond_2

    :cond_1
    new-instance v3, Lcom/anthropic/claude/widget/codesessions/f;

    invoke-direct {v3, p0}, Lcom/anthropic/claude/widget/codesessions/f;-><init>(Lcom/anthropic/claude/widget/codesessions/q$b;)V

    invoke-virtual {p1, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_2
    check-cast v3, Lp69/g;

    const/high16 v0, 0x3f800000    # 1.0f

    invoke-static {v0, v3}, Lk91/d;->B(FLp69/g;)Lv2/b;

    move-result-object v0

    sget v1, Lcom/anthropic/claude/widget/codesessions/m;->P:F

    const/16 v3, 0x180

    invoke-static {v4, v0, v1, p1, v3}, Lcom/anthropic/claude/widget/codesessions/m;->L(ILv2/b;FLh9/m;I)V

    goto :goto_0

    :cond_3
    invoke-virtual {p1}, Lh9/bf;->C4()V

    :goto_0
    invoke-virtual {p1}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_4

    new-instance v1, Lk89/j;

    invoke-direct {v1, p0, p2, v2}, Lk89/j;-><init>(Lcom/anthropic/claude/widget/codesessions/q$b;IB)V

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_4
    return-void
.end method

.method public static final K(Lcom/anthropic/claude/widget/codesessions/q$b;Lp80/n;Lb23/b3;FLu4/q;Lh9/m;I)V
    .locals 8

    .line 1
    check-cast p5, Lh9/bf;

    .line 2
    .line 3
    const v0, -0x7d7783cb

    .line 4
    .line 5
    .line 6
    invoke-virtual {p5, v0}, Lh9/bf;->CG(I)Lh9/m;

    .line 7
    .line 8
    .line 9
    invoke-static {p5, p0, p6, p6}, Lg51/d;->G5(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-static {p5, p1, p6, v0}, Lg51/d;->G7(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    invoke-static {p5, p2, p6, v0}, Lg51/d;->BB(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    invoke-static {p5, p3, p6, v0}, Lg51/d;->BQ(Ljava/lang/Object;FII)I

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    invoke-static {p5, p4, p6, v0}, Lg51/d;->CB(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 26
    .line 27
    .line 28
    move-result v6

    .line 29
    invoke-static {p5, v6}, Lg51/d;->J8(Ljava/lang/Object;I)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-eqz v0, :cond_0

    .line 34
    .line 35
    new-instance v0, Lk89/f;

    .line 36
    .line 37
    move-object v1, p0

    .line 38
    move-object v2, p2

    .line 39
    move-object v3, p1

    .line 40
    move v4, p3

    .line 41
    const/4 v5, 0x1

    .line 42
    invoke-direct/range {v0 .. v5}, Lk89/f;-><init>(Lcom/anthropic/claude/widget/codesessions/q$b;Lb23/b3;Lp80/n;FB)V

    .line 43
    .line 44
    .line 45
    const v1, -0x1f6bd267

    .line 46
    .line 47
    .line 48
    invoke-static {v1, v0, p5}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    shr-int/lit8 v0, v6, 0xc

    .line 53
    .line 54
    and-int/lit8 v0, v0, 0xe

    .line 55
    .line 56
    or-int/lit16 v5, v0, 0xc00

    .line 57
    .line 58
    move-object v0, p4

    .line 59
    move-object v4, p5

    .line 60
    const/4 v1, 0x0

    .line 61
    const/4 v2, 0x1

    .line 62
    const/4 v6, 0x2

    .line 63
    invoke-static/range {v0 .. v6}, Lv3/w;->D(Lu4/q;IILp69/k;Lh9/m;II)V

    .line 64
    .line 65
    .line 66
    goto :goto_0

    .line 67
    :cond_0
    invoke-virtual {p5}, Lh9/bf;->C4()V

    .line 68
    .line 69
    .line 70
    :goto_0
    invoke-virtual {p5}, Lh9/bf;->B5()Lh9/ct;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    if-eqz v0, :cond_1

    .line 75
    .line 76
    new-instance v7, Lk89/g;

    .line 77
    .line 78
    move p5, p6

    .line 79
    const/4 p6, 0x1

    .line 80
    invoke-direct/range {v7 .. v14}, Lk89/g;-><init>(Lcom/anthropic/claude/widget/codesessions/q$b;Lp80/n;Lb23/b3;FLu4/q;IB)V

    .line 81
    .line 82
    .line 83
    iput-object v7, v0, Lh9/ct;->F:Lp69/j;

    .line 84
    .line 85
    :cond_1
    return-void
.end method

.method public static final L(ILv2/b;FLh9/m;I)V
    .locals 8

    .line 1
    check-cast p3, Lh9/bf;

    .line 2
    .line 3
    const v0, 0x76f26fc8

    .line 4
    .line 5
    .line 6
    invoke-virtual {p3, v0}, Lh9/bf;->CG(I)Lh9/m;

    .line 7
    .line 8
    .line 9
    invoke-static {p3, p0, p4, p4}, Lg51/d;->C(Ljava/lang/Object;III)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-static {p3, p1, p4, v0}, Lg51/d;->H7(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    invoke-static {p3, p2, p4, v0}, Lg51/d;->B7(Ljava/lang/Object;FII)I

    .line 18
    .line 19
    .line 20
    move-result v0

    .line 21
    invoke-static {p3, v0}, Lg51/d;->JF(Ljava/lang/Object;I)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_0

    .line 26
    .line 27
    new-instance v0, Lu4/b;

    .line 28
    .line 29
    invoke-direct {v0, p0}, Lu4/b;-><init>(I)V

    .line 30
    .line 31
    .line 32
    new-instance v4, Lu4/g;

    .line 33
    .line 34
    new-instance v1, Lu4/x;

    .line 35
    .line 36
    invoke-direct {v1, p1}, Lu4/x;-><init>(Lv8/b;)V

    .line 37
    .line 38
    .line 39
    invoke-direct {v4, v1}, Lu4/g;-><init>(Lu4/x;)V

    .line 40
    .line 41
    .line 42
    invoke-static {p2}, Lv3/w;->Q(F)Lu4/q;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    move-object v5, p3

    .line 47
    const/4 v1, 0x0

    .line 48
    const/4 v3, 0x0

    .line 49
    const v6, 0x8030

    .line 50
    .line 51
    .line 52
    const/16 v7, 0x8

    .line 53
    .line 54
    invoke-static/range {v0 .. v7}, Ll6/f;->B(Lu4/w;Ljava/lang/String;Lu4/q;ILu4/g;Lh9/m;II)V

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :cond_0
    invoke-virtual {p3}, Lh9/bf;->C4()V

    .line 59
    .line 60
    .line 61
    :goto_0
    invoke-virtual {p3}, Lh9/bf;->B5()Lh9/ct;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    if-eqz v0, :cond_1

    .line 66
    .line 67
    new-instance v1, Lj85/dw;

    .line 68
    .line 69
    invoke-direct {v1, p0, p1, p2, p4}, Lj85/dw;-><init>(ILv2/b;FI)V

    .line 70
    .line 71
    .line 72
    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    .line 73
    .line 74
    :cond_1
    return-void
.end method

.method public static final M(Lcom/anthropic/claude/widget/codesessions/q$b;Lh9/m;I)V
    .locals 7

    .line 1
    check-cast p1, Lh9/bf;

    .line 2
    .line 3
    const v0, -0x193481a

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, v0}, Lh9/bf;->CG(I)Lh9/m;

    .line 7
    .line 8
    .line 9
    invoke-static {p1, p0, p2, p2}, Lg51/d;->G5(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    invoke-static {p1, v0}, Lg51/d;->J9(Ljava/lang/Object;I)Z

    .line 14
    .line 15
    .line 16
    move-result v0

    .line 17
    const/4 v6, 0x1

    .line 18
    if-eqz v0, :cond_0

    .line 19
    .line 20
    sget v0, Lcom/anthropic/claude/widget/codesessions/m;->L:F

    .line 21
    .line 22
    invoke-static {v0}, Lv3/w;->Q(F)Lu4/q;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    new-instance v1, Lk89/h;

    .line 27
    .line 28
    invoke-direct {v1, p0, v6}, Lk89/h;-><init>(Lcom/anthropic/claude/widget/codesessions/q$b;B)V

    .line 29
    .line 30
    .line 31
    const v2, 0x51878044

    .line 32
    .line 33
    .line 34
    invoke-static {v2, v1, p1}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    .line 35
    .line 36
    .line 37
    move-result-object v2

    .line 38
    sget-object v1, Lv3/d;->G:Lv3/d;

    .line 39
    .line 40
    move-object v3, p1

    .line 41
    const/16 v4, 0x180

    .line 42
    .line 43
    const/4 v5, 0x0

    .line 44
    invoke-static/range {v0 .. v5}, Lv3/w;->B(Lu4/q;Lv3/d;Lp69/j;Lh9/m;II)V

    .line 45
    .line 46
    .line 47
    goto :goto_0

    .line 48
    :cond_0
    invoke-virtual {p1}, Lh9/bf;->C4()V

    .line 49
    .line 50
    .line 51
    :goto_0
    invoke-virtual {p1}, Lh9/bf;->B5()Lh9/ct;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    if-eqz v0, :cond_1

    .line 56
    .line 57
    new-instance v1, Lk89/j;

    .line 58
    .line 59
    invoke-direct {v1, p0, p2, v6}, Lk89/j;-><init>(Lcom/anthropic/claude/widget/codesessions/q$b;IB)V

    .line 60
    .line 61
    .line 62
    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    .line 63
    .line 64
    :cond_1
    return-void
.end method

.method public static final N(Lh9/m;I)V
    .locals 4

    check-cast p0, Lh9/bf;

    const v0, 0x61d3af4

    invoke-virtual {p0, v0}, Lh9/bf;->CG(I)Lh9/m;

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    const/4 v0, 0x1

    :cond_0
    and-int/lit8 v1, p1, 0x1

    invoke-virtual {p0, v0, v1}, Lh9/bf;->C1(ZI)Z

    move-result v0

    if-eqz v0, :cond_2

    sget-object v0, Lk91/d;->B:Lv2/b;

    invoke-virtual {p0}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Lh9/l;->B:Lh9/bs;

    if-ne v0, v1, :cond_1

    sget-object v0, Lk89/k;->CF:Lk89/k;

    invoke-virtual {p0, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1
    check-cast v0, Lp69/g;

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-static {v1, v0}, Lk91/d;->B(FLp69/g;)Lv2/b;

    move-result-object v0

    sget v1, Lcom/anthropic/claude/widget/codesessions/m;->M:F

    const v2, 0x7f0800b9

    const/16 v3, 0x180

    invoke-static {v2, v0, v1, p0, v3}, Lcom/anthropic/claude/widget/codesessions/m;->L(ILv2/b;FLh9/m;I)V

    goto :goto_0

    :cond_2
    invoke-virtual {p0}, Lh9/bf;->C4()V

    :goto_0
    invoke-virtual {p0}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_3

    new-instance v1, Lk58/b4;

    const/16 v2, 0xe

    invoke-direct {v1, p1, v2}, Lk58/b4;-><init>(IB)V

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_3
    return-void
.end method

.method public static final P(Lv3/v;Lcom/anthropic/claude/widget/codesessions/q$b;Lp80/n;Lb23/b3;FLh9/m;I)V
    .locals 21

    move-object/from16 v8, p5

    move-object/from16 v3, p3

    iget-wide v11, v3, Lb23/b3;->C:J

    check-cast v8, Lh9/bf;

    const v0, 0x1ce68c8a

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move-object/from16 v0, p0

    move/from16 v1, p6

    invoke-static {v8, v0, v1, v1}, Lg51/d;->H4(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v9, p1

    invoke-static {v8, v9, v1, v0}, Lg51/d;->G7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v10, p2

    invoke-static {v8, v10, v1, v0}, Lg51/d;->GB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    invoke-static {v8, v3, v1, v0}, Lg51/d;->BT(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move/from16 v2, p4

    invoke-static {v8, v2, v1, v0}, Lg51/d;->C7(Ljava/lang/Object;FII)I

    move-result v0

    invoke-static {v8, v0}, Lg51/d;->J8(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_f

    sget-object v0, Lu4/j;->C:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Landroid/content/Context;

    sget-object v0, Lk92/t;->F:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/Locale;

    sget-object v0, Lk88/b5;->B:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v16

    iget-object v0, v9, Lcom/anthropic/claude/widget/codesessions/q$b;->G:Lk89/b8;

    sget-object v1, Lk89/b8;->CF:Lk89/b8;

    const/4 v2, 0x1

    const/4 v13, 0x2

    if-eq v0, v1, :cond_0

    sget-object v1, Lk89/b8;->CH:Lk89/b8;

    const/4 v7, 0x0

    if-ne v0, v1, :cond_2

    :cond_0
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    const v1, 0x7f140f56

    if-eqz v0, :cond_1

    const v1, 0x7f140f57

    if-eq v0, v2, :cond_1

    const v1, 0x7f140ab3

    if-eq v0, v13, :cond_1

    const v1, 0x7f140f54

    const/4 v3, 0x3

    if-eq v0, v3, :cond_1

    const v1, 0x7f140f53

    :cond_1
    invoke-static {v6, v1}, Lg35/f;->F(Landroid/content/Context;I)Ljava/lang/String;

    move-result-object v7

    :cond_2
    iget-object v0, v9, Lcom/anthropic/claude/widget/codesessions/q$b;->D:Ljava/lang/String;

    iget-object v1, v9, Lcom/anthropic/claude/widget/codesessions/q$b;->F:Ljava/lang/String;

    filled-new-array {v0, v1}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lp52/t;->C0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    move-object v0, v3

    check-cast v0, Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    const/4 v4, 0x0

    if-eqz v0, :cond_3

    iget-object v0, v9, Lcom/anthropic/claude/widget/codesessions/q$b;->H:Lp80/n;

    invoke-static {v6, v0, v10, v4, v5}, Lj77/cc;->C0(Landroid/content/Context;Lp80/n;Lp80/n;ZLjava/util/Locale;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    :cond_3
    if-eqz v16, :cond_4

    invoke-static {v3, v2}, Lp52/b2;->DK(Ljava/util/List;I)Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    goto :goto_0

    :cond_4
    invoke-static {v3, v2}, Lp52/b2;->DJ(Ljava/lang/Iterable;I)Ljava/util/List;

    move-result-object v0

    new-array v1, v13, [Ljava/util/List;

    aput-object v3, v1, v4

    aput-object v0, v1, v2

    invoke-static {v1}, Lp52/v;->T([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, Lp52/b2;->BS(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v0

    :goto_0
    new-instance v10, Ljava/util/ArrayList;

    const/16 v1, 0xa

    invoke-static {v0, v1}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {v10, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :goto_1
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    const/4 v3, 0x0

    if-eqz v0, :cond_5

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    invoke-static {v7}, Lp52/v;->V(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-static {v1, v0}, Lp52/b2;->CZ(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/ArrayList;

    move-result-object v0

    const-string v1, " \u00b7 "

    const/4 v2, 0x0

    const/16 v5, 0x3e

    invoke-static/range {v0 .. v5}, Lp52/b2;->C9(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lp69/g;I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v10, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_5
    sget-object v0, Lk88/b5;->B:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_6

    iget-object v0, v9, Lcom/anthropic/claude/widget/codesessions/q$b;->J:Lk89/b7;

    sget-object v1, Lk89/b7;->CJ:Lk89/b7;

    const/16 v17, 0x0

    if-ne v0, v1, :cond_7

    :cond_6
    const/16 v17, 0x1

    :cond_7
    new-instance v7, Landroid/text/TextPaint;

    invoke-direct {v7}, Landroid/text/TextPaint;-><init>()V

    invoke-static {v11, v12}, Lo6/t;->D(J)F

    move-result v0

    invoke-virtual {v6}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v1

    invoke-static {v13, v0, v1}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    move-result v0

    invoke-virtual {v7, v0}, Landroid/graphics/Paint;->setTextSize(F)V

    invoke-virtual {v6}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v13, v0, Landroid/util/DisplayMetrics;->density:F

    sget v18, Lcom/anthropic/claude/widget/codesessions/m;->P:F

    sget v19, Lcom/anthropic/claude/widget/codesessions/m;->Q:F

    const/4 v14, 0x0

    if-eqz v17, :cond_8

    add-float v0, v19, v18

    add-float/2addr v0, v3

    mul-float v14, v0, v13

    :cond_8
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    move-result v15

    const/4 v5, 0x0

    :cond_9
    const/4 v6, 0x0

    if-ge v5, v15, :cond_a

    invoke-virtual {v10, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v6

    add-int/lit8 v5, v5, 0x1

    move-object v0, v6

    check-cast v0, Ljava/lang/String;

    invoke-virtual {v7, v0}, Landroid/graphics/Paint;->measureText(Ljava/lang/String;)F

    move-result v0

    add-float/2addr v0, v14

    mul-float v1, p4, v13

    cmpg-float v0, v0, v1

    if-gtz v0, :cond_9

    :cond_a
    check-cast v6, Ljava/lang/String;

    if-nez v6, :cond_b

    invoke-static {v10}, Lp52/b2;->CC(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/String;

    goto :goto_2

    :cond_b
    move-object v10, v6

    :goto_2
    sget-object v0, Lk91/d;->B:Lv2/b;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Lh9/l;->B:Lh9/bs;

    if-ne v0, v1, :cond_c

    sget-object v0, Lcom/anthropic/claude/widget/codesessions/k;->CF:Lcom/anthropic/claude/widget/codesessions/k;

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_c
    check-cast v0, Lp69/g;

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-static {v1, v0}, Lk91/d;->B(FLp69/g;)Lv2/b;

    move-result-object v1

    new-instance v2, Lo6/t;

    invoke-direct {v2, v11, v12}, Lo6/t;-><init>(J)V

    new-instance v0, Lv7/g;

    const/16 v5, 0x7c

    invoke-direct/range {v0 .. v5}, Lv7/g;-><init>(Lv8/b;Lo6/t;Lv7/c;Lv7/d;I)V

    sget-object v3, Lu4/n;->B:Lu4/n;

    move-object v11, v3

    if-nez v6, :cond_d

    invoke-static {v3}, Lv3/v;->B(Lu4/q;)Lu4/q;

    move-result-object v11

    :cond_d
    move-object v12, v0

    move-object v14, v8

    const/4 v13, 0x1

    const/16 v15, 0xc00

    const/16 v16, 0x0

    invoke-static/range {v10 .. v16}, Ll45/v;->G(Ljava/lang/String;Lu4/q;Lv7/g;ILh9/m;II)V

    if-eqz v17, :cond_e

    const v0, 0x314b99ca

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    move/from16 v0, v19

    invoke-static {v3, v0}, Lv3/w;->T(Lu4/q;F)Lu4/q;

    move-result-object v0

    invoke-static {v0, v8, v4}, Lv3/w;->F(Lu4/q;Lh9/m;I)V

    const v0, 0x3fcccccd    # 1.6f

    add-float v0, v18, v0

    add-float/2addr v0, v4

    invoke-static {v3, v0}, Lv3/w;->K(Lu4/q;F)Lu4/q;

    move-result-object v11

    new-instance v0, Lk89/h;

    const/4 v1, 0x2

    invoke-direct {v0, v9, v1}, Lk89/h;-><init>(Lcom/anthropic/claude/widget/codesessions/q$b;B)V

    const v1, 0x362c89c3

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v13

    sget-object v12, Lv3/d;->J:Lv3/d;

    const/16 v15, 0x180

    invoke-static/range {v11 .. v16}, Lv3/w;->B(Lu4/q;Lv3/d;Lp69/j;Lh9/m;II)V

    invoke-virtual {v8, v4}, Lh9/bf;->Z(Z)V

    goto :goto_3

    :cond_e
    const v0, 0x314f8f58

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v4}, Lh9/bf;->Z(Z)V

    goto :goto_3

    :cond_f
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_3
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_10

    new-instance v20, Le90/bq;

    move/from16 p5, p6

    const/16 p6, 0xb

    invoke-direct/range {v20 .. v27}, Le90/bq;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;FIB)V

    move-object/from16 v1, v20

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_10
    return-void
.end method

.method public static final Q(Lcom/anthropic/claude/widget/codesessions/q$b;Lb23/b3;Lu4/q;Lh9/m;I)V
    .locals 9

    .line 1
    check-cast p3, Lh9/bf;

    .line 2
    .line 3
    const v0, -0x76b47fa0

    .line 4
    .line 5
    .line 6
    invoke-virtual {p3, v0}, Lh9/bf;->CG(I)Lh9/m;

    .line 7
    .line 8
    .line 9
    invoke-static {p3, p0, p4, p4}, Lg51/d;->G5(Ljava/lang/Object;Ljava/lang/Object;II)I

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
    invoke-static {p3, p2, p4, v0}, Lg51/d;->BB(Ljava/lang/Object;Ljava/lang/Object;II)I

    .line 18
    .line 19
    .line 20
    move-result v7

    .line 21
    invoke-static {p3, v7}, Lg51/d;->JF(Ljava/lang/Object;I)Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eqz v0, :cond_2

    .line 26
    .line 27
    iget-object v6, p0, Lcom/anthropic/claude/widget/codesessions/q$b;->C:Ljava/lang/String;

    .line 28
    .line 29
    if-nez v6, :cond_0

    .line 30
    .line 31
    const v0, 0x646cf97b

    .line 32
    .line 33
    .line 34
    invoke-virtual {p3, v0}, Lh9/bf;->CD(I)V

    .line 35
    .line 36
    .line 37
    sget-object v0, Lu4/j;->C:Lh9/b7;

    .line 38
    .line 39
    invoke-virtual {p3, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object v0

    .line 43
    check-cast v0, Landroid/content/Context;

    .line 44
    .line 45
    const v1, 0x7f140f55

    .line 46
    .line 47
    .line 48
    invoke-static {v0, v1}, Lg35/f;->F(Landroid/content/Context;I)Ljava/lang/String;

    .line 49
    .line 50
    .line 51
    move-result-object v6

    .line 52
    :goto_0
    const/4 v0, 0x0

    .line 53
    invoke-virtual {p3, v0}, Lh9/bf;->Z(Z)V

    .line 54
    .line 55
    .line 56
    goto :goto_1

    .line 57
    :cond_0
    const v0, 0x646cf55d

    .line 58
    .line 59
    .line 60
    invoke-virtual {p3, v0}, Lh9/bf;->CD(I)V

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :goto_1
    sget-object v0, Lk91/d;->B:Lv2/b;

    .line 65
    .line 66
    invoke-static {p0, p3}, Lcom/anthropic/claude/widget/codesessions/m;->R(Lcom/anthropic/claude/widget/codesessions/q$b;Lh9/m;)F

    .line 67
    .line 68
    .line 69
    move-result v3

    .line 70
    invoke-virtual {p3}, Lh9/bf;->BV()Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    sget-object v1, Lh9/l;->B:Lh9/bs;

    .line 75
    .line 76
    if-ne v0, v1, :cond_1

    .line 77
    .line 78
    sget-object v0, Lcom/anthropic/claude/widget/codesessions/l;->CF:Lcom/anthropic/claude/widget/codesessions/l;

    .line 79
    .line 80
    invoke-virtual {p3, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    .line 81
    .line 82
    .line 83
    :cond_1
    check-cast v0, Lp69/g;

    .line 84
    .line 85
    invoke-static {v3, v0}, Lk91/d;->B(FLp69/g;)Lv2/b;

    .line 86
    .line 87
    .line 88
    move-result-object v1

    .line 89
    iget-wide v3, p1, Lb23/b3;->B:J

    .line 90
    .line 91
    new-instance v2, Lo6/t;

    .line 92
    .line 93
    invoke-direct {v2, v3, v4}, Lo6/t;-><init>(J)V

    .line 94
    .line 95
    .line 96
    new-instance v0, Lv7/g;

    .line 97
    .line 98
    const/4 v3, 0x0

    .line 99
    const/4 v4, 0x0

    .line 100
    const/16 v5, 0x7c

    .line 101
    .line 102
    invoke-direct/range {v0 .. v5}, Lv7/g;-><init>(Lv8/b;Lo6/t;Lv7/c;Lv7/d;I)V

    .line 103
    .line 104
    .line 105
    shr-int/lit8 v1, v7, 0x3

    .line 106
    .line 107
    and-int/lit8 v1, v1, 0x70

    .line 108
    .line 109
    or-int/lit16 v5, v1, 0xc00

    .line 110
    .line 111
    move-object v1, p2

    .line 112
    move-object v2, v0

    .line 113
    move-object v0, v6

    .line 114
    move-object v4, p3

    .line 115
    const/4 v3, 0x1

    .line 116
    const/4 v6, 0x0

    .line 117
    invoke-static/range {v0 .. v6}, Ll45/v;->G(Ljava/lang/String;Lu4/q;Lv7/g;ILh9/m;II)V

    .line 118
    .line 119
    .line 120
    goto :goto_2

    .line 121
    :cond_2
    invoke-virtual {p3}, Lh9/bf;->C4()V

    .line 122
    .line 123
    .line 124
    :goto_2
    invoke-virtual {p3}, Lh9/bf;->B5()Lh9/ct;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    if-eqz v0, :cond_3

    .line 129
    .line 130
    new-instance v8, Lk89/d;

    .line 131
    .line 132
    move p3, p4

    .line 133
    const/4 p4, 0x1

    .line 134
    invoke-direct/range {v8 .. v13}, Lk89/d;-><init>(Lcom/anthropic/claude/widget/codesessions/q$b;Lb23/b3;Lu4/q;IB)V

    .line 135
    .line 136
    .line 137
    iput-object v8, v0, Lh9/ct;->F:Lp69/j;

    .line 138
    .line 139
    :cond_3
    return-void
.end method

.method public static final R(Lcom/anthropic/claude/widget/codesessions/q$b;Lh9/m;)F
    .locals 2

    iget-object p0, p0, Lcom/anthropic/claude/widget/codesessions/q$b;->G:Lk89/b8;

    sget-object v0, Lk89/b8;->CK:Lk89/b8;

    const/4 v1, 0x0

    if-ne p0, v0, :cond_0

    check-cast p1, Lh9/bf;

    const v0, -0x40c6c1b6

    invoke-virtual {p1, v0}, Lh9/bf;->CD(I)V

    sget-object v0, Lk88/b5;->B:Lh9/b7;

    invoke-virtual {p1, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    xor-int/lit8 v0, v0, 0x1

    invoke-virtual {p1, v1}, Lh9/bf;->Z(Z)V

    goto :goto_0

    :cond_0
    check-cast p1, Lh9/bf;

    const v0, 0x27ee8fcb

    invoke-virtual {p1, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {p1, v1}, Lh9/bf;->Z(Z)V

    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    const v0, 0x3f4ccccd    # 0.8f

    return v0

    :cond_1
    const/high16 v0, 0x3f800000    # 1.0f

    return v0
.end method
