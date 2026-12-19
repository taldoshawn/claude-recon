.class public final Lcom/anthropic/claude/app/main/l;
.super Lg51/g;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public CJ:Ld47/cv;

.field public CK:Lp69/b;

.field public CL:Ljava/lang/String;

.field public CM:Ljava/lang/String;

.field public CN:Lc78/j;

.field public CP:I

.field public JX:I

.field public JZ:J

.field public K0:B

.field public final synthetic K1:Ld47/ct;

.field public final synthetic K2:Lcom/anthropic/claude/app/main/MainAppScreens;

.field public final synthetic K3:Lg62/c;

.field public final synthetic K4:Lg67/l;

.field public final synthetic K5:Lk64/n;

.field public final synthetic K6:Ljava/util/List;

.field public final synthetic K7:Lg56/d;

.field public final synthetic K8:Lg53/m;

.field public final synthetic K9:Ld45/d;

.field public final synthetic KB:Ld38/f9;

.field public final synthetic KC:Ld48/x;

.field public final synthetic KD:Ld38/g9;

.field public final synthetic KF:Ld47/l;

.field public final synthetic KG:Lp69/g;

.field public final synthetic KH:Lh80/b1;

.field public final synthetic KJ:Lg56/b9;

.field public final synthetic KK:Ll08/j;

.field public final synthetic KL:Li36/b7;

.field public final synthetic KM:Lh75/jw;

.field public final synthetic KN:Ld45/g;

.field public final synthetic KP:Lg67/w;


# direct methods
.method public constructor <init>(Ld47/ct;Lcom/anthropic/claude/app/main/MainAppScreens;Lg62/c;Lg67/l;Lk64/n;Ljava/util/List;Lg56/d;Lg53/m;Ld45/d;Ld38/f9;Ld48/x;Ld38/g9;Ld47/l;Lp69/g;Lh80/b1;Lg56/b9;Ll08/j;Li36/b7;Lh75/jw;Ld45/g;Lg67/w;)V
    .locals 0

    iput-object p1, p0, Lcom/anthropic/claude/app/main/l;->K1:Ld47/ct;

    iput-object p2, p0, Lcom/anthropic/claude/app/main/l;->K2:Lcom/anthropic/claude/app/main/MainAppScreens;

    iput-object p3, p0, Lcom/anthropic/claude/app/main/l;->K3:Lg62/c;

    iput-object p4, p0, Lcom/anthropic/claude/app/main/l;->K4:Lg67/l;

    iput-object p5, p0, Lcom/anthropic/claude/app/main/l;->K5:Lk64/n;

    iput-object p6, p0, Lcom/anthropic/claude/app/main/l;->K6:Ljava/util/List;

    iput-object p7, p0, Lcom/anthropic/claude/app/main/l;->K7:Lg56/d;

    iput-object p8, p0, Lcom/anthropic/claude/app/main/l;->K8:Lg53/m;

    iput-object p9, p0, Lcom/anthropic/claude/app/main/l;->K9:Ld45/d;

    iput-object p10, p0, Lcom/anthropic/claude/app/main/l;->KB:Ld38/f9;

    iput-object p11, p0, Lcom/anthropic/claude/app/main/l;->KC:Ld48/x;

    iput-object p12, p0, Lcom/anthropic/claude/app/main/l;->KD:Ld38/g9;

    iput-object p13, p0, Lcom/anthropic/claude/app/main/l;->KF:Ld47/l;

    iput-object p14, p0, Lcom/anthropic/claude/app/main/l;->KG:Lp69/g;

    iput-object p15, p0, Lcom/anthropic/claude/app/main/l;->KH:Lh80/b1;

    move-object/from16 p1, p16

    iput-object p1, p0, Lcom/anthropic/claude/app/main/l;->KJ:Lg56/b9;

    move-object/from16 p1, p17

    iput-object p1, p0, Lcom/anthropic/claude/app/main/l;->KK:Ll08/j;

    move-object/from16 p1, p18

    iput-object p1, p0, Lcom/anthropic/claude/app/main/l;->KL:Li36/b7;

    move-object/from16 p1, p19

    iput-object p1, p0, Lcom/anthropic/claude/app/main/l;->KM:Lh75/jw;

    move-object/from16 p1, p20

    iput-object p1, p0, Lcom/anthropic/claude/app/main/l;->KN:Ld45/g;

    move-object/from16 p1, p21

    iput-object p1, p0, Lcom/anthropic/claude/app/main/l;->KP:Lg67/w;

    const/4 p1, 0x2

    const/4 p2, 0x0

    invoke-direct {p0, p1, p2}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method

