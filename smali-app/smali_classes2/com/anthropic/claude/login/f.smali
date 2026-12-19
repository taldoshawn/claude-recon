.class public abstract Lcom/anthropic/claude/login/f;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final B:Lh9/b7;

.field public static final C:Ljava/util/ArrayList;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Ld37/db;

    const/16 v1, 0x1a

    invoke-direct {v0, v1}, Ld37/db;-><init>(B)V

    new-instance v1, Lh9/b7;

    const/4 v2, 0x1

    invoke-direct {v1, v0, v2}, Lh9/b7;-><init>(Lp69/b;B)V

    sput-object v1, Lcom/anthropic/claude/login/f;->B:Lh9/b7;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    sput-object v0, Lcom/anthropic/claude/login/f;->C:Ljava/util/ArrayList;

    return-void
.end method

.method public static final B(Lp92/p;Lp69/g;Lh9/m;I)V
    .locals 7

    check-cast p2, Lh9/bf;

    const v0, 0x9846b7e

    invoke-virtual {p2, v0}, Lh9/bf;->CG(I)Lh9/m;

    and-int/lit8 v0, p3, 0x6

    move v3, p3

    if-nez v0, :cond_2

    and-int/lit8 v0, p3, 0x8

    if-nez v0, :cond_0

    invoke-virtual {p2, p0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_0

    :cond_0
    invoke-virtual {p2, p0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    :goto_0
    const/4 v3, 0x2

    if-eqz v0, :cond_1

    const/4 v3, 0x4

    :cond_1
    or-int/2addr v3, p3

    :cond_2
    and-int/lit8 v0, p3, 0x30

    if-nez v0, :cond_4

    invoke-virtual {p2, p1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x10

    if-eqz v0, :cond_3

    const/16 v1, 0x20

    :cond_3
    or-int/2addr v3, v1

    :cond_4
    and-int/lit8 v0, v3, 0x13

    const/4 v1, 0x0

    const/16 v2, 0x12

    if-eq v0, v2, :cond_5

    const/4 v1, 0x1

    :cond_5
    and-int/lit8 v0, v3, 0x1

    invoke-virtual {p2, v1, v0}, Lh9/bf;->C1(ZI)Z

    move-result v0

    if-eqz v0, :cond_f

    sget-object v0, Lcom/anthropic/claude/login/f;->B:Lh9/b7;

    invoke-virtual {p2, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    sget-object v5, Lh9/l;->B:Lh9/bs;

    const/16 v4, 0x20

    const/4 v6, 0x0

    if-eqz v0, :cond_b

    const v0, -0x77250d93

    invoke-virtual {p2, v0}, Lh9/bf;->CD(I)V

    and-int/lit8 v0, v3, 0xe

    const/4 v1, 0x4

    if-eq v0, v1, :cond_6

    and-int/lit8 v0, v3, 0x8

    const/4 v1, 0x0

    if-eqz v0, :cond_7

    invoke-virtual {p2, p0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_7

    :cond_6
    const/4 v1, 0x1

    :cond_7
    and-int/lit8 v0, v3, 0x70

    const/4 v2, 0x0

    if-ne v0, v4, :cond_8

    const/4 v2, 0x1

    :cond_8
    or-int/2addr v1, v2

    invoke-virtual {p2}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v1, :cond_9

    if-ne v3, v5, :cond_a

    :cond_9
    new-instance v3, Ld38/gd;

    const/16 v0, 0x9

    invoke-direct {v3, p0, p1, v6, v0}, Ld38/gd;-><init>(Ljava/lang/Object;Lp69/g;Lp58/f;B)V

    invoke-virtual {p2, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_a
    check-cast v3, Lp69/g;

    invoke-static {v3, p2, v6}, Ll01/m;->G(Lp69/g;Lh9/m;I)V

    invoke-virtual {p2, v6}, Lh9/bf;->Z(Z)V

    goto :goto_1

    :cond_b
    const v0, -0x7723a951

    invoke-virtual {p2, v0}, Lh9/bf;->CD(I)V

    and-int/lit8 v0, v3, 0x70

    const/4 v1, 0x0

    if-ne v0, v4, :cond_c

    const/4 v1, 0x1

    :cond_c
    invoke-virtual {p2}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v4

    if-nez v1, :cond_d

    if-ne v4, v5, :cond_e

    :cond_d
    new-instance v4, Le86/cp;

    const/4 v0, 0x3

    invoke-direct {v4, p1, v0}, Le86/cp;-><init>(Lp69/g;B)V

    invoke-virtual {p2, v4}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_e
    check-cast v4, Lp69/j;

    and-int/lit8 v0, v3, 0xe

    invoke-static {p0, v4, p2, v0}, Li3/b;->K(Lp92/p;Lp69/j;Lh9/m;I)V

    invoke-virtual {p2, v6}, Lh9/bf;->Z(Z)V

    goto :goto_1

    :cond_f
    invoke-virtual {p2}, Lh9/bf;->C4()V

    :goto_1
    invoke-virtual {p2}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_10

    new-instance v1, Le32/g0;

    const/16 v2, 0x14

    invoke-direct {v1, p0, p1, p3, v2}, Le32/g0;-><init>(Ljava/lang/Object;Ljava/lang/Object;IB)V

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_10
    return-void
.end method

.method public static final C(Lh75/kb;Lp69/g;Lh75/fj;Lp69/j;Lp69/b;Lj6/w;Lh75/lp;Lh75/l4;Lp69/b;Lp69/b;Lp69/b;Lp69/b;ZLp69/b;Ljava/lang/String;Lp69/b;Lh9/m;III)V
    .locals 32

    move-object/from16 v8, p16

    check-cast v8, Lh9/bf;

    const v0, 0x4dbdab18    # 3.97763328E8f

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    and-int/lit8 v0, p17, 0x6

    move/from16 v3, p17

    if-nez v0, :cond_1

    invoke-virtual/range {p0 .. p0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    invoke-virtual {v8, v0}, Lh9/bf;->J(I)Z

    move-result v0

    const/4 v3, 0x2

    if-eqz v0, :cond_0

    const/4 v3, 0x4

    :cond_0
    or-int v3, v3, p17

    :cond_1
    and-int/lit8 v0, p17, 0x30

    if-nez v0, :cond_3

    move-object/from16 v0, p1

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x10

    if-eqz v0, :cond_2

    const/16 v1, 0x20

    :cond_2
    or-int/2addr v3, v1

    :cond_3
    move/from16 v4, p17

    and-int/lit16 v0, v4, 0x180

    if-nez v0, :cond_5

    move-object/from16 v0, p2

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x80

    if-eqz v0, :cond_4

    const/16 v1, 0x100

    :cond_4
    or-int/2addr v3, v1

    :cond_5
    and-int/lit8 v16, p19, 0x8

    if-eqz v16, :cond_6

    or-int/lit16 v3, v3, 0xc00

    goto :goto_0

    :cond_6
    and-int/lit16 v0, v4, 0xc00

    if-nez v0, :cond_8

    move-object/from16 v0, p3

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x400

    if-eqz v0, :cond_7

    const/16 v1, 0x800

    :cond_7
    or-int/2addr v3, v1

    :cond_8
    :goto_0
    and-int/lit8 v17, p19, 0x10

    if-eqz v17, :cond_9

    or-int/lit16 v3, v3, 0x6000

    goto :goto_1

    :cond_9
    and-int/lit16 v0, v4, 0x6000

    if-nez v0, :cond_b

    move-object/from16 v0, p4

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x2000

    if-eqz v0, :cond_a

    const/16 v1, 0x4000

    :cond_a
    or-int/2addr v3, v1

    :cond_b
    :goto_1
    const/high16 v9, 0x30000

    or-int v4, v3, v9

    const/high16 v0, 0x180000

    and-int v0, p17, v0

    if-nez v0, :cond_e

    const/4 v0, -0x1

    if-eqz p6, :cond_c

    invoke-virtual/range {p6 .. p6}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    :cond_c
    invoke-virtual {v8, v0}, Lh9/bf;->J(I)Z

    move-result v0

    const/high16 v1, 0x80000

    if-eqz v0, :cond_d

    const/high16 v1, 0x100000

    :cond_d
    or-int/2addr v4, v1

    :cond_e
    move/from16 v12, p19

    and-int/lit16 v5, v12, 0x80

    const/high16 v0, 0xc00000

    if-eqz v5, :cond_10

    :cond_f
    :goto_2
    or-int/2addr v4, v0

    goto :goto_4

    :cond_10
    and-int v0, p17, v0

    if-nez v0, :cond_12

    const/high16 v0, 0x1000000

    and-int v0, p17, v0

    move-object/from16 v1, p7

    if-nez v0, :cond_11

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    goto :goto_3

    :cond_11
    invoke-virtual {v8, v1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    :goto_3
    const/high16 v0, 0x400000

    if-eqz v1, :cond_f

    const/high16 v0, 0x800000

    goto :goto_2

    :cond_12
    :goto_4
    and-int/lit16 v6, v12, 0x100

    const/high16 v0, 0x6000000

    if-eqz v6, :cond_13

    or-int/2addr v4, v0

    goto :goto_5

    :cond_13
    and-int v0, p17, v0

    if-nez v0, :cond_15

    move-object/from16 v0, p8

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x2000000

    if-eqz v0, :cond_14

    const/high16 v1, 0x4000000

    :cond_14
    or-int/2addr v4, v1

    :cond_15
    :goto_5
    const/high16 v0, 0x30000000

    and-int v0, p17, v0

    if-nez v0, :cond_16

    const/high16 v0, 0x10000000

    or-int/2addr v4, v0

    :cond_16
    and-int/lit16 v7, v12, 0x400

    if-eqz v7, :cond_17

    or-int/lit8 v3, p18, 0x6

    goto :goto_6

    :cond_17
    and-int/lit8 v0, p18, 0x6

    move/from16 v3, p18

    if-nez v0, :cond_19

    move-object/from16 v0, p10

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/4 v3, 0x2

    if-eqz v0, :cond_18

    const/4 v3, 0x4

    :cond_18
    or-int v3, p18, v3

    :cond_19
    :goto_6
    and-int/lit16 v10, v12, 0x800

    if-eqz v10, :cond_1a

    or-int/lit8 v3, v3, 0x30

    goto :goto_7

    :cond_1a
    and-int/lit8 v0, p18, 0x30

    if-nez v0, :cond_1c

    move-object/from16 v0, p11

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x10

    if-eqz v0, :cond_1b

    const/16 v1, 0x20

    :cond_1b
    or-int/2addr v3, v1

    :cond_1c
    :goto_7
    move/from16 v13, p18

    and-int/lit16 v0, v13, 0x180

    if-nez v0, :cond_1e

    move/from16 v0, p12

    invoke-virtual {v8, v0}, Lh9/bf;->M(Z)Z

    move-result v0

    const/16 v1, 0x80

    if-eqz v0, :cond_1d

    const/16 v1, 0x100

    :cond_1d
    or-int/2addr v3, v1

    :cond_1e
    and-int/lit16 v11, v12, 0x2000

    if-eqz v11, :cond_1f

    or-int/lit16 v3, v3, 0xc00

    goto :goto_8

    :cond_1f
    and-int/lit16 v0, v13, 0xc00

    if-nez v0, :cond_21

    move-object/from16 v0, p13

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x400

    if-eqz v0, :cond_20

    const/16 v1, 0x800

    :cond_20
    or-int/2addr v3, v1

    :cond_21
    :goto_8
    and-int/lit16 v12, v12, 0x4000

    if-eqz v12, :cond_22

    or-int/lit16 v3, v3, 0x6000

    goto :goto_9

    :cond_22
    and-int/lit16 v0, v13, 0x6000

    if-nez v0, :cond_25

    const/4 v0, 0x0

    if-eqz p14, :cond_23

    new-instance v0, Lk32/cl;

    move-object/from16 v1, p14

    invoke-direct {v0, v1}, Lk32/cl;-><init>(Ljava/lang/String;)V

    :cond_23
    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x2000

    if-eqz v0, :cond_24

    const/16 v1, 0x4000

    :cond_24
    or-int/2addr v3, v1

    :cond_25
    :goto_9
    const v13, 0x8000

    and-int v13, v13, p19

    if-eqz v13, :cond_26

    or-int/2addr v3, v9

    goto :goto_a

    :cond_26
    and-int v0, p18, v9

    if-nez v0, :cond_28

    move-object/from16 v0, p15

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x10000

    if-eqz v0, :cond_27

    const/high16 v1, 0x20000

    :cond_27
    or-int/2addr v3, v1

    :cond_28
    :goto_a
    const v0, 0x12492493

    and-int/2addr v0, v4

    const v1, 0x12492492

    if-ne v0, v1, :cond_29

    const v0, 0x12493

    and-int/2addr v3, v0

    const/4 v0, 0x0

    const v1, 0x12492

    if-eq v3, v1, :cond_2a

    :cond_29
    const/4 v0, 0x1

    :cond_2a
    and-int/lit8 v1, v4, 0x1

    invoke-virtual {v8, v0, v1}, Lh9/bf;->C1(ZI)Z

    move-result v0

    if-eqz v0, :cond_47

    invoke-virtual {v8}, Lh9/bf;->C6()V

    and-int/lit8 v0, p17, 0x1

    sget-object v9, Lh9/l;->B:Lh9/bs;

    if-eqz v0, :cond_2b

    invoke-virtual {v8}, Lh9/bf;->BC()Z

    move-result v0

    if-nez v0, :cond_2b

    invoke-virtual {v8}, Lh9/bf;->C4()V

    goto :goto_b

    :cond_2b
    if-eqz v16, :cond_2c

    const/16 p3, 0x0

    :cond_2c
    if-eqz v17, :cond_2d

    const/16 p4, 0x0

    :cond_2d
    if-eqz v5, :cond_2e

    const/16 p7, 0x0

    :cond_2e
    if-eqz v6, :cond_2f

    const/16 p8, 0x0

    :cond_2f
    if-eqz v7, :cond_30

    const/16 p10, 0x0

    :cond_30
    if-eqz v10, :cond_31

    const/16 p11, 0x0

    :cond_31
    const/16 v0, 0x1a

    if-eqz v11, :cond_33

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object p13

    move-object/from16 v1, p13

    if-ne v1, v9, :cond_32

    new-instance p13, Ld37/db;

    move-object/from16 v1, p13

    invoke-direct {v1, v0}, Ld37/db;-><init>(B)V

    invoke-virtual {v8, v1}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_32
    check-cast p13, Lp69/b;

    :cond_33
    if-eqz v12, :cond_34

    const/16 p14, 0x0

    :cond_34
    sget-object p5, Lj6/s;->CF:Lj6/s;

    move-object/from16 p9, p8

    if-eqz v13, :cond_36

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object p15

    move-object/from16 v1, p15

    if-ne v1, v9, :cond_35

    new-instance p15, Ld37/db;

    move-object/from16 v1, p15

    invoke-direct {v1, v0}, Ld37/db;-><init>(B)V

    invoke-virtual {v8, v1}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_35
    check-cast p15, Lp69/b;

    :cond_36
    :goto_b
    invoke-virtual {v8}, Lh9/bf;->B0()V

    const-class v0, Lc67/bw;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v30

    check-cast v30, Lc67/bw;

    const-class v0, Lh75/hc;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lh75/hc;

    const-class v0, Lg62/c;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg62/c;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    const/4 v12, 0x0

    const/4 v14, 0x1

    if-ne v3, v9, :cond_3f

    if-nez p8, :cond_3e

    invoke-interface {v0}, Lg62/c;->D()J

    move-result-wide v6

    iget-object v0, v5, Lh75/hc;->B:Li58/q;

    iget-object v4, v0, Li58/q;->B:Landroid/content/SharedPreferences;

    iget-object v0, v5, Lh75/hc;->C:Lg56/g;

    check-cast v0, Lg56/b9;

    invoke-virtual {v0}, Lg56/b9;->BJ()Lg56/x;

    move-result-object v3

    if-eqz v3, :cond_3e

    invoke-virtual {v3}, Lg56/x;->B39()J

    move-result-wide v0

    const-string v2, "app_magic_link_step_sent_at"

    const-wide/16 v10, -0x1

    invoke-interface {v4, v2, v10, v11}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    move-result-wide v15

    cmp-long v0, v0, v15

    if-eqz v0, :cond_37

    const/4 v3, 0x0

    :cond_37
    if-eqz v3, :cond_3e

    invoke-virtual {v3}, Lg56/x;->B39()J

    move-result-wide v0

    const-string v2, "app_magic_link_step_ended_at"

    invoke-interface {v4, v2, v10, v11}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    move-result-wide v10

    cmp-long v0, v0, v10

    if-eqz v0, :cond_3e

    const-string v0, "app_magic_link_step_link_expires_in_seconds"

    invoke-interface {v4, v0, v12}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v20

    if-gtz v0, :cond_38

    const/16 v20, 0x0

    :cond_38
    invoke-virtual {v3}, Lg56/x;->B38()Ljava/lang/String;

    move-result-object v16

    const-string v0, "app_magic_link_step_code_length"

    invoke-interface {v4, v0, v12}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v17

    if-gtz v0, :cond_39

    const/16 v17, 0x0

    :cond_39
    sget-object v0, Ld06/j;->CH:Lp61/c;

    invoke-virtual {v0}, Lp52/h;->iterator()Ljava/util/Iterator;

    move-result-object v19

    :cond_3a
    invoke-interface/range {v19 .. v19}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    const/16 v18, 0x0

    if-eqz v0, :cond_3b

    invoke-interface/range {v19 .. v19}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v18

    move-object/from16 v0, v18

    check-cast v0, Ld06/j;

    invoke-virtual {v0}, Ld06/j;->B()Ljava/lang/String;

    move-result-object v0

    const-string v1, "app_magic_link_step_code_charset"

    invoke-interface {v4, v1, v12}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3a

    :cond_3b
    check-cast v18, Ld06/j;

    const-string v0, "app_magic_link_step_masks_email"

    invoke-interface {v4, v0, v14}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v19

    new-instance v10, Lh75/gv;

    move-object v15, v10

    invoke-direct/range {v15 .. v20}, Lh75/gv;-><init>(Ljava/lang/String;Ljava/lang/Integer;Ld06/j;ZLjava/lang/Integer;)V

    if-eqz v20, :cond_3d

    invoke-virtual {v3}, Lg56/x;->B39()J

    move-result-wide v0

    sub-long/2addr v6, v0

    invoke-virtual/range {v20 .. v20}, Ljava/lang/Integer;->intValue()I

    move-result v0

    int-to-long v0, v0

    const-wide/16 v2, 0x3e8

    mul-long/2addr v0, v2

    cmp-long v0, v6, v0

    if-ltz v0, :cond_3d

    new-instance v3, Lh75/jn;

    iget-object v0, v10, Lh75/gv;->B:Ljava/lang/String;

    iget-boolean v1, v10, Lh75/gv;->F:Z

    if-eqz v1, :cond_3c

    const/4 v0, 0x0

    :cond_3c
    invoke-direct {v3, v0}, Lh75/jn;-><init>(Ljava/lang/String;)V

    goto :goto_c

    :cond_3d
    new-instance v3, Lh75/jp;

    invoke-direct {v3, v10}, Lh75/jp;-><init>(Lh75/gv;)V

    goto :goto_c

    :cond_3e
    const/4 v3, 0x0

    :goto_c
    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_3f
    check-cast v3, Lh75/jq;

    if-nez v3, :cond_40

    new-instance v3, Lp51/k;

    invoke-direct {v3, v12, v12}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_d

    :cond_40
    instance-of v0, v3, Lh75/jp;

    if-eqz v0, :cond_41

    check-cast v3, Lh75/jp;

    invoke-virtual {v3}, Lh75/jp;->B()Lh75/gv;

    move-result-object v0

    new-instance v3, Lp51/k;

    invoke-direct {v3, v0, v12}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_d

    :cond_41
    check-cast v3, Lh75/jn;

    invoke-virtual {v3}, Lh75/jn;->B()Ljava/lang/String;

    move-result-object v0

    new-instance v3, Lp51/k;

    invoke-direct {v3, v12, v0}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    :goto_d
    iget-object v13, v3, Lp51/k;->CF:Ljava/lang/Object;

    check-cast v13, Lh75/gv;

    iget-object v0, v3, Lp51/k;->CG:Ljava/lang/Object;

    move-object/from16 v23, v0

    check-cast v23, Ljava/lang/String;

    const-class v0, Li10/d;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Li10/d;

    invoke-virtual {v8, v4}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_42

    if-ne v3, v9, :cond_43

    :cond_42
    new-instance v3, Le38/f1;

    const/16 v0, 0x12

    invoke-direct {v3, v4, v12, v0}, Le38/f1;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_43
    check-cast v3, Lp69/j;

    invoke-static {v8, v4, v3}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v17

    move-object/from16 v0, v17

    if-ne v0, v9, :cond_46

    if-nez p8, :cond_44

    sget-object v0, Lh75/bm;->B:Lc48/m;

    iget-boolean v1, v0, Lc48/m;->CF:Z

    iput-boolean v12, v0, Lc48/m;->CF:Z

    if-eqz v1, :cond_44

    const/4 v0, 0x1

    if-eqz v13, :cond_45

    :cond_44
    const/4 v0, 0x0

    :cond_45
    invoke-static {v0, v8}, Ld37/b5;->G(ZLh9/bf;)Lh9/cj;

    move-result-object v17

    :cond_46
    check-cast v17, Lh9/c6;

    invoke-static {v12, v8, v12, v14}, Lf89/p;->J(Lj4/p;Lh9/m;II)V

    new-instance v9, Ld98/tk;

    move-object/from16 v10, p6

    move-object/from16 v11, p2

    move-object/from16 v12, p15

    move-object/from16 v14, p8

    move-object v15, v5

    move-object/from16 v16, p7

    move/from16 v18, p12

    move-object/from16 v19, p5

    move-object/from16 v20, p9

    move-object/from16 v21, p4

    move-object/from16 v22, p14

    move-object/from16 v24, p3

    move-object/from16 v25, p10

    move-object/from16 v26, p0

    move-object/from16 v27, p13

    move-object/from16 v28, p1

    move-object/from16 v29, p11

    invoke-direct/range {v9 .. v30}, Ld98/tk;-><init>(Lh75/lp;Lh75/fj;Lp69/b;Lh75/gv;Lp69/b;Lh75/hc;Lh75/l4;Lh9/c6;ZLj6/w;Lp69/b;Lp69/b;Ljava/lang/String;Ljava/lang/String;Lp69/j;Lp69/b;Lh75/kb;Lp69/b;Lp69/g;Lp69/b;Lc67/bw;)V

    const v0, 0x5d4a5d7a

    invoke-static {v0, v9, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v7

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/16 v9, 0x180

    const/4 v10, 0x3

    invoke-static/range {v5 .. v10}, Lj93/d8;->B(ZLj93/b9;Lp69/j;Lh9/m;II)V

    goto :goto_e

    :cond_47
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_e
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_48

    new-instance v31, Lh75/d9;

    move/from16 p16, p17

    move/from16 p17, p18

    move/from16 p18, p19

    invoke-direct/range {v31 .. v50}, Lh75/d9;-><init>(Lh75/kb;Lp69/g;Lh75/fj;Lp69/j;Lp69/b;Lj6/w;Lh75/lp;Lh75/l4;Lp69/b;Lp69/b;Lp69/b;Lp69/b;ZLp69/b;Ljava/lang/String;Lp69/b;III)V

    move-object/from16 v1, v31

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_48
    return-void
.end method

.method public static final D(Lcom/anthropic/claude/login/g;Lh75/kb;Lh75/gb;Le4/cz;FFLj6/w;Lh0/jh;Lp69/b;Lp69/g;Lj6/w;Lk2/f;Lp69/b;Lp69/b;Lp69/b;Lp69/j;Lp69/g;Lc67/bw;Lc68/b1;Lh75/fx;Lh9/m;IIII)V
    .locals 60

    move-object/from16 v8, p20

    move-object/from16 v14, p17

    move-object/from16 v11, p0

    iget-object v0, v11, Lcom/anthropic/claude/login/g;->C:Ll08/j;

    move-object/from16 v55, v0

    iget-object v0, v11, Lcom/anthropic/claude/login/g;->B:Ll08/j;

    move-object/from16 v46, v0

    check-cast v8, Lh9/bf;

    const v0, 0x42597554

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    and-int/lit8 v0, p21, 0x6

    move/from16 v4, p21

    if-nez v0, :cond_1

    invoke-virtual {v8, v11}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/4 v4, 0x2

    if-eqz v0, :cond_0

    const/4 v4, 0x4

    :cond_0
    or-int v4, v4, p21

    :cond_1
    and-int/lit8 v0, p21, 0x30

    if-nez v0, :cond_3

    invoke-virtual/range {p1 .. p1}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    invoke-virtual {v8, v0}, Lh9/bf;->J(I)Z

    move-result v0

    const/16 v1, 0x10

    if-eqz v0, :cond_2

    const/16 v1, 0x20

    :cond_2
    or-int/2addr v4, v1

    :cond_3
    move/from16 v3, p21

    and-int/lit16 v0, v3, 0x180

    move-object/from16 v12, p2

    if-nez v0, :cond_5

    invoke-virtual {v8, v12}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x80

    if-eqz v0, :cond_4

    const/16 v1, 0x100

    :cond_4
    or-int/2addr v4, v1

    :cond_5
    and-int/lit16 v0, v3, 0xc00

    if-nez v0, :cond_7

    move-object/from16 v0, p3

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x400

    if-eqz v0, :cond_6

    const/16 v1, 0x800

    :cond_6
    or-int/2addr v4, v1

    :cond_7
    and-int/lit16 v0, v3, 0x6000

    if-nez v0, :cond_9

    move/from16 v0, p4

    invoke-virtual {v8, v0}, Lh9/bf;->H(F)Z

    move-result v0

    const/16 v1, 0x2000

    if-eqz v0, :cond_8

    const/16 v1, 0x4000

    :cond_8
    or-int/2addr v4, v1

    :cond_9
    const/high16 v13, 0x30000

    and-int v0, p21, v13

    if-nez v0, :cond_b

    move/from16 v0, p5

    invoke-virtual {v8, v0}, Lh9/bf;->H(F)Z

    move-result v0

    const/high16 v1, 0x10000

    if-eqz v0, :cond_a

    const/high16 v1, 0x20000

    :cond_a
    or-int/2addr v4, v1

    :cond_b
    const/high16 v15, 0x180000

    and-int v0, p21, v15

    if-nez v0, :cond_d

    move-object/from16 v0, p6

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x80000

    if-eqz v0, :cond_c

    const/high16 v1, 0x100000

    :cond_c
    or-int/2addr v4, v1

    :cond_d
    const/high16 v17, 0xc00000

    and-int v0, p21, v17

    if-nez v0, :cond_f

    move-object/from16 v0, p7

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x400000

    if-eqz v0, :cond_e

    const/high16 v1, 0x800000

    :cond_e
    or-int/2addr v4, v1

    :cond_f
    const/high16 v57, 0x6000000

    and-int v0, p21, v57

    if-nez v0, :cond_11

    move-object/from16 v0, p8

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x2000000

    if-eqz v0, :cond_10

    const/high16 v1, 0x4000000

    :cond_10
    or-int/2addr v4, v1

    :cond_11
    const/high16 v9, 0x30000000

    and-int v0, p21, v9

    if-nez v0, :cond_13

    move-object/from16 v0, p9

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x10000000

    if-eqz v0, :cond_12

    const/high16 v1, 0x20000000

    :cond_12
    or-int/2addr v4, v1

    :cond_13
    move/from16 v10, p24

    and-int/lit16 v5, v10, 0x400

    if-eqz v5, :cond_14

    or-int/lit8 v3, p22, 0x6

    goto :goto_0

    :cond_14
    and-int/lit8 v0, p22, 0x6

    move/from16 v3, p22

    if-nez v0, :cond_16

    move-object/from16 v0, p10

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/4 v3, 0x2

    if-eqz v0, :cond_15

    const/4 v3, 0x4

    :cond_15
    or-int v3, p22, v3

    :cond_16
    :goto_0
    and-int/lit16 v0, v10, 0x800

    const/4 v6, 0x0

    if-eqz v0, :cond_17

    or-int/lit8 v3, v3, 0x30

    goto :goto_1

    :cond_17
    and-int/lit8 v0, p22, 0x30

    if-nez v0, :cond_19

    invoke-virtual {v8, v6}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x10

    if-eqz v0, :cond_18

    const/16 v1, 0x20

    :cond_18
    or-int/2addr v3, v1

    :cond_19
    :goto_1
    and-int/lit16 v0, v10, 0x1000

    move/from16 v2, p22

    move/from16 v18, v0

    if-eqz v0, :cond_1a

    or-int/lit16 v3, v3, 0x180

    goto :goto_2

    :cond_1a
    and-int/lit16 v0, v2, 0x180

    if-nez v0, :cond_1c

    move-object/from16 v0, p11

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x80

    if-eqz v0, :cond_1b

    const/16 v1, 0x100

    :cond_1b
    or-int/2addr v3, v1

    :cond_1c
    :goto_2
    and-int/lit16 v7, v10, 0x2000

    if-eqz v7, :cond_1d

    or-int/lit16 v3, v3, 0xc00

    goto :goto_3

    :cond_1d
    and-int/lit16 v0, v2, 0xc00

    if-nez v0, :cond_1f

    move-object/from16 v0, p12

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x400

    if-eqz v0, :cond_1e

    const/16 v1, 0x800

    :cond_1e
    or-int/2addr v3, v1

    :cond_1f
    :goto_3
    and-int/lit16 v10, v10, 0x4000

    if-eqz v10, :cond_20

    or-int/lit16 v3, v3, 0x6000

    goto :goto_4

    :cond_20
    and-int/lit16 v0, v2, 0x6000

    if-nez v0, :cond_22

    move-object/from16 v0, p13

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x2000

    if-eqz v0, :cond_21

    const/16 v1, 0x4000

    :cond_21
    or-int/2addr v3, v1

    :cond_22
    :goto_4
    const v16, 0x8000

    and-int v16, p24, v16

    if-eqz v16, :cond_23

    or-int/2addr v3, v13

    goto :goto_5

    :cond_23
    and-int v0, p22, v13

    if-nez v0, :cond_25

    move-object/from16 v0, p14

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x10000

    if-eqz v0, :cond_24

    const/high16 v1, 0x20000

    :cond_24
    or-int/2addr v3, v1

    :cond_25
    :goto_5
    const/high16 v13, 0x10000

    and-int v13, p24, v13

    if-eqz v13, :cond_26

    or-int/2addr v3, v15

    goto :goto_6

    :cond_26
    and-int v0, p22, v15

    if-nez v0, :cond_28

    move-object/from16 v0, p15

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x80000

    if-eqz v0, :cond_27

    const/high16 v1, 0x100000

    :cond_27
    or-int/2addr v3, v1

    :cond_28
    :goto_6
    const/high16 v15, 0x20000

    and-int v15, p24, v15

    if-eqz v15, :cond_29

    or-int v3, v3, v17

    goto :goto_7

    :cond_29
    and-int v0, p22, v17

    if-nez v0, :cond_2b

    move-object/from16 v0, p16

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/high16 v1, 0x400000

    if-eqz v0, :cond_2a

    const/high16 v1, 0x800000

    :cond_2a
    or-int/2addr v3, v1

    :cond_2b
    :goto_7
    and-int v0, p22, v57

    const/high16 v17, 0x40000

    if-nez v0, :cond_2e

    and-int v0, p24, v17

    const/high16 v1, 0x2000000

    if-nez v0, :cond_2d

    const/high16 v0, 0x8000000

    and-int/2addr v0, v2

    if-nez v0, :cond_2c

    invoke-virtual {v8, v14}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_8

    :cond_2c
    invoke-virtual {v8, v14}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    :goto_8
    if-eqz v0, :cond_2d

    const/high16 v1, 0x4000000

    :cond_2d
    or-int/2addr v3, v1

    :cond_2e
    and-int v0, p22, v9

    if-nez v0, :cond_2f

    const/high16 v0, 0x10000000

    or-int/2addr v3, v0

    :cond_2f
    and-int/lit8 v0, p23, 0x6

    move/from16 v1, p23

    if-nez v0, :cond_30

    or-int/lit8 v1, p23, 0x2

    :cond_30
    const v2, 0x12492493

    and-int v0, v4, v2

    const v9, 0x12492492

    if-ne v0, v9, :cond_31

    and-int v0, v3, v2

    if-ne v0, v9, :cond_31

    and-int/lit8 v0, v1, 0x3

    const/4 v1, 0x0

    const/4 v2, 0x2

    if-eq v0, v2, :cond_32

    :cond_31
    const/4 v1, 0x1

    :cond_32
    and-int/lit8 v0, v4, 0x1

    invoke-virtual {v8, v1, v0}, Lh9/bf;->C1(ZI)Z

    move-result v0

    if-eqz v0, :cond_91

    invoke-virtual {v8}, Lh9/bf;->C6()V

    and-int/lit8 v0, p21, 0x1

    sget-object v9, Lh9/l;->B:Lh9/bs;

    sget-object v54, Lj6/s;->CF:Lj6/s;

    const v1, -0xe000001

    const v51, -0x70000001

    if-eqz v0, :cond_34

    invoke-virtual {v8}, Lh9/bf;->BC()Z

    move-result v0

    if-nez v0, :cond_34

    invoke-virtual {v8}, Lh9/bf;->C4()V

    and-int v0, p24, v17

    if-eqz v0, :cond_33

    and-int/2addr v3, v1

    :cond_33
    and-int v51, v3, v51

    goto :goto_9

    :cond_34
    if-eqz v5, :cond_35

    move-object/from16 p10, v54

    :cond_35
    if-eqz v18, :cond_36

    const/16 p11, 0x0

    :cond_36
    if-eqz v7, :cond_37

    const/16 p12, 0x0

    :cond_37
    if-eqz v10, :cond_38

    const/16 p13, 0x0

    :cond_38
    if-eqz v16, :cond_39

    const/16 p14, 0x0

    :cond_39
    if-eqz v13, :cond_3a

    const/16 p15, 0x0

    :cond_3a
    if-eqz v15, :cond_3c

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object p16

    move-object/from16 v0, p16

    if-ne v0, v9, :cond_3b

    new-instance p16, Lh52/v;

    move-object/from16 v0, p16

    const/16 v2, 0x16

    invoke-direct {v0, v2}, Lh52/v;-><init>(B)V

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_3b
    check-cast p16, Lp69/g;

    :cond_3c
    and-int v0, p24, v17

    if-eqz v0, :cond_3d

    const-class v0, Lc67/bw;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Lc67/bw;

    and-int/2addr v3, v1

    :cond_3d
    const-class v0, Lc68/b1;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object p18

    check-cast p18, Lc68/b1;

    and-int v51, v3, v51

    const-class v0, Lh75/fx;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object p19

    check-cast p19, Lh75/fx;

    :goto_9
    invoke-virtual {v8}, Lh9/bf;->B0()V

    shr-int/lit8 v0, v51, 0x18

    and-int/lit8 v0, v0, 0xe

    invoke-static {v14, v6, v8, v0}, Lcom/anthropic/claude/login/f;->F(Lc67/bw;Lh76/b3;Lh9/m;I)V

    instance-of v3, v12, Lh75/g8;

    const/4 v1, 0x0

    if-nez v3, :cond_3e

    instance-of v0, v12, Lh75/g9;

    const/4 v1, -0x2

    if-eqz v0, :cond_3e

    const/4 v1, 0x1

    :cond_3e
    const/4 v5, 0x1

    const/16 v25, 0x0

    if-eqz v1, :cond_40

    if-ne v1, v5, :cond_3f

    move-object v0, v12

    check-cast v0, Lh75/g9;

    invoke-virtual {v0}, Lh75/g9;->B()Lh75/jr;

    move-result-object v25

    goto :goto_a

    :cond_3f
    invoke-static {}, Lo80/k;->X()V

    return-void

    :cond_40
    :goto_a
    const/4 v10, 0x0

    if-eqz v3, :cond_41

    move-object v10, v12

    check-cast v10, Lh75/g8;

    :cond_41
    sget-object v0, Lm4/cm;->M:Lh9/b0;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v30

    check-cast v30, Ll4/c;

    const/16 v33, 0x1

    if-nez v10, :cond_42

    const/16 v33, 0x0

    :cond_42
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v58

    move-object/from16 v0, v58

    if-ne v0, v9, :cond_43

    invoke-static {v6}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object v58

    move-object/from16 v0, v58

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_43
    check-cast v58, Lh9/c6;

    const/16 v16, 0x0

    if-eqz v10, :cond_44

    iget-object v0, v10, Lh75/g8;->B:Lm06/d;

    move-object/from16 v16, v0

    :cond_44
    if-eqz v16, :cond_45

    const v0, 0x11d25b61

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-static/range {v46 .. v46}, Ll01/b;->K(Ll08/j;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/anthropic/claude/login/LoginScreens;

    invoke-virtual {v0}, Lcom/anthropic/claude/login/LoginScreens;->D()Z

    move-result v0

    invoke-static {v0, v8, v6}, Lh75/bm;->S(ZLh9/m;I)V

    :goto_b
    invoke-virtual {v8, v6}, Lh9/bf;->Z(Z)V

    goto :goto_c

    :cond_45
    const v0, 0x287a31ce

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    goto :goto_b

    :goto_c
    and-int/lit8 v12, v4, 0xe

    const/4 v0, 0x1

    const/4 v7, 0x4

    if-eq v12, v7, :cond_46

    const/4 v0, 0x0

    :cond_46
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v15

    if-nez v0, :cond_47

    if-ne v15, v9, :cond_48

    :cond_47
    new-instance v15, Lh75/df;

    invoke-direct {v15, v11, v5}, Lh75/df;-><init>(Lcom/anthropic/claude/login/g;B)V

    invoke-virtual {v8, v15}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_48
    check-cast v15, Lp69/b;

    const/4 v3, 0x1

    if-eq v12, v7, :cond_49

    const/4 v3, 0x0

    :cond_49
    const/high16 v0, 0xe000000

    and-int v0, v51, v0

    xor-int v56, v0, v57

    move/from16 v2, v56

    const/high16 v13, 0x4000000

    if-le v2, v13, :cond_4a

    invoke-virtual {v8, v14}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4b

    :cond_4a
    and-int v0, v51, v57

    const/4 v1, 0x0

    if-ne v0, v13, :cond_4c

    :cond_4b
    const/4 v1, 0x1

    :cond_4c
    or-int/2addr v1, v3

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v21

    if-nez v1, :cond_4d

    move-object/from16 v0, v21

    if-ne v0, v9, :cond_4e

    :cond_4d
    new-instance v21, Lh75/dh;

    move-object/from16 v0, v21

    invoke-direct {v0, v11, v14, v6}, Lh75/dh;-><init>(Lcom/anthropic/claude/login/g;Lc67/bw;B)V

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_4e
    check-cast v21, Lp69/b;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v38

    move-object/from16 v0, v38

    if-ne v0, v9, :cond_4f

    invoke-static {v8}, Lh9/j;->B0(Lh9/m;)Lp90/b8;

    move-result-object v38

    move-object/from16 v0, v38

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_4f
    check-cast v38, Lp90/b8;

    const v0, 0x7f1414c4

    invoke-static {v0, v8}, Lg35/f;->S(ILh9/m;)Ljava/lang/String;

    move-result-object v39

    const/4 v0, 0x1

    if-eq v12, v7, :cond_50

    const/4 v0, 0x0

    :cond_50
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v29

    if-nez v0, :cond_51

    move-object/from16 v0, v29

    if-ne v0, v9, :cond_52

    :cond_51
    new-instance v29, Lh75/dj;

    move-object/from16 v0, v29

    invoke-direct {v0, v11, v6}, Lh75/dj;-><init>(Lcom/anthropic/claude/login/g;B)V

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_52
    check-cast v29, Lp69/g;

    invoke-virtual {v8, v10}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v15}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v52

    if-nez v0, :cond_53

    move-object/from16 v0, v52

    if-ne v0, v9, :cond_54

    :cond_53
    new-instance v52, Lh4/bw;

    move-object/from16 v0, v52

    const/4 v1, 0x5

    invoke-direct {v0, v10, v15, v1}, Lh4/bw;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_54
    check-cast v52, Lp69/g;

    invoke-virtual {v8, v10}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x1

    if-eq v12, v7, :cond_55

    const/4 v1, 0x0

    :cond_55
    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_56

    if-ne v3, v9, :cond_57

    :cond_56
    new-instance v3, Lh75/db;

    invoke-direct {v3, v10, v11, v5}, Lh75/db;-><init>(Lh75/g8;Lcom/anthropic/claude/login/g;B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_57
    check-cast v3, Lp69/b;

    invoke-static {v3, v8}, Lh9/j;->R(Lp69/b;Lh9/m;)V

    const/4 v0, 0x1

    if-eq v12, v7, :cond_58

    const/4 v0, 0x0

    :cond_58
    invoke-virtual {v8, v10}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v35

    if-nez v0, :cond_59

    move-object/from16 v0, v35

    if-ne v0, v9, :cond_5a

    :cond_59
    new-instance v35, Lh4/bw;

    move-object/from16 v0, v35

    const/4 v1, 0x6

    invoke-direct {v0, v11, v10, v1}, Lh4/bw;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_5a
    check-cast v35, Lp69/g;

    invoke-static/range {v46 .. v46}, Ll01/b;->K(Ll08/j;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/anthropic/claude/login/LoginScreens;

    invoke-virtual {v8, v5}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v10}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_5b

    if-ne v3, v9, :cond_5c

    :cond_5b
    new-instance v3, Lg41/b;

    const/4 v0, 0x5

    invoke-direct {v3, v5, v10, v6, v0}, Lg41/b;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_5c
    check-cast v3, Lp69/j;

    invoke-static {v8, v5, v3}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    new-array v3, v6, [Ljava/lang/Object;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v9, :cond_5d

    new-instance v0, Lh48/fg;

    const/16 v1, 0xb

    invoke-direct {v0, v1}, Lh48/fg;-><init>(B)V

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_5d
    check-cast v0, Lp69/b;

    const/16 v1, 0x30

    invoke-static {v3, v0, v8, v1}, Lj3/b;->H([Ljava/lang/Object;Lp69/b;Lh9/m;I)Ljava/lang/Object;

    move-result-object v53

    check-cast v53, Lh9/c6;

    const-class v0, Lh75/k3;

    invoke-static {v0, v8}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lh75/k3;

    const/4 v0, 0x1

    if-eq v12, v7, :cond_5e

    const/4 v0, 0x0

    :cond_5e
    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v7

    if-nez v0, :cond_5f

    if-ne v7, v9, :cond_60

    :cond_5f
    new-instance v7, Lh75/df;

    const/4 v0, 0x2

    invoke-direct {v7, v11, v0}, Lh75/df;-><init>(Lcom/anthropic/claude/login/g;B)V

    invoke-virtual {v8, v7}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_60
    check-cast v7, Lp69/b;

    move-object/from16 v3, v53

    invoke-virtual {v8, v3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v17

    if-le v2, v13, :cond_61

    invoke-virtual {v8, v14}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_62

    :cond_61
    and-int v0, v51, v57

    const/4 v1, 0x0

    if-ne v0, v13, :cond_63

    :cond_62
    const/4 v1, 0x1

    :cond_63
    or-int v1, v17, v1

    const/high16 v0, 0x70000000

    and-int/2addr v0, v4

    const/4 v2, 0x1

    const/high16 v13, 0x20000000

    if-eq v0, v13, :cond_64

    const/4 v2, 0x0

    :cond_64
    or-int/2addr v1, v2

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v17

    if-nez v1, :cond_65

    move-object/from16 v0, v17

    if-ne v0, v9, :cond_66

    :cond_65
    new-instance v17, Le58/cz;

    move-object/from16 v0, v17

    move-object/from16 v2, p9

    const/16 v1, 0x1a

    invoke-direct {v0, v14, v2, v3, v1}, Le58/cz;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_66
    check-cast v17, Lp69/g;

    shr-int/lit8 v0, v4, 0x3

    and-int/lit8 v0, v0, 0xe

    or-int/lit8 v18, v0, 0x40

    shr-int/lit8 v0, v4, 0xf

    and-int/lit16 v0, v0, 0x1c00

    or-int v18, v0, v18

    and-int/lit8 v0, v18, 0xe

    xor-int/lit8 v0, v0, 0x6

    const/4 v1, 0x1

    const/4 v2, 0x4

    if-le v0, v2, :cond_67

    invoke-virtual/range {p1 .. p1}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    invoke-virtual {v8, v0}, Lh9/bf;->J(I)Z

    move-result v0

    if-nez v0, :cond_68

    :cond_67
    and-int/lit8 v0, v18, 0x6

    if-eq v0, v2, :cond_68

    const/4 v1, 0x0

    :cond_68
    invoke-virtual {v8, v5}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    move-object/from16 v4, p1

    if-nez v0, :cond_69

    if-ne v3, v9, :cond_6a

    :cond_69
    new-instance v3, Lh4/bw;

    const/16 v0, 0x9

    invoke-direct {v3, v4, v5, v0}, Lh4/bw;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_6a
    check-cast v3, Lp69/g;

    const-class v0, Lh75/k4;

    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v1

    invoke-static {v1}, Ll01/b;->L(Lp70/h;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v4}, Lg04/b;->BP(Ljava/lang/String;Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v0

    move-object v4, v8

    const/4 v2, 0x0

    const/4 v5, 0x4

    invoke-static/range {v0 .. v5}, Ll01/b;->Q(Lp77/c;Ljava/lang/Object;Ll01/bd;Lp69/g;Lh9/m;I)Ll55/c;

    move-result-object v13

    check-cast v13, Lh75/k4;

    move-object/from16 v0, v17

    invoke-static {v0, v8}, Lh9/j;->BS(Ljava/lang/Object;Lh9/m;)Lh9/c6;

    move-result-object v17

    shr-int/lit8 v19, v18, 0x6

    invoke-static {v7, v8}, Lh9/j;->BS(Ljava/lang/Object;Lh9/m;)Lh9/c6;

    move-result-object v7

    invoke-virtual {v8, v13}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v3

    move/from16 v5, v18

    and-int/lit16 v0, v5, 0x1c00

    xor-int/lit16 v0, v0, 0xc00

    const/16 v1, 0x800

    if-le v0, v1, :cond_6b

    move-object/from16 v0, p8

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_6c

    :cond_6b
    and-int/lit16 v0, v5, 0xc00

    if-ne v0, v1, :cond_6d

    :cond_6c
    const/4 v1, 0x1

    goto :goto_d

    :cond_6d
    const/4 v1, 0x0

    :goto_d
    or-int/2addr v1, v3

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    move-object/from16 v0, p8

    if-nez v1, :cond_6e

    if-ne v3, v9, :cond_6f

    :cond_6e
    new-instance v3, Lh4/bw;

    const/16 v1, 0xa

    invoke-direct {v3, v13, v0, v1}, Lh4/bw;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_6f
    check-cast v3, Lp69/g;

    and-int/lit8 v5, v19, 0x70

    invoke-static {v13, v0, v3, v8}, Lh9/j;->H(Ljava/lang/Object;Ljava/lang/Object;Lp69/g;Lh9/m;)V

    invoke-virtual {v8, v13}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_70

    if-ne v3, v9, :cond_71

    :cond_70
    new-instance v3, Lg82/fr;

    const/16 v0, 0x11

    invoke-direct {v3, v13, v0}, Lg82/fr;-><init>(Ljava/lang/Object;B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_71
    check-cast v3, Lp69/g;

    move-object v0, v13

    move-object/from16 v1, p8

    invoke-static/range {v0 .. v5}, Lh47/d;->V(Ljava/lang/Object;Ljava/lang/Object;Lz9/b4;Lp69/g;Lh9/m;I)V

    move-object/from16 v5, v17

    invoke-virtual {v8, v5}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8, v13}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8, v7}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_72

    if-ne v3, v9, :cond_73

    :cond_72
    new-instance v3, Lh75/k5;

    invoke-direct {v3, v13, v5, v7, v6}, Lh75/k5;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_73
    check-cast v3, Lp69/g;

    invoke-static {v13, v3, v8}, Lh9/j;->J(Ljava/lang/Object;Lp69/g;Lh9/m;)V

    if-eqz v10, :cond_74

    const v0, 0x11d3f237

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    iget-object v0, v10, Lh75/g8;->C:Lh75/m3;

    const/16 v1, 0x40

    invoke-static {v0, v13, v8, v1}, Lh75/bm;->F(Lh75/d2;Lh75/k4;Lh9/m;I)V

    :goto_e
    invoke-virtual {v8, v6}, Lh9/bf;->Z(Z)V

    goto :goto_f

    :cond_74
    const v0, 0x28aad80e

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    goto :goto_e

    :goto_f
    invoke-virtual {v8, v10}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x1

    const/4 v7, 0x4

    if-eq v12, v7, :cond_75

    const/4 v1, 0x0

    :cond_75
    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    move-object/from16 v5, v58

    if-nez v0, :cond_76

    if-ne v3, v9, :cond_77

    :cond_76
    new-instance v3, Lf15/kf;

    const/16 v0, 0x15

    invoke-direct {v3, v10, v5, v11, v0}, Lf15/kf;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_77
    check-cast v3, Lp69/b;

    invoke-static {v3, v8}, Lh9/j;->R(Lp69/b;Lh9/m;)V

    invoke-virtual {v8, v10}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x1

    if-eq v12, v7, :cond_78

    const/4 v1, 0x0

    :cond_78
    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_79

    if-ne v3, v9, :cond_7a

    :cond_79
    new-instance v3, Lh75/db;

    invoke-direct {v3, v10, v11, v6}, Lh75/db;-><init>(Lh75/g8;Lcom/anthropic/claude/login/g;B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_7a
    check-cast v3, Lp69/b;

    invoke-static {v3, v8}, Lh9/j;->R(Lp69/b;Lh9/m;)V

    if-nez p15, :cond_7b

    const v0, 0x28af154b

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v6}, Lh9/bf;->Z(Z)V

    const/4 v7, 0x0

    goto :goto_10

    :cond_7b
    const v0, 0x28af154c

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    move-object/from16 v1, p15

    invoke-virtual {v8, v1}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v7

    if-nez v0, :cond_7c

    if-ne v7, v9, :cond_7d

    :cond_7c
    new-instance v7, Ld08/bp;

    const/4 v0, 0x2

    invoke-direct {v7, v1, v0}, Ld08/bp;-><init>(Ljava/lang/Object;B)V

    invoke-virtual {v8, v7}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_7d
    check-cast v7, Lp69/j;

    invoke-virtual {v8, v6}, Lh9/bf;->Z(Z)V

    :goto_10
    invoke-virtual {v8, v10}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v1

    if-nez v0, :cond_7e

    if-ne v1, v9, :cond_7f

    :cond_7e
    new-instance v1, Lh14/h4;

    const/16 v0, 0xb

    invoke-direct {v1, v10, v5, v0}, Lh14/h4;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {v8, v1}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_7f
    check-cast v1, Lp69/b;

    shr-int/lit8 v0, v51, 0x12

    and-int/lit16 v5, v0, 0x380

    or-int/2addr v5, v12

    move-object v0, v11

    move-object v2, v14

    move-object/from16 v3, p18

    invoke-static/range {v0 .. v5}, Lcom/anthropic/claude/login/f;->J(Lcom/anthropic/claude/login/g;Lp69/b;Lc67/bw;Lc68/b1;Lh9/m;I)V

    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/login/g;->C()Z

    move-result v0

    if-eqz v0, :cond_82

    const v0, 0x11d44eec

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    move-object/from16 v4, p19

    invoke-virtual {v8, v4}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_80

    if-ne v3, v9, :cond_81

    :cond_80
    new-instance v3, Lh75/ds;

    invoke-direct {v3, v4, v6}, Lh75/ds;-><init>(Lh75/fx;B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_81
    check-cast v3, Lp69/j;

    sget-object v0, Lp51/b2;->B:Lp51/b2;

    invoke-static {v8, v0, v3}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    :goto_11
    invoke-virtual {v8, v6}, Lh9/bf;->Z(Z)V

    goto :goto_12

    :cond_82
    const v0, 0x28b660ce

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    goto :goto_11

    :goto_12
    filled-new-array/range {v55 .. v55}, [Ll08/j;

    move-result-object v0

    const/4 v1, 0x2

    invoke-static {v0, v6, v8, v6, v1}, Lk51/l;->B([Ll08/j;Lp69/j;Lh9/m;II)V

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v11

    if-ne v11, v9, :cond_83

    new-instance v11, Lk51/fx;

    const/16 v0, 0xe

    invoke-direct {v11, v0}, Lk51/fx;-><init>(I)V

    invoke-virtual {v8, v11}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_83
    check-cast v11, Lk51/fx;

    invoke-static/range {v55 .. v55}, Ll01/b;->K(Ll08/j;)Ljava/lang/Object;

    move-result-object v0

    instance-of v4, v0, Lcom/anthropic/claude/login/OverlayScreens$None;

    xor-int/lit8 v2, v4, 0x1

    move-object/from16 v3, v46

    const/16 v0, 0x180

    invoke-static {v3, v6, v8, v0, v1}, Lg06/x;->C(Ll08/j;Ll54/g;Lh9/m;II)Lp69/g;

    move-result-object v5

    sget-object v0, Lj6/c;->CF:Lj6/m;

    invoke-static {v0, v6}, Le4/z;->D(Lj6/g;Z)Lm1/c7;

    move-result-object v0

    move-object/from16 v1, p10

    invoke-static {v8, v1, v0}, Lg51/h;->B(Lh9/m;Lj6/w;Lm1/c7;)V

    invoke-virtual {v8, v5}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_84

    if-ne v3, v9, :cond_85

    :cond_84
    new-instance v3, Ld3/cr;

    const/16 v0, 0x15

    invoke-direct {v3, v5, v0}, Ld3/cr;-><init>(Lp69/g;B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_85
    check-cast v3, Lp69/g;

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v9, :cond_86

    new-instance v0, Ld48/bw;

    const/16 v1, 0xb

    invoke-direct {v0, v1}, Ld48/bw;-><init>(B)V

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_86
    check-cast v0, Lp69/l;

    const/4 v5, 0x1

    invoke-static {v3, v0, v5}, Ll43/s;->G(Lp69/g;Lp69/l;I)Ll43/q;

    move-result-object v45

    move-object/from16 v3, v54

    if-nez v4, :cond_88

    const v0, 0x3f8d803

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v9, :cond_87

    new-instance v0, Lc26/b5;

    const/16 v1, 0xd

    invoke-direct {v0, v1}, Lc26/b5;-><init>(B)V

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_87
    check-cast v0, Lp69/b;

    invoke-static {v3, v11, v0}, Lk51/ft;->B(Lj6/w;Lk51/fx;Lp69/b;)Lj6/w;

    move-result-object v44

    invoke-virtual {v8, v6}, Lh9/bf;->Z(Z)V

    goto :goto_13

    :cond_88
    const v0, 0x3f8ddc2

    invoke-virtual {v8, v0}, Lh9/bf;->CD(I)V

    invoke-virtual {v8, v6}, Lh9/bf;->Z(Z)V

    move-object/from16 v44, v54

    :goto_13
    new-instance v0, Lh75/dc;

    move-object/from16 v17, p0

    move-object/from16 v18, p6

    move-object/from16 v19, p2

    move-object/from16 v20, p11

    move-object/from16 v22, p7

    move-object/from16 v23, p3

    move/from16 v24, p4

    move-object/from16 v26, v7

    move-object/from16 v27, p13

    move-object/from16 v28, v10

    move-object/from16 v31, v52

    move/from16 v32, p5

    move-object/from16 v34, p14

    move-object/from16 v36, v15

    move-object v15, v0

    move-object/from16 v37, v14

    move-object/from16 v40, p12

    move-object/from16 v41, v13

    move-object/from16 v42, v58

    move-object/from16 v43, p16

    invoke-direct/range {v15 .. v43}, Lh75/dc;-><init>(Lm06/d;Lcom/anthropic/claude/login/g;Lj6/w;Lh75/gb;Lk2/f;Lp69/b;Lh0/jh;Le4/cz;FLh75/jr;Lp69/j;Lp69/b;Lh75/g8;Lp69/g;Ll4/c;Lp69/g;FZLp69/b;Lp69/g;Lp69/b;Lc67/bw;Lp90/b8;Ljava/lang/String;Lp69/b;Lh75/k4;Lh9/c6;Lp69/g;)V

    const v1, -0x125e9428

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v47

    const-string v43, "login.screens"

    move-object/from16 v42, v46

    move-object/from16 v48, v8

    const/16 v46, 0x0

    const v49, 0x30030

    const/16 v50, 0x10

    invoke-static/range {v42 .. v50}, Li36/bj;->J(Ll08/j;Ljava/lang/String;Lj6/w;Ll43/b0;Lp69/g;Li9/d;Lh9/m;II)V

    const/4 v0, 0x3

    invoke-static {v6, v0}, Ll43/s;->C(Ld3/bf;I)Ll43/t;

    move-result-object v0

    const/4 v1, 0x6

    invoke-static {v0, v6, v1}, Ll43/s;->F(Ll43/b5;Lp69/g;I)Ll43/q;

    move-result-object v41

    sget-object v0, Le4/b3;->B:Le4/b3;

    invoke-virtual {v0, v3}, Le4/b3;->C(Lj6/w;)Lj6/w;

    move-result-object v0

    invoke-static {v0, v11, v2}, Lk51/ft;->C(Lj6/w;Lk51/fx;Z)Lj6/w;

    move-result-object v40

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v9, :cond_89

    new-instance v3, Lh52/v;

    const/16 v0, 0x17

    invoke-direct {v3, v0}, Lh52/v;-><init>(B)V

    invoke-virtual {v8, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_89
    check-cast v3, Lp69/g;

    new-instance v24, Lh75/dd;

    move-object/from16 v28, p0

    move-object/from16 v30, v29

    move-object/from16 v29, v21

    move/from16 v33, p4

    move-object/from16 v34, p3

    move-object/from16 v35, p14

    move-object/from16 v36, v13

    invoke-direct/range {v24 .. v36}, Lh75/dd;-><init>(Lh75/jr;Lp69/j;Lp69/b;Lcom/anthropic/claude/login/g;Lp69/b;Lp69/g;Lp69/g;FFLe4/cz;Lp69/b;Lh75/k4;)V

    move-object/from16 v0, v24

    const v1, 0x59a0a3b6    # 5.6519998E15f

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v43

    const-string v39, "login.overlay"

    move-object/from16 v38, v55

    move-object/from16 v42, v3

    move-object/from16 v44, v8

    const v45, 0x36030

    invoke-static/range {v38 .. v46}, Li36/bj;->J(Ll08/j;Ljava/lang/String;Lj6/w;Ll43/b0;Lp69/g;Li9/d;Lh9/m;II)V

    invoke-virtual {v8, v5}, Lh9/bf;->Z(Z)V

    move-object/from16 v0, v53

    invoke-virtual {v8, v0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x1

    const/4 v2, 0x4

    if-eq v12, v2, :cond_8a

    const/4 v1, 0x0

    :cond_8a
    or-int/2addr v0, v1

    invoke-virtual {v8, v10}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v2

    if-nez v0, :cond_8b

    if-ne v2, v9, :cond_8c

    :cond_8b
    new-instance v2, Le58/bl;

    move-object/from16 v3, p0

    move-object v4, v10

    move-object/from16 v5, v53

    move-object/from16 v6, v58

    const/16 v7, 0x10

    invoke-direct/range {v2 .. v7}, Le58/bl;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {v8, v2}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_8c
    check-cast v2, Lp69/b;

    sget-object v0, Ll01/bf;->B:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ll01/bd;

    sget-object v0, Lcom/anthropic/claude/login/f;->B:Lh9/b7;

    invoke-virtual {v8, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v6

    invoke-interface {v2}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v7

    invoke-virtual {v8, v6}, Lh9/bf;->M(Z)Z

    move-result v0

    invoke-virtual {v8, v4}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {v8, v2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v3, v0

    move/from16 v0, v56

    const/4 v1, 0x1

    const/high16 v13, 0x4000000

    if-le v0, v13, :cond_8d

    invoke-virtual {v8, v14}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_8e

    :cond_8d
    and-int v0, v51, v57

    if-eq v0, v13, :cond_8e

    const/4 v1, 0x0

    :cond_8e
    or-int/2addr v1, v3

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v0

    if-nez v1, :cond_8f

    if-ne v0, v9, :cond_90

    :cond_8f
    new-instance v0, Ld98/c35;

    move-object v3, v14

    const/4 v1, 0x5

    const/4 v5, 0x0

    invoke-direct/range {v0 .. v6}, Ld98/c35;-><init>(BLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Lp58/f;Z)V

    invoke-virtual {v8, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_90
    check-cast v0, Lp69/j;

    invoke-static {v7, v4, v0, v8}, Lh9/j;->P(Ljava/lang/Object;Ljava/lang/Object;Lp69/j;Lh9/m;)V

    goto :goto_14

    :cond_91
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_14
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v0

    if-eqz v0, :cond_92

    new-instance v59, Lh75/dg;

    move-object/from16 p17, v14

    move/from16 p20, p21

    move/from16 p21, p22

    move/from16 p22, p23

    move/from16 p23, p24

    invoke-direct/range {v59 .. v83}, Lh75/dg;-><init>(Lcom/anthropic/claude/login/g;Lh75/kb;Lh75/gb;Le4/cz;FFLj6/w;Lh0/jh;Lp69/b;Lp69/g;Lj6/w;Lk2/f;Lp69/b;Lp69/b;Lp69/b;Lp69/j;Lp69/g;Lc67/bw;Lc68/b1;Lh75/fx;IIII)V

    move-object/from16 v1, v59

    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    :cond_92
    return-void
.end method

.method public static final F(Lc67/bw;Lh76/b3;Lh9/m;I)V
    .locals 12

    .line 1
    check-cast p2, Lh9/bf;

    .line 2
    .line 3
    const v0, 0x108bb7

    .line 4
    .line 5
    .line 6
    invoke-virtual {p2, v0}, Lh9/bf;->CG(I)Lh9/m;

    .line 7
    .line 8
    .line 9
    and-int/lit8 v0, p3, 0x6

    .line 10
    .line 11
    move v3, p3

    .line 12
    if-nez v0, :cond_2

    .line 13
    .line 14
    and-int/lit8 v0, p3, 0x8

    .line 15
    .line 16
    if-nez v0, :cond_0

    .line 17
    .line 18
    invoke-virtual {p2, p0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 19
    .line 20
    .line 21
    move-result v0

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    invoke-virtual {p2, p0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 24
    .line 25
    .line 26
    move-result v0

    .line 27
    :goto_0
    const/4 v3, 0x2

    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    const/4 v3, 0x4

    .line 31
    :cond_1
    or-int/2addr v3, p3

    .line 32
    :cond_2
    and-int/lit8 v0, p3, 0x30

    .line 33
    .line 34
    if-nez v0, :cond_3

    .line 35
    .line 36
    or-int/lit8 v3, v3, 0x10

    .line 37
    .line 38
    :cond_3
    and-int/lit8 v0, v3, 0x13

    .line 39
    .line 40
    const/4 v1, 0x0

    .line 41
    const/16 v2, 0x12

    .line 42
    .line 43
    if-eq v0, v2, :cond_4

    .line 44
    .line 45
    const/4 v1, 0x1

    .line 46
    :cond_4
    and-int/lit8 v0, v3, 0x1

    .line 47
    .line 48
    invoke-virtual {p2, v1, v0}, Lh9/bf;->C1(ZI)Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    if-eqz v0, :cond_12

    .line 53
    .line 54
    invoke-virtual {p2}, Lh9/bf;->C6()V

    .line 55
    .line 56
    .line 57
    and-int/lit8 v0, p3, 0x1

    .line 58
    .line 59
    if-eqz v0, :cond_5

    .line 60
    .line 61
    invoke-virtual {p2}, Lh9/bf;->BC()Z

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    if-nez v0, :cond_5

    .line 66
    .line 67
    invoke-virtual {p2}, Lh9/bf;->C4()V

    .line 68
    .line 69
    .line 70
    and-int/lit8 v4, v3, -0x71

    .line 71
    .line 72
    goto :goto_1

    .line 73
    :cond_5
    const-class v0, Lh76/b3;

    .line 74
    .line 75
    invoke-static {v0, p2}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    check-cast p1, Lh76/b3;

    .line 80
    .line 81
    and-int/lit8 v4, v3, -0x71

    .line 82
    .line 83
    :goto_1
    invoke-virtual {p2}, Lh9/bf;->B0()V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p2, p1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 87
    .line 88
    .line 89
    move-result v0

    .line 90
    invoke-virtual {p2}, Lh9/bf;->BV()Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v3

    .line 94
    sget-object v5, Lh9/l;->B:Lh9/bs;

    .line 95
    .line 96
    const/4 v10, 0x0

    .line 97
    if-nez v0, :cond_6

    .line 98
    .line 99
    if-ne v3, v5, :cond_7

    .line 100
    .line 101
    :cond_6
    new-instance v3, Lg66/k;

    .line 102
    .line 103
    const/16 v0, 0x11

    .line 104
    .line 105
    invoke-direct {v3, p1, v10, v0}, Lg66/k;-><init>(Ljava/lang/Object;Lp58/f;B)V

    .line 106
    .line 107
    .line 108
    invoke-virtual {p2, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    .line 109
    .line 110
    .line 111
    :cond_7
    check-cast v3, Lp69/j;

    .line 112
    .line 113
    sget-object v6, Lp51/b2;->B:Lp51/b2;

    .line 114
    .line 115
    invoke-static {p2, v6, v3}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    .line 116
    .line 117
    .line 118
    new-array v3, v10, [Ljava/lang/Object;

    .line 119
    .line 120
    invoke-virtual {p2}, Lh9/bf;->BV()Ljava/lang/Object;

    .line 121
    .line 122
    .line 123
    move-result-object v0

    .line 124
    if-ne v0, v5, :cond_8

    .line 125
    .line 126
    new-instance v0, Lh48/fg;

    .line 127
    .line 128
    const/16 v1, 0xc

    .line 129
    .line 130
    invoke-direct {v0, v1}, Lh48/fg;-><init>(B)V

    .line 131
    .line 132
    .line 133
    invoke-virtual {p2, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    .line 134
    .line 135
    .line 136
    :cond_8
    check-cast v0, Lp69/b;

    .line 137
    .line 138
    const/16 v11, 0x30

    .line 139
    .line 140
    invoke-static {v3, v0, p2, v11}, Lj3/b;->H([Ljava/lang/Object;Lp69/b;Lh9/m;I)Ljava/lang/Object;

    .line 141
    .line 142
    .line 143
    move-result-object v7

    .line 144
    check-cast v7, Lh9/c6;

    .line 145
    .line 146
    invoke-static {p2}, Lk67/bc_;->BF(Lh9/m;)Lp69/b;

    .line 147
    .line 148
    .line 149
    move-result-object v8

    .line 150
    invoke-virtual {p2, v7}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 151
    .line 152
    .line 153
    move-result v3

    .line 154
    and-int/lit8 v9, v4, 0xe

    .line 155
    .line 156
    const/4 v2, 0x4

    .line 157
    if-eq v9, v2, :cond_9

    .line 158
    .line 159
    and-int/lit8 v0, v4, 0x8

    .line 160
    .line 161
    const/4 v1, 0x0

    .line 162
    if-eqz v0, :cond_a

    .line 163
    .line 164
    invoke-virtual {p2, p0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 165
    .line 166
    .line 167
    move-result v0

    .line 168
    if-eqz v0, :cond_a

    .line 169
    .line 170
    :cond_9
    const/4 v1, 0x1

    .line 171
    :cond_a
    or-int/2addr v1, v3

    .line 172
    invoke-virtual {p2, v8}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 173
    .line 174
    .line 175
    move-result v0

    .line 176
    or-int/2addr v0, v1

    .line 177
    invoke-virtual {p2}, Lh9/bf;->BV()Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    move-result-object v3

    .line 181
    if-nez v0, :cond_b

    .line 182
    .line 183
    if-ne v3, v5, :cond_c

    .line 184
    .line 185
    :cond_b
    new-instance v3, Le58/cz;

    .line 186
    .line 187
    const/16 v0, 0x1b

    .line 188
    .line 189
    invoke-direct {v3, v7, p0, v8, v0}, Le58/cz;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 190
    .line 191
    .line 192
    invoke-virtual {p2, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    .line 193
    .line 194
    .line 195
    :cond_c
    check-cast v3, Lp69/g;

    .line 196
    .line 197
    invoke-static {v6, v3, p2}, Lh9/j;->J(Ljava/lang/Object;Lp69/g;Lh9/m;)V

    .line 198
    .line 199
    .line 200
    new-array v3, v10, [Ljava/lang/Object;

    .line 201
    .line 202
    invoke-virtual {p2}, Lh9/bf;->BV()Ljava/lang/Object;

    .line 203
    .line 204
    .line 205
    move-result-object v0

    .line 206
    if-ne v0, v5, :cond_d

    .line 207
    .line 208
    new-instance v0, Lh48/fg;

    .line 209
    .line 210
    const/16 v1, 0xd

    .line 211
    .line 212
    invoke-direct {v0, v1}, Lh48/fg;-><init>(B)V

    .line 213
    .line 214
    .line 215
    invoke-virtual {p2, v0}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    .line 216
    .line 217
    .line 218
    :cond_d
    check-cast v0, Lp69/b;

    .line 219
    .line 220
    invoke-static {v3, v0, p2, v11}, Lj3/b;->H([Ljava/lang/Object;Lp69/b;Lh9/m;I)Ljava/lang/Object;

    .line 221
    .line 222
    .line 223
    move-result-object v7

    .line 224
    check-cast v7, Lh9/c6;

    .line 225
    .line 226
    invoke-virtual {p2, v7}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 227
    .line 228
    .line 229
    move-result v3

    .line 230
    if-eq v9, v2, :cond_e

    .line 231
    .line 232
    and-int/lit8 v0, v4, 0x8

    .line 233
    .line 234
    const/4 v1, 0x0

    .line 235
    if-eqz v0, :cond_f

    .line 236
    .line 237
    invoke-virtual {p2, p0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 238
    .line 239
    .line 240
    move-result v0

    .line 241
    if-eqz v0, :cond_f

    .line 242
    .line 243
    :cond_e
    const/4 v1, 0x1

    .line 244
    :cond_f
    or-int/2addr v1, v3

    .line 245
    invoke-virtual {p2}, Lh9/bf;->BV()Ljava/lang/Object;

    .line 246
    .line 247
    .line 248
    move-result-object v3

    .line 249
    if-nez v1, :cond_10

    .line 250
    .line 251
    if-ne v3, v5, :cond_11

    .line 252
    .line 253
    :cond_10
    new-instance v3, Lh34/d1;

    .line 254
    .line 255
    invoke-direct {v3, p0, v7, v10, v2}, Lh34/d1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lp58/f;B)V

    .line 256
    .line 257
    .line 258
    invoke-virtual {p2, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    .line 259
    .line 260
    .line 261
    :cond_11
    check-cast v3, Lp69/j;

    .line 262
    .line 263
    invoke-static {p2, v6, v3}, Lh9/j;->L(Lh9/m;Ljava/lang/Object;Lp69/j;)V

    .line 264
    .line 265
    .line 266
    goto :goto_2

    .line 267
    :cond_12
    invoke-virtual {p2}, Lh9/bf;->C4()V

    .line 268
    .line 269
    .line 270
    :goto_2
    invoke-virtual {p2}, Lh9/bf;->B5()Lh9/ct;

    .line 271
    .line 272
    .line 273
    move-result-object v0

    .line 274
    if-eqz v0, :cond_13

    .line 275
    .line 276
    new-instance v1, Le32/g0;

    .line 277
    .line 278
    const/16 v2, 0x13

    .line 279
    .line 280
    invoke-direct {v1, p0, p1, p3, v2}, Le32/g0;-><init>(Ljava/lang/Object;Ljava/lang/Object;IB)V

    .line 281
    .line 282
    .line 283
    iput-object v1, v0, Lh9/ct;->F:Lp69/j;

    .line 284
    .line 285
    :cond_13
    return-void
.end method

.method public static final G(ILh9/m;Li9/d;Li9/d;Lj6/w;Z)V
    .locals 29

    move-object/from16 v8, p1

    check-cast v8, Lh9/bf;

    const v0, 0x28804746

    invoke-virtual {v8, v0}, Lh9/bf;->CG(I)Lh9/m;

    and-int/lit8 v0, p0, 0x6

    move/from16 v3, p0

    if-nez v0, :cond_1

    move-object/from16 v0, p2

    invoke-virtual {v8, v0}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/4 v3, 0x2

    if-eqz v0, :cond_0

    const/4 v3, 0x4

    :cond_0
    or-int v3, v3, p0

    :cond_1
    and-int/lit8 v0, p0, 0x30

    move-object/from16 v5, p4

    if-nez v0, :cond_3

    invoke-virtual {v8, v5}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x10

    if-eqz v0, :cond_2

    const/16 v1, 0x20

    :cond_2
    or-int/2addr v3, v1

    :cond_3
    move/from16 v4, p0

    and-int/lit16 v0, v4, 0x180

    if-nez v0, :cond_5

    move/from16 v0, p5

    invoke-virtual {v8, v0}, Lh9/bf;->M(Z)Z

    move-result v0

    const/16 v1, 0x80

    if-eqz v0, :cond_4

    const/16 v1, 0x100

    :cond_4
    or-int/2addr v3, v1

    :cond_5
    and-int/lit16 v0, v4, 0xc00

    move-object/from16 v6, p3

    if-nez v0, :cond_7

    invoke-virtual {v8, v6}, Lh9/bf;->N(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0x400

    if-eqz v0, :cond_6

    const/16 v1, 0x800

    :cond_6
    or-int/2addr v3, v1

    :cond_7
    and-int/lit16 v0, v3, 0x493

    const/4 v1, 0x0

    const/16 v2, 0x492

    if-eq v0, v2, :cond_8

    const/4 v1, 0x1

    :cond_8
    and-int/lit8 v0, v3, 0x1

    invoke-virtual {v8, v1, v0}, Lh9/bf;->C1(ZI)Z

    move-result v0

    if-eqz v0, :cond_b

    invoke-virtual {v8}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v4

    sget-object v0, Lh9/l;->B:Lh9/bs;

    if-ne v4, v0, :cond_9

    invoke-static {v8}, Ld37/b5;->F(Lh9/bf;)Lh0/jh;

    move-result-object v4

    :cond_9
    check-cast v4, Lh0/jh;

    const/high16 v0, 0x3f800000    # 1.0f

    invoke-static {v5, v0}, Le4/dn;->F(Lj6/w;F)Lj6/w;

    move-result-object v0

    sget-object v1, Lj6/s;->CF:Lj6/s;

    if-eqz p5, :cond_a

    invoke-static {v1}, Le4/q;->X(Lj6/w;)Lj6/w;

    move-result-object v1

    :cond_a
    invoke-interface {v0, v1}, Lj6/w;->TS(Lj6/w;)Lj6/w;

    move-result-object v9

    new-instance v0, Le4/f7;

    const/16 v1, 0xe

    invoke-direct {v0, v4, v1}, Le4/f7;-><init>(Ljava/lang/Object;B)V

    const v1, -0x72be5321

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v13

    new-instance v0, Ld2/bd;

    const/16 v1, 0x11

    invoke-direct {v0, v6, v4, v1}, Ld2/bd;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    const v1, 0x1bcdcd4c

    invoke-static {v1, v0, v8}, Li9/k;->G(ILjava/lang/Object;Lh9/m;)Li9/d;

    move-result-object v24

    shl-int/lit8 v0, v3, 0x6

    and-int/lit16 v0, v0, 0x380

    or-int/lit16 v0, v0, 0x6000

    move-object/from16 v11, p2

    move-object/from16 v25, v8

    move/from16 v26, v0

    const/4 v10, 0x0

    const/4 v12, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const-wide/16 v16, 0x0

    const-wide/16 v18, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v27, 0xc00

    const/16 v28, 0x1fea

    invoke-static/range {v9 .. v28}, Lh11/b1;->C(Lj6/w;Ljava/lang/String;Lp69/j;Lp69/j;Lp69/j;Lp69/j;IJJZLe4/f2;FLjava/lang/Boolean;Li9/d;Lh9/m;III)V

    goto :goto_0

    :cond_b
    invoke-virtual {v8}, Lh9/bf;->C4()V

    :goto_0
    invoke-virtual {v8}, Lh9/bf;->B5()Lh9/ct;

    move-result-object v7

    if-eqz v7, :cond_c

    new-instance v0, Ld54/n8;

    move-object/from16 v1, p2

    move-object v2, v5

    move/from16 v3, p5

    move-object v4, v6

    move/from16 v5, p0

    const/4 v6, 0x7

    invoke-direct/range {v0 .. v6}, Ld54/n8;-><init>(Ljava/lang/Object;Ljava/lang/Object;ZLjava/lang/Object;IB)V

    iput-object v0, v7, Lh9/ct;->F:Lp69/j;

    :cond_c
    return-void
.end method

.method public static final H(ILh9/m;Li9/d;Lj6/w;Lp69/b;Lp69/b;Z)V
    .locals 10

    .line 1
    check-cast p1, Lh9/bf;

    .line 2
    .line 3
    const v0, -0x11f4cb2e

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1, v0}, Lh9/bf;->CG(I)Lh9/m;

    .line 7
    .line 8
    .line 9
    and-int/lit8 v0, p0, 0x6

    .line 10
    .line 11
    move v3, p0

    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    invoke-virtual {p1, p4}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    const/4 v3, 0x2

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    const/4 v3, 0x4

    .line 22
    :cond_0
    or-int/2addr v3, p0

    .line 23
    :cond_1
    and-int/lit8 v0, p0, 0x30

    .line 24
    .line 25
    if-nez v0, :cond_3

    .line 26
    .line 27
    invoke-virtual {p1, p5}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    const/16 v1, 0x10

    .line 32
    .line 33
    if-eqz v0, :cond_2

    .line 34
    .line 35
    const/16 v1, 0x20

    .line 36
    .line 37
    :cond_2
    or-int/2addr v3, v1

    .line 38
    :cond_3
    and-int/lit16 v0, p0, 0x180

    .line 39
    .line 40
    if-nez v0, :cond_5

    .line 41
    .line 42
    move/from16 v0, p6

    .line 43
    .line 44
    invoke-virtual {p1, v0}, Lh9/bf;->M(Z)Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    const/16 v1, 0x80

    .line 49
    .line 50
    if-eqz v0, :cond_4

    .line 51
    .line 52
    const/16 v1, 0x100

    .line 53
    .line 54
    :cond_4
    or-int/2addr v3, v1

    .line 55
    :cond_5
    and-int/lit16 v0, p0, 0xc00

    .line 56
    .line 57
    if-nez v0, :cond_7

    .line 58
    .line 59
    invoke-virtual {p1, p2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    const/16 v1, 0x400

    .line 64
    .line 65
    if-eqz v0, :cond_6

    .line 66
    .line 67
    const/16 v1, 0x800

    .line 68
    .line 69
    :cond_6
    or-int/2addr v3, v1

    .line 70
    :cond_7
    or-int/lit16 v5, v3, 0x6000

    .line 71
    .line 72
    and-int/lit16 v0, v5, 0x2493

    .line 73
    .line 74
    const/4 v1, 0x0

    .line 75
    const/16 v2, 0x2492

    .line 76
    .line 77
    if-eq v0, v2, :cond_8

    .line 78
    .line 79
    const/4 v1, 0x1

    .line 80
    :cond_8
    and-int/lit8 v0, v5, 0x1

    .line 81
    .line 82
    invoke-virtual {p1, v1, v0}, Lh9/bf;->C1(ZI)Z

    .line 83
    .line 84
    .line 85
    move-result v0

    .line 86
    if-eqz v0, :cond_d

    .line 87
    .line 88
    const-class v0, Lg07/b;

    .line 89
    .line 90
    invoke-static {v0, p1}, Lg17/b;->C(Ljava/lang/Class;Lh9/m;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v1

    .line 94
    check-cast v1, Lg07/b;

    .line 95
    .line 96
    const/4 v0, 0x0

    .line 97
    if-eqz p4, :cond_9

    .line 98
    .line 99
    const/4 v0, 0x1

    .line 100
    :cond_9
    check-cast v1, Li59/b;

    .line 101
    .line 102
    invoke-virtual {v1}, Li59/b;->B()Z

    .line 103
    .line 104
    .line 105
    move-result v3

    .line 106
    sget-object p3, Lj6/s;->CF:Lj6/s;

    .line 107
    .line 108
    const/high16 v1, 0x3f800000    # 1.0f

    .line 109
    .line 110
    invoke-static {p3, v1}, Le4/dn;->H(Lj6/w;F)Lj6/w;

    .line 111
    .line 112
    .line 113
    move-result-object v4

    .line 114
    and-int/lit8 v1, v5, 0xe

    .line 115
    .line 116
    const/4 v2, 0x0

    .line 117
    const/4 v6, 0x4

    .line 118
    if-ne v1, v6, :cond_a

    .line 119
    .line 120
    const/4 v2, 0x1

    .line 121
    :cond_a
    invoke-virtual {p1}, Lh9/bf;->BV()Ljava/lang/Object;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    if-nez v2, :cond_b

    .line 126
    .line 127
    sget-object v2, Lh9/l;->B:Lh9/bs;

    .line 128
    .line 129
    if-ne v1, v2, :cond_c

    .line 130
    .line 131
    :cond_b
    new-instance v1, Lg82/cj;

    .line 132
    .line 133
    invoke-direct {v1, p4, v6}, Lg82/cj;-><init>(Lp69/b;B)V

    .line 134
    .line 135
    .line 136
    invoke-virtual {p1, v1}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    .line 137
    .line 138
    .line 139
    :cond_c
    check-cast v1, Lp69/b;

    .line 140
    .line 141
    shl-int/lit8 v2, v5, 0x3

    .line 142
    .line 143
    and-int/lit16 v2, v2, 0x380

    .line 144
    .line 145
    shl-int/lit8 v5, v5, 0x9

    .line 146
    .line 147
    const/high16 v6, 0x70000

    .line 148
    .line 149
    and-int/2addr v6, v5

    .line 150
    or-int/2addr v2, v6

    .line 151
    const/high16 v6, 0x380000

    .line 152
    .line 153
    and-int/2addr v5, v6

    .line 154
    or-int v8, v2, v5

    .line 155
    .line 156
    move-object v2, p5

    .line 157
    move/from16 v5, p6

    .line 158
    .line 159
    move-object v6, p2

    .line 160
    move-object v7, p1

    .line 161
    const/4 v9, 0x0

    .line 162
    invoke-static/range {v0 .. v9}, Lh75/bm;->K(ZLp69/b;Lp69/b;ZLj6/w;ZLp69/j;Lh9/m;II)V

    .line 163
    .line 164
    .line 165
    goto :goto_0

    .line 166
    :cond_d
    invoke-virtual {p1}, Lh9/bf;->C4()V

    .line 167
    .line 168
    .line 169
    :goto_0
    invoke-virtual {p1}, Lh9/bf;->B5()Lh9/ct;

    .line 170
    .line 171
    .line 172
    move-result-object v0

    .line 173
    if-eqz v0, :cond_e

    .line 174
    .line 175
    new-instance v8, Le54/b1;

    .line 176
    .line 177
    move-object v9, p4

    .line 178
    move/from16 p1, p6

    .line 179
    .line 180
    move p4, p0

    .line 181
    move-object p0, p5

    .line 182
    invoke-direct/range {v8 .. v14}, Le54/b1;-><init>(Lp69/b;Lp69/b;ZLi9/d;Lj6/w;I)V

    .line 183
    .line 184
    .line 185
    iput-object v8, v0, Lh9/ct;->F:Lp69/j;

    .line 186
    .line 187
    :cond_e
    return-void
.end method

.method public static final J(Lcom/anthropic/claude/login/g;Lp69/b;Lc67/bw;Lc68/b1;Lh9/m;I)V
    .locals 10

    .line 1
    check-cast p4, Lh9/bf;

    .line 2
    .line 3
    const v0, -0x1abe8dc

    .line 4
    .line 5
    .line 6
    invoke-virtual {p4, v0}, Lh9/bf;->CG(I)Lh9/m;

    .line 7
    .line 8
    .line 9
    and-int/lit8 v0, p5, 0x6

    .line 10
    .line 11
    move v6, p5

    .line 12
    if-nez v0, :cond_1

    .line 13
    .line 14
    invoke-virtual {p4, p0}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 15
    .line 16
    .line 17
    move-result v0

    .line 18
    const/4 v6, 0x2

    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    const/4 v6, 0x4

    .line 22
    :cond_0
    or-int/2addr v6, p5

    .line 23
    :cond_1
    and-int/lit8 v0, p5, 0x30

    .line 24
    .line 25
    if-nez v0, :cond_3

    .line 26
    .line 27
    invoke-virtual {p4, p1}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    const/16 v1, 0x10

    .line 32
    .line 33
    if-eqz v0, :cond_2

    .line 34
    .line 35
    const/16 v1, 0x20

    .line 36
    .line 37
    :cond_2
    or-int/2addr v6, v1

    .line 38
    :cond_3
    and-int/lit16 v0, p5, 0x180

    .line 39
    .line 40
    if-nez v0, :cond_6

    .line 41
    .line 42
    and-int/lit16 v0, p5, 0x200

    .line 43
    .line 44
    if-nez v0, :cond_4

    .line 45
    .line 46
    invoke-virtual {p4, p2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result v0

    .line 50
    goto :goto_0

    .line 51
    :cond_4
    invoke-virtual {p4, p2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v0

    .line 55
    :goto_0
    const/16 v1, 0x80

    .line 56
    .line 57
    if-eqz v0, :cond_5

    .line 58
    .line 59
    const/16 v1, 0x100

    .line 60
    .line 61
    :cond_5
    or-int/2addr v6, v1

    .line 62
    :cond_6
    and-int/lit16 v0, p5, 0xc00

    .line 63
    .line 64
    if-nez v0, :cond_9

    .line 65
    .line 66
    and-int/lit16 v0, p5, 0x1000

    .line 67
    .line 68
    if-nez v0, :cond_7

    .line 69
    .line 70
    invoke-virtual {p4, p3}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 71
    .line 72
    .line 73
    move-result v0

    .line 74
    goto :goto_1

    .line 75
    :cond_7
    invoke-virtual {p4, p3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    :goto_1
    const/16 v1, 0x400

    .line 80
    .line 81
    if-eqz v0, :cond_8

    .line 82
    .line 83
    const/16 v1, 0x800

    .line 84
    .line 85
    :cond_8
    or-int/2addr v6, v1

    .line 86
    :cond_9
    and-int/lit16 v0, v6, 0x493

    .line 87
    .line 88
    const/4 v1, 0x0

    .line 89
    const/16 v2, 0x492

    .line 90
    .line 91
    if-eq v0, v2, :cond_a

    .line 92
    .line 93
    const/4 v1, 0x1

    .line 94
    :cond_a
    and-int/lit8 v0, v6, 0x1

    .line 95
    .line 96
    invoke-virtual {p4, v1, v0}, Lh9/bf;->C1(ZI)Z

    .line 97
    .line 98
    .line 99
    move-result v0

    .line 100
    if-eqz v0, :cond_28

    .line 101
    .line 102
    and-int/lit8 v4, v6, 0xe

    .line 103
    .line 104
    const/4 v3, 0x0

    .line 105
    const/4 v5, 0x4

    .line 106
    if-ne v4, v5, :cond_b

    .line 107
    .line 108
    const/4 v3, 0x1

    .line 109
    :cond_b
    and-int/lit16 v0, v6, 0x380

    .line 110
    .line 111
    const/16 v1, 0x100

    .line 112
    .line 113
    if-eq v0, v1, :cond_c

    .line 114
    .line 115
    and-int/lit16 v0, v6, 0x200

    .line 116
    .line 117
    const/4 v1, 0x0

    .line 118
    if-eqz v0, :cond_d

    .line 119
    .line 120
    invoke-virtual {p4, p2}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 121
    .line 122
    .line 123
    move-result v0

    .line 124
    if-eqz v0, :cond_d

    .line 125
    .line 126
    :cond_c
    const/4 v1, 0x1

    .line 127
    :cond_d
    or-int/2addr v1, v3

    .line 128
    invoke-virtual {p4}, Lh9/bf;->BV()Ljava/lang/Object;

    .line 129
    .line 130
    .line 131
    move-result-object v7

    .line 132
    sget-object v8, Lh9/l;->B:Lh9/bs;

    .line 133
    .line 134
    if-nez v1, :cond_e

    .line 135
    .line 136
    if-ne v7, v8, :cond_f

    .line 137
    .line 138
    :cond_e
    new-instance v7, Lh75/dh;

    .line 139
    .line 140
    const/4 v0, 0x1

    .line 141
    invoke-direct {v7, p0, p2, v0}, Lh75/dh;-><init>(Lcom/anthropic/claude/login/g;Lc67/bw;B)V

    .line 142
    .line 143
    .line 144
    invoke-virtual {p4, v7}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    .line 145
    .line 146
    .line 147
    :cond_f
    check-cast v7, Lp69/b;

    .line 148
    .line 149
    const/4 v0, 0x0

    .line 150
    if-ne v4, v5, :cond_10

    .line 151
    .line 152
    const/4 v0, 0x1

    .line 153
    :cond_10
    invoke-virtual {p4}, Lh9/bf;->BV()Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object v2

    .line 157
    if-nez v0, :cond_11

    .line 158
    .line 159
    if-ne v2, v8, :cond_12

    .line 160
    .line 161
    :cond_11
    new-instance v2, Lh75/dj;

    .line 162
    .line 163
    invoke-direct {v2, p0, v5}, Lh75/dj;-><init>(Lcom/anthropic/claude/login/g;B)V

    .line 164
    .line 165
    .line 166
    invoke-virtual {p4, v2}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    .line 167
    .line 168
    .line 169
    :cond_12
    check-cast v2, Lp69/g;

    .line 170
    .line 171
    move-object v0, p0

    .line 172
    move-object v3, p4

    .line 173
    const/4 v1, 0x0

    .line 174
    const/4 v5, 0x2

    .line 175
    invoke-static/range {v0 .. v5}, Lh47/d;->W(Ljava/lang/Object;Lz9/b4;Lp69/g;Lh9/m;II)V

    .line 176
    .line 177
    .line 178
    sget-object v9, Lh75/gt;->JX:Lp92/k;

    .line 179
    .line 180
    invoke-virtual {p4, v7}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 181
    .line 182
    .line 183
    move-result v3

    .line 184
    const/4 v0, 0x0

    .line 185
    const/4 v1, 0x4

    .line 186
    if-ne v4, v1, :cond_13

    .line 187
    .line 188
    const/4 v0, 0x1

    .line 189
    :cond_13
    or-int/2addr v3, v0

    .line 190
    and-int/lit16 v5, v6, 0x1c00

    .line 191
    .line 192
    const/16 v2, 0x800

    .line 193
    .line 194
    if-eq v5, v2, :cond_14

    .line 195
    .line 196
    and-int/lit16 v0, v6, 0x1000

    .line 197
    .line 198
    const/4 v1, 0x0

    .line 199
    if-eqz v0, :cond_15

    .line 200
    .line 201
    invoke-virtual {p4, p3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 202
    .line 203
    .line 204
    move-result v0

    .line 205
    if-eqz v0, :cond_15

    .line 206
    .line 207
    :cond_14
    const/4 v1, 0x1

    .line 208
    :cond_15
    or-int/2addr v1, v3

    .line 209
    invoke-virtual {p4}, Lh9/bf;->BV()Ljava/lang/Object;

    .line 210
    .line 211
    .line 212
    move-result-object v3

    .line 213
    if-nez v1, :cond_16

    .line 214
    .line 215
    if-ne v3, v8, :cond_17

    .line 216
    .line 217
    :cond_16
    new-instance v3, Le58/cz;

    .line 218
    .line 219
    const/16 v0, 0x1c

    .line 220
    .line 221
    invoke-direct {v3, v7, p0, p3, v0}, Le58/cz;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 222
    .line 223
    .line 224
    invoke-virtual {p4, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    .line 225
    .line 226
    .line 227
    :cond_17
    check-cast v3, Lp69/g;

    .line 228
    .line 229
    const/4 v0, 0x0

    .line 230
    invoke-static {v9, v3, p4, v0}, Lcom/anthropic/claude/login/f;->B(Lp92/p;Lp69/g;Lh9/m;I)V

    .line 231
    .line 232
    .line 233
    iget-object v0, p0, Lcom/anthropic/claude/login/g;->B:Ll08/j;

    .line 234
    .line 235
    invoke-static {v0}, Ll01/b;->K(Ll08/j;)Ljava/lang/Object;

    .line 236
    .line 237
    .line 238
    move-result-object v0

    .line 239
    check-cast v0, Lcom/anthropic/claude/login/LoginScreens;

    .line 240
    .line 241
    invoke-virtual {v0}, Lcom/anthropic/claude/login/LoginScreens;->D()Z

    .line 242
    .line 243
    .line 244
    move-result v0

    .line 245
    const/4 v9, 0x0

    .line 246
    if-nez v0, :cond_18

    .line 247
    .line 248
    invoke-virtual {p0}, Lcom/anthropic/claude/login/g;->C()Z

    .line 249
    .line 250
    .line 251
    move-result v0

    .line 252
    if-nez v0, :cond_18

    .line 253
    .line 254
    const v0, 0x7bc204fe

    .line 255
    .line 256
    .line 257
    invoke-virtual {p4, v0}, Lh9/bf;->CD(I)V

    .line 258
    .line 259
    .line 260
    invoke-virtual {p4, v9}, Lh9/bf;->Z(Z)V

    .line 261
    .line 262
    .line 263
    goto :goto_2

    .line 264
    :cond_18
    const v0, 0x7bbe1331

    .line 265
    .line 266
    .line 267
    invoke-virtual {p4, v0}, Lh9/bf;->CD(I)V

    .line 268
    .line 269
    .line 270
    sget-object v4, Lh75/jm;->JX:Lp92/k;

    .line 271
    .line 272
    invoke-virtual {p4, v7}, Lh9/bf;->L(Ljava/lang/Object;)Z

    .line 273
    .line 274
    .line 275
    move-result v3

    .line 276
    if-eq v5, v2, :cond_19

    .line 277
    .line 278
    and-int/lit16 v0, v6, 0x1000

    .line 279
    .line 280
    const/4 v1, 0x0

    .line 281
    if-eqz v0, :cond_1a

    .line 282
    .line 283
    invoke-virtual {p4, p3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 284
    .line 285
    .line 286
    move-result v0

    .line 287
    if-eqz v0, :cond_1a

    .line 288
    .line 289
    :cond_19
    const/4 v1, 0x1

    .line 290
    :cond_1a
    or-int/2addr v1, v3

    .line 291
    and-int/lit8 v0, v6, 0x70

    .line 292
    .line 293
    const/4 v2, 0x0

    .line 294
    const/16 v3, 0x20

    .line 295
    .line 296
    if-ne v0, v3, :cond_1b

    .line 297
    .line 298
    const/4 v2, 0x1

    .line 299
    :cond_1b
    or-int/2addr v1, v2

    .line 300
    invoke-virtual {p4}, Lh9/bf;->BV()Ljava/lang/Object;

    .line 301
    .line 302
    .line 303
    move-result-object v3

    .line 304
    if-nez v1, :cond_1c

    .line 305
    .line 306
    if-ne v3, v8, :cond_1d

    .line 307
    .line 308
    :cond_1c
    new-instance v3, Le58/cz;

    .line 309
    .line 310
    const/16 v0, 0x1d

    .line 311
    .line 312
    invoke-direct {v3, v7, p3, p1, v0}, Le58/cz;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 313
    .line 314
    .line 315
    invoke-virtual {p4, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    .line 316
    .line 317
    .line 318
    :cond_1d
    check-cast v3, Lp69/g;

    .line 319
    .line 320
    invoke-static {v4, v3, p4, v9}, Lcom/anthropic/claude/login/f;->B(Lp92/p;Lp69/g;Lh9/m;I)V

    .line 321
    .line 322
    .line 323
    invoke-virtual {p4, v9}, Lh9/bf;->Z(Z)V

    .line 324
    .line 325
    .line 326
    :goto_2
    const v0, 0x7bc4316b    # 2.037385E36f

    .line 327
    .line 328
    .line 329
    invoke-virtual {p4, v0}, Lh9/bf;->CD(I)V

    .line 330
    .line 331
    .line 332
    invoke-virtual {p4}, Lh9/bf;->BV()Ljava/lang/Object;

    .line 333
    .line 334
    .line 335
    move-result-object v3

    .line 336
    if-ne v3, v8, :cond_1e

    .line 337
    .line 338
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 339
    .line 340
    invoke-static {v0}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    .line 341
    .line 342
    .line 343
    move-result-object v3

    .line 344
    invoke-virtual {p4, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    .line 345
    .line 346
    .line 347
    :cond_1e
    check-cast v3, Lh9/c6;

    .line 348
    .line 349
    invoke-virtual {p4}, Lh9/bf;->BV()Ljava/lang/Object;

    .line 350
    .line 351
    .line 352
    move-result-object v4

    .line 353
    if-ne v4, v8, :cond_1f

    .line 354
    .line 355
    new-instance v4, Lh48/cb;

    .line 356
    .line 357
    const/4 v0, 0x2

    .line 358
    invoke-direct {v4, v3, v9, v0}, Lh48/cb;-><init>(Ljava/lang/Object;Lp58/f;B)V

    .line 359
    .line 360
    .line 361
    invoke-virtual {p4, v4}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    .line 362
    .line 363
    .line 364
    :cond_1f
    check-cast v4, Lp69/g;

    .line 365
    .line 366
    sget-object v0, Ll56/d;->CJ:Ll56/d;

    .line 367
    .line 368
    const/4 v1, 0x6

    .line 369
    invoke-static {v0, v4, p4, v1, v9}, Ll01/m;->F(Ll56/d;Lp69/g;Lh9/m;II)V

    .line 370
    .line 371
    .line 372
    and-int/lit8 v0, v6, 0x70

    .line 373
    .line 374
    const/4 v1, 0x0

    .line 375
    const/16 v2, 0x20

    .line 376
    .line 377
    if-ne v0, v2, :cond_20

    .line 378
    .line 379
    const/4 v1, 0x1

    .line 380
    :cond_20
    invoke-virtual {p4}, Lh9/bf;->BV()Ljava/lang/Object;

    .line 381
    .line 382
    .line 383
    move-result-object v4

    .line 384
    if-nez v1, :cond_21

    .line 385
    .line 386
    if-ne v4, v8, :cond_22

    .line 387
    .line 388
    :cond_21
    new-instance v4, Lc62/bh;

    .line 389
    .line 390
    const/16 v0, 0xb

    .line 391
    .line 392
    invoke-direct {v4, p1, v3, v9, v0}, Lc62/bh;-><init>(Ljava/lang/Object;Ljava/lang/Object;Lp58/f;B)V

    .line 393
    .line 394
    .line 395
    invoke-virtual {p4, v4}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    .line 396
    .line 397
    .line 398
    :cond_22
    check-cast v4, Lp69/g;

    .line 399
    .line 400
    invoke-static {v4, p4, v9}, Ll01/m;->G(Lp69/g;Lh9/m;I)V

    .line 401
    .line 402
    .line 403
    invoke-virtual {p4, v9}, Lh9/bf;->Z(Z)V

    .line 404
    .line 405
    .line 406
    invoke-virtual {p0}, Lcom/anthropic/claude/login/g;->C()Z

    .line 407
    .line 408
    .line 409
    move-result v0

    .line 410
    if-eqz v0, :cond_27

    .line 411
    .line 412
    const v0, 0x7bcb374c

    .line 413
    .line 414
    .line 415
    invoke-virtual {p4, v0}, Lh9/bf;->CD(I)V

    .line 416
    .line 417
    .line 418
    const/16 v0, 0x800

    .line 419
    .line 420
    if-eq v5, v0, :cond_23

    .line 421
    .line 422
    and-int/lit16 v0, v6, 0x1000

    .line 423
    .line 424
    const/4 v1, 0x0

    .line 425
    if-eqz v0, :cond_24

    .line 426
    .line 427
    invoke-virtual {p4, p3}, Lh9/bf;->N(Ljava/lang/Object;)Z

    .line 428
    .line 429
    .line 430
    move-result v0

    .line 431
    if-eqz v0, :cond_24

    .line 432
    .line 433
    :cond_23
    const/4 v1, 0x1

    .line 434
    :cond_24
    invoke-virtual {p4}, Lh9/bf;->BV()Ljava/lang/Object;

    .line 435
    .line 436
    .line 437
    move-result-object v3

    .line 438
    if-nez v1, :cond_25

    .line 439
    .line 440
    if-ne v3, v8, :cond_26

    .line 441
    .line 442
    :cond_25
    new-instance v3, Ld48/c6;

    .line 443
    .line 444
    const/4 v0, 0x4

    .line 445
    invoke-direct {v3, p3, v0}, Ld48/c6;-><init>(Lc68/b1;B)V

    .line 446
    .line 447
    .line 448
    invoke-virtual {p4, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    .line 449
    .line 450
    .line 451
    :cond_26
    check-cast v3, Lp69/g;

    .line 452
    .line 453
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    .line 454
    .line 455
    invoke-static {v0, v3, p4}, Lh9/j;->J(Ljava/lang/Object;Lp69/g;Lh9/m;)V

    .line 456
    .line 457
    .line 458
    invoke-virtual {p4, v9}, Lh9/bf;->Z(Z)V

    .line 459
    .line 460
    .line 461
    goto :goto_3

    .line 462
    :cond_27
    const v0, 0x7bcfb3fe

    .line 463
    .line 464
    .line 465
    invoke-virtual {p4, v0}, Lh9/bf;->CD(I)V

    .line 466
    .line 467
    .line 468
    invoke-virtual {p4, v9}, Lh9/bf;->Z(Z)V

    .line 469
    .line 470
    .line 471
    goto :goto_3

    .line 472
    :cond_28
    invoke-virtual {p4}, Lh9/bf;->C4()V

    .line 473
    .line 474
    .line 475
    :goto_3
    invoke-virtual {p4}, Lh9/bf;->B5()Lh9/ct;

    .line 476
    .line 477
    .line 478
    move-result-object v8

    .line 479
    if-eqz v8, :cond_29

    .line 480
    .line 481
    new-instance v0, Ld37/dd;

    .line 482
    .line 483
    move-object v1, p0

    .line 484
    move-object v2, p1

    .line 485
    move-object v3, p2

    .line 486
    move-object v4, p3

    .line 487
    move v6, p5

    .line 488
    const/4 v5, 0x0

    .line 489
    const/16 v7, 0x1b

    .line 490
    .line 491
    invoke-direct/range {v0 .. v7}, Ld37/dd;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;ZIB)V

    .line 492
    .line 493
    .line 494
    iput-object v0, v8, Lh9/ct;->F:Lp69/j;

    .line 495
    .line 496
    :cond_29
    return-void
.end method

.method public static final K(Lh75/lp;ZLh75/gv;Lh9/m;I)Lcom/anthropic/claude/login/g;
    .locals 9

    and-int/lit8 v0, p4, 0x1

    if-eqz v0, :cond_0

    const/4 p0, 0x0

    :cond_0
    and-int/lit8 v0, p4, 0x2

    if-eqz v0, :cond_1

    const/4 p1, 0x0

    :cond_1
    and-int/lit8 v0, p4, 0x4

    if-eqz v0, :cond_2

    const/4 p2, 0x0

    :cond_2
    move-object v0, p3

    check-cast v0, Lh9/bf;

    invoke-virtual {v0, p1}, Lh9/bf;->M(Z)Z

    move-result v3

    const/4 v0, -0x1

    if-eqz p0, :cond_3

    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    :cond_3
    move-object v1, p3

    check-cast v1, Lh9/bf;

    invoke-virtual {v1, v0}, Lh9/bf;->J(I)Z

    move-result v0

    or-int/2addr v0, v3

    move-object v1, p3

    check-cast v1, Lh9/bf;

    invoke-virtual {v1, p2}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    check-cast p3, Lh9/bf;

    invoke-virtual {p3}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v5

    sget-object v7, Lh9/l;->B:Lh9/bs;

    if-nez v0, :cond_4

    if-ne v5, v7, :cond_5

    :cond_4
    new-instance v5, Lb79/g;

    const/16 v0, 0xf

    invoke-direct {v5, p1, p0, p2, v0}, Lb79/g;-><init>(ZLjava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {p3, v5}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_5
    check-cast v5, Lp69/b;

    const-class v0, Lcom/anthropic/claude/login/LoginScreens;

    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v0

    invoke-static {v0}, Ll01/b;->L(Lp70/h;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p3}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v7, :cond_6

    sget-object v2, Lh75/dz;->CG:Lh75/dz;

    invoke-virtual {p3, v2}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_6
    check-cast v2, Lp69/b;

    move-object v6, p3

    const/4 v1, 0x1

    const/4 v3, 0x0

    const/4 v4, 0x0

    invoke-static/range {v0 .. v6}, Lk28/b;->BK(Ljava/lang/Object;ZLp69/b;Lp69/b;Ljava/lang/Object;Lp69/b;Lh9/m;)Ll08/j;

    move-result-object v8

    const/16 v2, 0x180

    invoke-static {v8, v3, p3, v2, v1}, Li36/bj;->V(Ll08/j;Lp69/g;Lh9/m;II)V

    invoke-virtual {p3}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v5

    if-ne v5, v7, :cond_7

    new-instance v5, Lh48/fg;

    const/16 v0, 0xe

    invoke-direct {v5, v0}, Lh48/fg;-><init>(B)V

    invoke-virtual {p3, v5}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_7
    check-cast v5, Lp69/b;

    const-class v0, Lcom/anthropic/claude/login/OverlayScreens;

    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v0

    invoke-static {v0}, Ll01/b;->L(Lp70/h;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p3}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v7, :cond_8

    sget-object v2, Lh75/dz;->CH:Lh75/dz;

    invoke-virtual {p3, v2}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_8
    check-cast v2, Lp69/b;

    invoke-static/range {v0 .. v6}, Lk28/b;->BK(Ljava/lang/Object;ZLp69/b;Lp69/b;Ljava/lang/Object;Lp69/b;Lh9/m;)Ll08/j;

    move-result-object v4

    const/4 v0, 0x3

    invoke-static {v4, v3, p3, v3, v0}, Li36/bj;->V(Ll08/j;Lp69/g;Lh9/m;II)V

    invoke-virtual {p3, v8}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {p3, v4}, Lh9/bf;->L(Ljava/lang/Object;)Z

    move-result v1

    or-int/2addr v0, v1

    invoke-virtual {p3}, Lh9/bf;->BV()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_9

    if-ne v3, v7, :cond_a

    :cond_9
    new-instance v3, Lcom/anthropic/claude/login/g;

    invoke-direct {v3, v8, v4}, Lcom/anthropic/claude/login/g;-><init>(Ll08/j;Ll08/j;)V

    invoke-virtual {p3, v3}, Lh9/bf;->CQ(Ljava/lang/Object;)V

    :cond_a
    check-cast v3, Lcom/anthropic/claude/login/g;

    return-object v3
.end method

.method public static final L(Lh9/bf;)Z
    .locals 1

    sget-object v0, Lh75/fk;->B:Lh9/b7;

    invoke-virtual {p0, v0}, Lh9/bf;->Q(Lh9/cr;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lh75/fj;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const v0, -0x184aad35

    invoke-virtual {p0, v0}, Lh9/bf;->CD(I)V

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Lh9/bf;->Z(Z)V

    return v0
.end method
