.class public final Lcom/anthropic/claude/app/onboarding/d;
.super Lg51/g;
.source "SourceFile"

# interfaces
.implements Lp69/j;


# instance fields
.field public CJ:Lp70/b2;

.field public CK:Lp92/p;

.field public CL:Lc72/bk;

.field public CM:Lp90/bd;

.field public CN:Lc78/g9;

.field public CP:Ld27/g;

.field public JX:Ld27/g;

.field public JZ:Ld27/g;

.field public K0:Lcom/anthropic/claude/app/onboarding/f;

.field public K1:I

.field public K2:I

.field public K3:B

.field public final synthetic K4:Lcom/anthropic/claude/app/onboarding/f;

.field public final synthetic K5:Lcom/anthropic/claude/app/onboarding/OnboardingPage;


# direct methods
.method public constructor <init>(Lcom/anthropic/claude/app/onboarding/f;Lcom/anthropic/claude/app/onboarding/OnboardingPage;)V
    .locals 2

    iput-object p1, p0, Lcom/anthropic/claude/app/onboarding/d;->K4:Lcom/anthropic/claude/app/onboarding/f;

    iput-object p2, p0, Lcom/anthropic/claude/app/onboarding/d;->K5:Lcom/anthropic/claude/app/onboarding/OnboardingPage;

    const/4 v0, 0x2

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lp60/l;-><init>(ILp58/f;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 52

    move-object/from16 v3, p1

    move-object/from16 v8, p0

    iget-object v7, v8, Lcom/anthropic/claude/app/onboarding/d;->K5:Lcom/anthropic/claude/app/onboarding/OnboardingPage;

    move-object/from16 v50, v7

    iget-object v9, v8, Lcom/anthropic/claude/app/onboarding/d;->K4:Lcom/anthropic/claude/app/onboarding/f;

    iget-object v4, v8, Lg51/g;->CH:Ljava/lang/Object;

    check-cast v4, Lp90/b8;

    sget-object v2, Lp59/b;->CF:Lp59/b;

    iget-byte v0, v8, Lcom/anthropic/claude/app/onboarding/d;->K3:B

    const/4 v1, 0x0

    const/4 v6, 0x1

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    packed-switch v0, :pswitch_data_0

    iget-object v0, v8, Lcom/anthropic/claude/app/onboarding/d;->K0:Lcom/anthropic/claude/app/onboarding/f;

    check-cast v0, Lp58/f;

    iget-object v7, v8, Lcom/anthropic/claude/app/onboarding/d;->JZ:Ld27/g;

    iget-object v10, v8, Lcom/anthropic/claude/app/onboarding/d;->CM:Lp90/bd;

    iget-object v11, v8, Lcom/anthropic/claude/app/onboarding/d;->CL:Lc72/bk;

    iget-object v12, v8, Lcom/anthropic/claude/app/onboarding/d;->CK:Lp92/p;

    iget-object v13, v8, Lcom/anthropic/claude/app/onboarding/d;->CJ:Lp70/b2;

    :try_start_0
    invoke-static/range {p1 .. p1}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_c

    :catchall_0
    move-exception v16

    goto/16 :goto_d

    :pswitch_0
    iget v15, v8, Lcom/anthropic/claude/app/onboarding/d;->K2:I

    iget v14, v8, Lcom/anthropic/claude/app/onboarding/d;->K1:I

    iget-object v4, v8, Lcom/anthropic/claude/app/onboarding/d;->K0:Lcom/anthropic/claude/app/onboarding/f;

    iget-object v7, v8, Lcom/anthropic/claude/app/onboarding/d;->JZ:Ld27/g;

    iget-object v10, v8, Lcom/anthropic/claude/app/onboarding/d;->CM:Lp90/bd;

    iget-object v11, v8, Lcom/anthropic/claude/app/onboarding/d;->CL:Lc72/bk;

    iget-object v12, v8, Lcom/anthropic/claude/app/onboarding/d;->CK:Lp92/p;

    iget-object v13, v8, Lcom/anthropic/claude/app/onboarding/d;->CJ:Lp70/b2;

    :try_start_1
    invoke-static/range {p1 .. p1}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto/16 :goto_b

    :catchall_1
    move-exception v16

    goto/16 :goto_d

    :pswitch_1
    iget v15, v8, Lcom/anthropic/claude/app/onboarding/d;->K2:I

    iget v14, v8, Lcom/anthropic/claude/app/onboarding/d;->K1:I

    iget-object v4, v8, Lcom/anthropic/claude/app/onboarding/d;->K0:Lcom/anthropic/claude/app/onboarding/f;

    iget-object v7, v8, Lcom/anthropic/claude/app/onboarding/d;->JZ:Ld27/g;

    iget-object v10, v8, Lcom/anthropic/claude/app/onboarding/d;->CM:Lp90/bd;

    iget-object v11, v8, Lcom/anthropic/claude/app/onboarding/d;->CL:Lc72/bk;

    iget-object v12, v8, Lcom/anthropic/claude/app/onboarding/d;->CK:Lp92/p;

    iget-object v13, v8, Lcom/anthropic/claude/app/onboarding/d;->CJ:Lp70/b2;

    :try_start_2
    invoke-static/range {p1 .. p1}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    goto/16 :goto_9

    :catchall_2
    move-exception v16

    goto/16 :goto_d

    :pswitch_2
    iget v15, v8, Lcom/anthropic/claude/app/onboarding/d;->K2:I

    iget v14, v8, Lcom/anthropic/claude/app/onboarding/d;->K1:I

    iget-object v6, v8, Lcom/anthropic/claude/app/onboarding/d;->JX:Ld27/g;

    iget-object v0, v8, Lcom/anthropic/claude/app/onboarding/d;->CP:Ld27/g;

    move-object/from16 v51, v0

    iget-object v4, v8, Lcom/anthropic/claude/app/onboarding/d;->CN:Lc78/g9;

    iget-object v10, v8, Lcom/anthropic/claude/app/onboarding/d;->CM:Lp90/bd;

    iget-object v11, v8, Lcom/anthropic/claude/app/onboarding/d;->CL:Lc72/bk;

    iget-object v12, v8, Lcom/anthropic/claude/app/onboarding/d;->CK:Lp92/p;

    iget-object v13, v8, Lcom/anthropic/claude/app/onboarding/d;->CJ:Lp70/b2;

    :try_start_3
    invoke-static/range {p1 .. p1}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    goto/16 :goto_7

    :catchall_3
    move-exception v16

    goto/16 :goto_d

    :pswitch_3
    iget v15, v8, Lcom/anthropic/claude/app/onboarding/d;->K2:I

    iget v14, v8, Lcom/anthropic/claude/app/onboarding/d;->K1:I

    iget-object v0, v8, Lcom/anthropic/claude/app/onboarding/d;->CP:Ld27/g;

    move-object/from16 v51, v0

    iget-object v4, v8, Lcom/anthropic/claude/app/onboarding/d;->CN:Lc78/g9;

    iget-object v10, v8, Lcom/anthropic/claude/app/onboarding/d;->CM:Lp90/bd;

    iget-object v11, v8, Lcom/anthropic/claude/app/onboarding/d;->CL:Lc72/bk;

    iget-object v12, v8, Lcom/anthropic/claude/app/onboarding/d;->CK:Lp92/p;

    iget-object v13, v8, Lcom/anthropic/claude/app/onboarding/d;->CJ:Lp70/b2;

    :try_start_4
    invoke-static/range {p1 .. p1}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    goto/16 :goto_5

    :catchall_4
    move-exception v16

    goto/16 :goto_d

    :pswitch_4
    iget v15, v8, Lcom/anthropic/claude/app/onboarding/d;->K2:I

    iget v14, v8, Lcom/anthropic/claude/app/onboarding/d;->K1:I

    iget-object v0, v8, Lcom/anthropic/claude/app/onboarding/d;->CP:Ld27/g;

    check-cast v0, Lc78/g9;

    iget-object v4, v8, Lcom/anthropic/claude/app/onboarding/d;->CN:Lc78/g9;

    iget-object v10, v8, Lcom/anthropic/claude/app/onboarding/d;->CM:Lp90/bd;

    iget-object v11, v8, Lcom/anthropic/claude/app/onboarding/d;->CL:Lc72/bk;

    iget-object v12, v8, Lcom/anthropic/claude/app/onboarding/d;->CK:Lp92/p;

    iget-object v13, v8, Lcom/anthropic/claude/app/onboarding/d;->CJ:Lp70/b2;

    :try_start_5
    invoke-static/range {p1 .. p1}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    goto/16 :goto_4

    :pswitch_5
    iget v14, v8, Lcom/anthropic/claude/app/onboarding/d;->K1:I

    iget-object v10, v8, Lcom/anthropic/claude/app/onboarding/d;->CM:Lp90/bd;

    iget-object v11, v8, Lcom/anthropic/claude/app/onboarding/d;->CL:Lc72/bk;

    iget-object v12, v8, Lcom/anthropic/claude/app/onboarding/d;->CK:Lp92/p;

    iget-object v13, v8, Lcom/anthropic/claude/app/onboarding/d;->CJ:Lp70/b2;

    :try_start_6
    invoke-static/range {p1 .. p1}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_5

    goto/16 :goto_3

    :catchall_5
    move-exception v16

    goto/16 :goto_d

    :pswitch_6
    iget-object v10, v8, Lcom/anthropic/claude/app/onboarding/d;->CM:Lp90/bd;

    iget-object v11, v8, Lcom/anthropic/claude/app/onboarding/d;->CL:Lc72/bk;

    iget-object v12, v8, Lcom/anthropic/claude/app/onboarding/d;->CK:Lp92/p;

    iget-object v13, v8, Lcom/anthropic/claude/app/onboarding/d;->CJ:Lp70/b2;

    :try_start_7
    invoke-static/range {p1 .. p1}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_6

    goto :goto_0

    :catchall_6
    move-exception v16

    goto/16 :goto_d

    :pswitch_7
    invoke-static/range {p1 .. p1}, Ld98/fq;->S(Ljava/lang/Object;)Lp70/b2;

    move-result-object v13

    invoke-static {}, Li3/b;->J()Lp92/k;

    move-result-object v12

    iget-boolean v0, v9, Lcom/anthropic/claude/app/onboarding/f;->LP:Z

    const/4 v11, 0x0

    if-nez v0, :cond_0

    iget-object v14, v9, Lcom/anthropic/claude/app/onboarding/f;->K0:Lc72/bb;

    sget-object v15, Lc72/h;->JZ:Lc72/h;

    move-object/from16 v16, v4

    const/16 v24, 0x1fc

    invoke-static/range {v14 .. v24}, Lc72/bb;->L(Lc72/bb;Lc72/h;Lp90/b8;Ljava/lang/String;Ljava/lang/String;Lc72/s;Lg62/d;Lp80/t;Lc72/bc_;Lp69/b;I)Lc72/bf;

    move-result-object v11

    :cond_0
    new-instance v0, Ld51/b4;

    const/4 v3, 0x4

    invoke-direct {v0, v9, v3}, Ld51/b4;-><init>(Lcom/anthropic/claude/app/onboarding/f;B)V

    const/4 v5, 0x3

    invoke-static {v4, v1, v1, v0, v5}, Lp90/b9;->M(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/bf;

    move-result-object v10

    :try_start_8
    iput-object v1, v8, Lg51/g;->CH:Ljava/lang/Object;

    iput-object v13, v8, Lcom/anthropic/claude/app/onboarding/d;->CJ:Lp70/b2;
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_13

    :try_start_9
    iput-object v12, v8, Lcom/anthropic/claude/app/onboarding/d;->CK:Lp92/p;

    iput-object v11, v8, Lcom/anthropic/claude/app/onboarding/d;->CL:Lc72/bk;

    iput-object v10, v8, Lcom/anthropic/claude/app/onboarding/d;->CM:Lp90/bd;

    iput-byte v6, v8, Lcom/anthropic/claude/app/onboarding/d;->K3:B

    new-instance v0, Lc72/b9;

    invoke-direct {v0, v9, v8, v3}, Lc72/b9;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {v9, v12, v0}, Lcom/anthropic/claude/app/onboarding/f;->PN(Lp92/k;Lc72/b9;)Ljava/lang/Object;

    move-result-object v3

    if-eq v3, v2, :cond_1d

    :goto_0
    check-cast v3, Ld27/g;

    instance-of v0, v3, Ld27/d;

    if-eqz v0, :cond_3

    if-eqz v11, :cond_1

    new-instance v0, Lc72/bv;

    check-cast v3, Ld27/d;

    invoke-direct {v0, v3}, Lc72/bv;-><init>(Ld27/d;)V

    invoke-interface {v11, v0}, Lc72/bk;->C(Lc72/c2;)V

    goto :goto_1

    :catchall_7
    move-exception v16

    goto/16 :goto_d

    :cond_1
    :goto_1
    sget-object v16, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_7

    invoke-interface {v10, v1}, Lp90/c7;->J(Ljava/util/concurrent/CancellationException;)V

    invoke-interface {v12}, Lp92/p;->L()Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Lp92/t;->C(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lk42/t;

    if-eqz v0, :cond_2

    invoke-virtual {v9, v7, v0}, Lcom/anthropic/claude/app/onboarding/f;->PX(Lcom/anthropic/claude/app/onboarding/OnboardingPage;Lk42/t;)V

    :cond_2
    return-object v16

    :cond_3
    :try_start_a
    sget-object v0, Lcom/anthropic/claude/app/onboarding/OnboardingPage$Grove;->INSTANCE:Lcom/anthropic/claude/app/onboarding/OnboardingPage$Grove;

    invoke-static {v7, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-virtual {v9}, Lcom/anthropic/claude/app/onboarding/f;->PB()Z

    move-result v14

    goto :goto_2

    :catchall_8
    move-exception v16

    goto/16 :goto_d

    :cond_4
    invoke-virtual {v9}, Lcom/anthropic/claude/app/onboarding/f;->PH()Z

    move-result v0

    if-nez v0, :cond_5

    iget-boolean v0, v9, Lcom/anthropic/claude/app/onboarding/f;->KK:Z

    const/4 v14, 0x1

    if-eqz v0, :cond_6

    :cond_5
    const/4 v14, 0x0

    :cond_6
    :goto_2
    if-eqz v14, :cond_9

    iput-object v1, v8, Lg51/g;->CH:Ljava/lang/Object;

    iput-object v13, v8, Lcom/anthropic/claude/app/onboarding/d;->CJ:Lp70/b2;

    iput-object v12, v8, Lcom/anthropic/claude/app/onboarding/d;->CK:Lp92/p;

    iput-object v11, v8, Lcom/anthropic/claude/app/onboarding/d;->CL:Lc72/bk;

    iput-object v10, v8, Lcom/anthropic/claude/app/onboarding/d;->CM:Lp90/bd;

    iput v14, v8, Lcom/anthropic/claude/app/onboarding/d;->K1:I

    const/4 v0, 0x2

    iput-byte v0, v8, Lcom/anthropic/claude/app/onboarding/d;->K3:B

    new-instance v0, Ld38/gr;

    invoke-direct {v0, v9, v8, v6}, Ld38/gr;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {v9, v12, v0}, Lcom/anthropic/claude/app/onboarding/f;->PS(Lp92/p;Ld38/gr;)Ljava/lang/Object;

    move-result-object v3

    if-eq v3, v2, :cond_1d

    :goto_3
    check-cast v3, Ld27/g;

    instance-of v0, v3, Ld27/d;

    if-eqz v0, :cond_9

    if-eqz v11, :cond_7

    new-instance v0, Lc72/bv;

    check-cast v3, Ld27/d;

    invoke-direct {v0, v3}, Lc72/bv;-><init>(Ld27/d;)V

    invoke-interface {v11, v0}, Lc72/bk;->C(Lc72/c2;)V

    :cond_7
    sget-object v16, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_8

    invoke-interface {v10, v1}, Lp90/c7;->J(Ljava/util/concurrent/CancellationException;)V

    invoke-interface {v12}, Lp92/p;->L()Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Lp92/t;->C(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lk42/t;

    if-eqz v0, :cond_8

    invoke-virtual {v9, v7, v0}, Lcom/anthropic/claude/app/onboarding/f;->PX(Lcom/anthropic/claude/app/onboarding/OnboardingPage;Lk42/t;)V

    :cond_8
    return-object v16

    :cond_9
    :try_start_b
    iget-object v0, v9, Lcom/anthropic/claude/app/onboarding/f;->L9:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-static {v3}, Lp79/x;->D1(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_a

    const/4 v3, 0x0

    :cond_a
    if-eqz v3, :cond_c

    iget-object v0, v9, Lcom/anthropic/claude/app/onboarding/f;->CH:Lg67/h;

    invoke-virtual {v0}, Lg67/h;->G()Lc78/j;

    move-result-object v0

    iget-object v0, v0, Lc78/j;->F:Ljava/lang/String;

    if-nez v0, :cond_b

    const-string v0, ""

    :cond_b
    invoke-virtual {v3, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    const/4 v15, 0x1

    if-eqz v0, :cond_d

    :cond_c
    const/4 v15, 0x0

    :cond_d
    new-instance v4, Lc78/g9;

    invoke-virtual {v9}, Lcom/anthropic/claude/app/onboarding/f;->PG()Z

    move-result v0

    const/4 v5, 0x0

    if-eqz v0, :cond_e

    sget-object v5, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    :cond_e
    invoke-direct {v4, v1, v3, v5, v6}, Lc78/g9;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;I)V

    new-instance v0, Lc78/g9;

    const/4 v3, 0x7

    invoke-direct {v0, v1, v1, v1, v3}, Lc78/g9;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;I)V

    invoke-virtual {v4, v0}, Lg51/c;->equals(Ljava/lang/Object;)Z

    move-result v0

    move-object v3, v4

    if-eqz v0, :cond_f

    const/4 v3, 0x0

    :cond_f
    const/16 v51, 0x0

    if-eqz v3, :cond_10

    const-string v0, "onboarding account PUT"

    new-instance v5, Lg59/m;

    invoke-direct {v5, v0}, Lg59/m;-><init>(Ljava/lang/String;)V

    new-instance v6, Ld51/b3;

    const/4 v0, 0x1

    invoke-direct {v6, v9, v3, v0}, Ld51/b3;-><init>(Lcom/anthropic/claude/app/onboarding/f;Lc78/g9;B)V

    iput-object v1, v8, Lg51/g;->CH:Ljava/lang/Object;

    iput-object v13, v8, Lcom/anthropic/claude/app/onboarding/d;->CJ:Lp70/b2;

    iput-object v12, v8, Lcom/anthropic/claude/app/onboarding/d;->CK:Lp92/p;

    iput-object v11, v8, Lcom/anthropic/claude/app/onboarding/d;->CL:Lc72/bk;

    iput-object v10, v8, Lcom/anthropic/claude/app/onboarding/d;->CM:Lp90/bd;

    iput-object v4, v8, Lcom/anthropic/claude/app/onboarding/d;->CN:Lc78/g9;

    iput-object v1, v8, Lcom/anthropic/claude/app/onboarding/d;->CP:Ld27/g;

    iput v14, v8, Lcom/anthropic/claude/app/onboarding/d;->K1:I

    iput v15, v8, Lcom/anthropic/claude/app/onboarding/d;->K2:I

    const/4 v0, 0x3

    iput-byte v0, v8, Lcom/anthropic/claude/app/onboarding/d;->K3:B

    invoke-static {v5, v6, v8}, Li45/c;->BH(Lg59/m;Lp69/g;Lp58/f;)Ljava/lang/Object;

    move-result-object v3

    if-eq v3, v2, :cond_1d

    :goto_4
    move-object/from16 v51, v3

    check-cast v51, Ld27/g;

    :cond_10
    move-object/from16 v6, v51

    if-nez v51, :cond_11

    sget-object v0, Lcom/anthropic/claude/app/onboarding/OnboardingPage$JoinTeam;->INSTANCE:Lcom/anthropic/claude/app/onboarding/OnboardingPage$JoinTeam;

    invoke-static {v7, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    const/4 v6, 0x0

    if-eqz v0, :cond_11

    const-string v0, "onboarding account GET"

    new-instance v3, Lg59/m;

    invoke-direct {v3, v0}, Lg59/m;-><init>(Ljava/lang/String;)V

    new-instance v6, Ld51/b2;

    const/4 v0, 0x4

    invoke-direct {v6, v9, v0}, Ld51/b2;-><init>(Lcom/anthropic/claude/app/onboarding/f;B)V

    iput-object v1, v8, Lg51/g;->CH:Ljava/lang/Object;

    iput-object v13, v8, Lcom/anthropic/claude/app/onboarding/d;->CJ:Lp70/b2;

    iput-object v12, v8, Lcom/anthropic/claude/app/onboarding/d;->CK:Lp92/p;

    iput-object v11, v8, Lcom/anthropic/claude/app/onboarding/d;->CL:Lc72/bk;

    iput-object v10, v8, Lcom/anthropic/claude/app/onboarding/d;->CM:Lp90/bd;

    iput-object v4, v8, Lcom/anthropic/claude/app/onboarding/d;->CN:Lc78/g9;

    move-object/from16 v5, v51

    iput-object v5, v8, Lcom/anthropic/claude/app/onboarding/d;->CP:Ld27/g;

    iput v14, v8, Lcom/anthropic/claude/app/onboarding/d;->K1:I

    iput v15, v8, Lcom/anthropic/claude/app/onboarding/d;->K2:I

    iput-byte v0, v8, Lcom/anthropic/claude/app/onboarding/d;->K3:B

    invoke-static {v3, v6, v8}, Li45/c;->BH(Lg59/m;Lp69/g;Lp58/f;)Ljava/lang/Object;

    move-result-object v3
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_8

    if-eq v3, v2, :cond_1d

    :goto_5
    move-object v6, v3

    :try_start_c
    check-cast v6, Ld27/g;
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_9

    goto :goto_6

    :catchall_9
    move-exception v16

    goto/16 :goto_d

    :cond_11
    :goto_6
    :try_start_d
    instance-of v0, v6, Ld27/d;

    move-object v7, v6

    if-nez v0, :cond_14

    iget-object v0, v9, Lcom/anthropic/claude/app/onboarding/f;->K9:Ld51/bl;

    iget-boolean v0, v0, Ld51/bl;->K:Z

    if-eqz v0, :cond_13

    const/4 v3, 0x0

    if-eqz v51, :cond_12

    invoke-static/range {v51 .. v51}, Ld27/n;->Z(Ld27/g;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc78/j;

    if-eqz v0, :cond_12

    iget-object v0, v0, Lc78/j;->K:Lc78/b8;

    if-eqz v0, :cond_12

    iget-object v0, v0, Lc78/b8;->C:Ljava/lang/Boolean;

    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v0, v3}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    :cond_12
    move-object/from16 v7, v51

    if-nez v3, :cond_14

    :cond_13
    const-string v0, "onboarding settings PATCH"

    new-instance v3, Lg59/m;

    invoke-direct {v3, v0}, Lg59/m;-><init>(Ljava/lang/String;)V

    new-instance v7, Ld51/b2;

    const/4 v0, 0x3

    invoke-direct {v7, v9, v0}, Ld51/b2;-><init>(Lcom/anthropic/claude/app/onboarding/f;B)V

    iput-object v1, v8, Lg51/g;->CH:Ljava/lang/Object;

    iput-object v13, v8, Lcom/anthropic/claude/app/onboarding/d;->CJ:Lp70/b2;

    iput-object v12, v8, Lcom/anthropic/claude/app/onboarding/d;->CK:Lp92/p;

    iput-object v11, v8, Lcom/anthropic/claude/app/onboarding/d;->CL:Lc72/bk;

    iput-object v10, v8, Lcom/anthropic/claude/app/onboarding/d;->CM:Lp90/bd;

    iput-object v4, v8, Lcom/anthropic/claude/app/onboarding/d;->CN:Lc78/g9;

    move-object/from16 v0, v51

    iput-object v0, v8, Lcom/anthropic/claude/app/onboarding/d;->CP:Ld27/g;

    iput-object v6, v8, Lcom/anthropic/claude/app/onboarding/d;->JX:Ld27/g;

    iput v14, v8, Lcom/anthropic/claude/app/onboarding/d;->K1:I

    iput v15, v8, Lcom/anthropic/claude/app/onboarding/d;->K2:I

    const/4 v0, 0x5

    iput-byte v0, v8, Lcom/anthropic/claude/app/onboarding/d;->K3:B

    invoke-static {v3, v7, v8}, Li45/c;->BH(Lg59/m;Lp69/g;Lp58/f;)Ljava/lang/Object;

    move-result-object v3

    if-eq v3, v2, :cond_1d

    :goto_7
    move-object v7, v3

    check-cast v7, Ld27/g;

    :cond_14
    const/4 v0, -0x1

    if-eqz v7, :cond_15

    instance-of v3, v7, Ld27/f;

    const/4 v0, 0x0

    if-nez v3, :cond_15

    instance-of v3, v7, Ld27/d;

    const/4 v0, -0x2

    if-eqz v3, :cond_15

    const/4 v0, 0x1

    :cond_15
    const/4 v3, -0x1

    if-eq v0, v3, :cond_24

    if-nez v0, :cond_1f

    move-object v0, v7

    check-cast v0, Ld27/f;

    iget-object v0, v0, Ld27/f;->CG:Ljava/lang/Object;

    if-eqz v6, :cond_16

    invoke-static {v6}, Ld27/n;->Z(Ld27/g;)Ljava/lang/Object;

    move-result-object v48

    check-cast v48, Lc78/j;

    if-nez v48, :cond_17

    :cond_16
    iget-object v0, v9, Lcom/anthropic/claude/app/onboarding/f;->CH:Lg67/h;

    invoke-virtual {v0}, Lg67/h;->K()Lc78/j;

    move-result-object v48

    :cond_17
    if-eqz v11, :cond_18

    sget-object v0, Lc72/c1;->CH:Lc72/c1;

    invoke-interface {v11, v0}, Lc72/bk;->C(Lc72/c2;)V

    :cond_18
    iget-boolean v0, v9, Lcom/anthropic/claude/app/onboarding/f;->LP:Z
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_8

    iget-object v3, v9, Lcom/anthropic/claude/app/onboarding/f;->CH:Lg67/h;

    move-object/from16 v49, v3

    if-nez v0, :cond_19

    :try_start_e
    iget-object v0, v9, Lcom/anthropic/claude/app/onboarding/f;->CL:Lc68/b1;

    move-object/from16 v25, v0

    iget-object v0, v9, Lcom/anthropic/claude/app/onboarding/f;->K1:Lc68/bs;
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_c

    :try_start_f
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v16, Lc70/nd;
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_b

    move-object/from16 v3, v16

    const/16 v0, 0x1d

    :try_start_10
    invoke-direct {v3, v0}, Lc70/nd;-><init>(B)V

    new-instance v24, Lc68/b9;

    iget-object v0, v9, Lcom/anthropic/claude/app/onboarding/f;->CP:Lg66/bg;

    iget-object v3, v0, Lg66/bg;->D:Ljava/lang/String;

    iget-object v0, v0, Lg66/bg;->F:Ljava/lang/String;

    move-object/from16 v5, v24

    invoke-direct {v5, v3, v0}, Lc68/b9;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v0, v9, Lcom/anthropic/claude/app/onboarding/f;->K4:Ld51/bc_;

    move-object/from16 v3, v16

    move-object/from16 v6, v25

    invoke-interface {v6, v3, v5, v0}, Lc68/b1;->G(Lc70/nd;Lc68/b9;Lp69/g;)V

    goto :goto_8

    :catchall_a
    move-exception v16

    goto/16 :goto_d

    :catchall_b
    move-exception v16

    goto/16 :goto_d

    :catchall_c
    move-exception v16

    goto/16 :goto_d

    :cond_19
    :goto_8
    const/4 v3, 0x1

    iput-boolean v3, v9, Lcom/anthropic/claude/app/onboarding/f;->LP:Z

    move-object/from16 v0, v48

    iget-object v0, v0, Lc78/j;->K:Lc78/b8;

    move-object/from16 v16, v0

    if-nez v0, :cond_1a

    sget-object v16, Lc78/b8;->BL:Lc78/b8;

    :cond_1a
    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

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

    const/16 v43, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    const/16 v46, -0x3

    const/16 v47, 0x3f

    invoke-static/range {v16 .. v47}, Lc78/b8;->B(Lc78/b8;Ljava/util/ArrayList;Lc78/bp;Ljava/util/Map;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Lc78/gc;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;Lc78/gf;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Lc78/dn;Ljava/util/List;Lc78/dm;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;II)Lc78/b8;

    move-result-object v20

    move-object/from16 v16, v48

    const/16 v21, 0x1

    const/16 v22, 0x7d7f

    invoke-static/range {v16 .. v22}, Lc78/j;->B(Lc78/j;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lc78/b8;ZI)Lc78/j;

    move-result-object v6
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_a

    move-object/from16 v0, v49

    :try_start_11
    iget-object v0, v0, Lg67/h;->C:Lg67/bq;

    iput-boolean v3, v0, Lg67/bq;->B:Z
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_10

    :try_start_12
    iget-object v0, v4, Lc78/g9;->C:Ljava/lang/String;

    if-eqz v0, :cond_1b

    if-eqz v51, :cond_1b

    invoke-static/range {v51 .. v51}, Ld27/n;->Z(Ld27/g;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc78/j;

    if-eqz v0, :cond_1b

    move-object/from16 v3, v49

    invoke-virtual {v3, v0}, Lg67/h;->T(Lc78/j;)V

    :cond_1b
    iget-object v4, v9, Lcom/anthropic/claude/app/onboarding/f;->CN:Lg67/v;

    new-instance v3, Ld2/fs;

    const/4 v0, 0x5

    invoke-direct {v3, v6, v1, v0}, Ld2/fs;-><init>(Ljava/lang/Object;ZB)V

    iput-object v1, v8, Lg51/g;->CH:Ljava/lang/Object;

    iput-object v13, v8, Lcom/anthropic/claude/app/onboarding/d;->CJ:Lp70/b2;

    iput-object v12, v8, Lcom/anthropic/claude/app/onboarding/d;->CK:Lp92/p;

    iput-object v11, v8, Lcom/anthropic/claude/app/onboarding/d;->CL:Lc72/bk;

    iput-object v10, v8, Lcom/anthropic/claude/app/onboarding/d;->CM:Lp90/bd;

    iput-object v1, v8, Lcom/anthropic/claude/app/onboarding/d;->CN:Lc78/g9;

    iput-object v1, v8, Lcom/anthropic/claude/app/onboarding/d;->CP:Ld27/g;

    iput-object v1, v8, Lcom/anthropic/claude/app/onboarding/d;->JX:Ld27/g;

    iput-object v7, v8, Lcom/anthropic/claude/app/onboarding/d;->JZ:Ld27/g;

    iput-object v9, v8, Lcom/anthropic/claude/app/onboarding/d;->K0:Lcom/anthropic/claude/app/onboarding/f;

    iput v14, v8, Lcom/anthropic/claude/app/onboarding/d;->K1:I

    iput v15, v8, Lcom/anthropic/claude/app/onboarding/d;->K2:I

    const/4 v0, 0x6

    iput-byte v0, v8, Lcom/anthropic/claude/app/onboarding/d;->K3:B

    invoke-virtual {v4, v3, v8}, Lg67/v;->C(Lp69/g;Lp58/f;)Ljava/lang/Object;

    move-result-object v0
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_a

    move-object v4, v9

    if-eq v0, v2, :cond_1d

    :goto_9
    if-eqz v15, :cond_1c

    :try_start_13
    iget-object v0, v4, Lcom/anthropic/claude/app/onboarding/f;->K8:Lh68/b;
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_e

    :try_start_14
    invoke-virtual {v0, v1}, Lh68/b;->B(Lp80/j;)V
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_d

    goto :goto_a

    :catchall_d
    move-exception v16

    goto/16 :goto_d

    :catchall_e
    move-exception v16

    goto/16 :goto_d

    :cond_1c
    :goto_a
    :try_start_15
    iput-object v1, v8, Lg51/g;->CH:Ljava/lang/Object;

    iput-object v13, v8, Lcom/anthropic/claude/app/onboarding/d;->CJ:Lp70/b2;

    iput-object v12, v8, Lcom/anthropic/claude/app/onboarding/d;->CK:Lp92/p;

    iput-object v11, v8, Lcom/anthropic/claude/app/onboarding/d;->CL:Lc72/bk;

    iput-object v10, v8, Lcom/anthropic/claude/app/onboarding/d;->CM:Lp90/bd;

    iput-object v1, v8, Lcom/anthropic/claude/app/onboarding/d;->CN:Lc78/g9;

    iput-object v1, v8, Lcom/anthropic/claude/app/onboarding/d;->CP:Ld27/g;

    iput-object v1, v8, Lcom/anthropic/claude/app/onboarding/d;->JX:Ld27/g;

    iput-object v7, v8, Lcom/anthropic/claude/app/onboarding/d;->JZ:Ld27/g;

    iput-object v4, v8, Lcom/anthropic/claude/app/onboarding/d;->K0:Lcom/anthropic/claude/app/onboarding/f;

    iput v14, v8, Lcom/anthropic/claude/app/onboarding/d;->K1:I

    iput v15, v8, Lcom/anthropic/claude/app/onboarding/d;->K2:I

    const/4 v0, 0x7

    iput-byte v0, v8, Lcom/anthropic/claude/app/onboarding/d;->K3:B

    invoke-interface {v10, v8}, Lp90/bd;->B(Lp58/f;)Ljava/lang/Object;

    move-result-object v3
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_12

    if-eq v3, v2, :cond_1d

    :goto_b
    :try_start_16
    instance-of v0, v3, Ld27/d;
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_11

    if-eqz v0, :cond_1e

    :try_start_17
    iget-object v3, v4, Lcom/anthropic/claude/app/onboarding/f;->CK:Lg68/k;

    iput-object v1, v8, Lg51/g;->CH:Ljava/lang/Object;

    iput-object v13, v8, Lcom/anthropic/claude/app/onboarding/d;->CJ:Lp70/b2;

    iput-object v12, v8, Lcom/anthropic/claude/app/onboarding/d;->CK:Lp92/p;

    iput-object v11, v8, Lcom/anthropic/claude/app/onboarding/d;->CL:Lc72/bk;

    iput-object v10, v8, Lcom/anthropic/claude/app/onboarding/d;->CM:Lp90/bd;

    iput-object v1, v8, Lcom/anthropic/claude/app/onboarding/d;->CN:Lc78/g9;

    iput-object v1, v8, Lcom/anthropic/claude/app/onboarding/d;->CP:Ld27/g;

    iput-object v1, v8, Lcom/anthropic/claude/app/onboarding/d;->JX:Ld27/g;

    iput-object v7, v8, Lcom/anthropic/claude/app/onboarding/d;->JZ:Ld27/g;

    iput-object v1, v8, Lcom/anthropic/claude/app/onboarding/d;->K0:Lcom/anthropic/claude/app/onboarding/f;

    iput v14, v8, Lcom/anthropic/claude/app/onboarding/d;->K1:I

    iput v15, v8, Lcom/anthropic/claude/app/onboarding/d;->K2:I

    const/16 v0, 0x8

    iput-byte v0, v8, Lcom/anthropic/claude/app/onboarding/d;->K3:B

    invoke-virtual {v3, v8}, Lg68/k;->F(Lp58/f;)Ljava/lang/Object;

    move-result-object v0
    :try_end_17
    .catchall {:try_start_17 .. :try_end_17} :catchall_f

    if-ne v0, v2, :cond_1e

    :cond_1d
    return-object v2

    :catchall_f
    move-exception v16

    goto :goto_d

    :cond_1e
    :goto_c
    const/4 v0, 0x1

    :try_start_18
    iput-boolean v0, v13, Lp70/b2;->CF:Z
    :try_end_18
    .catchall {:try_start_18 .. :try_end_18} :catchall_a

    :cond_1f
    const/4 v2, -0x1

    if-eqz v7, :cond_20

    :try_start_19
    instance-of v0, v7, Ld27/f;

    const/4 v2, 0x0

    if-nez v0, :cond_20

    instance-of v0, v7, Ld27/d;
    :try_end_19
    .catchall {:try_start_19 .. :try_end_19} :catchall_10

    const/4 v2, -0x2

    if-eqz v0, :cond_20

    const/4 v2, 0x1

    :cond_20
    const/4 v0, -0x1

    if-eq v2, v0, :cond_23

    if-eqz v2, :cond_21

    move-object v0, v7

    :try_start_1a
    check-cast v0, Ld27/d;

    if-eqz v11, :cond_21

    new-instance v2, Lc72/bv;

    invoke-direct {v2, v0}, Lc72/bv;-><init>(Ld27/d;)V

    invoke-interface {v11, v2}, Lc72/bk;->C(Lc72/c2;)V

    :cond_21
    invoke-static {v7, v12}, Lcom/anthropic/claude/ui/components/snackbar/b;->B(Ld27/g;Lp92/p;)V
    :try_end_1a
    .catchall {:try_start_1a .. :try_end_1a} :catchall_a

    invoke-interface {v10, v1}, Lp90/c7;->J(Ljava/util/concurrent/CancellationException;)V

    invoke-interface {v12}, Lp92/p;->L()Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Lp92/t;->C(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lk42/t;

    if-eqz v0, :cond_22

    move-object/from16 v1, v50

    invoke-virtual {v9, v1, v0}, Lcom/anthropic/claude/app/onboarding/f;->PX(Lcom/anthropic/claude/app/onboarding/OnboardingPage;Lk42/t;)V

    :cond_22
    iget-boolean v0, v13, Lp70/b2;->CF:Z

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :cond_23
    :try_start_1b
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    throw v0

    :catchall_10
    move-exception v16

    goto :goto_d

    :catchall_11
    move-exception v16

    goto :goto_d

    :catchall_12
    move-exception v16

    goto :goto_d

    :cond_24
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Ljava/lang/RuntimeException;-><init>()V

    throw v0
    :try_end_1b
    .catchall {:try_start_1b .. :try_end_1b} :catchall_8

    :catchall_13
    move-exception v16

    :goto_d
    invoke-interface {v10, v1}, Lp90/c7;->J(Ljava/util/concurrent/CancellationException;)V

    invoke-interface {v12}, Lp92/p;->L()Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Lp92/t;->C(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lk42/t;

    if-eqz v0, :cond_25

    move-object/from16 v1, v50

    invoke-virtual {v9, v1, v0}, Lcom/anthropic/claude/app/onboarding/f;->PX(Lcom/anthropic/claude/app/onboarding/OnboardingPage;Lk42/t;)V

    :cond_25
    throw v16

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
