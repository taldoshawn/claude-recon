.class public final Lcom/anthropic/claude/logout/c;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final B:Ld07/d;

.field public final B0:Lg82/cd;

.field public final B1:Le81/kr;

.field public final B2:Ljava/util/List;

.field public final B3:Ld38/b2;

.field public final B4:Lh9/cj;

.field public volatile B5:Lp90/cx;

.field public B6:Z

.field public final B7:Ljava/util/LinkedHashMap;

.field public final B8:Lp90/c8;

.field public volatile B9:Z

.field public final C:Li17/b;

.field public final D:Lc68/b1;

.field public final F:Ljava/lang/String;

.field public final G:Lg25/d;

.field public final H:Lg56/b9;

.field public final J:Lg12/b;

.field public final K:Lg12/j;

.field public final L:Ld45/bf;

.field public final M:Lh25/q;

.field public final N:Lh25/q;

.field public final P:Lh80/b1;

.field public final Q:Lh80/s;

.field public final R:Lh80/cd;

.field public final S:Ld38/f7;

.field public final T:Ljava/util/List;

.field public final V:Lh80/cf;

.field public final W:Lm06/d;

.field public final X:Lh80/t;

.field public final Z:Lh80/cz;


# direct methods
.method public constructor <init>(Ld07/d;Li17/b;Lc68/b1;Ljava/lang/String;Lg25/d;Lg56/b9;Lg12/b;Lg12/j;Ld45/bf;Lh25/q;Lh25/q;Lh80/b1;Lh80/s;Lh80/cd;Ld38/f7;Ljava/util/List;Lh80/cf;Lm06/d;Lh80/t;Lh80/cz;Lg82/cd;Le81/kr;Ljava/util/List;Ld38/b2;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/logout/c;->B:Ld07/d;

    iput-object p2, p0, Lcom/anthropic/claude/logout/c;->C:Li17/b;

    iput-object p3, p0, Lcom/anthropic/claude/logout/c;->D:Lc68/b1;

    iput-object p4, p0, Lcom/anthropic/claude/logout/c;->F:Ljava/lang/String;

    iput-object p5, p0, Lcom/anthropic/claude/logout/c;->G:Lg25/d;

    iput-object p6, p0, Lcom/anthropic/claude/logout/c;->H:Lg56/b9;

    iput-object p7, p0, Lcom/anthropic/claude/logout/c;->J:Lg12/b;

    iput-object p8, p0, Lcom/anthropic/claude/logout/c;->K:Lg12/j;

    iput-object p9, p0, Lcom/anthropic/claude/logout/c;->L:Ld45/bf;

    iput-object p10, p0, Lcom/anthropic/claude/logout/c;->M:Lh25/q;

    iput-object p11, p0, Lcom/anthropic/claude/logout/c;->N:Lh25/q;

    iput-object p12, p0, Lcom/anthropic/claude/logout/c;->P:Lh80/b1;

    iput-object p13, p0, Lcom/anthropic/claude/logout/c;->Q:Lh80/s;

    iput-object p14, p0, Lcom/anthropic/claude/logout/c;->R:Lh80/cd;

    iput-object p15, p0, Lcom/anthropic/claude/logout/c;->S:Ld38/f7;

    move-object/from16 p1, p16

    iput-object p1, p0, Lcom/anthropic/claude/logout/c;->T:Ljava/util/List;

    move-object/from16 p1, p17

    iput-object p1, p0, Lcom/anthropic/claude/logout/c;->V:Lh80/cf;

    move-object/from16 p1, p18

    iput-object p1, p0, Lcom/anthropic/claude/logout/c;->W:Lm06/d;

    move-object/from16 p1, p19

    iput-object p1, p0, Lcom/anthropic/claude/logout/c;->X:Lh80/t;

    move-object/from16 p1, p20

    iput-object p1, p0, Lcom/anthropic/claude/logout/c;->Z:Lh80/cz;

    move-object/from16 p1, p21

    iput-object p1, p0, Lcom/anthropic/claude/logout/c;->B0:Lg82/cd;

    move-object/from16 p1, p22

    iput-object p1, p0, Lcom/anthropic/claude/logout/c;->B1:Le81/kr;

    move-object/from16 p1, p23

    iput-object p1, p0, Lcom/anthropic/claude/logout/c;->B2:Ljava/util/List;

    move-object/from16 p1, p24

    iput-object p1, p0, Lcom/anthropic/claude/logout/c;->B3:Ld38/b2;

    const/4 p1, 0x0

    invoke-static {p1}, Lh9/j;->BH(Ljava/lang/Object;)Lh9/cj;

    move-result-object p1

    iput-object p1, p0, Lcom/anthropic/claude/logout/c;->B4:Lh9/cj;

    new-instance p1, Ljava/util/LinkedHashMap;

    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/logout/c;->B7:Ljava/util/LinkedHashMap;

    invoke-static {}, Lp90/b9;->G()Lp90/c8;

    move-result-object p1

    iput-object p1, p0, Lcom/anthropic/claude/logout/c;->B8:Lp90/c8;

    return-void
.end method

.method public static J(Lg33/h;Lg56/b;)Ljava/lang/String;
    .locals 5

    iget-object v3, p0, Lg33/h;->CF:Ljava/lang/String;

    if-nez p1, :cond_0

    return-object v3

    :cond_0
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    if-eqz v2, :cond_1

    const/4 v0, 0x1

    if-eq v2, v0, :cond_1

    const/4 v0, 0x2

    if-eq v2, v0, :cond_1

    const/4 v0, 0x3

    if-eq v2, v0, :cond_1

    const/4 v0, 0x4

    if-eq v2, v0, :cond_1

    const/4 v0, 0x7

    if-eq v2, v0, :cond_1

    const/16 v0, 0x8

    if-eq v2, v0, :cond_1

    const/16 v0, 0xa

    if-eq v2, v0, :cond_1

    const/16 v0, 0xc

    const/4 v4, 0x1

    if-ne v2, v0, :cond_2

    :cond_1
    const/4 v4, 0x0

    :cond_2
    iget-object v0, p1, Lg56/b;->C:Ljava/lang/String;

    const-string v1, "account_deleted"

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_5

    iget-object v0, p1, Lg56/b;->C:Ljava/lang/String;

    const-string v1, "server_says_account_deleted"

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    sget-object v0, Lg33/h;->K2:Lg33/h;

    if-ne p0, v0, :cond_5

    :cond_3
    if-eqz v4, :cond_4

    invoke-static {p1}, Lh02/b5;->BB(Lg56/b;)Z

    move-result v0

    if-nez v0, :cond_5

    :cond_4
    return-object v3

    :cond_5
    iget-object v0, p1, Lg56/b;->C:Ljava/lang/String;

    return-object v0
.end method

.method public static K(Ljava/lang/String;Ljava/util/concurrent/CancellationException;Lg59/z;Ljava/util/Map;)V
    .locals 7

    invoke-static {p1}, Lg59/q;->J(Ljava/lang/Throwable;)Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    sget-object v0, Lg59/b1;->B:Lg59/b1;

    new-instance v1, Lcom/anthropic/claude/core/telemetry/SilentException;

    invoke-static {p1}, Li3/b;->B4(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v2

    const-string v3, "AccountLogoutCleaner."

    const-string v4, ": "

    invoke-static {v3, p0, v4, v2}, Lj7/b;->V(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    invoke-static {p0, p1, p2}, Lcom/anthropic/claude/logout/c;->Q(Ljava/lang/String;Ljava/lang/Exception;Lg59/z;)Ljava/util/List;

    move-result-object v5

    move-object v3, p2

    move-object v4, p3

    const/4 v2, 0x0

    const/16 v6, 0x12

    invoke-static/range {v0 .. v6}, Lg59/b1;->M(Lg59/b1;Ljava/lang/Throwable;Ljava/lang/String;Lg59/z;Ljava/util/Map;Ljava/util/List;I)V

    return-void
.end method

.method public static synthetic L(Ljava/lang/String;Ljava/util/concurrent/CancellationException;)V
    .locals 2

    sget-object v0, Lg59/z;->CH:Lg59/z;

    sget-object v1, Lp52/bb;->CF:Lp52/bb;

    invoke-static {p0, p1, v0, v1}, Lcom/anthropic/claude/logout/c;->K(Ljava/lang/String;Ljava/util/concurrent/CancellationException;Lg59/z;Ljava/util/Map;)V

    return-void
.end method

.method public static Q(Ljava/lang/String;Ljava/lang/Exception;Lg59/z;)Ljava/util/List;
    .locals 1

    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    move-result p2

    if-eqz p2, :cond_0

    const/4 v0, 0x1

    if-eq p2, v0, :cond_0

    const/4 v0, 0x0

    return-object v0

    :cond_0
    const-string v0, "account_logout_cleaner"

    invoke-static {p1}, Li3/b;->B4(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p1

    filled-new-array {v0, p0, p1}, [Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lp52/v;->T([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public static S(JLjava/lang/String;Lp69/g;Le82/b;)Ljava/lang/Object;
    .locals 3

    iget-object v2, p4, Le82/b;->CH:Ljava/lang/Object;

    invoke-static {v2}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p4, Le82/b;->CJ:Z

    if-eqz v0, :cond_0

    iget-object p2, p4, Le82/b;->CG:Ljava/lang/String;

    goto :goto_0

    :cond_0
    new-instance v0, Lf19/l6;

    const/16 v1, 0x15

    invoke-direct {v0, p3, v1}, Lf19/l6;-><init>(Lp69/g;B)V

    iput-object p2, p4, Le82/b;->CG:Ljava/lang/String;

    const/4 v1, 0x1

    iput-boolean v1, p4, Le82/b;->CJ:Z

    invoke-static {p0, p1, v0, p4}, Lp90/b9;->C2(JLp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v2

    sget-object v0, Lp59/b;->CF:Lp59/b;

    if-ne v2, v0, :cond_1

    return-object v0

    :cond_1
    :goto_0
    if-eqz v2, :cond_2

    return-object v2

    :cond_2
    new-instance v0, Lcom/anthropic/claude/logout/AccountLogoutCleaner$StepTimedOut;

    invoke-direct {v0, p2}, Lcom/anthropic/claude/logout/AccountLogoutCleaner$StepTimedOut;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static T(Lcom/anthropic/claude/logout/c;JLp69/g;Lp58/f;I)Ljava/lang/Object;
    .locals 3

    and-int/lit8 v0, p5, 0x1

    if-eqz v0, :cond_0

    invoke-static {}, Lh80/n;->C()J

    move-result-wide p1

    :cond_0
    invoke-static {p1, p2}, Lp80/j;->B7(J)Ljava/lang/String;

    move-result-object v0

    const-string v1, "timed out after "

    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    new-instance v1, Le82/b;

    const/4 v2, 0x5

    invoke-direct {v1, p0, p4, v2}, Le82/b;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-static {p1, p2, v0, p3, v1}, Lcom/anthropic/claude/logout/c;->S(JLjava/lang/String;Lp69/g;Le82/b;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method


# virtual methods
.method public final B(Lg33/h;ZZZZLh80/j;)Ljava/lang/Object;
    .locals 31

    move-object/from16 v10, p1

    move/from16 v12, p3

    move/from16 v13, p4

    move/from16 v14, p5

    move/from16 v15, p2

    sget-object v25, Lp51/b2;->B:Lp51/b2;

    move-object/from16 v9, p0

    iget-object v0, v9, Lcom/anthropic/claude/logout/c;->G:Lg25/d;

    move-object/from16 v26, v0

    iget-object v0, v9, Lcom/anthropic/claude/logout/c;->W:Lm06/d;

    move-object/from16 v27, v0

    sget-object v1, Lg59/z;->CG:Lg59/z;

    iget-object v0, v9, Lcom/anthropic/claude/logout/c;->V:Lh80/cf;

    move-object/from16 v23, v0

    iget-object v6, v9, Lcom/anthropic/claude/logout/c;->H:Lg56/b9;

    move-object/from16 v24, v6

    const-string v28, "AccountLogoutCleaner."

    iget-object v0, v9, Lcom/anthropic/claude/logout/c;->F:Ljava/lang/String;

    move-object/from16 v29, v0

    sget-object v11, Lg59/z;->CH:Lg59/z;

    sget-object v30, Lh80/cw;->CH:Lg65/f;

    move-object/from16 v8, p6

    iget-object v3, v8, Lh80/j;->CM:Ljava/lang/Object;

    sget-object v4, Lp59/b;->CF:Lp59/b;

    iget-byte v0, v8, Lh80/j;->CN:B

    move-object/from16 v7, v30

    move-object/from16 p4, p6

    const/16 v18, 0x0

    const/16 v22, 0x12

    const-wide/16 p1, 0x0

    const/16 p5, 0x3

    packed-switch v0, :pswitch_data_0

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    goto/16 :goto_23

    :pswitch_0
    iget-boolean v14, v8, Lh80/j;->CL:Z

    iget-boolean v13, v8, Lh80/j;->CK:Z

    iget-boolean v12, v8, Lh80/j;->CJ:Z

    iget-boolean v15, v8, Lh80/j;->CH:Z

    iget-object v10, v8, Lh80/j;->CP:Ljava/lang/Object;

    check-cast v10, Lg33/h;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    goto/16 :goto_21

    :pswitch_1
    iget-boolean v14, v8, Lh80/j;->CL:Z

    iget-boolean v13, v8, Lh80/j;->CK:Z

    iget-boolean v12, v8, Lh80/j;->CJ:Z

    iget-boolean v15, v8, Lh80/j;->CH:Z

    iget-object v2, v8, Lh80/j;->K0:Ljava/lang/Object;

    check-cast v2, Lg59/z;

    iget-object v5, v8, Lh80/j;->CG:Ljava/lang/String;

    iget-object v0, v8, Lh80/j;->JX:Ljava/lang/Object;

    check-cast v0, Lcom/anthropic/claude/logout/c;

    iget-object v10, v8, Lh80/j;->CP:Ljava/lang/Object;

    check-cast v10, Lg33/h;

    :try_start_0
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto/16 :goto_20

    :catch_0
    move-exception v3

    goto/16 :goto_1f

    :pswitch_2
    iget-boolean v14, v8, Lh80/j;->CL:Z

    iget-boolean v13, v8, Lh80/j;->CK:Z

    iget-boolean v12, v8, Lh80/j;->CJ:Z

    iget-boolean v15, v8, Lh80/j;->CH:Z

    iget-object v1, v8, Lh80/j;->K0:Ljava/lang/Object;

    check-cast v1, Lg59/z;

    iget-object v2, v8, Lh80/j;->CG:Ljava/lang/String;

    iget-object v0, v8, Lh80/j;->JX:Ljava/lang/Object;

    check-cast v0, Lcom/anthropic/claude/logout/c;

    iget-object v10, v8, Lh80/j;->CP:Ljava/lang/Object;

    check-cast v10, Lg33/h;

    :try_start_1
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    goto/16 :goto_18

    :catch_1
    move-exception v3

    goto/16 :goto_17

    :pswitch_3
    iget-boolean v14, v8, Lh80/j;->CL:Z

    iget-boolean v13, v8, Lh80/j;->CK:Z

    iget-boolean v12, v8, Lh80/j;->CJ:Z

    iget-boolean v15, v8, Lh80/j;->CH:Z

    iget-object v0, v8, Lh80/j;->K0:Ljava/lang/Object;

    move-object/from16 v19, v0

    check-cast v19, Lg59/z;

    iget-object v2, v8, Lh80/j;->CG:Ljava/lang/String;

    iget-object v0, v8, Lh80/j;->JX:Ljava/lang/Object;

    check-cast v0, Lcom/anthropic/claude/logout/c;

    iget-object v10, v8, Lh80/j;->CP:Ljava/lang/Object;

    check-cast v10, Lg33/h;

    :try_start_2
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    goto/16 :goto_13

    :catch_2
    move-exception v3

    goto/16 :goto_12

    :pswitch_4
    iget-boolean v14, v8, Lh80/j;->CL:Z

    iget-boolean v13, v8, Lh80/j;->CK:Z

    iget-boolean v12, v8, Lh80/j;->CJ:Z

    iget-boolean v15, v8, Lh80/j;->CH:Z

    iget-object v0, v8, Lh80/j;->K0:Ljava/lang/Object;

    move-object/from16 v19, v0

    check-cast v19, Lg59/z;

    iget-object v2, v8, Lh80/j;->CG:Ljava/lang/String;

    iget-object v0, v8, Lh80/j;->JX:Ljava/lang/Object;

    check-cast v0, Lcom/anthropic/claude/logout/c;

    iget-object v10, v8, Lh80/j;->CP:Ljava/lang/Object;

    check-cast v10, Lg33/h;

    :try_start_3
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_3

    goto/16 :goto_10

    :catch_3
    move-exception v3

    goto/16 :goto_f

    :pswitch_5
    iget-boolean v14, v8, Lh80/j;->CL:Z

    iget-boolean v13, v8, Lh80/j;->CK:Z

    iget-boolean v12, v8, Lh80/j;->CJ:Z

    iget-boolean v15, v8, Lh80/j;->CH:Z

    iget-object v10, v8, Lh80/j;->CP:Ljava/lang/Object;

    check-cast v10, Lg33/h;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    goto/16 :goto_d

    :pswitch_6
    iget-boolean v14, v8, Lh80/j;->CL:Z

    iget-boolean v13, v8, Lh80/j;->CK:Z

    iget-boolean v12, v8, Lh80/j;->CJ:Z

    iget-boolean v15, v8, Lh80/j;->CH:Z

    iget-object v10, v8, Lh80/j;->CP:Ljava/lang/Object;

    check-cast v10, Lg33/h;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    goto/16 :goto_c

    :pswitch_7
    iget-boolean v14, v8, Lh80/j;->CL:Z

    iget-boolean v13, v8, Lh80/j;->CK:Z

    iget-boolean v12, v8, Lh80/j;->CJ:Z

    iget-boolean v15, v8, Lh80/j;->CH:Z

    iget-object v0, v8, Lh80/j;->K0:Ljava/lang/Object;

    move-object/from16 v19, v0

    check-cast v19, Lg59/z;

    iget-object v2, v8, Lh80/j;->CG:Ljava/lang/String;

    iget-object v0, v8, Lh80/j;->JX:Ljava/lang/Object;

    check-cast v0, Lcom/anthropic/claude/logout/c;

    iget-object v10, v8, Lh80/j;->CP:Ljava/lang/Object;

    check-cast v10, Lg33/h;

    :try_start_4
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_4

    goto/16 :goto_5

    :catch_4
    move-exception v3

    goto/16 :goto_4

    :pswitch_8
    iget-boolean v14, v8, Lh80/j;->CL:Z

    iget-boolean v13, v8, Lh80/j;->CK:Z

    iget-boolean v12, v8, Lh80/j;->CJ:Z

    iget-boolean v15, v8, Lh80/j;->CH:Z

    iget-object v0, v8, Lh80/j;->K0:Ljava/lang/Object;

    move-object/from16 v19, v0

    check-cast v19, Lg59/z;

    iget-object v2, v8, Lh80/j;->CG:Ljava/lang/String;

    iget-object v0, v8, Lh80/j;->JX:Ljava/lang/Object;

    check-cast v0, Lcom/anthropic/claude/logout/c;

    iget-object v10, v8, Lh80/j;->CP:Ljava/lang/Object;

    check-cast v10, Lg33/h;

    :try_start_5
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_5

    goto :goto_2

    :catch_5
    move-exception v3

    goto :goto_1

    :pswitch_9
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    const-string v2, "logoutApi"

    if-eqz v15, :cond_1

    :try_start_6
    iget-object v3, v9, Lcom/anthropic/claude/logout/c;->B:Ld07/d;
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_8

    :try_start_7
    iput-object v10, v8, Lh80/j;->CP:Ljava/lang/Object;

    iput-object v9, v8, Lh80/j;->JX:Ljava/lang/Object;

    iput-object v2, v8, Lh80/j;->CG:Ljava/lang/String;

    iput-object v11, v8, Lh80/j;->K0:Ljava/lang/Object;

    iput-boolean v15, v8, Lh80/j;->CH:Z

    iput-boolean v12, v8, Lh80/j;->CJ:Z

    iput-boolean v13, v8, Lh80/j;->CK:Z

    iput-boolean v14, v8, Lh80/j;->CL:Z
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_7

    const/4 v0, 0x1

    :try_start_8
    iput-byte v0, v8, Lh80/j;->CN:B

    invoke-interface {v3, v8}, Ld07/d;->C(Lp58/f;)Ljava/lang/Object;

    move-result-object v0
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_6

    if-ne v0, v4, :cond_1

    goto/16 :goto_22

    :catch_6
    move-exception v3

    :goto_0
    move-object v0, v9

    move-object/from16 v19, v11

    goto :goto_1

    :catch_7
    move-exception v3

    goto :goto_0

    :catch_8
    move-exception v3

    goto :goto_0

    :goto_1
    invoke-interface/range {p6 .. p6}, Lp58/f;->getContext()Lp58/k;

    move-result-object v5

    invoke-static {v5}, Lp90/b9;->X(Lp58/k;)V

    invoke-interface/range {p6 .. p6}, Lp58/f;->getContext()Lp58/k;

    move-result-object v5

    invoke-interface {v5, v7}, Lp58/k;->F0(Lp58/j;)Lp58/h;

    move-result-object v5

    check-cast v5, Lh80/cw;

    invoke-virtual {v0, v5}, Lcom/anthropic/claude/logout/c;->R(Lh80/cw;)Ljava/util/Map;

    move-result-object v20

    instance-of v0, v3, Ljava/util/concurrent/CancellationException;

    if-eqz v0, :cond_0

    check-cast v3, Ljava/util/concurrent/CancellationException;

    move-object/from16 v0, v20

    move-object/from16 v5, v19

    invoke-static {v2, v3, v5, v0}, Lcom/anthropic/claude/logout/c;->K(Ljava/lang/String;Ljava/util/concurrent/CancellationException;Lg59/z;Ljava/util/Map;)V

    goto :goto_2

    :cond_0
    sget-object v16, Lg59/b1;->B:Lg59/b1;

    new-instance v17, Lcom/anthropic/claude/core/telemetry/SilentException;

    move-object/from16 v0, v28

    invoke-static {v0, v2}, Le8/l;->W(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    move-object/from16 v0, v17

    invoke-direct {v0, v5, v3}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    move-object/from16 v0, v19

    invoke-static {v2, v3, v0}, Lcom/anthropic/claude/logout/c;->Q(Ljava/lang/String;Ljava/lang/Exception;Lg59/z;)Ljava/util/List;

    move-result-object v21

    invoke-static/range {v16 .. v22}, Lg59/b1;->M(Lg59/b1;Ljava/lang/Throwable;Ljava/lang/String;Lg59/z;Ljava/util/Map;Ljava/util/List;I)V

    :cond_1
    :goto_2
    const-string v2, "cookieJar"

    :try_start_9
    iget-object v0, v9, Lcom/anthropic/claude/logout/c;->C:Li17/b;

    check-cast v0, Li17/p;

    invoke-virtual {v0}, Li17/p;->P()V
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_9

    goto :goto_3

    :catch_9
    move-exception v3

    invoke-interface/range {p6 .. p6}, Lp58/f;->getContext()Lp58/k;

    move-result-object v0

    invoke-static {v0}, Lp90/b9;->X(Lp58/k;)V

    invoke-interface/range {p6 .. p6}, Lp58/f;->getContext()Lp58/k;

    move-result-object v0

    invoke-interface {v0, v7}, Lp58/k;->F0(Lp58/j;)Lp58/h;

    move-result-object v0

    check-cast v0, Lh80/cw;

    invoke-virtual {v9, v0}, Lcom/anthropic/claude/logout/c;->R(Lh80/cw;)Ljava/util/Map;

    move-result-object v20

    instance-of v0, v3, Ljava/util/concurrent/CancellationException;

    if-eqz v0, :cond_2

    check-cast v3, Ljava/util/concurrent/CancellationException;

    move-object/from16 v0, v20

    invoke-static {v2, v3, v11, v0}, Lcom/anthropic/claude/logout/c;->K(Ljava/lang/String;Ljava/util/concurrent/CancellationException;Lg59/z;Ljava/util/Map;)V

    goto :goto_3

    :cond_2
    sget-object v16, Lg59/b1;->B:Lg59/b1;

    new-instance v17, Lcom/anthropic/claude/core/telemetry/SilentException;

    const-string v0, "AccountLogoutCleaner.cookieJar"

    move-object/from16 v5, v17

    invoke-direct {v5, v0, v3}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-static {v2, v3, v11}, Lcom/anthropic/claude/logout/c;->Q(Ljava/lang/String;Ljava/lang/Exception;Lg59/z;)Ljava/util/List;

    move-result-object v21

    move-object/from16 v19, v11

    invoke-static/range {v16 .. v22}, Lg59/b1;->M(Lg59/b1;Ljava/lang/Throwable;Ljava/lang/String;Lg59/z;Ljava/util/Map;Ljava/util/List;I)V

    :goto_3
    const-string v2, "work"

    move-object v0, v9

    move-object/from16 v19, v1

    :try_start_a
    new-instance p3, Lh80/k;
    :try_end_a
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_c

    move-object/from16 v3, p3

    const/4 v5, 0x0

    :try_start_b
    invoke-direct {v3, v9, v5}, Lh80/k;-><init>(Lcom/anthropic/claude/logout/c;B)V

    iput-object v10, v8, Lh80/j;->CP:Ljava/lang/Object;

    iput-object v9, v8, Lh80/j;->JX:Ljava/lang/Object;

    iput-object v2, v8, Lh80/j;->CG:Ljava/lang/String;

    iput-object v1, v8, Lh80/j;->K0:Ljava/lang/Object;

    iput-boolean v15, v8, Lh80/j;->CH:Z

    iput-boolean v12, v8, Lh80/j;->CJ:Z

    iput-boolean v13, v8, Lh80/j;->CK:Z

    iput-boolean v14, v8, Lh80/j;->CL:Z

    const/4 v3, 0x2

    iput-byte v3, v8, Lh80/j;->CN:B
    :try_end_b
    .catch Ljava/lang/Exception; {:try_start_b .. :try_end_b} :catch_b

    :try_start_c
    invoke-static/range {p0 .. p5}, Lcom/anthropic/claude/logout/c;->T(Lcom/anthropic/claude/logout/c;JLp69/g;Lp58/f;I)Ljava/lang/Object;

    move-result-object v0
    :try_end_c
    .catch Ljava/lang/Exception; {:try_start_c .. :try_end_c} :catch_a

    if-ne v0, v4, :cond_4

    goto/16 :goto_22

    :catch_a
    move-exception v3

    goto :goto_4

    :catch_b
    move-exception v3

    goto :goto_4

    :catch_c
    move-exception v3

    :goto_4
    invoke-interface/range {p6 .. p6}, Lp58/f;->getContext()Lp58/k;

    move-result-object v5

    invoke-static {v5}, Lp90/b9;->X(Lp58/k;)V

    invoke-interface/range {p6 .. p6}, Lp58/f;->getContext()Lp58/k;

    move-result-object v5

    invoke-interface {v5, v7}, Lp58/k;->F0(Lp58/j;)Lp58/h;

    move-result-object v5

    check-cast v5, Lh80/cw;

    invoke-virtual {v0, v5}, Lcom/anthropic/claude/logout/c;->R(Lh80/cw;)Ljava/util/Map;

    move-result-object v20

    instance-of v0, v3, Ljava/util/concurrent/CancellationException;

    if-eqz v0, :cond_3

    check-cast v3, Ljava/util/concurrent/CancellationException;

    move-object/from16 v0, v20

    move-object/from16 v5, v19

    invoke-static {v2, v3, v5, v0}, Lcom/anthropic/claude/logout/c;->K(Ljava/lang/String;Ljava/util/concurrent/CancellationException;Lg59/z;Ljava/util/Map;)V

    goto :goto_5

    :cond_3
    sget-object v16, Lg59/b1;->B:Lg59/b1;

    new-instance v17, Lcom/anthropic/claude/core/telemetry/SilentException;

    move-object/from16 v0, v28

    invoke-static {v0, v2}, Le8/l;->W(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    move-object/from16 v0, v17

    invoke-direct {v0, v5, v3}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    move-object/from16 v0, v19

    invoke-static {v2, v3, v0}, Lcom/anthropic/claude/logout/c;->Q(Ljava/lang/String;Ljava/lang/Exception;Lg59/z;)Ljava/util/List;

    move-result-object v21

    invoke-static/range {v16 .. v22}, Lg59/b1;->M(Lg59/b1;Ljava/lang/Throwable;Ljava/lang/String;Lg59/z;Ljava/util/Map;Ljava/util/List;I)V

    :cond_4
    :goto_5
    const-string v2, "accountClosing"

    move-object/from16 v0, v27

    move-object/from16 v19, v11

    :try_start_d
    iget-object v0, v0, Lm06/d;->CG:Ljava/lang/Object;

    check-cast v0, Lh42/n;

    invoke-virtual {v0}, Lh42/n;->invoke()Ljava/lang/Object;
    :try_end_d
    .catch Ljava/lang/Exception; {:try_start_d .. :try_end_d} :catch_d

    goto :goto_6

    :catch_d
    move-exception v3

    invoke-interface/range {p6 .. p6}, Lp58/f;->getContext()Lp58/k;

    move-result-object v0

    invoke-static {v0}, Lp90/b9;->X(Lp58/k;)V

    invoke-interface/range {p6 .. p6}, Lp58/f;->getContext()Lp58/k;

    move-result-object v0

    invoke-interface {v0, v7}, Lp58/k;->F0(Lp58/j;)Lp58/h;

    move-result-object v0

    check-cast v0, Lh80/cw;

    invoke-virtual {v9, v0}, Lcom/anthropic/claude/logout/c;->R(Lh80/cw;)Ljava/util/Map;

    move-result-object v20

    instance-of v0, v3, Ljava/util/concurrent/CancellationException;

    if-eqz v0, :cond_5

    check-cast v3, Ljava/util/concurrent/CancellationException;

    move-object/from16 v0, v20

    invoke-static {v2, v3, v11, v0}, Lcom/anthropic/claude/logout/c;->K(Ljava/lang/String;Ljava/util/concurrent/CancellationException;Lg59/z;Ljava/util/Map;)V

    goto :goto_6

    :cond_5
    sget-object v16, Lg59/b1;->B:Lg59/b1;

    new-instance v17, Lcom/anthropic/claude/core/telemetry/SilentException;

    const-string v0, "AccountLogoutCleaner.accountClosing"

    move-object/from16 v5, v17

    invoke-direct {v5, v0, v3}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-static {v2, v3, v11}, Lcom/anthropic/claude/logout/c;->Q(Ljava/lang/String;Ljava/lang/Exception;Lg59/z;)Ljava/util/List;

    move-result-object v21

    invoke-static/range {v16 .. v22}, Lg59/b1;->M(Lg59/b1;Ljava/lang/Throwable;Ljava/lang/String;Lg59/z;Ljava/util/Map;Ljava/util/List;I)V

    :goto_6
    const-string v21, "pinnedShortcuts"

    :try_start_e
    new-instance v3, Lk32/c;

    move-object/from16 v0, v29

    invoke-direct {v3, v0}, Lk32/c;-><init>(Ljava/lang/String;)V

    iget-object v2, v3, Lk32/c;->B:Ljava/lang/String;
    :try_end_e
    .catch Ljava/lang/Exception; {:try_start_e .. :try_end_e} :catch_f

    :try_start_f
    invoke-virtual {v6, v2}, Lg56/b9;->B5(Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_6

    const/4 v3, 0x0

    :cond_6
    if-eqz v3, :cond_7

    iget-object v3, v3, Lk32/c;->B:Ljava/lang/String;
    :try_end_f
    .catch Ljava/lang/Exception; {:try_start_f .. :try_end_f} :catch_e

    goto :goto_7

    :catch_e
    move-exception v3

    goto :goto_a

    :cond_7
    const/4 v3, 0x0

    :goto_7
    move-object/from16 v2, v23

    :try_start_10
    check-cast v2, Lh80/b5;
    :try_end_10
    .catch Ljava/lang/Exception; {:try_start_10 .. :try_end_10} :catch_e

    :try_start_11
    iget-object v5, v2, Lh80/b5;->C:Landroid/content/Context;

    new-instance v6, Lf33/cx1;
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_1

    const/16 v0, 0x1b

    :try_start_12
    invoke-direct {v6, v2, v0}, Lf33/cx1;-><init>(Ljava/lang/Object;B)V

    invoke-static {v5, v3, v6}, Lh69/p;->P(Landroid/content/Context;Ljava/lang/String;Lp69/g;)Z

    move-result v3

    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v3
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_0

    goto :goto_9

    :catchall_0
    move-exception v5

    goto :goto_8

    :catchall_1
    move-exception v5

    :goto_8
    :try_start_13
    new-instance v3, Lp51/l;

    invoke-direct {v3, v5}, Lp51/l;-><init>(Ljava/lang/Throwable;)V

    :goto_9
    invoke-static {v3}, Lp51/m;->B(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v5

    if-eqz v5, :cond_8

    sget-object v5, Lg56/c;->K:Ljava/util/List;

    iget-object v5, v2, Lh80/b5;->C:Landroid/content/Context;

    iget-object v2, v2, Lh80/b5;->B:Ljava/lang/String;

    invoke-static {v5, v2}, Lg56/r;->B(Landroid/content/Context;Ljava/lang/String;)Lg56/c;

    move-result-object v2

    invoke-virtual {v2}, Lg56/c;->N()V

    :cond_8
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-nez v2, :cond_a

    sget-object v2, Lg59/b1;->B:Lg59/b1;

    const-string v2, "AccountLogoutCleaner: launcher rate-limited the pin relabel"

    const/4 v0, 0x0

    new-array v3, v0, [Lg59/b2;

    const-string v5, "Log"

    invoke-static {v2, v3, v5}, Lg59/b1;->C(Ljava/lang/String;[Lg59/b2;Ljava/lang/String;)V
    :try_end_13
    .catch Ljava/lang/Exception; {:try_start_13 .. :try_end_13} :catch_f

    goto :goto_b

    :catch_f
    move-exception v3

    :goto_a
    invoke-interface/range {p6 .. p6}, Lp58/f;->getContext()Lp58/k;

    move-result-object v2

    invoke-static {v2}, Lp90/b9;->X(Lp58/k;)V

    invoke-interface/range {p6 .. p6}, Lp58/f;->getContext()Lp58/k;

    move-result-object v2

    invoke-interface {v2, v7}, Lp58/k;->F0(Lp58/j;)Lp58/h;

    move-result-object v2

    check-cast v2, Lh80/cw;

    invoke-virtual {v9, v2}, Lcom/anthropic/claude/logout/c;->R(Lh80/cw;)Ljava/util/Map;

    move-result-object v20

    instance-of v2, v3, Ljava/util/concurrent/CancellationException;

    move-object/from16 v6, v21

    if-eqz v2, :cond_9

    check-cast v3, Ljava/util/concurrent/CancellationException;

    move-object/from16 v2, v20

    invoke-static {v6, v3, v11, v2}, Lcom/anthropic/claude/logout/c;->K(Ljava/lang/String;Ljava/util/concurrent/CancellationException;Lg59/z;Ljava/util/Map;)V

    goto :goto_b

    :cond_9
    sget-object v16, Lg59/b1;->B:Lg59/b1;

    new-instance v17, Lcom/anthropic/claude/core/telemetry/SilentException;

    const-string v2, "AccountLogoutCleaner.pinnedShortcuts"

    move-object/from16 v5, v17

    invoke-direct {v5, v2, v3}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-static {v6, v3, v11}, Lcom/anthropic/claude/logout/c;->Q(Ljava/lang/String;Ljava/lang/Exception;Lg59/z;)Ljava/util/List;

    move-result-object v21

    invoke-static/range {v16 .. v22}, Lg59/b1;->M(Lg59/b1;Ljava/lang/Throwable;Ljava/lang/String;Lg59/z;Ljava/util/Map;Ljava/util/List;I)V

    :cond_a
    :goto_b
    sget-object v3, Lg33/c;->CH:Lg33/c;

    iput-object v10, v8, Lh80/j;->CP:Ljava/lang/Object;

    const/4 v6, 0x0

    iput-object v6, v8, Lh80/j;->JX:Ljava/lang/Object;

    iput-object v6, v8, Lh80/j;->CG:Ljava/lang/String;

    iput-object v6, v8, Lh80/j;->K0:Ljava/lang/Object;

    iput-boolean v15, v8, Lh80/j;->CH:Z

    iput-boolean v12, v8, Lh80/j;->CJ:Z

    iput-boolean v13, v8, Lh80/j;->CK:Z

    iput-boolean v14, v8, Lh80/j;->CL:Z

    const/4 v0, 0x3

    iput-byte v0, v8, Lh80/j;->CN:B

    invoke-virtual {v9, v3, v10, v8}, Lcom/anthropic/claude/logout/c;->P(Lg33/c;Lg33/h;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    if-eq v0, v4, :cond_1d

    :goto_c
    sget-object v3, Lg33/c;->CJ:Lg33/c;

    iput-object v10, v8, Lh80/j;->CP:Ljava/lang/Object;

    iput-boolean v15, v8, Lh80/j;->CH:Z

    iput-boolean v12, v8, Lh80/j;->CJ:Z

    iput-boolean v13, v8, Lh80/j;->CK:Z

    iput-boolean v14, v8, Lh80/j;->CL:Z

    const/4 v0, 0x4

    iput-byte v0, v8, Lh80/j;->CN:B

    invoke-virtual {v9, v3, v10, v8}, Lcom/anthropic/claude/logout/c;->P(Lg33/c;Lg33/h;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    if-eq v0, v4, :cond_1d

    :goto_d
    const-string v2, "storage"

    :try_start_14
    iget-object v3, v9, Lcom/anthropic/claude/logout/c;->X:Lh80/t;

    iget-boolean v0, v10, Lg33/h;->CP:Z

    iput-object v10, v8, Lh80/j;->CP:Ljava/lang/Object;

    iput-object v9, v8, Lh80/j;->JX:Ljava/lang/Object;

    iput-object v2, v8, Lh80/j;->CG:Ljava/lang/String;

    iput-object v11, v8, Lh80/j;->K0:Ljava/lang/Object;

    iput-boolean v15, v8, Lh80/j;->CH:Z

    iput-boolean v12, v8, Lh80/j;->CJ:Z

    iput-boolean v13, v8, Lh80/j;->CK:Z

    iput-boolean v14, v8, Lh80/j;->CL:Z

    const/4 v5, 0x5

    iput-byte v5, v8, Lh80/j;->CN:B

    check-cast v3, Lh80/v;

    new-instance v5, Le87/d;

    const/4 v6, 0x3

    invoke-direct {v5, v3, v8, v6}, Le87/d;-><init>(Ljava/lang/Object;Lp58/f;B)V

    move-object/from16 v6, v29

    invoke-virtual {v3, v6, v13, v0, v5}, Lh80/v;->B(Ljava/lang/String;ZZLe87/d;)Ljava/lang/Object;

    move-result-object v0
    :try_end_14
    .catch Ljava/lang/Exception; {:try_start_14 .. :try_end_14} :catch_10

    if-ne v0, v4, :cond_c

    goto/16 :goto_22

    :goto_e
    move-object v0, v9

    move-object/from16 v19, v11

    goto :goto_f

    :catch_10
    move-exception v3

    goto :goto_e

    :goto_f
    invoke-interface/range {p6 .. p6}, Lp58/f;->getContext()Lp58/k;

    move-result-object v5

    invoke-static {v5}, Lp90/b9;->X(Lp58/k;)V

    invoke-interface/range {p6 .. p6}, Lp58/f;->getContext()Lp58/k;

    move-result-object v5

    invoke-interface {v5, v7}, Lp58/k;->F0(Lp58/j;)Lp58/h;

    move-result-object v5

    check-cast v5, Lh80/cw;

    invoke-virtual {v0, v5}, Lcom/anthropic/claude/logout/c;->R(Lh80/cw;)Ljava/util/Map;

    move-result-object v20

    instance-of v0, v3, Ljava/util/concurrent/CancellationException;

    move-object/from16 v5, v19

    if-eqz v0, :cond_b

    check-cast v3, Ljava/util/concurrent/CancellationException;

    move-object/from16 v0, v20

    invoke-static {v2, v3, v5, v0}, Lcom/anthropic/claude/logout/c;->K(Ljava/lang/String;Ljava/util/concurrent/CancellationException;Lg59/z;Ljava/util/Map;)V

    goto :goto_10

    :cond_b
    sget-object v16, Lg59/b1;->B:Lg59/b1;

    new-instance v17, Lcom/anthropic/claude/core/telemetry/SilentException;

    move-object/from16 v0, v28

    invoke-static {v0, v2}, Le8/l;->W(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    move-object/from16 v6, v17

    invoke-direct {v6, v0, v3}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-static {v2, v3, v5}, Lcom/anthropic/claude/logout/c;->Q(Ljava/lang/String;Ljava/lang/Exception;Lg59/z;)Ljava/util/List;

    move-result-object v21

    invoke-static/range {v16 .. v22}, Lg59/b1;->M(Lg59/b1;Ljava/lang/Throwable;Ljava/lang/String;Lg59/z;Ljava/util/Map;Ljava/util/List;I)V

    :cond_c
    :goto_10
    iget-object v0, v9, Lcom/anthropic/claude/logout/c;->J:Lg12/b;

    iget-object v2, v9, Lcom/anthropic/claude/logout/c;->K:Lg12/j;

    invoke-interface {v2}, Lg12/j;->C()Lp90/b4;

    move-result-object v2

    new-instance v3, Lh34/l8;

    invoke-direct {v3, v9}, Lh34/l8;-><init>(Lcom/anthropic/claude/logout/c;)V

    const/4 v5, 0x4

    invoke-static {v0, v2, v5, v3}, Lp90/b9;->BD(Lp90/b8;Lp58/k;ILp69/j;)Lp90/cx;

    const-string v2, "restoreCredential"

    :try_start_15
    invoke-static {}, Lh80/n;->B()J

    move-result-wide v6

    const-string v16, "timed out"

    new-instance v3, Lcom/anthropic/claude/logout/b;

    invoke-direct {v3, v9}, Lcom/anthropic/claude/logout/b;-><init>(Lcom/anthropic/claude/logout/c;)V

    iput-object v10, v8, Lh80/j;->CP:Ljava/lang/Object;

    iput-object v9, v8, Lh80/j;->JX:Ljava/lang/Object;

    iput-object v2, v8, Lh80/j;->CG:Ljava/lang/String;
    :try_end_15
    .catch Ljava/lang/Exception; {:try_start_15 .. :try_end_15} :catch_15

    :try_start_16
    iput-object v1, v8, Lh80/j;->K0:Ljava/lang/Object;

    iput-boolean v15, v8, Lh80/j;->CH:Z

    iput-boolean v12, v8, Lh80/j;->CJ:Z

    iput-boolean v13, v8, Lh80/j;->CK:Z

    iput-boolean v14, v8, Lh80/j;->CL:Z
    :try_end_16
    .catch Ljava/lang/Exception; {:try_start_16 .. :try_end_16} :catch_14

    const/4 v0, 0x6

    :try_start_17
    iput-byte v0, v8, Lh80/j;->CN:B
    :try_end_17
    .catch Ljava/lang/Exception; {:try_start_17 .. :try_end_17} :catch_13

    :try_start_18
    new-instance v0, Le82/b;
    :try_end_18
    .catch Ljava/lang/Exception; {:try_start_18 .. :try_end_18} :catch_12

    const/4 v5, 0x5

    :try_start_19
    invoke-direct {v0, v9, v8, v5}, Le82/b;-><init>(Ljava/lang/Object;Lp58/f;B)V

    move-object/from16 v5, v16

    invoke-static {v6, v7, v5, v3, v0}, Lcom/anthropic/claude/logout/c;->S(JLjava/lang/String;Lp69/g;Le82/b;)Ljava/lang/Object;

    move-result-object v0
    :try_end_19
    .catch Ljava/lang/Exception; {:try_start_19 .. :try_end_19} :catch_11

    if-ne v0, v4, :cond_e

    goto/16 :goto_22

    :catch_11
    move-exception v3

    goto :goto_11

    :catch_12
    move-exception v3

    :goto_11
    move-object v0, v9

    move-object/from16 v19, v1

    goto :goto_12

    :catch_13
    move-exception v3

    goto :goto_11

    :catch_14
    move-exception v3

    goto :goto_11

    :catch_15
    move-exception v3

    goto :goto_11

    :goto_12
    invoke-interface/range {p6 .. p6}, Lp58/f;->getContext()Lp58/k;

    move-result-object v5

    invoke-static {v5}, Lp90/b9;->X(Lp58/k;)V

    invoke-interface/range {p6 .. p6}, Lp58/f;->getContext()Lp58/k;

    move-result-object v5

    move-object/from16 v6, v30

    invoke-interface {v5, v6}, Lp58/k;->F0(Lp58/j;)Lp58/h;

    move-result-object v5

    check-cast v5, Lh80/cw;

    invoke-virtual {v0, v5}, Lcom/anthropic/claude/logout/c;->R(Lh80/cw;)Ljava/util/Map;

    move-result-object v20

    instance-of v0, v3, Ljava/util/concurrent/CancellationException;

    move-object/from16 v5, v19

    if-eqz v0, :cond_d

    check-cast v3, Ljava/util/concurrent/CancellationException;

    move-object/from16 v0, v20

    invoke-static {v2, v3, v5, v0}, Lcom/anthropic/claude/logout/c;->K(Ljava/lang/String;Ljava/util/concurrent/CancellationException;Lg59/z;Ljava/util/Map;)V

    goto :goto_13

    :cond_d
    sget-object v16, Lg59/b1;->B:Lg59/b1;

    new-instance v17, Lcom/anthropic/claude/core/telemetry/SilentException;

    move-object/from16 v0, v28

    invoke-static {v0, v2}, Le8/l;->W(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    move-object/from16 v6, v17

    invoke-direct {v6, v0, v3}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-static {v2, v3, v5}, Lcom/anthropic/claude/logout/c;->Q(Ljava/lang/String;Ljava/lang/Exception;Lg59/z;)Ljava/util/List;

    move-result-object v21

    invoke-static/range {v16 .. v22}, Lg59/b1;->M(Lg59/b1;Ljava/lang/Throwable;Ljava/lang/String;Lg59/z;Ljava/util/Map;Ljava/util/List;I)V

    :cond_e
    :goto_13
    const-string v2, "scopedTmpDir"

    move-object/from16 v0, v26

    move-object/from16 v3, v29

    const/4 v6, 0x0

    :try_start_1a
    invoke-virtual {v0, v3}, Lg25/d;->B(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_10

    sget-object v0, Lg59/b1;->B:Lg59/b1;

    const-string v0, "AccountLogoutCleaner: scoped tmp delete incomplete"
    :try_end_1a
    .catch Ljava/lang/Exception; {:try_start_1a .. :try_end_1a} :catch_17

    :try_start_1b
    new-array v3, v6, [Lg59/b2;

    const-string v5, "Log"

    invoke-static {v0, v3, v5}, Lg59/b1;->C(Ljava/lang/String;[Lg59/b2;Ljava/lang/String;)V
    :try_end_1b
    .catch Ljava/lang/Exception; {:try_start_1b .. :try_end_1b} :catch_16

    goto :goto_15

    :catch_16
    move-exception v3

    goto :goto_14

    :catch_17
    move-exception v3

    :goto_14
    invoke-interface/range {p6 .. p6}, Lp58/f;->getContext()Lp58/k;

    move-result-object v0

    invoke-static {v0}, Lp90/b9;->X(Lp58/k;)V

    invoke-interface/range {p6 .. p6}, Lp58/f;->getContext()Lp58/k;

    move-result-object v0

    move-object/from16 v5, v30

    invoke-interface {v0, v5}, Lp58/k;->F0(Lp58/j;)Lp58/h;

    move-result-object v0

    check-cast v0, Lh80/cw;

    invoke-virtual {v9, v0}, Lcom/anthropic/claude/logout/c;->R(Lh80/cw;)Ljava/util/Map;

    move-result-object v20

    instance-of v0, v3, Ljava/util/concurrent/CancellationException;

    if-eqz v0, :cond_f

    check-cast v3, Ljava/util/concurrent/CancellationException;

    move-object/from16 v0, v20

    invoke-static {v2, v3, v11, v0}, Lcom/anthropic/claude/logout/c;->K(Ljava/lang/String;Ljava/util/concurrent/CancellationException;Lg59/z;Ljava/util/Map;)V

    goto :goto_15

    :cond_f
    sget-object v16, Lg59/b1;->B:Lg59/b1;

    new-instance v17, Lcom/anthropic/claude/core/telemetry/SilentException;

    const-string v0, "AccountLogoutCleaner.scopedTmpDir"

    move-object/from16 v5, v17

    invoke-direct {v5, v0, v3}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-static {v2, v3, v11}, Lcom/anthropic/claude/logout/c;->Q(Ljava/lang/String;Ljava/lang/Exception;Lg59/z;)Ljava/util/List;

    move-result-object v21

    move-object/from16 v19, v11

    invoke-static/range {v16 .. v22}, Lg59/b1;->M(Lg59/b1;Ljava/lang/Throwable;Ljava/lang/String;Lg59/z;Ljava/util/Map;Ljava/util/List;I)V

    :cond_10
    :goto_15
    const-string v2, "rememberedPhoto"

    :try_start_1c
    new-instance p3, Lh80/h;

    move-object/from16 v0, p3

    invoke-direct {v0, v9, v10, v6}, Lh80/h;-><init>(Lcom/anthropic/claude/logout/c;Lg33/h;B)V

    iput-object v10, v8, Lh80/j;->CP:Ljava/lang/Object;

    iput-object v9, v8, Lh80/j;->JX:Ljava/lang/Object;

    iput-object v2, v8, Lh80/j;->CG:Ljava/lang/String;

    iput-object v1, v8, Lh80/j;->K0:Ljava/lang/Object;

    iput-boolean v15, v8, Lh80/j;->CH:Z

    iput-boolean v12, v8, Lh80/j;->CJ:Z

    iput-boolean v13, v8, Lh80/j;->CK:Z

    iput-boolean v14, v8, Lh80/j;->CL:Z

    const/4 v0, 0x7

    iput-byte v0, v8, Lh80/j;->CN:B
    :try_end_1c
    .catch Ljava/lang/Exception; {:try_start_1c .. :try_end_1c} :catch_19

    :try_start_1d
    invoke-static/range {p0 .. p5}, Lcom/anthropic/claude/logout/c;->T(Lcom/anthropic/claude/logout/c;JLp69/g;Lp58/f;I)Ljava/lang/Object;

    move-result-object v0
    :try_end_1d
    .catch Ljava/lang/Exception; {:try_start_1d .. :try_end_1d} :catch_18

    if-ne v0, v4, :cond_12

    goto/16 :goto_22

    :catch_18
    move-exception v3

    :goto_16
    move-object v0, v9

    goto :goto_17

    :catch_19
    move-exception v3

    goto :goto_16

    :goto_17
    invoke-interface/range {p6 .. p6}, Lp58/f;->getContext()Lp58/k;

    move-result-object v5

    invoke-static {v5}, Lp90/b9;->X(Lp58/k;)V

    invoke-interface/range {p6 .. p6}, Lp58/f;->getContext()Lp58/k;

    move-result-object v5

    move-object/from16 v6, v30

    invoke-interface {v5, v6}, Lp58/k;->F0(Lp58/j;)Lp58/h;

    move-result-object v5

    check-cast v5, Lh80/cw;

    invoke-virtual {v0, v5}, Lcom/anthropic/claude/logout/c;->R(Lh80/cw;)Ljava/util/Map;

    move-result-object v20

    instance-of v0, v3, Ljava/util/concurrent/CancellationException;

    if-eqz v0, :cond_11

    check-cast v3, Ljava/util/concurrent/CancellationException;

    move-object/from16 v0, v20

    invoke-static {v2, v3, v1, v0}, Lcom/anthropic/claude/logout/c;->K(Ljava/lang/String;Ljava/util/concurrent/CancellationException;Lg59/z;Ljava/util/Map;)V

    goto :goto_18

    :cond_11
    sget-object v16, Lg59/b1;->B:Lg59/b1;

    new-instance v17, Lcom/anthropic/claude/core/telemetry/SilentException;

    move-object/from16 v0, v28

    invoke-static {v0, v2}, Le8/l;->W(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    move-object/from16 v5, v17

    invoke-direct {v5, v0, v3}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-static {v2, v3, v1}, Lcom/anthropic/claude/logout/c;->Q(Ljava/lang/String;Ljava/lang/Exception;Lg59/z;)Ljava/util/List;

    move-result-object v21

    move-object/from16 v19, v1

    invoke-static/range {v16 .. v22}, Lg59/b1;->M(Lg59/b1;Ljava/lang/Throwable;Ljava/lang/String;Lg59/z;Ljava/util/Map;Ljava/util/List;I)V

    :cond_12
    :goto_18
    const-string v5, "scopedFilesDir"

    move-object/from16 v6, v29

    move-object/from16 v7, v30

    move-object/from16 v19, v11

    :try_start_1e
    sget-object v0, Lg25/j;->K:Lg25/h;

    move-object/from16 v0, v26

    iget-object v0, v0, Lg25/d;->B:Lg79/c;

    sget-object v1, Lg25/j;->L:Lo98/d;

    new-instance v2, Lg25/c;
    :try_end_1e
    .catch Ljava/lang/Exception; {:try_start_1e .. :try_end_1e} :catch_1b

    const/4 v3, 0x3

    :try_start_1f
    invoke-direct {v2, v6, v0, v3}, Lg25/c;-><init>(Ljava/lang/String;Lg79/c;B)V

    invoke-virtual {v1, v2}, Lo98/d;->BQ(Lp69/b;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_14

    sget-object v0, Lg59/b1;->B:Lg59/b1;

    const-string v0, "AccountLogoutCleaner: scoped files delete incomplete"

    const/4 v1, 0x0

    new-array v1, v1, [Lg59/b2;

    const-string v2, "Log"

    invoke-static {v0, v1, v2}, Lg59/b1;->C(Ljava/lang/String;[Lg59/b2;Ljava/lang/String;)V
    :try_end_1f
    .catch Ljava/lang/Exception; {:try_start_1f .. :try_end_1f} :catch_1a

    goto :goto_1a

    :catch_1a
    move-exception v3

    goto :goto_19

    :catch_1b
    move-exception v3

    :goto_19
    invoke-interface/range {p6 .. p6}, Lp58/f;->getContext()Lp58/k;

    move-result-object v0

    invoke-static {v0}, Lp90/b9;->X(Lp58/k;)V

    invoke-interface/range {p6 .. p6}, Lp58/f;->getContext()Lp58/k;

    move-result-object v0

    invoke-interface {v0, v7}, Lp58/k;->F0(Lp58/j;)Lp58/h;

    move-result-object v0

    check-cast v0, Lh80/cw;

    invoke-virtual {v9, v0}, Lcom/anthropic/claude/logout/c;->R(Lh80/cw;)Ljava/util/Map;

    move-result-object v20

    instance-of v0, v3, Ljava/util/concurrent/CancellationException;

    if-eqz v0, :cond_13

    check-cast v3, Ljava/util/concurrent/CancellationException;

    move-object/from16 v0, v20

    invoke-static {v5, v3, v11, v0}, Lcom/anthropic/claude/logout/c;->K(Ljava/lang/String;Ljava/util/concurrent/CancellationException;Lg59/z;Ljava/util/Map;)V

    goto :goto_1a

    :cond_13
    sget-object v16, Lg59/b1;->B:Lg59/b1;

    new-instance v17, Lcom/anthropic/claude/core/telemetry/SilentException;

    const-string v0, "AccountLogoutCleaner.scopedFilesDir"

    move-object/from16 v1, v17

    invoke-direct {v1, v0, v3}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-static {v5, v3, v11}, Lcom/anthropic/claude/logout/c;->Q(Ljava/lang/String;Ljava/lang/Exception;Lg59/z;)Ljava/util/List;

    move-result-object v21

    invoke-static/range {v16 .. v22}, Lg59/b1;->M(Lg59/b1;Ljava/lang/Throwable;Ljava/lang/String;Lg59/z;Ljava/util/Map;Ljava/util/List;I)V

    :cond_14
    :goto_1a
    const-string v5, "externalTmpDir"

    move-object/from16 v0, v23

    :try_start_20
    check-cast v0, Lh80/b5;

    iget-object v0, v0, Lh80/b5;->C:Landroid/content/Context;

    invoke-static {v0}, Lf07/bs;->B6(Landroid/content/Context;)V
    :try_end_20
    .catch Ljava/lang/Exception; {:try_start_20 .. :try_end_20} :catch_1c

    goto :goto_1b

    :catch_1c
    move-exception v3

    invoke-interface/range {p6 .. p6}, Lp58/f;->getContext()Lp58/k;

    move-result-object v0

    invoke-static {v0}, Lp90/b9;->X(Lp58/k;)V

    invoke-interface/range {p6 .. p6}, Lp58/f;->getContext()Lp58/k;

    move-result-object v0

    invoke-interface {v0, v7}, Lp58/k;->F0(Lp58/j;)Lp58/h;

    move-result-object v0

    check-cast v0, Lh80/cw;

    invoke-virtual {v9, v0}, Lcom/anthropic/claude/logout/c;->R(Lh80/cw;)Ljava/util/Map;

    move-result-object v20

    instance-of v0, v3, Ljava/util/concurrent/CancellationException;

    if-eqz v0, :cond_15

    check-cast v3, Ljava/util/concurrent/CancellationException;

    move-object/from16 v0, v20

    invoke-static {v5, v3, v11, v0}, Lcom/anthropic/claude/logout/c;->K(Ljava/lang/String;Ljava/util/concurrent/CancellationException;Lg59/z;Ljava/util/Map;)V

    goto :goto_1b

    :cond_15
    sget-object v16, Lg59/b1;->B:Lg59/b1;

    new-instance v17, Lcom/anthropic/claude/core/telemetry/SilentException;

    const-string v0, "AccountLogoutCleaner.externalTmpDir"

    move-object/from16 v1, v17

    invoke-direct {v1, v0, v3}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-static {v5, v3, v11}, Lcom/anthropic/claude/logout/c;->Q(Ljava/lang/String;Ljava/lang/Exception;Lg59/z;)Ljava/util/List;

    move-result-object v21

    invoke-static/range {v16 .. v22}, Lg59/b1;->M(Lg59/b1;Ljava/lang/Throwable;Ljava/lang/String;Lg59/z;Ljava/util/Map;Ljava/util/List;I)V

    :goto_1b
    const-string v5, "hubDebugConfig"

    move-object/from16 v0, v23

    :try_start_21
    check-cast v0, Lh80/b5;

    iget-object v0, v0, Lh80/b5;->F:Lg56/q;

    invoke-virtual {v0}, Lg56/q;->B()V
    :try_end_21
    .catch Ljava/lang/Exception; {:try_start_21 .. :try_end_21} :catch_1d

    goto :goto_1c

    :catch_1d
    move-exception v3

    invoke-interface/range {p6 .. p6}, Lp58/f;->getContext()Lp58/k;

    move-result-object v0

    invoke-static {v0}, Lp90/b9;->X(Lp58/k;)V

    invoke-interface/range {p6 .. p6}, Lp58/f;->getContext()Lp58/k;

    move-result-object v0

    invoke-interface {v0, v7}, Lp58/k;->F0(Lp58/j;)Lp58/h;

    move-result-object v0

    check-cast v0, Lh80/cw;

    invoke-virtual {v9, v0}, Lcom/anthropic/claude/logout/c;->R(Lh80/cw;)Ljava/util/Map;

    move-result-object v20

    instance-of v0, v3, Ljava/util/concurrent/CancellationException;

    if-eqz v0, :cond_16

    check-cast v3, Ljava/util/concurrent/CancellationException;

    move-object/from16 v0, v20

    invoke-static {v5, v3, v11, v0}, Lcom/anthropic/claude/logout/c;->K(Ljava/lang/String;Ljava/util/concurrent/CancellationException;Lg59/z;Ljava/util/Map;)V

    goto :goto_1c

    :cond_16
    sget-object v16, Lg59/b1;->B:Lg59/b1;

    new-instance v17, Lcom/anthropic/claude/core/telemetry/SilentException;

    const-string v0, "AccountLogoutCleaner.hubDebugConfig"

    move-object/from16 v1, v17

    invoke-direct {v1, v0, v3}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-static {v5, v3, v11}, Lcom/anthropic/claude/logout/c;->Q(Ljava/lang/String;Ljava/lang/Exception;Lg59/z;)Ljava/util/List;

    move-result-object v21

    invoke-static/range {v16 .. v22}, Lg59/b1;->M(Lg59/b1;Ljava/lang/Throwable;Ljava/lang/String;Lg59/z;Ljava/util/Map;Ljava/util/List;I)V

    :goto_1c
    if-nez v14, :cond_1b

    const-string v5, "parkedLink"

    if-nez v15, :cond_17

    move-object/from16 v0, v24

    :try_start_22
    invoke-static {v0, v6}, Lf08/b;->C1(Lg56/g;Ljava/lang/String;)Lg33/h;

    move-result-object v0
    :try_end_22
    .catch Ljava/lang/Exception; {:try_start_22 .. :try_end_22} :catch_1e

    const/4 v1, 0x1

    if-ne v0, v10, :cond_17

    goto :goto_1e

    :catch_1e
    move-exception v3

    :goto_1d
    move-object v0, v9

    move-object v2, v11

    goto :goto_1f

    :cond_17
    const/4 v1, 0x0

    :goto_1e
    :try_start_23
    iget-object v3, v9, Lcom/anthropic/claude/logout/c;->R:Lh80/cd;

    iget-object v6, v9, Lcom/anthropic/claude/logout/c;->F:Ljava/lang/String;
    :try_end_23
    .catch Ljava/lang/Exception; {:try_start_23 .. :try_end_23} :catch_21

    move-object v2, v10

    if-eqz v1, :cond_18

    :try_start_24
    sget-object v2, Lg33/h;->K6:Lg33/h;
    :try_end_24
    .catch Ljava/lang/Exception; {:try_start_24 .. :try_end_24} :catch_1e

    :cond_18
    :try_start_25
    iput-object v10, v8, Lh80/j;->CP:Ljava/lang/Object;

    iput-object v9, v8, Lh80/j;->JX:Ljava/lang/Object;

    iput-object v5, v8, Lh80/j;->CG:Ljava/lang/String;

    iput-object v11, v8, Lh80/j;->K0:Ljava/lang/Object;

    iput-boolean v15, v8, Lh80/j;->CH:Z

    iput-boolean v12, v8, Lh80/j;->CJ:Z

    iput-boolean v13, v8, Lh80/j;->CK:Z

    iput-boolean v14, v8, Lh80/j;->CL:Z

    const/16 v0, 0x8

    iput-byte v0, v8, Lh80/j;->CN:B
    :try_end_25
    .catch Ljava/lang/Exception; {:try_start_25 .. :try_end_25} :catch_21

    :try_start_26
    check-cast v3, Ld44/fn;

    iget-object v0, v3, Ld44/fn;->F:Lg12/j;

    invoke-interface {v0}, Lg12/j;->B()Lp90/b4;

    move-result-object v0
    :try_end_26
    .catch Ljava/lang/Exception; {:try_start_26 .. :try_end_26} :catch_20

    :try_start_27
    new-instance v1, Ld37/fh;

    invoke-direct {v1, v3, v6, v12, v2}, Ld37/fh;-><init>(Ld44/fn;Ljava/lang/String;ZLg33/h;)V

    invoke-static {v0, v1, v8}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v0
    :try_end_27
    .catch Ljava/lang/Exception; {:try_start_27 .. :try_end_27} :catch_1f

    if-eq v0, v4, :cond_19

    move-object/from16 v0, v25

    :cond_19
    if-ne v0, v4, :cond_1b

    goto :goto_22

    :catch_1f
    move-exception v3

    goto :goto_1d

    :catch_20
    move-exception v3

    goto :goto_1d

    :catch_21
    move-exception v3

    goto :goto_1d

    :goto_1f
    invoke-interface/range {p6 .. p6}, Lp58/f;->getContext()Lp58/k;

    move-result-object v1

    invoke-static {v1}, Lp90/b9;->X(Lp58/k;)V

    invoke-interface/range {p6 .. p6}, Lp58/f;->getContext()Lp58/k;

    move-result-object v1

    invoke-interface {v1, v7}, Lp58/k;->F0(Lp58/j;)Lp58/h;

    move-result-object v1

    check-cast v1, Lh80/cw;

    invoke-virtual {v0, v1}, Lcom/anthropic/claude/logout/c;->R(Lh80/cw;)Ljava/util/Map;

    move-result-object v20

    instance-of v0, v3, Ljava/util/concurrent/CancellationException;

    if-eqz v0, :cond_1a

    check-cast v3, Ljava/util/concurrent/CancellationException;

    move-object/from16 v0, v20

    invoke-static {v5, v3, v2, v0}, Lcom/anthropic/claude/logout/c;->K(Ljava/lang/String;Ljava/util/concurrent/CancellationException;Lg59/z;Ljava/util/Map;)V

    goto :goto_20

    :cond_1a
    sget-object v16, Lg59/b1;->B:Lg59/b1;

    new-instance v17, Lcom/anthropic/claude/core/telemetry/SilentException;

    move-object/from16 v0, v28

    invoke-static {v0, v5}, Le8/l;->W(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    move-object/from16 v1, v17

    invoke-direct {v1, v0, v3}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-static {v5, v3, v2}, Lcom/anthropic/claude/logout/c;->Q(Ljava/lang/String;Ljava/lang/Exception;Lg59/z;)Ljava/util/List;

    move-result-object v21

    move-object/from16 v19, v2

    invoke-static/range {v16 .. v22}, Lg59/b1;->M(Lg59/b1;Ljava/lang/Throwable;Ljava/lang/String;Lg59/z;Ljava/util/Map;Ljava/util/List;I)V

    :cond_1b
    :goto_20
    if-nez v14, :cond_1c

    sget-object v3, Lg33/c;->CK:Lg33/c;

    iput-object v10, v8, Lh80/j;->CP:Ljava/lang/Object;

    const/4 v6, 0x0

    iput-object v6, v8, Lh80/j;->JX:Ljava/lang/Object;

    iput-object v6, v8, Lh80/j;->CG:Ljava/lang/String;

    iput-object v6, v8, Lh80/j;->K0:Ljava/lang/Object;

    iput-boolean v15, v8, Lh80/j;->CH:Z

    iput-boolean v12, v8, Lh80/j;->CJ:Z

    iput-boolean v13, v8, Lh80/j;->CK:Z

    iput-boolean v14, v8, Lh80/j;->CL:Z

    const/16 v0, 0x9

    iput-byte v0, v8, Lh80/j;->CN:B

    invoke-virtual {v9, v3, v10, v8}, Lcom/anthropic/claude/logout/c;->P(Lg33/c;Lg33/h;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    if-eq v0, v4, :cond_1d

    :cond_1c
    :goto_21
    sget-object v3, Lg33/c;->CL:Lg33/c;

    const/4 v6, 0x0

    iput-object v6, v8, Lh80/j;->CP:Ljava/lang/Object;

    iput-object v6, v8, Lh80/j;->JX:Ljava/lang/Object;

    iput-object v6, v8, Lh80/j;->CG:Ljava/lang/String;

    iput-object v6, v8, Lh80/j;->K0:Ljava/lang/Object;

    iput-boolean v15, v8, Lh80/j;->CH:Z

    iput-boolean v12, v8, Lh80/j;->CJ:Z

    iput-boolean v13, v8, Lh80/j;->CK:Z

    iput-boolean v14, v8, Lh80/j;->CL:Z

    const/16 v0, 0xa

    iput-byte v0, v8, Lh80/j;->CN:B

    invoke-virtual {v9, v3, v10, v8}, Lcom/anthropic/claude/logout/c;->P(Lg33/c;Lg33/h;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v4, :cond_1e

    :cond_1d
    :goto_22
    return-object v4

    :cond_1e
    :goto_23
    const-string v5, "knownAccount"

    move-object/from16 v0, v27

    :try_start_28
    iget-object v0, v0, Lm06/d;->CJ:Ljava/lang/Object;

    check-cast v0, Lh34/ff;

    invoke-virtual {v0}, Lh34/ff;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    move-object/from16 v1, v29

    move-object/from16 v6, v24

    invoke-virtual {v6, v1, v0}, Lg56/b9;->BX(Ljava/lang/String;Z)V

    invoke-virtual {v6, v1}, Lg56/b9;->L(Ljava/lang/String;)V
    :try_end_28
    .catch Ljava/lang/Exception; {:try_start_28 .. :try_end_28} :catch_22

    goto :goto_24

    :catch_22
    move-exception v3

    invoke-interface/range {p6 .. p6}, Lp58/f;->getContext()Lp58/k;

    move-result-object v0

    invoke-static {v0}, Lp90/b9;->X(Lp58/k;)V

    invoke-interface/range {p6 .. p6}, Lp58/f;->getContext()Lp58/k;

    move-result-object v0

    invoke-interface {v0, v7}, Lp58/k;->F0(Lp58/j;)Lp58/h;

    move-result-object v0

    check-cast v0, Lh80/cw;

    invoke-virtual {v9, v0}, Lcom/anthropic/claude/logout/c;->R(Lh80/cw;)Ljava/util/Map;

    move-result-object v4

    instance-of v0, v3, Ljava/util/concurrent/CancellationException;

    if-eqz v0, :cond_1f

    check-cast v3, Ljava/util/concurrent/CancellationException;

    invoke-static {v5, v3, v11, v4}, Lcom/anthropic/claude/logout/c;->K(Ljava/lang/String;Ljava/util/concurrent/CancellationException;Lg59/z;Ljava/util/Map;)V

    goto :goto_24

    :cond_1f
    sget-object v0, Lg59/b1;->B:Lg59/b1;

    new-instance v1, Lcom/anthropic/claude/core/telemetry/SilentException;

    const-string v2, "AccountLogoutCleaner.knownAccount"

    invoke-direct {v1, v2, v3}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-static {v5, v3, v11}, Lcom/anthropic/claude/logout/c;->Q(Ljava/lang/String;Ljava/lang/Exception;Lg59/z;)Ljava/util/List;

    move-result-object v5

    move-object v3, v11

    const/4 v2, 0x0

    const/16 v6, 0x12

    invoke-static/range {v0 .. v6}, Lg59/b1;->M(Lg59/b1;Ljava/lang/Throwable;Ljava/lang/String;Lg59/z;Ljava/util/Map;Ljava/util/List;I)V

    :goto_24
    const-string v4, "notifications"

    :try_start_29
    check-cast v23, Lh80/b5;

    move-object/from16 v0, v23

    iget-object v5, v0, Lh80/b5;->C:Landroid/content/Context;

    iget-object v6, v0, Lh80/b5;->B:Ljava/lang/String;

    sget-object v16, Lg42/bd;->B:Ljava/lang/Object;

    monitor-enter v16
    :try_end_29
    .catch Ljava/lang/Exception; {:try_start_29 .. :try_end_29} :catch_23

    :try_start_2a
    const-class v0, Landroid/app/NotificationManager;

    invoke-virtual {v5, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/app/NotificationManager;

    if-eqz v3, :cond_20

    new-instance v0, Lg39/f;

    const/4 v1, 0x0

    invoke-direct {v0, v6, v1}, Lg39/f;-><init>(Ljava/lang/String;B)V

    invoke-static {v5, v3, v0}, Lg42/b6;->BC(Landroid/content/Context;Landroid/app/NotificationManager;Lp69/g;)V

    invoke-static {v3, v6}, Lg40/c;->F(Landroid/app/NotificationManager;Ljava/lang/String;)V

    invoke-static {}, Lg42/bj;->H()V
    :try_end_2a
    .catchall {:try_start_2a .. :try_end_2a} :catchall_2

    :cond_20
    :try_start_2b
    monitor-exit v16

    goto :goto_25

    :catchall_2
    move-exception v0

    monitor-exit v16

    throw v0
    :try_end_2b
    .catch Ljava/lang/Exception; {:try_start_2b .. :try_end_2b} :catch_23

    :catch_23
    move-exception v3

    invoke-interface/range {p6 .. p6}, Lp58/f;->getContext()Lp58/k;

    move-result-object v0

    invoke-static {v0}, Lp90/b9;->X(Lp58/k;)V

    invoke-interface/range {p6 .. p6}, Lp58/f;->getContext()Lp58/k;

    move-result-object v0

    invoke-interface {v0, v7}, Lp58/k;->F0(Lp58/j;)Lp58/h;

    move-result-object v0

    check-cast v0, Lh80/cw;

    invoke-virtual {v9, v0}, Lcom/anthropic/claude/logout/c;->R(Lh80/cw;)Ljava/util/Map;

    move-result-object v12

    instance-of v0, v3, Ljava/util/concurrent/CancellationException;

    if-eqz v0, :cond_21

    check-cast v3, Ljava/util/concurrent/CancellationException;

    invoke-static {v4, v3, v11, v12}, Lcom/anthropic/claude/logout/c;->K(Ljava/lang/String;Ljava/util/concurrent/CancellationException;Lg59/z;Ljava/util/Map;)V

    goto :goto_25

    :cond_21
    sget-object v8, Lg59/b1;->B:Lg59/b1;

    new-instance v9, Lcom/anthropic/claude/core/telemetry/SilentException;

    const-string v0, "AccountLogoutCleaner.notifications"

    invoke-direct {v9, v0, v3}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-static {v4, v3, v11}, Lcom/anthropic/claude/logout/c;->Q(Ljava/lang/String;Ljava/lang/Exception;Lg59/z;)Ljava/util/List;

    move-result-object v13

    const/4 v10, 0x0

    const/16 v14, 0x12

    invoke-static/range {v8 .. v14}, Lg59/b1;->M(Lg59/b1;Ljava/lang/Throwable;Ljava/lang/String;Lg59/z;Ljava/util/Map;Ljava/util/List;I)V

    :goto_25
    return-object v25

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_9
        :pswitch_8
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

.method public final C(Lg33/h;ZLc98/b1;)Lp90/c7;
    .locals 2

    sget-object v0, Lg33/h;->K3:Lg33/h;

    if-eq p1, v0, :cond_0

    sget-object v0, Lg33/h;->K4:Lg33/h;

    if-ne p1, v0, :cond_2

    :cond_0
    iget-object v0, p0, Lcom/anthropic/claude/logout/c;->B3:Ld38/b2;

    invoke-virtual {v0}, Ld38/b2;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lk32/c;

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    iget-object v1, v0, Lk32/c;->B:Ljava/lang/String;

    :cond_1
    if-eqz v1, :cond_2

    iget-object v0, p0, Lcom/anthropic/claude/logout/c;->F:Ljava/lang/String;

    invoke-static {v1, v0}, Lf89/t;->BR(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_2

    sget-object p1, Lg33/h;->K5:Lg33/h;

    :cond_2
    const/4 v0, 0x0

    invoke-virtual {p0, p1, p2, p3, v0}, Lcom/anthropic/claude/logout/c;->D(Lg33/h;ZLc98/b1;Z)Lp90/c7;

    move-result-object v0

    return-object v0
.end method

.method public final D(Lg33/h;ZLc98/b1;Z)Lp90/c7;
    .locals 11

    const/4 v2, 0x7

    const/4 v9, 0x0

    if-nez p4, :cond_3

    const-string v4, "signOutTextRequested"

    :try_start_0
    iget-object v3, p0, Lcom/anthropic/claude/logout/c;->B1:Le81/kr;

    check-cast v3, Le37/d2;

    invoke-virtual {v3}, Le37/d2;->C()V

    iget-boolean v0, p1, Lg33/h;->CN:Z

    if-nez v0, :cond_1

    invoke-virtual {v3}, Le37/d2;->B()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v3

    instance-of v0, v3, Ljava/util/concurrent/CancellationException;

    if-eqz v0, :cond_0

    check-cast v3, Ljava/util/concurrent/CancellationException;

    invoke-static {v4, v3}, Lcom/anthropic/claude/logout/c;->L(Ljava/lang/String;Ljava/util/concurrent/CancellationException;)V

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/anthropic/claude/core/telemetry/SilentException;

    const-string v1, "AccountLogoutCleaner.signOutTextRequested"

    invoke-direct {v0, v1, v3}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-static {v0, v9, v9, v2}, Lcom/anthropic/claude/core/telemetry/SilentException;->B(Lcom/anthropic/claude/core/telemetry/SilentException;Lg59/z;Ljava/util/List;I)V

    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/anthropic/claude/logout/c;->B2:Ljava/util/List;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lh80/d0;

    const-string v5, "signOutRequested"

    :try_start_1
    iget-object v1, p0, Lcom/anthropic/claude/logout/c;->F:Ljava/lang/String;

    invoke-interface {v0, v1, p1}, Lh80/d0;->C(Ljava/lang/String;Lg33/h;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_1

    :catch_1
    move-exception v3

    instance-of v0, v3, Ljava/util/concurrent/CancellationException;

    if-eqz v0, :cond_2

    check-cast v3, Ljava/util/concurrent/CancellationException;

    invoke-static {v5, v3}, Lcom/anthropic/claude/logout/c;->L(Ljava/lang/String;Ljava/util/concurrent/CancellationException;)V

    goto :goto_1

    :cond_2
    new-instance v0, Lcom/anthropic/claude/core/telemetry/SilentException;

    const-string v1, "AccountLogoutCleaner.signOutRequested"

    invoke-direct {v0, v1, v3}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-static {v0, v9, v9, v2}, Lcom/anthropic/claude/core/telemetry/SilentException;->B(Lcom/anthropic/claude/core/telemetry/SilentException;Lg59/z;Ljava/util/List;I)V

    goto :goto_1

    :cond_3
    sget-object v0, Lg33/h;->K2:Lg33/h;

    if-ne p1, v0, :cond_5

    const-string v4, "markUnsentEventsForDeletion"

    :try_start_2
    iget-object v3, p0, Lcom/anthropic/claude/logout/c;->M:Lh25/q;

    iget-object v0, p0, Lcom/anthropic/claude/logout/c;->F:Ljava/lang/String;

    new-instance v1, Lk32/c;

    invoke-direct {v1, v0}, Lk32/c;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v1}, Lh25/q;->invoke(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    goto :goto_2

    :catch_2
    move-exception v3

    instance-of v0, v3, Ljava/util/concurrent/CancellationException;

    if-eqz v0, :cond_4

    check-cast v3, Ljava/util/concurrent/CancellationException;

    invoke-static {v4, v3}, Lcom/anthropic/claude/logout/c;->L(Ljava/lang/String;Ljava/util/concurrent/CancellationException;)V

    goto :goto_2

    :cond_4
    new-instance v0, Lcom/anthropic/claude/core/telemetry/SilentException;

    const-string v1, "AccountLogoutCleaner.markUnsentEventsForDeletion"

    invoke-direct {v0, v1, v3}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-static {v0, v9, v9, v2}, Lcom/anthropic/claude/core/telemetry/SilentException;->B(Lcom/anthropic/claude/core/telemetry/SilentException;Lg59/z;Ljava/util/List;I)V

    :cond_5
    :goto_2
    move-object v3, p1

    if-eqz p4, :cond_6

    sget-object v3, Lg33/h;->K6:Lg33/h;

    :cond_6
    iget-object v4, p0, Lcom/anthropic/claude/logout/c;->B5:Lp90/cx;

    const/4 v10, 0x1

    if-eqz v4, :cond_d

    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    if-eq v0, v10, :cond_7

    const/4 v1, 0x1

    const/4 v3, 0x4

    if-eq v0, v3, :cond_8

    const/16 v1, 0xa

    if-eq v0, v1, :cond_7

    const/16 v1, 0xc

    if-eq v0, v1, :cond_7

    const/4 v1, 0x0

    if-ne v0, v2, :cond_8

    :cond_7
    iget-boolean v1, p0, Lcom/anthropic/claude/logout/c;->B6:Z

    :cond_8
    if-eqz v1, :cond_c

    iget-object v0, p0, Lcom/anthropic/claude/logout/c;->B7:Ljava/util/LinkedHashMap;

    invoke-virtual {v0, p1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lp90/c7;

    if-eqz v3, :cond_a

    invoke-interface {v3}, Lp90/c7;->F()Z

    move-result v0

    if-nez v0, :cond_9

    const/4 v3, 0x0

    :cond_9
    if-nez v3, :cond_b

    :cond_a
    iget-object v0, p0, Lcom/anthropic/claude/logout/c;->J:Lg12/b;

    iget-object v1, p0, Lcom/anthropic/claude/logout/c;->K:Lg12/j;

    invoke-interface {v1}, Lg12/j;->C()Lp90/b4;

    move-result-object v1

    new-instance v2, Ld37/cb;

    const/16 v3, 0xe

    invoke-direct {v2, v4, p0, p1, v3}, Ld37/cb;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    const/4 v3, 0x3

    invoke-static {v0, v1, v3, v2}, Lp90/b9;->BD(Lp90/b8;Lp58/k;ILp69/j;)Lp90/cx;

    move-result-object v3

    new-instance v0, Lh80/g;

    invoke-direct {v0, p1}, Lh80/g;-><init>(Lg33/h;)V

    invoke-virtual {v3, v0}, Lp90/cm;->BM(Lp69/g;)Lp90/bp;

    iget-object p0, p0, Lcom/anthropic/claude/logout/c;->B7:Ljava/util/LinkedHashMap;

    invoke-interface {p0, p1, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_b
    return-object v3

    :cond_c
    sget-object v0, Lg59/b1;->B:Lg59/b1;

    const-string v0, "AccountLogoutCleaner.clear ignored \u2014 already in flight"

    const-string v1, "reason"

    invoke-static {v1, p1}, Lg04/b;->BF(Ljava/lang/String;Ljava/lang/Enum;)Lg59/b2;

    move-result-object p1

    filled-new-array {p1}, [Lg59/b2;

    move-result-object v1

    const-string v2, "Log"

    invoke-static {v0, v1, v2}, Lg59/b1;->C(Ljava/lang/String;[Lg59/b2;Ljava/lang/String;)V

    return-object v4

    :cond_d
    iget-boolean v0, v3, Lg33/h;->CH:Z

    if-nez v0, :cond_e

    iget-boolean v0, v3, Lg33/h;->CG:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_f

    :cond_e
    const/4 v1, 0x1

    :cond_f
    iput-boolean v1, p0, Lcom/anthropic/claude/logout/c;->B6:Z

    if-nez p4, :cond_11

    const-string v6, "signOutTextBegan"

    :try_start_3
    iget-object v4, p0, Lcom/anthropic/claude/logout/c;->B1:Le81/kr;

    iget-object v7, p0, Lcom/anthropic/claude/logout/c;->F:Ljava/lang/String;

    check-cast v4, Le37/d2;

    invoke-virtual {v4}, Le37/d2;->C()V

    iget-boolean v0, p1, Lg33/h;->CN:Z

    if-eqz v0, :cond_11

    invoke-virtual {v4}, Le37/d2;->B()V

    new-instance v5, Le37/d0;

    iget-object v0, v4, Le37/d2;->B:Lg62/c;

    invoke-interface {v0}, Lg62/c;->B()J

    move-result-wide v0

    invoke-direct {v5, v7, v0, v1}, Le37/d0;-><init>(Ljava/lang/String;J)V

    iput-object v5, v4, Le37/d2;->D:Le37/d0;
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_3

    goto :goto_3

    :catch_3
    move-exception v4

    instance-of v0, v4, Ljava/util/concurrent/CancellationException;

    if-eqz v0, :cond_10

    check-cast v4, Ljava/util/concurrent/CancellationException;

    invoke-static {v6, v4}, Lcom/anthropic/claude/logout/c;->L(Ljava/lang/String;Ljava/util/concurrent/CancellationException;)V

    goto :goto_3

    :cond_10
    new-instance v0, Lcom/anthropic/claude/core/telemetry/SilentException;

    const-string v1, "AccountLogoutCleaner.signOutTextBegan"

    invoke-direct {v0, v1, v4}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-static {v0, v9, v9, v2}, Lcom/anthropic/claude/core/telemetry/SilentException;->B(Lcom/anthropic/claude/core/telemetry/SilentException;Lg59/z;Ljava/util/List;I)V

    :cond_11
    :goto_3
    iget-object v0, p0, Lcom/anthropic/claude/logout/c;->Q:Lh80/s;

    iput-boolean v10, v0, Lh80/s;->CK:Z

    iput-boolean v10, v0, Lh80/s;->CJ:Z

    iget-object v5, p0, Lcom/anthropic/claude/logout/c;->P:Lh80/b1;

    iget-object v4, p0, Lcom/anthropic/claude/logout/c;->F:Ljava/lang/String;

    iget-object v0, v5, Lh80/b1;->D:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map;

    new-instance v1, Lk32/c;

    invoke-direct {v1, v4}, Lk32/c;-><init>(Ljava/lang/String;)V

    invoke-static {v0, v1}, Lp52/bk;->BF(Ljava/util/Map;Ljava/lang/Object;)Ljava/util/Map;

    move-result-object v0

    iget-object v1, v5, Lh80/b1;->D:Lh9/cj;

    invoke-virtual {v1, v0}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    iget-object v6, v5, Lh80/b1;->B:Lp93/d1;

    :cond_12
    invoke-virtual {v6}, Lp93/d1;->getValue()Ljava/lang/Object;

    move-result-object v7

    move-object v8, v7

    check-cast v8, Ljava/util/Map;

    new-instance v9, Lk32/c;

    invoke-direct {v9, v4}, Lk32/c;-><init>(Ljava/lang/String;)V

    new-instance v10, Lh80/b0;

    invoke-static {v4, v8}, Lz7/d;->H(Ljava/lang/String;Ljava/util/Map;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lh80/b0;

    const/4 v1, 0x0

    if-eqz v0, :cond_13

    iget v1, v0, Lh80/b0;->B:I

    :cond_13
    add-int/lit8 v0, v1, 0x1

    const/4 v1, 0x1

    invoke-direct {v10, v0, v1}, Lh80/b0;-><init>(IZ)V

    new-instance v0, Lp51/k;

    invoke-direct {v0, v9, v10}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {v8, v0}, Lp52/bk;->BL(Ljava/util/Map;Lp51/k;)Ljava/util/Map;

    move-result-object v0

    invoke-virtual {v6, v7, v0}, Lp93/d1;->P(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_12

    iget-object v6, v5, Lh80/b1;->C:Lp93/d1;

    :cond_14
    invoke-virtual {v6}, Lp93/d1;->getValue()Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Ljava/util/Set;

    new-instance v2, Lk32/c;

    invoke-direct {v2, v4}, Lk32/c;-><init>(Ljava/lang/String;)V

    invoke-static {v1, v2}, Lp52/bs;->B9(Ljava/util/Set;Ljava/lang/Object;)Ljava/util/LinkedHashSet;

    move-result-object v1

    invoke-virtual {v6, v0, v1}, Lp93/d1;->P(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_14

    iget-object v5, v5, Lh80/b1;->G:Lp93/d1;

    :cond_15
    invoke-virtual {v5}, Lp93/d1;->getValue()Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Ljava/util/Map;

    new-instance v2, Lk32/c;

    invoke-direct {v2, v4}, Lk32/c;-><init>(Ljava/lang/String;)V

    invoke-static {v1, v2}, Lp52/bk;->BF(Ljava/util/Map;Ljava/lang/Object;)Ljava/util/Map;

    move-result-object v2

    invoke-virtual {v5, v0, v2}, Lp93/d1;->P(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_15

    invoke-static {v4, v1}, Lz7/d;->H(Ljava/lang/String;Ljava/util/Map;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    if-eqz v0, :cond_16

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_4
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_16

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lh80/z;

    iget-object v0, v0, Lh80/z;->B:Lh80/c;

    invoke-virtual {v0}, Lh80/c;->invoke()Ljava/lang/Object;

    goto :goto_4

    :cond_16
    iget-object v0, p0, Lcom/anthropic/claude/logout/c;->S:Ld38/f7;

    iget-object v4, v0, Ld38/f7;->D:Lo88/f;

    monitor-enter v4

    const/4 v10, 0x1

    :try_start_4
    iput-boolean v10, v0, Ld38/f7;->F:Z
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    monitor-exit v4

    iget-object v0, p0, Lcom/anthropic/claude/logout/c;->H:Lg56/b9;

    invoke-virtual {v0}, Lg56/b9;->R()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_17

    new-instance v1, Lk32/c;

    invoke-direct {v1, v0}, Lk32/c;-><init>(Ljava/lang/String;)V

    :cond_17
    const/4 v4, 0x0

    if-eqz v1, :cond_18

    iget-object v4, v1, Lk32/c;->B:Ljava/lang/String;

    :cond_18
    iget-object v0, p0, Lcom/anthropic/claude/logout/c;->F:Ljava/lang/String;

    const/4 v1, 0x0

    if-eqz v4, :cond_19

    invoke-virtual {v4, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    :cond_19
    const/4 v5, 0x1

    if-nez v1, :cond_1b

    if-nez v4, :cond_1a

    iget-object v0, p0, Lcom/anthropic/claude/logout/c;->H:Lg56/b9;

    invoke-virtual {v0}, Lg56/b9;->BS()Ljava/util/LinkedHashSet;

    move-result-object v0

    iget-object v1, p0, Lcom/anthropic/claude/logout/c;->F:Ljava/lang/String;

    invoke-static {v0, v1}, Lz7/d;->B6(Ljava/util/LinkedHashSet;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_1b

    :cond_1a
    const/4 v5, 0x0

    :cond_1b
    const/4 v9, 0x0

    if-nez p4, :cond_1d

    iget-object v0, p0, Lcom/anthropic/claude/logout/c;->B2:Ljava/util/List;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :goto_5
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1d

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lh80/d0;

    const-string v7, "signOutBegan"

    :try_start_5
    iget-object v1, p0, Lcom/anthropic/claude/logout/c;->F:Ljava/lang/String;

    invoke-interface {v0, v1, p1, v5}, Lh80/d0;->B(Ljava/lang/String;Lg33/h;Z)V
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_4

    goto :goto_5

    :catch_4
    move-exception v4

    instance-of v0, v4, Ljava/util/concurrent/CancellationException;

    if-eqz v0, :cond_1c

    check-cast v4, Ljava/util/concurrent/CancellationException;

    invoke-static {v7, v4}, Lcom/anthropic/claude/logout/c;->L(Ljava/lang/String;Ljava/util/concurrent/CancellationException;)V

    goto :goto_5

    :cond_1c
    new-instance v0, Lcom/anthropic/claude/core/telemetry/SilentException;

    const-string v1, "AccountLogoutCleaner.signOutBegan"

    invoke-direct {v0, v1, v4}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    const/4 v1, 0x7

    invoke-static {v0, v9, v9, v1}, Lcom/anthropic/claude/core/telemetry/SilentException;->B(Lcom/anthropic/claude/core/telemetry/SilentException;Lg59/z;Ljava/util/List;I)V

    goto :goto_5

    :cond_1d
    iget-object v8, p0, Lcom/anthropic/claude/logout/c;->J:Lg12/b;

    new-instance v0, Lf31/dj;

    move-object v1, p0

    move-object v2, p1

    move-object v4, p3

    move v6, p4

    move v7, p2

    invoke-direct/range {v0 .. v7}, Lf31/dj;-><init>(Lcom/anthropic/claude/logout/c;Lg33/h;Lg33/h;Lc98/b1;ZZZ)V

    const/4 v1, 0x3

    invoke-static {v8, v9, v1, v0, v10}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    move-result-object v3

    iput-object v3, p0, Lcom/anthropic/claude/logout/c;->B5:Lp90/cx;

    iget-boolean v0, p0, Lcom/anthropic/claude/logout/c;->B9:Z

    if-eqz v0, :cond_1e

    new-instance v0, Lh39/l;

    const/16 v1, 0x15

    invoke-direct {v0, p0, v1}, Lh39/l;-><init>(Ljava/lang/Object;B)V

    invoke-virtual {v3, v0}, Lp90/cm;->BM(Lp69/g;)Lp90/bp;

    :cond_1e
    return-object v3

    :catchall_0
    move-exception v0

    monitor-exit v4

    throw v0
.end method

.method public final F(Lg33/h;Lh80/m;)Ljava/lang/Object;
    .locals 13

    iget-object v0, p0, Lcom/anthropic/claude/logout/c;->G:Lg25/d;

    iget-object v8, v0, Lg25/d;->B:Lg79/c;

    sget-object v3, Lg59/z;->CH:Lg59/z;

    iget-object v4, p2, Lh80/m;->CK:Ljava/lang/Object;

    iget-byte v0, p2, Lh80/m;->CM:B

    sget-object v7, Lh80/cw;->CH:Lg65/f;

    sget-object v9, Lp59/b;->CF:Lp59/b;

    const/4 v12, 0x1

    if-eqz v0, :cond_1

    if-eq v0, v12, :cond_0

    iget-object v6, p2, Lh80/m;->CJ:Lg59/z;

    iget-object v8, p2, Lh80/m;->CH:Ljava/lang/String;

    iget-object p0, p2, Lh80/m;->CG:Lcom/anthropic/claude/logout/c;

    :try_start_0
    invoke-static {v4}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto/16 :goto_5

    :catch_0
    move-exception v5

    goto/16 :goto_4

    :cond_0
    invoke-static {v4}, Lp51/j;->F(Ljava/lang/Object;)V

    goto/16 :goto_3

    :cond_1
    invoke-static {v4}, Lp51/j;->F(Ljava/lang/Object;)V

    const/4 v2, 0x0

    const/16 v6, 0x12

    :try_start_1
    iget-object v0, p0, Lcom/anthropic/claude/logout/c;->V:Lh80/cf;

    check-cast v0, Lh80/b5;

    iget-object v0, v0, Lh80/b5;->C:Landroid/content/Context;

    sget-object v1, Lg42/bd;->B:Ljava/lang/Object;

    new-instance v1, Ld37/cl;

    const/16 v4, 0x9

    invoke-direct {v1, v0, v4}, Ld37/cl;-><init>(Landroid/content/Context;B)V

    invoke-static {v1}, Lg42/bd;->B8(Lp69/b;)Ljava/lang/Object;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_0

    :catch_1
    move-exception v5

    invoke-interface {p2}, Lp58/f;->getContext()Lp58/k;

    move-result-object v0

    invoke-static {v0}, Lp90/b9;->X(Lp58/k;)V

    invoke-interface {p2}, Lp58/f;->getContext()Lp58/k;

    move-result-object v0

    invoke-interface {v0, v7}, Lp58/k;->F0(Lp58/j;)Lp58/h;

    move-result-object v0

    check-cast v0, Lh80/cw;

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/logout/c;->R(Lh80/cw;)Ljava/util/Map;

    move-result-object v4

    instance-of v0, v5, Ljava/util/concurrent/CancellationException;

    const-string v10, "allNotifications"

    if-eqz v0, :cond_2

    check-cast v5, Ljava/util/concurrent/CancellationException;

    invoke-static {v10, v5, v3, v4}, Lcom/anthropic/claude/logout/c;->K(Ljava/lang/String;Ljava/util/concurrent/CancellationException;Lg59/z;Ljava/util/Map;)V

    goto :goto_0

    :cond_2
    sget-object v0, Lg59/b1;->B:Lg59/b1;

    new-instance v1, Lcom/anthropic/claude/core/telemetry/SilentException;

    const-string v11, "AccountLogoutCleaner.allNotifications"

    invoke-direct {v1, v11, v5}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-static {v10, v5, v3}, Lcom/anthropic/claude/logout/c;->Q(Ljava/lang/String;Ljava/lang/Exception;Lg59/z;)Ljava/util/List;

    move-result-object v5

    invoke-static/range {v0 .. v6}, Lg59/b1;->M(Lg59/b1;Ljava/lang/Throwable;Ljava/lang/String;Lg59/z;Ljava/util/Map;Ljava/util/List;I)V

    :goto_0
    :try_start_2
    invoke-static {v8}, Lg25/z;->F(Lg79/c;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lg25/b2;->N(Ljava/lang/String;)Z

    invoke-static {v8}, Lg25/bk;->D(Lg79/c;)Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x3

    invoke-static {v0, v1}, Lg25/bk;->C(Ljava/lang/String;I)Z
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    goto :goto_1

    :catch_2
    move-exception v5

    invoke-interface {p2}, Lp58/f;->getContext()Lp58/k;

    move-result-object v0

    invoke-static {v0}, Lp90/b9;->X(Lp58/k;)V

    invoke-interface {p2}, Lp58/f;->getContext()Lp58/k;

    move-result-object v0

    invoke-interface {v0, v7}, Lp58/k;->F0(Lp58/j;)Lp58/h;

    move-result-object v0

    check-cast v0, Lh80/cw;

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/logout/c;->R(Lh80/cw;)Ljava/util/Map;

    move-result-object v4

    instance-of v0, v5, Ljava/util/concurrent/CancellationException;

    const-string v10, "tmpDir"

    if-eqz v0, :cond_3

    check-cast v5, Ljava/util/concurrent/CancellationException;

    invoke-static {v10, v5, v3, v4}, Lcom/anthropic/claude/logout/c;->K(Ljava/lang/String;Ljava/util/concurrent/CancellationException;Lg59/z;Ljava/util/Map;)V

    goto :goto_1

    :cond_3
    sget-object v0, Lg59/b1;->B:Lg59/b1;

    new-instance v1, Lcom/anthropic/claude/core/telemetry/SilentException;

    const-string v11, "AccountLogoutCleaner.tmpDir"

    invoke-direct {v1, v11, v5}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-static {v10, v5, v3}, Lcom/anthropic/claude/logout/c;->Q(Ljava/lang/String;Ljava/lang/Exception;Lg59/z;)Ljava/util/List;

    move-result-object v5

    invoke-static/range {v0 .. v6}, Lg59/b1;->M(Lg59/b1;Ljava/lang/Throwable;Ljava/lang/String;Lg59/z;Ljava/util/Map;Ljava/util/List;I)V

    :goto_1
    :try_start_3
    sget-object v0, Lg25/j;->K:Lg25/h;

    sget-object v0, Lg25/j;->L:Lo98/d;

    new-instance v1, Lg0/d;

    const/16 v4, 0x8

    invoke-direct {v1, v8, v4}, Lg0/d;-><init>(Ljava/lang/Object;B)V

    invoke-virtual {v0, v1}, Lo98/d;->BQ(Lp69/b;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_3

    goto :goto_2

    :catch_3
    move-exception v5

    invoke-interface {p2}, Lp58/f;->getContext()Lp58/k;

    move-result-object v0

    invoke-static {v0}, Lp90/b9;->X(Lp58/k;)V

    invoke-interface {p2}, Lp58/f;->getContext()Lp58/k;

    move-result-object v0

    invoke-interface {v0, v7}, Lp58/k;->F0(Lp58/j;)Lp58/h;

    move-result-object v0

    check-cast v0, Lh80/cw;

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/logout/c;->R(Lh80/cw;)Ljava/util/Map;

    move-result-object v4

    instance-of v0, v5, Ljava/util/concurrent/CancellationException;

    const-string v8, "filesDirs"

    if-eqz v0, :cond_4

    check-cast v5, Ljava/util/concurrent/CancellationException;

    invoke-static {v8, v5, v3, v4}, Lcom/anthropic/claude/logout/c;->K(Ljava/lang/String;Ljava/util/concurrent/CancellationException;Lg59/z;Ljava/util/Map;)V

    goto :goto_2

    :cond_4
    sget-object v0, Lg59/b1;->B:Lg59/b1;

    new-instance v1, Lcom/anthropic/claude/core/telemetry/SilentException;

    const-string v10, "AccountLogoutCleaner.filesDirs"

    invoke-direct {v1, v10, v5}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-static {v8, v5, v3}, Lcom/anthropic/claude/logout/c;->Q(Ljava/lang/String;Ljava/lang/Exception;Lg59/z;)Ljava/util/List;

    move-result-object v5

    invoke-static/range {v0 .. v6}, Lg59/b1;->M(Lg59/b1;Ljava/lang/Throwable;Ljava/lang/String;Lg59/z;Ljava/util/Map;Ljava/util/List;I)V

    :goto_2
    iput-byte v12, p2, Lh80/m;->CM:B

    sget-object v0, Lg33/c;->CM:Lg33/c;

    invoke-virtual {p0, v0, p1, p2}, Lcom/anthropic/claude/logout/c;->P(Lg33/c;Lg33/h;Lp58/f;)Ljava/lang/Object;

    move-result-object p1

    if-eq p1, v9, :cond_5

    :goto_3
    const-string v8, "workDatabase"

    sget-object v6, Lg59/z;->CG:Lg59/z;

    :try_start_4
    new-instance v3, Lh80/k;

    const/4 v0, 0x2

    invoke-direct {v3, p0, v0}, Lh80/k;-><init>(Lcom/anthropic/claude/logout/c;B)V

    iput-object p0, p2, Lh80/m;->CG:Lcom/anthropic/claude/logout/c;

    iput-object v8, p2, Lh80/m;->CH:Ljava/lang/String;

    iput-object v6, p2, Lh80/m;->CJ:Lg59/z;

    iput-byte v0, p2, Lh80/m;->CM:B
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_5

    move-object v0, p0

    move-object v4, p2

    const-wide/16 v1, 0x0

    const/4 v5, 0x3

    :try_start_5
    invoke-static/range {v0 .. v5}, Lcom/anthropic/claude/logout/c;->T(Lcom/anthropic/claude/logout/c;JLp69/g;Lp58/f;I)Ljava/lang/Object;

    move-result-object p0
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_4

    if-ne p0, v9, :cond_7

    :cond_5
    return-object v9

    :catch_4
    move-exception v5

    goto :goto_4

    :catch_5
    move-exception v5

    :goto_4
    invoke-interface {p2}, Lp58/f;->getContext()Lp58/k;

    move-result-object v0

    invoke-static {v0}, Lp90/b9;->X(Lp58/k;)V

    invoke-interface {p2}, Lp58/f;->getContext()Lp58/k;

    move-result-object p2

    invoke-interface {p2, v7}, Lp58/k;->F0(Lp58/j;)Lp58/h;

    move-result-object v0

    check-cast v0, Lh80/cw;

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/logout/c;->R(Lh80/cw;)Ljava/util/Map;

    move-result-object v7

    instance-of v0, v5, Ljava/util/concurrent/CancellationException;

    if-eqz v0, :cond_6

    check-cast v5, Ljava/util/concurrent/CancellationException;

    invoke-static {v8, v5, v6, v7}, Lcom/anthropic/claude/logout/c;->K(Ljava/lang/String;Ljava/util/concurrent/CancellationException;Lg59/z;Ljava/util/Map;)V

    goto :goto_5

    :cond_6
    sget-object v3, Lg59/b1;->B:Lg59/b1;

    new-instance v4, Lcom/anthropic/claude/core/telemetry/SilentException;

    const-string v0, "AccountLogoutCleaner."

    invoke-static {v0, v8}, Le8/l;->W(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v4, v0, v5}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-static {v8, v5, v6}, Lcom/anthropic/claude/logout/c;->Q(Ljava/lang/String;Ljava/lang/Exception;Lg59/z;)Ljava/util/List;

    move-result-object v8

    const/4 v5, 0x0

    const/16 v9, 0x12

    invoke-static/range {v3 .. v9}, Lg59/b1;->M(Lg59/b1;Ljava/lang/Throwable;Ljava/lang/String;Lg59/z;Ljava/util/Map;Ljava/util/List;I)V

    :cond_7
    :goto_5
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method

.method public final G(Lg33/h;Lf44/jz;)Ljava/lang/Object;
    .locals 13

    iget-object v4, p2, Lf44/jz;->CG:Ljava/lang/Object;

    iget-byte v0, p2, Lf44/jz;->CH:B

    sget-object v9, Lh80/cw;->CH:Lg65/f;

    sget-object v3, Lg59/z;->CH:Lg59/z;

    sget-object v8, Lp59/b;->CF:Lp59/b;

    const/4 v2, 0x0

    const/16 v6, 0x12

    const/4 v11, 0x2

    const/4 v12, 0x1

    if-eqz v0, :cond_2

    if-eq v0, v12, :cond_1

    if-eq v0, v11, :cond_0

    iget-object v3, p2, Lf44/jz;->CM:Ljava/lang/Object;

    check-cast v3, Lg59/z;

    iget-object v7, p2, Lf44/jz;->CL:Ljava/lang/Object;

    check-cast v7, Ljava/lang/String;

    iget-object p0, p2, Lf44/jz;->CK:Ljava/lang/Object;

    check-cast p0, Lcom/anthropic/claude/logout/c;

    :try_start_0
    invoke-static {v4}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto/16 :goto_4

    :catch_0
    move-exception v5

    goto/16 :goto_3

    :cond_0
    iget-object p1, p2, Lf44/jz;->CJ:Ljava/lang/Object;

    check-cast p1, Lg33/h;

    invoke-static {v4}, Lp51/j;->F(Ljava/lang/Object;)V

    goto :goto_2

    :cond_1
    iget-object p1, p2, Lf44/jz;->CJ:Ljava/lang/Object;

    check-cast p1, Lg33/h;

    invoke-static {v4}, Lp51/j;->F(Ljava/lang/Object;)V

    goto :goto_1

    :cond_2
    invoke-static {v4}, Lp51/j;->F(Ljava/lang/Object;)V

    :try_start_1
    iget-object v0, p0, Lcom/anthropic/claude/logout/c;->W:Lm06/d;

    iget-object v0, v0, Lm06/d;->CF:Ljava/lang/Object;

    check-cast v0, Lh42/n;

    invoke-virtual {v0}, Lh42/n;->invoke()Ljava/lang/Object;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_0

    :catch_1
    move-exception v5

    invoke-interface {p2}, Lp58/f;->getContext()Lp58/k;

    move-result-object v0

    invoke-static {v0}, Lp90/b9;->X(Lp58/k;)V

    invoke-interface {p2}, Lp58/f;->getContext()Lp58/k;

    move-result-object v0

    invoke-interface {v0, v9}, Lp58/k;->F0(Lp58/j;)Lp58/h;

    move-result-object v0

    check-cast v0, Lh80/cw;

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/logout/c;->R(Lh80/cw;)Ljava/util/Map;

    move-result-object v4

    instance-of v0, v5, Ljava/util/concurrent/CancellationException;

    const-string v7, "onSwitch"

    if-eqz v0, :cond_3

    check-cast v5, Ljava/util/concurrent/CancellationException;

    invoke-static {v7, v5, v3, v4}, Lcom/anthropic/claude/logout/c;->K(Ljava/lang/String;Ljava/util/concurrent/CancellationException;Lg59/z;Ljava/util/Map;)V

    goto :goto_0

    :cond_3
    sget-object v0, Lg59/b1;->B:Lg59/b1;

    new-instance v1, Lcom/anthropic/claude/core/telemetry/SilentException;

    const-string v10, "AccountLogoutCleaner.onSwitch"

    invoke-direct {v1, v10, v5}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-static {v7, v5, v3}, Lcom/anthropic/claude/logout/c;->Q(Ljava/lang/String;Ljava/lang/Exception;Lg59/z;)Ljava/util/List;

    move-result-object v5

    invoke-static/range {v0 .. v6}, Lg59/b1;->M(Lg59/b1;Ljava/lang/Throwable;Ljava/lang/String;Lg59/z;Ljava/util/Map;Ljava/util/List;I)V

    :goto_0
    iput-object p1, p2, Lf44/jz;->CJ:Ljava/lang/Object;

    iput-byte v12, p2, Lf44/jz;->CH:B

    sget-object v0, Lg33/c;->CF:Lg33/c;

    invoke-virtual {p0, v0, p1, p2}, Lcom/anthropic/claude/logout/c;->P(Lg33/c;Lg33/h;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    if-eq v0, v8, :cond_4

    :goto_1
    iput-object p1, p2, Lf44/jz;->CJ:Ljava/lang/Object;

    iput-byte v11, p2, Lf44/jz;->CH:B

    sget-object v0, Lg33/c;->CG:Lg33/c;

    invoke-virtual {p0, v0, p1, p2}, Lcom/anthropic/claude/logout/c;->P(Lg33/c;Lg33/h;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    if-eq v0, v8, :cond_4

    :goto_2
    const-string v7, "eventFlush"

    :try_start_2
    iget-boolean v0, p1, Lg33/h;->CJ:Z

    if-eqz v0, :cond_6

    iget-object v4, p0, Lcom/anthropic/claude/logout/c;->L:Ld45/bf;

    iput-object v2, p2, Lf44/jz;->CJ:Ljava/lang/Object;

    iput-object p0, p2, Lf44/jz;->CK:Ljava/lang/Object;

    iput-object v7, p2, Lf44/jz;->CL:Ljava/lang/Object;

    iput-object v3, p2, Lf44/jz;->CM:Ljava/lang/Object;

    const/4 v0, 0x3

    iput-byte v0, p2, Lf44/jz;->CH:B

    invoke-virtual {v4, p2}, Lg51/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    if-ne p2, v8, :cond_6

    :cond_4
    return-object v8

    :catch_2
    move-exception v5

    :goto_3
    invoke-interface {p2}, Lp58/f;->getContext()Lp58/k;

    move-result-object v0

    invoke-static {v0}, Lp90/b9;->X(Lp58/k;)V

    invoke-interface {p2}, Lp58/f;->getContext()Lp58/k;

    move-result-object p2

    invoke-interface {p2, v9}, Lp58/k;->F0(Lp58/j;)Lp58/h;

    move-result-object v0

    check-cast v0, Lh80/cw;

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/logout/c;->R(Lh80/cw;)Ljava/util/Map;

    move-result-object v4

    instance-of v0, v5, Ljava/util/concurrent/CancellationException;

    if-eqz v0, :cond_5

    check-cast v5, Ljava/util/concurrent/CancellationException;

    invoke-static {v7, v5, v3, v4}, Lcom/anthropic/claude/logout/c;->K(Ljava/lang/String;Ljava/util/concurrent/CancellationException;Lg59/z;Ljava/util/Map;)V

    goto :goto_4

    :cond_5
    sget-object v0, Lg59/b1;->B:Lg59/b1;

    new-instance v1, Lcom/anthropic/claude/core/telemetry/SilentException;

    const-string v8, "AccountLogoutCleaner."

    invoke-static {v8, v7}, Le8/l;->W(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-direct {v1, v8, v5}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-static {v7, v5, v3}, Lcom/anthropic/claude/logout/c;->Q(Ljava/lang/String;Ljava/lang/Exception;Lg59/z;)Ljava/util/List;

    move-result-object v5

    invoke-static/range {v0 .. v6}, Lg59/b1;->M(Lg59/b1;Ljava/lang/Throwable;Ljava/lang/String;Lg59/z;Ljava/util/Map;Ljava/util/List;I)V

    :cond_6
    :goto_4
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method

.method public final H()Lg33/h;
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/logout/c;->B4:Lh9/cj;

    invoke-virtual {p0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg33/h;

    return-object v0
.end method

.method public final M(Lg33/d;Lg33/h;Lh80/m;)Ljava/lang/Object;
    .locals 10

    iget-object v3, p3, Lh80/m;->CK:Ljava/lang/Object;

    iget-byte v0, p3, Lh80/m;->CM:B

    if-eqz v0, :cond_0

    iget-object v6, p3, Lh80/m;->CJ:Lg59/z;

    iget-object v8, p3, Lh80/m;->CH:Ljava/lang/String;

    iget-object p0, p3, Lh80/m;->CG:Lcom/anthropic/claude/logout/c;

    :try_start_0
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto/16 :goto_2

    :catch_0
    move-exception v5

    goto :goto_1

    :cond_0
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    invoke-interface {p1}, Lg33/d;->getName()Ljava/lang/String;

    move-result-object v8

    invoke-interface {p1}, Lg33/d;->B4()Lg59/z;

    move-result-object v6

    :try_start_1
    invoke-interface {p1}, Lg33/d;->B5()Lp80/j;

    move-result-object v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_3

    sget-object v7, Lp59/b;->CF:Lp59/b;

    if-nez v0, :cond_1

    :try_start_2
    iget-object v3, p0, Lcom/anthropic/claude/logout/c;->F:Ljava/lang/String;

    iput-object p0, p3, Lh80/m;->CG:Lcom/anthropic/claude/logout/c;

    iput-object v8, p3, Lh80/m;->CH:Ljava/lang/String;

    iput-object v6, p3, Lh80/m;->CJ:Lg59/z;

    const/4 v0, 0x1

    iput-byte v0, p3, Lh80/m;->CM:B

    invoke-interface {p1, v3, p2, p3}, Lg33/d;->B(Ljava/lang/String;Lg33/h;Lp58/f;)Ljava/lang/Object;

    move-result-object p1
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    if-ne p1, v7, :cond_3

    goto :goto_0

    :catch_1
    move-exception v5

    goto :goto_1

    :cond_1
    :try_start_3
    iget-wide v1, v0, Lp80/j;->CF:J

    new-instance v3, Lf65/l;

    const/16 v0, 0xf

    invoke-direct {v3, p1, p0, p2, v0}, Lf65/l;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    iput-object p0, p3, Lh80/m;->CG:Lcom/anthropic/claude/logout/c;

    iput-object v8, p3, Lh80/m;->CH:Ljava/lang/String;

    iput-object v6, p3, Lh80/m;->CJ:Lg59/z;

    const/4 v0, 0x2

    iput-byte v0, p3, Lh80/m;->CM:B
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_3

    move-object v0, p0

    move-object v4, p3

    const/4 v5, 0x2

    :try_start_4
    invoke-static/range {v0 .. v5}, Lcom/anthropic/claude/logout/c;->T(Lcom/anthropic/claude/logout/c;JLp69/g;Lp58/f;I)Ljava/lang/Object;

    move-result-object p0
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_2

    if-ne p0, v7, :cond_3

    :goto_0
    return-object v7

    :catch_2
    move-exception v5

    goto :goto_1

    :catch_3
    move-exception v5

    :goto_1
    invoke-interface {p3}, Lp58/f;->getContext()Lp58/k;

    move-result-object v0

    invoke-static {v0}, Lp90/b9;->X(Lp58/k;)V

    invoke-interface {p3}, Lp58/f;->getContext()Lp58/k;

    move-result-object p3

    sget-object v0, Lh80/cw;->CH:Lg65/f;

    invoke-interface {p3, v0}, Lp58/k;->F0(Lp58/j;)Lp58/h;

    move-result-object v0

    check-cast v0, Lh80/cw;

    invoke-virtual {p0, v0}, Lcom/anthropic/claude/logout/c;->R(Lh80/cw;)Ljava/util/Map;

    move-result-object v7

    instance-of v0, v5, Ljava/util/concurrent/CancellationException;

    if-eqz v0, :cond_2

    check-cast v5, Ljava/util/concurrent/CancellationException;

    invoke-static {v8, v5, v6, v7}, Lcom/anthropic/claude/logout/c;->K(Ljava/lang/String;Ljava/util/concurrent/CancellationException;Lg59/z;Ljava/util/Map;)V

    goto :goto_2

    :cond_2
    sget-object v3, Lg59/b1;->B:Lg59/b1;

    new-instance v4, Lcom/anthropic/claude/core/telemetry/SilentException;

    const-string v0, "AccountLogoutCleaner."

    invoke-static {v0, v8}, Le8/l;->W(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v4, v0, v5}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-static {v8, v5, v6}, Lcom/anthropic/claude/logout/c;->Q(Ljava/lang/String;Ljava/lang/Exception;Lg59/z;)Ljava/util/List;

    move-result-object v8

    const/4 v5, 0x0

    const/16 v9, 0x12

    invoke-static/range {v3 .. v9}, Lg59/b1;->M(Lg59/b1;Ljava/lang/Throwable;Ljava/lang/String;Lg59/z;Ljava/util/Map;Ljava/util/List;I)V

    :cond_3
    :goto_2
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method

.method public final N(Lg33/c;Lg33/h;Lf67/x;)Ljava/lang/Object;
    .locals 4

    iget-object v0, p3, Lf67/x;->CG:Ljava/lang/Object;

    invoke-static {v0}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p3, Lf67/x;->CH:Z

    if-eqz v0, :cond_0

    iget-object v2, p3, Lf67/x;->CL:Ljava/lang/Object;

    check-cast v2, Ljava/util/Iterator;

    iget-object p2, p3, Lf67/x;->CK:Ljava/lang/Object;

    check-cast p2, Lg33/h;

    iget-object p1, p3, Lf67/x;->CJ:Ljava/lang/Object;

    check-cast p1, Lg33/c;

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lcom/anthropic/claude/logout/c;->T:Ljava/util/List;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_1
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lg33/d;

    invoke-interface {v3}, Lg33/d;->W()Lg33/c;

    move-result-object v0

    if-ne v0, p1, :cond_1

    iput-object p1, p3, Lf67/x;->CJ:Ljava/lang/Object;

    iput-object p2, p3, Lf67/x;->CK:Ljava/lang/Object;

    iput-object v2, p3, Lf67/x;->CL:Ljava/lang/Object;

    const/4 v1, 0x1

    iput-boolean v1, p3, Lf67/x;->CH:Z

    new-instance v0, Lh80/m;

    invoke-direct {v0, p0, p3, v1}, Lh80/m;-><init>(Lcom/anthropic/claude/logout/c;Lp60/d;B)V

    invoke-virtual {p0, v3, p2, v0}, Lcom/anthropic/claude/logout/c;->M(Lg33/d;Lg33/h;Lh80/m;)Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Lp59/b;->CF:Lp59/b;

    if-ne v0, v1, :cond_1

    return-object v1

    :cond_2
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method

.method public final P(Lg33/c;Lg33/h;Lp58/f;)Ljava/lang/Object;
    .locals 2

    new-instance v0, Lf67/x;

    const/16 v1, 0xb

    invoke-direct {v0, p0, p3, v1}, Lf67/x;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {p0, p1, p2, v0}, Lcom/anthropic/claude/logout/c;->N(Lg33/c;Lg33/h;Lf67/x;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public final R(Lh80/cw;)Ljava/util/Map;
    .locals 1

    if-eqz p1, :cond_0

    iget-boolean p0, p0, Lcom/anthropic/claude/logout/c;->B9:Z

    if-nez p0, :cond_0

    invoke-virtual {p1}, Lh80/cw;->CG()Ljava/util/Map;

    move-result-object v0

    return-object v0

    :cond_0
    sget-object v0, Lp52/bb;->CF:Lp52/bb;

    return-object v0
.end method
