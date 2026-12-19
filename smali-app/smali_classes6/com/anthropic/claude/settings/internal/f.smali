.class public abstract Lcom/anthropic/claude/settings/internal/f;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Li59/d;Lj6/w;Lh9/m;I)V
    .locals 43

    move-object/from16 v8, p2

    check-cast v8, Lh9/bf;

    const v0, 0x388f1ac9

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move-object/from16 v7, p0

    move/from16 v9, p3

    invoke-static {v8, v7, v9, v9}, Lg51/d;->H4(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p1

    const/4 v2, 0x2

    invoke-static {v8, v1, v9, v2, v0}, Lg51/d;->B5(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v20

    move/from16 v0, v20

    invoke-static {v8, v0}, Lg51/d;->J6(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_5

    new-instance v10, Lj32/b;

    const-string v0, "None"

    const-string v1, "use real API"

    const/4 v6, 0x0

    invoke-direct {v10, v6, v0, v1}, Lj32/b;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    new-instance v11, Lj32/b;

    const-string v0, "Verified"

    const-string v1, "18+"

    const-string v2, "verified"

    invoke-direct {v11, v2, v0, v1}, Lj32/b;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    new-instance v12, Lj32/b;

    const-string v0, "Supervised"

    const-string v1, "blocked"

    const-string v2, "supervised"

    invoke-direct {v12, v2, v0, v1}, Lj32/b;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    new-instance v13, Lj32/b;

    const-string v0, "Declared adult"

    const-string v1, "18+, self-asserted"

    const-string v2, "declared_adult"

    invoke-direct {v13, v2, v0, v1}, Lj32/b;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    new-instance v14, Lj32/b;

    const-string v0, "Declared minor"

    const-string v1, "<18, self-asserted, blocked"

    const-string v2, "declared_minor"

    invoke-direct {v14, v2, v0, v1}, Lj32/b;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    new-instance v15, Lj32/b;

    const-string v0, "Declared"

    const-string v1, "self-asserted, straddles 18 or unspecified"

    const-string v2, "declared"

    invoke-direct {v15, v2, v0, v1}, Lj32/b;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    new-instance v16, Lj32/b;

    const-string v0, "unknown"

    const-string v1, "Unknown"

    move-object/from16 v2, v16

    invoke-direct {v2, v0, v1, v6}, Lj32/b;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    new-instance v17, Lj32/b;

    const-string v0, "retryable_error"

    const-string v1, "Retryable error"

    move-object/from16 v2, v17

    invoke-direct {v2, v0, v1, v6}, Lj32/b;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    new-instance v18, Lj32/b;

    const-string v0, "skipped"

    const-string v1, "Skipped"

    move-object/from16 v2, v18

    invoke-direct {v2, v0, v1, v6}, Lj32/b;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    new-instance v19, Lj32/b;

    const-string v0, "Must verify"

    const-string v1, "blocked if the must-verify stop is on"

    const-string v2, "must_verify"

    move-object/from16 v3, v19

    invoke-direct {v3, v2, v0, v1}, Lj32/b;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    filled-new-array/range {v10 .. v19}, [Lj32/b;

    move-result-object v0

    invoke-static {v0}, Lp52/v;->T([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2

    move-object v0, v7

    check-cast v0, Li59/g;

    iget-object v1, v0, Li59/g;->T:Li59/f;

    sget-object v3, Li59/g;->V:[Lp77/h;

    const/16 v4, 0xd

    aget-object v3, v3, v4

    invoke-virtual {v1, v0, v3}, Li59/f;->B(Ljava/lang/Object;Lp77/h;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :cond_0
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    const/4 v4, 0x0

    if-eqz v0, :cond_1

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    move-object v0, v4

    check-cast v0, Lj32/b;

    iget-object v0, v0, Lj32/b;->B:Ljava/lang/String;

    invoke-static {v0, v3}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    :cond_1
    check-cast v4, Lj32/b;

    if-nez v4, :cond_2

    invoke-static {v2}, Lp52/b2;->C1(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lj32/b;

    :cond_2
    iget-object v0, v4, Lj32/b;->D:Ljava/lang/String;

    iget-object v4, v4, Lj32/b;->C:Ljava/lang/String;

    if-eqz v0, :cond_3

    const-string v1, " ("

    const-string v5, ")"

    invoke-static {v4, v1, v0, v5}, Lh0/ct;->T(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    :cond_3
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v1

    sget-object v0, Lh9/l;->B:Lh9/bs;

    if-ne v1, v0, :cond_4

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v0}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v1

    invoke-virtual {v8, v1}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_4
    check-cast v1, Lh9/c6;

    new-instance v27, Lh01/b1;

    move-object/from16 v0, v27

    const/4 v5, 0x1

    const/4 v10, 0x2

    invoke-direct {v0, v5, v10}, Lh01/b1;-><init>(II)V

    invoke-interface {v1}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v28

    new-instance v0, Lj27/k;

    const/16 v5, 0x9

    invoke-direct {v0, v1, v5}, Lj27/k;-><init>(Lh9/c6;B)V

    invoke-static {v8, v6, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Lp69/b;

    new-instance v0, Lj23/p;

    const/4 v5, 0x5

    invoke-direct {v0, v4, v5}, Lj23/p;-><init>(Ljava/lang/String;B)V

    const v4, 0x43eef13d

    invoke-static {v4, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v26

    new-instance v0, Lj27/k;

    const/16 v4, 0xa

    invoke-direct {v0, v1, v4}, Lj27/k;-><init>(Lh9/c6;B)V

    invoke-static {v8, v6, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v29

    check-cast v29, Lp69/b;

    new-instance v0, Li82/bz;

    move-object v4, v7

    const/16 v5, 0xa

    invoke-direct/range {v0 .. v5}, Li82/bz;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;B)V

    const v1, 0x48d357a3

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v30

    shl-int/lit8 v0, v20, 0x6

    and-int/lit16 v0, v0, 0x1c00

    or-int/lit16 v0, v0, 0x1b6

    move/from16 v39, v0

    const-string v11, "Age signals override"

    sget-object p1, Lj6/s;->CF:Lj6/s;

    move-object/from16 v13, p1

    move-object/from16 v38, v8

    const/4 v10, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const v21, 0x7fffffff

    const/16 v22, 0x0

    const/16 v23, 0x0

    const-wide/16 v24, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    const/16 v37, 0x0

    const v40, 0x361b0030

    const/16 v41, 0x0

    const v42, 0x7f077f0

    invoke-static/range {v10 .. v42}, Lh12/r;->L(Lk9/d;Ljava/lang/String;Lp69/b;Lj6/w;ZZLp69/j;Ljava/lang/String;ILjava/lang/String;Lk3/b1;ILh13/n;Le4/cz;JLp69/j;Lh01/b3;ZLp69/b;Lp69/k;Ljava/lang/String;Ljava/lang/String;Lp69/b;Lp69/l;Lp69/j;ZLh13/p;Lh9/m;IIII)V

    goto :goto_0

    :cond_5
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_0
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_6

    new-instance v1, Lj20/c8;

    move-object/from16 v2, p1

    const/16 v3, 0xc

    invoke-direct {v1, v7, v2, v9, v3}, Lj20/c8;-><init>(Ljava/lang/Object;Ljava/lang/Object;IB)V

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_6
    return-void
.end method

.method public static final C(Ljava/lang/String;Ljava/lang/String;Lh0/jh;Lh9/m;I)V
    .locals 43

    move-object/from16 v8, p3

    check-cast v8, Lh9/bf;

    const v0, -0x3bdbfa1f

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move-object/from16 v0, p0

    move/from16 v1, p4

    invoke-static {v8, v0, v1, v1}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v2, p1

    invoke-static {v8, v2, v1, v0}, Lg51/d;->V(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v2, p2

    invoke-static {v8, v2, v1, v0}, Lg51/d;->BB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v7

    invoke-static {v8, v7}, Lg51/d;->JF(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_1

    sget-object v0, Lm4/cm;->F:Lh9/b0;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lm4/cg;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v1

    sget-object v0, Lh9/l;->B:Lh9/bs;

    if-ne v1, v0, :cond_0

    invoke-static {v8}, Lh9/j;->B0(Lh9/m;)Lp90/b8;

    move-result-object v1

    invoke-virtual {v8, v1}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_0
    check-cast v1, Lp90/b8;

    filled-new-array/range {p0 .. p0}, [Ljava/lang/Object;

    move-result-object v0

    const v3, 0x7f14140c

    invoke-static {v3, v0, v8}, Lg35/f;->T(I[Ljava/lang/Object;Lh9/m;)Ljava/lang/String;

    move-result-object v5

    const v0, 0x7f14140d

    invoke-static {v0, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v6

    const v0, 0x7f1413e2

    invoke-static {v0, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v30

    invoke-virtual {v8, v1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v0, v3

    const/16 v3, 0x120

    invoke-static {v7, v3}, Lg51/r;->D(II)Z

    move-result v3

    or-int/2addr v0, v3

    invoke-virtual {v8, v5}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v0, v3

    invoke-virtual {v8, v6}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v3

    or-int v9, v0, v3

    new-instance v0, Lh48/db;

    move-object/from16 v3, p1

    move-object/from16 v4, p2

    invoke-direct/range {v0 .. v6}, Lh48/db;-><init>(Lp90/b8;Lm4/cg;Ljava/lang/String;Lh0/jh;Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {v8, v9, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Lp69/b;

    shl-int/lit8 v0, v7, 0x3

    and-int/lit8 v0, v0, 0x70

    const v1, 0x6000006

    or-int/2addr v0, v1

    shl-int/lit8 v1, v7, 0x12

    const/high16 v2, 0x1c00000

    and-int/2addr v1, v2

    or-int v38, v0, v1

    move-object/from16 v10, p0

    move-object/from16 v16, p1

    move-object/from16 v37, v8

    const/4 v9, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const v17, 0x7fffffff

    const/16 v18, 0x0

    const/16 v19, 0x0

    move/from16 v20, v17

    const/16 v21, 0x0

    const/16 v22, 0x0

    const-wide/16 v23, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    const/16 v39, 0x30

    const/16 v40, 0x0

    const v41, 0x7eff678

    invoke-static/range {v9 .. v41}, Lh12/r;->L(Lk9/d;Ljava/lang/String;Lp69/b;Lj6/w;ZZLp69/j;Ljava/lang/String;ILjava/lang/String;Lk3/b1;ILh13/n;Le4/cz;JLp69/j;Lh01/b3;ZLp69/b;Lp69/k;Ljava/lang/String;Ljava/lang/String;Lp69/b;Lp69/l;Lp69/j;ZLh13/p;Lh9/m;IIII)V

    goto :goto_0

    :cond_1
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_0
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_2

    new-instance v42, Lj24/c8;

    move/from16 p3, p4

    const/16 p4, 0xa

    invoke-direct/range {v42 .. v47}, Lj24/c8;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IB)V

    move-object/from16 v1, v42

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_2
    return-void
.end method

.method public static final D(Lp69/b;Ll08/j;Lj6/w;Li59/d;Lc68/b1;Ljava/lang/String;Lh9/m;I)V
    .locals 15

    move-object v1, p0

    move-object/from16 v12, p6

    sget-object v0, Lj35/d;->B:Lj35/d;

    check-cast v12, Lh9/bf;

    const v2, 0x67c440f2

    invoke-virtual {v12, v2}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v3, p7

    invoke-static {v12, p0, v3, v3}, Lg51/d;->G5(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v2

    move-object/from16 v5, p1

    invoke-static {v12, v5, v3, v2}, Lg51/d;->H7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v2

    invoke-static {v12, v0, v3, v2}, Lg51/d;->HB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v4, p2

    const/16 v2, 0x78

    invoke-static {v12, v4, v3, v2, v0}, Lg51/d;->C5(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v0

    move-object/from16 v4, p3

    invoke-static {v12, v4, v3, v2, v0}, Lg51/d;->HK(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v0

    move-object/from16 v4, p4

    invoke-static {v12, v4, v3, v2, v0}, Lg51/d;->HN(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v3

    const/high16 v7, 0x180000

    and-int v0, p7, v7

    if-nez v0, :cond_0

    const/high16 v0, 0x80000

    or-int/2addr v3, v0

    :cond_0
    invoke-static {v12, v3}, Lg51/d;->JD(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-virtual {v12}, Lh9/bf;->C6()V

    and-int/lit8 v0, p7, 0x1

    const v4, -0x3fe001

    if-eqz v0, :cond_1

    invoke-virtual {v12}, Lh9/bf;->BC()Z

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual {v12}, Lh9/bf;->C4()V

    and-int/2addr v4, v3

    goto :goto_0

    :cond_1
    const-class v0, Li59/d;

    invoke-static {v0, v12}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Li59/d;

    const-class v0, Lc68/b1;

    invoke-static {v0, v12}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object p4

    check-cast p4, Lc68/b1;

    const-class v0, Lk32/c8;

    invoke-static {v0, v12}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lk32/c8;

    const/16 p5, 0x0

    if-eqz v0, :cond_2

    iget-object v0, v0, Lk32/c8;->B:Ljava/lang/String;

    move-object/from16 p5, v0

    :cond_2
    and-int/2addr v4, v3

    sget-object p2, Lj6/s;->CF:Lj6/s;

    :goto_0
    invoke-virtual {v12}, Lh9/bf;->B0()V

    move-object/from16 v6, p4

    invoke-virtual {v12, v6}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    new-instance v2, Lj32/bc_;

    const/4 v3, 0x0

    invoke-direct {v2, v6, v3}, Lj32/bc_;-><init>(Lc68/b1;B)V

    invoke-static {v12, v0, v2}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/g;

    invoke-static {v0, v12, v3}, Ll01/b;->D(Lp69/g;Lh9/m;I)V

    invoke-virtual {v12}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    sget-object v0, Lh9/l;->B:Lh9/bs;

    if-ne v3, v0, :cond_3

    invoke-static {v12}, Ld37/b5;->F(Lh9/bf;)Lh0/jh;

    move-result-object v3

    :cond_3
    check-cast v3, Lh0/jh;

    const v0, 0x7f14144c

    invoke-static {v0, v12}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v0

    new-instance v2, Li82/bq;

    const/16 v6, 0x8

    invoke-direct {v2, v3, v6}, Li82/bq;-><init>(Lh0/jh;B)V

    const v6, 0xed5233e

    invoke-static {v6, v2, v12}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v6

    new-instance v2, Li82/bz;

    move-object/from16 v8, p3

    move-object/from16 v9, p5

    invoke-direct {v2, v5, v9, v8, v3}, Li82/bz;-><init>(Ll08/j;Ljava/lang/String;Li59/d;Lh0/jh;)V

    const v3, 0x7ba2936d

    invoke-static {v3, v2, v12}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v11

    shl-int/lit8 v2, v4, 0x3

    and-int/lit8 v2, v2, 0x70

    or-int/2addr v2, v7

    shr-int/lit8 v3, v4, 0x3

    and-int/lit16 v13, v3, 0x380

    or-int/2addr v13, v2

    move-object/from16 v2, p2

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/16 v14, 0x30

    const/16 p0, 0x7b8

    invoke-static/range {v0 .. v15}, Lj58/f;->F(Ljava/lang/String;Lp69/b;Lj6/w;Ljava/lang/String;Lg82/p;Lp69/j;Lp69/j;Le4/f2;Lj6/w;ZILi9/d;Lh9/m;III)V

    goto :goto_1

    :cond_4
    invoke-virtual {v12}, Lh9/bf;->C4()V

    :goto_1
    invoke-virtual {v12}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_5

    new-instance v14, Lj32/b8;

    move-object p0, v1

    move/from16 p6, p7

    invoke-direct/range {v14 .. v21}, Lj32/b8;-><init>(Lp69/b;Ll08/j;Lj6/w;Li59/d;Lc68/b1;Ljava/lang/String;I)V

    iput-object v14, v0, Lh9/ct;->F:Lp69/j;

    :cond_5
    return-void
.end method

.method public static final F(Lh0/jh;Lj73/bg;Lf34/dd;Lcom/anthropic/claude/code/remote/stores/b;Li33/bl;Lj32/bd;Lh9/m;I)V
    .locals 52

    move-object/from16 v8, p6

    move-object/from16 v9, p5

    check-cast v8, Lh9/bf;

    const v0, -0x4a179d35

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move/from16 v1, p7

    move-object/from16 v3, p0

    invoke-static {v8, v3, v1, v1}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v2, p1

    invoke-static {v8, v2, v1, v0}, Lg51/d;->H7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v10, p2

    invoke-static {v8, v10, v1, v0}, Lg51/d;->GB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v2, p3

    invoke-static {v8, v2, v1, v0}, Lg51/d;->BT(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v12, p4

    invoke-static {v8, v12, v1, v0}, Lg51/d;->HJ(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    const/16 v2, 0x20

    invoke-static {v8, v9, v1, v2, v0}, Lg51/d;->HN(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v13

    invoke-static {v8, v13}, Lg51/d;->J5(Ljava/lang/Object;I)Z

    move-result v0

    if-eqz v0, :cond_d

    invoke-virtual {v8}, Lh9/bf;->C6()V

    and-int/lit8 v0, p7, 0x1

    if-eqz v0, :cond_0

    invoke-virtual {v8}, Lh9/bf;->BC()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_0
    const v0, -0x70001

    and-int/2addr v13, v0

    goto :goto_1

    :cond_0
    sget-object v0, Lg17/b;->B:Lh9/b0;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg16/b2;

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    new-instance v2, Ld43/k;

    const/16 v4, 0x1c

    invoke-direct {v2, v0, v4}, Ld43/k;-><init>(Lg16/b2;B)V

    invoke-static {v8, v1, v2}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lp69/g;

    const-class v0, Lj32/bd;

    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v1

    invoke-static {v1}, Ll01/b;->L(Lp70/h;)Ljava/lang/String;

    move-result-object v5

    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v4

    const/4 v6, 0x0

    const/4 v9, 0x4

    invoke-static/range {v4 .. v9}, Ll01/b;->Q(Lp77/c;Ljava/lang/Object;Ll01/bd;Lp69/g;Lh9/m;I)Ll55/c;

    move-result-object v9

    check-cast v9, Lj32/bd;

    goto :goto_0

    :goto_1
    invoke-virtual {v8}, Lh9/bf;->B0()V

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v11

    sget-object v48, Lh9/l;->B:Lh9/bs;

    move-object/from16 v0, v48

    if-ne v11, v0, :cond_1

    invoke-static {v8}, Lh9/j;->B0(Lh9/m;)Lp90/b8;

    move-result-object v11

    invoke-virtual {v8, v11}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_1
    check-cast v11, Lp90/b8;

    sget-object v0, Lg17/b;->B:Lh9/b0;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lg16/b2;

    move-object/from16 v28, v8

    const/4 v2, 0x1

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const v26, 0x7fffffff

    const/16 v27, 0x0

    const/16 v29, 0x36

    const/16 v30, 0x30

    const/16 v31, 0x17f0

    if-eqz p4, :cond_6

    const v0, -0x31f803a6

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    iget-object v0, v12, Li33/bl;->Z:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v17

    const v4, 0xe000

    and-int/2addr v4, v13

    const v6, 0x8000

    const/16 v7, 0x4000

    if-eq v4, v7, :cond_2

    and-int v0, v13, v6

    const/4 v1, 0x0

    if-eqz v0, :cond_3

    invoke-virtual {v8, v12}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    :cond_2
    const/4 v1, 0x1

    :cond_3
    new-instance v0, Lj32/b7;

    invoke-direct {v0, v12, v14}, Lj32/b7;-><init>(Li33/bl;B)V

    invoke-static {v8, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v18

    check-cast v18, Lp69/g;

    const-string v16, "Time and focus: Force quiet-hours notice"

    invoke-static/range {v15 .. v31}, Lh12/r;->Q(Lk9/d;Ljava/lang/String;ZLp69/g;Lj6/w;Ln4/l;Lp69/j;ZZLjava/lang/String;ZILk61/b8;Lh9/m;III)V

    iget-object v0, v12, Li33/bl;->B0:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v17

    if-eq v4, v7, :cond_4

    and-int v0, v13, v6

    const/4 v1, 0x0

    if-eqz v0, :cond_5

    invoke-virtual {v8, v12}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_5

    :cond_4
    const/4 v1, 0x1

    :cond_5
    new-instance v0, Lj32/b7;

    invoke-direct {v0, v12, v2}, Lj32/b7;-><init>(Li33/bl;B)V

    invoke-static {v8, v1, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v18

    check-cast v18, Lp69/g;

    const-string v16, "Time and focus: Force break suggestion"

    invoke-static/range {v15 .. v31}, Lh12/r;->Q(Lk9/d;Ljava/lang/String;ZLp69/g;Lj6/w;Ln4/l;Lp69/j;ZZLjava/lang/String;ZILk61/b8;Lh9/m;III)V

    invoke-virtual {v8, v14}, Lh9/bf;->Z(Z)V

    goto :goto_2

    :cond_6
    const v0, -0x31ee3449

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v14}, Lh9/bf;->Z(Z)V

    :goto_2
    iget-object v0, v9, Lj32/bd;->CH:Lh29/b7;

    invoke-virtual {v0}, Lh29/b7;->X()Z

    move-result v17

    invoke-virtual {v8, v9}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Lj03/bw;

    const/16 v4, 0x17

    invoke-direct {v1, v9, v4}, Lj03/bw;-><init>(Ljava/lang/Object;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v18

    check-cast v18, Lp69/g;

    const-string v16, "Experience: Bypass rate-limit/cooldown rules"

    invoke-static/range {v15 .. v31}, Lh12/r;->Q(Lk9/d;Ljava/lang/String;ZLp69/g;Lj6/w;Ln4/l;Lp69/j;ZZLjava/lang/String;ZILk61/b8;Lh9/m;III)V

    invoke-virtual {v8, v9}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v11}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    const/4 v4, 0x4

    invoke-static {v13, v4}, Lg51/r;->D(II)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Lj32/b9;

    invoke-direct {v1, v9, v11, v3, v14}, Lj32/b9;-><init>(Lj32/bd;Lp90/b8;Lh0/jh;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v17

    check-cast v17, Lp69/b;

    const-string v16, "Experience: Retrigger experience request"

    move-object/from16 v43, v8

    const/16 v18, 0x0

    const/16 v28, 0x0

    const-wide/16 v29, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    const/16 v37, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/16 v40, 0x0

    const/16 v41, 0x0

    const/16 v42, 0x0

    const/16 v44, 0x36

    const/16 v45, 0x30

    const/16 v46, 0x0

    const v47, 0x7fff7f8

    invoke-static/range {v15 .. v47}, Lh12/r;->L(Lk9/d;Ljava/lang/String;Lp69/b;Lj6/w;ZZLp69/j;Ljava/lang/String;ILjava/lang/String;Lk3/b1;ILh13/n;Le4/cz;JLp69/j;Lh01/b3;ZLp69/b;Lp69/k;Ljava/lang/String;Ljava/lang/String;Lp69/b;Lp69/l;Lp69/j;ZLh13/p;Lh9/m;IIII)V

    invoke-virtual {v8, v9}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v11}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-static {v13, v4}, Lg51/r;->D(II)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Lj32/b9;

    invoke-direct {v1, v9, v11, v3, v2}, Lj32/b9;-><init>(Lj32/bd;Lp90/b8;Lh0/jh;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v17

    check-cast v17, Lp69/b;

    const-string v16, "Reset all model notices (notices above chat input)"

    invoke-static/range {v15 .. v47}, Lh12/r;->L(Lk9/d;Ljava/lang/String;Lp69/b;Lj6/w;ZZLp69/j;Ljava/lang/String;ILjava/lang/String;Lk3/b1;ILh13/n;Le4/cz;JLp69/j;Lh01/b3;ZLp69/b;Lp69/k;Ljava/lang/String;Ljava/lang/String;Lp69/b;Lp69/l;Lp69/j;ZLh13/p;Lh9/m;IIII)V

    and-int/lit8 v0, v13, 0x70

    const/16 v1, 0x20

    if-eq v0, v1, :cond_7

    and-int/lit8 v0, v13, 0x40

    const/4 v1, 0x0

    if-eqz v0, :cond_8

    move-object/from16 v0, p1

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_8

    :cond_7
    const/4 v1, 0x1

    :cond_8
    invoke-virtual {v8, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr v0, v1

    invoke-virtual {v8, v5}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8, v9}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8, v11}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-static {v13, v4}, Lg51/r;->D(II)Z

    move-result v1

    or-int v12, v1, v0

    new-instance v0, Lh48/db;

    move-object/from16 v1, p1

    move-object v2, v10

    move-object v3, v5

    move-object v4, v9

    move-object v5, v11

    move-object/from16 v6, p0

    const/16 v7, 0xc

    invoke-direct/range {v0 .. v7}, Lh48/db;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v12, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v17

    check-cast v17, Lp69/b;

    const-string v16, "Reset NUX states (one-time tooltips, prompts, hints)"

    invoke-static/range {v15 .. v47}, Lh12/r;->L(Lk9/d;Ljava/lang/String;Lp69/b;Lj6/w;ZZLp69/j;Ljava/lang/String;ILjava/lang/String;Lk3/b1;ILh13/n;Le4/cz;JLp69/j;Lh01/b3;ZLp69/b;Lp69/k;Ljava/lang/String;Ljava/lang/String;Lp69/b;Lp69/l;Lp69/j;ZLh13/p;Lh9/m;IIII)V

    if-eqz p2, :cond_c

    const v0, -0x31d038e1    # -7.372656E8f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v12

    move-object/from16 v1, v48

    if-ne v12, v1, :cond_9

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v0}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v12

    invoke-virtual {v8, v12}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_9
    check-cast v12, Lh9/c6;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v5

    if-ne v5, v1, :cond_a

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v0}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v5

    invoke-virtual {v8, v5}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_a
    check-cast v5, Lh9/c6;

    invoke-virtual/range {p2 .. p2}, Lf34/dd;->R()Z

    move-result v32

    invoke-virtual {v8, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Lf33/hq;

    const/4 v2, 0x1

    invoke-direct {v1, v10, v2}, Lf33/hq;-><init>(Lf34/dd;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v33

    check-cast v33, Lp69/g;

    const-string v31, "Code: Force GitHub disconnected"

    const/16 v30, 0x0

    move/from16 v41, v26

    const/16 v46, 0x17f0

    invoke-static/range {v30 .. v46}, Lh12/r;->Q(Lk9/d;Ljava/lang/String;ZLp69/g;Lj6/w;Ln4/l;Lp69/j;ZZLjava/lang/String;ZILk61/b8;Lh9/m;III)V

    iget-object v0, v10, Lf34/dd;->K:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v32

    invoke-virtual {v8, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Lf33/hq;

    const/4 v2, 0x2

    invoke-direct {v1, v10, v2}, Lf33/hq;-><init>(Lf34/dd;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v33

    check-cast v33, Lp69/g;

    const-string v31, "Code: Force empty session list"

    invoke-static/range {v30 .. v46}, Lh12/r;->Q(Lk9/d;Ljava/lang/String;ZLp69/g;Lj6/w;Ln4/l;Lp69/j;ZZLjava/lang/String;ZILk61/b8;Lh9/m;III)V

    invoke-virtual/range {p2 .. p2}, Lf34/dd;->S()Z

    move-result v32

    invoke-virtual {v8, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Lf33/hq;

    const/4 v2, 0x3

    invoke-direct {v1, v10, v2}, Lf33/hq;-><init>(Lf34/dd;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v33

    check-cast v33, Lp69/g;

    const-string v31, "Code: Force no environments (cold-start QA)"

    invoke-static/range {v30 .. v46}, Lh12/r;->Q(Lk9/d;Ljava/lang/String;ZLp69/g;Lj6/w;Ln4/l;Lp69/j;ZZLjava/lang/String;ZILk61/b8;Lh9/m;III)V

    new-instance v0, Lj27/k;

    const/16 v1, 0x8

    invoke-direct {v0, v12, v1}, Lj27/k;-><init>(Lh9/c6;B)V

    invoke-static {v8, v14, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v17

    check-cast v17, Lp69/b;

    const-string v16, "Reset Claude Code Remote onboarding"

    const-wide/16 v29, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v41, 0x0

    const/16 v44, 0x1b6

    const/16 v46, 0x0

    invoke-static/range {v15 .. v47}, Lh12/r;->L(Lk9/d;Ljava/lang/String;Lp69/b;Lj6/w;ZZLp69/j;Ljava/lang/String;ILjava/lang/String;Lk3/b1;ILh13/n;Le4/cz;JLp69/j;Lh01/b3;ZLp69/b;Lp69/k;Ljava/lang/String;Ljava/lang/String;Lp69/b;Lp69/l;Lp69/j;ZLh13/p;Lh9/m;IIII)V

    invoke-interface {v12}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_b

    const v0, -0x31bbe065

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-interface {v5}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v26

    invoke-virtual {v8, v11}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x800

    invoke-static {v13, v1}, Lg51/r;->D(II)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8, v10}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    const/4 v1, 0x4

    invoke-static {v13, v1}, Lg51/r;->D(II)Z

    move-result v1

    or-int v10, v0, v1

    new-instance v0, Lh48/db;

    move-object v1, v11

    move-object/from16 v2, p3

    move-object/from16 v3, p2

    move-object v4, v6

    move-object v6, v12

    const/16 v7, 0xb

    invoke-direct/range {v0 .. v7}, Lh48/db;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v10, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v21

    check-cast v21, Lp69/b;

    new-instance v0, Lj27/k;

    const/4 v1, 0x7

    invoke-direct {v0, v12, v1}, Lj27/k;-><init>(Lh9/c6;B)V

    invoke-static {v8, v14, v0}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v22

    check-cast v22, Lp69/b;

    const-string v17, "Reset Claude Code Remote onboarding?"

    const-string v18, "This archives all Code environments and clears local onboarding state (including a \"Not now\" skip). GitHub stays connected (mobile\'s cold-start state needs it; use the toggle above to force-disconnect). Sessions are untouched and count as a non-empty account, so restart the app and enable \"Force no environments\" to see the cold-start flow again on an account that has any."

    const-string v19, "Reset"

    sget-object v20, Lg86/bj;->CH:Lg86/bj;

    move-object/from16 v38, v8

    const/16 v29, 0x0

    const/16 v30, 0x0

    const v39, 0x30d86

    const v42, 0x3ffdc0

    invoke-static/range {v17 .. v42}, Lg90/d2;->R(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lg86/bt;Lp69/b;Lp69/b;Lj6/w;Lp69/b;Lp69/j;ZZLjava/lang/String;Ljava/lang/String;Lp69/j;ZLjava/lang/String;Lj6/w;ZLjava/lang/String;ZZLh9/m;IIII)V

    invoke-virtual {v8, v14}, Lh9/bf;->Z(Z)V

    goto :goto_3

    :cond_b
    const v0, -0x319aefe9

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v14}, Lh9/bf;->Z(Z)V

    :goto_3
    invoke-virtual {v8, v14}, Lh9/bf;->Z(Z)V

    goto :goto_4

    :cond_c
    const v0, -0x319ad8a9    # -9.6114016E8f

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v14}, Lh9/bf;->Z(Z)V

    goto :goto_4

    :cond_d
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_4
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_e

    new-instance v49, Lj32/b8;

    move/from16 v51, p7

    move-object/from16 p5, v9

    const/16 v50, 0x0

    invoke-direct/range {v49 .. v57}, Lj32/b8;-><init>(BILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    move-object/from16 v1, v49

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_e
    return-void
.end method
