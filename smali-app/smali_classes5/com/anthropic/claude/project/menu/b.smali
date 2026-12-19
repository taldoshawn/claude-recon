.class public abstract Lcom/anthropic/claude/project/menu/b;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final B:Lh9/b7;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Li82/dn;

    const/16 v1, 0x8

    invoke-direct {v0, v1}, Li82/dn;-><init>(B)V

    new-instance v1, Lh9/b7;

    const/4 v2, 0x1

    invoke-direct {v1, v0, v2}, Lh9/b7;-><init>(Lp69/b;B)V

    sput-object v1, Lcom/anthropic/claude/project/menu/b;->B:Lh9/b7;

    return-void
.end method

.method public static final B(Ld21/h;Lp69/b;Lp69/g;Lp69/b;Lj6/w;Li90/m;Ljava/lang/String;Lp69/g;Lp69/b;Lp69/b;ZLp69/b;Li9/d;Lh9/m;III)V
    .locals 24

    move-object/from16 v8, p13

    check-cast v8, Lh9/bf;

    const v0, 0x38794b6b

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    and-int/lit8 v0, p14, 0x6

    move-object/from16 v12, p0

    move/from16 v13, p14

    if-nez v0, :cond_1

    invoke-virtual {v8, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/4 v13, 0x2

    if-eqz v0, :cond_0

    const/4 v13, 0x4

    :cond_0
    or-int v13, v13, p14

    :cond_1
    and-int/lit8 v0, p14, 0x30

    if-nez v0, :cond_3

    move-object/from16 v0, p1

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x10

    if-eqz v0, :cond_2

    const/16 v1, 0x20

    :cond_2
    or-int/2addr v13, v1

    :cond_3
    move/from16 v3, p14

    and-int/lit16 v0, v3, 0x180

    if-nez v0, :cond_5

    move-object/from16 v0, p2

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x80

    if-eqz v0, :cond_4

    const/16 v1, 0x100

    :cond_4
    or-int/2addr v13, v1

    :cond_5
    and-int/lit16 v0, v3, 0xc00

    if-nez v0, :cond_7

    move-object/from16 v0, p3

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x400

    if-eqz v0, :cond_6

    const/16 v1, 0x800

    :cond_6
    or-int/2addr v13, v1

    :cond_7
    and-int/lit8 v16, p16, 0x10

    if-eqz v16, :cond_8

    or-int/lit16 v13, v13, 0x6000

    goto :goto_0

    :cond_8
    and-int/lit16 v0, v3, 0x6000

    if-nez v0, :cond_a

    move-object/from16 v0, p4

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x2000

    if-eqz v0, :cond_9

    const/16 v1, 0x4000

    :cond_9
    or-int/2addr v13, v1

    :cond_a
    :goto_0
    const/high16 v0, 0x30000

    and-int/2addr v0, v3

    if-nez v0, :cond_c

    move-object/from16 v0, p5

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x10000

    if-eqz v0, :cond_b

    const/high16 v1, 0x20000

    :cond_b
    or-int/2addr v13, v1

    :cond_c
    and-int/lit8 v17, p16, 0x40

    const/high16 v0, 0x180000

    if-eqz v17, :cond_d

    or-int/2addr v13, v0

    goto :goto_1

    :cond_d
    and-int/2addr v0, v3

    if-nez v0, :cond_f

    move-object/from16 v0, p6

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x80000

    if-eqz v0, :cond_e

    const/high16 v1, 0x100000

    :cond_e
    or-int/2addr v13, v1

    :cond_f
    :goto_1
    move/from16 v7, p16

    and-int/lit16 v3, v7, 0x80

    const/high16 v0, 0xc00000

    if-eqz v3, :cond_10

    or-int/2addr v13, v0

    goto :goto_2

    :cond_10
    and-int v0, p14, v0

    if-nez v0, :cond_12

    move-object/from16 v0, p7

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x400000

    if-eqz v0, :cond_11

    const/high16 v1, 0x800000

    :cond_11
    or-int/2addr v13, v1

    :cond_12
    :goto_2
    and-int/lit16 v4, v7, 0x100

    const/high16 v0, 0x6000000

    if-eqz v4, :cond_13

    or-int/2addr v13, v0

    goto :goto_3

    :cond_13
    and-int v0, p14, v0

    if-nez v0, :cond_15

    move-object/from16 v0, p8

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x2000000

    if-eqz v0, :cond_14

    const/high16 v1, 0x4000000

    :cond_14
    or-int/2addr v13, v1

    :cond_15
    :goto_3
    and-int/lit16 v5, v7, 0x200

    const/high16 v0, 0x30000000

    if-eqz v5, :cond_16

    or-int/2addr v13, v0

    goto :goto_4

    :cond_16
    and-int v0, p14, v0

    if-nez v0, :cond_18

    move-object/from16 v0, p9

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x10000000

    if-eqz v0, :cond_17

    const/high16 v1, 0x20000000

    :cond_17
    or-int/2addr v13, v1

    :cond_18
    :goto_4
    and-int/lit16 v6, v7, 0x400

    if-eqz v6, :cond_19

    or-int/lit8 v15, p15, 0x6

    goto :goto_5

    :cond_19
    and-int/lit8 v0, p15, 0x6

    move/from16 v15, p15

    if-nez v0, :cond_1b

    move/from16 v0, p10

    invoke-virtual {v8, v0}, Lh9/bf;->M(Z)Z

    move-result v0

    const/4 v15, 0x2

    if-eqz v0, :cond_1a

    const/4 v15, 0x4

    :cond_1a
    or-int v15, p15, v15

    :cond_1b
    :goto_5
    and-int/lit16 v7, v7, 0x800

    if-eqz v7, :cond_1c

    or-int/lit8 v15, v15, 0x30

    goto :goto_6

    :cond_1c
    and-int/lit8 v0, p15, 0x30

    if-nez v0, :cond_1e

    move-object/from16 v0, p11

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x10

    if-eqz v0, :cond_1d

    const/16 v1, 0x20

    :cond_1d
    or-int/2addr v15, v1

    :cond_1e
    :goto_6
    move/from16 v0, p15

    and-int/lit16 v0, v0, 0x180

    if-nez v0, :cond_20

    move-object/from16 v0, p12

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x80

    if-eqz v0, :cond_1f

    const/16 v1, 0x100

    :cond_1f
    or-int/2addr v15, v1

    :cond_20
    const v0, 0x12492493

    and-int/2addr v0, v13

    const v1, 0x12492492

    if-ne v0, v1, :cond_21

    and-int/lit16 v0, v15, 0x93

    const/4 v1, 0x0

    const/16 v2, 0x92

    if-eq v0, v2, :cond_22

    :cond_21
    const/4 v1, 0x1

    :cond_22
    and-int/lit8 v0, v13, 0x1

    invoke-virtual {v8, v1, v0}, Lh9/bf;->C1(ZI)Z

    move-result v0

    if-eqz v0, :cond_4e

    if-eqz v16, :cond_23

    sget-object p4, Lj6/s;->CF:Lj6/s;

    :cond_23
    if-eqz v17, :cond_24

    const-string p6, ""

    :cond_24
    sget-object v9, Lh9/l;->B:Lh9/bs;

    if-eqz v3, :cond_26

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object p7

    move-object/from16 v0, p7

    if-ne v0, v9, :cond_25

    new-instance p7, Li81/c;

    move-object/from16 v0, p7

    const/16 v1, 0xe

    invoke-direct {v0, v1}, Li81/c;-><init>(B)V

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_25
    check-cast p7, Lp69/g;

    :cond_26
    if-eqz v4, :cond_28

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object p8

    move-object/from16 v0, p8

    if-ne v0, v9, :cond_27

    new-instance p8, Li82/dn;

    move-object/from16 v0, p8

    const/4 v1, 0x2

    invoke-direct {v0, v1}, Li82/dn;-><init>(B)V

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_27
    check-cast p8, Lp69/b;

    :cond_28
    if-eqz v5, :cond_2a

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object p9

    move-object/from16 v0, p9

    if-ne v0, v9, :cond_29

    new-instance p9, Li82/dn;

    move-object/from16 v0, p9

    const/4 v1, 0x3

    invoke-direct {v0, v1}, Li82/dn;-><init>(B)V

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_29
    check-cast p9, Lp69/b;

    :cond_2a
    if-eqz v6, :cond_2b

    const/16 p10, 0x1

    :cond_2b
    const/4 v3, 0x4

    if-eqz v7, :cond_2d

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object p11

    move-object/from16 v0, p11

    if-ne v0, v9, :cond_2c

    new-instance p11, Li82/dn;

    move-object/from16 v0, p11

    invoke-direct {v0, v3}, Li82/dn;-><init>(B)V

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_2c
    check-cast p11, Lp69/b;

    :cond_2d
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v11

    if-ne v11, v9, :cond_2e

    const/4 v0, 0x0

    invoke-static {v0}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v11

    invoke-virtual {v8, v11}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_2e
    check-cast v11, Lh9/c6;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v14

    if-ne v14, v9, :cond_2f

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v0}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v14

    invoke-virtual {v8, v14}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_2f
    check-cast v14, Lh9/c6;

    const/4 v5, 0x1

    if-nez p2, :cond_30

    const/4 v5, 0x0

    :cond_30
    sget-object v0, Ld23/bg;->CG:Ld23/bg;

    iget-object v1, v12, Ld21/h;->B:Ljava/lang/String;

    invoke-static {v0, v1, v8}, Le50/c9;->B(Ld23/bg;Ljava/lang/String;Lh9/m;)Le50/cb;

    move-result-object v4

    and-int/lit8 v16, v13, 0xe

    move/from16 v1, v16

    const/4 v0, 0x1

    if-eq v1, v3, :cond_31

    const/4 v0, 0x0

    :cond_31
    invoke-virtual {v8, v5}, Lh9/bf;->M(Z)Z

    move-result v1

    or-int/2addr v0, v1

    and-int/lit8 v1, v15, 0xe

    const/4 v2, 0x1

    if-eq v1, v3, :cond_32

    const/4 v2, 0x0

    :cond_32
    or-int/2addr v0, v2

    const/high16 v6, 0x70000

    and-int/2addr v6, v13

    const/4 v1, 0x1

    const/high16 v2, 0x20000

    if-eq v6, v2, :cond_33

    const/4 v1, 0x0

    :cond_33
    or-int/2addr v0, v1

    invoke-virtual {v8, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v10

    if-nez v0, :cond_34

    if-ne v10, v9, :cond_42

    :cond_34
    invoke-virtual/range {p0 .. p0}, Ld21/h;->B41()Z

    move-result v17

    move-object/from16 v10, p5

    if-eqz p5, :cond_37

    iget-boolean v3, v10, Li90/m;->B:Z

    iget-object v0, v12, Ld21/h;->W:Ljava/util/List;

    if-eqz v0, :cond_35

    sget-object v1, Ld21/b8;->CN:Ld21/b8;

    invoke-interface {v0, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x1

    if-eq v0, v1, :cond_36

    :cond_35
    const/4 v1, 0x0

    :cond_36
    iget-boolean v0, v10, Li90/m;->C:Z

    iget-boolean v2, v12, Ld21/h;->F:Z

    if-eqz v3, :cond_37

    if-eqz v1, :cond_37

    const/4 v7, 0x1

    if-nez v0, :cond_38

    if-eqz v2, :cond_38

    :cond_37
    const/4 v7, 0x0

    :cond_38
    if-eqz p5, :cond_39

    iget-boolean v0, v10, Li90/m;->B:Z

    iget-boolean v1, v12, Ld21/h;->F:Z

    if-eqz v0, :cond_39

    const/4 v10, 0x1

    if-eqz v1, :cond_3a

    :cond_39
    const/4 v10, 0x0

    :cond_3a
    invoke-static {}, Lp52/v;->P()Lp53/d;

    move-result-object v3

    new-instance v0, Li84/d;

    iget-boolean v1, v12, Ld21/h;->N:Z

    invoke-direct {v0, v1}, Li84/d;-><init>(Z)V

    invoke-virtual {v3, v0}, Lp53/d;->add(Ljava/lang/Object;)Z

    if-eqz v4, :cond_3b

    invoke-static/range {p0 .. p0}, Lb96/b;->B2(Ld21/h;)Z

    move-result v0

    if-nez v0, :cond_3b

    new-instance v0, Li84/g;

    invoke-direct {v0, v4}, Li84/g;-><init>(Le50/cb;)V

    invoke-virtual {v3, v0}, Lp53/d;->add(Ljava/lang/Object;)Z

    :cond_3b
    if-eqz v17, :cond_3c

    sget-object v0, Li84/c;->CF:Li84/c;

    invoke-virtual {v3, v0}, Lp53/d;->add(Ljava/lang/Object;)Z

    :cond_3c
    if-eqz v7, :cond_3d

    sget-object v0, Li84/c;->CG:Li84/c;

    invoke-virtual {v3, v0}, Lp53/d;->add(Ljava/lang/Object;)Z

    :cond_3d
    if-eqz v10, :cond_3e

    sget-object v0, Li84/f;->CH:Li84/f;

    invoke-virtual {v3, v0}, Lp53/d;->add(Ljava/lang/Object;)Z

    :cond_3e
    if-eqz v5, :cond_40

    if-eqz v17, :cond_40

    invoke-static/range {p0 .. p0}, Lb96/b;->B2(Ld21/h;)Z

    move-result v0

    if-eqz v0, :cond_3f

    sget-object v0, Li84/h;->CH:Li84/h;

    goto :goto_7

    :cond_3f
    sget-object v0, Li84/c;->CH:Li84/c;

    :goto_7
    invoke-virtual {v3, v0}, Lp53/d;->add(Ljava/lang/Object;)Z

    :cond_40
    if-eqz p10, :cond_41

    invoke-virtual/range {p0 .. p0}, Ld21/h;->B40()Z

    move-result v0

    if-eqz v0, :cond_41

    sget-object v0, Li84/c;->CJ:Li84/c;

    invoke-virtual {v3, v0}, Lp53/d;->add(Ljava/lang/Object;)Z

    :cond_41
    invoke-static {v3}, Lp52/v;->J(Ljava/util/List;)Lp53/d;

    move-result-object v10

    invoke-virtual {v8, v10}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_42
    check-cast v10, Ljava/util/List;

    const v0, -0xab5655

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    new-instance v12, Ljava/util/ArrayList;

    const/16 v0, 0xa

    invoke-static {v10, v0}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v0

    invoke-direct {v12, v0}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v10}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v17

    :goto_8
    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_43

    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Li84/j;

    invoke-static {v0}, Lh02/g;->BG(Li84/j;)I

    move-result v0

    invoke-static {v0, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v12, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_8

    :cond_43
    const/4 v0, 0x0

    invoke-virtual {v8, v0}, Lh9/bf;->Z(Z)V

    move/from16 v2, v16

    const/4 v0, 0x1

    const/4 v1, 0x4

    if-eq v2, v1, :cond_44

    const/4 v0, 0x0

    :cond_44
    invoke-virtual {v8, v10}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    and-int/lit8 v1, v13, 0x70

    const/4 v2, 0x1

    const/16 v3, 0x20

    if-eq v1, v3, :cond_45

    const/4 v2, 0x0

    :cond_45
    or-int/2addr v0, v2

    and-int/lit16 v1, v13, 0x380

    const/4 v2, 0x1

    const/16 v4, 0x100

    if-eq v1, v4, :cond_46

    const/4 v2, 0x0

    :cond_46
    or-int/2addr v0, v2

    const/4 v1, 0x1

    const/high16 v2, 0x20000

    if-eq v6, v2, :cond_47

    const/4 v1, 0x0

    :cond_47
    or-int/2addr v0, v1

    and-int/lit8 v1, v15, 0x70

    const/4 v2, 0x1

    if-eq v1, v3, :cond_48

    const/4 v2, 0x0

    :cond_48
    or-int/2addr v0, v2

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_49

    if-ne v3, v9, :cond_4a

    :cond_49
    new-instance v0, Lf53/v;

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p5

    move-object/from16 v4, p11

    move-object/from16 v5, p2

    move-object v6, v11

    const/16 v7, 0xe

    invoke-direct/range {v0 .. v7}, Lf53/v;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lp69/g;Ljava/lang/Object;B)V

    new-instance v3, Li84/k;

    new-instance v1, Li81/c;

    const/16 v2, 0xd

    invoke-direct {v1, v2}, Li81/c;-><init>(B)V

    invoke-static {v10, v12, v1, v0}, Lk61/w;->B6(Ljava/util/List;Ljava/util/List;Lp69/g;Lp69/g;)Ljava/util/ArrayList;

    move-result-object v1

    invoke-direct {v3, v10, v1, v0}, Li84/k;-><init>(Ljava/util/List;Ljava/util/ArrayList;Lf53/v;)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_4a
    check-cast v3, Li84/k;

    sget-object v0, Lj6/c;->CF:Lj6/m;

    move-object/from16 v1, p4

    const/4 v2, 0x0

    invoke-static {v0, v2, v8, v1, v11}, Ld98/zs;->H(Lj6/m;ZLh9/bf;Lj6/w;Lh9/c6;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Li84/c;

    const/4 v1, 0x1

    if-nez v0, :cond_4b

    invoke-interface {v14}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_4b

    const/4 v1, 0x0

    :cond_4b
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    and-int/lit16 v1, v15, 0x380

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    move-object/from16 v2, p12

    invoke-virtual {v2, v3, v0, v8, v1}, Li9/d;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-interface {v11}, Lh9/dq;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Li84/c;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v9, :cond_4c

    new-instance v3, Li54/cj;

    const/16 v0, 0x1c

    invoke-direct {v3, v11, v0}, Li54/cj;-><init>(Lh9/c6;B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_4c
    check-cast v3, Lp69/b;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v15

    if-ne v15, v9, :cond_4d

    new-instance v15, Li53/q;

    const/16 v0, 0xa

    invoke-direct {v15, v14, v0}, Li53/q;-><init>(Lh9/c6;B)V

    invoke-virtual {v8, v15}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_4d
    check-cast v15, Lp69/g;

    const/high16 v0, 0x1b0000

    or-int v0, v16, v0

    shr-int/lit8 v1, v13, 0x3

    and-int/lit8 v2, v1, 0x70

    or-int/2addr v0, v2

    and-int/lit16 v1, v1, 0x380

    or-int/2addr v0, v1

    shr-int/lit8 v1, v13, 0x6

    and-int/lit16 v1, v1, 0x1c00

    or-int/2addr v0, v1

    shl-int/lit8 v1, v13, 0x3

    const/high16 v2, 0x1c00000

    and-int/2addr v2, v1

    or-int/2addr v0, v2

    const/high16 v2, 0xe000000

    and-int/2addr v2, v1

    or-int/2addr v0, v2

    const/high16 v2, 0x70000000

    and-int/2addr v1, v2

    or-int v21, v0, v1

    shr-int/lit8 v0, v13, 0x1b

    and-int/lit8 v22, v0, 0xe

    move-object/from16 v9, p0

    move-object/from16 v10, p2

    move-object/from16 v11, p3

    move-object/from16 v12, p5

    move-object v13, v4

    move-object v14, v3

    move-object/from16 v16, p6

    move-object/from16 v17, p7

    move-object/from16 v18, p8

    move-object/from16 v19, p9

    move-object/from16 v20, v8

    invoke-static/range {v9 .. v22}, Lcom/anthropic/claude/project/menu/b;->C(Ld21/h;Lp69/g;Lp69/b;Li90/m;Li84/c;Lp69/b;Lp69/g;Ljava/lang/String;Lp69/g;Lp69/b;Lp69/b;Lh9/m;II)V

    const/4 v0, 0x1

    invoke-virtual {v8, v0}, Lh9/bf;->Z(Z)V

    goto :goto_9

    :cond_4e
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_9
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_4f

    new-instance v23, Le40/p;

    move/from16 p13, p14

    move/from16 p14, p15

    move/from16 p15, p16

    invoke-direct/range {v23 .. v39}, Le40/p;-><init>(Ld21/h;Lp69/b;Lp69/g;Lp69/b;Lj6/w;Li90/m;Ljava/lang/String;Lp69/g;Lp69/b;Lp69/b;ZLp69/b;Li9/d;III)V

    move-object/from16 v1, v23

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_4f
    return-void
.end method

.method public static final C(Ld21/h;Lp69/g;Lp69/b;Li90/m;Li84/c;Lp69/b;Lp69/g;Ljava/lang/String;Lp69/g;Lp69/b;Lp69/b;Lh9/m;II)V
    .locals 21

    move-object/from16 v8, p11

    check-cast v8, Lh9/bf;

    const v0, -0x15c10a5e

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    move-object/from16 v4, p0

    move/from16 v5, p12

    invoke-static {v8, v4, v5, v5}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p1

    invoke-static {v8, v1, v5, v0}, Lg51/d;->G7(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p2

    invoke-static {v8, v1, v5, v0}, Lg51/d;->GB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p3

    invoke-static {v8, v1, v5, v0}, Lg51/d;->BT(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v3

    and-int/lit16 v0, v5, 0x6000

    if-nez v0, :cond_2

    const/4 v0, -0x1

    if-eqz p4, :cond_0

    invoke-virtual/range {p4 .. p4}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    :cond_0
    invoke-virtual {v8, v0}, Lh9/bf;->J(I)Z

    move-result v0

    const/16 v1, 0x2000

    if-eqz v0, :cond_1

    const/16 v1, 0x4000

    :cond_1
    or-int/2addr v3, v1

    :cond_2
    move-object/from16 v11, p5

    invoke-static {v8, v11, v5, v3}, Lg51/d;->GM(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v12, p6

    invoke-static {v8, v12, v5, v0}, Lg51/d;->GQ(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v3, p7

    invoke-static {v8, v3, v5, v0}, Lg51/d;->DS(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p8

    invoke-static {v8, v1, v5, v0}, Lg51/d;->GX(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    move-object/from16 v1, p9

    invoke-static {v8, v1, v5, v0}, Lg51/d;->H1(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v10

    move-object/from16 v0, p10

    move/from16 v1, p13

    invoke-static {v8, v0, v1, v1}, Lg51/d;->G5(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v0

    const v1, 0x12492493

    and-int/2addr v1, v10

    const v2, 0x12492492

    if-ne v1, v2, :cond_3

    and-int/lit8 v0, v0, 0x3

    const/4 v1, 0x0

    const/4 v2, 0x2

    if-eq v0, v2, :cond_4

    :cond_3
    const/4 v1, 0x1

    :cond_4
    and-int/lit8 v0, v10, 0x1

    invoke-virtual {v8, v1, v0}, Lh9/bf;->C1(ZI)Z

    move-result v0

    move/from16 p11, p12

    if-eqz v0, :cond_a

    const/4 v0, 0x1

    if-nez p4, :cond_5

    const/4 v0, 0x0

    :cond_5
    invoke-static {v0, v8}, Lk67/bc_;->BD(ZLh9/m;)Z

    move-result v0

    if-nez v0, :cond_6

    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v3

    if-eqz v3, :cond_b

    new-instance v20, Li84/l;

    move/from16 p12, p13

    const/16 p13, 0x0

    invoke-direct/range {v20 .. v34}, Li84/l;-><init>(Ld21/h;Lp69/g;Lp69/b;Li90/m;Li84/c;Lp69/b;Lp69/g;Ljava/lang/String;Lp69/g;Lp69/b;Lp69/b;IIB)V

    :goto_0
    move-object/from16 v0, v20

    iput-object v0, v3, Lh9/ct;->F:Lp69/j;

    return-void

    :cond_6
    sget-object v6, Lcom/anthropic/claude/project/menu/ProjectItemMenuDialogDestination$Dismissed;->INSTANCE:Lcom/anthropic/claude/project/menu/ProjectItemMenuDialogDestination$Dismissed;

    const-class v0, Lcom/anthropic/claude/project/menu/ProjectItemMenuDialogDestination;

    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v0

    invoke-static {v0}, Ll01/b;->L(Lp70/h;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, v4, Ld21/h;->B:Ljava/lang/String;

    invoke-static {v0, v1, v3}, Ld54/ss;->N(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v4

    sget-object v3, Lh9/l;->B:Lh9/bs;

    if-ne v4, v3, :cond_7

    sget-object v4, Li84/n;->CF:Li84/n;

    invoke-virtual {v8, v4}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_7
    check-cast v4, Lp69/b;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v7

    if-ne v7, v3, :cond_8

    new-instance v7, Ld98/bf4;

    const/16 v0, 0x1c

    invoke-direct {v7, v6, v0}, Ld98/bf4;-><init>(Ljava/lang/Object;B)V

    invoke-virtual {v8, v7}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_8
    check-cast v7, Lp69/b;

    const/4 v3, 0x1

    const/4 v5, 0x0

    invoke-static/range {v2 .. v8}, Lk28/b;->BK(Ljava/lang/Object;ZLp69/b;Lp69/b;Ljava/lang/Object;Lp69/b;Lh9/m;)Ll08/j;

    move-result-object v9

    sget-object v0, Lm1/d0;->B:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lm1/cz;

    sget-object v0, Lcom/anthropic/claude/project/menu/b;->B:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lh9/cf;

    if-nez p4, :cond_9

    iget-object v0, v9, Ll08/j;->CG:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll51/b;

    iget-object v0, v0, Ll51/b;->B:Ll39/b;

    iget-object v0, v0, Ll39/b;->B:Ljava/lang/Object;

    invoke-static {v0, v6}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_9

    const v0, 0x74c271e0

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v5}, Lh9/bf;->Z(Z)V

    goto :goto_1

    :cond_9
    const v0, 0x74bdb19c

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x100000

    invoke-static {v10, v1}, Lg51/r;->D(II)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Li79/b4;

    const/4 v6, 0x1

    invoke-direct {v1, v3, v12, v4, v6}, Li79/b4;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/g;

    invoke-static {v3, v0, v8}, Lh9/j;->J(Ljava/lang/Object;Lp69/g;Lh9/m;)V

    invoke-virtual {v8, v5}, Lh9/bf;->Z(Z)V

    :goto_1
    const/16 v0, 0x4000

    invoke-static {v10, v0}, Lg51/r;->D(II)Z

    move-result v0

    invoke-virtual {v8, v9}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    const/high16 v1, 0x20000

    invoke-static {v10, v1}, Lg51/r;->D(II)Z

    move-result v1

    or-int/2addr v0, v1

    new-instance v1, Lf41/k7;

    move-object/from16 v2, p4

    const/16 v3, 0x1b

    invoke-direct {v1, v2, v9, v11, v3}, Lf41/k7;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp69/j;

    invoke-static {v8, v2, v0}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    invoke-virtual {v8, v9}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    new-instance v1, Li75/d;

    const/16 v2, 0xd

    invoke-direct {v1, v9, v2}, Li75/d;-><init>(Ll08/j;B)V

    invoke-static {v8, v0, v1}, Lg51/r;->C(Lh9/m;ZLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Lp69/b;

    new-instance v10, Ld51/cg;

    move-object/from16 v11, p0

    move-object/from16 v13, p10

    move-object/from16 v14, p8

    move-object/from16 v15, p9

    move-object/from16 v16, p3

    move-object/from16 v17, p1

    move-object/from16 v18, p2

    const/16 v19, 0xb

    invoke-direct/range {v10 .. v19}, Ld51/cg;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    const v0, 0x47415108

    invoke-static {v0, v10, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v7

    move-object v4, v9

    const/4 v6, 0x0

    const/16 v9, 0xc00

    const/4 v10, 0x6

    invoke-static/range {v4 .. v10}, Lk26/b4;->F(Ll08/j;Lj6/w;Ll43/b0;Li9/d;Lh9/m;II)V

    goto :goto_2

    :cond_a
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_2
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v3

    if-eqz v3, :cond_b

    new-instance v20, Li84/l;

    move/from16 p12, p13

    const/16 p13, 0x1

    invoke-direct/range {v20 .. v34}, Li84/l;-><init>(Ld21/h;Lp69/g;Lp69/b;Li90/m;Li84/c;Lp69/b;Lp69/g;Ljava/lang/String;Lp69/g;Lp69/b;Lp69/b;IIB)V

    goto/16 :goto_0

    :cond_b
    return-void
.end method

.method public static final D(Li84/k;ZLp69/b;Ljava/util/List;Lh9/m;II)V
    .locals 27

    move-object/from16 v1, p0

    move/from16 v5, p5

    move/from16 v6, p6

    move-object/from16 v0, p4

    check-cast v0, Lh9/bf;

    const v2, 0x482b7c21

    invoke-virtual {v0, v2}, Lh9/bf;->CG(I)Lh9/m;

    invoke-static {v0, v1, v5, v5}, Lg51/d;->F(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v2

    move/from16 v7, p1

    invoke-static {v0, v7, v5, v2}, Lg51/d;->W(Ljava/lang/Object;ZII)I

    move-result v2

    move-object/from16 v3, p2

    invoke-static {v0, v3, v5, v2}, Lg51/d;->GB(Ljava/lang/Object;Ljava/lang/Object;II)I

    move-result v2

    move-object/from16 v4, p3

    invoke-static {v0, v4, v5, v6, v2}, Lg51/d;->HH(Ljava/lang/Object;Ljava/lang/Object;III)I

    move-result v2

    invoke-static {v0, v2}, Lg51/d;->JC(Ljava/lang/Object;I)Z

    move-result v8

    if-eqz v8, :cond_1

    and-int/lit8 v8, v6, 0x8

    if-eqz v8, :cond_0

    sget-object v4, Lp52/b9;->CF:Lp52/b9;

    :cond_0
    new-instance v9, Li75/cl;

    const/4 v8, 0x6

    invoke-direct {v9, v1, v4, v8}, Li75/cl;-><init>(Ljava/lang/Object;Ljava/util/List;B)V

    const/high16 v8, -0x3f000000    # -8.0f

    invoke-static {v8}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v8

    int-to-long v10, v8

    const/4 v8, 0x0

    invoke-static {v8}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v8

    int-to-long v12, v8

    const/16 v8, 0x20

    shl-long/2addr v10, v8

    const-wide v14, 0xffffffffL

    and-long/2addr v12, v14

    or-long v11, v10, v12

    shr-int/lit8 v2, v2, 0x3

    and-int/lit8 v8, v2, 0xe

    or-int/lit16 v8, v8, 0x6000

    and-int/lit8 v2, v2, 0x70

    or-int v24, v8, v2

    const/16 v25, 0x0

    const v26, 0x1ffe8

    const/4 v10, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    move-object/from16 v23, v0

    move-object v8, v3

    invoke-static/range {v7 .. v26}, Lh03/bw;->B(ZLp69/b;Lp69/j;Lh03/b9;JLk3/c1;Ld5/b5;Lk51/fj;Ljava/lang/String;FZZZLj6/w;Lp69/k;Lh9/m;III)V

    goto :goto_0

    :cond_1
    move-object/from16 v23, v0

    invoke-virtual/range {v23 .. v23}, Lh9/bf;->C4()V

    :goto_0
    invoke-virtual/range {v23 .. v23}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v8

    if-eqz v8, :cond_2

    new-instance v0, Li62/cg;

    const/4 v7, 0x2

    move/from16 v2, p1

    move-object/from16 v3, p2

    invoke-direct/range {v0 .. v7}, Li62/cg;-><init>(Ljava/lang/Object;ZLp69/b;Ljava/lang/Object;IIB)V

    iput-object v0, v8, Lh9/ct;->F:Lp69/j;

    :cond_2
    return-void
.end method

.method public static final F(Ld21/h;ZLp69/b;Lp69/b;Lp69/g;Lp69/b;Lj6/w;Li90/m;Ljava/lang/String;Lp69/g;Lp69/b;Lp69/b;ZLjava/util/List;Lp69/b;Li9/d;Lh9/m;III)V
    .locals 27

    move-object/from16 v8, p16

    check-cast v8, Lh9/bf;

    const v0, 0xe7763b5

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    and-int/lit8 v0, p17, 0x6

    move/from16 v3, p17

    if-nez v0, :cond_1

    move-object/from16 v0, p0

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/4 v3, 0x2

    if-eqz v0, :cond_0

    const/4 v3, 0x4

    :cond_0
    or-int v3, v3, p17

    :cond_1
    and-int/lit8 v0, p17, 0x30

    move/from16 v14, p1

    if-nez v0, :cond_3

    invoke-virtual {v8, v14}, Lh9/bf;->M(Z)Z

    move-result v0

    const/16 v1, 0x10

    if-eqz v0, :cond_2

    const/16 v1, 0x20

    :cond_2
    or-int/2addr v3, v1

    :cond_3
    move/from16 v4, p17

    and-int/lit16 v0, v4, 0x180

    move-object/from16 v15, p2

    if-nez v0, :cond_5

    invoke-virtual {v8, v15}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x80

    if-eqz v0, :cond_4

    const/16 v1, 0x100

    :cond_4
    or-int/2addr v3, v1

    :cond_5
    and-int/lit16 v0, v4, 0xc00

    if-nez v0, :cond_7

    move-object/from16 v0, p3

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x400

    if-eqz v0, :cond_6

    const/16 v1, 0x800

    :cond_6
    or-int/2addr v3, v1

    :cond_7
    and-int/lit16 v0, v4, 0x6000

    if-nez v0, :cond_9

    move-object/from16 v0, p4

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x2000

    if-eqz v0, :cond_8

    const/16 v1, 0x4000

    :cond_8
    or-int/2addr v3, v1

    :cond_9
    const/high16 v2, 0x30000

    and-int v0, p17, v2

    if-nez v0, :cond_b

    move-object/from16 v0, p5

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x10000

    if-eqz v0, :cond_a

    const/high16 v1, 0x20000

    :cond_a
    or-int/2addr v3, v1

    :cond_b
    and-int/lit8 v16, p19, 0x40

    const/high16 v0, 0x180000

    if-eqz v16, :cond_c

    or-int/2addr v3, v0

    goto :goto_0

    :cond_c
    and-int/2addr v0, v4

    if-nez v0, :cond_e

    move-object/from16 v0, p6

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x80000

    if-eqz v0, :cond_d

    const/high16 v1, 0x100000

    :cond_d
    or-int/2addr v3, v1

    :cond_e
    :goto_0
    move/from16 v13, p19

    and-int/lit16 v0, v13, 0x80

    move/from16 v17, v0

    const/high16 v0, 0xc00000

    if-eqz v17, :cond_f

    or-int/2addr v3, v0

    goto :goto_1

    :cond_f
    and-int/2addr v0, v4

    if-nez v0, :cond_11

    move-object/from16 v0, p7

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x400000

    if-eqz v0, :cond_10

    const/high16 v1, 0x800000

    :cond_10
    or-int/2addr v3, v1

    :cond_11
    :goto_1
    and-int/lit16 v6, v13, 0x100

    const/high16 v0, 0x6000000

    if-eqz v6, :cond_12

    or-int/2addr v3, v0

    goto :goto_2

    :cond_12
    and-int/2addr v0, v4

    if-nez v0, :cond_14

    move-object/from16 v0, p8

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x2000000

    if-eqz v0, :cond_13

    const/high16 v1, 0x4000000

    :cond_13
    or-int/2addr v3, v1

    :cond_14
    :goto_2
    and-int/lit16 v7, v13, 0x200

    const/high16 v0, 0x30000000

    if-eqz v7, :cond_15

    or-int/2addr v3, v0

    goto :goto_3

    :cond_15
    and-int/2addr v0, v4

    if-nez v0, :cond_17

    move-object/from16 v0, p9

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x10000000

    if-eqz v0, :cond_16

    const/high16 v1, 0x20000000

    :cond_16
    or-int/2addr v3, v1

    :cond_17
    :goto_3
    and-int/lit16 v9, v13, 0x400

    if-eqz v9, :cond_18

    or-int/lit8 v4, p18, 0x6

    goto :goto_4

    :cond_18
    and-int/lit8 v0, p18, 0x6

    move/from16 v4, p18

    if-nez v0, :cond_1a

    move-object/from16 v0, p10

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/4 v4, 0x2

    if-eqz v0, :cond_19

    const/4 v4, 0x4

    :cond_19
    or-int v4, p18, v4

    :cond_1a
    :goto_4
    and-int/lit16 v10, v13, 0x800

    if-eqz v10, :cond_1b

    or-int/lit8 v4, v4, 0x30

    goto :goto_5

    :cond_1b
    and-int/lit8 v0, p18, 0x30

    if-nez v0, :cond_1d

    move-object/from16 v0, p11

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x10

    if-eqz v0, :cond_1c

    const/16 v1, 0x20

    :cond_1c
    or-int/2addr v4, v1

    :cond_1d
    :goto_5
    and-int/lit16 v11, v13, 0x1000

    move/from16 v5, p18

    if-eqz v11, :cond_1e

    or-int/lit16 v4, v4, 0x180

    goto :goto_6

    :cond_1e
    and-int/lit16 v0, v5, 0x180

    if-nez v0, :cond_20

    move/from16 v0, p12

    invoke-virtual {v8, v0}, Lh9/bf;->M(Z)Z

    move-result v0

    const/16 v1, 0x80

    if-eqz v0, :cond_1f

    const/16 v1, 0x100

    :cond_1f
    or-int/2addr v4, v1

    :cond_20
    :goto_6
    and-int/lit16 v12, v13, 0x2000

    if-eqz v12, :cond_21

    or-int/lit16 v4, v4, 0xc00

    goto :goto_8

    :cond_21
    and-int/lit16 v0, v5, 0xc00

    if-nez v0, :cond_24

    and-int/lit16 v0, v5, 0x1000

    move-object/from16 v1, p13

    if-nez v0, :cond_22

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_7

    :cond_22
    invoke-virtual {v8, v1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    :goto_7
    const/16 v1, 0x400

    if-eqz v0, :cond_23

    const/16 v1, 0x800

    :cond_23
    or-int/2addr v4, v1

    :cond_24
    :goto_8
    and-int/lit16 v13, v13, 0x4000

    if-eqz v13, :cond_25

    or-int/lit16 v4, v4, 0x6000

    goto :goto_9

    :cond_25
    and-int/lit16 v0, v5, 0x6000

    if-nez v0, :cond_27

    move-object/from16 v0, p14

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x2000

    if-eqz v0, :cond_26

    const/16 v1, 0x4000

    :cond_26
    or-int/2addr v4, v1

    :cond_27
    :goto_9
    and-int v0, p18, v2

    move-object/from16 v2, p15

    if-nez v0, :cond_29

    invoke-virtual {v8, v2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x10000

    if-eqz v0, :cond_28

    const/high16 v1, 0x20000

    :cond_28
    or-int/2addr v4, v1

    :cond_29
    const v0, 0x12492493

    and-int/2addr v0, v3

    const v1, 0x12492492

    if-ne v0, v1, :cond_2a

    const v0, 0x12493

    and-int/2addr v0, v4

    const/4 v1, 0x0

    const v5, 0x12492

    if-eq v0, v5, :cond_2b

    :cond_2a
    const/4 v1, 0x1

    :cond_2b
    and-int/lit8 v0, v3, 0x1

    invoke-virtual {v8, v1, v0}, Lh9/bf;->C1(ZI)Z

    move-result v0

    if-eqz v0, :cond_39

    if-eqz v16, :cond_2c

    sget-object p6, Lj6/s;->CF:Lj6/s;

    :cond_2c
    if-eqz v17, :cond_2d

    const/16 p7, 0x0

    :cond_2d
    if-eqz v6, :cond_2e

    const-string p8, ""

    :cond_2e
    sget-object v5, Lh9/l;->B:Lh9/bs;

    if-eqz v7, :cond_30

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object p9

    move-object/from16 v0, p9

    if-ne v0, v5, :cond_2f

    new-instance p9, Li81/c;

    move-object/from16 v0, p9

    const/16 v1, 0xc

    invoke-direct {v0, v1}, Li81/c;-><init>(B)V

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_2f
    check-cast p9, Lp69/g;

    :cond_30
    if-eqz v9, :cond_32

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object p10

    move-object/from16 v0, p10

    if-ne v0, v5, :cond_31

    new-instance p10, Li82/dn;

    move-object/from16 v0, p10

    const/4 v1, 0x5

    invoke-direct {v0, v1}, Li82/dn;-><init>(B)V

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_31
    check-cast p10, Lp69/b;

    :cond_32
    if-eqz v10, :cond_34

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object p11

    move-object/from16 v0, p11

    if-ne v0, v5, :cond_33

    new-instance p11, Li82/dn;

    move-object/from16 v0, p11

    const/4 v1, 0x6

    invoke-direct {v0, v1}, Li82/dn;-><init>(B)V

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_33
    check-cast p11, Lp69/b;

    :cond_34
    if-eqz v11, :cond_35

    const/16 p12, 0x1

    :cond_35
    if-eqz v12, :cond_36

    sget-object p13, Lp52/b9;->CF:Lp52/b9;

    :cond_36
    if-eqz v13, :cond_38

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object p14

    move-object/from16 v0, p14

    if-ne v0, v5, :cond_37

    new-instance p14, Li82/dn;

    move-object/from16 v0, p14

    const/4 v1, 0x7

    invoke-direct {v0, v1}, Li82/dn;-><init>(B)V

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_37
    check-cast p14, Lp69/b;

    :cond_38
    new-instance v0, Le02/j;

    move-object/from16 v1, p13

    invoke-direct {v0, v2, v1, v14, v15}, Le02/j;-><init>(Li9/d;Ljava/util/List;ZLp69/b;)V

    const v1, -0x1ac31845

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v21

    and-int/lit8 v0, v3, 0xe

    shr-int/lit8 v3, v3, 0x6

    and-int/lit8 v1, v3, 0x70

    or-int/2addr v0, v1

    and-int/lit16 v1, v3, 0x380

    or-int/2addr v0, v1

    and-int/lit16 v1, v3, 0x1c00

    or-int/2addr v0, v1

    const v1, 0xe000

    and-int/2addr v1, v3

    or-int/2addr v0, v1

    const/high16 v1, 0x70000

    and-int/2addr v1, v3

    or-int/2addr v0, v1

    const/high16 v1, 0x380000

    and-int/2addr v1, v3

    or-int/2addr v0, v1

    const/high16 v1, 0x1c00000

    and-int/2addr v3, v1

    or-int/2addr v0, v3

    shl-int/lit8 v1, v4, 0x18

    const/high16 v2, 0xe000000

    and-int/2addr v2, v1

    or-int/2addr v0, v2

    const/high16 v2, 0x70000000

    and-int/2addr v1, v2

    or-int v23, v0, v1

    shr-int/lit8 v0, v4, 0x6

    and-int/lit8 v0, v0, 0xe

    or-int/lit16 v0, v0, 0x180

    shr-int/lit8 v1, v4, 0x9

    and-int/lit8 v24, v1, 0x70

    or-int v24, v0, v24

    move-object/from16 v9, p0

    move-object/from16 v10, p3

    move-object/from16 v11, p4

    move-object/from16 v12, p5

    move-object/from16 v13, p6

    move-object/from16 v14, p7

    move-object/from16 v15, p8

    move-object/from16 v16, p9

    move-object/from16 v17, p10

    move-object/from16 v18, p11

    move/from16 v19, p12

    move-object/from16 v20, p14

    move-object/from16 v22, v8

    const/16 v25, 0x0

    invoke-static/range {v9 .. v25}, Lcom/anthropic/claude/project/menu/b;->B(Ld21/h;Lp69/b;Lp69/g;Lp69/b;Lj6/w;Li90/m;Ljava/lang/String;Lp69/g;Lp69/b;Lp69/b;ZLp69/b;Li9/d;Lh9/m;III)V

    goto :goto_a

    :cond_39
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_a
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_3a

    new-instance v26, Lh07/b;

    move/from16 p16, p17

    move/from16 p17, p18

    move/from16 p18, p19

    invoke-direct/range {v26 .. v45}, Lh07/b;-><init>(Ld21/h;ZLp69/b;Lp69/b;Lp69/g;Lp69/b;Lj6/w;Li90/m;Ljava/lang/String;Lp69/g;Lp69/b;Lp69/b;ZLjava/util/List;Lp69/b;Li9/d;III)V

    move-object/from16 v1, v26

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_3a
    return-void
.end method