.method public static final K(Lh80/b1;Lg67/j;Lg56/b9;ZLp69/b;Lk64/n;)Z
    .locals 7

    invoke-virtual {p1}, Lg67/j;->VD()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lh80/b1;->D(Ljava/lang/String;)Lh80/b0;

    move-result-object p0

    iget-boolean v0, p0, Lh80/b0;->C:Z

    const/4 v1, 0x0

    if-nez v0, :cond_0

    invoke-virtual {p2}, Lg56/b9;->BT()Ljava/util/LinkedHashSet;

    move-result-object p2

    invoke-virtual {p1}, Lg67/j;->VD()Ljava/lang/String;

    move-result-object p1

    invoke-static {p2, p1}, Lz7/d;->B6(Ljava/util/LinkedHashSet;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    return v1

    :cond_0
    sget-object v0, Lg59/b1;->B:Lg59/b1;

    new-array v0, v1, [Lg59/b2;

    const-string v1, "Log"

    const-string v2, "Ignoring a switch to an account that is signed out or being signed out"

    invoke-static {v2, v0, v1}, Lg59/b1;->C(Ljava/lang/String;[Lg59/b2;Ljava/lang/String;)V

    if-eqz p3, :cond_2

    invoke-interface {p4}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    move-object v0, p5

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    if-eqz v1, :cond_1

    invoke-static {v1}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2

    const v1, 0x7f1413aa

    const/16 v6, 0x1c

    invoke-static/range {v0 .. v6}, Lj78/cf;->CK(Lk64/n;ILjava/util/List;Lk64/k;Lk64/l;ZI)V

    goto :goto_0

    :cond_1
    const v1, 0x7f1413ab

    const/4 v2, 0x0

    const/16 v6, 0x1e

    invoke-static/range {v0 .. v6}, Lj78/cf;->CK(Lk64/n;ILjava/util/List;Lk64/k;Lk64/l;ZI)V

    :cond_2
    :goto_0
    const/4 v0, 0x1

    return v0
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 37

    move-object/from16 v8, p0

    iget-object v0, v8, Lcom/anthropic/claude/app/main/l;->KD:Ld38/g9;

    move-object/from16 v34, v0

    iget-object v15, v8, Lg51/g;->CH:Ljava/lang/Object;

    check-cast v15, Lg67/j;

    iget-byte v3, v8, Lcom/anthropic/claude/app/main/l;->K0:B

    iget-object v0, v8, Lcom/anthropic/claude/app/main/l;->KK:Ll08/j;

    move-object/from16 v23, v0

    const-string v35, "Log"

    iget-object v0, v8, Lcom/anthropic/claude/app/main/l;->KH:Lh80/b1;

    iget-object v1, v8, Lcom/anthropic/claude/app/main/l;->K5:Lk64/n;

    move-object/from16 v36, v1

    iget-object v1, v8, Lcom/anthropic/claude/app/main/l;->K8:Lg53/m;

    move-object/from16 v31, v1

    iget-object v4, v8, Lcom/anthropic/claude/app/main/l;->K7:Lg56/d;

    move-object/from16 v32, v4

    sget-object v33, Lp51/b2;->B:Lp51/b2;

    iget-object v12, v8, Lcom/anthropic/claude/app/main/l;->K4:Lg67/l;

    iget-object v1, v8, Lcom/anthropic/claude/app/main/l;->K2:Lcom/anthropic/claude/app/main/MainAppScreens;

    move-object/from16 v24, v1

    iget-object v10, v8, Lcom/anthropic/claude/app/main/l;->K1:Ld47/ct;

    sget-object v30, Lp59/b;->CF:Lp59/b;

    if-eqz v3, :cond_2

    const/4 v1, 0x1

    if-eq v3, v1, :cond_1

    const/4 v1, 0x2

    if-ne v3, v1, :cond_0

    iget-wide v6, v8, Lcom/anthropic/claude/app/main/l;->JZ:J

    iget v3, v8, Lcom/anthropic/claude/app/main/l;->JX:I

    iget v4, v8, Lcom/anthropic/claude/app/main/l;->CP:I

    iget-object v5, v8, Lcom/anthropic/claude/app/main/l;->CN:Lc78/j;

    iget-object v11, v8, Lcom/anthropic/claude/app/main/l;->CM:Ljava/lang/String;

    iget-object v13, v8, Lcom/anthropic/claude/app/main/l;->CL:Ljava/lang/String;

    iget-object v14, v8, Lcom/anthropic/claude/app/main/l;->CK:Lp69/b;

    iget-object v9, v8, Lcom/anthropic/claude/app/main/l;->CJ:Ld47/cv;

    :try_start_0
    invoke-static/range {p1 .. p1}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_4

    :catchall_0
    move-exception v16

    goto/16 :goto_8

    :cond_0
    invoke-static/range {p1 .. p1}, Le8/l;->B1(Ljava/lang/Object;)Lkotlin/KotlinNothingValueException;

    move-result-object v0

    throw v0

    :cond_1
    iget-wide v6, v8, Lcom/anthropic/claude/app/main/l;->JZ:J

    iget v3, v8, Lcom/anthropic/claude/app/main/l;->JX:I

    iget v4, v8, Lcom/anthropic/claude/app/main/l;->CP:I

    iget-object v11, v8, Lcom/anthropic/claude/app/main/l;->CM:Ljava/lang/String;

    iget-object v13, v8, Lcom/anthropic/claude/app/main/l;->CL:Ljava/lang/String;

    iget-object v14, v8, Lcom/anthropic/claude/app/main/l;->CK:Lp69/b;

    iget-object v9, v8, Lcom/anthropic/claude/app/main/l;->CJ:Ld47/cv;

    :try_start_1
    invoke-static/range {p1 .. p1}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto/16 :goto_2

    :cond_2
    invoke-static/range {p1 .. p1}, Lp51/j;->F(Ljava/lang/Object;)V

    if-eqz v15, :cond_1b

    new-instance v9, Ld47/cv;

    invoke-direct {v9}, Ld47/cv;-><init>()V

    iget-object v1, v10, Ld47/ct;->D:Ld47/cw;

    if-eqz v1, :cond_3

    iput-object v9, v1, Ld47/cw;->G:Ld47/cv;

    :cond_3
    :try_start_2
    invoke-virtual {v15}, Lg67/j;->VD()Ljava/lang/String;

    move-result-object v1

    move-object/from16 v2, v24

    check-cast v2, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;

    iget-object v2, v2, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;->B:Ljava/lang/String;

    invoke-static {v1, v2}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_18

    if-eqz v1, :cond_4

    invoke-virtual {v10, v9}, Ld47/ct;->D(Ld47/cv;)V

    return-object v33

    :cond_4
    :try_start_3
    invoke-virtual {v15}, Lg67/j;->B39()Lg67/k;

    move-result-object v1

    sget-object v2, Lg67/k;->CH:Lg67/k;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_18

    const/4 v3, 0x0

    if-eq v1, v2, :cond_5

    const/4 v3, 0x1

    :cond_5
    :try_start_4
    new-instance v14, Lb00/b;

    const/16 v1, 0x1c

    invoke-direct {v14, v4, v15, v1}, Lb00/b;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_17

    :try_start_5
    iget-object v2, v8, Lcom/anthropic/claude/app/main/l;->KJ:Lg56/b9;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_16

    :try_start_6
    iget-object v5, v8, Lcom/anthropic/claude/app/main/l;->K5:Lk64/n;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_15

    move-object v1, v15

    move-object v4, v14

    :try_start_7
    invoke-static/range {v0 .. v5}, Lcom/anthropic/claude/app/main/l;->K(Lh80/b1;Lg67/j;Lg56/b9;ZLp69/b;Lk64/n;)Z

    move-result v1
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_14

    if-eqz v1, :cond_6

    invoke-virtual {v10, v9}, Ld47/ct;->D(Ld47/cv;)V

    return-object v33

    :cond_6
    :try_start_8
    iget-object v1, v8, Lcom/anthropic/claude/app/main/l;->K3:Lg62/c;
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_14

    :try_start_9
    invoke-interface {v1}, Lg62/c;->B()J

    move-result-wide v6
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_13

    :try_start_a
    iget-object v1, v12, Lg67/l;->B:Lh9/cf;

    invoke-virtual {v1}, Lh9/cf;->N()I

    move-result v1
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_12

    add-int/lit8 v1, v1, 0x1

    :try_start_b
    iget-object v2, v12, Lg67/l;->B:Lh9/cf;

    invoke-virtual {v2, v1}, Lh9/cf;->P(I)V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_11

    const/4 v4, 0x1

    :try_start_c
    sget-object v1, Lg59/b1;->B:Lg59/b1;

    const-string v1, "Switching account"

    const/4 v2, 0x0

    new-array v2, v2, [Lg59/b2;

    move-object/from16 v5, v35

    invoke-static {v1, v2, v5}, Lg59/b1;->C(Ljava/lang/String;[Lg59/b2;Ljava/lang/String;)V
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_f

    if-eqz v3, :cond_8

    :try_start_d
    invoke-interface/range {v36 .. v36}, Lk64/n;->F()Lk64/n;

    move-result-object v16

    invoke-virtual {v14}, Lb00/b;->invoke()Ljava/lang/Object;

    move-result-object v17

    check-cast v17, Ljava/lang/String;

    if-nez v17, :cond_7

    invoke-virtual {v15}, Lg67/j;->VD()Ljava/lang/String;

    move-result-object v17

    goto :goto_0

    :catchall_1
    move-exception v16

    goto/16 :goto_8

    :cond_7
    :goto_0
    invoke-static/range {v17 .. v17}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v18

    const v17, 0x7f1413b2

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0xc

    invoke-static/range {v16 .. v22}, Lj78/cf;->CK(Lk64/n;ILjava/util/List;Lk64/k;Lk64/l;ZI)V
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_1

    :cond_8
    :try_start_e
    iget-object v1, v8, Lcom/anthropic/claude/app/main/l;->K6:Ljava/util/List;

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :goto_1
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v1
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_f

    if-eqz v1, :cond_9

    :try_start_f
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lh80/bb;

    move-object/from16 v1, v24

    check-cast v1, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;

    iget-object v1, v1, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;->B:Ljava/lang/String;

    check-cast v5, Ld54/hl;

    iget-object v2, v5, Ld54/hl;->B:Ld89/ln;

    invoke-virtual {v2, v1}, Ld89/ln;->B(Ljava/lang/String;)V
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_1

    goto :goto_1

    :cond_9
    :try_start_10
    invoke-virtual {v15}, Lg67/j;->KV()Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v15}, Lg67/j;->VD()Ljava/lang/String;

    move-result-object v1
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_f

    move-object/from16 v2, v32

    :try_start_11
    check-cast v2, Lg56/bb;

    invoke-virtual {v2, v1}, Lg56/bb;->B(Ljava/lang/String;)Lg56/c;

    move-result-object v1
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_10

    :try_start_12
    invoke-virtual {v1}, Lg56/c;->D()Ljava/lang/String;

    move-result-object v11
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_f

    const/4 v5, 0x0

    if-eqz v13, :cond_a

    if-eqz v11, :cond_a

    :try_start_13
    invoke-virtual {v13, v11}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_a

    invoke-virtual {v15}, Lg67/j;->VD()Ljava/lang/String;

    move-result-object v5

    iput-object v15, v8, Lg51/g;->CH:Ljava/lang/Object;

    iput-object v9, v8, Lcom/anthropic/claude/app/main/l;->CJ:Ld47/cv;

    iput-object v14, v8, Lcom/anthropic/claude/app/main/l;->CK:Lp69/b;

    iput-object v13, v8, Lcom/anthropic/claude/app/main/l;->CL:Ljava/lang/String;

    iput-object v11, v8, Lcom/anthropic/claude/app/main/l;->CM:Ljava/lang/String;
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_4

    :try_start_14
    iput v4, v8, Lcom/anthropic/claude/app/main/l;->CP:I

    iput v3, v8, Lcom/anthropic/claude/app/main/l;->JX:I

    iput-wide v6, v8, Lcom/anthropic/claude/app/main/l;->JZ:J

    iput-byte v4, v8, Lcom/anthropic/claude/app/main/l;->K0:B

    new-instance v1, Ld47/f;

    const/4 v2, 0x0

    invoke-direct {v1, v8, v2}, Ld47/f;-><init>(Lp58/f;B)V

    move-object/from16 v2, v31

    invoke-static {v2, v5, v11, v1}, Lcom/anthropic/claude/app/main/h;->K(Lg53/m;Ljava/lang/String;Ljava/lang/String;Ld47/f;)Ljava/lang/Object;

    move-result-object p1
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_3

    move-object/from16 v1, p1

    move-object/from16 v2, v30

    if-eq v1, v2, :cond_b

    :goto_2
    move-object/from16 v5, p1

    :try_start_15
    check-cast v5, Lc78/j;
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_2

    goto :goto_3

    :catchall_2
    move-exception v16

    goto/16 :goto_8

    :catchall_3
    move-exception v16

    goto/16 :goto_8

    :catchall_4
    move-exception v16

    goto/16 :goto_8

    :cond_a
    :goto_3
    :try_start_16
    new-instance v16, Ld47/c6;
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_e

    :try_start_17
    iget-object v1, v8, Lcom/anthropic/claude/app/main/l;->K8:Lg53/m;

    move-object/from16 v19, v1

    iget-object v1, v8, Lcom/anthropic/claude/app/main/l;->K9:Ld45/d;

    move-object/from16 v20, v1

    iget-object v1, v8, Lcom/anthropic/claude/app/main/l;->KL:Li36/b7;
    :try_end_17
    .catchall {:try_start_17 .. :try_end_17} :catchall_d

    move-object/from16 v25, v1

    :try_start_18
    iget-object v1, v8, Lcom/anthropic/claude/app/main/l;->K1:Ld47/ct;

    move-object/from16 v26, v1

    iget-object v1, v8, Lcom/anthropic/claude/app/main/l;->K7:Lg56/d;

    move-object/from16 v27, v1

    iget-object v1, v8, Lcom/anthropic/claude/app/main/l;->K4:Lg67/l;

    move-object/from16 v28, v1

    iget-object v1, v8, Lcom/anthropic/claude/app/main/l;->KM:Lh75/jw;
    :try_end_18
    .catchall {:try_start_18 .. :try_end_18} :catchall_c

    move-object/from16 v29, v1

    move-object/from16 v17, v15

    move-object/from16 v18, v14

    move-wide/from16 v21, v6

    :try_start_19
    invoke-direct/range {v16 .. v29}, Ld47/c6;-><init>(Lg67/j;Lp69/b;Lg53/m;Ld45/d;JLl08/j;Lcom/anthropic/claude/app/main/MainAppScreens;Li36/b7;Ld47/ct;Lg56/d;Lg67/l;Lh75/jw;)V

    iput-object v15, v8, Lg51/g;->CH:Ljava/lang/Object;

    iput-object v9, v8, Lcom/anthropic/claude/app/main/l;->CJ:Ld47/cv;

    iput-object v14, v8, Lcom/anthropic/claude/app/main/l;->CK:Lp69/b;

    iput-object v13, v8, Lcom/anthropic/claude/app/main/l;->CL:Ljava/lang/String;

    iput-object v11, v8, Lcom/anthropic/claude/app/main/l;->CM:Ljava/lang/String;

    iput-object v5, v8, Lcom/anthropic/claude/app/main/l;->CN:Lc78/j;
    :try_end_19
    .catchall {:try_start_19 .. :try_end_19} :catchall_b

    :try_start_1a
    iput v4, v8, Lcom/anthropic/claude/app/main/l;->CP:I

    iput v3, v8, Lcom/anthropic/claude/app/main/l;->JX:I

    iput-wide v6, v8, Lcom/anthropic/claude/app/main/l;->JZ:J

    const/4 v1, 0x2

    iput-byte v1, v8, Lcom/anthropic/claude/app/main/l;->K0:B

    move-object/from16 v1, v16

    invoke-static {v1, v8}, Lp90/b9;->T(Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1a
    .catchall {:try_start_1a .. :try_end_1a} :catchall_a

    move-object/from16 v1, p1

    move-object/from16 v2, v30

    if-ne v1, v2, :cond_c

    :cond_b
    return-object v30

    :cond_c
    :goto_4
    :try_start_1b
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual/range {p1 .. p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-nez v1, :cond_18

    iget-object v1, v8, Lcom/anthropic/claude/app/main/l;->KJ:Lg56/b9;

    move-object/from16 v16, v1

    const/16 v17, 0x0

    if-eqz v3, :cond_d

    const/16 v17, 0x1

    :cond_d
    iget-object v1, v8, Lcom/anthropic/claude/app/main/l;->K5:Lk64/n;

    move-object/from16 v19, v1

    move-object/from16 v18, v14

    move-object v14, v0

    invoke-static/range {v14 .. v19}, Lcom/anthropic/claude/app/main/l;->K(Lh80/b1;Lg67/j;Lg56/b9;ZLp69/b;Lk64/n;)Z

    move-result v0

    if-nez v0, :cond_18

    iget-object v0, v8, Lcom/anthropic/claude/app/main/l;->K9:Ld45/d;

    invoke-virtual {v15}, Lg67/j;->VD()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v15}, Lg67/j;->B39()Lg67/k;

    move-result-object v2

    invoke-virtual {v0, v1, v2, v6, v7}, Ld45/d;->B(Ljava/lang/String;Lg67/k;J)V
    :try_end_1b
    .catchall {:try_start_1b .. :try_end_1b} :catchall_9

    :try_start_1c
    iget-object v0, v10, Ld47/ct;->C:Ld47/bx;

    invoke-virtual {v0}, Ld47/bx;->invoke()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ld47/d7;

    if-eqz v3, :cond_e

    iget-object v6, v10, Ld47/ct;->B:Ld47/cx;

    iget-object v3, v3, Ld47/d7;->JX:Ljava/lang/String;

    iget-object v14, v6, Ld47/cx;->D:Ljava/util/LinkedHashMap;

    new-instance v7, Lk32/c;

    invoke-direct {v7, v3}, Lk32/c;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v3}, Ld47/cx;->B(Ljava/lang/String;)I

    move-result v0

    add-int/lit8 v0, v0, 0x1

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-interface {v14, v7, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1c
    .catchall {:try_start_1c .. :try_end_1c} :catchall_8

    :cond_e
    :try_start_1d
    iget-object v0, v8, Lcom/anthropic/claude/app/main/l;->KB:Ld38/f9;
    :try_end_1d
    .catchall {:try_start_1d .. :try_end_1d} :catchall_6

    :try_start_1e
    check-cast v0, Ld38/fw;

    invoke-virtual {v0}, Ld38/fw;->G()Ljava/util/Set;

    move-result-object v3
    :try_end_1e
    .catchall {:try_start_1e .. :try_end_1e} :catchall_7

    :try_start_1f
    check-cast v3, Ljava/lang/Iterable;

    instance-of v0, v3, Ljava/util/Collection;
    :try_end_1f
    .catchall {:try_start_1f .. :try_end_1f} :catchall_6

    move-object/from16 v2, v31

    if-eqz v0, :cond_f

    move-object v0, v3

    :try_start_20
    check-cast v0, Ljava/util/Collection;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0
    :try_end_20
    .catchall {:try_start_20 .. :try_end_20} :catchall_5

    if-eqz v0, :cond_f

    goto :goto_5

    :catchall_5
    move-exception v16

    goto/16 :goto_8

    :cond_f
    :try_start_21
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :cond_10
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0
    :try_end_21
    .catchall {:try_start_21 .. :try_end_21} :catchall_6

    if-eqz v0, :cond_11

    :try_start_22
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lk32/dg;

    iget-object v0, v0, Lk32/dg;->B:Ljava/lang/String;

    move-object/from16 v1, v24

    check-cast v1, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;

    iget-object v1, v1, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;->B:Ljava/lang/String;

    invoke-virtual {v2, v1, v0}, Lg53/m;->B0(Ljava/lang/String;Ljava/lang/String;)Ljava/util/LinkedHashSet;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_10

    iget-object v0, v8, Lcom/anthropic/claude/app/main/l;->KC:Ld48/x;

    move-object/from16 v1, v24

    check-cast v1, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;

    iget-object v1, v1, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;->B:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ld48/x;->L(Ljava/lang/String;)V
    :try_end_22
    .catchall {:try_start_22 .. :try_end_22} :catchall_5

    :cond_11
    :goto_5
    :try_start_23
    invoke-virtual {v15}, Lg67/j;->VD()Ljava/lang/String;

    move-result-object v0

    move-object/from16 v1, v32

    move-object/from16 v7, v34

    invoke-static {v1, v0, v7}, Lcom/anthropic/claude/app/main/h;->H(Lg56/d;Ljava/lang/String;Ld38/g9;)Ljava/lang/String;

    move-result-object v3
    :try_end_23
    .catchall {:try_start_23 .. :try_end_23} :catchall_6

    const/4 v6, 0x0

    if-eqz v13, :cond_13

    if-eqz v5, :cond_13

    if-eqz v3, :cond_13

    const/4 v0, 0x0

    if-eqz v11, :cond_12

    :try_start_24
    invoke-virtual {v3, v11}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    :cond_12
    if-eqz v0, :cond_13

    invoke-static {v2, v13, v3, v5}, Lcom/anthropic/claude/app/main/h;->J(Lg53/m;Ljava/lang/String;Ljava/lang/String;Lc78/j;)Lc78/ds;

    move-result-object v6

    :cond_13
    const/4 v2, 0x0

    if-eqz v6, :cond_14

    sget-object v0, Lg59/b1;->B:Lg59/b1;

    const-string v0, "The account switch opens the tapped organization at once"

    new-array v1, v2, [Lg59/b2;

    move-object/from16 v5, v35

    invoke-static {v0, v1, v5}, Lg59/b1;->C(Ljava/lang/String;[Lg59/b2;Ljava/lang/String;)V

    invoke-interface/range {v36 .. v36}, Lk64/n;->F()Lk64/n;

    move-result-object v0

    const v1, 0x7f1413b3

    invoke-static {v6, v1}, Li94/c2;->BD(Lc78/ds;I)Lk64/h;

    move-result-object v1

    const/4 v5, 0x6

    invoke-static {v0, v1, v2, v5}, Lk64/n;->C(Lk64/n;Lj77/w;ZI)V

    invoke-virtual {v15}, Lg67/j;->VD()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v7, v0}, Ld38/g9;->B(Ljava/lang/String;)V

    :cond_14
    if-eqz v6, :cond_15

    iget-object v3, v6, Lc78/ds;->B:Ljava/lang/String;
    :try_end_24
    .catchall {:try_start_24 .. :try_end_24} :catchall_5

    :cond_15
    :try_start_25
    iget-object v7, v8, Lcom/anthropic/claude/app/main/l;->KF:Ld47/l;

    invoke-virtual {v15}, Lg67/j;->VD()Ljava/lang/String;

    move-result-object v11

    new-instance v5, Ld47/h;

    invoke-virtual {v15}, Lg67/j;->B39()Lg67/k;

    move-result-object v13

    check-cast v24, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;

    move-object/from16 v0, v24

    iget-object v0, v0, Lcom/anthropic/claude/app/main/MainAppScreens$LoggedIn;->B:Ljava/lang/String;

    const/4 v1, 0x0

    if-eqz v6, :cond_16

    const/4 v1, 0x1

    :cond_16
    invoke-direct {v5, v13, v0, v3, v1}, Ld47/h;-><init>(Lg67/k;Ljava/lang/String;Ljava/lang/String;Z)V

    invoke-virtual {v7, v11, v5}, Ld47/l;->C(Ljava/lang/String;Ld47/k;)Lg66/b4;

    iget-object v0, v8, Lcom/anthropic/claude/app/main/l;->KG:Lp69/g;

    sget-object v1, Lg53/d;->CF:Lg53/d;

    invoke-interface {v0, v1}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v13, v8, Lcom/anthropic/claude/app/main/l;->KN:Ld45/g;

    iget-object v14, v8, Lcom/anthropic/claude/app/main/l;->KM:Lh75/jw;

    iget-object v5, v8, Lcom/anthropic/claude/app/main/l;->K1:Ld47/ct;

    iget-object v0, v8, Lcom/anthropic/claude/app/main/l;->KP:Lg67/w;

    move-object/from16 v17, v0

    invoke-virtual {v15}, Lg67/j;->VD()Ljava/lang/String;

    move-result-object v18

    invoke-virtual {v15}, Lg67/j;->B39()Lg67/k;

    move-result-object v20

    invoke-virtual {v15}, Lg67/j;->B38()Z

    move-result v21

    move-object v15, v5

    move-object/from16 v16, v23

    move-object/from16 v19, v3

    invoke-static/range {v13 .. v21}, Lcom/anthropic/claude/app/main/r;->K(Ld45/g;Lh75/jw;Ld47/ct;Ll08/j;Lg67/w;Ljava/lang/String;Ljava/lang/String;Lg67/k;Z)V
    :try_end_25
    .catchall {:try_start_25 .. :try_end_25} :catchall_6

    if-eqz v4, :cond_17

    iget-object v0, v12, Lg67/l;->B:Lh9/cf;

    const/4 v1, -0x1

    invoke-static {v1, v0}, Ld2/fn;->Q(ILh9/cf;)V

    :cond_17
    invoke-virtual {v10, v9}, Ld47/ct;->D(Ld47/cv;)V

    iput-object v2, v8, Lg51/g;->CH:Ljava/lang/Object;

    iput-object v2, v8, Lcom/anthropic/claude/app/main/l;->CJ:Ld47/cv;

    iput-object v2, v8, Lcom/anthropic/claude/app/main/l;->CK:Lp69/b;

    iput-object v2, v8, Lcom/anthropic/claude/app/main/l;->CL:Ljava/lang/String;

    iput-object v2, v8, Lcom/anthropic/claude/app/main/l;->CM:Ljava/lang/String;

    iput-object v2, v8, Lcom/anthropic/claude/app/main/l;->CN:Lc78/j;

    iput v4, v8, Lcom/anthropic/claude/app/main/l;->CP:I

    const/4 v0, 0x3

    iput-byte v0, v8, Lcom/anthropic/claude/app/main/l;->K0:B

    invoke-static/range {p0 .. p0}, Lp90/b9;->N(Lp58/f;)V

    return-object v30

    :catchall_6
    move-exception v16

    goto :goto_8

    :catchall_7
    move-exception v16

    goto :goto_8

    :catchall_8
    move-exception v16

    goto :goto_8

    :catchall_9
    move-exception v16

    goto :goto_8

    :cond_18
    if-eqz v4, :cond_19

    iget-object v0, v12, Lg67/l;->B:Lh9/cf;

    const/4 v1, -0x1

    invoke-static {v1, v0}, Ld2/fn;->Q(ILh9/cf;)V

    :cond_19
    invoke-virtual {v10, v9}, Ld47/ct;->D(Ld47/cv;)V

    return-object v33

    :catchall_a
    move-exception v16

    goto :goto_8

    :catchall_b
    move-exception v16

    goto :goto_8

    :catchall_c
    move-exception v16

    goto :goto_8

    :catchall_d
    move-exception v16

    goto :goto_8

    :catchall_e
    move-exception v16

    goto :goto_8

    :catchall_f
    move-exception v16

    goto :goto_8

    :catchall_10
    move-exception v16

    goto :goto_8

    :catchall_11
    move-exception v16

    goto :goto_6

    :catchall_12
    move-exception v16

    :goto_6
    const/4 v4, 0x0

    goto :goto_8

    :catchall_13
    move-exception v16

    :goto_7
    const/4 v4, 0x0

    goto :goto_8

    :catchall_14
    move-exception v16

    goto :goto_7

    :catchall_15
    move-exception v16

    goto :goto_7

    :catchall_16
    move-exception v16

    goto :goto_7

    :catchall_17
    move-exception v16

    goto :goto_7

    :catchall_18
    move-exception v16

    goto :goto_7

    :goto_8
    if-eqz v4, :cond_1a

    iget-object v0, v12, Lg67/l;->B:Lh9/cf;

    const/4 v1, -0x1

    invoke-static {v1, v0}, Ld2/fn;->Q(ILh9/cf;)V

    :cond_1a
    invoke-virtual {v10, v9}, Ld47/ct;->D(Ld47/cv;)V

    throw v16

    :cond_1b
    invoke-static {}, Lo80/k;->X()V

    const/4 v0, 0x0

    return-object v0
.end method
