.class public final Lcom/anthropic/claude/conversation/channel/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lf60/d2;


# static fields
.field public static final KQ:Lf60/b5;

.field public static final KR:J

.field public static final KS:J

.field public static final KT:Ljava/util/List;

.field public static final KV:Ljava/util/Set;

.field public static final KW:J

.field public static final KX:J

.field public static final KZ:J

.field public static final L0:J

.field public static final L1:J


# instance fields
.field public final CF:Ljava/lang/String;

.field public final CG:Lf60/jz;

.field public final CH:Ljava/lang/String;

.field public final CJ:Ljava/lang/String;

.field public final CK:Lf84/g;

.field public final CL:Lf84/c5;

.field public final CM:Ld98/d22;

.field public final CN:Lf67/v;

.field public final CP:Lp96/f;

.field public final JX:Lb64/q;

.field public final JZ:Lf80/m;

.field public final K0:Lp93/cl;

.field public final K1:Lp93/cd;

.field public final K2:Lb05/b6;

.field public final K3:Ld54/tr;

.field public final K4:Lb09/b;

.field public final K5:Lf84/cn;

.field public final K6:Lb08/bs;

.field public final K7:Lq00/d;

.field public final K8:Ll88/cr;

.field public final K9:Lb08/c1;

.field public final KB:Lf84/b1;

.field public final KC:Lf84/cn;

.field public final KD:Lf60/b4;

.field public final KF:Lg04/b2;

.field public final KG:Lf84/bq;

.field public final KH:Lf80/d;

.field public final KJ:Lp92/k;

.field public KK:Lp90/cx;

.field public KL:Lp90/cx;

.field public KM:Lf14/c4;

.field public final KN:Lf84/cm;

.field public final KP:Lf84/cn;


# direct methods
.method static constructor <clinit>()V
    .locals 25

    new-instance v24, Lf60/b5;

    new-instance v0, Lf88/f1;

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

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

    const v23, 0x7ffffc

    invoke-direct/range {v0 .. v23}, Lf88/f1;-><init>(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lf88/n7;Ljava/lang/Long;Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;Lc84/c8;Lf88/vl;Ljava/lang/String;Ljava/lang/String;Lp80/n;ZLf88/l6;Ljava/lang/String;Ljava/lang/Long;Lf88/m3;I)V

    move-object v1, v0

    move-object/from16 v0, v24

    invoke-direct/range {v0 .. v5}, Lf60/b5;-><init>(Lf88/f1;Ljava/lang/Long;Ljava/lang/Long;ZLc84/k;)V

    sput-object v24, Lcom/anthropic/claude/conversation/channel/f;->KQ:Lf60/b5;

    sget-object v0, Lp80/j;->CG:Lp80/h;

    sget-object v0, Lp80/m;->CL:Lp80/m;

    const/4 v8, 0x5

    invoke-static {v8, v0}, Lp80/l;->W(ILp80/m;)J

    move-result-wide v0

    sput-wide v0, Lcom/anthropic/claude/conversation/channel/f;->KR:J

    sget-object v3, Lp80/m;->CK:Lp80/m;

    const/16 v2, 0xa

    invoke-static {v2, v3}, Lp80/l;->W(ILp80/m;)J

    move-result-wide v0

    sput-wide v0, Lcom/anthropic/claude/conversation/channel/f;->KS:J

    const/4 v0, 0x1

    invoke-static {v0, v3}, Lp80/l;->W(ILp80/m;)J

    move-result-wide v0

    new-instance v4, Lp80/j;

    invoke-direct {v4, v0, v1}, Lp80/j;-><init>(J)V

    const/4 v0, 0x3

    invoke-static {v0, v3}, Lp80/l;->W(ILp80/m;)J

    move-result-wide v0

    new-instance v5, Lp80/j;

    invoke-direct {v5, v0, v1}, Lp80/j;-><init>(J)V

    invoke-static {v2, v3}, Lp80/l;->W(ILp80/m;)J

    move-result-wide v0

    new-instance v6, Lp80/j;

    invoke-direct {v6, v0, v1}, Lp80/j;-><init>(J)V

    const/16 v9, 0x1e

    invoke-static {v9, v3}, Lp80/l;->W(ILp80/m;)J

    move-result-wide v0

    new-instance v2, Lp80/j;

    invoke-direct {v2, v0, v1}, Lp80/j;-><init>(J)V

    const/16 v0, 0x3c

    invoke-static {v0, v3}, Lp80/l;->W(ILp80/m;)J

    move-result-wide v0

    new-instance v7, Lp80/j;

    invoke-direct {v7, v0, v1}, Lp80/j;-><init>(J)V

    filled-new-array {v4, v5, v6, v2, v7}, [Lp80/j;

    move-result-object v0

    invoke-static {v0}, Lp52/v;->T([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    sput-object v0, Lcom/anthropic/claude/conversation/channel/f;->KT:Ljava/util/List;

    const-string v0, "channel_archived"

    const-string v1, "channel_disabled"

    filled-new-array {v0, v1}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lp52/t;->D9([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v0

    sput-object v0, Lcom/anthropic/claude/conversation/channel/f;->KV:Ljava/util/Set;

    invoke-static {v9, v3}, Lp80/l;->W(ILp80/m;)J

    move-result-wide v0

    sput-wide v0, Lcom/anthropic/claude/conversation/channel/f;->KW:J

    invoke-static {v8, v3}, Lp80/l;->W(ILp80/m;)J

    move-result-wide v0

    sput-wide v0, Lcom/anthropic/claude/conversation/channel/f;->KX:J

    invoke-static {v8, v3}, Lp80/l;->W(ILp80/m;)J

    move-result-wide v0

    sput-wide v0, Lcom/anthropic/claude/conversation/channel/f;->KZ:J

    const/16 v0, 0x5a

    invoke-static {v0, v3}, Lp80/l;->W(ILp80/m;)J

    move-result-wide v0

    sput-wide v0, Lcom/anthropic/claude/conversation/channel/f;->L0:J

    sget-object v0, Lp80/m;->CJ:Lp80/m;

    const/16 v1, 0xc8

    invoke-static {v1, v0}, Lp80/l;->W(ILp80/m;)J

    move-result-wide v0

    sput-wide v0, Lcom/anthropic/claude/conversation/channel/f;->L1:J

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lf60/jz;Ljava/lang/String;Ljava/lang/String;Lf84/g;Lf84/c5;Ld98/d22;Lf67/v;Lp96/f;Lp90/b4;Lb64/q;Lf60/fv;Lf76/bq;Lp51/p;Lp51/p;Lp51/p;Lp51/p;Lf80/m;)V
    .locals 67

    move-object/from16 v5, p18

    iget-object v3, v5, Lf80/m;->CJ:Ljava/lang/Object;

    check-cast v3, Ll88/cr;

    iget-object v7, v5, Lf80/m;->CH:Ljava/lang/Object;

    check-cast v7, Lb09/b2;

    invoke-direct/range {p0 .. p0}, Ljava/lang/Object;-><init>()V

    move-object/from16 v0, p1

    move-object/from16 v8, p0

    iput-object v0, v8, Lcom/anthropic/claude/conversation/channel/f;->CF:Ljava/lang/String;

    move-object/from16 v0, p2

    iput-object v0, v8, Lcom/anthropic/claude/conversation/channel/f;->CG:Lf60/jz;

    move-object/from16 v0, p3

    iput-object v0, v8, Lcom/anthropic/claude/conversation/channel/f;->CH:Ljava/lang/String;

    move-object/from16 v0, p4

    iput-object v0, v8, Lcom/anthropic/claude/conversation/channel/f;->CJ:Ljava/lang/String;

    move-object/from16 v0, p5

    iput-object v0, v8, Lcom/anthropic/claude/conversation/channel/f;->CK:Lf84/g;

    move-object/from16 v0, p6

    iput-object v0, v8, Lcom/anthropic/claude/conversation/channel/f;->CL:Lf84/c5;

    move-object/from16 v0, p7

    iput-object v0, v8, Lcom/anthropic/claude/conversation/channel/f;->CM:Ld98/d22;

    move-object/from16 v0, p8

    iput-object v0, v8, Lcom/anthropic/claude/conversation/channel/f;->CN:Lf67/v;

    move-object/from16 v0, p9

    iput-object v0, v8, Lcom/anthropic/claude/conversation/channel/f;->CP:Lp96/f;

    move-object/from16 v0, p11

    iput-object v0, v8, Lcom/anthropic/claude/conversation/channel/f;->JX:Lb64/q;

    iput-object v5, v8, Lcom/anthropic/claude/conversation/channel/f;->JZ:Lf80/m;

    const/16 v0, 0x40

    const/4 v1, 0x2

    const/4 v2, 0x0

    const/4 v4, 0x1

    invoke-static {v2, v0, v1, v4}, Lp93/v;->C(IIII)Lp93/cl;

    move-result-object v0

    iput-object v0, v8, Lcom/anthropic/claude/conversation/channel/f;->K0:Lp93/cl;

    invoke-static {v0}, Lp93/v;->F(Lp93/cb;)Lp93/cd;

    move-result-object v0

    iput-object v0, v8, Lcom/anthropic/claude/conversation/channel/f;->K1:Lp93/cd;

    iget-object v0, v5, Lf80/m;->CG:Ljava/lang/Object;

    check-cast v0, Le99/dj;

    invoke-virtual {v0}, Le99/dj;->invoke()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lb05/b6;

    iput-object v6, v8, Lcom/anthropic/claude/conversation/channel/f;->K2:Lb05/b6;

    iget-object v0, v6, Lb05/b6;->CG:Ljava/lang/Object;

    check-cast v0, Ld54/tr;

    iput-object v0, v8, Lcom/anthropic/claude/conversation/channel/f;->K3:Ld54/tr;

    new-instance v0, Lb09/b;

    invoke-virtual/range {p17 .. p17}, Lp51/p;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lk32/dg;

    iget-object v1, v1, Lk32/dg;->B:Ljava/lang/String;

    const/4 v2, 0x3

    invoke-direct {v0, v1, v2}, Lb09/b;-><init>(Ljava/lang/String;B)V

    iput-object v0, v8, Lcom/anthropic/claude/conversation/channel/f;->K4:Lb09/b;

    new-instance v0, Lf84/cn;

    invoke-direct {v0, v8}, Lf84/cn;-><init>(Lcom/anthropic/claude/conversation/channel/f;)V

    iput-object v0, v8, Lcom/anthropic/claude/conversation/channel/f;->K5:Lf84/cn;

    new-instance v4, Lf84/cg;

    invoke-direct {v4, v8}, Lf84/cg;-><init>(Lcom/anthropic/claude/conversation/channel/f;)V

    new-instance v0, Lb08/bs;

    invoke-direct {v0, v2}, Lb08/bs;-><init>(B)V

    iput-object v0, v8, Lcom/anthropic/claude/conversation/channel/f;->K6:Lb08/bs;

    new-instance v0, Lq00/d;

    invoke-direct {v0}, Lq00/d;-><init>()V

    iput-object v0, v8, Lcom/anthropic/claude/conversation/channel/f;->K7:Lq00/d;

    iget-object v0, v5, Lf80/m;->CL:Ljava/lang/Object;

    check-cast v0, Le16/j;

    invoke-virtual {v0, v4}, Le16/j;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ll88/cr;

    iput-object v10, v8, Lcom/anthropic/claude/conversation/channel/f;->K8:Ll88/cr;

    iget-object v0, v3, Ll88/cr;->CK:Ljava/lang/Object;

    check-cast v0, Ld55/ls;

    new-instance v9, Lb08/c1;

    invoke-direct {v9, v4, v0}, Lb08/c1;-><init>(Lf84/cg;Ld55/ls;)V

    iput-object v9, v8, Lcom/anthropic/claude/conversation/channel/f;->K9:Lb08/c1;

    new-instance v0, Lf84/b1;

    iget-object v4, v3, Ll88/cr;->CL:Ljava/lang/Object;

    check-cast v4, Le77/f;

    iget-object v5, v3, Ll88/cr;->CJ:Ljava/lang/Object;

    check-cast v5, Le99/dj;

    move-object/from16 v1, p14

    move-object/from16 v2, p15

    move-object/from16 v3, p16

    invoke-direct/range {v0 .. v5}, Lf84/b1;-><init>(Lp51/p;Lp51/p;Lp51/p;Le77/f;Le99/dj;)V

    iput-object v0, v8, Lcom/anthropic/claude/conversation/channel/f;->KB:Lf84/b1;

    new-instance v1, Lf84/cn;

    invoke-direct {v1, v8}, Lf84/cn;-><init>(Lcom/anthropic/claude/conversation/channel/f;)V

    iput-object v1, v8, Lcom/anthropic/claude/conversation/channel/f;->KC:Lf84/cn;

    invoke-static {v6}, Lf08/b;->BK(Lb05/b6;)Z

    move-result v12

    invoke-static {v6}, Lf08/b;->BK(Lb05/b6;)Z

    move-result v18

    iget-boolean v1, v7, Lb09/b2;->B:Z

    move/from16 v28, v1

    new-instance v11, Lf60/b4;

    const/4 v13, 0x1

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x1

    const/16 v23, 0x0

    const/16 v24, 0x1

    const/16 v25, 0x0

    const/16 v26, 0x2

    const/16 v27, 0x1

    const/16 v29, 0x0

    const/16 v30, 0x1

    const/16 v31, 0x0

    const/16 v32, 0x3

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x1

    const/16 v36, 0x0

    const/16 v37, 0x1

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/16 v40, 0x0

    const/16 v41, 0x0

    const/16 v42, 0x3

    const/16 v43, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    const/16 v46, 0x0

    const/16 v47, 0x0

    const/16 v48, 0x0

    const/16 v49, 0x0

    const/16 v50, 0x0

    const/16 v51, 0x0

    const/16 v52, 0x0

    const/16 v53, 0x0

    const/16 v54, 0x0

    const/16 v55, 0x0

    const/16 v56, 0x0

    const/16 v57, 0x0

    const/16 v58, 0x0

    const/16 v59, 0x0

    const/16 v60, 0x0

    const/16 v61, 0x0

    const/16 v62, 0x0

    const/16 v63, 0x0

    const v64, -0x4ffc8344

    const v65, -0x1aa634

    const/16 v66, 0x3f

    invoke-direct/range {v11 .. v66}, Lf60/b4;-><init>(ZIZZZZZLjava/lang/Integer;ZZZZIZIZZZZZIIZZLf60/b3;ZIZZZIZZLd15/t;ZLc72/h;ZZZZZZZZLf62/k3;Lc70/gn;ZZZZZLjava/lang/String;III)V

    iput-object v11, v8, Lcom/anthropic/claude/conversation/channel/f;->KD:Lf60/b4;

    new-instance v11, Lg04/b2;

    new-instance v17, Lf84/c6;

    move-object/from16 v2, v17

    const/4 v1, 0x5

    invoke-direct {v2, v8, v1}, Lf84/c6;-><init>(Lcom/anthropic/claude/conversation/channel/f;B)V

    new-instance v18, Lf84/c6;

    move-object/from16 v3, v18

    const/4 v2, 0x6

    invoke-direct {v3, v8, v2}, Lf84/c6;-><init>(Lcom/anthropic/claude/conversation/channel/f;B)V

    new-instance v19, Lf84/c6;

    move-object/from16 v3, v19

    const/4 v4, 0x7

    invoke-direct {v3, v8, v4}, Lf84/c6;-><init>(Lcom/anthropic/claude/conversation/channel/f;B)V

    new-instance v20, Lf72/n;

    move-object/from16 v3, v20

    invoke-direct {v3, v8, v1}, Lf72/n;-><init>(Ljava/lang/Object;B)V

    new-instance v22, Lf76/bq;

    move-object/from16 v1, v22

    const/16 v3, 0x14

    invoke-direct {v1, v3}, Lf76/bq;-><init>(B)V

    const-string v21, "rows store"

    move-object/from16 v12, p10

    move-object/from16 v13, p9

    move-object/from16 v14, p11

    move-object/from16 v15, p12

    move-object/from16 v16, p13

    const/16 v23, 0x380

    invoke-direct/range {v11 .. v23}, Lg04/b2;-><init>(Lp90/b4;Lp96/f;Lb64/q;Lf60/fv;Lp69/g;Lp69/g;Lp69/g;Lp69/g;Lp69/j;Ljava/lang/String;Lp69/g;I)V

    iput-object v11, v8, Lcom/anthropic/claude/conversation/channel/f;->KF:Lg04/b2;

    new-instance v1, Lf84/bq;

    invoke-direct {v1, v11, v0}, Lf84/bq;-><init>(Lg04/b2;Lf84/b1;)V

    iput-object v1, v8, Lcom/anthropic/claude/conversation/channel/f;->KG:Lf84/bq;

    new-instance v0, Lf80/d;

    new-instance v1, Lf84/c6;

    const/4 v4, 0x1

    invoke-direct {v1, v8, v4}, Lf84/c6;-><init>(Lcom/anthropic/claude/conversation/channel/f;B)V

    move-object/from16 v3, p3

    move-object/from16 v5, p5

    invoke-direct {v0, v5, v3, v11, v1}, Lf80/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    iput-object v0, v8, Lcom/anthropic/claude/conversation/channel/f;->KH:Lf80/d;

    const/4 v0, -0x1

    const/4 v3, 0x0

    invoke-static {v0, v3, v3, v2}, Lm90/jm;->B(IILp69/g;I)Lp92/k;

    move-result-object v0

    iput-object v0, v8, Lcom/anthropic/claude/conversation/channel/f;->KJ:Lp92/k;

    new-instance v0, Lf84/cm;

    invoke-direct {v0, v8, v3}, Lf84/cm;-><init>(Ljava/lang/Object;B)V

    iput-object v0, v8, Lcom/anthropic/claude/conversation/channel/f;->KN:Lf84/cm;

    new-instance v0, Lf84/cn;

    invoke-direct {v0, v8}, Lf84/cn;-><init>(Lcom/anthropic/claude/conversation/channel/f;)V

    iput-object v0, v8, Lcom/anthropic/claude/conversation/channel/f;->KP:Lf84/cn;

    iget-object v0, v10, Ll88/cr;->CG:Ljava/lang/Object;

    check-cast v0, Lf84/cg;

    iget-object v0, v0, Lf84/cg;->B:Lcom/anthropic/claude/conversation/channel/f;

    iget-object v0, v0, Lcom/anthropic/claude/conversation/channel/f;->CP:Lp96/f;

    new-instance v1, Le77/db;

    const/16 v2, 0x12

    invoke-direct {v1, v10, v2}, Le77/db;-><init>(Ljava/lang/Object;B)V

    const/4 v5, 0x4

    invoke-static {v0, v3, v5, v1, v4}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    invoke-virtual {v9}, Lb08/c1;->P()Lf84/h;

    move-result-object v0

    sget-object v1, Lf84/h;->CF:Lf84/h;

    const/4 v2, 0x1

    if-eq v0, v1, :cond_0

    const/4 v2, 0x0

    :cond_0
    iput-boolean v2, v9, Lb08/c1;->F:Z

    new-instance v0, Lf43/q;

    const/16 v1, 0x8

    invoke-direct {v0, v9, v1}, Lf43/q;-><init>(Ljava/lang/Object;B)V

    invoke-static {v13, v3, v5, v0, v4}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    return-void
.end method

.method public static B8(Lg04/bf;)V
    .locals 3

    invoke-virtual {p0}, Lg04/bf;->B()V

    iget-object v2, p0, Lg04/bf;->C:Lf60/db;

    check-cast v2, Lf84/dl;

    iget-object v0, v2, Lf84/dl;->BT:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0}, Lg04/bf;->B()V

    iget-object v0, v2, Lf84/dl;->BT:Lh9/cj;

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v0, v1}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    sget-object v0, Lf84/cv;->CH:Lf84/cv;

    invoke-virtual {p0, v0}, Lg04/bf;->D(Lg04/b6;)V

    return-void
.end method

.method public static BH(Lf84/dl;Lj18/bj9;)Z
    .locals 2

    invoke-virtual {p0}, Lf84/dl;->FK()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lf84/dl;->B:Lg04/f;

    invoke-virtual {v0}, Lg04/f;->D()Lf60/g8;

    move-result-object v0

    sget-object v1, Lf60/g8;->CH:Lf60/g8;

    if-eq v0, v1, :cond_0

    invoke-virtual {p0}, Lf84/dl;->FR()Lp83/l;

    move-result-object v0

    iget-object v1, p1, Lj18/bj9;->JX:Ljava/lang/String;

    invoke-static {v0, v1}, Ld98/fq;->B4(Lp83/l;Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p0}, Lf84/dl;->FR()Lp83/l;

    move-result-object v0

    iget-object v1, p1, Lj18/bj9;->JZ:Ljava/lang/String;

    invoke-static {v0, v1}, Ld98/fq;->B4(Lp83/l;Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-static {p0, p1}, Lcom/anthropic/claude/conversation/channel/f;->CS(Lf84/dl;Lj18/bj9;)Z

    move-result v0

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public static BS(Lj18/bj9;JLjava/lang/String;)Z
    .locals 7

    iget-object v0, p0, Lj18/bj9;->K5:Lp80/n;

    invoke-virtual {v0}, Lp80/n;->K()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    iget-object p0, p0, Lj18/bj9;->JX:Ljava/lang/String;

    new-instance v3, Lp51/k;

    invoke-direct {v3, v0, p0}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    new-instance v4, Lp51/k;

    invoke-direct {v4, v0, p3}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v0, Lf76/bq;

    const/16 v1, 0x18

    invoke-direct {v0, v1}, Lf76/bq;-><init>(B)V

    new-instance v1, Lf76/bq;

    const/16 v2, 0x19

    invoke-direct {v1, v2}, Lf76/bq;-><init>(B)V

    const/4 v2, 0x2

    new-array v2, v2, [Lp69/g;

    const/4 v5, 0x0

    aput-object v0, v2, v5

    const/4 v6, 0x1

    aput-object v1, v2, v6

    invoke-static {v3, v4, v2}, Lp55/c;->D(Ljava/lang/Object;Ljava/lang/Object;[Lp69/g;)I

    move-result v0

    if-lez v0, :cond_0

    return v6

    :cond_0
    return v5
.end method

.method public static BZ(Lg04/bf;Lf84/d6;Lf60/d4;)V
    .locals 13

    .line 1
    invoke-virtual {p0}, Lg04/bf;->B()V

    .line 2
    .line 3
    .line 4
    iget-object v10, p0, Lg04/bf;->C:Lf60/db;

    .line 5
    .line 6
    check-cast v10, Lf84/dl;

    .line 7
    .line 8
    iget-object v0, v10, Lf84/dl;->B:Lg04/f;

    .line 9
    .line 10
    invoke-virtual {v0}, Lg04/f;->C9()Lp83/j;

    .line 11
    .line 12
    .line 13
    move-result-object v0

    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 17
    .line 18
    .line 19
    move-result v1

    .line 20
    if-nez v1, :cond_b

    .line 21
    .line 22
    :cond_0
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 23
    .line 24
    .line 25
    move-result-object v4

    .line 26
    :cond_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-eqz v0, :cond_b

    .line 31
    .line 32
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    check-cast v3, Lf88/kw;

    .line 37
    .line 38
    instance-of v0, v3, Lf88/kt;

    .line 39
    .line 40
    if-eqz v0, :cond_1

    .line 41
    .line 42
    check-cast v3, Lf88/kt;

    .line 43
    .line 44
    iget-object v0, v3, Lf88/kt;->KB:Lf88/m0;

    .line 45
    .line 46
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 47
    .line 48
    .line 49
    instance-of v0, v0, Lf88/ks;

    .line 50
    .line 51
    if-nez v0, :cond_1

    .line 52
    .line 53
    iget-object v0, v3, Lf88/kt;->CG:Lf88/k3;

    .line 54
    .line 55
    iget-object v0, v0, Lf88/k3;->B:Ljava/lang/String;

    .line 56
    .line 57
    iget-object v1, p1, Lf84/d6;->CG:Ljava/lang/String;

    .line 58
    .line 59
    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 60
    .line 61
    .line 62
    move-result v0

    .line 63
    if-eqz v0, :cond_1

    .line 64
    .line 65
    iget-object v4, p1, Lf84/d6;->CG:Ljava/lang/String;

    .line 66
    .line 67
    invoke-static {v10}, Lf04/fh;->C4(Lf84/dl;)Ljava/util/ArrayList;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->listIterator(I)Ljava/util/ListIterator;

    .line 76
    .line 77
    .line 78
    move-result-object p1

    .line 79
    :cond_2
    invoke-interface {p1}, Ljava/util/ListIterator;->hasPrevious()Z

    .line 80
    .line 81
    .line 82
    move-result v0

    .line 83
    const/4 v3, 0x0

    .line 84
    if-eqz v0, :cond_3

    .line 85
    .line 86
    invoke-interface {p1}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 87
    .line 88
    .line 89
    move-result-object v3

    .line 90
    move-object v0, v3

    .line 91
    check-cast v0, Lf88/kt;

    .line 92
    .line 93
    invoke-static {v0}, Lf04/fh;->BH(Lf88/kt;)Z

    .line 94
    .line 95
    .line 96
    move-result v1

    .line 97
    if-eqz v1, :cond_2

    .line 98
    .line 99
    iget-object v0, v0, Lf88/kt;->CG:Lf88/k3;

    .line 100
    .line 101
    iget-object v0, v0, Lf88/k3;->B:Ljava/lang/String;

    .line 102
    .line 103
    invoke-static {v0, v4}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result v0

    .line 107
    if-eqz v0, :cond_2

    .line 108
    .line 109
    :cond_3
    check-cast v3, Lf88/kt;

    .line 110
    .line 111
    invoke-static {p0, p2}, Lcom/anthropic/claude/conversation/channel/f;->C2(Lg04/bf;Lf60/d4;)V

    .line 112
    .line 113
    .line 114
    if-eqz v3, :cond_b

    .line 115
    .line 116
    invoke-static {v3}, Lf04/fh;->B8(Lf88/kt;)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object p1

    .line 120
    invoke-virtual {p0}, Lg04/bf;->B()V

    .line 121
    .line 122
    .line 123
    invoke-static {v10}, Lf04/fh;->C4(Lf84/dl;)Ljava/util/ArrayList;

    .line 124
    .line 125
    .line 126
    move-result-object v4

    .line 127
    new-instance p2, Ljava/util/ArrayList;

    .line 128
    .line 129
    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 130
    .line 131
    .line 132
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 133
    .line 134
    .line 135
    move-result v6

    .line 136
    const/4 v3, 0x0

    .line 137
    :cond_4
    :goto_0
    if-ge v3, v6, :cond_8

    .line 138
    .line 139
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 140
    .line 141
    .line 142
    move-result-object v5

    .line 143
    add-int/lit8 v3, v3, 0x1

    .line 144
    .line 145
    move-object v0, v5

    .line 146
    check-cast v0, Lf88/kt;

    .line 147
    .line 148
    invoke-static {v10, v0}, Lf04/fh;->BJ(Lf84/dl;Lf88/kt;)Z

    .line 149
    .line 150
    .line 151
    move-result v1

    .line 152
    if-eqz v1, :cond_4

    .line 153
    .line 154
    invoke-static {v0}, Lf04/fh;->B8(Lf88/kt;)Ljava/lang/String;

    .line 155
    .line 156
    .line 157
    move-result-object v0

    .line 158
    if-nez v0, :cond_6

    .line 159
    .line 160
    const/4 v0, 0x1

    .line 161
    if-eqz p1, :cond_7

    .line 162
    .line 163
    :cond_5
    const/4 v0, 0x0

    .line 164
    goto :goto_1

    .line 165
    :cond_6
    if-eqz p1, :cond_5

    .line 166
    .line 167
    invoke-virtual {v0, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 168
    .line 169
    .line 170
    move-result v0

    .line 171
    :cond_7
    :goto_1
    if-eqz v0, :cond_4

    .line 172
    .line 173
    invoke-virtual {p2, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 174
    .line 175
    .line 176
    goto :goto_0

    .line 177
    :cond_8
    invoke-static {p2}, Ld54/dz;->F(Ljava/util/ArrayList;)Ljava/util/Iterator;

    .line 178
    .line 179
    .line 180
    move-result-object v12

    .line 181
    :cond_9
    :goto_2
    move-object v0, v12

    .line 182
    check-cast v0, Lp52/bm;

    .line 183
    .line 184
    iget-object v0, v0, Lp52/bm;->CG:Ljava/util/ListIterator;

    .line 185
    .line 186
    invoke-interface {v0}, Ljava/util/ListIterator;->hasPrevious()Z

    .line 187
    .line 188
    .line 189
    move-result v1

    .line 190
    if-eqz v1, :cond_b

    .line 191
    .line 192
    invoke-interface {v0}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    .line 193
    .line 194
    .line 195
    move-result-object v0

    .line 196
    check-cast v0, Lf88/kt;

    .line 197
    .line 198
    invoke-virtual {v10}, Lf84/dl;->FG()Lp83/l;

    .line 199
    .line 200
    .line 201
    move-result-object v1

    .line 202
    iget-object v2, v0, Lf88/kt;->CG:Lf88/k3;

    .line 203
    .line 204
    iget-object v11, v0, Lf88/kt;->CF:Lf88/k3;

    .line 205
    .line 206
    iget-object v0, v2, Lf88/k3;->B:Ljava/lang/String;

    .line 207
    .line 208
    new-instance v2, Lk32/d5;

    .line 209
    .line 210
    invoke-direct {v2, v0}, Lk32/d5;-><init>(Ljava/lang/String;)V

    .line 211
    .line 212
    .line 213
    invoke-interface {v1, v2}, Lp83/l;->B5(Ljava/lang/Object;)Lp83/l;

    .line 214
    .line 215
    .line 216
    move-result-object v0

    .line 217
    iget-object v1, v10, Lf84/dl;->BR:Lh9/cj;

    .line 218
    .line 219
    invoke-virtual {v1, v0}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    .line 220
    .line 221
    .line 222
    new-instance v0, Lf60/d4;

    .line 223
    .line 224
    const/4 v1, 0x0

    .line 225
    if-eqz v11, :cond_a

    .line 226
    .line 227
    iget-object v1, v11, Lf88/k3;->B:Ljava/lang/String;

    .line 228
    .line 229
    :cond_a
    const/4 v2, 0x0

    .line 230
    const/4 v3, 0x0

    .line 231
    const/4 v4, 0x0

    .line 232
    const/4 v5, 0x0

    .line 233
    const/4 v6, 0x0

    .line 234
    const/4 v7, 0x0

    .line 235
    const/4 v8, 0x0

    .line 236
    const/16 v9, 0x1fe

    .line 237
    .line 238
    invoke-direct/range {v0 .. v9}, Lf60/d4;-><init>(Ljava/lang/String;Lcom/anthropic/claude/api/errors/b;Lf88/cw;Lf60/d6;ZZZZI)V

    .line 239
    .line 240
    .line 241
    invoke-virtual {p0}, Lg04/bf;->B()V

    .line 242
    .line 243
    .line 244
    iget-object v1, p0, Lg04/bf;->F:Lg04/b3;

    .line 245
    .line 246
    invoke-static {v10, v0, v1, v2}, Lf07/bv;->B0(Lg04/h;Lf60/d8;Lg04/b3;Ljava/lang/String;)V

    .line 247
    .line 248
    .line 249
    if-eqz v11, :cond_9

    .line 250
    .line 251
    iget-object v0, v11, Lf88/k3;->B:Ljava/lang/String;

    .line 252
    .line 253
    new-instance v1, Lf84/cq;

    .line 254
    .line 255
    new-instance v2, Lf60/dz;

    .line 256
    .line 257
    invoke-direct {v2, v0}, Lf60/dz;-><init>(Ljava/lang/String;)V

    .line 258
    .line 259
    .line 260
    invoke-direct {v1, v2}, Lf84/cq;-><init>(Lf60/f6;)V

    .line 261
    .line 262
    .line 263
    invoke-virtual {p0, v1}, Lg04/bf;->D(Lg04/b6;)V

    .line 264
    .line 265
    .line 266
    goto :goto_2

    .line 267
    :cond_b
    return-void
.end method

.method public static C2(Lg04/bf;Lf60/d4;)V
    .locals 4

    invoke-virtual {p0}, Lg04/bf;->B()V

    iget-object v0, p0, Lg04/bf;->C:Lf60/db;

    move-object v1, v0

    check-cast v1, Lg04/h;

    invoke-virtual {p0}, Lg04/bf;->B()V

    iget-object v2, p0, Lg04/bf;->F:Lg04/b3;

    const/4 v3, 0x0

    invoke-static {v1, p1, v2, v3}, Lf07/bv;->B0(Lg04/h;Lf60/d8;Lg04/b3;Ljava/lang/String;)V

    invoke-virtual {p0}, Lg04/bf;->B()V

    invoke-static {v0, p1}, Lf60/gz;->F(Lf60/db;Lf60/d8;)Lf60/dq;

    move-result-object p1

    if-eqz p1, :cond_0

    new-instance v0, Lf84/cq;

    invoke-direct {v0, p1}, Lf84/cq;-><init>(Lf60/f6;)V

    invoke-virtual {p0, v0}, Lg04/bf;->D(Lg04/b6;)V

    :cond_0
    return-void
.end method

.method public static CK(Lf84/dl;)Ljava/lang/String;
    .locals 2

    iget-object p0, p0, Lf84/dl;->B:Lg04/f;

    invoke-virtual {p0}, Lg04/f;->C1()Lf88/dx;

    move-result-object v0

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Lf88/dx;->C()Ljava/util/List;

    move-result-object v0

    if-eqz v0, :cond_2

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    move-object v0, v1

    check-cast v0, Lf88/k3;

    iget-boolean v0, v0, Lf88/k3;->BQ:Z

    if-nez v0, :cond_0

    :cond_1
    check-cast v1, Lf88/k3;

    if-eqz v1, :cond_2

    iget-object v0, v1, Lf88/k3;->B:Ljava/lang/String;

    return-object v0

    :cond_2
    const/4 v0, 0x0

    return-object v0
.end method

.method public static CL(Lg04/bf;)V
    .locals 5

    invoke-virtual {p0}, Lg04/bf;->B()V

    iget-object v0, p0, Lg04/bf;->C:Lf60/db;

    check-cast v0, Lf84/dl;

    invoke-virtual {v0}, Lf84/dl;->FR()Lp83/l;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_0
    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Lj18/bj9;

    iget-boolean v1, v1, Lj18/bj9;->K0:Z

    if-eqz v1, :cond_0

    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    new-instance v0, Lf76/bq;

    const/16 v1, 0x16

    invoke-direct {v0, v1}, Lf76/bq;-><init>(B)V

    new-instance v1, Lf76/bq;

    const/16 v2, 0x17

    invoke-direct {v1, v2}, Lf76/bq;-><init>(B)V

    const/4 v2, 0x2

    new-array v2, v2, [Lp69/g;

    const/4 v4, 0x0

    aput-object v0, v2, v4

    const/4 v4, 0x1

    aput-object v1, v2, v4

    invoke-static {v2}, Lp55/c;->B([Lp69/g;)Lp55/b;

    move-result-object v0

    invoke-static {v3, v0}, Lp52/b2;->CM(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj18/bj9;

    new-instance v1, Lf84/d1;

    const/4 v2, 0x0

    if-eqz v0, :cond_2

    iget-object v2, v0, Lj18/bj9;->JX:Ljava/lang/String;

    :cond_2
    const/4 v0, 0x4

    invoke-direct {v1, v0, v4, v2}, Lf84/d1;-><init>(IZLjava/lang/String;)V

    invoke-virtual {p0, v1}, Lg04/bf;->D(Lg04/b6;)V

    return-void
.end method

.method public static CM(Lg04/bf;)V
    .locals 3

    invoke-virtual {p0}, Lg04/bf;->B()V

    iget-object v2, p0, Lg04/bf;->C:Lf60/db;

    check-cast v2, Lf84/dl;

    iget-object v0, v2, Lf84/dl;->BP:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget-object v0, v2, Lf84/dl;->BP:Lh9/cj;

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v0, v1}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    sget-object v0, Lf84/cv;->CJ:Lf84/cv;

    invoke-virtual {p0, v0}, Lg04/bf;->D(Lg04/b6;)V

    return-void
.end method

.method public static CP(Lf84/dl;)Ljava/util/ArrayList;
    .locals 3

    invoke-virtual {p0}, Lf84/dl;->FR()Lp83/l;

    move-result-object p0

    invoke-interface {p0}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    new-instance p0, Ljava/util/ArrayList;

    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_0
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Lj18/bj9;

    invoke-static {v1}, Lj18/dm7;->B(Lj18/bj9;)Z

    move-result v1

    if-nez v1, :cond_0

    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    return-object p0
.end method

.method public static CR(Lg04/bf;)V
    .locals 9

    invoke-virtual {p0}, Lg04/bf;->B()V

    iget-object v8, p0, Lg04/bf;->C:Lf60/db;

    check-cast v8, Lf84/dl;

    sget-object v0, Lf60/dd;->CF:Lf60/dd;

    invoke-virtual {v8, v0}, Lf84/dl;->F5(Lf60/dd;)V

    invoke-virtual {p0}, Lg04/bf;->B()V

    invoke-virtual {p0}, Lg04/bf;->B()V

    invoke-virtual {v8}, Lf84/dl;->G1()Lf84/ds;

    move-result-object v0

    iget-object v1, v0, Lf84/ds;->C:Lp83/l;

    invoke-interface {v1}, Lp83/l;->B8()Lp83/l;

    move-result-object v2

    const/4 v1, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/16 v7, 0x3d

    invoke-static/range {v0 .. v7}, Lf84/ds;->B38(Lf84/ds;Lf84/dt;Lp83/l;Lp83/l;Lp83/l;Lp83/l;Lp83/l;I)Lf84/ds;

    move-result-object v0

    invoke-virtual {v8, v0}, Lf84/dl;->G8(Lf84/ds;)V

    invoke-static {p0}, Lcom/anthropic/claude/conversation/channel/f;->DH(Lg04/bf;)V

    return-void
.end method

.method public static CS(Lf84/dl;Lj18/bj9;)Z
    .locals 6

    invoke-virtual {p0}, Lf84/dl;->FR()Lp83/l;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_0
    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    move-object v0, v5

    check-cast v0, Lj18/bj9;

    iget-boolean v1, v0, Lj18/bj9;->K0:Z

    if-eqz v1, :cond_0

    invoke-virtual {p0}, Lf84/dl;->FJ()Lp83/n;

    move-result-object v1

    iget-object v0, v0, Lj18/bj9;->JX:Ljava/lang/String;

    new-instance v2, Lk32/d5;

    invoke-direct {v2, v0}, Lk32/d5;-><init>(Ljava/lang/String;)V

    invoke-interface {v1, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p0

    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    const/4 v3, 0x0

    if-eqz v0, :cond_3

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj18/bj9;

    iget-object v3, v0, Lj18/bj9;->K5:Lp80/n;

    :cond_2
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj18/bj9;

    iget-object v0, v0, Lj18/bj9;->K5:Lp80/n;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v3, v0}, Lp80/n;->B(Lp80/n;)I

    move-result v1

    if-lez v1, :cond_2

    move-object v3, v0

    goto :goto_1

    :cond_3
    if-eqz v3, :cond_4

    iget-object p1, p1, Lj18/bj9;->K5:Lp80/n;

    invoke-virtual {p1, v3}, Lp80/n;->B(Lp80/n;)I

    move-result v0

    if-gez v0, :cond_4

    const/4 v0, 0x1

    return v0

    :cond_4
    const/4 v0, 0x0

    return v0
.end method

.method public static CX(Lf84/dl;)V
    .locals 41

    move-object/from16 v4, p0

    iget-object v0, v4, Lf84/dl;->B:Lg04/f;

    invoke-virtual {v0}, Lg04/f;->C9()Lp83/j;

    move-result-object v0

    new-instance v3, Ljava/util/ArrayList;

    const/16 v1, 0xa

    invoke-static {v0, v1}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {v3, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v40

    :goto_0
    invoke-interface/range {v40 .. v40}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface/range {v40 .. v40}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lf88/kw;

    instance-of v0, v2, Lf88/kt;

    if-eqz v0, :cond_1

    move-object v5, v2

    check-cast v5, Lf88/kt;

    iget-object v0, v5, Lf88/kt;->CG:Lf88/k3;

    iget-object v1, v0, Lf88/k3;->BP:Lf88/k8;

    if-eqz v1, :cond_1

    iget-boolean v0, v0, Lf88/k3;->BQ:Z

    if-nez v0, :cond_1

    iget-object v6, v5, Lf88/kt;->CF:Lf88/k3;

    const/4 v0, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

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

    const/16 v23, 0x0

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

    const/16 v38, -0x1

    const v39, 0x7ffffbff

    if-eqz v6, :cond_0

    invoke-static/range {v6 .. v39}, Lf88/k3;->B(Lf88/k3;Ljava/lang/String;Ljava/lang/String;Lc84/d0;IZLc84/g3;Ljava/lang/Long;ZLjava/lang/String;Lc84/cd;Lf88/km;Lp83/f;Lc84/p;Ljava/lang/String;Lf88/tg;Lc84/fk;Lp83/f;ZLf88/k8;ZLp83/f;ZZLf88/pl;ZZLjava/lang/String;Lp83/f;Lf14/bs;Lp83/f;Ljava/util/List;II)Lf88/k3;

    move-result-object v0

    :cond_0
    iget-object v6, v5, Lf88/kt;->CG:Lf88/k3;

    invoke-static/range {v6 .. v39}, Lf88/k3;->B(Lf88/k3;Ljava/lang/String;Ljava/lang/String;Lc84/d0;IZLc84/g3;Ljava/lang/Long;ZLjava/lang/String;Lc84/cd;Lf88/km;Lp83/f;Lc84/p;Ljava/lang/String;Lf88/tg;Lc84/fk;Lp83/f;ZLf88/k8;ZLp83/f;ZZLf88/pl;ZZLjava/lang/String;Lp83/f;Lf14/bs;Lp83/f;Ljava/util/List;II)Lf88/k3;

    move-result-object v7

    move-object v6, v0

    const v21, 0x3ffffc

    invoke-static/range {v5 .. v21}, Lf88/kt;->B(Lf88/kt;Lf88/k3;Lf88/k3;Ljava/lang/String;ZLjava/lang/Long;Lf88/ls;ZLjava/lang/String;Ljava/lang/Integer;ZZZZZLf88/m0;I)Lf88/kt;

    move-result-object v2

    :cond_1
    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_2
    invoke-static {v3}, Lp83/b;->J(Ljava/lang/Iterable;)Lp83/j;

    move-result-object v0

    invoke-virtual {v4, v0}, Lf84/dl;->BZ(Lp83/j;)V

    return-void
.end method

.method public static final D0(Lp70/b2;Lf84/d5;Lp70/b7;Lg04/bf;)V
    .locals 9

    invoke-virtual {p3}, Lg04/bf;->B()V

    iget-object v3, p3, Lg04/bf;->C:Lf60/db;

    check-cast v3, Lf84/dl;

    iget-object v0, v3, Lf84/dl;->V:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lf84/bb;

    iget-object v1, p1, Lf84/d5;->CF:Ljava/lang/String;

    iget-object v0, v0, Lf84/bb;->C:Lp83/l;

    new-instance v2, Lj18/ds2;

    invoke-direct {v2, v1}, Lj18/ds2;-><init>(Ljava/lang/String;)V

    invoke-interface {v0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lf84/b9;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    iget-boolean v0, v0, Lf84/b9;->B:Z

    const/4 v2, 0x1

    if-ne v0, v2, :cond_0

    const/4 v1, 0x1

    :cond_0
    iput-boolean v1, p0, Lp70/b2;->CF:Z

    invoke-virtual {p3}, Lg04/bf;->B()V

    invoke-virtual {p3}, Lg04/bf;->B()V

    iget-object v0, v3, Lf84/dl;->V:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lf84/bb;

    iget-object v6, p1, Lf84/d5;->CF:Ljava/lang/String;

    iget-object p1, p1, Lf84/d5;->CG:Ljava/lang/String;

    iget-object p2, p2, Lp70/b7;->CF:Ljava/lang/Object;

    sget-object v0, Lf84/c;->J:Lf84/c;

    invoke-static {p2, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    new-instance v7, Lf84/bb;

    iget-object v4, v5, Lf84/bb;->B:Lp83/l;

    if-eqz v0, :cond_1

    new-instance v0, Lj18/ds2;

    invoke-direct {v0, v6}, Lj18/ds2;-><init>(Ljava/lang/String;)V

    new-instance v1, Lk32/f5;

    invoke-direct {v1, p1}, Lk32/f5;-><init>(Ljava/lang/String;)V

    new-instance v2, Lp51/k;

    invoke-direct {v2, v0, v1}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v0, Lf84/b8;

    const/4 v1, 0x0

    const/16 v8, 0x14

    invoke-direct {v0, v1, v8}, Lf84/b8;-><init>(II)V

    invoke-interface {v4, v2, v0}, Lp83/l;->BB(Ljava/lang/Object;Ljava/lang/Object;)Lp83/l;

    move-result-object v4

    :cond_1
    iget-object v0, v5, Lf84/bb;->C:Lp83/l;

    new-instance v1, Lj18/ds2;

    invoke-direct {v1, v6}, Lj18/ds2;-><init>(Ljava/lang/String;)V

    invoke-interface {v0, v1}, Lp83/l;->B5(Ljava/lang/Object;)Lp83/l;

    move-result-object v0

    invoke-direct {v7, v4, v0}, Lf84/bb;-><init>(Lp83/l;Lp83/l;)V

    iget-object v0, v3, Lf84/dl;->V:Lh9/cj;

    invoke-virtual {v0, v7}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    return-void
.end method

.method public static D2(Lf84/dl;Ljava/lang/String;)Lf88/kt;
    .locals 4

    iget-object p0, p0, Lf84/dl;->B:Lg04/f;

    invoke-virtual {p0}, Lg04/f;->C9()Lp83/j;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Lp52/b;

    invoke-virtual {v1}, Lp52/b;->B()I

    move-result v1

    invoke-interface {v0, v1}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    move-result-object p0

    :cond_0
    invoke-interface {p0}, Ljava/util/ListIterator;->hasPrevious()Z

    move-result v0

    const/4 v3, 0x0

    if-eqz v0, :cond_1

    invoke-interface {p0}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    move-result-object v3

    move-object v2, v3

    check-cast v2, Lf88/kw;

    instance-of v0, v2, Lf88/kt;

    if-eqz v0, :cond_0

    check-cast v2, Lf88/kt;

    iget-object v0, v2, Lf88/kt;->KB:Lf88/m0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    instance-of v0, v0, Lf88/ks;

    if-nez v0, :cond_0

    iget-boolean v0, v2, Lf88/kt;->CL:Z

    if-eqz v0, :cond_0

    iget-object v0, v2, Lf88/kt;->CG:Lf88/k3;

    iget-object v0, v0, Lf88/k3;->B:Ljava/lang/String;

    invoke-static {v0, p1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    :cond_1
    instance-of v0, v3, Lf88/kt;

    nop

    if-eqz v0, :cond_2

    check-cast v3, Lf88/kt;

    return-object v3

    :cond_2
    const/4 v0, 0x0

    return-object v0
.end method

.method public static D4(Lf84/dl;Lk26/s;)Z
    .locals 3

    sget-object v0, Lk26/r;->INSTANCE:Lk26/r;

    invoke-static {p1, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x1

    if-nez v0, :cond_0

    instance-of v0, p1, Lk26/q;

    const/4 v2, 0x0

    if-eqz v0, :cond_2

    invoke-virtual {p0}, Lf84/dl;->FR()Lp83/l;

    move-result-object p0

    check-cast p1, Lk26/q;

    iget-object v0, p1, Lk26/q;->B:Ljava/lang/String;

    invoke-static {p0, v0}, Ld98/fq;->H(Lp83/l;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj18/bj9;

    if-eqz v0, :cond_1

    iget-object v0, v0, Lj18/bj9;->KD:Ljava/util/List;

    if-eqz v0, :cond_1

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-ne v0, v1, :cond_1

    :cond_0
    return v1

    :cond_1
    return v2

    :cond_2
    invoke-static {}, Lo80/k;->X()V

    return v2
.end method

.method public static D7(Lg04/bf;)V
    .locals 4

    invoke-virtual {p0}, Lg04/bf;->B()V

    iget-object v3, p0, Lg04/bf;->C:Lf60/db;

    check-cast v3, Lf84/dl;

    invoke-virtual {v3}, Lf84/dl;->FQ()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0}, Lg04/bf;->B()V

    iget-object v0, v3, Lf84/dl;->B3:Lh9/cj;

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v0, v1}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    new-instance v0, Lf84/d7;

    invoke-virtual {p0}, Lg04/bf;->B()V

    iget-object v1, v3, Lf84/dl;->B:Lg04/f;

    invoke-virtual {v1}, Lg04/f;->CP()Lf60/fv;

    move-result-object v1

    instance-of v1, v1, Lf60/fr;

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Lf84/d7;-><init>(ZZ)V

    invoke-virtual {p0, v0}, Lg04/bf;->D(Lg04/b6;)V

    return-void
.end method

.method public static D8(Ld27/d;)Lf60/fk;
    .locals 2

    invoke-static {p0}, Ld27/n;->Q(Ld27/d;)Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object v0, Ld27/z;->CG:Ld27/z;

    goto :goto_0

    :cond_0
    invoke-static {p0}, Ld27/n;->J(Ld27/d;)Z

    move-result p0

    if-eqz p0, :cond_1

    sget-object v0, Ld27/z;->CF:Ld27/z;

    goto :goto_0

    :cond_1
    sget-object v0, Ld27/z;->CH:Ld27/z;

    :goto_0
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    if-eqz v0, :cond_3

    const/4 v1, 0x1

    if-eq v0, v1, :cond_2

    sget-object v0, Lf60/fk;->CM:Lf60/fk;

    return-object v0

    :cond_2
    sget-object v0, Lf60/fk;->CK:Lf60/fk;

    return-object v0

    :cond_3
    sget-object v0, Lf60/fk;->CL:Lf60/fk;

    return-object v0
.end method

.method public static D9(Lg04/bf;)V
    .locals 15

    invoke-virtual {p0}, Lg04/bf;->B()V

    iget-object v9, p0, Lg04/bf;->C:Lf60/db;

    check-cast v9, Lf84/dl;

    iget-object v0, v9, Lf84/dl;->V:Lh9/cj;

    iget-object v10, v9, Lf84/dl;->V:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lf84/bb;

    new-instance v0, Lf34/tv;

    invoke-virtual {v9}, Lf84/dl;->FZ()Lf84/c3;

    move-result-object v2

    const-string v4, ""

    const-string v5, "e91076603ed2"

    const/4 v1, 0x2

    const/4 v3, 0x0

    const/4 v6, 0x0

    const/16 v7, 0x12

    invoke-direct/range {v0 .. v7}, Lf34/tv;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;IB)V

    iget-object v4, v8, Lf84/bb;->B:Lp83/l;

    invoke-interface {v4}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object v3

    check-cast v3, Ljava/lang/Iterable;

    instance-of v1, v3, Ljava/util/Collection;

    if-eqz v1, :cond_0

    move-object v1, v3

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_4

    :cond_0
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_4

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lp51/k;

    iget-object v2, v1, Lp51/k;->CF:Ljava/lang/Object;

    iget-object v1, v1, Lp51/k;->CG:Ljava/lang/Object;

    invoke-virtual {v0, v2, v1}, Lf34/tv;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v4}, Lp83/l;->builder()Lp83/k;

    move-result-object v4

    move-object v1, v4

    check-cast v1, Lp52/n;

    invoke-virtual {v1}, Lp52/n;->C()Ljava/util/Set;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_2
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lp51/k;

    iget-object v2, v1, Lp51/k;->CF:Ljava/lang/Object;

    iget-object v1, v1, Lp51/k;->CG:Ljava/lang/Object;

    invoke-virtual {v0, v2, v1}, Lf34/tv;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    const/4 v2, 0x1

    if-ne v1, v2, :cond_2

    invoke-interface {v3}, Ljava/util/Iterator;->remove()V

    goto :goto_0

    :cond_3
    invoke-interface {v4}, Lp83/k;->build()Lp83/l;

    move-result-object v0

    iget-object v1, v8, Lf84/bb;->C:Lp83/l;

    new-instance v8, Lf84/bb;

    invoke-direct {v8, v0, v1}, Lf84/bb;-><init>(Lp83/l;Lp83/l;)V

    :cond_4
    invoke-virtual {v10, v8}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    invoke-virtual {v9}, Lf84/dl;->FZ()Lf84/c3;

    move-result-object v0

    iget-object v0, v0, Lf84/c3;->F:Lp83/l;

    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    new-instance v1, Lf84/c2;

    const/4 v14, 0x0

    invoke-direct {v1, v6}, Lf84/c2;-><init>(B)V

    invoke-static {v0, v1}, Lp52/b2;->DD(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :cond_5
    :goto_1
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_a

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lj18/kh;

    iget-object v0, v5, Lj18/kh;->C:Ljava/lang/String;

    if-eqz v0, :cond_5

    new-instance v4, Lj18/ds2;

    invoke-direct {v4, v0}, Lj18/ds2;-><init>(Ljava/lang/String;)V

    invoke-virtual {v9}, Lf84/dl;->FZ()Lf84/c3;

    move-result-object v0

    iget-object v1, v4, Lj18/ds2;->B:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lf84/c3;->B(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_6

    const/4 v4, 0x0

    :cond_6
    const/4 v3, 0x0

    if-eqz v4, :cond_7

    iget-object v3, v4, Lj18/ds2;->B:Ljava/lang/String;

    :cond_7
    if-eqz v3, :cond_5

    invoke-virtual {v10}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lf84/bb;

    iget-object v11, v5, Lj18/kh;->B:Ljava/lang/String;

    iget-object v12, v0, Lf84/bb;->C:Lp83/l;

    iget-object v7, v0, Lf84/bb;->B:Lp83/l;

    new-instance v0, Lj18/ds2;

    invoke-direct {v0, v3}, Lj18/ds2;-><init>(Ljava/lang/String;)V

    new-instance v1, Lk32/f5;

    invoke-direct {v1, v11}, Lk32/f5;-><init>(Ljava/lang/String;)V

    new-instance v2, Lp51/k;

    invoke-direct {v2, v0, v1}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-interface {v7, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lf84/b8;

    const/4 v6, 0x0

    if-nez v4, :cond_8

    invoke-interface {v7}, Ljava/util/Map;->size()I

    move-result v0

    const/16 v1, 0x40

    if-ge v0, v1, :cond_9

    new-instance v4, Lf84/b8;

    const/4 v0, 0x3

    invoke-direct {v4, v0, v14}, Lf84/b8;-><init>(II)V

    :cond_8
    new-instance v0, Lj18/ds2;

    invoke-direct {v0, v3}, Lj18/ds2;-><init>(Ljava/lang/String;)V

    invoke-interface {v12, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_9

    iget v13, v4, Lf84/b8;->B:I

    if-eqz v13, :cond_9

    new-instance v6, Lf84/bb;

    new-instance v0, Lj18/ds2;

    invoke-direct {v0, v3}, Lj18/ds2;-><init>(Ljava/lang/String;)V

    new-instance v1, Lk32/f5;

    invoke-direct {v1, v11}, Lk32/f5;-><init>(Ljava/lang/String;)V

    new-instance v2, Lp51/k;

    invoke-direct {v2, v0, v1}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v0, Lf84/b8;

    add-int/lit8 v1, v13, -0x1

    iget v4, v4, Lf84/b8;->C:I

    invoke-direct {v0, v1, v4}, Lf84/b8;-><init>(II)V

    invoke-interface {v7, v2, v0}, Lp83/l;->BB(Ljava/lang/Object;Ljava/lang/Object;)Lp83/l;

    move-result-object v0

    new-instance v1, Lj18/ds2;

    invoke-direct {v1, v3}, Lj18/ds2;-><init>(Ljava/lang/String;)V

    new-instance v2, Lf84/b9;

    invoke-direct {v2, v14}, Lf84/b9;-><init>(Z)V

    invoke-interface {v12, v1, v2}, Lp83/l;->BB(Ljava/lang/Object;Ljava/lang/Object;)Lp83/l;

    move-result-object v1

    invoke-direct {v6, v0, v1}, Lf84/bb;-><init>(Lp83/l;Lp83/l;)V

    :cond_9
    if-eqz v6, :cond_5

    invoke-virtual {v10, v6}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    new-instance v0, Lf84/d5;

    iget-object v1, v5, Lj18/kh;->B:Ljava/lang/String;

    invoke-direct {v0, v3, v1}, Lf84/d5;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {p0, v0}, Lg04/bf;->D(Lg04/b6;)V

    goto/16 :goto_1

    :cond_a
    return-void
.end method

.method public static DG(Lcom/anthropic/claude/conversation/channel/f;Ljava/lang/String;Lf84/bw;ZLd98/n9;)Ljava/lang/Object;
    .locals 4

    iget-object v0, p4, Ld98/n9;->CG:Ljava/lang/Object;

    invoke-static {v0}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p4, Ld98/n9;->CH:Z

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/anthropic/claude/conversation/channel/f;->KF:Lg04/b2;

    new-instance v2, Ld55/jz;

    move v3, p3

    const/16 p3, 0x19

    invoke-direct/range {v2 .. v7}, Ld55/jz;-><init>(ZLjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    const/4 v1, 0x1

    iput-boolean v1, p4, Ld98/n9;->CH:Z

    invoke-virtual {v0, v2, p4}, Lg04/b2;->G(Lp69/g;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Lp59/b;->CF:Lp59/b;

    if-ne v0, v1, :cond_0

    return-object v1

    :cond_0
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method

.method public static DH(Lg04/bf;)V
    .locals 7

    invoke-virtual {p0}, Lg04/bf;->B()V

    iget-object v2, p0, Lg04/bf;->C:Lf60/db;

    move-object v0, v2

    check-cast v0, Lg04/h;

    invoke-virtual {p0}, Lg04/bf;->B()V

    iget-object v1, p0, Lg04/bf;->F:Lg04/b3;

    invoke-virtual {p0}, Lg04/bf;->B()V

    check-cast v2, Lf84/dl;

    invoke-virtual {v2}, Lf84/dl;->G1()Lf84/ds;

    move-result-object v2

    iget-object v2, v2, Lf84/ds;->B:Lf84/dt;

    if-eqz v2, :cond_0

    iget v4, v2, Lf84/dt;->J:I

    const-wide/16 v2, 0x0

    if-eqz v4, :cond_1

    :cond_0
    sget-wide v2, Lg04/b8;->B:J

    :cond_1
    new-instance v4, Lf76/bq;

    const/16 v5, 0x1a

    invoke-direct {v4, v5}, Lf76/bq;-><init>(B)V

    new-instance v5, Lg04/g;

    const/16 v6, 0xa

    invoke-direct {v5, v6}, Lg04/g;-><init>(B)V

    invoke-static/range {v0 .. v5}, Lg04/b8;->BN(Lg04/h;Lg04/b3;JLp69/g;Lp69/g;)V

    return-void
.end method

.method public static DS(Lcom/anthropic/claude/conversation/channel/f;Lf84/dl;Lf88/kt;)V
    .locals 4

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, Lf84/dl;->G1()Lf84/ds;

    move-result-object v0

    iget-object v3, v0, Lf84/ds;->B:Lf84/dt;

    const/4 v2, 0x0

    if-eqz v3, :cond_1

    iget-object v0, v3, Lf84/dt;->B:Ljava/lang/String;

    iget-object v1, p2, Lf88/kt;->CG:Lf88/k3;

    iget-object v1, v1, Lf88/k3;->B:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    const/4 v3, 0x0

    :cond_0
    if-eqz v3, :cond_1

    iget-object v2, v3, Lf84/dt;->C:Ljava/lang/String;

    :cond_1
    invoke-virtual {p0, p1, p2, v2}, Lcom/anthropic/claude/conversation/channel/f;->DR(Lf84/dl;Lf88/kt;Ljava/lang/String;)V

    return-void
.end method

.method public static DV(Lf84/dl;Lf84/dt;)V
    .locals 11

    invoke-virtual {p0}, Lf84/dl;->G1()Lf84/ds;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object v1, p1

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/16 v7, 0x3e

    invoke-static/range {v0 .. v7}, Lf84/ds;->B38(Lf84/ds;Lf84/dt;Lp83/l;Lp83/l;Lp83/l;Lp83/l;Lp83/l;I)Lf84/ds;

    move-result-object v0

    invoke-virtual {p0, v0}, Lf84/dl;->G8(Lf84/ds;)V

    iget-object v0, p0, Lf84/dl;->B:Lg04/f;

    iget-object v8, v0, Lg04/f;->G:Lf88/f7;

    iget-object v0, p1, Lf84/dt;->B:Ljava/lang/String;

    const-string v1, "#0"

    invoke-virtual {v0, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    iget-object v10, p1, Lf84/dt;->B:Ljava/lang/String;

    iget v0, p1, Lf84/dt;->J:I

    if-lez v0, :cond_0

    iget-object v1, p1, Lf84/dt;->G:Ljava/util/List;

    invoke-static {v1, v0}, Lp52/b2;->BT(Ljava/lang/Iterable;I)Ljava/util/List;

    move-result-object v2

    const-string v3, "\n\n"

    invoke-static/range {v2 .. v7}, Lp52/b2;->C9(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lp69/g;I)Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    :cond_0
    iget-object v0, p1, Lf84/dt;->F:Ljava/lang/String;

    :goto_0
    invoke-static {v9, v10, v4, v0, v4}, Lf88/v5;->C(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Z)Lf88/v;

    move-result-object v0

    invoke-static {v0}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-virtual {v8, v0}, Lf88/f7;->Q(Ljava/util/List;)V

    iget-object p1, p1, Lf84/dt;->B:Ljava/lang/String;

    invoke-virtual {p0, p1}, Lf84/dl;->T(Ljava/lang/String;)V

    return-void
.end method

.method public static DZ(Lg04/bf;)V
    .locals 3

    invoke-virtual {p0}, Lg04/bf;->B()V

    iget-object v2, p0, Lg04/bf;->C:Lf60/db;

    check-cast v2, Lf84/dl;

    iget-object v0, v2, Lf84/dl;->M:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0}, Lg04/bf;->B()V

    iget-object v0, v2, Lf84/dl;->M:Lh9/cj;

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v0, v1}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    sget-object v0, Lf84/cv;->CK:Lf84/cv;

    invoke-virtual {p0, v0}, Lg04/bf;->D(Lg04/b6;)V

    return-void
.end method

.method public static F4(Lf84/dl;)Lf16/db4;
    .locals 6

    iget-object p0, p0, Lf84/dl;->B:Lg04/f;

    invoke-virtual {p0}, Lg04/f;->C9()Lp83/j;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Lp52/b;

    invoke-virtual {v1}, Lp52/b;->B()I

    move-result v1

    invoke-interface {v0, v1}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    move-result-object v5

    :cond_0
    invoke-interface {v5}, Ljava/util/ListIterator;->hasPrevious()Z

    move-result v0

    const/4 v3, 0x0

    if-eqz v0, :cond_1

    invoke-interface {v5}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    move-result-object v3

    move-object v4, v3

    check-cast v4, Lf88/kw;

    instance-of v0, v4, Lf88/kt;

    if-eqz v0, :cond_0

    check-cast v4, Lf88/kt;

    iget-object v0, v4, Lf88/kt;->KB:Lf88/m0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    instance-of v0, v0, Lf88/ks;

    if-nez v0, :cond_0

    iget-boolean v0, v4, Lf88/kt;->CL:Z

    if-eqz v0, :cond_0

    iget-object v0, v4, Lf88/kt;->CG:Lf88/k3;

    iget-object v0, v0, Lf88/k3;->BP:Lf88/k8;

    if-nez v0, :cond_0

    :cond_1
    instance-of v0, v3, Lf88/kt;

    nop

    if-eqz v0, :cond_2

    check-cast v3, Lf88/kt;

    goto :goto_0

    :cond_2
    const/4 v3, 0x0

    :goto_0
    if-eqz v3, :cond_4

    iget-object v0, v3, Lf88/kt;->CH:Ljava/lang/String;

    if-eqz v0, :cond_4

    invoke-virtual {p0}, Lg04/f;->C1()Lf88/dx;

    move-result-object v1

    const/4 v4, 0x0

    if-eqz v1, :cond_3

    iget-object v1, v1, Lf88/dx;->B:Lp83/l;

    if-eqz v1, :cond_3

    invoke-static {v1, v0}, Ld98/fq;->H(Lp83/l;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lf88/k3;

    :cond_3
    if-eqz v4, :cond_4

    new-instance v5, Lf16/db4;

    iget-object v0, v3, Lf88/kt;->CG:Lf88/k3;

    iget-object v3, v0, Lf88/k3;->B:Ljava/lang/String;

    iget-object v0, v4, Lf88/k3;->B:Ljava/lang/String;

    sget-object v1, Lp80/n;->CH:Lp80/n;

    iget-object v1, v4, Lf88/k3;->K:Ljava/lang/Long;

    if-eqz v1, :cond_4

    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v1

    invoke-static {v1, v2}, Lp80/h;->B(J)Lp80/n;

    move-result-object v1

    invoke-direct {v5, v3, v0, v1}, Lf16/db4;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    return-object v5

    :cond_4
    const/4 v0, 0x0

    return-object v0
.end method

.method public static F5(Ljava/util/List;Ljava/util/Map;Lf84/dl;)Ljava/util/ArrayList;
    .locals 5

    new-instance v4, Ljava/util/ArrayList;

    const/16 v0, 0xa

    invoke-static {p0, v0}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v0

    invoke-direct {v4, v0}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lj18/bj9;

    iget-object v0, v3, Lj18/bj9;->JX:Ljava/lang/String;

    invoke-static {v0, p1}, Ld54/ss;->B9(Ljava/lang/String;Ljava/util/Map;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj18/bj9;

    invoke-virtual {p2}, Lf84/dl;->FR()Lp83/l;

    move-result-object v1

    iget-object v2, v3, Lj18/bj9;->JX:Ljava/lang/String;

    invoke-static {v1, v2}, Ld98/fq;->H(Lp83/l;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lj18/bj9;

    invoke-static {v3, v0, v1}, Lj18/bk4;->J(Lj18/bj9;Lj18/bj9;Lj18/bj9;)Lj18/bj9;

    move-result-object v0

    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    return-object v4
.end method

.method public static S(Lf84/dl;)Z
    .locals 1

    invoke-virtual {p0}, Lf84/dl;->FW()Lp83/l;

    move-result-object p0

    invoke-interface {p0}, Ljava/util/Map;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_1

    invoke-interface {p0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map$Entry;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_1
    const/4 v0, 0x0

    return v0
.end method


# virtual methods
.method public final B2(Lf84/dl;Lf88/k3;Ljava/lang/String;)Lb09/b;
    .locals 11

    iget-object v0, p2, Lf88/k3;->K:Ljava/lang/Long;

    iget-object v5, p2, Lf88/k3;->B:Ljava/lang/String;

    if-eqz v0, :cond_10

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v8

    iget-object v0, p2, Lf88/k3;->BP:Lf88/k8;

    const/4 p2, 0x0

    if-eqz v0, :cond_0

    iget-object p2, v0, Lf88/k8;->B:Ljava/lang/String;

    :cond_0
    invoke-static {p1}, Lcom/anthropic/claude/conversation/channel/f;->CP(Lf84/dl;)Ljava/util/ArrayList;

    move-result-object v6

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    move-result v10

    const/4 v2, 0x0

    :cond_1
    :goto_0
    if-ge v2, v10, :cond_3

    invoke-virtual {v6, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v7

    add-int/lit8 v2, v2, 0x1

    move-object v4, v7

    check-cast v4, Lj18/bj9;

    if-nez p2, :cond_2

    iget-boolean v0, v4, Lj18/bj9;->K0:Z

    goto :goto_1

    :cond_2
    iget-object v0, v4, Lj18/bj9;->JZ:Ljava/lang/String;

    invoke-static {v0, p2}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    :goto_1
    if-eqz v0, :cond_1

    invoke-static {v4, v8, v9, v5}, Lcom/anthropic/claude/conversation/channel/f;->BS(Lj18/bj9;JLjava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_3
    sget-object v0, Lf84/dq;->B:Lp55/b;

    invoke-static {v3, v0}, Lp52/b2;->DD(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    move-result-object v4

    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :cond_4
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    const/4 v2, 0x0

    if-eqz v0, :cond_5

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, Lj18/bj9;

    iget-object v0, v3, Lj18/bj9;->K1:Lj18/b97;

    instance-of v0, v0, Lj18/b94;

    if-eqz v0, :cond_4

    iget-object v0, v3, Lj18/bj9;->KJ:Ljava/lang/String;

    invoke-static {v0, v5}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-virtual {p0, v3}, Lcom/anthropic/claude/conversation/channel/f;->CV(Lj18/bj9;)Z

    move-result v0

    if-nez v0, :cond_4

    :cond_5
    check-cast v2, Lj18/bj9;

    const/4 v6, 0x4

    if-eqz v2, :cond_6

    new-instance v0, Lb09/b;

    iget-object v1, v2, Lj18/bj9;->JX:Ljava/lang/String;

    invoke-direct {v0, v1, v6}, Lb09/b;-><init>(Ljava/lang/String;B)V

    return-object v0

    :cond_6
    if-nez p3, :cond_7

    invoke-virtual {p1}, Lf84/dl;->FL()Ljava/lang/String;

    move-result-object p3

    :cond_7
    const/4 v0, 0x0

    if-eqz p3, :cond_8

    new-instance v0, Lk32/f5;

    invoke-direct {v0, p3}, Lk32/f5;-><init>(Ljava/lang/String;)V

    :cond_8
    if-eqz p2, :cond_9

    const/4 v0, 0x0

    :cond_9
    const/4 p1, 0x0

    if-eqz v0, :cond_a

    iget-object p1, v0, Lk32/f5;->B:Ljava/lang/String;

    :cond_a
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_b
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    const/4 v2, 0x0

    if-eqz v0, :cond_d

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v4, v2

    check-cast v4, Lj18/bj9;

    iget-object v3, v4, Lj18/bj9;->K1:Lj18/b97;

    instance-of v0, v3, Lj18/b95;

    if-nez v0, :cond_d

    instance-of v0, v3, Lj18/b94;

    if-eqz v0, :cond_b

    if-eqz p1, :cond_c

    check-cast v3, Lj18/b94;

    iget-object v0, v3, Lj18/b94;->B:Ljava/lang/String;

    invoke-static {v0, p1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_b

    :cond_c
    iget-object v0, v4, Lj18/bj9;->KJ:Ljava/lang/String;

    if-nez v0, :cond_b

    invoke-virtual {p0, v4}, Lcom/anthropic/claude/conversation/channel/f;->CV(Lj18/bj9;)Z

    move-result v0

    if-nez v0, :cond_b

    :cond_d
    check-cast v2, Lj18/bj9;

    if-eqz v2, :cond_10

    iget-object v0, v2, Lj18/bj9;->JX:Ljava/lang/String;

    new-instance v3, Lk32/d5;

    invoke-direct {v3, v0}, Lk32/d5;-><init>(Ljava/lang/String;)V

    iget-object v0, v2, Lj18/bj9;->K1:Lj18/b97;

    instance-of v0, v0, Lj18/b94;

    if-nez v0, :cond_e

    const/4 v3, 0x0

    :cond_e
    const/4 v0, 0x0

    if-eqz v3, :cond_f

    iget-object v0, v3, Lk32/d5;->B:Ljava/lang/String;

    :cond_f
    new-instance v1, Lb09/b;

    invoke-direct {v1, v0, v6}, Lb09/b;-><init>(Ljava/lang/String;B)V

    return-object v1

    :cond_10
    const/4 v0, 0x0

    return-object v0
.end method

.method public final B3(Lf84/d0;Lf41/d2;)Ljava/lang/Object;
    .locals 9

    iget-object v4, p2, Lf41/d2;->CG:Ljava/lang/Object;

    invoke-static {v4}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-byte v0, p2, Lf41/d2;->CH:B

    sget-object v7, Lp51/b2;->B:Lp51/b2;

    sget-object v6, Lp59/b;->CF:Lp59/b;

    const/4 v1, 0x1

    if-eqz v0, :cond_1

    iget-object v5, p2, Lf41/d2;->CK:Ljava/lang/Object;

    check-cast v5, Lf36/b83;

    if-eq v0, v1, :cond_0

    return-object v7

    :cond_0
    iget-object v3, p2, Lf41/d2;->CJ:Ljava/lang/Object;

    check-cast v3, Lf84/x;

    goto :goto_0

    :cond_1
    iget-object v3, p1, Lf84/cr;->CF:Lf84/x;

    new-instance v5, Lf36/b83;

    const/16 v0, 0x16

    invoke-direct {v5, p0, v3, v0}, Lf36/b83;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    new-instance v4, Lf36/xz;

    const/16 v0, 0x15

    invoke-direct {v4, v5, v0}, Lf36/xz;-><init>(Ljava/lang/Object;B)V

    new-instance v8, Lf84/ch;

    invoke-direct {v8, p0, v3, p1, v1}, Lf84/ch;-><init>(Lcom/anthropic/claude/conversation/channel/f;Lf84/x;Lf84/d0;B)V

    iput-object v3, p2, Lf41/d2;->CJ:Ljava/lang/Object;

    iput-object v5, p2, Lf41/d2;->CK:Ljava/lang/Object;

    iput-byte v1, p2, Lf41/d2;->CH:B

    new-instance v0, Lf41/d2;

    const/16 v1, 0x14

    invoke-direct {v0, p0, p2, v1}, Lf41/d2;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {p0, v4, v8, v0}, Lcom/anthropic/claude/conversation/channel/f;->D3(Lp69/j;Lp69/g;Lf41/d2;)Ljava/lang/Object;

    move-result-object v4

    if-eq v4, v6, :cond_2

    :goto_0
    check-cast v4, Ld27/g;

    const/4 v1, 0x0

    if-eqz v4, :cond_5

    instance-of v0, v4, Ld27/d;

    if-eqz v0, :cond_3

    new-instance v0, Lf84/cc;

    invoke-direct {v0, v5, v4, v1}, Lf84/cc;-><init>(Lp69/j;Ld27/g;B)V

    iput-object v1, p2, Lf41/d2;->CJ:Ljava/lang/Object;

    iput-object v1, p2, Lf41/d2;->CK:Ljava/lang/Object;

    const/4 v1, 0x2

    iput-byte v1, p2, Lf41/d2;->CH:B

    iget-object p0, p0, Lcom/anthropic/claude/conversation/channel/f;->KF:Lg04/b2;

    invoke-virtual {p0, v0, p2}, Lg04/b2;->G(Lp69/g;Lp58/f;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v6, :cond_4

    :cond_2
    return-object v6

    :cond_3
    invoke-static {v3}, Lf04/ds;->CD(Lf84/x;)Z

    move-result v0

    if-nez v0, :cond_4

    iget-object p0, p0, Lcom/anthropic/claude/conversation/channel/f;->JZ:Lf80/m;

    iget-object v0, p0, Lf80/m;->CJ:Ljava/lang/Object;

    check-cast v0, Ll88/cr;

    iget-object v4, v0, Ll88/cr;->CG:Ljava/lang/Object;

    check-cast v4, Lf11/w;

    new-instance v0, Lf84/m;

    iget-object v1, v3, Lf84/x;->B:Lf84/z;

    iget-object v1, v1, Lf84/z;->B:Ljava/lang/String;

    iget-object v2, v3, Lf84/x;->J:Ljava/lang/String;

    invoke-direct {v0, v1, v2}, Lf84/m;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v4, v0}, Lf11/w;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_4
    return-object v7

    :cond_5
    invoke-static {}, Lo80/k;->X()V

    return-object v1
.end method

.method public final B6(Ljava/lang/String;Lc89/cd;)V
    .locals 2

    new-instance v0, Lf62/c9;

    const/4 v1, 0x1

    invoke-direct {v0, p1, p2, v1}, Lf62/c9;-><init>(Ljava/lang/String;Lc89/cd;B)V

    iget-object p0, p0, Lcom/anthropic/claude/conversation/channel/f;->KF:Lg04/b2;

    invoke-virtual {p0, v0}, Lg04/b2;->C(Lp69/g;)Lp90/cx;

    return-void
.end method

.method public final BB(Lk26/s;)V
    .locals 2

    new-instance v0, Lf75/f;

    const/16 v1, 0xb

    invoke-direct {v0, p1, p0, v1}, Lf75/f;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    iget-object p0, p0, Lcom/anthropic/claude/conversation/channel/f;->KF:Lg04/b2;

    invoke-virtual {p0, v0}, Lg04/b2;->C(Lp69/g;)Lp90/cx;

    return-void
.end method

.method public final BD(Lp69/g;Lf84/ck;)Ljava/lang/Object;
    .locals 4

    iget-object v3, p2, Lf84/ck;->CG:Ljava/lang/Object;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p2, Lf84/ck;->CJ:Z

    if-nez v0, :cond_0

    new-instance v0, Ld37/dj;

    const/4 v1, 0x7

    invoke-direct {v0, p1, v1}, Ld37/dj;-><init>(Lp69/g;B)V

    const/4 v1, 0x1

    iput-boolean v1, p2, Lf84/ck;->CJ:Z

    iget-object p0, p0, Lcom/anthropic/claude/conversation/channel/f;->CL:Lf84/c5;

    invoke-interface {p0, v0, p2}, Lf84/c5;->S(Lp69/g;Lp58/f;)Ljava/lang/Object;

    move-result-object v3

    sget-object v0, Lp59/b;->CF:Lp59/b;

    if-ne v3, v0, :cond_0

    return-object v0

    :cond_0
    check-cast v3, Ld27/g;

    if-eqz v3, :cond_3

    instance-of v0, v3, Ld27/d;

    if-eqz v0, :cond_1

    return-object v3

    :cond_1
    check-cast v3, Ld27/f;

    iget-object v0, v3, Ld27/f;->CG:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    new-instance v1, Ld27/f;

    iget v0, v3, Ld27/f;->CF:I

    sget-object v2, Lp51/b2;->B:Lp51/b2;

    invoke-direct {v1, v0, v2}, Ld27/f;-><init>(ILjava/lang/Object;)V

    :cond_2
    return-object v1

    :cond_3
    invoke-static {}, Lo80/k;->X()V

    const/4 v0, 0x0

    return-object v0
.end method

.method public final BF()Lg04/h;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/conversation/channel/f;->KF:Lg04/b2;

    iget-object v0, v0, Lg04/b2;->N:Lg04/h;

    return-object v0
.end method

.method public final BG(Lf60/hf;)V
    .locals 4

    instance-of v0, p1, Lf60/hc;

    const/4 v3, 0x0

    if-eqz v0, :cond_0

    move-object v3, p1

    check-cast v3, Lf60/hc;

    :cond_0
    if-eqz v3, :cond_1

    iget-object v0, v3, Lf60/hc;->JX:Lf60/jl;

    iget-object v0, v0, Lf60/jl;->B:Lf60/jr;

    instance-of v0, v0, Lf60/jp;

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/anthropic/claude/conversation/channel/f;->K2:Lb05/b6;

    invoke-static {v0}, Lf08/b;->BK(Lb05/b6;)Z

    move-result v0

    if-nez v0, :cond_2

    iget-object v0, v3, Lf60/hc;->K3:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, v3, Lf60/hc;->K4:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_2

    :cond_1
    const/4 v3, 0x0

    :cond_2
    if-nez v3, :cond_3

    invoke-interface {p1}, Lf60/hf;->FJ()Ljava/lang/String;

    move-result-object p1

    new-instance v0, Ljava/lang/UnsupportedOperationException;

    invoke-direct {v0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    new-instance v1, Lf60/dk;

    new-instance v2, Ld27/c;

    invoke-direct {v2, v0}, Ld27/c;-><init>(Ljava/lang/Throwable;)V

    invoke-direct {v1, v2}, Lf60/dk;-><init>(Ld27/d;)V

    iget-object p0, p0, Lcom/anthropic/claude/conversation/channel/f;->K0:Lp93/cl;

    invoke-virtual {p0, v1}, Lp93/cl;->C(Ljava/lang/Object;)Z

    new-instance v0, Lf60/f1;

    invoke-direct {v0, p1}, Lf60/f1;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, v0}, Lp93/cl;->C(Ljava/lang/Object;)Z

    return-void

    :cond_3
    new-instance v0, Lf75/f;

    const/16 v1, 0xa

    invoke-direct {v0, p0, v3, v1}, Lf75/f;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    iget-object p0, p0, Lcom/anthropic/claude/conversation/channel/f;->KF:Lg04/b2;

    invoke-virtual {p0, v0}, Lg04/b2;->C(Lp69/g;)Lp90/cx;

    return-void
.end method

.method public final BM(Lf88/hr;Lf88/j8;)V
    .locals 2

    new-instance v0, Lf61/h;

    const/16 v1, 0x1a

    invoke-direct {v0, p1, p2, p0, v1}, Lf61/h;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    iget-object p0, p0, Lcom/anthropic/claude/conversation/channel/f;->KF:Lg04/b2;

    invoke-virtual {p0, v0}, Lg04/b2;->C(Lp69/g;)Lp90/cx;

    return-void
.end method

.method public final BQ(Ljava/lang/String;Lf41/d2;)Ljava/lang/Object;
    .locals 7

    iget-object v3, p2, Lf41/d2;->CG:Ljava/lang/Object;

    iget-byte v5, p2, Lf41/d2;->CH:B

    sget-object v4, Lp59/b;->CF:Lp59/b;

    const/4 v0, 0x1

    const/4 v1, 0x2

    const/4 v6, 0x0

    if-eqz v5, :cond_2

    iget-object v2, p2, Lf41/d2;->CJ:Ljava/lang/Object;

    check-cast v2, Lq00/b;

    if-eq v5, v0, :cond_1

    iget-object p1, p2, Lf41/d2;->CK:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    if-eq v5, v1, :cond_0

    :try_start_0
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    goto :goto_2

    :catchall_0
    move-exception v0

    goto :goto_3

    :cond_0
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :cond_1
    iget-object p1, p2, Lf41/d2;->CK:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    goto :goto_0

    :cond_2
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iput-object p1, p2, Lf41/d2;->CK:Ljava/lang/Object;

    iget-object v2, p0, Lcom/anthropic/claude/conversation/channel/f;->K7:Lq00/d;

    iput-object v2, p2, Lf41/d2;->CJ:Ljava/lang/Object;

    iput-byte v0, p2, Lf41/d2;->CH:B

    invoke-virtual {v2, v6, p2}, Lq00/d;->B(Ljava/lang/Object;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    if-eq v0, v4, :cond_3

    :goto_0
    :try_start_1
    iget-object v5, p0, Lcom/anthropic/claude/conversation/channel/f;->KF:Lg04/b2;

    new-instance v3, Lf84/cb;

    invoke-direct {v3, p0, p1, v6}, Lf84/cb;-><init>(Lcom/anthropic/claude/conversation/channel/f;Ljava/lang/String;B)V

    iput-object p1, p2, Lf41/d2;->CK:Ljava/lang/Object;

    iput-object v2, p2, Lf41/d2;->CJ:Ljava/lang/Object;

    iput-byte v1, p2, Lf41/d2;->CH:B

    invoke-virtual {v5, v3, p2}, Lg04/b2;->J(Lp69/g;Lp58/f;)Ljava/lang/Object;

    move-result-object v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-eq v3, v4, :cond_3

    :goto_1
    :try_start_2
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v3, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    new-instance v3, Lf36/b83;

    const/16 v0, 0x15

    invoke-direct {v3, p0, p1, v0}, Lf36/b83;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    new-instance v5, Ld39/l;

    const/16 v0, 0xd

    invoke-direct {v5, p0, p1, v0}, Ld39/l;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    iput-object v6, p2, Lf41/d2;->CK:Ljava/lang/Object;

    iput-object v2, p2, Lf41/d2;->CJ:Ljava/lang/Object;

    const/4 v0, 0x3

    iput-byte v0, p2, Lf41/d2;->CH:B

    new-instance v0, Lf41/d2;

    const/16 v1, 0x14

    invoke-direct {v0, p0, p2, v1}, Lf41/d2;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {p0, v3, v5, v0}, Lcom/anthropic/claude/conversation/channel/f;->D3(Lp69/j;Lp69/g;Lf41/d2;)Ljava/lang/Object;

    move-result-object p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    if-ne p0, v4, :cond_4

    :cond_3
    return-object v4

    :cond_4
    :goto_2
    :try_start_3
    sget-object v0, Lp51/b2;->B:Lp51/b2;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    invoke-interface {v2, v6}, Lq00/b;->S(Ljava/lang/Object;)V

    return-object v0

    :catchall_1
    move-exception v0

    :goto_3
    invoke-interface {v2, v6}, Lq00/b;->S(Ljava/lang/Object;)V

    throw v0
.end method

.method public final BT(Z)V
    .locals 2

    new-instance v0, Lf36/p4;

    const/4 v1, 0x6

    invoke-direct {v0, p1, p0, v1}, Lf36/p4;-><init>(ZLjava/lang/Object;B)V

    iget-object p0, p0, Lcom/anthropic/claude/conversation/channel/f;->KF:Lg04/b2;

    invoke-virtual {p0, v0}, Lg04/b2;->C(Lp69/g;)Lp90/cx;

    return-void
.end method

.method public final BV(Ljava/lang/Integer;Ljava/lang/String;)V
    .locals 2

    new-instance v0, Lf76/bq;

    const/16 v1, 0x15

    invoke-direct {v0, v1}, Lf76/bq;-><init>(B)V

    iget-object p0, p0, Lcom/anthropic/claude/conversation/channel/f;->KF:Lg04/b2;

    invoke-virtual {p0, v0}, Lg04/b2;->C(Lp69/g;)Lp90/cx;

    return-void
.end method

.method public final C()Lf60/b4;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/conversation/channel/f;->KD:Lf60/b4;

    return-object v0
.end method

.method public final C0()Lf60/ct;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/conversation/channel/f;->KC:Lf84/cn;

    return-object v0
.end method

.method public final CD(Lf84/dl;)V
    .locals 15

    move-object/from16 v11, p1

    invoke-virtual/range {p1 .. p1}, Lf84/dl;->FR()Lp83/l;

    move-result-object v13

    new-instance v12, Lf14/c3;

    const/4 v0, 0x1

    invoke-direct {v12, v11, v0}, Lf14/c3;-><init>(Lf84/dl;B)V

    new-instance v5, Ljava/util/LinkedHashMap;

    invoke-direct {v5}, Ljava/util/LinkedHashMap;-><init>()V

    invoke-interface {v13}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_0
    invoke-interface/range {p1 .. p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_f

    invoke-interface/range {p1 .. p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lj18/bj9;

    invoke-virtual {v3}, Lj18/bj9;->B57()Z

    move-result v0

    iget-object v14, v3, Lj18/bj9;->JZ:Ljava/lang/String;

    iget-object v6, v3, Lj18/bj9;->KZ:Ljava/util/List;

    if-eqz v0, :cond_0

    invoke-interface {v6}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    new-instance v2, Lj18/dq0;

    iget-object v0, p0, Lcom/anthropic/claude/conversation/channel/f;->CH:Ljava/lang/String;

    invoke-direct {v2, v0, v14}, Lj18/dq0;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :cond_1
    :goto_0
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    move-object v0, v7

    check-cast v0, Lj18/dr4;

    invoke-interface {v0}, Lj18/dr4;->S4()Lj18/bx;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v1, Lj18/bx;->CH:Lj18/bx;

    if-eq v0, v1, :cond_1

    sget-object v1, Lj18/bx;->CJ:Lj18/bx;

    if-eq v0, v1, :cond_1

    invoke-virtual {v4, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_2
    invoke-static {v4}, Lp83/b;->D(Ljava/lang/Iterable;)Lp83/f;

    move-result-object v0

    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_3
    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, Lj18/dr1;

    if-eqz v1, :cond_3

    invoke-virtual {v7, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_4
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    move-result v1

    const/4 v8, 0x0

    :cond_5
    :goto_2
    if-ge v8, v1, :cond_0

    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v10

    add-int/lit8 v8, v8, 0x1

    check-cast v10, Lj18/dr1;

    iget-object v0, v3, Lj18/bj9;->K1:Lj18/b97;

    instance-of v0, v0, Lj18/b94;

    const/4 v4, 0x0

    if-eqz v0, :cond_6

    iget-object v0, v3, Lj18/bj9;->K2:Lj18/bc8;

    instance-of v0, v0, Lj18/bc7;

    if-nez v0, :cond_6

    move-object v4, v3

    :cond_6
    const/4 v9, 0x0

    if-eqz v4, :cond_7

    iget-object v9, v4, Lj18/bj9;->JX:Ljava/lang/String;

    :cond_7
    iget-object v0, v10, Lj18/dr1;->G:Ljava/lang/String;

    if-eqz v0, :cond_c

    new-instance v6, Lk32/d5;

    invoke-direct {v6, v0}, Lk32/d5;-><init>(Ljava/lang/String;)V

    iget-object v0, v6, Lk32/d5;->B:Ljava/lang/String;

    iget-object v4, v3, Lj18/bj9;->JX:Ljava/lang/String;

    invoke-static {v0, v4}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_8

    const/4 v6, 0x0

    :cond_8
    const/4 v4, 0x0

    if-eqz v6, :cond_9

    iget-object v4, v6, Lk32/d5;->B:Ljava/lang/String;

    :cond_9
    if-eqz v4, :cond_c

    invoke-static {v13, v4}, Ld98/fq;->H(Lp83/l;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lj18/bj9;

    if-eqz v6, :cond_a

    iget-object v0, v6, Lj18/bj9;->K1:Lj18/b97;

    instance-of v0, v0, Lj18/b94;

    if-eqz v0, :cond_a

    iget-object v0, v6, Lj18/bj9;->JZ:Ljava/lang/String;

    invoke-static {v0, v14}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_a

    invoke-static {v6}, Lf84/dq;->D(Lj18/bj9;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_d

    :cond_a
    const/4 v4, 0x0

    if-eqz v9, :cond_d

    new-instance v6, Lk32/d5;

    invoke-direct {v6, v9}, Lk32/d5;-><init>(Ljava/lang/String;)V

    invoke-virtual {v12, v6}, Lf14/c3;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_b

    const/4 v6, 0x0

    :cond_b
    if-eqz v6, :cond_d

    iget-object v4, v6, Lk32/d5;->B:Ljava/lang/String;

    goto :goto_3

    :cond_c
    move-object v4, v9

    :cond_d
    :goto_3
    if-eqz v4, :cond_5

    new-instance v0, Lk32/d5;

    invoke-direct {v0, v4}, Lk32/d5;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    if-nez v4, :cond_e

    invoke-static {v5, v0}, Ld98/fq;->P(Ljava/util/LinkedHashMap;Lk32/d5;)Ljava/util/ArrayList;

    move-result-object v4

    :cond_e
    check-cast v4, Ljava/util/Collection;

    new-instance v0, Lf85/d;

    invoke-direct {v0, v2, v10}, Lf85/d;-><init>(Lj18/dq0;Lj18/dr1;)V

    invoke-interface {v4, v0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto/16 :goto_2

    :cond_f
    invoke-virtual {v5}, Ljava/util/AbstractMap;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_10

    sget-object v0, Lp87/d;->CL:Lp87/d;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    goto :goto_5

    :cond_10
    new-instance p0, Ljava/util/LinkedHashMap;

    invoke-interface {v5}, Ljava/util/Map;->size()I

    move-result v0

    invoke-static {v0}, Lp52/bl;->B7(I)I

    move-result v0

    invoke-direct {p0, v0}, Ljava/util/LinkedHashMap;-><init>(I)V

    invoke-virtual {v5}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_4
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_11

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map$Entry;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v1

    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    invoke-static {v0}, Lp83/b;->D(Ljava/lang/Iterable;)Lp83/f;

    move-result-object v0

    invoke-interface {p0, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_4

    :cond_11
    invoke-static {p0}, Lp83/b;->K(Ljava/util/Map;)Lp83/l;

    move-result-object v0

    :goto_5
    iget-object v1, v11, Lf84/dl;->W:Lh9/cj;

    invoke-virtual {v1, v0}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    return-void
.end method

.method public final CH(Ljava/lang/String;)V
    .locals 2

    new-instance v0, Lf53/d4;

    const/16 v1, 0x8

    invoke-direct {v0, p1, v1}, Lf53/d4;-><init>(Ljava/lang/String;B)V

    iget-object p0, p0, Lcom/anthropic/claude/conversation/channel/f;->KF:Lg04/b2;

    invoke-virtual {p0, v0}, Lg04/b2;->C(Lp69/g;)Lp90/cx;

    return-void
.end method

.method public final CN()Lf84/dl;
    .locals 1

    iget-object p0, p0, Lcom/anthropic/claude/conversation/channel/f;->KF:Lg04/b2;

    iget-object v0, p0, Lg04/b2;->N:Lg04/h;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    check-cast v0, Lf84/dl;

    return-object v0
.end method

.method public final CQ(Lg04/bf;)V
    .locals 6

    invoke-virtual {p1}, Lg04/bf;->B()V

    iget-object v3, p1, Lg04/bf;->C:Lf60/db;

    check-cast v3, Lf84/dl;

    iget-object v0, v3, Lf84/dl;->BD:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lf84/t;

    if-nez v4, :cond_0

    return-void

    :cond_0
    iget-wide v0, v4, Lf84/t;->D:J

    iget-object v2, v3, Lf84/dl;->BD:Lh9/cj;

    const/4 v5, 0x0

    invoke-virtual {v2, v5}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    sget-object v2, Lf88/kp;->CH:Lf88/kp;

    invoke-static {v3, v2, v0, v1}, Lg04/b8;->BH(Lg04/h;Lf88/ks;J)V

    invoke-static {v3, v0, v1}, Lg04/b8;->BQ(Lg04/h;J)V

    iget-object v0, v4, Lf84/t;->C:Ljava/lang/String;

    invoke-static {v3, v0}, Lcom/anthropic/claude/conversation/channel/f;->D2(Lf84/dl;Ljava/lang/String;)Lf88/kt;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-static {p0, v3, v0}, Lcom/anthropic/claude/conversation/channel/f;->DS(Lcom/anthropic/claude/conversation/channel/f;Lf84/dl;Lf88/kt;)V

    :cond_1
    invoke-static {p1}, Lcom/anthropic/claude/conversation/channel/f;->DH(Lg04/bf;)V

    return-void
.end method

.method public final CT(Lf84/x;Lf84/ck;)Ljava/lang/Object;
    .locals 3

    iget-object v2, p2, Lf84/ck;->CG:Ljava/lang/Object;

    invoke-static {v2}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p2, Lf84/ck;->CJ:Z

    if-nez v0, :cond_0

    new-instance v0, Lf84/cd;

    const/4 v1, 0x1

    invoke-direct {v0, p0, p1, v1}, Lf84/cd;-><init>(Lcom/anthropic/claude/conversation/channel/f;Lf84/x;B)V

    iput-boolean v1, p2, Lf84/ck;->CJ:Z

    iget-object p0, p0, Lcom/anthropic/claude/conversation/channel/f;->KF:Lg04/b2;

    invoke-virtual {p0, v0, p2}, Lg04/b2;->J(Lp69/g;Lp58/f;)Ljava/lang/Object;

    move-result-object v2

    sget-object v0, Lp59/b;->CF:Lp59/b;

    if-ne v2, v0, :cond_0

    return-object v0

    :cond_0
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v2, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method

.method public final CV(Lj18/bj9;)Z
    .locals 6

    iget-object p0, p0, Lcom/anthropic/claude/conversation/channel/f;->K8:Ll88/cr;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v3, p1, Lj18/bj9;->K2:Lj18/bc8;

    instance-of v0, v3, Lj18/b99;

    const/4 v5, 0x0

    if-eqz v0, :cond_3

    move-object v0, v3

    check-cast v0, Lj18/b99;

    iget-object v4, v0, Lj18/b99;->B:Lj18/b92;

    instance-of v0, v4, Lj18/b76;

    if-eqz v0, :cond_0

    check-cast v4, Lj18/b76;

    goto :goto_0

    :cond_0
    const/4 v4, 0x0

    :goto_0
    if-eqz v4, :cond_1

    invoke-virtual {v4}, Lj18/b76;->B39()Z

    move-result v0

    if-eqz v0, :cond_2

    iget-boolean v0, v4, Lj18/b76;->L:Z

    if-nez v0, :cond_2

    :cond_1
    const/4 v0, 0x0

    goto :goto_1

    :cond_2
    const/4 v0, 0x1

    goto :goto_1

    :cond_3
    instance-of v0, v3, Lj18/bc6;

    if-eqz v0, :cond_5

    move-object v4, v3

    check-cast v4, Lj18/bc6;

    iget-object v0, p0, Ll88/cr;->CJ:Ljava/lang/Object;

    check-cast v0, Lf14/x;

    sget-object v1, Lf14/x;->CF:Lf14/x;

    const/4 v2, 0x1

    if-eq v0, v1, :cond_4

    const/4 v2, 0x0

    :cond_4
    invoke-static {p1, v4, v2}, Li93/b5;->BN(Lj18/bj9;Lj18/bc6;Z)Z

    move-result v0

    goto :goto_1

    :cond_5
    instance-of v0, v3, Lj18/bc7;

    if-nez v0, :cond_1

    instance-of v0, v3, Lj18/bc4;

    if-nez v0, :cond_1

    instance-of v0, v3, Lj18/bb1;

    if-nez v0, :cond_1

    instance-of v0, v3, Lj18/bb8;

    if-nez v0, :cond_1

    instance-of v0, v3, Lj18/bc5;

    if-nez v0, :cond_1

    instance-of v0, v3, Lj18/bc1;

    if-nez v0, :cond_1

    instance-of v0, v3, Lj18/bb6;

    if-nez v0, :cond_1

    instance-of v0, v3, Lj18/bb0;

    if-nez v0, :cond_1

    instance-of v0, v3, Lj18/bc0;

    if-nez v0, :cond_1

    instance-of v0, v3, Lj18/bb4;

    if-nez v0, :cond_1

    instance-of v0, v3, Lj18/bb2;

    if-nez v0, :cond_1

    sget-object v0, Lj18/bc3;->CH:Lj18/bc3;

    invoke-static {v3, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    instance-of v0, v3, Lj18/bb3;

    if-nez v0, :cond_1

    instance-of v0, v3, Lj18/bc2;

    if-nez v0, :cond_1

    invoke-static {}, Lo80/k;->X()V

    return v5

    :goto_1
    const/4 v1, 0x1

    if-nez v0, :cond_7

    const-string v0, "safety_banner"

    invoke-static {p1, v0}, Lf84/q;->B(Lj18/bj9;Ljava/lang/String;)Lq14/b4;

    move-result-object v0

    if-eqz v0, :cond_6

    return v1

    :cond_6
    invoke-static {p1}, Lj18/d48;->B(Lj18/bj9;)Z

    move-result v0

    if-nez v0, :cond_7

    instance-of v0, v3, Lj18/bb0;

    if-nez v0, :cond_7

    return v5

    :cond_7
    return v1
.end method

.method public final CW(Lf84/dj;Lp69/g;Lf66/b;)Ljava/lang/Object;
    .locals 6

    iget-object v4, p3, Lf66/b;->CG:Ljava/lang/Object;

    iget-byte v0, p3, Lf66/b;->CH:B

    iget-object p0, p0, Lcom/anthropic/claude/conversation/channel/f;->KF:Lg04/b2;

    sget-object v5, Lp59/b;->CF:Lp59/b;

    const/4 v1, 0x1

    if-eqz v0, :cond_1

    if-ne v0, v1, :cond_0

    iget-object v2, p3, Lf66/b;->CK:Ljava/lang/Object;

    check-cast v2, Lf78/b7;

    iget-object p1, p3, Lf66/b;->CJ:Ljava/lang/Object;

    check-cast p1, Lf84/dj;

    :try_start_0
    invoke-static {v4}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v3

    goto :goto_1

    :cond_0
    iget-object v3, p3, Lf66/b;->CL:Ljava/lang/Object;

    check-cast v3, Ljava/lang/Throwable;

    :try_start_1
    invoke-static {v4}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_3

    :catchall_1
    move-exception v0

    goto :goto_2

    :cond_1
    invoke-static {v4}, Lp51/j;->F(Ljava/lang/Object;)V

    new-instance v2, Lf78/b7;

    const/4 v0, 0x5

    invoke-direct {v2, p1, v0}, Lf78/b7;-><init>(Ljava/lang/Object;B)V

    :try_start_2
    new-instance v3, Lf75/f;

    const/16 v0, 0xd

    invoke-direct {v3, v2, p2, v0}, Lf75/f;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    iput-object p1, p3, Lf66/b;->CJ:Ljava/lang/Object;

    iput-object v2, p3, Lf66/b;->CK:Ljava/lang/Object;

    iput-byte v1, p3, Lf66/b;->CH:B

    invoke-virtual {p0, v3, p3}, Lg04/b2;->G(Lp69/g;Lp58/f;)Ljava/lang/Object;

    move-result-object v4

    if-eq v4, v5, :cond_2

    :goto_0
    check-cast v4, Lg04/bd;
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0

    :catchall_2
    move-exception v3

    :goto_1
    :try_start_3
    new-instance v4, Lf75/f;

    const/16 v0, 0xe

    invoke-direct {v4, p1, v2, v0}, Lf75/f;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    const/4 v0, 0x0

    iput-object v0, p3, Lf66/b;->CJ:Ljava/lang/Object;

    iput-object v0, p3, Lf66/b;->CK:Ljava/lang/Object;

    iput-object v3, p3, Lf66/b;->CL:Ljava/lang/Object;

    const/4 v0, 0x2

    iput-byte v0, p3, Lf66/b;->CH:B

    invoke-virtual {p0, v4, p3}, Lg04/b2;->G(Lp69/g;Lp58/f;)Ljava/lang/Object;

    move-result-object p3
    :try_end_3
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    if-ne p3, v5, :cond_3

    :cond_2
    return-object v5

    :catchall_3
    move-exception v0

    :goto_2
    if-eq v0, v3, :cond_3

    invoke-static {v3, v0}, Ll58/b;->C(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    :cond_3
    :goto_3
    throw v3

    :catch_0
    move-exception v0

    throw v0

    :catch_1
    move-exception v0

    throw v0
.end method

.method public final CZ(Lf84/d5;Ld38/d9;)Ljava/lang/Object;
    .locals 9

    iget-object v5, p2, Ld38/d9;->CG:Ljava/lang/Object;

    iget-boolean v0, p2, Ld38/d9;->CH:Z

    iget-object v6, p0, Lcom/anthropic/claude/conversation/channel/f;->KF:Lg04/b2;

    const/16 v2, 0x17

    if-eqz v0, :cond_0

    iget-object v7, p2, Ld38/d9;->CM:Ljava/lang/Object;

    check-cast v7, Lp70/b7;

    iget-object v4, p2, Ld38/d9;->CL:Ljava/lang/Object;

    check-cast v4, Lp70/b2;

    iget-object v3, p2, Ld38/d9;->CK:Ljava/lang/Object;

    check-cast v3, Lp70/b7;

    iget-object p1, p2, Ld38/d9;->CJ:Ljava/lang/Object;

    check-cast p1, Lf84/d5;

    :try_start_0
    invoke-static {v5}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_2

    :cond_0
    invoke-static {v5}, Ld98/fq;->T(Ljava/lang/Object;)Lp70/b7;

    move-result-object v3

    new-instance v4, Lp70/b2;

    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    :try_start_1
    sget-wide v7, Lcom/anthropic/claude/conversation/channel/f;->L0:J

    new-instance v5, Lf52/b0;

    const/16 v0, 0x13

    invoke-direct {v5, p0, p1, v0}, Lf52/b0;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    iput-object p1, p2, Ld38/d9;->CJ:Ljava/lang/Object;

    iput-object v3, p2, Ld38/d9;->CK:Ljava/lang/Object;

    iput-object v4, p2, Ld38/d9;->CL:Ljava/lang/Object;

    iput-object v3, p2, Ld38/d9;->CM:Ljava/lang/Object;

    const/4 v0, 0x1

    iput-boolean v0, p2, Ld38/d9;->CH:Z

    invoke-static {v7, v8, v5, p2}, Lp90/b9;->C2(JLp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v5
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    sget-object v0, Lp59/b;->CF:Lp59/b;

    move-object v7, v3

    if-ne v5, v0, :cond_1

    return-object v0

    :cond_1
    :goto_0
    :try_start_2
    iput-object v5, v7, Lp70/b7;->CF:Ljava/lang/Object;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    new-instance v0, Lf61/h;

    invoke-direct {v0, v4, p1, v3, v2}, Lf61/h;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {v6, v0}, Lg04/b2;->C(Lp69/g;)Lp90/cx;

    iget-object v0, v3, Lp70/b7;->CF:Ljava/lang/Object;

    instance-of v1, v0, Lf84/bc_;

    if-eqz v1, :cond_2

    check-cast v0, Lf84/bc_;

    goto :goto_1

    :cond_2
    const/4 v0, 0x0

    :goto_1
    new-instance v1, Lf61/h;

    const/16 v2, 0x18

    invoke-direct {v1, v0, p0, v4, v2}, Lf61/h;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {v6, v1}, Lg04/b2;->C(Lp69/g;)Lp90/cx;

    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0

    :catchall_1
    move-exception v0

    :goto_2
    new-instance v1, Lf61/h;

    invoke-direct {v1, v4, p1, v3, v2}, Lf61/h;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-virtual {v6, v1}, Lg04/b2;->C(Lp69/g;)Lp90/cx;

    throw v0
.end method

.method public final D1(Lf84/ck;)Ljava/lang/Object;
    .locals 3

    iget-object v2, p1, Lf84/ck;->CG:Ljava/lang/Object;

    invoke-static {v2}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p1, Lf84/ck;->CJ:Z

    if-nez v0, :cond_0

    const/4 v0, 0x1

    iput-boolean v0, p1, Lf84/ck;->CJ:Z

    iget-object v0, p0, Lcom/anthropic/claude/conversation/channel/f;->CL:Lf84/c5;

    iget-object v1, p0, Lcom/anthropic/claude/conversation/channel/f;->CH:Ljava/lang/String;

    invoke-interface {v0, v1, p1}, Lf84/c5;->M(Ljava/lang/String;Lp58/f;)Ljava/lang/Object;

    move-result-object v2

    sget-object v0, Lp59/b;->CF:Lp59/b;

    if-ne v2, v0, :cond_0

    return-object v0

    :cond_0
    instance-of v0, v2, Ld27/f;

    if-nez v0, :cond_1

    new-instance v0, Lf76/bq;

    const/16 v1, 0x1b

    invoke-direct {v0, v1}, Lf76/bq;-><init>(B)V

    iget-object p0, p0, Lcom/anthropic/claude/conversation/channel/f;->KF:Lg04/b2;

    invoke-virtual {p0, v0}, Lg04/b2;->C(Lp69/g;)Lp90/cx;

    :cond_1
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method

.method public final D3(Lp69/j;Lp69/g;Lf41/d2;)Ljava/lang/Object;
    .locals 5

    iget-object v3, p3, Lf41/d2;->CG:Ljava/lang/Object;

    iget-byte v0, p3, Lf41/d2;->CH:B

    sget-object v4, Lp59/b;->CF:Lp59/b;

    const/4 v1, 0x1

    if-eqz v0, :cond_1

    if-ne v0, v1, :cond_0

    iget-object p1, p3, Lf41/d2;->CJ:Ljava/lang/Object;

    check-cast p1, Lp69/j;

    check-cast p1, Lp69/j;

    :try_start_0
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-object v3

    :catchall_0
    move-exception v2

    goto :goto_0

    :cond_0
    iget-object v2, p3, Lf41/d2;->CK:Ljava/lang/Object;

    check-cast v2, Ljava/lang/Throwable;

    iget-object v0, p3, Lf41/d2;->CJ:Ljava/lang/Object;

    check-cast v0, Lp69/j;

    check-cast v0, Lp69/j;

    :try_start_1
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_2

    :catchall_1
    move-exception v0

    goto :goto_1

    :cond_1
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    move-object v0, p1

    :try_start_2
    check-cast v0, Lp69/j;

    iput-object v0, p3, Lf41/d2;->CJ:Ljava/lang/Object;

    iput-byte v1, p3, Lf41/d2;->CH:B

    invoke-interface {p2, p3}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    if-eq p2, v4, :cond_2

    return-object p2

    :catch_0
    move-exception v0

    goto :goto_3

    :goto_0
    :try_start_3
    iget-object p0, p0, Lcom/anthropic/claude/conversation/channel/f;->KF:Lg04/b2;

    new-instance v3, Lf75/f;

    const/16 v0, 0xc

    invoke-direct {v3, p1, v2, v0}, Lf75/f;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    const/4 v0, 0x0

    iput-object v0, p3, Lf41/d2;->CJ:Ljava/lang/Object;

    iput-object v2, p3, Lf41/d2;->CK:Ljava/lang/Object;

    const/4 v0, 0x2

    iput-byte v0, p3, Lf41/d2;->CH:B

    invoke-virtual {p0, v3, p3}, Lg04/b2;->G(Lp69/g;Lp58/f;)Ljava/lang/Object;

    move-result-object p3
    :try_end_3
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    if-ne p3, v4, :cond_3

    :cond_2
    return-object v4

    :catchall_2
    move-exception v0

    :goto_1
    if-eq v0, v2, :cond_3

    invoke-static {v2, v0}, Ll58/b;->C(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    :cond_3
    :goto_2
    throw v2

    :catch_1
    move-exception v0

    throw v0

    :goto_3
    throw v0
.end method

.method public final D5(Lf84/cz;Lf41/d2;)Ljava/lang/Object;
    .locals 13

    .line 1
    iget-object v4, p2, Lf41/d2;->CG:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-static {v4}, Lp51/j;->F(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-byte v0, p2, Lf41/d2;->CH:B

    .line 7
    .line 8
    iget-object v6, p0, Lcom/anthropic/claude/conversation/channel/f;->KF:Lg04/b2;

    .line 9
    .line 10
    sget-object v5, Lp51/b2;->B:Lp51/b2;

    .line 11
    .line 12
    sget-object v3, Lp59/b;->CF:Lp59/b;

    .line 13
    .line 14
    const/4 v2, 0x1

    .line 15
    const/4 v9, 0x0

    .line 16
    const/4 v10, 0x3

    .line 17
    const/16 v12, 0x9

    .line 18
    .line 19
    packed-switch v0, :pswitch_data_0

    .line 20
    .line 21
    .line 22
    iget-object p1, p2, Lf41/d2;->CJ:Ljava/lang/Object;

    .line 23
    .line 24
    check-cast p1, Lf84/cz;

    .line 25
    .line 26
    goto/16 :goto_d

    .line 27
    .line 28
    :pswitch_0
    iget-object p1, p2, Lf41/d2;->CJ:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast p1, Lf84/cz;

    .line 31
    .line 32
    goto/16 :goto_b

    .line 33
    .line 34
    :pswitch_1
    iget-object v4, p2, Lf41/d2;->CK:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v4, Lp70/b7;

    .line 37
    .line 38
    iget-object p1, p2, Lf41/d2;->CJ:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast p1, Lf84/cz;

    .line 41
    .line 42
    goto/16 :goto_7

    .line 43
    .line 44
    :pswitch_2
    iget-object p1, p2, Lf41/d2;->CJ:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast p1, Lf84/cz;

    .line 47
    .line 48
    goto/16 :goto_6

    .line 49
    .line 50
    :pswitch_3
    iget-object p1, p2, Lf41/d2;->CJ:Ljava/lang/Object;

    .line 51
    .line 52
    check-cast p1, Lf84/cz;

    .line 53
    .line 54
    goto/16 :goto_5

    .line 55
    .line 56
    :pswitch_4
    return-object v5

    .line 57
    :pswitch_5
    iget-object p1, p2, Lf41/d2;->CJ:Ljava/lang/Object;

    .line 58
    .line 59
    check-cast p1, Lf84/cz;

    .line 60
    .line 61
    goto/16 :goto_2

    .line 62
    .line 63
    :pswitch_6
    iget-object p1, p2, Lf41/d2;->CJ:Ljava/lang/Object;

    .line 64
    .line 65
    check-cast p1, Lf84/cz;

    .line 66
    .line 67
    goto/16 :goto_1

    .line 68
    .line 69
    :pswitch_7
    return-object v5

    .line 70
    :pswitch_8
    iget-object p1, p2, Lf41/d2;->CJ:Ljava/lang/Object;

    .line 71
    .line 72
    check-cast p1, Lf84/cz;

    .line 73
    .line 74
    goto :goto_0

    .line 75
    :pswitch_9
    return-object v5

    .line 76
    :pswitch_a
    instance-of v0, p1, Lf84/d6;

    .line 77
    .line 78
    const/16 v4, 0x17

    .line 79
    .line 80
    if-eqz v0, :cond_0

    .line 81
    .line 82
    check-cast p1, Lf84/d6;

    .line 83
    .line 84
    iput-object v9, p2, Lf41/d2;->CJ:Ljava/lang/Object;

    .line 85
    .line 86
    iput-byte v2, p2, Lf41/d2;->CH:B

    .line 87
    .line 88
    new-instance v0, Lf34/m9;

    .line 89
    .line 90
    invoke-direct {v0, p0, p2, v4}, Lf34/m9;-><init>(Ljava/lang/Object;Lp58/f;B)V

    .line 91
    .line 92
    .line 93
    invoke-virtual {p0, p1, v0}, Lcom/anthropic/claude/conversation/channel/f;->D6(Lf84/d6;Lf34/m9;)Ljava/lang/Object;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    if-ne p0, v3, :cond_19

    .line 98
    .line 99
    goto/16 :goto_c

    .line 100
    .line 101
    :cond_0
    sget-object v0, Lf84/cv;->CK:Lf84/cv;

    .line 102
    .line 103
    invoke-static {p1, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 104
    .line 105
    .line 106
    move-result v0

    .line 107
    const/4 v11, 0x2

    .line 108
    if-eqz v0, :cond_1

    .line 109
    .line 110
    iput-object v9, p2, Lf41/d2;->CJ:Ljava/lang/Object;

    .line 111
    .line 112
    iput-byte v11, p2, Lf41/d2;->CH:B

    .line 113
    .line 114
    iget-object p0, p0, Lcom/anthropic/claude/conversation/channel/f;->CM:Ld98/d22;

    .line 115
    .line 116
    sget-object v0, Lcom/anthropic/claude/conversation/channel/f;->KQ:Lf60/b5;

    .line 117
    .line 118
    invoke-virtual {p0, v0, p2}, Ld98/d22;->F(Lf60/b5;Lp58/f;)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object p2

    .line 122
    if-ne p2, v3, :cond_19

    .line 123
    .line 124
    goto/16 :goto_c

    .line 125
    .line 126
    :cond_1
    instance-of v0, p1, Lf84/d7;

    .line 127
    .line 128
    if-eqz v0, :cond_2

    .line 129
    .line 130
    check-cast p1, Lf84/d7;

    .line 131
    .line 132
    iget-boolean v0, p1, Lf84/d7;->CF:Z

    .line 133
    .line 134
    iget-boolean v1, p1, Lf84/d7;->CG:Z

    .line 135
    .line 136
    iput-object v9, p2, Lf41/d2;->CJ:Ljava/lang/Object;

    .line 137
    .line 138
    iput-byte v10, p2, Lf41/d2;->CH:B

    .line 139
    .line 140
    new-instance v2, Ld70/t;

    .line 141
    .line 142
    invoke-direct {v2, p0, p2, v10}, Ld70/t;-><init>(Ljava/lang/Object;Lp58/f;B)V

    .line 143
    .line 144
    .line 145
    invoke-virtual {p0, v0, v1, v2}, Lcom/anthropic/claude/conversation/channel/f;->DC(ZZLd70/t;)Ljava/lang/Object;

    .line 146
    .line 147
    .line 148
    move-result-object p0

    .line 149
    if-ne p0, v3, :cond_19

    .line 150
    .line 151
    goto/16 :goto_c

    .line 152
    .line 153
    :cond_2
    instance-of v0, p1, Lf84/cw;

    .line 154
    .line 155
    sget-wide v7, Lcom/anthropic/claude/conversation/channel/f;->KR:J

    .line 156
    .line 157
    if-eqz v0, :cond_3

    .line 158
    .line 159
    iput-object p1, p2, Lf41/d2;->CJ:Ljava/lang/Object;

    .line 160
    .line 161
    const/4 v0, 0x4

    .line 162
    iput-byte v0, p2, Lf41/d2;->CH:B

    .line 163
    .line 164
    invoke-static {v7, v8, p2}, Lp90/b9;->W(JLp58/f;)Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object p2

    .line 168
    if-eq p2, v3, :cond_21

    .line 169
    .line 170
    :goto_0
    new-instance v0, Lf84/c8;

    .line 171
    .line 172
    invoke-direct {v0, p1, p0}, Lf84/c8;-><init>(Lf84/cz;Lcom/anthropic/claude/conversation/channel/f;)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {v6, v0}, Lg04/b2;->C(Lp69/g;)Lp90/cx;

    .line 176
    .line 177
    .line 178
    return-object v5

    .line 179
    :cond_3
    instance-of v0, p1, Lf84/d8;

    .line 180
    .line 181
    if-eqz v0, :cond_4

    .line 182
    .line 183
    check-cast p1, Lf84/d8;

    .line 184
    .line 185
    iget-object v0, p1, Lf84/d8;->CF:Ljava/lang/String;

    .line 186
    .line 187
    iget v1, p1, Lf84/d8;->CG:I

    .line 188
    .line 189
    iput-object v9, p2, Lf41/d2;->CJ:Ljava/lang/Object;

    .line 190
    .line 191
    const/4 v2, 0x5

    .line 192
    iput-byte v2, p2, Lf41/d2;->CH:B

    .line 193
    .line 194
    new-instance v2, Ld37/hd;

    .line 195
    .line 196
    invoke-direct {v2, p0, p2, v12}, Ld37/hd;-><init>(Ljava/lang/Object;Lp58/f;B)V

    .line 197
    .line 198
    .line 199
    invoke-virtual {p0, v0, v1, v2}, Lcom/anthropic/claude/conversation/channel/f;->DD(Ljava/lang/String;ILd37/hd;)Ljava/lang/Object;

    .line 200
    .line 201
    .line 202
    move-result-object p0

    .line 203
    if-ne p0, v3, :cond_19

    .line 204
    .line 205
    goto/16 :goto_c

    .line 206
    .line 207
    :cond_4
    sget-object v0, Lf84/cv;->CG:Lf84/cv;

    .line 208
    .line 209
    invoke-static {p1, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 210
    .line 211
    .line 212
    move-result v0

    .line 213
    if-eqz v0, :cond_5

    .line 214
    .line 215
    iput-object v9, p2, Lf41/d2;->CJ:Ljava/lang/Object;

    .line 216
    .line 217
    const/4 v0, 0x6

    .line 218
    iput-byte v0, p2, Lf41/d2;->CH:B

    .line 219
    .line 220
    new-instance v0, Lf84/ck;

    .line 221
    .line 222
    invoke-direct {v0, p0, p2, v11}, Lf84/ck;-><init>(Lcom/anthropic/claude/conversation/channel/f;Lp58/f;B)V

    .line 223
    .line 224
    .line 225
    invoke-virtual {p0, v0}, Lcom/anthropic/claude/conversation/channel/f;->D1(Lf84/ck;)Ljava/lang/Object;

    .line 226
    .line 227
    .line 228
    move-result-object p0

    .line 229
    if-ne p0, v3, :cond_19

    .line 230
    .line 231
    goto/16 :goto_c

    .line 232
    .line 233
    :cond_5
    instance-of v0, p1, Lf84/db;

    .line 234
    .line 235
    if-eqz v0, :cond_7

    .line 236
    .line 237
    check-cast p1, Lf84/db;

    .line 238
    .line 239
    iget-object v4, p1, Lf84/db;->CF:Ljava/lang/String;

    .line 240
    .line 241
    iget-object v0, p1, Lf84/db;->CG:Ljava/lang/Long;

    .line 242
    .line 243
    iput-object v9, p2, Lf41/d2;->CJ:Ljava/lang/Object;

    .line 244
    .line 245
    const/4 v1, 0x7

    .line 246
    iput-byte v1, p2, Lf41/d2;->CH:B

    .line 247
    .line 248
    new-instance v1, Lf44/p6;

    .line 249
    .line 250
    const/4 v2, 0x5

    .line 251
    invoke-direct {v1, v4, v2}, Lf44/p6;-><init>(Ljava/lang/String;B)V

    .line 252
    .line 253
    .line 254
    new-instance v2, Lf65/l;

    .line 255
    .line 256
    invoke-direct {v2, p0, v4, v0, v11}, Lf65/l;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 257
    .line 258
    .line 259
    new-instance v0, Lf41/d2;

    .line 260
    .line 261
    const/16 v4, 0x14

    .line 262
    .line 263
    invoke-direct {v0, p0, p2, v4}, Lf41/d2;-><init>(Ljava/lang/Object;Lp58/f;B)V

    .line 264
    .line 265
    .line 266
    invoke-virtual {p0, v1, v2, v0}, Lcom/anthropic/claude/conversation/channel/f;->D3(Lp69/j;Lp69/g;Lf41/d2;)Ljava/lang/Object;

    .line 267
    .line 268
    .line 269
    move-result-object v0

    .line 270
    if-eq v0, v3, :cond_6

    .line 271
    .line 272
    move-object v0, v5

    .line 273
    :cond_6
    if-ne v0, v3, :cond_19

    .line 274
    .line 275
    goto/16 :goto_c

    .line 276
    .line 277
    :cond_7
    instance-of v0, p1, Lf84/k;

    .line 278
    .line 279
    if-eqz v0, :cond_8

    .line 280
    .line 281
    check-cast p1, Lf84/k;

    .line 282
    .line 283
    iget-object v0, p1, Lf84/k;->CF:Ljava/lang/String;

    .line 284
    .line 285
    iput-object v9, p2, Lf41/d2;->CJ:Ljava/lang/Object;

    .line 286
    .line 287
    const/16 v1, 0x8

    .line 288
    .line 289
    iput-byte v1, p2, Lf41/d2;->CH:B

    .line 290
    .line 291
    new-instance v1, Lf41/d2;

    .line 292
    .line 293
    const/16 v2, 0x13

    .line 294
    .line 295
    invoke-direct {v1, p0, p2, v2}, Lf41/d2;-><init>(Ljava/lang/Object;Lp58/f;B)V

    .line 296
    .line 297
    .line 298
    invoke-virtual {p0, v0, v1}, Lcom/anthropic/claude/conversation/channel/f;->BQ(Ljava/lang/String;Lf41/d2;)Ljava/lang/Object;

    .line 299
    .line 300
    .line 301
    move-result-object p0

    .line 302
    if-ne p0, v3, :cond_19

    .line 303
    .line 304
    goto/16 :goto_c

    .line 305
    .line 306
    :cond_8
    instance-of v0, p1, Lf84/d9;

    .line 307
    .line 308
    if-eqz v0, :cond_9

    .line 309
    .line 310
    iget-object p0, p0, Lcom/anthropic/claude/conversation/channel/f;->KH:Lf80/d;

    .line 311
    .line 312
    if-eqz p0, :cond_19

    .line 313
    .line 314
    check-cast p1, Lf84/d9;

    .line 315
    .line 316
    iget-object v0, p1, Lf84/d9;->CF:Ljava/lang/String;

    .line 317
    .line 318
    iput-object v9, p2, Lf41/d2;->CJ:Ljava/lang/Object;

    .line 319
    .line 320
    iput-byte v12, p2, Lf41/d2;->CH:B

    .line 321
    .line 322
    new-instance v1, Lf44/dp;

    .line 323
    .line 324
    const/16 v2, 0x11

    .line 325
    .line 326
    invoke-direct {v1, p0, p2, v2}, Lf44/dp;-><init>(Ljava/lang/Object;Lp58/f;B)V

    .line 327
    .line 328
    .line 329
    invoke-virtual {p0, v0, v1}, Lf80/d;->BQ(Ljava/lang/String;Lf44/dp;)Ljava/lang/Object;

    .line 330
    .line 331
    .line 332
    move-result-object v0

    .line 333
    if-ne v0, v3, :cond_19

    .line 334
    .line 335
    goto/16 :goto_c

    .line 336
    .line 337
    :cond_9
    instance-of v0, p1, Lf84/dc;

    .line 338
    .line 339
    if-eqz v0, :cond_d

    .line 340
    .line 341
    move-object v0, p1

    .line 342
    check-cast v0, Lf84/dc;

    .line 343
    .line 344
    iget v0, v0, Lf84/dc;->CG:I

    .line 345
    .line 346
    sub-int/2addr v0, v2

    .line 347
    sget-object v1, Lcom/anthropic/claude/conversation/channel/f;->KT:Ljava/util/List;

    .line 348
    .line 349
    invoke-static {v1, v0}, Lp52/b2;->C4(Ljava/util/List;I)Ljava/lang/Object;

    .line 350
    .line 351
    .line 352
    move-result-object v0

    .line 353
    check-cast v0, Lp80/j;

    .line 354
    .line 355
    if-eqz v0, :cond_a

    .line 356
    .line 357
    iget-wide v0, v0, Lp80/j;->CF:J

    .line 358
    .line 359
    iput-object p1, p2, Lf41/d2;->CJ:Ljava/lang/Object;

    .line 360
    .line 361
    const/16 v2, 0xa

    .line 362
    .line 363
    iput-byte v2, p2, Lf41/d2;->CH:B

    .line 364
    .line 365
    invoke-static {v0, v1, p2}, Lp90/b9;->W(JLp58/f;)Ljava/lang/Object;

    .line 366
    .line 367
    .line 368
    move-result-object v0

    .line 369
    if-eq v0, v3, :cond_21

    .line 370
    .line 371
    :cond_a
    :goto_1
    new-instance v0, Lf84/cp;

    .line 372
    .line 373
    invoke-direct {v0, p0, v9}, Lf84/cp;-><init>(Lcom/anthropic/claude/conversation/channel/f;B)V

    .line 374
    .line 375
    .line 376
    iput-object p1, p2, Lf41/d2;->CJ:Ljava/lang/Object;

    .line 377
    .line 378
    const/16 v1, 0xb

    .line 379
    .line 380
    iput-byte v1, p2, Lf41/d2;->CH:B

    .line 381
    .line 382
    sget-wide v1, Lcom/anthropic/claude/conversation/channel/f;->KS:J

    .line 383
    .line 384
    invoke-static {v1, v2, v0, p2}, Lp90/b9;->C2(JLp69/j;Lp58/f;)Ljava/lang/Object;

    .line 385
    .line 386
    .line 387
    move-result-object v4

    .line 388
    if-eq v4, v3, :cond_21

    .line 389
    .line 390
    :goto_2
    instance-of v0, v4, Ld27/f;

    .line 391
    .line 392
    if-eqz v0, :cond_b

    .line 393
    .line 394
    check-cast v4, Ld27/f;

    .line 395
    .line 396
    goto :goto_3

    .line 397
    :cond_b
    const/4 v4, 0x0

    .line 398
    :goto_3
    const/4 v1, 0x0

    .line 399
    if-eqz v4, :cond_c

    .line 400
    .line 401
    iget-object v0, v4, Ld27/f;->CG:Ljava/lang/Object;

    .line 402
    .line 403
    check-cast v0, Lk32/f5;

    .line 404
    .line 405
    if-eqz v0, :cond_c

    .line 406
    .line 407
    iget-object v1, v0, Lk32/f5;->B:Ljava/lang/String;

    .line 408
    .line 409
    :cond_c
    new-instance v0, Lf61/h;

    .line 410
    .line 411
    const/16 v2, 0x15

    .line 412
    .line 413
    invoke-direct {v0, p1, p0, v1, v2}, Lf61/h;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 414
    .line 415
    .line 416
    invoke-virtual {v6, v0}, Lg04/b2;->C(Lp69/g;)Lp90/cx;

    .line 417
    .line 418
    .line 419
    return-object v5

    .line 420
    :cond_d
    sget-object v0, Lf84/cv;->CF:Lf84/cv;

    .line 421
    .line 422
    invoke-static {p1, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 423
    .line 424
    .line 425
    move-result v0

    .line 426
    if-eqz v0, :cond_f

    .line 427
    .line 428
    iput-object v9, p2, Lf41/d2;->CJ:Ljava/lang/Object;

    .line 429
    .line 430
    const/16 v0, 0xc

    .line 431
    .line 432
    iput-byte v0, p2, Lf41/d2;->CH:B

    .line 433
    .line 434
    iget-object v0, p0, Lcom/anthropic/claude/conversation/channel/f;->CL:Lf84/c5;

    .line 435
    .line 436
    iget-object v1, p0, Lcom/anthropic/claude/conversation/channel/f;->CH:Ljava/lang/String;

    .line 437
    .line 438
    invoke-interface {v0, v1, p2}, Lf84/c5;->L(Ljava/lang/String;Lp58/f;)Ljava/lang/Object;

    .line 439
    .line 440
    .line 441
    move-result-object v4

    .line 442
    if-eq v4, v3, :cond_21

    .line 443
    .line 444
    :pswitch_b
    instance-of v0, v4, Ld27/d;

    .line 445
    .line 446
    if-nez v0, :cond_e

    .line 447
    .line 448
    const/4 v4, 0x0

    .line 449
    goto :goto_4

    .line 450
    :cond_e
    check-cast v4, Ld27/d;

    .line 451
    .line 452
    :goto_4
    if-eqz v4, :cond_19

    .line 453
    .line 454
    const-string v0, "channel"

    .line 455
    .line 456
    invoke-static {v4, v0}, Ld27/n;->T(Ld27/d;Ljava/lang/String;)Z

    .line 457
    .line 458
    .line 459
    move-result v0

    .line 460
    if-ne v0, v2, :cond_19

    .line 461
    .line 462
    new-instance v0, Lf84/c6;

    .line 463
    .line 464
    invoke-direct {v0, p0, v10}, Lf84/c6;-><init>(Lcom/anthropic/claude/conversation/channel/f;B)V

    .line 465
    .line 466
    .line 467
    invoke-virtual {v6, v0}, Lg04/b2;->C(Lp69/g;)Lp90/cx;

    .line 468
    .line 469
    .line 470
    return-object v5

    .line 471
    :cond_f
    sget-object v0, Lf84/cv;->CJ:Lf84/cv;

    .line 472
    .line 473
    invoke-static {p1, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 474
    .line 475
    .line 476
    move-result v0

    .line 477
    if-eqz v0, :cond_10

    .line 478
    .line 479
    iget-object p0, p0, Lcom/anthropic/claude/conversation/channel/f;->JZ:Lf80/m;

    .line 480
    .line 481
    iget-object v0, p0, Lf80/m;->CJ:Ljava/lang/Object;

    .line 482
    .line 483
    return-object v5

    .line 484
    :cond_10
    sget-object v0, Lf84/cv;->CH:Lf84/cv;

    .line 485
    .line 486
    invoke-static {p1, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 487
    .line 488
    .line 489
    move-result v0

    .line 490
    if-eqz v0, :cond_11

    .line 491
    .line 492
    iput-object v9, p2, Lf41/d2;->CJ:Ljava/lang/Object;

    .line 493
    .line 494
    const/16 v0, 0xd

    .line 495
    .line 496
    iput-byte v0, p2, Lf41/d2;->CH:B

    .line 497
    .line 498
    new-instance v0, Lf84/ck;

    .line 499
    .line 500
    invoke-direct {v0, p0, p2, v10}, Lf84/ck;-><init>(Lcom/anthropic/claude/conversation/channel/f;Lp58/f;B)V

    .line 501
    .line 502
    .line 503
    invoke-virtual {p0, v0}, Lcom/anthropic/claude/conversation/channel/f;->DB(Lf84/ck;)Ljava/lang/Object;

    .line 504
    .line 505
    .line 506
    move-result-object p0

    .line 507
    if-ne p0, v3, :cond_19

    .line 508
    .line 509
    goto/16 :goto_c

    .line 510
    .line 511
    :cond_11
    instance-of v0, p1, Lf84/df;

    .line 512
    .line 513
    if-eqz v0, :cond_12

    .line 514
    .line 515
    check-cast p1, Lf84/df;

    .line 516
    .line 517
    iput-object v9, p2, Lf41/d2;->CJ:Ljava/lang/Object;

    .line 518
    .line 519
    const/16 v0, 0xe

    .line 520
    .line 521
    iput-byte v0, p2, Lf41/d2;->CH:B

    .line 522
    .line 523
    new-instance v0, Ld98/f7;

    .line 524
    .line 525
    const/4 v1, 0x5

    .line 526
    invoke-direct {v0, p0, p2, v1}, Ld98/f7;-><init>(Ljava/lang/Object;Lp58/f;B)V

    .line 527
    .line 528
    .line 529
    invoke-virtual {p0, p1, v0}, Lcom/anthropic/claude/conversation/channel/f;->DK(Lf84/df;Ld98/f7;)Ljava/lang/Object;

    .line 530
    .line 531
    .line 532
    move-result-object p0

    .line 533
    if-ne p0, v3, :cond_19

    .line 534
    .line 535
    goto/16 :goto_c

    .line 536
    .line 537
    :cond_12
    instance-of v0, p1, Lf84/cx;

    .line 538
    .line 539
    const/16 v11, 0x16

    .line 540
    .line 541
    if-eqz v0, :cond_13

    .line 542
    .line 543
    check-cast p1, Lf84/cx;

    .line 544
    .line 545
    iput-object v9, p2, Lf41/d2;->CJ:Ljava/lang/Object;

    .line 546
    .line 547
    const/16 v0, 0xf

    .line 548
    .line 549
    iput-byte v0, p2, Lf41/d2;->CH:B

    .line 550
    .line 551
    iget-object p0, p0, Lcom/anthropic/claude/conversation/channel/f;->KG:Lf84/bq;

    .line 552
    .line 553
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 554
    .line 555
    .line 556
    new-instance v0, Lf34/m9;

    .line 557
    .line 558
    invoke-direct {v0, p0, p2, v11}, Lf34/m9;-><init>(Ljava/lang/Object;Lp58/f;B)V

    .line 559
    .line 560
    .line 561
    invoke-virtual {p0, p1, v0}, Lf84/bq;->C(Lf84/cx;Lf34/m9;)Ljava/lang/Object;

    .line 562
    .line 563
    .line 564
    move-result-object v0

    .line 565
    if-ne v0, v3, :cond_19

    .line 566
    .line 567
    goto/16 :goto_c

    .line 568
    .line 569
    :cond_13
    instance-of v0, p1, Lf84/d0;

    .line 570
    .line 571
    if-eqz v0, :cond_14

    .line 572
    .line 573
    check-cast p1, Lf84/d0;

    .line 574
    .line 575
    iput-object v9, p2, Lf41/d2;->CJ:Ljava/lang/Object;

    .line 576
    .line 577
    const/16 v0, 0x10

    .line 578
    .line 579
    iput-byte v0, p2, Lf41/d2;->CH:B

    .line 580
    .line 581
    new-instance v0, Lf41/d2;

    .line 582
    .line 583
    const/16 v1, 0x12

    .line 584
    .line 585
    invoke-direct {v0, p0, p2, v1}, Lf41/d2;-><init>(Ljava/lang/Object;Lp58/f;B)V

    .line 586
    .line 587
    .line 588
    invoke-virtual {p0, p1, v0}, Lcom/anthropic/claude/conversation/channel/f;->B3(Lf84/d0;Lf41/d2;)Ljava/lang/Object;

    .line 589
    .line 590
    .line 591
    move-result-object p0

    .line 592
    if-ne p0, v3, :cond_19

    .line 593
    .line 594
    goto/16 :goto_c

    .line 595
    .line 596
    :cond_14
    instance-of v0, p1, Lf84/cs;

    .line 597
    .line 598
    if-eqz v0, :cond_16

    .line 599
    .line 600
    check-cast p1, Lf84/cs;

    .line 601
    .line 602
    iput-object v9, p2, Lf41/d2;->CJ:Ljava/lang/Object;

    .line 603
    .line 604
    const/16 v0, 0x11

    .line 605
    .line 606
    iput-byte v0, p2, Lf41/d2;->CH:B

    .line 607
    .line 608
    iget-object v4, p1, Lf84/cr;->CF:Lf84/x;

    .line 609
    .line 610
    new-instance v0, Lp70/b2;

    .line 611
    .line 612
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 613
    .line 614
    .line 615
    new-instance v1, Ld37/bd;

    .line 616
    .line 617
    const/4 v2, 0x4

    .line 618
    invoke-direct {v1, v0, v2}, Ld37/bd;-><init>(Lp70/b2;B)V

    .line 619
    .line 620
    .line 621
    new-instance v2, Lcom/anthropic/claude/conversation/channel/d;

    .line 622
    .line 623
    invoke-direct {v2, v4, p1, v0, p0}, Lcom/anthropic/claude/conversation/channel/d;-><init>(Lf84/x;Lf84/cs;Lp70/b2;Lcom/anthropic/claude/conversation/channel/f;)V

    .line 624
    .line 625
    .line 626
    new-instance v0, Lf41/d2;

    .line 627
    .line 628
    invoke-direct {v0, p0, p2, v11}, Lf41/d2;-><init>(Ljava/lang/Object;Lp58/f;B)V

    .line 629
    .line 630
    .line 631
    invoke-virtual {p0, v4, v1, v2, v0}, Lcom/anthropic/claude/conversation/channel/f;->DT(Lf84/x;Lp69/b;Lp69/g;Lf41/d2;)Ljava/lang/Object;

    .line 632
    .line 633
    .line 634
    move-result-object v0

    .line 635
    if-eq v0, v3, :cond_15

    .line 636
    .line 637
    move-object v0, v5

    .line 638
    :cond_15
    if-ne v0, v3, :cond_19

    .line 639
    .line 640
    goto/16 :goto_c

    .line 641
    .line 642
    :cond_16
    instance-of v0, p1, Lf84/ct;

    .line 643
    .line 644
    const/16 v1, 0x1a

    .line 645
    .line 646
    if-eqz v0, :cond_18

    .line 647
    .line 648
    check-cast p1, Lf84/ct;

    .line 649
    .line 650
    iput-object v9, p2, Lf41/d2;->CJ:Ljava/lang/Object;

    .line 651
    .line 652
    const/16 v0, 0x12

    .line 653
    .line 654
    iput-byte v0, p2, Lf41/d2;->CH:B

    .line 655
    .line 656
    iget-object v4, p1, Lf84/cr;->CF:Lf84/x;

    .line 657
    .line 658
    new-instance v0, Ld37/db;

    .line 659
    .line 660
    invoke-direct {v0, v1}, Ld37/db;-><init>(B)V

    .line 661
    .line 662
    .line 663
    new-instance v1, Lf34/kp;

    .line 664
    .line 665
    const/16 v2, 0xf

    .line 666
    .line 667
    invoke-direct {v1, p0, v4, v2}, Lf34/kp;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 668
    .line 669
    .line 670
    new-instance v2, Lf41/d2;

    .line 671
    .line 672
    invoke-direct {v2, p0, p2, v11}, Lf41/d2;-><init>(Ljava/lang/Object;Lp58/f;B)V

    .line 673
    .line 674
    .line 675
    invoke-virtual {p0, v4, v0, v1, v2}, Lcom/anthropic/claude/conversation/channel/f;->DT(Lf84/x;Lp69/b;Lp69/g;Lf41/d2;)Ljava/lang/Object;

    .line 676
    .line 677
    .line 678
    move-result-object v0

    .line 679
    if-eq v0, v3, :cond_17

    .line 680
    .line 681
    move-object v0, v5

    .line 682
    :cond_17
    if-ne v0, v3, :cond_19

    .line 683
    .line 684
    goto/16 :goto_c

    .line 685
    .line 686
    :cond_18
    instance-of v0, p1, Lf84/d5;

    .line 687
    .line 688
    if-eqz v0, :cond_1a

    .line 689
    .line 690
    check-cast p1, Lf84/d5;

    .line 691
    .line 692
    iput-object v9, p2, Lf41/d2;->CJ:Ljava/lang/Object;

    .line 693
    .line 694
    const/16 v0, 0x13

    .line 695
    .line 696
    iput-byte v0, p2, Lf41/d2;->CH:B

    .line 697
    .line 698
    new-instance v0, Ld38/d9;

    .line 699
    .line 700
    const/16 v1, 0xd

    .line 701
    .line 702
    invoke-direct {v0, p0, p2, v1}, Ld38/d9;-><init>(Ljava/lang/Object;Lp58/f;B)V

    .line 703
    .line 704
    .line 705
    invoke-virtual {p0, p1, v0}, Lcom/anthropic/claude/conversation/channel/f;->CZ(Lf84/d5;Ld38/d9;)Ljava/lang/Object;

    .line 706
    .line 707
    .line 708
    move-result-object p0

    .line 709
    if-eq p0, v3, :cond_21

    .line 710
    .line 711
    :cond_19
    return-object v5

    .line 712
    :cond_1a
    instance-of v0, p1, Lf84/dh;

    .line 713
    .line 714
    if-eqz v0, :cond_1b

    .line 715
    .line 716
    iput-object p1, p2, Lf41/d2;->CJ:Ljava/lang/Object;

    .line 717
    .line 718
    const/16 v0, 0x14

    .line 719
    .line 720
    iput-byte v0, p2, Lf41/d2;->CH:B

    .line 721
    .line 722
    invoke-static {v7, v8, p2}, Lp90/b9;->W(JLp58/f;)Ljava/lang/Object;

    .line 723
    .line 724
    .line 725
    move-result-object p2

    .line 726
    if-eq p2, v3, :cond_21

    .line 727
    .line 728
    :goto_5
    new-instance v0, Lf84/c9;

    .line 729
    .line 730
    invoke-direct {v0, p0, p1, v9}, Lf84/c9;-><init>(Lcom/anthropic/claude/conversation/channel/f;Lf84/cz;B)V

    .line 731
    .line 732
    .line 733
    invoke-virtual {v6, v0}, Lg04/b2;->C(Lp69/g;)Lp90/cx;

    .line 734
    .line 735
    .line 736
    return-object v5

    .line 737
    :cond_1b
    instance-of v0, p1, Lf84/dd;

    .line 738
    .line 739
    if-eqz v0, :cond_1c

    .line 740
    .line 741
    iput-object p1, p2, Lf41/d2;->CJ:Ljava/lang/Object;

    .line 742
    .line 743
    const/16 v0, 0x15

    .line 744
    .line 745
    iput-byte v0, p2, Lf41/d2;->CH:B

    .line 746
    .line 747
    sget-wide v0, Lcom/anthropic/claude/conversation/channel/f;->KZ:J

    .line 748
    .line 749
    invoke-static {v0, v1, p2}, Lp90/b9;->W(JLp58/f;)Ljava/lang/Object;

    .line 750
    .line 751
    .line 752
    move-result-object p2

    .line 753
    if-eq p2, v3, :cond_21

    .line 754
    .line 755
    :goto_6
    new-instance v0, Lf84/c9;

    .line 756
    .line 757
    invoke-direct {v0, p0, p1, v2}, Lf84/c9;-><init>(Lcom/anthropic/claude/conversation/channel/f;Lf84/cz;B)V

    .line 758
    .line 759
    .line 760
    invoke-virtual {v6, v0}, Lg04/b2;->C(Lp69/g;)Lp90/cx;

    .line 761
    .line 762
    .line 763
    return-object v5

    .line 764
    :cond_1c
    instance-of v0, p1, Lf84/d2;

    .line 765
    .line 766
    if-eqz v0, :cond_1e

    .line 767
    .line 768
    new-instance v4, Lp70/b7;

    .line 769
    .line 770
    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    .line 771
    .line 772
    .line 773
    sget-object v0, Lcom/anthropic/claude/conversation/channel/b;->F:Ld27/c;

    .line 774
    .line 775
    iput-object v0, v4, Lp70/b7;->CF:Ljava/lang/Object;

    .line 776
    .line 777
    new-instance v0, Ld38/c;

    .line 778
    .line 779
    invoke-direct {v0, v4, p1, p0, v1}, Ld38/c;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 780
    .line 781
    .line 782
    iput-object p1, p2, Lf41/d2;->CJ:Ljava/lang/Object;

    .line 783
    .line 784
    iput-object v4, p2, Lf41/d2;->CK:Ljava/lang/Object;

    .line 785
    .line 786
    iput-byte v11, p2, Lf41/d2;->CH:B

    .line 787
    .line 788
    sget-wide v1, Lcom/anthropic/claude/conversation/channel/f;->KW:J

    .line 789
    .line 790
    invoke-static {v1, v2, v0, p2}, Lp90/b9;->C2(JLp69/j;Lp58/f;)Ljava/lang/Object;

    .line 791
    .line 792
    .line 793
    move-result-object p2

    .line 794
    if-eq p2, v3, :cond_21

    .line 795
    .line 796
    :goto_7
    iget-object v0, v4, Lp70/b7;->CF:Ljava/lang/Object;

    .line 797
    .line 798
    instance-of v1, v0, Ld27/d;

    .line 799
    .line 800
    if-nez v1, :cond_1d

    .line 801
    .line 802
    const/4 v0, 0x0

    .line 803
    goto :goto_8

    .line 804
    :cond_1d
    check-cast v0, Ld27/d;

    .line 805
    .line 806
    :goto_8
    new-instance v1, Lf75/f;

    .line 807
    .line 808
    invoke-direct {v1, p1, v0, v12}, Lf75/f;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 809
    .line 810
    .line 811
    invoke-virtual {v6, v1}, Lg04/b2;->C(Lp69/g;)Lp90/cx;

    .line 812
    .line 813
    .line 814
    return-object v5

    .line 815
    :cond_1e
    instance-of v0, p1, Lf84/d4;

    .line 816
    .line 817
    if-eqz v0, :cond_20

    .line 818
    .line 819
    move-object v0, p1

    .line 820
    check-cast v0, Lf84/d4;

    .line 821
    .line 822
    iget-object v0, v0, Lf84/d4;->CF:Lf84/t;

    .line 823
    .line 824
    iget-object v0, v0, Lf84/t;->G:Ljava/lang/String;

    .line 825
    .line 826
    sget-object v1, Lp80/m;->CK:Lp80/m;

    .line 827
    .line 828
    if-nez v0, :cond_1f

    .line 829
    .line 830
    sget-object v0, Lp80/j;->CG:Lp80/h;

    .line 831
    .line 832
    const/16 v0, 0xa

    .line 833
    .line 834
    :goto_9
    invoke-static {v0, v1}, Lp80/l;->W(ILp80/m;)J

    .line 835
    .line 836
    .line 837
    move-result-wide v0

    .line 838
    goto :goto_a

    .line 839
    :cond_1f
    sget-object v0, Lp80/j;->CG:Lp80/h;

    .line 840
    .line 841
    const/16 v0, 0x5a

    .line 842
    .line 843
    goto :goto_9

    .line 844
    :goto_a
    iput-object p1, p2, Lf41/d2;->CJ:Ljava/lang/Object;

    .line 845
    .line 846
    iput-byte v4, p2, Lf41/d2;->CH:B

    .line 847
    .line 848
    invoke-static {v0, v1, p2}, Lp90/b9;->W(JLp58/f;)Ljava/lang/Object;

    .line 849
    .line 850
    .line 851
    move-result-object p2

    .line 852
    if-eq p2, v3, :cond_21

    .line 853
    .line 854
    :goto_b
    new-instance v0, Lf84/c9;

    .line 855
    .line 856
    const/4 v1, 0x2

    .line 857
    invoke-direct {v0, p1, p0, v1}, Lf84/c9;-><init>(Lf84/cz;Lcom/anthropic/claude/conversation/channel/f;B)V

    .line 858
    .line 859
    .line 860
    invoke-virtual {v6, v0}, Lg04/b2;->C(Lp69/g;)Lp90/cx;

    .line 861
    .line 862
    .line 863
    return-object v5

    .line 864
    :cond_20
    instance-of v0, p1, Lf84/b;

    .line 865
    .line 866
    if-eqz v0, :cond_23

    .line 867
    .line 868
    iput-object p1, p2, Lf41/d2;->CJ:Ljava/lang/Object;

    .line 869
    .line 870
    const/16 v0, 0x18

    .line 871
    .line 872
    iput-byte v0, p2, Lf41/d2;->CH:B

    .line 873
    .line 874
    invoke-static {v7, v8, p2}, Lp90/b9;->W(JLp58/f;)Ljava/lang/Object;

    .line 875
    .line 876
    .line 877
    move-result-object p2

    .line 878
    if-ne p2, v3, :cond_22

    .line 879
    .line 880
    :cond_21
    :goto_c
    return-object v3

    .line 881
    :cond_22
    :goto_d
    new-instance v0, Lf84/c9;

    .line 882
    .line 883
    invoke-direct {v0, p1, p0, v10}, Lf84/c9;-><init>(Lf84/cz;Lcom/anthropic/claude/conversation/channel/f;B)V

    .line 884
    .line 885
    .line 886
    invoke-virtual {v6, v0}, Lg04/b2;->C(Lp69/g;)Lp90/cx;

    .line 887
    .line 888
    .line 889
    return-object v5

    .line 890
    :cond_23
    invoke-static {}, Lo80/k;->X()V

    .line 891
    .line 892
    .line 893
    return-object v9

    .line 894
    nop

    .line 895
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_a
        :pswitch_9
        :pswitch_9
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_7
        :pswitch_7
        :pswitch_7
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_b
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final D6(Lf84/d6;Lf34/m9;)Ljava/lang/Object;
    .locals 19

    move-object/from16 v9, p1

    move-object/from16 v8, p2

    iget-object v3, v8, Lf34/m9;->CH:Ljava/lang/Object;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-byte v4, v8, Lf34/m9;->CJ:B

    sget-object v16, Lp51/b2;->B:Lp51/b2;

    move-object/from16 v10, p0

    iget-object v11, v10, Lcom/anthropic/claude/conversation/channel/f;->KF:Lg04/b2;

    sget-object v12, Lp59/b;->CF:Lp59/b;

    if-eqz v4, :cond_1

    const/4 v0, 0x1

    if-eq v4, v0, :cond_0

    iget-object v9, v8, Lf34/m9;->CG:Ljava/lang/Object;

    check-cast v9, Lf84/d6;

    const/4 v0, 0x2

    if-eq v4, v0, :cond_19

    :cond_0
    return-object v16

    :cond_1
    iget-object v13, v9, Lf84/d6;->CH:Ljava/lang/String;

    iget-object v7, v9, Lf84/d6;->CK:Ljava/util/List;

    iget-object v6, v9, Lf84/d6;->CL:Ljava/util/List;

    invoke-interface {v6}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_8

    new-instance v5, Ljava/util/ArrayList;

    const/16 v0, 0xa

    invoke-static {v6, v0}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v0

    invoke-direct {v5, v0}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v17

    :goto_0
    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_5

    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lc84/g6;

    iget-object v15, v3, Lc84/g6;->C:Ljava/lang/String;

    new-instance v14, Ljava/lang/StringBuilder;

    invoke-direct {v14}, Ljava/lang/StringBuilder;-><init>()V

    const/4 v4, 0x0

    :goto_1
    invoke-virtual {v15}, Ljava/lang/String;->length()I

    move-result v0

    if-ge v4, v0, :cond_3

    invoke-virtual {v15, v4}, Ljava/lang/String;->charAt(I)C

    move-result v0

    const-string v1, "`\n\r\u0085\u2028\u2029\u000b\u000c"

    invoke-static {v1, v0}, Lp79/x;->CG(Ljava/lang/CharSequence;C)Z

    move-result v1

    if-nez v1, :cond_2

    invoke-virtual {v14, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/Appendable;

    :cond_2
    add-int/lit8 v4, v4, 0x1

    goto :goto_1

    :cond_3
    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v14

    iget-object v0, v3, Lc84/g6;->G:Ljava/lang/String;

    const/16 v1, 0x60

    invoke-static {v0, v1}, Lk33/b1;->BC(Ljava/lang/String;C)Lp53/d;

    move-result-object v0

    invoke-static {v0}, Lp52/b2;->CG(Ljava/lang/Iterable;)Ljava/lang/Comparable;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    const/4 v1, 0x0

    if-eqz v0, :cond_4

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v1

    :cond_4
    add-int/lit8 v0, v1, 0x1

    const/4 v1, 0x3

    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    const-string v1, "`"

    invoke-static {v1, v0}, Lp79/b5;->C0(Ljava/lang/CharSequence;I)Ljava/lang/String;

    move-result-object v4

    iget-object v15, v3, Lc84/g6;->G:Ljava/lang/String;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "\n"

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v5, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_5
    invoke-static {v5, v13}, Lp52/b2;->D0(Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v4

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v5

    const/4 v3, 0x0

    :cond_6
    :goto_2
    if-ge v3, v5, :cond_7

    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    add-int/lit8 v3, v3, 0x1

    move-object v2, v1

    check-cast v2, Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v2

    if-lez v2, :cond_6

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_7
    const-string v1, "\n\n"

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/16 v5, 0x3e

    invoke-static/range {v0 .. v5}, Lp52/b2;->C9(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lp69/g;I)Ljava/lang/String;

    move-result-object v13

    :cond_8
    invoke-interface {v7}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_a

    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v17

    :cond_9
    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_a

    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc84/cq;

    invoke-interface {v0}, Lc84/cq;->MB()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lj78/cf;->BS(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_9

    goto :goto_3

    :cond_a
    invoke-interface {v6}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_c

    invoke-virtual {v13}, Ljava/lang/String;->length()I

    move-result v0

    const/high16 v1, 0x10000

    if-gt v0, v1, :cond_b

    invoke-static {v13}, Lp79/b5;->BT(Ljava/lang/String;)[B

    move-result-object v0

    array-length v0, v0

    if-le v0, v1, :cond_c

    :cond_b
    :goto_3
    new-instance v0, Lf78/b7;

    const/4 v1, 0x3

    invoke-direct {v0, v10, v9, v1}, Lf78/b7;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    const/4 v1, 0x0

    iput-object v1, v8, Lf34/m9;->CG:Ljava/lang/Object;

    const/4 v1, 0x1

    iput-byte v1, v8, Lf34/m9;->CJ:B

    invoke-virtual {v11, v0, v8}, Lg04/b2;->G(Lp69/g;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v12, :cond_1b

    goto/16 :goto_6

    :cond_c
    iget-object v15, v9, Lf84/d6;->CM:Ljava/lang/String;

    iget-object v0, v9, Lf84/d6;->CJ:Lf60/jk;

    const/4 v14, 0x0

    if-eqz v0, :cond_d

    iget-object v14, v0, Lf60/jk;->C:Ljava/lang/String;

    :cond_d
    new-instance v6, Ljava/util/ArrayList;

    const/16 v0, 0xa

    invoke-static {v7, v0}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v0

    invoke-direct {v6, v0}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v17

    :goto_4
    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_18

    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lc84/cq;

    instance-of v0, v3, Lc84/cs;

    const/4 v1, 0x0

    if-eqz v0, :cond_e

    move-object v1, v3

    check-cast v1, Lc84/cs;

    :cond_e
    const/4 v7, 0x0

    if-eqz v1, :cond_f

    iget-object v7, v1, Lc84/cs;->F:Lc84/cc;

    :cond_f
    new-instance v0, Lj18/k1;

    invoke-interface {v3}, Lc84/cq;->MB()Ljava/lang/String;

    move-result-object v18

    invoke-static {v3}, Lb96/b;->W(Lc84/cq;)Ljava/lang/String;

    move-result-object v4

    invoke-static {v3}, Lb96/b;->W(Lc84/cq;)Ljava/lang/String;

    move-result-object v2

    const-string v3, ""

    const/16 v5, 0x2e

    invoke-static {v2, v5, v3}, Lp79/x;->F0(Ljava/lang/String;CLjava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v2

    const/4 v5, 0x0

    if-lez v2, :cond_13

    :goto_5
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v2

    if-ge v5, v2, :cond_14

    invoke-virtual {v3, v5}, Ljava/lang/String;->charAt(I)C

    move-result v2

    const/16 v1, 0x61

    if-gt v1, v2, :cond_10

    const/16 v1, 0x7b

    if-lt v2, v1, :cond_12

    :cond_10
    const/16 v1, 0x41

    if-gt v1, v2, :cond_11

    const/16 v1, 0x5b

    if-lt v2, v1, :cond_12

    :cond_11
    const/16 v1, 0x30

    if-gt v1, v2, :cond_13

    const/16 v1, 0x3a

    if-ge v2, v1, :cond_13

    :cond_12
    add-int/lit8 v5, v5, 0x1

    goto :goto_5

    :cond_13
    const/4 v3, 0x0

    :cond_14
    const/4 v5, 0x0

    if-eqz v3, :cond_15

    sget-object v2, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v3, v2}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v2}, Lg25/bg;->G(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    :cond_15
    const/4 v2, 0x0

    if-eqz v7, :cond_16

    iget-object v2, v7, Lc84/cc;->C:Ljava/lang/Integer;

    :cond_16
    const/4 v3, 0x0

    if-eqz v7, :cond_17

    iget-object v3, v7, Lc84/cc;->D:Ljava/lang/Integer;

    :cond_17
    move-object/from16 v1, v18

    invoke-direct/range {v0 .. v5}, Lj18/k1;-><init>(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v6, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_4

    :cond_18
    iget-object v0, v10, Lcom/anthropic/claude/conversation/channel/f;->CN:Lf67/v;

    invoke-virtual {v0}, Lf67/v;->invoke()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    iput-object v9, v8, Lf34/m9;->CG:Ljava/lang/Object;

    const/4 v0, 0x2

    iput-byte v0, v8, Lf34/m9;->CJ:B

    iget-object v1, v10, Lcom/anthropic/claude/conversation/channel/f;->CL:Lf84/c5;

    iget-object v2, v10, Lcom/anthropic/claude/conversation/channel/f;->CH:Ljava/lang/String;

    move-object v3, v13

    move-object v4, v15

    move-object v5, v14

    invoke-interface/range {v1 .. v8}, Lf84/c5;->N(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lp58/f;)Ljava/lang/Object;

    move-result-object v3

    if-eq v3, v12, :cond_1a

    :cond_19
    check-cast v3, Ld27/g;

    new-instance v0, Lf61/h;

    const/16 v1, 0x16

    invoke-direct {v0, v3, v10, v9, v1}, Lf61/h;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    const/4 v1, 0x0

    iput-object v1, v8, Lf34/m9;->CG:Ljava/lang/Object;

    const/4 v1, 0x3

    iput-byte v1, v8, Lf34/m9;->CJ:B

    invoke-virtual {v11, v0, v8}, Lg04/b2;->G(Lp69/g;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v12, :cond_1b

    :cond_1a
    :goto_6
    return-object v12

    :cond_1b
    return-object v16
.end method

.method public final DB(Lf84/ck;)Ljava/lang/Object;
    .locals 4

    iget-object v3, p1, Lf84/ck;->CG:Ljava/lang/Object;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, p1, Lf84/ck;->CJ:Z

    if-nez v0, :cond_0

    const/4 v0, 0x1

    iput-boolean v0, p1, Lf84/ck;->CJ:Z

    iget-object v0, p0, Lcom/anthropic/claude/conversation/channel/f;->CG:Lf60/jz;

    iget-object v1, p0, Lcom/anthropic/claude/conversation/channel/f;->CF:Ljava/lang/String;

    invoke-interface {v0, v1, p1}, Lf60/jz;->C(Ljava/lang/String;Lp58/f;)Ljava/lang/Object;

    move-result-object v3

    sget-object v0, Lp59/b;->CF:Lp59/b;

    if-ne v3, v0, :cond_0

    return-object v0

    :cond_0
    check-cast v3, Lf60/jx;

    new-instance v0, Lf78/b7;

    const/4 v1, 0x0

    const/4 v2, 0x4

    invoke-direct {v0, v3, p0, v1, v2}, Lf78/b7;-><init>(Ljava/lang/Object;Ljava/lang/Object;ZB)V

    iget-object p0, p0, Lcom/anthropic/claude/conversation/channel/f;->KF:Lg04/b2;

    invoke-virtual {p0, v0}, Lg04/b2;->C(Lp69/g;)Lp90/cx;

    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method

.method public final DC(ZZLd70/t;)Ljava/lang/Object;
    .locals 7

    iget-object v2, p3, Ld70/t;->CJ:Ljava/lang/Object;

    invoke-static {v2}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-byte v0, p3, Ld70/t;->CK:B

    sget-object v6, Lp59/b;->CF:Lp59/b;

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    iget-boolean p2, p3, Ld70/t;->CH:Z

    if-ne v0, v1, :cond_2

    iget-boolean p1, p3, Ld70/t;->CG:Z

    iget-object v3, p3, Ld70/t;->CL:Ljava/lang/Object;

    check-cast v3, Lp83/l;

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Lcom/anthropic/claude/conversation/channel/f;->CN()Lf84/dl;

    move-result-object v0

    invoke-virtual {v0}, Lf84/dl;->FR()Lp83/l;

    move-result-object v3

    iput-object v3, p3, Ld70/t;->CL:Ljava/lang/Object;

    iput-boolean p1, p3, Ld70/t;->CG:Z

    iput-boolean p2, p3, Ld70/t;->CH:Z

    iput-byte v1, p3, Ld70/t;->CK:B

    iget-object v0, p0, Lcom/anthropic/claude/conversation/channel/f;->CK:Lf84/g;

    iget-object v1, p0, Lcom/anthropic/claude/conversation/channel/f;->CH:Ljava/lang/String;

    const/16 v2, 0x32

    const/4 v4, 0x4

    invoke-static {v0, v1, v2, p3, v4}, Lf84/g;->R(Lf84/g;Ljava/lang/String;ILp58/f;I)Ljava/lang/Object;

    move-result-object v2

    if-eq v2, v6, :cond_1

    :goto_0
    check-cast v2, Ld27/g;

    new-instance v0, Ld55/ht;

    move-object v1, p0

    move v4, p2

    move v5, p1

    invoke-direct/range {v0 .. v5}, Ld55/ht;-><init>(Lcom/anthropic/claude/conversation/channel/f;Ld27/g;Lp83/l;ZZ)V

    const/4 v1, 0x0

    iput-object v1, p3, Ld70/t;->CL:Ljava/lang/Object;

    iput-boolean p1, p3, Ld70/t;->CG:Z

    iput-boolean p2, p3, Ld70/t;->CH:Z

    const/4 v1, 0x2

    iput-byte v1, p3, Ld70/t;->CK:B

    iget-object p0, p0, Lcom/anthropic/claude/conversation/channel/f;->KF:Lg04/b2;

    invoke-virtual {p0, v0, p3}, Lg04/b2;->G(Lp69/g;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v6, :cond_2

    :cond_1
    return-object v6

    :cond_2
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method

.method public final DD(Ljava/lang/String;ILd37/hd;)Ljava/lang/Object;
    .locals 10

    iget-object v4, p3, Ld37/hd;->CH:Ljava/lang/Object;

    invoke-static {v4}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-byte v0, p3, Ld37/hd;->CJ:B

    sget-object v9, Lp59/b;->CF:Lp59/b;

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    iget p2, p3, Ld37/hd;->CG:I

    iget-object v6, p3, Ld37/hd;->CK:Ljava/lang/Object;

    check-cast v6, Lp83/l;

    if-eq v0, v1, :cond_1

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Lcom/anthropic/claude/conversation/channel/f;->CN()Lf84/dl;

    move-result-object v0

    invoke-virtual {v0}, Lf84/dl;->FR()Lp83/l;

    move-result-object v6

    iput-object v6, p3, Ld37/hd;->CK:Ljava/lang/Object;

    iput p2, p3, Ld37/hd;->CG:I

    iput-byte v1, p3, Ld37/hd;->CJ:B

    iget-object v0, p0, Lcom/anthropic/claude/conversation/channel/f;->CK:Lf84/g;

    iget-object v1, p0, Lcom/anthropic/claude/conversation/channel/f;->CH:Ljava/lang/String;

    move-object v3, p1

    move-object v5, p3

    const/16 v2, 0x32

    const/4 v4, 0x1

    invoke-interface/range {v0 .. v5}, Lf84/g;->F(Ljava/lang/String;ILjava/lang/String;ZLp58/f;)Ljava/lang/Object;

    move-result-object v4

    if-eq v4, v9, :cond_2

    :cond_1
    check-cast v4, Ld27/g;

    new-instance v3, Ld55/lh;

    move-object v5, p0

    move v7, p2

    const/16 v8, 0xf

    invoke-direct/range {v3 .. v8}, Ld55/lh;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;IB)V

    const/4 v0, 0x0

    iput-object v0, p3, Ld37/hd;->CK:Ljava/lang/Object;

    iput p2, p3, Ld37/hd;->CG:I

    const/4 v0, 0x2

    iput-byte v0, p3, Ld37/hd;->CJ:B

    iget-object p0, p0, Lcom/anthropic/claude/conversation/channel/f;->KF:Lg04/b2;

    invoke-virtual {p0, v3, p3}, Lg04/b2;->G(Lp69/g;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v9, :cond_3

    :cond_2
    return-object v9

    :cond_3
    :goto_0
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method

.method public final DF(Ljava/lang/String;Ljava/lang/Long;Lf33/k5;)Ljava/lang/Object;
    .locals 35

    move-object/from16 v13, p1

    move-object/from16 v30, p2

    move-object/from16 v8, p3

    iget-object v3, v8, Lf33/k5;->CK:Ljava/lang/Object;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-byte v5, v8, Lf33/k5;->CL:B

    sget-object v34, Lp51/b2;->B:Lp51/b2;

    sget-object v33, Lp59/b;->CF:Lp59/b;

    const/4 v0, 0x1

    const/4 v7, 0x0

    if-eqz v5, :cond_3

    if-eq v5, v0, :cond_2

    const/4 v0, 0x2

    if-eq v5, v0, :cond_1

    const/4 v0, 0x3

    if-eq v5, v0, :cond_1

    iget-object v4, v8, Lf33/k5;->K5:Ljava/lang/Object;

    check-cast v4, Lp70/b2;

    iget-object v3, v8, Lf33/k5;->K4:Ljava/lang/Object;

    check-cast v3, Ll79/k;

    const/4 v0, 0x4

    if-eq v5, v0, :cond_0

    iget-object v10, v8, Lf33/k5;->K1:Ljava/lang/Object;

    check-cast v10, Lp70/b2;

    iget-object v3, v8, Lf33/k5;->K0:Ljava/lang/Object;

    check-cast v3, Ll79/k;

    iget-object v0, v8, Lf33/k5;->JZ:Ljava/lang/Object;

    move-object/from16 v24, v0

    check-cast v24, Lp70/b5;

    iget-object v0, v8, Lf33/k5;->JX:Ljava/lang/Object;

    move-object/from16 v23, v0

    check-cast v23, Lp70/b5;

    iget-object v12, v8, Lf33/k5;->CP:Ljava/lang/Object;

    check-cast v12, Lp70/b5;

    iget-object v11, v8, Lf33/k5;->CN:Ljava/lang/Object;

    check-cast v11, Lp70/b7;

    iget-object v9, v8, Lf33/k5;->CJ:Lp70/b7;

    iget-object v14, v8, Lf33/k5;->CH:Ljava/lang/String;

    iget-object v0, v8, Lf33/k5;->CM:Ljava/lang/Object;

    move-object/from16 v30, v0

    check-cast v30, Ljava/lang/Long;

    iget-object v13, v8, Lf33/k5;->CG:Ljava/lang/String;

    goto/16 :goto_8

    :cond_0
    iget-object v15, v8, Lf33/k5;->K3:Ljava/lang/Object;

    check-cast v15, Lj18/bk0;

    iget-object v10, v8, Lf33/k5;->K1:Ljava/lang/Object;

    check-cast v10, Lp70/b2;

    iget-object v6, v8, Lf33/k5;->K0:Ljava/lang/Object;

    check-cast v6, Ll79/k;

    iget-object v0, v8, Lf33/k5;->JZ:Ljava/lang/Object;

    move-object/from16 v24, v0

    check-cast v24, Lp70/b5;

    iget-object v0, v8, Lf33/k5;->JX:Ljava/lang/Object;

    move-object/from16 v23, v0

    check-cast v23, Lp70/b5;

    iget-object v12, v8, Lf33/k5;->CP:Ljava/lang/Object;

    check-cast v12, Lp70/b5;

    iget-object v11, v8, Lf33/k5;->CN:Ljava/lang/Object;

    check-cast v11, Lp70/b7;

    iget-object v9, v8, Lf33/k5;->CJ:Lp70/b7;

    iget-object v14, v8, Lf33/k5;->CH:Ljava/lang/String;

    iget-object v0, v8, Lf33/k5;->CM:Ljava/lang/Object;

    move-object/from16 v30, v0

    check-cast v30, Ljava/lang/Long;

    iget-object v13, v8, Lf33/k5;->CG:Ljava/lang/String;

    goto/16 :goto_5

    :cond_1
    return-object v34

    :cond_2
    iget-object v0, v8, Lf33/k5;->K2:Ljava/lang/Object;

    move-object/from16 v31, v0

    check-cast v31, Lp83/l;

    iget-object v10, v8, Lf33/k5;->K1:Ljava/lang/Object;

    check-cast v10, Lp70/b2;

    iget-object v6, v8, Lf33/k5;->K0:Ljava/lang/Object;

    check-cast v6, Ll79/k;

    iget-object v0, v8, Lf33/k5;->JZ:Ljava/lang/Object;

    move-object/from16 v24, v0

    check-cast v24, Lp70/b5;

    iget-object v0, v8, Lf33/k5;->JX:Ljava/lang/Object;

    move-object/from16 v23, v0

    check-cast v23, Lp70/b5;

    iget-object v12, v8, Lf33/k5;->CP:Ljava/lang/Object;

    check-cast v12, Lp70/b5;

    iget-object v11, v8, Lf33/k5;->CN:Ljava/lang/Object;

    check-cast v11, Lp70/b7;

    iget-object v9, v8, Lf33/k5;->CJ:Lp70/b7;

    iget-object v14, v8, Lf33/k5;->CH:Ljava/lang/String;

    iget-object v0, v8, Lf33/k5;->CM:Ljava/lang/Object;

    move-object/from16 v30, v0

    check-cast v30, Ljava/lang/Long;

    iget-object v13, v8, Lf33/k5;->CG:Ljava/lang/String;

    goto :goto_1

    :cond_3
    new-instance v9, Lp70/b7;

    invoke-direct {v9}, Ljava/lang/Object;-><init>()V

    new-instance v11, Lp70/b7;

    invoke-direct {v11}, Ljava/lang/Object;-><init>()V

    move-object/from16 v1, p2

    iput-object v1, v11, Lp70/b7;->CF:Ljava/lang/Object;

    new-instance v12, Lp70/b5;

    invoke-direct {v12}, Ljava/lang/Object;-><init>()V

    const/16 v1, 0xc8

    iput v1, v12, Lp70/b5;->CF:I

    new-instance v23, Lp70/b5;

    invoke-direct/range {v23 .. v23}, Ljava/lang/Object;-><init>()V

    new-instance v24, Lp70/b5;

    invoke-direct/range {v24 .. v24}, Ljava/lang/Object;-><init>()V

    new-instance v10, Lp70/b2;

    invoke-direct {v10}, Ljava/lang/Object;-><init>()V

    iput-boolean v0, v10, Lp70/b2;->CF:Z

    move-object v14, v13

    const/4 v6, 0x0

    :cond_4
    :goto_0
    iget-boolean v0, v10, Lp70/b2;->CF:Z

    if-eqz v0, :cond_19

    invoke-virtual/range {p0 .. p0}, Lcom/anthropic/claude/conversation/channel/f;->CN()Lf84/dl;

    move-result-object v0

    invoke-virtual {v0}, Lf84/dl;->FR()Lp83/l;

    move-result-object v31

    new-instance v0, Lf41/kn;

    move-object/from16 v1, p0

    move-object v2, v13

    move-object v3, v9

    move-object v4, v12

    const/16 v5, 0xe

    invoke-direct/range {v0 .. v5}, Lf41/kn;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    iput-object v13, v8, Lf33/k5;->CG:Ljava/lang/String;

    move-object/from16 v1, v30

    iput-object v1, v8, Lf33/k5;->CM:Ljava/lang/Object;

    iput-object v14, v8, Lf33/k5;->CH:Ljava/lang/String;

    iput-object v9, v8, Lf33/k5;->CJ:Lp70/b7;

    iput-object v11, v8, Lf33/k5;->CN:Ljava/lang/Object;

    iput-object v12, v8, Lf33/k5;->CP:Ljava/lang/Object;

    move-object/from16 v1, v23

    iput-object v1, v8, Lf33/k5;->JX:Ljava/lang/Object;

    move-object/from16 v1, v24

    iput-object v1, v8, Lf33/k5;->JZ:Ljava/lang/Object;

    iput-object v6, v8, Lf33/k5;->K0:Ljava/lang/Object;

    iput-object v10, v8, Lf33/k5;->K1:Ljava/lang/Object;

    move-object/from16 v1, v31

    iput-object v1, v8, Lf33/k5;->K2:Ljava/lang/Object;

    iput-object v7, v8, Lf33/k5;->K3:Ljava/lang/Object;

    iput-object v7, v8, Lf33/k5;->K4:Ljava/lang/Object;

    iput-object v7, v8, Lf33/k5;->K5:Ljava/lang/Object;

    const/4 v1, 0x1

    iput-byte v1, v8, Lf33/k5;->CL:B

    sget-wide v1, Lcom/anthropic/claude/conversation/channel/f;->L0:J

    invoke-static {v1, v2, v0, v8}, Lp90/b9;->C2(JLp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v3

    move-object/from16 v0, v33

    if-eq v3, v0, :cond_17

    :goto_1
    check-cast v3, Ld27/g;

    instance-of v0, v3, Ld27/f;

    const/4 v1, 0x0

    if-eqz v0, :cond_5

    move-object v1, v3

    check-cast v1, Ld27/f;

    :cond_5
    if-eqz v1, :cond_6

    iget-object v15, v1, Ld27/f;->CG:Ljava/lang/Object;

    check-cast v15, Lj18/bk0;

    if-eqz v15, :cond_6

    if-nez v30, :cond_7

    iget-object v0, v9, Lp70/b7;->CF:Ljava/lang/Object;

    if-nez v0, :cond_7

    iget-object v0, v15, Lj18/bk0;->B:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_7

    :cond_6
    const/4 v15, 0x0

    :cond_7
    move-object/from16 v5, p0

    if-nez v15, :cond_b

    new-instance v4, Lf84/bw;

    new-instance v15, Lf60/fq;

    instance-of v0, v3, Ld27/d;

    if-nez v0, :cond_8

    sget-object v16, Lf60/fk;->CM:Lf60/fk;

    goto :goto_2

    :cond_8
    check-cast v3, Ld27/d;

    invoke-static {v3}, Lf07/bv;->BH(Ld27/d;)Z

    move-result v0

    if-eqz v0, :cond_9

    sget-object v16, Lf60/fk;->CG:Lf60/fk;

    goto :goto_2

    :cond_9
    invoke-static {v3}, Lcom/anthropic/claude/conversation/channel/f;->D8(Ld27/d;)Lf60/fk;

    move-result-object v16

    :goto_2
    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x1fe

    invoke-direct/range {v15 .. v25}, Lf60/fq;-><init>(Lf60/fk;Ljava/lang/String;Lf60/hr;ZZZLf60/hs;Ljava/lang/String;ZI)V

    invoke-direct {v4, v15}, Lf84/bw;-><init>(Lf60/fq;)V

    const/4 v3, 0x0

    if-nez v30, :cond_a

    iget-object v0, v9, Lp70/b7;->CF:Ljava/lang/Object;

    if-nez v0, :cond_a

    const/4 v3, 0x1

    :cond_a
    iput-object v7, v8, Lf33/k5;->CG:Ljava/lang/String;

    iput-object v7, v8, Lf33/k5;->CM:Ljava/lang/Object;

    iput-object v7, v8, Lf33/k5;->CH:Ljava/lang/String;

    iput-object v7, v8, Lf33/k5;->CJ:Lp70/b7;

    iput-object v7, v8, Lf33/k5;->CN:Ljava/lang/Object;

    iput-object v7, v8, Lf33/k5;->CP:Ljava/lang/Object;

    iput-object v7, v8, Lf33/k5;->JX:Ljava/lang/Object;

    iput-object v7, v8, Lf33/k5;->JZ:Ljava/lang/Object;

    iput-object v7, v8, Lf33/k5;->K0:Ljava/lang/Object;

    iput-object v7, v8, Lf33/k5;->K1:Ljava/lang/Object;

    iput-object v7, v8, Lf33/k5;->K2:Ljava/lang/Object;

    iput-object v7, v8, Lf33/k5;->K3:Ljava/lang/Object;

    const/4 v0, 0x2

    iput-byte v0, v8, Lf33/k5;->CL:B

    new-instance v0, Ld98/n9;

    const/16 v1, 0x1c

    invoke-direct {v0, v8, v1}, Ld98/n9;-><init>(Lp58/f;B)V

    invoke-static {v5, v14, v4, v3, v0}, Lcom/anthropic/claude/conversation/channel/f;->DG(Lcom/anthropic/claude/conversation/channel/f;Ljava/lang/String;Lf84/bw;ZLd98/n9;)Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v1, v33

    if-ne v0, v1, :cond_19

    goto/16 :goto_7

    :cond_b
    iget-object v0, v15, Lj18/bk0;->B:Ljava/util/List;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :cond_c
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    const/4 v3, 0x0

    if-eqz v0, :cond_d

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v0, v3

    check-cast v0, Lj18/bj9;

    iget-object v0, v0, Lj18/bj9;->JX:Ljava/lang/String;

    invoke-static {v0, v13}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_c

    :cond_d
    check-cast v3, Lj18/bj9;

    iget-object v0, v11, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Long;

    if-nez v0, :cond_e

    const/4 v0, 0x0

    if-eqz v3, :cond_e

    iget-wide v1, v3, Lj18/bj9;->K7:J

    new-instance v0, Ljava/lang/Long;

    invoke-direct {v0, v1, v2}, Ljava/lang/Long;-><init>(J)V

    :cond_e
    iput-object v0, v11, Lp70/b7;->CF:Ljava/lang/Object;

    iget-object v0, v5, Lcom/anthropic/claude/conversation/channel/f;->K2:Lb05/b6;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, v15, Lj18/bk0;->B:Ljava/util/List;

    new-instance v25, Ljava/util/ArrayList;

    invoke-direct/range {v25 .. v25}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :cond_f
    :goto_3
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_11

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj18/bj9;

    iget-object v1, v0, Lj18/bj9;->K5:Lp80/n;

    iget-object v0, v0, Lj18/bj9;->JX:Ljava/lang/String;

    invoke-static {v0, v13}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_10

    const/4 v1, 0x0

    :cond_10
    if-eqz v1, :cond_f

    move-object/from16 v0, v25

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_11
    invoke-virtual/range {v25 .. v25}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    move-object v3, v6

    if-nez v0, :cond_15

    if-nez v6, :cond_12

    new-instance v3, Ll79/k;

    invoke-static/range {v25 .. v25}, Lp52/b2;->CT(Ljava/lang/Iterable;)Ljava/lang/Comparable;

    move-result-object v0

    check-cast v0, Lp80/n;

    invoke-static/range {v25 .. v25}, Lp52/b2;->CL(Ljava/lang/Iterable;)Ljava/lang/Comparable;

    move-result-object v1

    check-cast v1, Lp80/n;

    const/16 v2, 0xa

    invoke-direct {v3, v0, v1, v7, v2}, Ll79/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;ZB)V

    goto :goto_4

    :cond_12
    invoke-static/range {v25 .. v25}, Lp52/b2;->CT(Ljava/lang/Iterable;)Ljava/lang/Comparable;

    move-result-object v4

    check-cast v4, Lp80/n;

    invoke-static/range {v25 .. v25}, Lp52/b2;->CL(Ljava/lang/Iterable;)Ljava/lang/Comparable;

    move-result-object v5

    check-cast v5, Lp80/n;

    iget-object v2, v6, Ll79/k;->CH:Ljava/lang/Object;

    check-cast v2, Lp80/n;

    invoke-virtual {v5, v2}, Lp80/n;->B(Lp80/n;)I

    move-result v3

    iget-object v1, v6, Ll79/k;->CJ:Ljava/lang/Object;

    check-cast v1, Lp80/n;

    const/16 v0, 0xa

    if-gtz v3, :cond_13

    new-instance v3, Ll79/k;

    invoke-direct {v3, v4, v1, v7, v0}, Ll79/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;ZB)V

    goto :goto_4

    :cond_13
    invoke-virtual {v4, v1}, Lp80/n;->B(Lp80/n;)I

    move-result v1

    const/4 v3, 0x0

    if-ltz v1, :cond_14

    new-instance v3, Ll79/k;

    const/4 v1, 0x1

    invoke-direct {v3, v2, v5, v1, v0}, Ll79/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;ZB)V

    :cond_14
    :goto_4
    if-nez v3, :cond_15

    iput-object v7, v8, Lf33/k5;->CG:Ljava/lang/String;

    iput-object v7, v8, Lf33/k5;->CM:Ljava/lang/Object;

    iput-object v7, v8, Lf33/k5;->CH:Ljava/lang/String;

    iput-object v7, v8, Lf33/k5;->CJ:Lp70/b7;

    iput-object v7, v8, Lf33/k5;->CN:Ljava/lang/Object;

    iput-object v7, v8, Lf33/k5;->CP:Ljava/lang/Object;

    iput-object v7, v8, Lf33/k5;->JX:Ljava/lang/Object;

    iput-object v7, v8, Lf33/k5;->JZ:Ljava/lang/Object;

    iput-object v7, v8, Lf33/k5;->K0:Ljava/lang/Object;

    iput-object v7, v8, Lf33/k5;->K1:Ljava/lang/Object;

    iput-object v7, v8, Lf33/k5;->K2:Ljava/lang/Object;

    iput-object v7, v8, Lf33/k5;->K3:Ljava/lang/Object;

    const/4 v0, 0x3

    iput-byte v0, v8, Lf33/k5;->CL:B

    new-instance v0, Ld98/n9;

    const/16 v1, 0x1c

    invoke-direct {v0, v8, v1}, Ld98/n9;-><init>(Lp58/f;B)V

    move-object/from16 v1, p0

    invoke-static {v1, v14, v7, v7, v0}, Lcom/anthropic/claude/conversation/channel/f;->DG(Lcom/anthropic/claude/conversation/channel/f;Ljava/lang/String;Lf84/bw;ZLd98/n9;)Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v1, v33

    if-ne v0, v1, :cond_19

    goto/16 :goto_7

    :cond_15
    new-instance v4, Lp70/b2;

    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    iput-boolean v0, v4, Lp70/b2;->CF:Z

    new-instance v16, Lf84/cf;

    move-object/from16 v17, v4

    move-object/from16 v18, v9

    move-object/from16 v19, v12

    move-object/from16 v20, p0

    move-object/from16 v21, v13

    move-object/from16 v22, v6

    move-object/from16 v26, v14

    move-object/from16 v27, v15

    move-object/from16 v28, v11

    move-object/from16 v29, v10

    move-object/from16 v32, v3

    invoke-direct/range {v16 .. v32}, Lf84/cf;-><init>(Lp70/b2;Lp70/b7;Lp70/b5;Lcom/anthropic/claude/conversation/channel/f;Ljava/lang/String;Ll79/k;Lp70/b5;Lp70/b5;Ljava/util/ArrayList;Ljava/lang/String;Lj18/bk0;Lp70/b7;Lp70/b2;Ljava/lang/Long;Lp83/l;Ll79/k;)V

    iput-object v13, v8, Lf33/k5;->CG:Ljava/lang/String;

    move-object/from16 v0, v30

    iput-object v0, v8, Lf33/k5;->CM:Ljava/lang/Object;

    iput-object v14, v8, Lf33/k5;->CH:Ljava/lang/String;

    iput-object v9, v8, Lf33/k5;->CJ:Lp70/b7;

    iput-object v11, v8, Lf33/k5;->CN:Ljava/lang/Object;

    iput-object v12, v8, Lf33/k5;->CP:Ljava/lang/Object;

    move-object/from16 v0, v23

    iput-object v0, v8, Lf33/k5;->JX:Ljava/lang/Object;

    move-object/from16 v0, v24

    iput-object v0, v8, Lf33/k5;->JZ:Ljava/lang/Object;

    iput-object v6, v8, Lf33/k5;->K0:Ljava/lang/Object;

    iput-object v10, v8, Lf33/k5;->K1:Ljava/lang/Object;

    iput-object v7, v8, Lf33/k5;->K2:Ljava/lang/Object;

    iput-object v15, v8, Lf33/k5;->K3:Ljava/lang/Object;

    iput-object v3, v8, Lf33/k5;->K4:Ljava/lang/Object;

    iput-object v4, v8, Lf33/k5;->K5:Ljava/lang/Object;

    const/4 v0, 0x4

    iput-byte v0, v8, Lf33/k5;->CL:B

    move-object/from16 v0, p0

    iget-object v0, v0, Lcom/anthropic/claude/conversation/channel/f;->KF:Lg04/b2;

    move-object/from16 v1, v16

    invoke-virtual {v0, v1, v8}, Lg04/b2;->G(Lp69/g;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v1, v33

    if-eq v0, v1, :cond_17

    :goto_5
    iget-boolean v0, v4, Lp70/b2;->CF:Z

    if-eqz v0, :cond_16

    iget-object v0, v15, Lj18/bk0;->C:Ljava/lang/String;

    iput-object v0, v9, Lp70/b7;->CF:Ljava/lang/Object;

    goto :goto_6

    :cond_16
    move-object v3, v6

    :goto_6
    iget-boolean v0, v10, Lp70/b2;->CF:Z

    move-object v6, v3

    if-eqz v0, :cond_4

    iget v0, v12, Lp70/b5;->CF:I

    const/16 v1, 0x32

    if-ne v0, v1, :cond_4

    iput-object v13, v8, Lf33/k5;->CG:Ljava/lang/String;

    move-object/from16 v0, v30

    iput-object v0, v8, Lf33/k5;->CM:Ljava/lang/Object;

    iput-object v14, v8, Lf33/k5;->CH:Ljava/lang/String;

    iput-object v9, v8, Lf33/k5;->CJ:Lp70/b7;

    iput-object v11, v8, Lf33/k5;->CN:Ljava/lang/Object;

    iput-object v12, v8, Lf33/k5;->CP:Ljava/lang/Object;

    move-object/from16 v0, v23

    iput-object v0, v8, Lf33/k5;->JX:Ljava/lang/Object;

    move-object/from16 v0, v24

    iput-object v0, v8, Lf33/k5;->JZ:Ljava/lang/Object;

    iput-object v3, v8, Lf33/k5;->K0:Ljava/lang/Object;

    iput-object v10, v8, Lf33/k5;->K1:Ljava/lang/Object;

    iput-object v7, v8, Lf33/k5;->K2:Ljava/lang/Object;

    iput-object v7, v8, Lf33/k5;->K3:Ljava/lang/Object;

    iput-object v7, v8, Lf33/k5;->K4:Ljava/lang/Object;

    iput-object v7, v8, Lf33/k5;->K5:Ljava/lang/Object;

    const/4 v0, 0x5

    iput-byte v0, v8, Lf33/k5;->CL:B

    sget-wide v0, Lcom/anthropic/claude/conversation/channel/f;->L1:J

    invoke-static {v0, v1, v8}, Lp90/b9;->W(JLp58/f;)Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v1, v33

    if-ne v0, v1, :cond_18

    :cond_17
    :goto_7
    return-object v33

    :cond_18
    :goto_8
    move-object v6, v3

    goto/16 :goto_0

    :cond_19
    return-object v34
.end method

.method public final DJ(Lf84/dl;)V
    .locals 82

    move-object/from16 v11, p1

    iget-object v0, v11, Lf84/dl;->B5:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lp83/n;

    invoke-virtual/range {p1 .. p1}, Lf84/dl;->FR()Lp83/l;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object v1

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v0, v1}, Lp83/n;->D2(Ljava/util/Collection;)Lp83/n;

    move-result-object v0

    iget-object v4, v11, Lf84/dl;->B5:Lh9/cj;

    invoke-virtual {v4, v0}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    iget-object v0, v11, Lf84/dl;->B:Lg04/f;

    move-object/from16 v77, v0

    invoke-virtual {v0}, Lg04/f;->C1()Lf88/dx;

    move-result-object v0

    const/4 v3, 0x0

    if-eqz v0, :cond_0

    iget-object v0, v0, Lf88/dx;->B:Lp83/l;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v3

    check-cast v3, Lp83/c;

    :cond_0
    sget-object v73, Lp52/b9;->CF:Lp52/b9;

    if-nez v3, :cond_1

    move-object/from16 v3, v73

    :cond_1
    check-cast v3, Ljava/lang/Iterable;

    new-instance v13, Ljava/util/ArrayList;

    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :cond_2
    :goto_0
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v0, v3

    check-cast v0, Lf88/k3;

    invoke-virtual {v4}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lp83/n;

    iget-object v0, v0, Lf88/k3;->B:Ljava/lang/String;

    new-instance v2, Lk32/d5;

    invoke-direct {v2, v0}, Lk32/d5;-><init>(Ljava/lang/String;)V

    invoke-interface {v1, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-virtual {v13, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_3
    move-object/from16 v14, p0

    iget-object v12, v14, Lcom/anthropic/claude/conversation/channel/f;->K8:Ll88/cr;

    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual/range {p1 .. p1}, Lf84/dl;->FR()Lp83/l;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v3

    iget-object v0, v14, Lcom/anthropic/claude/conversation/channel/f;->K3:Ld54/tr;

    if-eqz v0, :cond_4

    iget-boolean v0, v0, Ld54/tr;->C:Z

    const/4 v1, 0x1

    const/16 v79, 0x1

    if-eq v0, v1, :cond_5

    :cond_4
    const/16 v79, 0x0

    :cond_5
    invoke-virtual/range {p1 .. p1}, Lf84/dl;->FJ()Lp83/n;

    move-result-object v80

    invoke-virtual/range {p1 .. p1}, Lf84/dl;->G1()Lf84/ds;

    move-result-object v0

    iget-object v0, v0, Lf84/ds;->H:Lp83/l;

    move-object/from16 v81, v0

    sget-object v0, Lf84/dq;->B:Lp55/b;

    new-instance v74, Ljava/util/ArrayList;

    invoke-interface {v3}, Ljava/util/Collection;->size()I

    move-result v0

    move-object/from16 v1, v74

    invoke-direct {v1, v0}, Ljava/util/ArrayList;-><init>(I)V

    check-cast v3, Ljava/lang/Iterable;

    const/16 v0, 0xa

    invoke-static {v3, v0}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v0

    invoke-static {v0}, Lp52/bl;->B7(I)I

    move-result v0

    const/16 v1, 0x10

    if-ge v0, v1, :cond_6

    move v0, v1

    :cond_6
    new-instance v75, Ljava/util/LinkedHashMap;

    move-object/from16 v2, v75

    invoke-direct {v2, v0}, Ljava/util/LinkedHashMap;-><init>(I)V

    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :goto_1
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_7

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Lj18/bj9;

    iget-object v1, v1, Lj18/bj9;->JX:Ljava/lang/String;

    invoke-interface {v2, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    :cond_7
    new-instance v76, Ljava/util/ArrayList;

    invoke-direct/range {v76 .. v76}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v78

    :cond_8
    :goto_2
    invoke-interface/range {v78 .. v78}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v36, 0x0

    const/16 v37, 0x0

    const/16 v38, 0x0

    const/16 v40, 0x0

    const/16 v41, 0x0

    const/16 v42, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    const/16 v46, 0x0

    if-eqz v0, :cond_43

    invoke-interface/range {v78 .. v78}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lj18/bj9;

    iget-object v7, v9, Lj18/bj9;->K1:Lj18/b97;

    iget-object v0, v9, Lj18/bj9;->K4:Ljava/util/List;

    move-object/from16 v49, v0

    iget-object v8, v9, Lj18/bj9;->K2:Lj18/bc8;

    instance-of v0, v7, Lj18/b95;

    move/from16 v39, v0

    const/4 v0, 0x0

    if-eqz v39, :cond_9

    move-object v0, v7

    check-cast v0, Lj18/b95;

    :cond_9
    iget-object v1, v14, Lcom/anthropic/claude/conversation/channel/f;->CJ:Ljava/lang/String;

    move-object/from16 v50, v1

    if-eqz v0, :cond_a

    iget-object v0, v0, Lj18/b95;->B:Ljava/lang/String;

    invoke-static {v0, v1}, Lf89/t;->BR(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    const/4 v1, 0x1

    const/16 v47, 0x1

    if-eq v0, v1, :cond_b

    :cond_a
    const/16 v47, 0x0

    :cond_b
    iget-object v0, v14, Lcom/anthropic/claude/conversation/channel/f;->K4:Lb09/b;

    move-object/from16 v48, v0

    if-eqz v0, :cond_c

    if-eqz v79, :cond_c

    if-nez v47, :cond_c

    invoke-static {v9}, Lf85/g;->C(Lj18/bj9;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    const/16 v51, 0x1

    if-eqz v0, :cond_d

    :cond_c
    const/16 v51, 0x0

    :cond_d
    const/16 v35, 0x0

    if-eqz v48, :cond_17

    if-eqz v39, :cond_17

    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    invoke-interface/range {v49 .. v49}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v52

    :cond_e
    :goto_3
    invoke-interface/range {v52 .. v52}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_12

    invoke-interface/range {v52 .. v52}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lj18/d09;

    iget-object v0, v10, Lj18/d09;->B:Ljava/lang/String;

    invoke-static {v0}, Lj78/cf;->BS(Ljava/lang/String;)Z

    move-result v0

    const/4 v15, 0x0

    if-eqz v0, :cond_11

    iget-object v0, v10, Lj18/d09;->B:Ljava/lang/String;

    move-object/from16 v16, v0

    iget-object v0, v10, Lj18/d09;->C:Ljava/lang/String;

    invoke-static {v0}, Lf85/g;->D(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v17

    invoke-static/range {v17 .. v17}, Lg25/b4;->B(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, v10, Lj18/d09;->JX:Ljava/lang/String;

    invoke-static {v0, v1}, Lf85/g;->B(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_10

    iget-object v1, v10, Lj18/d09;->JZ:Ljava/lang/Long;

    move-object/from16 v19, v1

    const-string v1, "pptx"

    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_f

    const/16 v19, 0x0

    :cond_f
    new-instance v15, Lc84/cl;

    const/16 v18, 0x0

    const/16 v20, 0x0

    const/16 v26, 0x0

    const v31, 0x7ffdc

    invoke-direct/range {v15 .. v31}, Lc84/cl;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Lc84/cc;Lc84/ck;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lc84/c1;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    goto :goto_4

    :cond_10
    new-instance v0, Lc84/cc;

    move-object/from16 v1, v48

    iget-object v1, v1, Lb09/b;->CG:Ljava/lang/String;

    iget-object v2, v10, Lj18/d09;->B:Ljava/lang/String;

    const-string v3, "/files/"

    const-string v4, "/preview"

    const-string v5, "/api/"

    invoke-static {v5, v1, v3, v2, v4}, Ld98/fq;->B5(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, v10, Lj18/d09;->F:Ljava/lang/Integer;

    iget-object v3, v10, Lj18/d09;->G:Ljava/lang/Integer;

    const/4 v4, 0x0

    const/16 v5, 0x8

    invoke-direct/range {v0 .. v5}, Lc84/cc;-><init>(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;I)V

    new-instance v15, Lc84/cs;

    iget-object v1, v10, Lj18/d09;->JZ:Ljava/lang/Long;

    move-object/from16 v18, v0

    move-object/from16 v19, v0

    move-object/from16 v20, v1

    const v26, 0xff70

    invoke-direct/range {v15 .. v26}, Lc84/cs;-><init>(Ljava/lang/String;Ljava/lang/String;Lc84/cc;Lc84/cc;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    :cond_11
    :goto_4
    if-eqz v15, :cond_e

    invoke-virtual {v6, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_12
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    move-result v5

    const/4 v4, 0x0

    :cond_13
    :goto_5
    if-ge v4, v5, :cond_15

    invoke-virtual {v6, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    add-int/lit8 v4, v4, 0x1

    move-object v1, v0

    check-cast v1, Lc84/cq;

    if-eqz v51, :cond_14

    instance-of v1, v1, Lc84/cs;

    if-nez v1, :cond_13

    :cond_14
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_5

    :cond_15
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_16

    const/4 v3, 0x0

    :cond_16
    if-eqz v3, :cond_17

    invoke-static {v3}, Lp83/b;->D(Ljava/lang/Iterable;)Lp83/f;

    move-result-object v35

    :cond_17
    iget-object v10, v9, Lj18/bj9;->JX:Ljava/lang/String;

    instance-of v4, v8, Lj18/bb0;

    const/4 v15, 0x0

    if-nez v4, :cond_42

    const-string v16, ""

    const/4 v2, 0x0

    if-nez v4, :cond_2f

    invoke-static {v9}, Lf84/dq;->D(Lj18/bj9;)Ljava/lang/String;

    move-result-object v3

    new-instance v5, Lf14/c3;

    invoke-direct {v5, v11, v15}, Lf14/c3;-><init>(Lf84/dl;B)V

    instance-of v0, v8, Lj18/bc7;

    const/4 v6, 0x1

    if-eqz v0, :cond_1a

    move-object v0, v8

    check-cast v0, Lj18/bc7;

    iget-object v3, v0, Lj18/bc7;->G:Ljava/lang/String;

    if-eqz v3, :cond_19

    invoke-static {v3}, Lp79/x;->D1(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_18

    const/4 v3, 0x0

    :cond_18
    if-nez v3, :cond_24

    :cond_19
    iget-object v0, v12, Ll88/cr;->CM:Ljava/lang/Object;

    check-cast v0, Ld55/ls;

    invoke-virtual {v0}, Ld55/ls;->invoke()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    goto/16 :goto_9

    :cond_1a
    instance-of v0, v8, Lj18/b99;

    if-eqz v0, :cond_21

    move-object v0, v8

    check-cast v0, Lj18/b99;

    iget-object v4, v0, Lj18/b99;->B:Lj18/b92;

    instance-of v0, v4, Lj18/b76;

    if-eqz v0, :cond_1b

    check-cast v4, Lj18/b76;

    goto :goto_6

    :cond_1b
    const/4 v4, 0x0

    :goto_6
    if-eqz v4, :cond_24

    invoke-virtual {v4}, Lj18/b76;->B42()Z

    move-result v0

    if-eqz v0, :cond_1c

    iget-boolean v0, v4, Lj18/b76;->L:Z

    if-nez v0, :cond_1c

    iget-object v0, v4, Lj18/b76;->C:Ljava/lang/String;

    new-instance v1, Lj18/h9;

    invoke-direct {v1, v0}, Lj18/h9;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v1}, Lf14/c3;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_1c

    const/4 v4, 0x0

    :cond_1c
    if-eqz v4, :cond_24

    iget-object v0, v4, Lj18/b76;->C:Ljava/lang/String;

    new-instance v1, Lj18/h9;

    invoke-direct {v1, v0}, Lj18/h9;-><init>(Ljava/lang/String;)V

    iget-object v0, v1, Lj18/h9;->B:Ljava/lang/String;

    invoke-virtual/range {p1 .. p1}, Lf84/dl;->FR()Lp83/l;

    move-result-object v1

    invoke-static {v1, v0}, Ld98/fq;->H(Lp83/l;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj18/bj9;

    if-eqz v0, :cond_1d

    iget-object v0, v0, Lj18/bj9;->K2:Lj18/bc8;

    goto :goto_7

    :cond_1d
    const/4 v0, 0x0

    :goto_7
    instance-of v1, v0, Lj18/b99;

    nop

    if-eqz v1, :cond_1e

    check-cast v0, Lj18/b99;

    goto :goto_8

    :cond_1e
    const/4 v0, 0x0

    :goto_8
    const/4 v1, 0x0

    if-eqz v0, :cond_1f

    iget-object v1, v0, Lj18/b99;->B:Lj18/b92;

    :cond_1f
    instance-of v0, v1, Lj18/b77;

    if-ne v0, v6, :cond_24

    :cond_20
    const/4 v3, 0x0

    goto :goto_9

    :cond_21
    instance-of v0, v8, Lj18/bc6;

    if-eqz v0, :cond_23

    move-object v4, v8

    check-cast v4, Lj18/bc6;

    iget-object v0, v12, Ll88/cr;->CJ:Ljava/lang/Object;

    check-cast v0, Lf14/x;

    sget-object v1, Lf14/x;->CF:Lf14/x;

    const/4 v5, 0x1

    if-eq v0, v1, :cond_22

    const/4 v5, 0x0

    :cond_22
    invoke-static {v9, v4, v5}, Li93/b5;->BN(Lj18/bj9;Lj18/bc6;Z)Z

    move-result v0

    if-nez v0, :cond_20

    goto :goto_9

    :cond_23
    instance-of v0, v8, Lj18/bc4;

    if-nez v0, :cond_24

    instance-of v0, v8, Lj18/bb1;

    if-nez v0, :cond_24

    instance-of v0, v8, Lj18/bb8;

    if-nez v0, :cond_24

    instance-of v0, v8, Lj18/bc5;

    if-nez v0, :cond_24

    instance-of v0, v8, Lj18/bc1;

    if-nez v0, :cond_24

    instance-of v0, v8, Lj18/bb6;

    if-nez v0, :cond_24

    if-nez v4, :cond_24

    instance-of v0, v8, Lj18/bc0;

    if-nez v0, :cond_24

    instance-of v0, v8, Lj18/bb4;

    if-nez v0, :cond_24

    instance-of v0, v8, Lj18/bb2;

    if-nez v0, :cond_24

    sget-object v0, Lj18/bc3;->CH:Lj18/bc3;

    invoke-static {v8, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_24

    instance-of v0, v8, Lj18/bb3;

    if-nez v0, :cond_24

    instance-of v0, v8, Lj18/bc2;

    if-nez v0, :cond_24

    invoke-static {}, Lo80/k;->X()V

    return-void

    :cond_24
    :goto_9
    move-object/from16 v4, v73

    if-eqz v3, :cond_25

    invoke-static {v3}, Lp79/x;->D1(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_27

    :cond_25
    instance-of v0, v8, Lj18/bc4;

    if-eqz v0, :cond_27

    iget-object v0, v12, Ll88/cr;->CK:Ljava/lang/Object;

    check-cast v0, Lf09/v;

    invoke-virtual {v0}, Lf09/v;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_27

    iget-object v0, v12, Ll88/cr;->CL:Ljava/lang/Object;

    check-cast v0, Lp51/p;

    invoke-virtual {v0}, Lp51/p;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lk32/c;

    iget-object v5, v0, Lk32/c;->B:Ljava/lang/String;

    sget-object v0, Lf85/g;->B:Ljava/util/Set;

    iget-object v0, v9, Lj18/bj9;->K1:Lj18/b97;

    instance-of v1, v0, Lj18/b95;

    if-eqz v1, :cond_26

    check-cast v0, Lj18/b95;

    goto :goto_a

    :cond_26
    const/4 v0, 0x0

    :goto_a
    if-eqz v0, :cond_27

    iget-object v0, v0, Lj18/b95;->B:Ljava/lang/String;

    invoke-static {v0, v5}, Lf89/t;->BR(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    xor-int/2addr v0, v6

    if-ne v0, v6, :cond_27

    invoke-static {v9}, Lf85/g;->C(Lj18/bj9;)Ljava/util/List;

    move-result-object v4

    :cond_27
    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v1

    invoke-interface/range {v49 .. v49}, Ljava/util/List;->size()I

    move-result v5

    move-object/from16 v0, v73

    if-ne v1, v5, :cond_2a

    new-instance v5, Ljava/util/ArrayList;

    const/16 v0, 0xa

    invoke-static {v4, v0}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v0

    invoke-direct {v5, v0}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v17

    :goto_b
    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_28

    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj18/d09;

    iget-object v0, v0, Lj18/d09;->C:Ljava/lang/String;

    invoke-virtual {v5, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_b

    :cond_28
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    move-result v6

    const/4 v4, 0x0

    :cond_29
    :goto_c
    if-ge v4, v6, :cond_2a

    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    add-int/lit8 v4, v4, 0x1

    move-object/from16 v17, v1

    check-cast v17, Ljava/lang/String;

    invoke-static/range {v17 .. v17}, Lp79/x;->D1(Ljava/lang/CharSequence;)Z

    move-result v17

    if-nez v17, :cond_29

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_c

    :cond_2a
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_2b

    new-instance v4, Lf09/c6;

    const/4 v1, 0x7

    invoke-direct {v4, v1}, Lf09/c6;-><init>(B)V

    const-string v1, " "

    const/4 v3, 0x0

    const/16 v5, 0x1e

    invoke-static/range {v0 .. v5}, Lp52/b2;->C9(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lp69/g;I)Ljava/lang/String;

    move-result-object v3

    :cond_2b
    if-eqz v3, :cond_2d

    invoke-static {v3}, Lp79/x;->D1(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_2c

    const/4 v3, 0x0

    :cond_2c
    if-eqz v3, :cond_2d

    move-object/from16 v16, v3

    goto :goto_d

    :cond_2d
    if-nez v35, :cond_2e

    if-eqz v51, :cond_42

    :cond_2e
    instance-of v0, v8, Lj18/bc4;

    if-eqz v0, :cond_42

    :cond_2f
    :goto_d
    iget-object v0, v9, Lj18/bj9;->KM:Ljava/util/List;

    new-instance v5, Ljava/util/ArrayList;

    const/16 v1, 0xa

    invoke-static {v0, v1}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {v5, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v17

    :goto_e
    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_30

    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lj18/bj1;

    new-instance v1, Lf88/jv;

    iget-object v3, v0, Lj18/bj1;->B:Ljava/lang/String;

    iget-object v0, v0, Lj18/bj1;->C:Ljava/lang/String;

    invoke-direct {v1, v3, v0}, Lf88/jv;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v5, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_e

    :cond_30
    const-string v0, "#0"

    invoke-virtual {v10, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v9}, Li90/l;->M(Lj18/bj9;)Z

    move-result v6

    move-object v1, v10

    move-object/from16 v3, v16

    const/4 v4, 0x1

    invoke-static/range {v0 .. v6}, Lf88/v5;->B(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ZLjava/util/List;Z)Lf88/v;

    move-result-object v0

    move-object/from16 v1, v74

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    if-eqz v39, :cond_31

    sget-object v18, Lc84/d0;->CF:Lc84/d0;

    goto :goto_f

    :cond_31
    sget-object v18, Lc84/d0;->CG:Lc84/d0;

    :goto_f
    iget-object v0, v9, Lj18/bj9;->K5:Lp80/n;

    invoke-virtual {v0}, Lp80/n;->K()J

    move-result-wide v16

    if-eqz v39, :cond_32

    iget-object v0, v9, Lj18/bj9;->K6:Lp80/n;

    const/16 v63, 0x1

    if-nez v0, :cond_33

    :cond_32
    const/16 v63, 0x0

    :cond_33
    iget-object v0, v9, Lj18/bj9;->KJ:Ljava/lang/String;

    if-eqz v0, :cond_37

    if-nez v47, :cond_34

    const/4 v0, 0x0

    :cond_34
    if-eqz v0, :cond_37

    new-instance v4, Lk32/d5;

    invoke-direct {v4, v0}, Lk32/d5;-><init>(Ljava/lang/String;)V

    iget-object v0, v4, Lk32/d5;->B:Ljava/lang/String;

    invoke-static {v0, v10}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_35

    const/4 v4, 0x0

    :cond_35
    const/4 v3, 0x0

    if-eqz v4, :cond_36

    iget-object v3, v4, Lk32/d5;->B:Ljava/lang/String;

    :cond_36
    if-nez v3, :cond_39

    :cond_37
    move-object/from16 v0, v81

    invoke-static {v0, v10}, Ld98/fq;->H(Lp83/l;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Lk32/d5;

    if-eqz v39, :cond_38

    const/4 v0, 0x0

    :cond_38
    check-cast v0, Lk32/d5;

    const/4 v3, 0x0

    if-eqz v0, :cond_39

    iget-object v3, v0, Lk32/d5;->B:Ljava/lang/String;

    :cond_39
    xor-int/lit8 v55, v39, 0x1

    invoke-virtual {v9}, Lj18/bj9;->B57()Z

    move-result v0

    const/16 v56, 0x0

    if-nez v0, :cond_3a

    new-instance v56, Lf88/k8;

    iget-object v0, v9, Lj18/bj9;->JZ:Ljava/lang/String;

    move-object/from16 v1, v56

    invoke-direct {v1, v0, v15}, Lf88/k8;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    :cond_3a
    new-instance v0, Lk32/d5;

    invoke-direct {v0, v10}, Lk32/d5;-><init>(Ljava/lang/String;)V

    move-object/from16 v1, v80

    invoke-interface {v1, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3b

    move-object/from16 v0, v75

    invoke-static {v9, v0}, Lf84/dq;->C(Lj18/bj9;Ljava/util/LinkedHashMap;)Z

    move-result v0

    const/16 v57, 0x0

    if-eqz v0, :cond_3c

    :cond_3b
    const/16 v57, 0x1

    :cond_3c
    invoke-static {v9}, Lf84/dq;->B(Lj18/bj9;)Z

    move-result v61

    iget-boolean v0, v9, Lj18/bj9;->LH:Z

    move/from16 v62, v0

    if-eqz v39, :cond_3d

    check-cast v7, Lj18/b95;

    goto :goto_10

    :cond_3d
    const/4 v7, 0x0

    :goto_10
    const/16 v64, 0x0

    if-eqz v7, :cond_41

    iget-object v0, v7, Lj18/b95;->B:Ljava/lang/String;

    new-instance v4, Lk32/c;

    invoke-direct {v4, v0}, Lk32/c;-><init>(Ljava/lang/String;)V

    if-nez v47, :cond_3e

    invoke-static/range {v50 .. v50}, Lp79/x;->D1(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_3f

    :cond_3e
    const/4 v4, 0x0

    :cond_3f
    const/4 v0, 0x0

    if-eqz v4, :cond_40

    iget-object v0, v4, Lk32/c;->B:Ljava/lang/String;

    :cond_40
    if-eqz v0, :cond_41

    new-instance v1, Lk32/c;

    invoke-direct {v1, v0}, Lk32/c;-><init>(Ljava/lang/String;)V

    iget-object v0, v1, Lk32/c;->B:Ljava/lang/String;

    invoke-static {v0}, Lf89/t;->M(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v64

    :cond_41
    new-instance v15, Lf88/k3;

    invoke-static/range {v16 .. v17}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v23

    move-object/from16 v16, v10

    move-object/from16 v39, v3

    const/16 v17, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v26, 0x0

    const/16 v31, 0x0

    const/16 v47, 0x0

    const/16 v48, 0x0

    const/16 v49, 0x0

    const/16 v50, 0x0

    const/16 v51, 0x0

    const/16 v52, 0x0

    const/16 v53, 0x0

    const/16 v54, 0x0

    const/16 v58, 0x0

    const/16 v59, 0x0

    const/16 v60, 0x0

    const/16 v65, 0x0

    const/16 v66, 0x0

    const/16 v67, 0x0

    const/16 v68, 0x0

    const/16 v69, 0x0

    const/16 v70, 0x0

    const v71, -0x1100090

    const v72, 0x7fa9f8ff

    invoke-direct/range {v15 .. v72}, Lf88/k3;-><init>(Ljava/lang/String;Ljava/lang/String;Lc84/d0;IZZLc84/g3;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Lc84/cd;Ljava/lang/Boolean;ZZLf88/km;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lp83/f;Lp83/f;Lp83/f;Lp83/f;Lc84/p;Ljava/lang/String;Lf88/tg;Lf88/tx;ZLp83/f;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Lc84/fk;ZLp83/f;ZLf88/tk;Lf88/pk;Lp83/f;ZLf88/k8;ZLp83/f;ZZZZZLjava/lang/String;Ljava/lang/String;Lp83/f;ZZLjava/util/List;ZII)V

    :cond_42
    if-eqz v15, :cond_8

    move-object/from16 v0, v76

    invoke-virtual {v0, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_2

    :cond_43
    move-object/from16 v0, v76

    invoke-static {v13, v0}, Lp52/b2;->CZ(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/ArrayList;

    move-result-object v3

    new-instance v8, Ljava/util/ArrayList;

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v0

    invoke-direct {v8, v0}, Ljava/util/ArrayList;-><init>(I)V

    new-instance v0, Lf84/cl;

    const/4 v1, 0x5

    invoke-direct {v0, v1}, Lf84/cl;-><init>(B)V

    new-instance v1, Lf84/cl;

    const/4 v2, 0x6

    invoke-direct {v1, v2}, Lf84/cl;-><init>(B)V

    const/4 v2, 0x2

    new-array v2, v2, [Lp69/g;

    aput-object v0, v2, v21

    const/4 v0, 0x1

    aput-object v1, v2, v0

    invoke-static {v2}, Lp55/c;->B([Lp69/g;)Lp55/b;

    move-result-object v0

    invoke-static {v3, v0}, Lp52/b2;->DD(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v49

    :goto_11
    invoke-interface/range {v49 .. v49}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_46

    invoke-interface/range {v49 .. v49}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Lf88/k3;

    invoke-static {v8}, Lp52/b2;->CF(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lf88/k3;

    const/16 v17, 0x0

    if-eqz v0, :cond_44

    iget-object v0, v0, Lf88/k3;->B:Ljava/lang/String;

    move-object/from16 v17, v0

    :cond_44
    iget-object v0, v15, Lf88/k3;->K:Ljava/lang/Long;

    const-wide v1, 0x19b76daa800L

    if-eqz v0, :cond_45

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v1

    :cond_45
    const-wide v3, 0x19b76daa800L

    sub-long/2addr v1, v3

    const-wide/16 v3, 0x64

    div-long/2addr v1, v3

    long-to-int v0, v1

    move/from16 v19, v0

    const/16 v16, 0x0

    const/16 v18, 0x0

    const/16 v20, 0x0

    const/16 v26, 0x0

    const/16 v31, 0x0

    const/16 v35, 0x0

    const/16 v39, 0x0

    const/16 v47, -0xb

    const v48, 0x7fffffff

    invoke-static/range {v15 .. v48}, Lf88/k3;->B(Lf88/k3;Ljava/lang/String;Ljava/lang/String;Lc84/d0;IZLc84/g3;Ljava/lang/Long;ZLjava/lang/String;Lc84/cd;Lf88/km;Lp83/f;Lc84/p;Ljava/lang/String;Lf88/tg;Lc84/fk;Lp83/f;ZLf88/k8;ZLp83/f;ZZLf88/pl;ZZLjava/lang/String;Lp83/f;Lf14/bs;Lp83/f;Ljava/util/List;II)Lf88/k3;

    move-result-object v0

    invoke-virtual {v8, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_11

    :cond_46
    invoke-virtual/range {v77 .. v77}, Lg04/f;->C9()Lp83/j;

    move-result-object v0

    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :cond_47
    :goto_12
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_48

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, Lf88/kt;

    if-eqz v1, :cond_47

    invoke-virtual {v5, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_12

    :cond_48
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    move-result v7

    const/4 v4, 0x0

    :cond_49
    :goto_13
    if-ge v4, v7, :cond_4a

    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v6

    add-int/lit8 v4, v4, 0x1

    move-object v0, v6

    check-cast v0, Lf88/kt;

    iget-object v0, v0, Lf88/kt;->KB:Lf88/m0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    instance-of v0, v0, Lf88/ks;

    if-nez v0, :cond_49

    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_13

    :cond_4a
    new-instance v5, Ljava/util/HashSet;

    invoke-direct {v5}, Ljava/util/HashSet;-><init>()V

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v9

    const/4 v4, 0x0

    :goto_14
    if-ge v4, v9, :cond_4d

    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v6

    add-int/lit8 v4, v4, 0x1

    check-cast v6, Lf88/kt;

    iget-object v0, v6, Lf88/kt;->CF:Lf88/k3;

    const/4 v1, 0x0

    if-eqz v0, :cond_4b

    iget-object v1, v0, Lf88/k3;->B:Ljava/lang/String;

    :cond_4b
    const/4 v7, 0x0

    if-eqz v1, :cond_4c

    new-instance v7, Lk32/d5;

    invoke-direct {v7, v1}, Lk32/d5;-><init>(Ljava/lang/String;)V

    :cond_4c
    iget-object v0, v6, Lf88/kt;->CG:Lf88/k3;

    iget-object v0, v0, Lf88/k3;->B:Ljava/lang/String;

    new-instance v1, Lk32/d5;

    invoke-direct {v1, v0}, Lk32/d5;-><init>(Ljava/lang/String;)V

    filled-new-array {v7, v1}, [Lk32/d5;

    move-result-object v0

    invoke-static {v0}, Lp52/t;->C0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-static {v5, v0}, Lp52/b7;->BB(Ljava/util/Collection;Ljava/lang/Iterable;)V

    goto :goto_14

    :cond_4d
    new-instance v6, Ljava/util/ArrayList;

    const/16 v0, 0xa

    invoke-static {v13, v0}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v0

    invoke-direct {v6, v0}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v13}, Ljava/util/ArrayList;->size()I

    move-result v7

    const/4 v4, 0x0

    :goto_15
    if-ge v4, v7, :cond_4e

    invoke-virtual {v13, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    add-int/lit8 v4, v4, 0x1

    check-cast v0, Lf88/k3;

    iget-object v0, v0, Lf88/k3;->B:Ljava/lang/String;

    invoke-static {v0, v6}, Ld54/ss;->Z(Ljava/lang/String;Ljava/util/ArrayList;)V

    goto :goto_15

    :cond_4e
    invoke-static {v5, v6}, Lp52/bs;->B8(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/LinkedHashSet;

    move-result-object v5

    new-instance v4, Lf60/g;

    invoke-static {v8}, Lp52/b2;->CF(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lf88/k3;

    const/4 v1, 0x0

    if-eqz v0, :cond_4f

    iget-object v1, v0, Lf88/k3;->B:Ljava/lang/String;

    :cond_4f
    move-object/from16 v0, v74

    invoke-direct {v4, v8, v0, v1, v5}, Lf60/g;-><init>(Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/Set;)V

    invoke-static {v11, v4}, Lf07/bs;->T(Lg04/h;Lf60/h;)V

    iget-object v0, v14, Lcom/anthropic/claude/conversation/channel/f;->K2:Lb05/b6;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual/range {p0 .. p1}, Lcom/anthropic/claude/conversation/channel/f;->CD(Lf84/dl;)V

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v9

    const/4 v14, 0x0

    :cond_50
    :goto_16
    if-ge v14, v9, :cond_55

    invoke-virtual {v3, v14}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    add-int/lit8 v14, v14, 0x1

    check-cast v5, Lf88/kt;

    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    move-result v10

    const/4 v6, 0x0

    :cond_51
    const/4 v4, 0x0

    if-ge v6, v10, :cond_54

    invoke-virtual {v8, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    add-int/lit8 v6, v6, 0x1

    move-object v0, v4

    check-cast v0, Lf88/k3;

    iget-object v7, v0, Lf88/k3;->B4:Ljava/lang/String;

    if-eqz v7, :cond_51

    iget-object v0, v5, Lf88/kt;->CF:Lf88/k3;

    const/4 v1, 0x0

    if-eqz v0, :cond_52

    iget-object v1, v0, Lf88/k3;->B:Ljava/lang/String;

    :cond_52
    const/4 v0, 0x0

    if-eqz v1, :cond_53

    invoke-virtual {v7, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    :cond_53
    if-eqz v0, :cond_51

    :cond_54
    check-cast v4, Lf88/k3;

    if-eqz v4, :cond_50

    iget-object v4, v4, Lf88/k3;->B:Ljava/lang/String;

    iget-object v0, v5, Lf88/kt;->CF:Lf88/k3;

    if-eqz v0, :cond_50

    iget-object v0, v0, Lf88/k3;->B:Ljava/lang/String;

    new-instance v1, Lf60/f;

    iget-object v2, v5, Lf88/kt;->CG:Lf88/k3;

    iget-object v2, v2, Lf88/k3;->B:Ljava/lang/String;

    invoke-direct {v1, v0, v4, v2}, Lf60/f;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {v11, v1}, Lf07/bs;->T(Lg04/h;Lf60/h;)V

    goto :goto_16

    :cond_55
    invoke-virtual/range {p1 .. p1}, Lf84/dl;->FR()Lp83/l;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    new-instance v1, Lp52/b0;

    const/4 v2, 0x1

    invoke-direct {v1, v0, v2}, Lp52/b0;-><init>(Ljava/lang/Object;B)V

    new-instance v0, Lf76/bq;

    const/16 v2, 0x13

    invoke-direct {v0, v2}, Lf76/bq;-><init>(B)V

    invoke-static {v1, v0}, Lp78/t;->BR(Lp78/r;Lp69/g;)Lp78/l;

    move-result-object v0

    new-instance v1, Lp78/b6;

    sget-object v2, Lf84/bt;->CF:Lf84/bt;

    invoke-direct {v1, v0, v2}, Lp78/b6;-><init>(Lp78/r;Lp69/g;)V

    sget-object v0, Lp88/c;->CJ:Lp88/c;

    new-instance v2, Lp88/d;

    invoke-direct {v2, v0}, Lp88/d;-><init>(Lp88/c;)V

    invoke-static {v2, v1}, Lp52/b7;->BC(Ljava/util/Collection;Lp78/r;)V

    invoke-virtual {v2}, Lp88/d;->build()Lp83/n;

    move-result-object v0

    iget-object v1, v11, Lf84/dl;->B1:Lh9/cj;

    invoke-virtual {v1, v0}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    return-void
.end method

.method public final DK(Lf84/df;Ld98/f7;)Ljava/lang/Object;
    .locals 14

    .line 1
    move-object v2, p1

    .line 2
    move-object/from16 v10, p2

    .line 3
    .line 4
    iget-object v5, v10, Ld98/f7;->CH:Ljava/lang/Object;

    .line 5
    .line 6
    iget-byte v3, v10, Ld98/f7;->CJ:B

    .line 7
    .line 8
    sget-object v7, Lp59/b;->CF:Lp59/b;

    .line 9
    .line 10
    move-object v11, p0

    .line 11
    const/4 v12, 0x1

    .line 12
    const/4 v13, 0x0

    .line 13
    if-eqz v3, :cond_2

    .line 14
    .line 15
    iget v6, v10, Ld98/f7;->CG:I

    .line 16
    .line 17
    if-eq v3, v12, :cond_1

    .line 18
    .line 19
    iget-object v4, v10, Ld98/f7;->CM:Ljava/lang/Object;

    .line 20
    .line 21
    check-cast v4, Ljava/lang/Throwable;

    .line 22
    .line 23
    const/4 v0, 0x2

    .line 24
    if-ne v3, v0, :cond_0

    .line 25
    .line 26
    check-cast v4, Ld27/g;

    .line 27
    .line 28
    iget-object v3, v10, Ld98/f7;->CL:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v3, Lf60/dj;

    .line 31
    .line 32
    iget-object v2, v10, Ld98/f7;->CK:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast v2, Lf84/df;

    .line 35
    .line 36
    :try_start_0
    invoke-static {v5}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 37
    .line 38
    .line 39
    goto/16 :goto_4

    .line 40
    .line 41
    :catchall_0
    move-exception v4

    .line 42
    goto/16 :goto_6

    .line 43
    .line 44
    :cond_0
    iget-object v3, v10, Ld98/f7;->CL:Ljava/lang/Object;

    .line 45
    .line 46
    check-cast v3, Lf60/dj;

    .line 47
    .line 48
    iget-object v2, v10, Ld98/f7;->CK:Ljava/lang/Object;

    .line 49
    .line 50
    check-cast v2, Lf84/df;

    .line 51
    .line 52
    :try_start_1
    invoke-static {v5}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 53
    .line 54
    .line 55
    goto/16 :goto_9

    .line 56
    .line 57
    :catchall_1
    move-exception v0

    .line 58
    goto/16 :goto_7

    .line 59
    .line 60
    :catch_0
    move-exception v0

    .line 61
    goto/16 :goto_8

    .line 62
    .line 63
    :cond_1
    iget-object v3, v10, Ld98/f7;->CL:Ljava/lang/Object;

    .line 64
    .line 65
    check-cast v3, Lf60/dj;

    .line 66
    .line 67
    iget-object v2, v10, Ld98/f7;->CK:Ljava/lang/Object;

    .line 68
    .line 69
    check-cast v2, Lf84/df;

    .line 70
    .line 71
    :try_start_2
    invoke-static {v5}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 72
    .line 73
    .line 74
    goto :goto_0

    .line 75
    :catchall_2
    move-exception v4

    .line 76
    goto :goto_6

    .line 77
    :catch_1
    move-exception v4

    .line 78
    goto :goto_1

    .line 79
    :catch_2
    move-exception v0

    .line 80
    goto :goto_5

    .line 81
    :cond_2
    invoke-static {v5}, Lp51/j;->F(Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    sget-object v3, Lf60/dh;->CH:Lf60/dh;

    .line 85
    .line 86
    const/4 v6, 0x0

    .line 87
    :try_start_3
    iget-object v4, v11, Lcom/anthropic/claude/conversation/channel/f;->CL:Lf84/c5;

    .line 88
    .line 89
    iget-object v5, v11, Lcom/anthropic/claude/conversation/channel/f;->CH:Ljava/lang/String;

    .line 90
    .line 91
    iget-object v8, v2, Lf84/df;->CF:Ljava/lang/String;

    .line 92
    .line 93
    iget-object v9, v2, Lf84/df;->CG:Ljava/lang/String;

    .line 94
    .line 95
    iput-object v2, v10, Ld98/f7;->CK:Ljava/lang/Object;

    .line 96
    .line 97
    iput-object v3, v10, Ld98/f7;->CL:Ljava/lang/Object;

    .line 98
    .line 99
    iput v13, v10, Ld98/f7;->CG:I

    .line 100
    .line 101
    iput-byte v12, v10, Ld98/f7;->CJ:B

    .line 102
    .line 103
    invoke-interface {v4, v5, v8, v9, v10}, Lf84/c5;->T(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lp58/f;)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v5

    .line 107
    if-eq v5, v7, :cond_4

    .line 108
    .line 109
    :goto_0
    check-cast v5, Ld27/g;
    :try_end_3
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3 .. :try_end_3} :catch_4
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 110
    .line 111
    goto :goto_2

    .line 112
    :catchall_3
    move-exception v4

    .line 113
    goto :goto_6

    .line 114
    :catch_3
    move-exception v4

    .line 115
    goto :goto_1

    .line 116
    :catch_4
    move-exception v0

    .line 117
    goto :goto_5

    .line 118
    :goto_1
    :try_start_4
    invoke-interface/range {p2 .. p2}, Lp58/f;->getContext()Lp58/k;

    .line 119
    .line 120
    .line 121
    move-result-object v0

    .line 122
    invoke-static {v0}, Lp90/b9;->X(Lp58/k;)V

    .line 123
    .line 124
    .line 125
    new-instance v5, Ld27/c;

    .line 126
    .line 127
    invoke-direct {v5, v4}, Ld27/c;-><init>(Ljava/lang/Throwable;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    .line 128
    .line 129
    .line 130
    :goto_2
    const/4 v6, 0x1

    .line 131
    :try_start_5
    instance-of v0, v5, Ld27/d;

    .line 132
    .line 133
    if-eqz v0, :cond_3

    .line 134
    .line 135
    new-instance v0, Lf60/dg;

    .line 136
    .line 137
    move-object v1, v5

    .line 138
    check-cast v1, Ld27/d;

    .line 139
    .line 140
    invoke-direct {v0, v1, v13}, Lf60/dg;-><init>(Ld27/d;Lcom/anthropic/claude/api/errors/b;)V

    .line 141
    .line 142
    .line 143
    move-object v3, v0

    .line 144
    goto :goto_3

    .line 145
    :catchall_4
    move-exception v4

    .line 146
    goto :goto_6

    .line 147
    :cond_3
    sget-object v3, Lf60/df;->CH:Lf60/df;

    .line 148
    .line 149
    :goto_3
    new-instance v4, Lf61/h;

    .line 150
    .line 151
    const/16 v0, 0x19

    .line 152
    .line 153
    invoke-direct {v4, v5, v11, v2, v0}, Lf61/h;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 154
    .line 155
    .line 156
    iput-object v2, v10, Ld98/f7;->CK:Ljava/lang/Object;

    .line 157
    .line 158
    iput-object v3, v10, Ld98/f7;->CL:Ljava/lang/Object;

    .line 159
    .line 160
    iput-object v13, v10, Ld98/f7;->CM:Ljava/lang/Object;

    .line 161
    .line 162
    iput v12, v10, Ld98/f7;->CG:I

    .line 163
    .line 164
    const/4 v0, 0x2

    .line 165
    iput-byte v0, v10, Ld98/f7;->CJ:B

    .line 166
    .line 167
    new-instance v0, Lf66/b;

    .line 168
    .line 169
    const/4 v1, 0x7

    .line 170
    invoke-direct {v0, v11, v10, v1}, Lf66/b;-><init>(Ljava/lang/Object;Lp58/f;B)V

    .line 171
    .line 172
    .line 173
    invoke-virtual {v11, v2, v4, v0}, Lcom/anthropic/claude/conversation/channel/f;->CW(Lf84/dj;Lp69/g;Lf66/b;)Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    move-result-object v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    .line 177
    if-eq v0, v7, :cond_4

    .line 178
    .line 179
    :goto_4
    iget-object v0, v2, Lf84/df;->CH:Lp90/b0;

    .line 180
    .line 181
    invoke-virtual {v0, v3}, Lp90/cm;->C5(Ljava/lang/Object;)Z

    .line 182
    .line 183
    .line 184
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    .line 185
    .line 186
    return-object v0

    .line 187
    :goto_5
    :try_start_6
    throw v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 188
    :goto_6
    if-nez v6, :cond_5

    .line 189
    .line 190
    :try_start_7
    invoke-interface/range {p2 .. p2}, Lp58/f;->getContext()Lp58/k;

    .line 191
    .line 192
    .line 193
    move-result-object v0

    .line 194
    invoke-static {v0}, Lp90/b9;->BB(Lp58/k;)Z

    .line 195
    .line 196
    .line 197
    move-result v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_8

    .line 198
    if-eqz v0, :cond_5

    .line 199
    .line 200
    :try_start_8
    new-instance v5, Lf76/bq;

    .line 201
    .line 202
    const/16 v0, 0x1c

    .line 203
    .line 204
    invoke-direct {v5, v0}, Lf76/bq;-><init>(B)V

    .line 205
    .line 206
    .line 207
    iput-object v2, v10, Ld98/f7;->CK:Ljava/lang/Object;

    .line 208
    .line 209
    iput-object v3, v10, Ld98/f7;->CL:Ljava/lang/Object;

    .line 210
    .line 211
    iput-object v4, v10, Ld98/f7;->CM:Ljava/lang/Object;

    .line 212
    .line 213
    iput v6, v10, Ld98/f7;->CG:I

    .line 214
    .line 215
    const/4 v0, 0x3

    .line 216
    iput-byte v0, v10, Ld98/f7;->CJ:B
    :try_end_8
    .catch Ljava/util/concurrent/CancellationException; {:try_start_8 .. :try_end_8} :catch_6
    .catchall {:try_start_8 .. :try_end_8} :catchall_6

    .line 217
    .line 218
    :try_start_9
    new-instance v0, Lf66/b;

    .line 219
    .line 220
    const/4 v1, 0x7

    .line 221
    invoke-direct {v0, v11, v10, v1}, Lf66/b;-><init>(Ljava/lang/Object;Lp58/f;B)V

    .line 222
    .line 223
    .line 224
    invoke-virtual {v11, v2, v5, v0}, Lcom/anthropic/claude/conversation/channel/f;->CW(Lf84/dj;Lp69/g;Lf66/b;)Ljava/lang/Object;

    .line 225
    .line 226
    .line 227
    move-result-object v0
    :try_end_9
    .catch Ljava/util/concurrent/CancellationException; {:try_start_9 .. :try_end_9} :catch_5
    .catchall {:try_start_9 .. :try_end_9} :catchall_5

    .line 228
    if-ne v0, v7, :cond_5

    .line 229
    .line 230
    :cond_4
    return-object v7

    .line 231
    :catchall_5
    move-exception v0

    .line 232
    goto :goto_7

    .line 233
    :catch_5
    move-exception v0

    .line 234
    goto :goto_8

    .line 235
    :catchall_6
    move-exception v0

    .line 236
    goto :goto_7

    .line 237
    :catch_6
    move-exception v0

    .line 238
    goto :goto_8

    .line 239
    :goto_7
    if-eq v0, v4, :cond_5

    .line 240
    .line 241
    :try_start_a
    invoke-static {v4, v0}, Ll58/b;->C(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    .line 242
    .line 243
    .line 244
    goto :goto_9

    .line 245
    :catchall_7
    move-exception v0

    .line 246
    goto :goto_a

    .line 247
    :goto_8
    throw v0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_7

    .line 248
    :catchall_8
    move-exception v0

    .line 249
    goto :goto_a

    .line 250
    :cond_5
    :goto_9
    :try_start_b
    throw v4
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_8

    .line 251
    :goto_a
    iget-object v1, v2, Lf84/df;->CH:Lp90/b0;

    .line 252
    .line 253
    invoke-virtual {v1, v3}, Lp90/cm;->C5(Ljava/lang/Object;)Z

    .line 254
    .line 255
    .line 256
    throw v0
.end method

.method public final DL(Lg04/bf;)V
    .locals 6

    invoke-virtual {p1}, Lg04/bf;->B()V

    iget-object v4, p1, Lg04/bf;->C:Lf60/db;

    check-cast v4, Lf84/dl;

    iget-object v0, v4, Lf84/dl;->B:Lg04/f;

    invoke-virtual {v0}, Lg04/f;->C1()Lf88/dx;

    move-result-object v0

    const/4 v3, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lf88/dx;->C()Ljava/util/List;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-static {v0}, Lp52/b2;->CF(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lf88/k3;

    :cond_0
    iget-object v5, v4, Lf84/dl;->BH:Lh9/cj;

    iget-object v0, v4, Lf84/dl;->BV:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lj18/bj9;

    if-eqz v4, :cond_2

    const/4 v1, 0x1

    if-eqz v3, :cond_1

    iget-object v0, v3, Lf88/k3;->K:Ljava/lang/Long;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    iget-object v2, v3, Lf88/k3;->B:Ljava/lang/String;

    invoke-static {v4, v0, v1, v2}, Lcom/anthropic/claude/conversation/channel/f;->BS(Lj18/bj9;JLjava/lang/String;)Z

    move-result v1

    :cond_1
    if-nez v1, :cond_3

    :cond_2
    const/4 v4, 0x0

    :cond_3
    if-eqz v4, :cond_4

    iget-object v3, v4, Lj18/bj9;->JX:Ljava/lang/String;

    goto :goto_0

    :cond_4
    if-eqz v3, :cond_8

    iget-object v3, v3, Lf88/k3;->B:Ljava/lang/String;

    :goto_0
    iget-object v0, p0, Lcom/anthropic/claude/conversation/channel/f;->JX:Lb64/q;

    iget-object v0, v0, Lb64/q;->CH:Ljava/lang/Object;

    check-cast v0, Lf75/q;

    invoke-virtual {v0}, Lf75/q;->BF()Z

    move-result v0

    if-eqz v0, :cond_8

    invoke-virtual {v5}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lk32/d5;

    const/4 v1, 0x0

    if-eqz v0, :cond_5

    iget-object v1, v0, Lk32/d5;->B:Ljava/lang/String;

    :cond_5
    const/4 v0, 0x0

    if-eqz v1, :cond_6

    invoke-static {v3, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    :cond_6
    if-nez v0, :cond_8

    const/4 v0, 0x0

    if-eqz v3, :cond_7

    new-instance v0, Lk32/d5;

    invoke-direct {v0, v3}, Lk32/d5;-><init>(Ljava/lang/String;)V

    :cond_7
    invoke-virtual {v5, v0}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    iget-object p0, p0, Lcom/anthropic/claude/conversation/channel/f;->K2:Lb05/b6;

    iget-boolean v0, p0, Lb05/b6;->CF:Z

    if-eqz v0, :cond_8

    sget-object v0, Lf84/cv;->CG:Lf84/cv;

    invoke-virtual {p1, v0}, Lg04/bf;->D(Lg04/b6;)V

    :cond_8
    return-void
.end method

.method public final DM(Lg04/bf;Lf84/t;Ljava/lang/String;)V
    .locals 7

    invoke-virtual {p1}, Lg04/bf;->B()V

    iget-object v2, p1, Lg04/bf;->C:Lf60/db;

    check-cast v2, Lf84/dl;

    iget-object v0, p2, Lf84/t;->C:Ljava/lang/String;

    iget-wide v3, p2, Lf84/t;->D:J

    invoke-static {v2, v0}, Lcom/anthropic/claude/conversation/channel/f;->D2(Lf84/dl;Ljava/lang/String;)Lf88/kt;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {p1}, Lg04/bf;->B()V

    iget-object v0, p1, Lg04/bf;->F:Lg04/b3;

    iget-wide v5, v0, Lg04/b3;->B:J

    sub-long/2addr v5, v3

    iget-object v0, p2, Lf84/t;->G:Ljava/lang/String;

    sget-object v1, Lp80/m;->CK:Lp80/m;

    if-nez v0, :cond_0

    sget-object v0, Lp80/j;->CG:Lp80/h;

    const/16 v0, 0xa

    :goto_0
    invoke-static {v0, v1}, Lp80/l;->W(ILp80/m;)J

    move-result-wide v0

    goto :goto_1

    :cond_0
    sget-object v0, Lp80/j;->CG:Lp80/h;

    const/16 v0, 0x5a

    goto :goto_0

    :goto_1
    invoke-static {v0, v1}, Lp80/j;->P(J)J

    move-result-wide v0

    cmp-long v0, v5, v0

    if-gtz v0, :cond_1

    iget-object v0, v2, Lf84/dl;->BD:Lh9/cj;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    new-instance v5, Lf84/bh;

    iget-object p2, p2, Lf84/t;->F:Lk26/s;

    new-instance v0, Lk32/f5;

    invoke-direct {v0, p3}, Lk32/f5;-><init>(Ljava/lang/String;)V

    filled-new-array {v0}, [Lk32/f5;

    move-result-object v0

    sget-object v1, Lp88/c;->CJ:Lp88/c;

    invoke-static {v0}, Lp52/t;->B5([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-virtual {v1, v0}, Lp88/c;->addAll(Ljava/util/Collection;)Lp83/n;

    move-result-object v0

    invoke-direct {v5, v3, v4, p2, v0}, Lf84/bh;-><init>(JLk26/s;Lp83/n;)V

    invoke-virtual {v2, v5}, Lf84/dl;->G5(Lf84/bh;)V

    new-instance v6, Lf84/d2;

    new-instance v5, Lcom/anthropic/claude/conversation/channel/b;

    invoke-direct {v5, p3, v3, v4}, Lcom/anthropic/claude/conversation/channel/b;-><init>(Ljava/lang/String;J)V

    invoke-virtual {v2}, Lf84/dl;->FW()Lp83/l;

    move-result-object v0

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-interface {v0, v5, v1}, Lp83/l;->BB(Ljava/lang/Object;Ljava/lang/Object;)Lp83/l;

    move-result-object v0

    iget-object v1, v2, Lf84/dl;->BC:Lh9/cj;

    invoke-virtual {v1, v0}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    invoke-direct {v6, v5}, Lf84/d2;-><init>(Lcom/anthropic/claude/conversation/channel/b;)V

    invoke-virtual {p1, v6}, Lg04/bf;->D(Lg04/b6;)V

    return-void

    :cond_1
    invoke-virtual {p0, p1}, Lcom/anthropic/claude/conversation/channel/f;->CQ(Lg04/bf;)V

    return-void
.end method

.method public final DN(Lf84/x;Lp69/g;Lp69/j;Lf44/jz;)Ljava/lang/Object;
    .locals 11

    iget-object v3, p4, Lf44/jz;->CG:Ljava/lang/Object;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-byte v6, p4, Lf44/jz;->CH:B

    sget-wide v7, Lcom/anthropic/claude/conversation/channel/f;->KS:J

    sget-object v5, Lp59/b;->CF:Lp59/b;

    const/4 v1, 0x2

    const/4 v2, 0x1

    const/4 v9, 0x0

    const/4 v10, 0x3

    if-eqz v6, :cond_3

    if-eq v6, v2, :cond_2

    if-eq v6, v1, :cond_1

    iget-object v4, p4, Lf44/jz;->CM:Ljava/lang/Object;

    check-cast v4, Ljava/util/Map;

    check-cast v4, Ljava/util/Map;

    if-eq v6, v10, :cond_0

    iget-object v0, p4, Lf44/jz;->CL:Ljava/lang/Object;

    check-cast v0, Lp69/j;

    check-cast v0, Lp69/j;

    goto/16 :goto_3

    :cond_0
    iget-object p3, p4, Lf44/jz;->CL:Ljava/lang/Object;

    check-cast p3, Lp69/j;

    check-cast p3, Lp69/j;

    goto/16 :goto_2

    :cond_1
    iget-object v4, p4, Lf44/jz;->CM:Ljava/lang/Object;

    check-cast v4, Ljava/util/Map;

    check-cast v4, Ljava/util/Map;

    iget-object p3, p4, Lf44/jz;->CL:Ljava/lang/Object;

    check-cast p3, Lp69/j;

    check-cast p3, Lp69/j;

    iget-object p1, p4, Lf44/jz;->CJ:Ljava/lang/Object;

    check-cast p1, Lf84/x;

    goto :goto_1

    :cond_2
    iget-object p3, p4, Lf44/jz;->CL:Ljava/lang/Object;

    check-cast p3, Lp69/j;

    check-cast p3, Lp69/j;

    iget-object p2, p4, Lf44/jz;->CK:Ljava/lang/Object;

    check-cast p2, Lp69/g;

    iget-object p1, p4, Lf44/jz;->CJ:Ljava/lang/Object;

    check-cast p1, Lf84/x;

    goto :goto_0

    :cond_3
    new-instance v0, Lf52/b0;

    const/16 v3, 0x14

    invoke-direct {v0, p0, p1, v3}, Lf52/b0;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    iput-object p1, p4, Lf44/jz;->CJ:Ljava/lang/Object;

    iput-object p2, p4, Lf44/jz;->CK:Ljava/lang/Object;

    iput-object p3, p4, Lf44/jz;->CL:Ljava/lang/Object;

    iput-byte v2, p4, Lf44/jz;->CH:B

    invoke-static {v7, v8, v0, p4}, Lp90/b9;->C2(JLp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v3

    if-eq v3, v5, :cond_c

    :goto_0
    check-cast v3, Ld27/g;

    if-nez v3, :cond_4

    new-instance v0, Ld27/c;

    new-instance v1, Lcom/anthropic/claude/conversation/channel/OwnRequestNotRead;

    invoke-direct {v1}, Ljava/lang/Exception;-><init>()V

    invoke-direct {v0, v1}, Ld27/c;-><init>(Ljava/lang/Throwable;)V

    return-object v0

    :cond_4
    instance-of v0, v3, Ld27/d;

    if-eqz v0, :cond_5

    return-object v3

    :cond_5
    check-cast v3, Ld27/f;

    iget-object v4, v3, Ld27/f;->CG:Ljava/lang/Object;

    check-cast v4, Ljava/util/Map;

    if-nez v4, :cond_6

    new-instance v0, Ld27/c;

    new-instance v1, Lcom/anthropic/claude/conversation/channel/OwnRequestNotRead;

    invoke-direct {v1}, Ljava/lang/Exception;-><init>()V

    invoke-direct {v0, v1}, Ld27/c;-><init>(Ljava/lang/Throwable;)V

    return-object v0

    :cond_6
    invoke-interface {p2, v4}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_7

    new-instance v0, Ld27/c;

    new-instance v1, Lcom/anthropic/claude/conversation/channel/NotTheRequestDrawn;

    invoke-direct {v1}, Ljava/lang/Exception;-><init>()V

    invoke-direct {v0, v1}, Ld27/c;-><init>(Ljava/lang/Throwable;)V

    return-object v0

    :cond_7
    new-instance v3, Lf84/cp;

    invoke-direct {v3, p0, v2}, Lf84/cp;-><init>(Lcom/anthropic/claude/conversation/channel/f;B)V

    iput-object p1, p4, Lf44/jz;->CJ:Ljava/lang/Object;

    iput-object v9, p4, Lf44/jz;->CK:Ljava/lang/Object;

    move-object v0, p3

    check-cast v0, Lp69/j;

    iput-object v0, p4, Lf44/jz;->CL:Ljava/lang/Object;

    move-object v0, v4

    check-cast v0, Ljava/util/Map;

    iput-object v0, p4, Lf44/jz;->CM:Ljava/lang/Object;

    iput-byte v1, p4, Lf44/jz;->CH:B

    invoke-static {v7, v8, v3, p4}, Lp90/b9;->C2(JLp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v3

    if-eq v3, v5, :cond_c

    :goto_1
    check-cast v3, Ld27/g;

    if-nez v3, :cond_8

    new-instance v0, Ld27/c;

    new-instance v1, Lcom/anthropic/claude/conversation/channel/RecordNamedNobody;

    invoke-direct {v1}, Ljava/lang/Exception;-><init>()V

    invoke-direct {v0, v1}, Ld27/c;-><init>(Ljava/lang/Throwable;)V

    return-object v0

    :cond_8
    instance-of v0, v3, Ld27/d;

    if-eqz v0, :cond_9

    return-object v3

    :cond_9
    check-cast v3, Ld27/f;

    iget-object v0, v3, Ld27/f;->CG:Ljava/lang/Object;

    check-cast v0, Lk32/f5;

    const/4 v1, 0x0

    if-eqz v0, :cond_a

    iget-object v1, v0, Lk32/f5;->B:Ljava/lang/String;

    :cond_a
    if-nez v1, :cond_b

    new-instance v0, Ld27/c;

    new-instance v1, Lcom/anthropic/claude/conversation/channel/RecordNamedNobody;

    invoke-direct {v1}, Ljava/lang/Exception;-><init>()V

    invoke-direct {v0, v1}, Ld27/c;-><init>(Ljava/lang/Throwable;)V

    return-object v0

    :cond_b
    iget-object v0, p1, Lf84/x;->B:Lf84/z;

    iget-object v0, v0, Lf84/z;->B:Ljava/lang/String;

    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_f

    iput-object v9, p4, Lf44/jz;->CJ:Ljava/lang/Object;

    iput-object v9, p4, Lf44/jz;->CK:Ljava/lang/Object;

    move-object v0, p3

    check-cast v0, Lp69/j;

    iput-object v0, p4, Lf44/jz;->CL:Ljava/lang/Object;

    move-object v0, v4

    check-cast v0, Ljava/util/Map;

    iput-object v0, p4, Lf44/jz;->CM:Ljava/lang/Object;

    iput-byte v10, p4, Lf44/jz;->CH:B

    new-instance v0, Lf84/ck;

    invoke-direct {v0, p0, p4, v2}, Lf84/ck;-><init>(Lcom/anthropic/claude/conversation/channel/f;Lp58/f;B)V

    invoke-virtual {p0, p1, v0}, Lcom/anthropic/claude/conversation/channel/f;->CT(Lf84/x;Lf84/ck;)Ljava/lang/Object;

    move-result-object v3

    if-eq v3, v5, :cond_c

    :goto_2
    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_e

    iput-object v9, p4, Lf44/jz;->CJ:Ljava/lang/Object;

    iput-object v9, p4, Lf44/jz;->CK:Ljava/lang/Object;

    iput-object v9, p4, Lf44/jz;->CL:Ljava/lang/Object;

    iput-object v9, p4, Lf44/jz;->CM:Ljava/lang/Object;

    const/4 v0, 0x4

    iput-byte v0, p4, Lf44/jz;->CH:B

    invoke-interface {p3, v4, p4}, Lp69/j;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v5, :cond_d

    :cond_c
    return-object v5

    :cond_d
    :goto_3
    check-cast v3, Ld27/g;

    return-object v3

    :cond_e
    return-object v9

    :cond_f
    new-instance v0, Ld27/c;

    new-instance v1, Lcom/anthropic/claude/conversation/channel/NotTheChannelsSession;

    invoke-direct {v1}, Ljava/lang/Exception;-><init>()V

    invoke-direct {v0, v1}, Ld27/c;-><init>(Ljava/lang/Throwable;)V

    return-object v0
.end method

.method public final DP(Lf84/dl;Lf88/kt;Ljava/lang/String;Ljava/util/Set;)V
    .locals 57

    move-object/from16 v4, p2

    iget-object v0, v4, Lf88/kt;->CG:Lf88/k3;

    iget-object v9, v0, Lf88/k3;->B:Ljava/lang/String;

    invoke-virtual/range {p1 .. p1}, Lf84/dl;->G1()Lf84/ds;

    move-result-object v0

    move-object/from16 v8, p1

    iget-object v1, v8, Lf84/dl;->B:Lg04/f;

    move-object/from16 v19, v1

    iget-object v10, v0, Lf84/ds;->B:Lf84/dt;

    if-eqz v10, :cond_0

    iget-object v1, v10, Lf84/dt;->B:Ljava/lang/String;

    invoke-static {v1, v9}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    :cond_0
    const/4 v10, 0x0

    :cond_1
    const/4 v11, 0x0

    if-eqz p3, :cond_4

    new-instance v3, Lk32/d5;

    move-object/from16 v1, p3

    invoke-direct {v3, v1}, Lk32/d5;-><init>(Ljava/lang/String;)V

    iget-object v1, v3, Lk32/d5;->B:Ljava/lang/String;

    invoke-virtual/range {v19 .. v19}, Lg04/f;->C1()Lf88/dx;

    move-result-object v2

    if-eqz v2, :cond_2

    iget-object v2, v2, Lf88/dx;->B:Lp83/l;

    if-eqz v2, :cond_2

    invoke-static {v2, v1}, Ld98/fq;->B4(Lp83/l;Ljava/lang/String;)Z

    move-result v1

    const/4 v2, 0x1

    if-eq v1, v2, :cond_3

    :cond_2
    const/4 v3, 0x0

    :cond_3
    if-eqz v3, :cond_4

    iget-object v11, v3, Lk32/d5;->B:Ljava/lang/String;

    :cond_4
    if-eqz v10, :cond_f

    if-eqz v11, :cond_f

    move-object/from16 v1, p4

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_f

    iget-object v1, v10, Lf84/dt;->C:Ljava/lang/String;

    iget-object v2, v4, Lf88/kt;->CH:Ljava/lang/String;

    if-eqz v2, :cond_f

    invoke-virtual/range {v19 .. v19}, Lg04/f;->C1()Lf88/dx;

    move-result-object v3

    const/4 v5, 0x0

    if-eqz v3, :cond_5

    iget-object v3, v3, Lf88/dx;->B:Lp83/l;

    if-eqz v3, :cond_5

    invoke-static {v3, v2}, Ld98/fq;->H(Lp83/l;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lf88/k3;

    :cond_5
    if-eqz v5, :cond_f

    iget-object v4, v5, Lf88/k3;->B:Ljava/lang/String;

    iget-object v2, v5, Lf88/k3;->K:Ljava/lang/Long;

    if-eqz v2, :cond_f

    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    move-result-wide v6

    invoke-virtual/range {p1 .. p1}, Lf84/dl;->FR()Lp83/l;

    move-result-object v2

    invoke-static {v2, v11}, Ld98/fq;->H(Lp83/l;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v21

    check-cast v21, Lj18/bj9;

    const/4 v13, 0x0

    if-eqz v21, :cond_10

    invoke-static/range {p1 .. p1}, Lcom/anthropic/claude/conversation/channel/f;->CP(Lf84/dl;)Ljava/util/ArrayList;

    move-result-object v14

    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v14}, Ljava/util/ArrayList;->size()I

    move-result v17

    const/4 v3, 0x0

    :cond_6
    :goto_0
    move/from16 v2, v17

    if-ge v3, v2, :cond_7

    invoke-virtual {v14, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v16

    add-int/lit8 v3, v3, 0x1

    move-object/from16 v15, v16

    check-cast v15, Lj18/bj9;

    iget-boolean v2, v15, Lj18/bj9;->K0:Z

    if-eqz v2, :cond_6

    iget-object v2, v15, Lj18/bj9;->K1:Lj18/b97;

    instance-of v2, v2, Lj18/b95;

    if-eqz v2, :cond_6

    invoke-static {v15, v6, v7, v4}, Lcom/anthropic/claude/conversation/channel/f;->BS(Lj18/bj9;JLjava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_6

    move-object/from16 v2, v16

    invoke-virtual {v5, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_7
    sget-object v2, Lf84/dq;->B:Lp55/b;

    invoke-static {v5, v2}, Lp52/b2;->CV(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/lang/Object;

    move-result-object v16

    check-cast v16, Lj18/bj9;

    invoke-static/range {p1 .. p1}, Lcom/anthropic/claude/conversation/channel/f;->CP(Lf84/dl;)Ljava/util/ArrayList;

    move-result-object v17

    new-instance v14, Ljava/util/ArrayList;

    invoke-direct {v14}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual/range {v17 .. v17}, Ljava/util/ArrayList;->size()I

    move-result v20

    const/4 v5, 0x0

    :cond_8
    :goto_1
    move/from16 v2, v20

    if-ge v5, v2, :cond_e

    move-object/from16 v2, v17

    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v18

    add-int/lit8 v5, v5, 0x1

    move-object/from16 v3, v18

    check-cast v3, Lj18/bj9;

    iget-object v12, v3, Lj18/bj9;->JX:Ljava/lang/String;

    iget-object v15, v3, Lj18/bj9;->K1:Lj18/b97;

    iget-object v2, v3, Lj18/bj9;->KJ:Ljava/lang/String;

    move-object/from16 v13, p4

    invoke-static {v12, v13}, Ld54/ss;->B8(Ljava/lang/String;Ljava/util/Set;)Z

    move-result v12

    if-eqz v12, :cond_8

    iget-boolean v12, v3, Lj18/bj9;->K0:Z

    if-eqz v12, :cond_8

    instance-of v12, v15, Lj18/b94;

    if-eqz v12, :cond_9

    move-object v12, v15

    check-cast v12, Lj18/b94;

    goto :goto_2

    :cond_9
    const/4 v12, 0x0

    :goto_2
    if-eqz v12, :cond_a

    iget-object v12, v12, Lj18/b94;->B:Ljava/lang/String;

    goto :goto_3

    :cond_a
    const/4 v12, 0x0

    :goto_3
    if-nez v12, :cond_b

    const/4 v12, 0x0

    goto :goto_4

    :cond_b
    invoke-virtual {v12, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v12

    :goto_4
    if-eqz v12, :cond_8

    instance-of v12, v15, Lj18/b94;

    if-eqz v12, :cond_8

    iget-boolean v12, v3, Lj18/bj9;->L2:Z

    if-nez v12, :cond_8

    iget-object v12, v3, Lj18/bj9;->K2:Lj18/bc8;

    instance-of v12, v12, Lj18/bc4;

    if-eqz v12, :cond_8

    if-eqz v2, :cond_c

    invoke-virtual {v2, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_8

    :cond_c
    invoke-static {v3, v6, v7, v4}, Lcom/anthropic/claude/conversation/channel/f;->BS(Lj18/bj9;JLjava/lang/String;)Z

    move-result v12

    if-eqz v12, :cond_8

    move-object/from16 v12, p0

    invoke-virtual {v12, v3}, Lcom/anthropic/claude/conversation/channel/f;->CV(Lj18/bj9;)Z

    move-result v12

    if-nez v12, :cond_8

    sget-object v15, Lf84/dq;->B:Lp55/b;

    iget-object v12, v15, Lp55/b;->CF:[Lp69/g;

    move-object/from16 v13, v21

    invoke-static {v3, v13, v12}, Lp55/c;->F(Ljava/lang/Object;Ljava/lang/Object;[Lp69/g;)I

    move-result v12

    if-ltz v12, :cond_8

    invoke-static {v2, v4}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_d

    if-eqz v16, :cond_d

    iget-object v2, v15, Lp55/b;->CF:[Lp69/g;

    move-object/from16 v12, v16

    invoke-static {v3, v12, v2}, Lp55/c;->F(Ljava/lang/Object;Ljava/lang/Object;[Lp69/g;)I

    move-result v2

    if-gez v2, :cond_8

    :cond_d
    invoke-virtual/range {v19 .. v19}, Lg04/f;->C1()Lf88/dx;

    move-result-object v2

    if-eqz v2, :cond_8

    iget-object v2, v2, Lf88/dx;->B:Lp83/l;

    if-eqz v2, :cond_8

    iget-object v3, v3, Lj18/bj9;->JX:Ljava/lang/String;

    invoke-static {v2, v3}, Ld98/fq;->B4(Lp83/l;Ljava/lang/String;)Z

    move-result v2

    const/4 v3, 0x1

    if-ne v2, v3, :cond_8

    move-object/from16 v2, v18

    invoke-virtual {v14, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_1

    :cond_e
    sget-object v1, Lf84/dq;->B:Lp55/b;

    invoke-static {v14, v1}, Lp52/b2;->CM(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lj18/bj9;

    if-eqz v1, :cond_f

    iget-object v13, v1, Lj18/bj9;->JX:Ljava/lang/String;

    goto :goto_5

    :cond_f
    const/4 v13, 0x0

    :cond_10
    :goto_5
    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v5, 0x0

    if-eqz v10, :cond_13

    invoke-virtual {v0}, Lf84/ds;->B39()Lf84/ds;

    move-result-object v0

    if-eqz v13, :cond_11

    iget-object v4, v0, Lf84/ds;->H:Lp83/l;

    new-instance v6, Lk32/d5;

    invoke-direct {v6, v13}, Lk32/d5;-><init>(Ljava/lang/String;)V

    new-instance v7, Lk32/d5;

    invoke-direct {v7, v9}, Lk32/d5;-><init>(Ljava/lang/String;)V

    invoke-interface {v4, v6, v7}, Lp83/l;->BB(Ljava/lang/Object;Ljava/lang/Object;)Lp83/l;

    move-result-object v6

    const/4 v4, 0x0

    const/16 v7, 0x1f

    invoke-static/range {v0 .. v7}, Lf84/ds;->B38(Lf84/ds;Lf84/dt;Lp83/l;Lp83/l;Lp83/l;Lp83/l;Lp83/l;I)Lf84/ds;

    move-result-object v0

    :cond_11
    invoke-virtual {v8, v0}, Lf84/dl;->G8(Lf84/ds;)V

    invoke-virtual/range {v19 .. v19}, Lg04/f;->CJ()Ljava/lang/String;

    move-result-object v0

    iget-object v1, v10, Lf84/dt;->B:Ljava/lang/String;

    if-eqz v0, :cond_12

    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    :cond_12
    if-eqz v2, :cond_1e

    invoke-virtual {v8, v3}, Lf84/dl;->T(Ljava/lang/String;)V

    goto/16 :goto_7

    :cond_13
    const/4 v6, 0x0

    if-eqz p3, :cond_14

    invoke-virtual/range {p1 .. p1}, Lf84/dl;->FR()Lp83/l;

    move-result-object v4

    move-object/from16 v7, p3

    invoke-static {v4, v7}, Ld98/fq;->H(Lp83/l;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lj18/bj9;

    if-eqz v4, :cond_14

    iget-object v6, v4, Lj18/bj9;->K1:Lj18/b97;

    :cond_14
    instance-of v4, v6, Lj18/b94;

    nop

    if-eqz v4, :cond_15

    check-cast v6, Lj18/b94;

    goto :goto_6

    :cond_15
    const/4 v6, 0x0

    :goto_6
    const/4 v4, 0x0

    if-eqz v6, :cond_16

    iget-object v4, v6, Lj18/b94;->B:Ljava/lang/String;

    :cond_16
    const/4 v7, 0x0

    if-eqz v4, :cond_1d

    iget-object v6, v0, Lf84/ds;->D:Lp83/l;

    new-instance v10, Lk32/f5;

    invoke-direct {v10, v4}, Lk32/f5;-><init>(Ljava/lang/String;)V

    invoke-interface {v6, v10}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lk32/fm;

    const/4 v10, 0x0

    if-eqz v6, :cond_17

    iget-object v10, v6, Lk32/fm;->B:Ljava/lang/String;

    :cond_17
    const/4 v6, 0x0

    if-eqz v10, :cond_18

    new-instance v6, Lk32/fm;

    invoke-direct {v6, v10}, Lk32/fm;-><init>(Ljava/lang/String;)V

    :cond_18
    const/4 v10, 0x0

    if-eqz v6, :cond_19

    iget-object v10, v6, Lk32/fm;->B:Ljava/lang/String;

    :cond_19
    if-eqz v10, :cond_1d

    new-instance v6, Lk32/fm;

    invoke-direct {v6, v10}, Lk32/fm;-><init>(Ljava/lang/String;)V

    iget-object v10, v6, Lk32/fm;->B:Ljava/lang/String;

    iget-object v12, v0, Lf84/ds;->B:Lf84/dt;

    const/4 v14, 0x0

    if-eqz v12, :cond_1a

    iget-object v14, v12, Lf84/dt;->D:Ljava/lang/String;

    :cond_1a
    const/4 v12, 0x0

    if-eqz v14, :cond_1b

    invoke-static {v10, v14}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v12

    :cond_1b
    if-eqz v12, :cond_1c

    const/4 v6, 0x0

    :cond_1c
    if-eqz v6, :cond_1d

    iget-object v7, v6, Lk32/fm;->B:Ljava/lang/String;

    :cond_1d
    if-eqz v4, :cond_1e

    if-eqz v7, :cond_1e

    iget-object v6, v0, Lf84/ds;->F:Lp83/l;

    new-instance v10, Lk32/f5;

    invoke-direct {v10, v4}, Lk32/f5;-><init>(Ljava/lang/String;)V

    new-instance v4, Lk32/fm;

    invoke-direct {v4, v7}, Lk32/fm;-><init>(Ljava/lang/String;)V

    invoke-interface {v6, v10, v4}, Lp83/l;->BB(Ljava/lang/Object;Ljava/lang/Object;)Lp83/l;

    move-result-object v4

    const/4 v6, 0x0

    const/16 v7, 0x37

    invoke-static/range {v0 .. v7}, Lf84/ds;->B38(Lf84/ds;Lf84/dt;Lp83/l;Lp83/l;Lp83/l;Lp83/l;Lp83/l;I)Lf84/ds;

    move-result-object v0

    invoke-virtual {v8, v0}, Lf84/dl;->G8(Lf84/ds;)V

    :cond_1e
    :goto_7
    sget-object v0, Lf88/kq;->CH:Lf88/kq;

    invoke-static {v8, v0, v9}, Lf89/p;->CR(Lg04/h;Lf88/ks;Ljava/lang/String;)V

    new-instance v0, Lk32/d5;

    invoke-direct {v0, v9}, Lk32/d5;-><init>(Ljava/lang/String;)V

    invoke-static {v0}, Lp52/v;->B1(Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v0

    new-instance v1, Lf14/c3;

    const/4 v2, 0x2

    invoke-direct {v1, v8, v2}, Lf14/c3;-><init>(Lf84/dl;B)V

    invoke-static {v8, v0, v1}, Lf89/p;->CL(Lg04/h;Ljava/util/Set;Lp69/g;)V

    if-eqz v13, :cond_1f

    invoke-virtual/range {p0 .. p1}, Lcom/anthropic/claude/conversation/channel/f;->DJ(Lf84/dl;)V

    :cond_1f
    invoke-virtual/range {v19 .. v19}, Lg04/f;->BC()Lp83/l;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :cond_20
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    const/4 v3, 0x0

    if-eqz v0, :cond_21

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v0, v3

    check-cast v0, Ljava/util/Map$Entry;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lf88/tp;

    invoke-virtual {v1}, Lf88/tp;->J()Z

    move-result v1

    if-nez v1, :cond_20

    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lf88/tp;

    iget-object v0, v0, Lf88/tp;->C:Ljava/lang/String;

    invoke-static {v0, v9}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_20

    :cond_21
    check-cast v3, Ljava/util/Map$Entry;

    if-nez v3, :cond_22

    return-void

    :cond_22
    invoke-virtual/range {v19 .. v19}, Lg04/f;->BC()Lp83/l;

    move-result-object v4

    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v5

    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v9

    const/4 v10, 0x0

    const/4 v12, 0x0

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

    const/16 v23, 0x0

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

    const/16 v39, 0x0

    const/16 v40, 0x0

    const/16 v41, 0x0

    const/16 v42, 0x0

    const/16 v43, 0x0

    const/16 v44, 0x0

    const/16 v45, 0x0

    const/16 v46, 0x0

    const/16 v47, 0x0

    const/16 v48, 0x0

    const/16 v49, 0x0

    const/16 v50, 0x0

    const/16 v51, 0x0

    const/16 v52, 0x0

    const/16 v53, 0x0

    const/16 v54, 0x0

    const v56, 0xffff

    if-eqz v11, :cond_23

    check-cast v9, Lf88/tp;

    const/16 v38, 0x0

    const/16 v55, -0x3

    invoke-static/range {v9 .. v56}, Lf88/tp;->B(Lf88/tp;Lf88/tq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;ILjava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Lf88/jg;Lf88/tm;Ljava/lang/Long;Ljava/lang/Long;Lf88/jh;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Long;ZLf88/p;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;ILjava/lang/String;ZZIIILf60/d8;Ljava/lang/Long;Ljava/lang/Long;ZLf88/dj;Lc70/mp;Lc89/q;Ljava/lang/Long;Ljava/lang/Long;Lf88/tt;II)Lf88/tp;

    move-result-object v0

    goto :goto_8

    :cond_23
    check-cast v9, Lf88/tp;

    const/4 v11, 0x0

    const/16 v38, 0x1

    const v55, -0x40000001    # -1.9999999f

    invoke-static/range {v9 .. v56}, Lf88/tp;->B(Lf88/tp;Lf88/tq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;ILjava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Lf88/jg;Lf88/tm;Ljava/lang/Long;Ljava/lang/Long;Lf88/jh;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Long;ZLf88/p;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;ILjava/lang/String;ZZIIILf60/d8;Ljava/lang/Long;Ljava/lang/Long;ZLf88/dj;Lc70/mp;Lc89/q;Ljava/lang/Long;Ljava/lang/Long;Lf88/tt;II)Lf88/tp;

    move-result-object v0

    :goto_8
    invoke-interface {v4, v5, v0}, Lp83/l;->BB(Ljava/lang/Object;Ljava/lang/Object;)Lp83/l;

    move-result-object v0

    invoke-virtual {v8, v0}, Lf84/dl;->B3(Lp83/l;)V

    return-void
.end method

.method public final DQ(Lg04/bf;Ljava/util/Set;)V
    .locals 18

    .line 1
    invoke-virtual/range {p1 .. p1}, Lg04/bf;->B()V

    .line 2
    .line 3
    .line 4
    move-object/from16 v0, p1

    .line 5
    .line 6
    iget-object v8, v0, Lg04/bf;->C:Lf60/db;

    .line 7
    .line 8
    check-cast v8, Lf84/dl;

    .line 9
    .line 10
    iget-object v0, v8, Lf84/dl;->B:Lg04/f;

    .line 11
    .line 12
    invoke-virtual {v0}, Lg04/f;->C9()Lp83/j;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    new-instance v4, Ljava/util/ArrayList;

    .line 17
    .line 18
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 19
    .line 20
    .line 21
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 22
    .line 23
    .line 24
    move-result-object v16

    .line 25
    :cond_0
    :goto_0
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    .line 26
    .line 27
    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_1

    .line 30
    .line 31
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 32
    .line 33
    .line 34
    move-result-object v0

    .line 35
    instance-of v1, v0, Lf88/kt;

    .line 36
    .line 37
    if-eqz v1, :cond_0

    .line 38
    .line 39
    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    new-instance v7, Ljava/util/ArrayList;

    .line 44
    .line 45
    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 46
    .line 47
    .line 48
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 49
    .line 50
    .line 51
    move-result v6

    .line 52
    const/4 v3, 0x0

    .line 53
    :cond_2
    :goto_1
    if-ge v3, v6, :cond_3

    .line 54
    .line 55
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 56
    .line 57
    .line 58
    move-result-object v5

    .line 59
    add-int/lit8 v3, v3, 0x1

    .line 60
    .line 61
    move-object v0, v5

    .line 62
    check-cast v0, Lf88/kt;

    .line 63
    .line 64
    iget-object v1, v0, Lf88/kt;->KB:Lf88/m0;

    .line 65
    .line 66
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 67
    .line 68
    .line 69
    instance-of v1, v1, Lf88/ks;

    .line 70
    .line 71
    if-nez v1, :cond_2

    .line 72
    .line 73
    iget-boolean v0, v0, Lf88/kt;->CL:Z

    .line 74
    .line 75
    if-eqz v0, :cond_2

    .line 76
    .line 77
    invoke-virtual {v7, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 78
    .line 79
    .line 80
    goto :goto_1

    .line 81
    :cond_3
    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    .line 82
    .line 83
    .line 84
    move-result v17

    .line 85
    const/4 v6, 0x0

    .line 86
    :cond_4
    :goto_2
    move/from16 v0, v17

    .line 87
    .line 88
    if-ge v6, v0, :cond_17

    .line 89
    .line 90
    invoke-virtual {v7, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object v5

    .line 94
    add-int/lit8 v6, v6, 0x1

    .line 95
    .line 96
    check-cast v5, Lf88/kt;

    .line 97
    .line 98
    iget-object v3, v5, Lf88/kt;->CH:Ljava/lang/String;

    .line 99
    .line 100
    iget-object v4, v5, Lf88/kt;->CG:Lf88/k3;

    .line 101
    .line 102
    if-eqz v3, :cond_4

    .line 103
    .line 104
    iget-object v10, v8, Lf84/dl;->B8:Lh9/cj;

    .line 105
    .line 106
    iget-object v0, v8, Lf84/dl;->B:Lg04/f;

    .line 107
    .line 108
    invoke-virtual {v0}, Lg04/f;->C1()Lf88/dx;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    const/4 v9, 0x0

    .line 113
    if-eqz v0, :cond_5

    .line 114
    .line 115
    iget-object v0, v0, Lf88/dx;->B:Lp83/l;

    .line 116
    .line 117
    if-eqz v0, :cond_5

    .line 118
    .line 119
    invoke-static {v0, v3}, Ld98/fq;->H(Lp83/l;Ljava/lang/String;)Ljava/lang/Object;

    .line 120
    .line 121
    .line 122
    move-result-object v9

    .line 123
    check-cast v9, Lf88/k3;

    .line 124
    .line 125
    :cond_5
    if-eqz v9, :cond_4

    .line 126
    .line 127
    invoke-virtual {v8}, Lf84/dl;->G1()Lf84/ds;

    .line 128
    .line 129
    .line 130
    move-result-object v0

    .line 131
    iget-object v3, v0, Lf84/ds;->B:Lf84/dt;

    .line 132
    .line 133
    const/4 v2, 0x0

    .line 134
    if-eqz v3, :cond_7

    .line 135
    .line 136
    iget-object v0, v3, Lf84/dt;->B:Ljava/lang/String;

    .line 137
    .line 138
    iget-object v1, v4, Lf88/k3;->B:Ljava/lang/String;

    .line 139
    .line 140
    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 141
    .line 142
    .line 143
    move-result v0

    .line 144
    if-nez v0, :cond_6

    .line 145
    .line 146
    const/4 v3, 0x0

    .line 147
    :cond_6
    if-eqz v3, :cond_7

    .line 148
    .line 149
    iget-object v2, v3, Lf84/dt;->C:Ljava/lang/String;

    .line 150
    .line 151
    :cond_7
    move-object/from16 v0, p0

    .line 152
    .line 153
    invoke-virtual {v0, v8, v9, v2}, Lcom/anthropic/claude/conversation/channel/f;->B2(Lf84/dl;Lf88/k3;Ljava/lang/String;)Lb09/b;

    .line 154
    .line 155
    .line 156
    move-result-object v0

    .line 157
    if-nez v0, :cond_8

    .line 158
    .line 159
    invoke-virtual {v10}, Lh9/cj;->getValue()Ljava/lang/Object;

    .line 160
    .line 161
    .line 162
    move-result-object v0

    .line 163
    check-cast v0, Lp83/n;

    .line 164
    .line 165
    iget-object v1, v4, Lf88/k3;->B:Ljava/lang/String;

    .line 166
    .line 167
    iget-object v3, v4, Lf88/k3;->B:Ljava/lang/String;

    .line 168
    .line 169
    new-instance v2, Lk32/d5;

    .line 170
    .line 171
    invoke-direct {v2, v1}, Lk32/d5;-><init>(Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    invoke-interface {v0, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 175
    .line 176
    .line 177
    move-result v0

    .line 178
    if-nez v0, :cond_4

    .line 179
    .line 180
    invoke-virtual {v10}, Lh9/cj;->getValue()Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object v0

    .line 184
    check-cast v0, Lp83/n;

    .line 185
    .line 186
    new-instance v1, Lk32/d5;

    .line 187
    .line 188
    invoke-direct {v1, v3}, Lk32/d5;-><init>(Ljava/lang/String;)V

    .line 189
    .line 190
    .line 191
    invoke-interface {v0, v1}, Lp83/n;->DB(Ljava/lang/Object;)Lp83/n;

    .line 192
    .line 193
    .line 194
    move-result-object v0

    .line 195
    invoke-virtual {v10, v0}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    .line 196
    .line 197
    .line 198
    new-instance v0, Lf84/dh;

    .line 199
    .line 200
    invoke-direct {v0, v3}, Lf84/dh;-><init>(Ljava/lang/String;)V

    .line 201
    .line 202
    .line 203
    move-object/from16 v1, p1

    .line 204
    .line 205
    invoke-virtual {v1, v0}, Lg04/bf;->D(Lg04/b6;)V

    .line 206
    .line 207
    .line 208
    goto :goto_2

    .line 209
    :cond_8
    iget-object v10, v0, Lb09/b;->CG:Ljava/lang/String;

    .line 210
    .line 211
    invoke-virtual {v8}, Lf84/dl;->G1()Lf84/ds;

    .line 212
    .line 213
    .line 214
    move-result-object v0

    .line 215
    iget-object v0, v0, Lf84/ds;->B:Lf84/dt;

    .line 216
    .line 217
    if-eqz v0, :cond_16

    .line 218
    .line 219
    iget-object v1, v0, Lf84/dt;->B:Ljava/lang/String;

    .line 220
    .line 221
    iget-object v2, v4, Lf88/k3;->B:Ljava/lang/String;

    .line 222
    .line 223
    invoke-static {v1, v2}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 224
    .line 225
    .line 226
    move-result v1

    .line 227
    if-nez v1, :cond_9

    .line 228
    .line 229
    const/4 v0, 0x0

    .line 230
    :cond_9
    if-eqz v0, :cond_16

    .line 231
    .line 232
    iget-object v4, v0, Lf84/dt;->G:Ljava/util/List;

    .line 233
    .line 234
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 235
    .line 236
    .line 237
    move-result v1

    .line 238
    const/4 v2, 0x1

    .line 239
    if-gt v1, v2, :cond_a

    .line 240
    .line 241
    const/4 v4, 0x0

    .line 242
    :cond_a
    if-eqz v4, :cond_16

    .line 243
    .line 244
    if-eqz v10, :cond_16

    .line 245
    .line 246
    invoke-virtual {v8}, Lf84/dl;->FR()Lp83/l;

    .line 247
    .line 248
    .line 249
    move-result-object v1

    .line 250
    invoke-static {v1, v10}, Ld98/fq;->H(Lp83/l;Ljava/lang/String;)Ljava/lang/Object;

    .line 251
    .line 252
    .line 253
    move-result-object v3

    .line 254
    check-cast v3, Lj18/bj9;

    .line 255
    .line 256
    if-eqz v3, :cond_16

    .line 257
    .line 258
    iget-object v11, v3, Lj18/bj9;->K1:Lj18/b97;

    .line 259
    .line 260
    instance-of v1, v11, Lj18/b94;

    .line 261
    .line 262
    const/4 v2, 0x0

    .line 263
    if-eqz v1, :cond_b

    .line 264
    .line 265
    move-object v2, v11

    .line 266
    check-cast v2, Lj18/b94;

    .line 267
    .line 268
    :cond_b
    const/4 v1, 0x0

    .line 269
    if-eqz v2, :cond_c

    .line 270
    .line 271
    iget-object v1, v2, Lj18/b94;->B:Ljava/lang/String;

    .line 272
    .line 273
    :cond_c
    iget-object v2, v0, Lf84/dt;->C:Ljava/lang/String;

    .line 274
    .line 275
    const/4 v9, 0x0

    .line 276
    if-eqz v1, :cond_d

    .line 277
    .line 278
    invoke-virtual {v1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 279
    .line 280
    .line 281
    move-result v9

    .line 282
    :cond_d
    if-eqz v9, :cond_16

    .line 283
    .line 284
    invoke-static {v8}, Lcom/anthropic/claude/conversation/channel/f;->CP(Lf84/dl;)Ljava/util/ArrayList;

    .line 285
    .line 286
    .line 287
    move-result-object v14

    .line 288
    new-instance v12, Ljava/util/ArrayList;

    .line 289
    .line 290
    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    .line 291
    .line 292
    .line 293
    invoke-virtual {v14}, Ljava/util/ArrayList;->size()I

    .line 294
    .line 295
    .line 296
    move-result v2

    .line 297
    const/4 v9, 0x0

    .line 298
    :cond_e
    :goto_3
    if-ge v9, v2, :cond_f

    .line 299
    .line 300
    invoke-virtual {v14, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 301
    .line 302
    .line 303
    move-result-object v15

    .line 304
    add-int/lit8 v9, v9, 0x1

    .line 305
    .line 306
    move-object v13, v15

    .line 307
    check-cast v13, Lj18/bj9;

    .line 308
    .line 309
    iget-boolean v1, v13, Lj18/bj9;->K0:Z

    .line 310
    .line 311
    if-eqz v1, :cond_e

    .line 312
    .line 313
    iget-object v1, v13, Lj18/bj9;->K1:Lj18/b97;

    .line 314
    .line 315
    invoke-static {v1, v11}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 316
    .line 317
    .line 318
    move-result v1

    .line 319
    if-eqz v1, :cond_e

    .line 320
    .line 321
    sget-object v1, Lf84/dq;->B:Lp55/b;

    .line 322
    .line 323
    iget-object v1, v1, Lp55/b;->CF:[Lp69/g;

    .line 324
    .line 325
    invoke-static {v13, v3, v1}, Lp55/c;->F(Ljava/lang/Object;Ljava/lang/Object;[Lp69/g;)I

    .line 326
    .line 327
    .line 328
    move-result v1

    .line 329
    if-ltz v1, :cond_e

    .line 330
    .line 331
    invoke-virtual {v12, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 332
    .line 333
    .line 334
    goto :goto_3

    .line 335
    :cond_f
    sget-object v1, Lf84/dq;->B:Lp55/b;

    .line 336
    .line 337
    invoke-static {v12, v1}, Lp52/b2;->DD(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    .line 338
    .line 339
    .line 340
    move-result-object v1

    .line 341
    new-instance v3, Ljava/util/ArrayList;

    .line 342
    .line 343
    const/16 v2, 0xa

    .line 344
    .line 345
    invoke-static {v1, v2}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    .line 346
    .line 347
    .line 348
    move-result v2

    .line 349
    invoke-direct {v3, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 350
    .line 351
    .line 352
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 353
    .line 354
    .line 355
    move-result-object v16

    .line 356
    :goto_4
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    .line 357
    .line 358
    .line 359
    move-result v1

    .line 360
    if-eqz v1, :cond_11

    .line 361
    .line 362
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 363
    .line 364
    .line 365
    move-result-object v1

    .line 366
    check-cast v1, Lj18/bj9;

    .line 367
    .line 368
    iget-object v1, v1, Lj18/bj9;->K2:Lj18/bc8;

    .line 369
    .line 370
    instance-of v2, v1, Lj18/bc4;

    .line 371
    .line 372
    if-eqz v2, :cond_10

    .line 373
    .line 374
    check-cast v1, Lj18/bc4;

    .line 375
    .line 376
    goto :goto_5

    .line 377
    :cond_10
    const/4 v1, 0x0

    .line 378
    :goto_5
    if-eqz v1, :cond_16

    .line 379
    .line 380
    iget-object v1, v1, Lj18/bc4;->B:Ljava/lang/String;

    .line 381
    .line 382
    if-eqz v1, :cond_16

    .line 383
    .line 384
    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 385
    .line 386
    .line 387
    goto :goto_4

    .line 388
    :cond_11
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 389
    .line 390
    .line 391
    move-result v1

    .line 392
    invoke-interface {v4}, Ljava/util/List;->size()I

    .line 393
    .line 394
    .line 395
    move-result v2

    .line 396
    if-lt v1, v2, :cond_12

    .line 397
    .line 398
    :goto_6
    const/4 v1, 0x0

    .line 399
    goto :goto_7

    .line 400
    :cond_12
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 401
    .line 402
    .line 403
    move-result v12

    .line 404
    const/4 v9, 0x0

    .line 405
    const/4 v11, 0x0

    .line 406
    :cond_13
    if-ge v9, v12, :cond_15

    .line 407
    .line 408
    invoke-virtual {v3, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 409
    .line 410
    .line 411
    move-result-object v1

    .line 412
    add-int/lit8 v9, v9, 0x1

    .line 413
    .line 414
    add-int/lit8 v16, v11, 0x1

    .line 415
    .line 416
    if-ltz v11, :cond_14

    .line 417
    .line 418
    check-cast v1, Ljava/lang/String;

    .line 419
    .line 420
    invoke-static {v1}, Lf04/f0;->BQ(Ljava/lang/String;)Ljava/lang/String;

    .line 421
    .line 422
    .line 423
    move-result-object v1

    .line 424
    invoke-interface {v4, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 425
    .line 426
    .line 427
    move-result-object v2

    .line 428
    check-cast v2, Ljava/lang/String;

    .line 429
    .line 430
    invoke-static {v2}, Lf04/f0;->BQ(Ljava/lang/String;)Ljava/lang/String;

    .line 431
    .line 432
    .line 433
    move-result-object v2

    .line 434
    invoke-static {v1, v2}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 435
    .line 436
    .line 437
    move-result v1

    .line 438
    move/from16 v11, v16

    .line 439
    .line 440
    if-nez v1, :cond_13

    .line 441
    .line 442
    goto :goto_6

    .line 443
    :cond_14
    invoke-static {}, Lp52/v;->B3()V

    .line 444
    .line 445
    .line 446
    const/4 v0, 0x0

    .line 447
    throw v0

    .line 448
    :cond_15
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 449
    .line 450
    .line 451
    move-result v1

    .line 452
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 453
    .line 454
    .line 455
    move-result-object v1

    .line 456
    :goto_7
    if-eqz v1, :cond_16

    .line 457
    .line 458
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    .line 459
    .line 460
    .line 461
    move-result v3

    .line 462
    iget v1, v0, Lf84/dt;->J:I

    .line 463
    .line 464
    if-eq v3, v1, :cond_4

    .line 465
    .line 466
    const/4 v1, 0x0

    .line 467
    const/4 v2, 0x0

    .line 468
    const/4 v4, 0x0

    .line 469
    const/16 v5, 0xbf

    .line 470
    .line 471
    invoke-static/range {v0 .. v5}, Lf84/dt;->B38(Lf84/dt;Ljava/lang/String;Ljava/util/List;ILjava/lang/Long;I)Lf84/dt;

    .line 472
    .line 473
    .line 474
    move-result-object v0

    .line 475
    invoke-static {v8, v0}, Lcom/anthropic/claude/conversation/channel/f;->DV(Lf84/dl;Lf84/dt;)V

    .line 476
    .line 477
    .line 478
    goto/16 :goto_2

    .line 479
    .line 480
    :cond_16
    move-object/from16 v0, p2

    .line 481
    .line 482
    move-object/from16 v1, p0

    .line 483
    .line 484
    invoke-virtual {v1, v8, v5, v10, v0}, Lcom/anthropic/claude/conversation/channel/f;->DP(Lf84/dl;Lf88/kt;Ljava/lang/String;Ljava/util/Set;)V

    .line 485
    .line 486
    .line 487
    goto/16 :goto_2

    .line 488
    .line 489
    :cond_17
    return-void
.end method

.method public final DR(Lf84/dl;Lf88/kt;Ljava/lang/String;)V
    .locals 4

    iget-object v3, p2, Lf88/kt;->CH:Ljava/lang/String;

    const/4 v2, 0x0

    if-eqz v3, :cond_1

    iget-object v0, p1, Lf84/dl;->B:Lg04/f;

    invoke-virtual {v0}, Lg04/f;->C1()Lf88/dx;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    iget-object v0, v0, Lf88/dx;->B:Lp83/l;

    if-eqz v0, :cond_0

    invoke-static {v0, v3}, Ld98/fq;->H(Lp83/l;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lf88/k3;

    :cond_0
    if-eqz v1, :cond_1

    invoke-virtual {p0, p1, v1, p3}, Lcom/anthropic/claude/conversation/channel/f;->B2(Lf84/dl;Lf88/k3;Ljava/lang/String;)Lb09/b;

    move-result-object p3

    if-eqz p3, :cond_1

    iget-object v2, p3, Lb09/b;->CG:Ljava/lang/String;

    :cond_1
    sget-object v0, Lp52/bc_;->CF:Lp52/bc_;

    invoke-virtual {p0, p1, p2, v2, v0}, Lcom/anthropic/claude/conversation/channel/f;->DP(Lf84/dl;Lf88/kt;Ljava/lang/String;Ljava/util/Set;)V

    return-void
.end method

.method public final DT(Lf84/x;Lp69/b;Lp69/g;Lf41/d2;)Ljava/lang/Object;
    .locals 8

    iget-object v3, p4, Lf41/d2;->CG:Ljava/lang/Object;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-byte v0, p4, Lf41/d2;->CH:B

    sget-object v6, Lp51/b2;->B:Lp51/b2;

    sget-object v5, Lp59/b;->CF:Lp59/b;

    const/4 v1, 0x1

    if-eqz v0, :cond_1

    iget-object v4, p4, Lf41/d2;->CK:Ljava/lang/Object;

    check-cast v4, Lcom/anthropic/claude/conversation/channel/c;

    if-eq v0, v1, :cond_0

    return-object v6

    :cond_0
    iget-object p1, p4, Lf41/d2;->CJ:Ljava/lang/Object;

    check-cast p1, Lf84/x;

    goto :goto_0

    :cond_1
    new-instance v4, Lcom/anthropic/claude/conversation/channel/c;

    invoke-direct {v4, p0, p1, p2}, Lcom/anthropic/claude/conversation/channel/c;-><init>(Lcom/anthropic/claude/conversation/channel/f;Lf84/x;Lp69/b;)V

    new-instance v3, Lf36/xz;

    const/16 v0, 0x16

    invoke-direct {v3, v4, v0}, Lf36/xz;-><init>(Ljava/lang/Object;B)V

    new-instance v7, Lf34/kp;

    const/16 v0, 0x11

    invoke-direct {v7, p0, p3, v0}, Lf34/kp;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    iput-object p1, p4, Lf41/d2;->CJ:Ljava/lang/Object;

    iput-object v4, p4, Lf41/d2;->CK:Ljava/lang/Object;

    iput-byte v1, p4, Lf41/d2;->CH:B

    new-instance v0, Lf41/d2;

    const/16 v2, 0x14

    invoke-direct {v0, p0, p4, v2}, Lf41/d2;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {p0, v3, v7, v0}, Lcom/anthropic/claude/conversation/channel/f;->D3(Lp69/j;Lp69/g;Lf41/d2;)Ljava/lang/Object;

    move-result-object v3

    if-eq v3, v5, :cond_3

    :goto_0
    check-cast v3, Ld27/g;

    if-eqz v3, :cond_4

    instance-of v0, v3, Ld27/d;

    iget-object v7, p0, Lcom/anthropic/claude/conversation/channel/f;->KF:Lg04/b2;

    const/4 v2, 0x0

    if-eqz v0, :cond_2

    new-instance v0, Lf84/cc;

    invoke-direct {v0, v4, v3, v1}, Lf84/cc;-><init>(Lp69/j;Ld27/g;B)V

    iput-object v2, p4, Lf41/d2;->CJ:Ljava/lang/Object;

    iput-object v2, p4, Lf41/d2;->CK:Ljava/lang/Object;

    const/4 v1, 0x2

    iput-byte v1, p4, Lf41/d2;->CH:B

    invoke-virtual {v7, v0, p4}, Lg04/b2;->G(Lp69/g;Lp58/f;)Ljava/lang/Object;

    move-result-object p4

    if-ne p4, v5, :cond_4

    goto :goto_1

    :cond_2
    new-instance v0, Lf84/cd;

    invoke-direct {v0, p0, p1, v2}, Lf84/cd;-><init>(Lcom/anthropic/claude/conversation/channel/f;Lf84/x;B)V

    iput-object v2, p4, Lf41/d2;->CJ:Ljava/lang/Object;

    iput-object v2, p4, Lf41/d2;->CK:Ljava/lang/Object;

    const/4 v1, 0x3

    iput-byte v1, p4, Lf41/d2;->CH:B

    invoke-virtual {v7, v0, p4}, Lg04/b2;->G(Lp69/g;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v5, :cond_4

    :cond_3
    :goto_1
    return-object v5

    :cond_4
    return-object v6
.end method

.method public final DW(Lg04/bf;Ljava/lang/String;)V
    .locals 8

    invoke-virtual {p1}, Lg04/bf;->B()V

    iget-object v2, p1, Lg04/bf;->C:Lf60/db;

    check-cast v2, Lf84/dl;

    iget-object v0, v2, Lf84/dl;->BF:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lf84/bh;

    if-eqz v3, :cond_4

    iget-object v0, v3, Lf84/bh;->D:Lp83/n;

    new-instance v1, Lk32/f5;

    invoke-direct {v1, p2}, Lk32/f5;-><init>(Ljava/lang/String;)V

    invoke-interface {v0, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    const/4 v3, 0x0

    :cond_0
    if-eqz v3, :cond_4

    iget-object v5, v3, Lf84/bh;->C:Lk26/s;

    iget-wide v6, v3, Lf84/bh;->B:J

    new-instance v4, Lf84/bh;

    iget-object v0, v3, Lf84/bh;->D:Lp83/n;

    new-instance v1, Lk32/f5;

    invoke-direct {v1, p2}, Lk32/f5;-><init>(Ljava/lang/String;)V

    invoke-interface {v0, v1}, Lp83/n;->remove(Ljava/lang/Object;)Lp83/n;

    move-result-object v0

    invoke-direct {v4, v6, v7, v5, v0}, Lf84/bh;-><init>(JLk26/s;Lp83/n;)V

    check-cast v0, Lp52/b;

    invoke-virtual {v0}, Lp52/b;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_1

    const/4 v4, 0x0

    :cond_1
    invoke-virtual {v2, v4}, Lf84/dl;->G5(Lf84/bh;)V

    iget-object v0, v2, Lf84/dl;->BF:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lf84/bh;

    if-nez v0, :cond_4

    invoke-static {v2}, Lf60/dc;->G(Lf60/db;)Lf88/kv;

    move-result-object v0

    if-eqz v0, :cond_2

    iget-wide v0, v0, Lf88/kv;->D:J

    cmp-long v0, v0, v6

    if-nez v0, :cond_2

    invoke-static {v2}, Lf60/dc;->G(Lf60/db;)Lf88/kv;

    move-result-object v0

    if-eqz v0, :cond_2

    sget-object v1, Lf88/kq;->CH:Lf88/kq;

    iget-wide v3, v0, Lf88/kv;->D:J

    invoke-static {v2, v1, v3, v4}, Lg04/b8;->BH(Lg04/h;Lf88/ks;J)V

    invoke-static {v2}, Lg04/b8;->J(Lg04/h;)V

    :cond_2
    invoke-static {v5}, Lf04/fh;->B9(Lk26/s;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v2, v0}, Lf04/fh;->BF(Lf84/dl;Ljava/lang/String;)Ljava/util/ArrayList;

    move-result-object p2

    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    move-result v3

    const/4 v0, 0x0

    :goto_0
    if-ge v0, v3, :cond_3

    invoke-virtual {p2, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    add-int/lit8 v0, v0, 0x1

    check-cast v1, Lf88/kt;

    invoke-static {p0, v2, v1}, Lcom/anthropic/claude/conversation/channel/f;->DS(Lcom/anthropic/claude/conversation/channel/f;Lf84/dl;Lf88/kt;)V

    goto :goto_0

    :cond_3
    invoke-static {p1}, Lcom/anthropic/claude/conversation/channel/f;->DH(Lg04/bf;)V

    :cond_4
    return-void
.end method

.method public final DX(Lf84/dl;Lf84/dt;)V
    .locals 4

    iget-object v3, p1, Lf84/dl;->B:Lg04/f;

    iget-object v0, v3, Lg04/f;->G:Lf88/f7;

    iget-object v1, p2, Lf84/dt;->B:Ljava/lang/String;

    new-instance v2, Lk32/d5;

    invoke-direct {v2, v1}, Lk32/d5;-><init>(Ljava/lang/String;)V

    invoke-static {v2}, Lp52/v;->B1(Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v1

    invoke-virtual {v0, v1}, Lf88/f7;->J(Ljava/util/Set;)V

    invoke-virtual {v3}, Lg04/f;->CJ()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p2, Lf84/dt;->B:Ljava/lang/String;

    const/4 v2, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    :cond_0
    if-eqz v2, :cond_1

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Lf84/dl;->T(Ljava/lang/String;)V

    :cond_1
    invoke-virtual {p1}, Lf84/dl;->G1()Lf84/ds;

    move-result-object v0

    invoke-virtual {v0}, Lf84/ds;->B39()Lf84/ds;

    move-result-object v0

    invoke-virtual {p1, v0}, Lf84/dl;->G8(Lf84/ds;)V

    iget v0, p2, Lf84/dt;->J:I

    if-lez v0, :cond_2

    iget-object v0, p2, Lf84/dt;->B:Ljava/lang/String;

    invoke-static {p1, v0}, Lcom/anthropic/claude/conversation/channel/f;->D2(Lf84/dl;Ljava/lang/String;)Lf88/kt;

    move-result-object v0

    if-eqz v0, :cond_2

    iget-object p2, p2, Lf84/dt;->C:Ljava/lang/String;

    invoke-virtual {p0, p1, v0, p2}, Lcom/anthropic/claude/conversation/channel/f;->DR(Lf84/dl;Lf88/kt;Ljava/lang/String;)V

    :cond_2
    return-void
.end method

.method public final F()Lf60/db;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/conversation/channel/f;->KF:Lg04/b2;

    iget-object v0, v0, Lg04/b2;->N:Lg04/h;

    return-object v0
.end method

.method public final F0(Lf84/dl;Ljava/lang/String;)V
    .locals 12

    .line 1
    invoke-virtual {p1}, Lf84/dl;->FR()Lp83/l;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v4, p1, Lf84/dl;->T:Lh9/cj;

    .line 6
    .line 7
    invoke-interface {v0}, Lp83/l;->builder()Lp83/k;

    .line 8
    .line 9
    .line 10
    move-result-object v5

    .line 11
    move-object v0, v5

    .line 12
    check-cast v0, Lp52/n;

    .line 13
    .line 14
    invoke-virtual {v0}, Lp52/n;->F()Ljava/util/Collection;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Ljava/lang/Iterable;

    .line 19
    .line 20
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 21
    .line 22
    .line 23
    move-result-object v3

    .line 24
    :cond_0
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 25
    .line 26
    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_3

    .line 29
    .line 30
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 31
    .line 32
    .line 33
    move-result-object v0

    .line 34
    check-cast v0, Lj18/bj9;

    .line 35
    .line 36
    iget-object v1, v0, Lj18/bj9;->JZ:Ljava/lang/String;

    .line 37
    .line 38
    invoke-static {v1, p2}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    if-nez v1, :cond_2

    .line 43
    .line 44
    invoke-static {v0}, Lf04/f2;->C3(Lj18/bj9;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    const/4 v1, 0x0

    .line 49
    if-eqz v0, :cond_1

    .line 50
    .line 51
    invoke-virtual {v0, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 52
    .line 53
    .line 54
    move-result v1

    .line 55
    :cond_1
    if-eqz v1, :cond_0

    .line 56
    .line 57
    :cond_2
    invoke-interface {v3}, Ljava/util/Iterator;->remove()V

    .line 58
    .line 59
    .line 60
    goto :goto_0

    .line 61
    :cond_3
    invoke-interface {v5}, Lp83/k;->build()Lp83/l;

    .line 62
    .line 63
    .line 64
    move-result-object v0

    .line 65
    iget-object v1, p1, Lf84/dl;->N:Lh9/cj;

    .line 66
    .line 67
    invoke-virtual {v1, v0}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    .line 68
    .line 69
    .line 70
    invoke-virtual {v4}, Lh9/cj;->getValue()Ljava/lang/Object;

    .line 71
    .line 72
    .line 73
    move-result-object v0

    .line 74
    check-cast v0, Lp83/l;

    .line 75
    .line 76
    new-instance v1, Lj18/ds2;

    .line 77
    .line 78
    invoke-direct {v1, p2}, Lj18/ds2;-><init>(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    invoke-interface {v0, v1}, Lp83/l;->remove(Ljava/lang/Object;)Lp83/l;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    invoke-virtual {v4, v0}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {p1}, Lf84/dl;->G0()Lf84/c4;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    iget-object v0, v0, Lf84/c4;->B:Lp83/l;

    .line 93
    .line 94
    invoke-interface {v0}, Lp83/l;->builder()Lp83/k;

    .line 95
    .line 96
    .line 97
    move-result-object v4

    .line 98
    move-object v0, v4

    .line 99
    check-cast v0, Lp52/n;

    .line 100
    .line 101
    invoke-virtual {v0}, Lp52/n;->F()Ljava/util/Collection;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    check-cast v0, Ljava/lang/Iterable;

    .line 106
    .line 107
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 108
    .line 109
    .line 110
    move-result-object v3

    .line 111
    :cond_4
    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 112
    .line 113
    .line 114
    move-result v0

    .line 115
    if-eqz v0, :cond_6

    .line 116
    .line 117
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    check-cast v0, Lj18/k3;

    .line 122
    .line 123
    iget-object v0, v0, Lj18/k3;->K2:Ljava/lang/String;

    .line 124
    .line 125
    const/4 v1, 0x0

    .line 126
    if-eqz v0, :cond_5

    .line 127
    .line 128
    invoke-virtual {v0, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    move-result v1

    .line 132
    :cond_5
    const/4 v0, 0x1

    .line 133
    if-ne v1, v0, :cond_4

    .line 134
    .line 135
    invoke-interface {v3}, Ljava/util/Iterator;->remove()V

    .line 136
    .line 137
    .line 138
    goto :goto_1

    .line 139
    :cond_6
    invoke-interface {v4}, Lp83/k;->build()Lp83/l;

    .line 140
    .line 141
    .line 142
    move-result-object v0

    .line 143
    new-instance v1, Lf84/c4;

    .line 144
    .line 145
    invoke-direct {v1, v0}, Lf84/c4;-><init>(Lp83/l;)V

    .line 146
    .line 147
    .line 148
    iget-object v0, p1, Lf84/dl;->BG:Lh9/cj;

    .line 149
    .line 150
    invoke-virtual {v0, v1}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    .line 151
    .line 152
    .line 153
    iget-object v8, p0, Lcom/anthropic/claude/conversation/channel/f;->KB:Lf84/b1;

    .line 154
    .line 155
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 156
    .line 157
    .line 158
    invoke-virtual {p1}, Lf84/dl;->FN()Lp83/j;

    .line 159
    .line 160
    .line 161
    move-result-object v0

    .line 162
    new-instance v3, Ljava/util/ArrayList;

    .line 163
    .line 164
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 165
    .line 166
    .line 167
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 168
    .line 169
    .line 170
    move-result-object v4

    .line 171
    :cond_7
    :goto_2
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 172
    .line 173
    .line 174
    move-result v0

    .line 175
    if-eqz v0, :cond_9

    .line 176
    .line 177
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 178
    .line 179
    .line 180
    move-result-object v5

    .line 181
    move-object v0, v5

    .line 182
    check-cast v0, Lf84/x;

    .line 183
    .line 184
    iget-object v0, v0, Lf84/x;->F:Ljava/lang/String;

    .line 185
    .line 186
    const/4 v1, 0x0

    .line 187
    if-eqz v0, :cond_8

    .line 188
    .line 189
    invoke-virtual {v0, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 190
    .line 191
    .line 192
    move-result v1

    .line 193
    :cond_8
    if-nez v1, :cond_7

    .line 194
    .line 195
    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 196
    .line 197
    .line 198
    goto :goto_2

    .line 199
    :cond_9
    invoke-static {v3}, Lp83/b;->J(Ljava/lang/Iterable;)Lp83/j;

    .line 200
    .line 201
    .line 202
    move-result-object v0

    .line 203
    invoke-virtual {p1, v0}, Lf84/dl;->G4(Lp83/j;)V

    .line 204
    .line 205
    .line 206
    invoke-virtual {p1}, Lf84/dl;->FZ()Lf84/c3;

    .line 207
    .line 208
    .line 209
    move-result-object v3

    .line 210
    iget-object v9, v3, Lf84/c3;->B:Lp83/l;

    .line 211
    .line 212
    iget-object v10, v3, Lf84/c3;->G:Lp83/n;

    .line 213
    .line 214
    iget-object v7, v3, Lf84/c3;->F:Lp83/l;

    .line 215
    .line 216
    invoke-interface {v7}, Ljava/util/Map;->values()Ljava/util/Collection;

    .line 217
    .line 218
    .line 219
    move-result-object v0

    .line 220
    check-cast v0, Ljava/lang/Iterable;

    .line 221
    .line 222
    new-instance v5, Ljava/util/ArrayList;

    .line 223
    .line 224
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 225
    .line 226
    .line 227
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 228
    .line 229
    .line 230
    move-result-object v4

    .line 231
    :cond_a
    :goto_3
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    .line 232
    .line 233
    .line 234
    move-result v0

    .line 235
    if-eqz v0, :cond_c

    .line 236
    .line 237
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 238
    .line 239
    .line 240
    move-result-object v6

    .line 241
    move-object v0, v6

    .line 242
    check-cast v0, Lj18/kh;

    .line 243
    .line 244
    iget-object v0, v0, Lj18/kh;->C:Ljava/lang/String;

    .line 245
    .line 246
    const/4 v1, 0x0

    .line 247
    if-eqz v0, :cond_b

    .line 248
    .line 249
    invoke-virtual {v0, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 250
    .line 251
    .line 252
    move-result v1

    .line 253
    :cond_b
    if-eqz v1, :cond_a

    .line 254
    .line 255
    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 256
    .line 257
    .line 258
    goto :goto_3

    .line 259
    :cond_c
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 260
    .line 261
    .line 262
    move-result v11

    .line 263
    move-object v4, v7

    .line 264
    const/4 v6, 0x0

    .line 265
    :goto_4
    if-ge v6, v11, :cond_d

    .line 266
    .line 267
    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 268
    .line 269
    .line 270
    move-result-object v0

    .line 271
    add-int/lit8 v6, v6, 0x1

    .line 272
    .line 273
    check-cast v0, Lj18/kh;

    .line 274
    .line 275
    iget-object v0, v0, Lj18/kh;->B:Ljava/lang/String;

    .line 276
    .line 277
    new-instance v1, Lk32/f5;

    .line 278
    .line 279
    invoke-direct {v1, v0}, Lk32/f5;-><init>(Ljava/lang/String;)V

    .line 280
    .line 281
    .line 282
    invoke-interface {v4, v1}, Lp83/l;->B5(Ljava/lang/Object;)Lp83/l;

    .line 283
    .line 284
    .line 285
    move-result-object v4

    .line 286
    goto :goto_4

    .line 287
    :cond_d
    new-instance v0, Lj18/ds2;

    .line 288
    .line 289
    invoke-direct {v0, p2}, Lj18/ds2;-><init>(Ljava/lang/String;)V

    .line 290
    .line 291
    .line 292
    invoke-interface {v10, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 293
    .line 294
    .line 295
    move-result v0

    .line 296
    if-eqz v0, :cond_e

    .line 297
    .line 298
    new-instance v0, Lj18/ds2;

    .line 299
    .line 300
    invoke-direct {v0, p2}, Lj18/ds2;-><init>(Ljava/lang/String;)V

    .line 301
    .line 302
    .line 303
    invoke-interface {v9, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 304
    .line 305
    .line 306
    move-result v0

    .line 307
    if-nez v0, :cond_e

    .line 308
    .line 309
    if-eq v4, v7, :cond_f

    .line 310
    .line 311
    :cond_e
    new-instance v0, Lf84/c3;

    .line 312
    .line 313
    new-instance v1, Lj18/ds2;

    .line 314
    .line 315
    invoke-direct {v1, p2}, Lj18/ds2;-><init>(Ljava/lang/String;)V

    .line 316
    .line 317
    .line 318
    invoke-interface {v9, v1}, Lp83/l;->B5(Ljava/lang/Object;)Lp83/l;

    .line 319
    .line 320
    .line 321
    move-result-object v1

    .line 322
    iget-object v2, v3, Lf84/c3;->C:Lp83/n;

    .line 323
    .line 324
    iget-object v3, v3, Lf84/c3;->D:Lp83/l;

    .line 325
    .line 326
    new-instance v5, Lj18/ds2;

    .line 327
    .line 328
    invoke-direct {v5, p2}, Lj18/ds2;-><init>(Ljava/lang/String;)V

    .line 329
    .line 330
    .line 331
    invoke-interface {v3, v5}, Lp83/l;->B5(Ljava/lang/Object;)Lp83/l;

    .line 332
    .line 333
    .line 334
    move-result-object v3

    .line 335
    new-instance v5, Lj18/ds2;

    .line 336
    .line 337
    invoke-direct {v5, p2}, Lj18/ds2;-><init>(Ljava/lang/String;)V

    .line 338
    .line 339
    .line 340
    invoke-interface {v10, v5}, Lp83/n;->DB(Ljava/lang/Object;)Lp83/n;

    .line 341
    .line 342
    .line 343
    move-result-object v5

    .line 344
    invoke-direct/range {v0 .. v5}, Lf84/c3;-><init>(Lp83/l;Lp83/n;Lp83/l;Lp83/l;Lp83/n;)V

    .line 345
    .line 346
    .line 347
    move-object v3, v0

    .line 348
    :cond_f
    iget-object v0, p1, Lf84/dl;->C7:Lh9/cj;

    .line 349
    .line 350
    invoke-virtual {v0, v3}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    .line 351
    .line 352
    .line 353
    invoke-virtual {v8}, Lf84/b1;->D()Lf84/d;

    .line 354
    .line 355
    .line 356
    move-result-object v0

    .line 357
    if-eqz v0, :cond_15

    .line 358
    .line 359
    invoke-virtual {p1}, Lf84/dl;->FV()Lf84/bp;

    .line 360
    .line 361
    .line 362
    move-result-object v3

    .line 363
    iget-object v7, v3, Lf84/bp;->C:Lp83/l;

    .line 364
    .line 365
    invoke-interface {v7}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    .line 366
    .line 367
    .line 368
    move-result-object v0

    .line 369
    check-cast v0, Ljava/lang/Iterable;

    .line 370
    .line 371
    new-instance v4, Ljava/util/ArrayList;

    .line 372
    .line 373
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 374
    .line 375
    .line 376
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 377
    .line 378
    .line 379
    move-result-object v5

    .line 380
    :cond_10
    :goto_5
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    .line 381
    .line 382
    .line 383
    move-result v0

    .line 384
    if-eqz v0, :cond_12

    .line 385
    .line 386
    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 387
    .line 388
    .line 389
    move-result-object v6

    .line 390
    move-object v0, v6

    .line 391
    check-cast v0, Ljava/util/Map$Entry;

    .line 392
    .line 393
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 394
    .line 395
    .line 396
    move-result-object v0

    .line 397
    check-cast v0, Lj18/kh;

    .line 398
    .line 399
    iget-object v0, v0, Lj18/kh;->C:Ljava/lang/String;

    .line 400
    .line 401
    const/4 v1, 0x0

    .line 402
    if-eqz v0, :cond_11

    .line 403
    .line 404
    invoke-virtual {v0, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 405
    .line 406
    .line 407
    move-result v1

    .line 408
    :cond_11
    if-eqz v1, :cond_10

    .line 409
    .line 410
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 411
    .line 412
    .line 413
    goto :goto_5

    .line 414
    :cond_12
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 415
    .line 416
    .line 417
    move-result p2

    .line 418
    move-object v5, v7

    .line 419
    const/4 v6, 0x0

    .line 420
    :goto_6
    if-ge v6, p2, :cond_13

    .line 421
    .line 422
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 423
    .line 424
    .line 425
    move-result-object v0

    .line 426
    add-int/lit8 v6, v6, 0x1

    .line 427
    .line 428
    check-cast v0, Ljava/util/Map$Entry;

    .line 429
    .line 430
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 431
    .line 432
    .line 433
    move-result-object v0

    .line 434
    invoke-interface {v5, v0}, Lp83/l;->B5(Ljava/lang/Object;)Lp83/l;

    .line 435
    .line 436
    .line 437
    move-result-object v5

    .line 438
    goto :goto_6

    .line 439
    :cond_13
    if-eq v5, v7, :cond_14

    .line 440
    .line 441
    const/4 v0, 0x0

    .line 442
    const/4 v1, 0x5

    .line 443
    invoke-static {v3, v0, v5, v0, v1}, Lf84/bp;->F(Lf84/bp;Lp83/l;Lp83/l;Lp83/l;I)Lf84/bp;

    .line 444
    .line 445
    .line 446
    move-result-object v3

    .line 447
    :cond_14
    invoke-virtual {p1, v3}, Lf84/dl;->G6(Lf84/bp;)V

    .line 448
    .line 449
    .line 450
    :cond_15
    invoke-virtual {p0, p1}, Lcom/anthropic/claude/conversation/channel/f;->DJ(Lf84/dl;)V

    .line 451
    .line 452
    .line 453
    return-void
.end method

.method public final F1(Lf84/dl;Ljava/lang/String;Ll79/k;)I
    .locals 5

    iget-object p0, p0, Lcom/anthropic/claude/conversation/channel/f;->K2:Lb05/b6;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, Lf84/dl;->FM()Lp83/n;

    move-result-object v0

    new-instance v1, Lk32/d5;

    invoke-direct {v1, p2}, Lk32/d5;-><init>(Ljava/lang/String;)V

    invoke-interface {v0, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    const/16 v1, 0xc8

    if-eqz v0, :cond_4

    const/4 v3, 0x0

    if-eqz p3, :cond_2

    iget-object p0, p3, Ll79/k;->CH:Ljava/lang/Object;

    check-cast p0, Lp80/n;

    if-eqz p0, :cond_2

    invoke-virtual {p1}, Lf84/dl;->FR()Lp83/l;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v4

    check-cast v4, Ljava/lang/Iterable;

    instance-of v0, v4, Ljava/util/Collection;

    if-eqz v0, :cond_0

    move-object v0, v4

    check-cast v0, Ljava/util/Collection;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_2

    :cond_0
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lj18/bj9;

    iget-object v0, v4, Lj18/bj9;->JZ:Ljava/lang/String;

    invoke-static {v0, p2}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {v4}, Lj18/bj9;->B57()Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, v4, Lj18/bj9;->K5:Lp80/n;

    invoke-virtual {v0, p0}, Lp80/n;->B(Lp80/n;)I

    move-result v0

    if-gez v0, :cond_1

    add-int/lit8 v3, v3, 0x1

    if-gez v3, :cond_1

    invoke-static {}, Lp52/v;->B2()V

    const/4 v0, 0x0

    throw v0

    :cond_2
    if-eqz p3, :cond_3

    iget-boolean v0, p3, Ll79/k;->CG:Z

    const/4 v2, 0x1

    if-eq v0, v2, :cond_4

    :cond_3
    if-ge v3, v1, :cond_4

    const/16 v0, 0x32

    return v0

    :cond_4
    return v1
.end method

.method public final F2(Lg04/bf;Ljava/util/List;Z)V
    .locals 59

    .line 1
    invoke-virtual/range {p1 .. p1}, Lg04/bf;->B()V

    .line 2
    .line 3
    .line 4
    move-object/from16 v14, p1

    .line 5
    .line 6
    iget-object v8, v14, Lg04/bf;->C:Lf60/db;

    .line 7
    .line 8
    check-cast v8, Lf84/dl;

    .line 9
    .line 10
    new-instance v3, Ljava/util/ArrayList;

    .line 11
    .line 12
    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 13
    .line 14
    .line 15
    invoke-interface/range {p2 .. p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 16
    .line 17
    .line 18
    move-result-object v16

    .line 19
    :cond_0
    :goto_0
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    .line 20
    .line 21
    .line 22
    move-result v0

    .line 23
    if-eqz v0, :cond_2

    .line 24
    .line 25
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 26
    .line 27
    .line 28
    move-result-object v4

    .line 29
    move-object v0, v4

    .line 30
    check-cast v0, Lj18/bj9;

    .line 31
    .line 32
    invoke-virtual {v8}, Lf84/dl;->FZ()Lf84/c3;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    iget-object v2, v0, Lj18/bj9;->JZ:Ljava/lang/String;

    .line 37
    .line 38
    invoke-virtual {v1, v2}, Lf84/c3;->B(Ljava/lang/String;)Z

    .line 39
    .line 40
    .line 41
    move-result v1

    .line 42
    if-nez v1, :cond_0

    .line 43
    .line 44
    invoke-static {v0}, Lf04/f2;->C3(Lj18/bj9;)Ljava/lang/String;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    if-eqz v0, :cond_1

    .line 49
    .line 50
    new-instance v1, Lj18/ds2;

    .line 51
    .line 52
    invoke-direct {v1, v0}, Lj18/ds2;-><init>(Ljava/lang/String;)V

    .line 53
    .line 54
    .line 55
    invoke-virtual {v8}, Lf84/dl;->FZ()Lf84/c3;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    iget-object v1, v1, Lj18/ds2;->B:Ljava/lang/String;

    .line 60
    .line 61
    invoke-virtual {v0, v1}, Lf84/c3;->B(Ljava/lang/String;)Z

    .line 62
    .line 63
    .line 64
    move-result v0

    .line 65
    const/4 v1, 0x1

    .line 66
    if-eq v0, v1, :cond_0

    .line 67
    .line 68
    :cond_1
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    goto :goto_0

    .line 72
    :cond_2
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    .line 73
    .line 74
    .line 75
    move-result v0

    .line 76
    if-eqz v0, :cond_3

    .line 77
    .line 78
    return-void

    .line 79
    :cond_3
    move-object/from16 v11, p0

    .line 80
    .line 81
    iget-object v0, v11, Lcom/anthropic/claude/conversation/channel/f;->K8:Ll88/cr;

    .line 82
    .line 83
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 84
    .line 85
    .line 86
    new-instance v13, Ljava/util/ArrayList;

    .line 87
    .line 88
    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    .line 89
    .line 90
    .line 91
    new-instance v9, Ljava/util/ArrayList;

    .line 92
    .line 93
    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    .line 94
    .line 95
    .line 96
    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    .line 97
    .line 98
    .line 99
    move-result v7

    .line 100
    const/4 v4, 0x0

    .line 101
    :goto_1
    if-ge v4, v7, :cond_7

    .line 102
    .line 103
    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 104
    .line 105
    .line 106
    move-result-object v6

    .line 107
    add-int/lit8 v4, v4, 0x1

    .line 108
    .line 109
    move-object v5, v6

    .line 110
    check-cast v5, Lj18/bj9;

    .line 111
    .line 112
    const-string v0, "browser_window"

    .line 113
    .line 114
    invoke-static {v5, v0}, Lf84/q;->B(Lj18/bj9;Ljava/lang/String;)Lq14/b4;

    .line 115
    .line 116
    .line 117
    move-result-object v0

    .line 118
    if-nez v0, :cond_5

    .line 119
    .line 120
    iget-object v0, v5, Lj18/bj9;->K1:Lj18/b97;

    .line 121
    .line 122
    instance-of v0, v0, Lj18/b94;

    .line 123
    .line 124
    if-eqz v0, :cond_4

    .line 125
    .line 126
    iget-boolean v0, v5, Lj18/bj9;->L2:Z

    .line 127
    .line 128
    if-eqz v0, :cond_4

    .line 129
    .line 130
    iget-object v0, v5, Lj18/bj9;->K2:Lj18/bc8;

    .line 131
    .line 132
    instance-of v0, v0, Lj18/bc1;

    .line 133
    .line 134
    if-nez v0, :cond_5

    .line 135
    .line 136
    :cond_4
    const-string v0, "thread_progress"

    .line 137
    .line 138
    invoke-static {v5, v0}, Lf84/q;->B(Lj18/bj9;Ljava/lang/String;)Lq14/b4;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    if-eqz v0, :cond_6

    .line 143
    .line 144
    :cond_5
    invoke-virtual {v13, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 145
    .line 146
    .line 147
    goto :goto_1

    .line 148
    :cond_6
    invoke-virtual {v9, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 149
    .line 150
    .line 151
    goto :goto_1

    .line 152
    :cond_7
    new-instance v7, Ljava/util/HashSet;

    .line 153
    .line 154
    invoke-direct {v7}, Ljava/util/HashSet;-><init>()V

    .line 155
    .line 156
    .line 157
    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    .line 158
    .line 159
    .line 160
    move-result v5

    .line 161
    const/4 v3, 0x0

    .line 162
    :cond_8
    :goto_2
    if-ge v3, v5, :cond_c

    .line 163
    .line 164
    invoke-virtual {v9, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 165
    .line 166
    .line 167
    move-result-object v0

    .line 168
    add-int/lit8 v3, v3, 0x1

    .line 169
    .line 170
    check-cast v0, Lj18/bj9;

    .line 171
    .line 172
    iget-object v0, v0, Lj18/bj9;->JX:Ljava/lang/String;

    .line 173
    .line 174
    new-instance v4, Lk32/d5;

    .line 175
    .line 176
    invoke-direct {v4, v0}, Lk32/d5;-><init>(Ljava/lang/String;)V

    .line 177
    .line 178
    .line 179
    iget-object v0, v4, Lk32/d5;->B:Ljava/lang/String;

    .line 180
    .line 181
    invoke-virtual {v8}, Lf84/dl;->FR()Lp83/l;

    .line 182
    .line 183
    .line 184
    move-result-object v1

    .line 185
    invoke-static {v1, v0}, Ld98/fq;->B4(Lp83/l;Ljava/lang/String;)Z

    .line 186
    .line 187
    .line 188
    move-result v0

    .line 189
    if-eqz v0, :cond_9

    .line 190
    .line 191
    const/4 v4, 0x0

    .line 192
    :cond_9
    const/4 v0, 0x0

    .line 193
    if-eqz v4, :cond_a

    .line 194
    .line 195
    iget-object v0, v4, Lk32/d5;->B:Ljava/lang/String;

    .line 196
    .line 197
    :cond_a
    const/4 v1, 0x0

    .line 198
    if-eqz v0, :cond_b

    .line 199
    .line 200
    new-instance v1, Lk32/d5;

    .line 201
    .line 202
    invoke-direct {v1, v0}, Lk32/d5;-><init>(Ljava/lang/String;)V

    .line 203
    .line 204
    .line 205
    :cond_b
    if-eqz v1, :cond_8

    .line 206
    .line 207
    invoke-virtual {v7, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    .line 208
    .line 209
    .line 210
    goto :goto_2

    .line 211
    :cond_c
    if-eqz p3, :cond_e

    .line 212
    .line 213
    invoke-virtual {v8}, Lf84/dl;->FJ()Lp83/n;

    .line 214
    .line 215
    .line 216
    move-result-object v0

    .line 217
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 218
    .line 219
    .line 220
    move-result v0

    .line 221
    if-nez v0, :cond_e

    .line 222
    .line 223
    invoke-virtual {v8}, Lf84/dl;->FJ()Lp83/n;

    .line 224
    .line 225
    .line 226
    move-result-object v5

    .line 227
    new-instance v4, Ljava/util/ArrayList;

    .line 228
    .line 229
    const/16 v0, 0xa

    .line 230
    .line 231
    invoke-static {v9, v0}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    .line 232
    .line 233
    .line 234
    move-result v0

    .line 235
    invoke-direct {v4, v0}, Ljava/util/ArrayList;-><init>(I)V

    .line 236
    .line 237
    .line 238
    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    .line 239
    .line 240
    .line 241
    move-result v6

    .line 242
    const/4 v3, 0x0

    .line 243
    :goto_3
    if-ge v3, v6, :cond_d

    .line 244
    .line 245
    invoke-virtual {v9, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 246
    .line 247
    .line 248
    move-result-object v0

    .line 249
    add-int/lit8 v3, v3, 0x1

    .line 250
    .line 251
    check-cast v0, Lj18/bj9;

    .line 252
    .line 253
    iget-object v0, v0, Lj18/bj9;->JX:Ljava/lang/String;

    .line 254
    .line 255
    invoke-static {v0, v4}, Ld54/ss;->Z(Ljava/lang/String;Ljava/util/ArrayList;)V

    .line 256
    .line 257
    .line 258
    goto :goto_3

    .line 259
    :cond_d
    invoke-interface {v5, v4}, Lp83/n;->D2(Ljava/util/Collection;)Lp83/n;

    .line 260
    .line 261
    .line 262
    move-result-object v0

    .line 263
    iget-object v1, v8, Lf84/dl;->BK:Lh9/cj;

    .line 264
    .line 265
    invoke-virtual {v1, v0}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    .line 266
    .line 267
    .line 268
    :cond_e
    invoke-virtual {v8}, Lf84/dl;->FR()Lp83/l;

    .line 269
    .line 270
    .line 271
    move-result-object v2

    .line 272
    iget-object v1, v8, Lf84/dl;->BV:Lh9/cj;

    .line 273
    .line 274
    iget-object v0, v8, Lf84/dl;->T:Lh9/cj;

    .line 275
    .line 276
    move-object/from16 v58, v0

    .line 277
    .line 278
    invoke-interface {v2}, Lp83/l;->builder()Lp83/k;

    .line 279
    .line 280
    .line 281
    move-result-object v6

    .line 282
    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    .line 283
    .line 284
    .line 285
    move-result v57

    .line 286
    const/4 v3, 0x0

    .line 287
    :goto_4
    iget-object v5, v11, Lcom/anthropic/claude/conversation/channel/f;->KH:Lf80/d;

    .line 288
    .line 289
    move/from16 v0, v57

    .line 290
    .line 291
    if-ge v3, v0, :cond_20

    .line 292
    .line 293
    invoke-virtual {v9, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 294
    .line 295
    .line 296
    move-result-object v12

    .line 297
    add-int/lit8 v3, v3, 0x1

    .line 298
    .line 299
    check-cast v12, Lj18/bj9;

    .line 300
    .line 301
    iget-object v2, v12, Lj18/bj9;->JX:Ljava/lang/String;

    .line 302
    .line 303
    new-instance v4, Lk32/d5;

    .line 304
    .line 305
    invoke-direct {v4, v2}, Lk32/d5;-><init>(Ljava/lang/String;)V

    .line 306
    .line 307
    .line 308
    invoke-interface {v6, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 309
    .line 310
    .line 311
    move-result-object v10

    .line 312
    check-cast v10, Lj18/bj9;

    .line 313
    .line 314
    if-eqz v10, :cond_11

    .line 315
    .line 316
    iget-object v4, v10, Lj18/bj9;->K6:Lp80/n;

    .line 317
    .line 318
    if-nez v4, :cond_f

    .line 319
    .line 320
    iget-object v4, v10, Lj18/bj9;->K5:Lp80/n;

    .line 321
    .line 322
    :cond_f
    iget-object v2, v12, Lj18/bj9;->K6:Lp80/n;

    .line 323
    .line 324
    if-nez v2, :cond_10

    .line 325
    .line 326
    iget-object v2, v12, Lj18/bj9;->K5:Lp80/n;

    .line 327
    .line 328
    :cond_10
    invoke-virtual {v4, v2}, Lp80/n;->B(Lp80/n;)I

    .line 329
    .line 330
    .line 331
    move-result v2

    .line 332
    move-object/from16 v56, v10

    .line 333
    .line 334
    if-gtz v2, :cond_12

    .line 335
    .line 336
    :cond_11
    const/16 v56, 0x0

    .line 337
    .line 338
    :cond_12
    move-object/from16 v15, v56

    .line 339
    .line 340
    const/16 v16, 0x0

    .line 341
    .line 342
    const/16 v17, 0x0

    .line 343
    .line 344
    const-wide/16 v18, 0x0

    .line 345
    .line 346
    const/16 v20, 0x0

    .line 347
    .line 348
    const/16 v21, 0x0

    .line 349
    .line 350
    const/16 v22, 0x0

    .line 351
    .line 352
    const/16 v24, 0x0

    .line 353
    .line 354
    const/16 v25, 0x0

    .line 355
    .line 356
    const/16 v26, 0x0

    .line 357
    .line 358
    const/16 v27, 0x0

    .line 359
    .line 360
    const/16 v28, 0x0

    .line 361
    .line 362
    const/16 v29, 0x0

    .line 363
    .line 364
    const/16 v30, 0x0

    .line 365
    .line 366
    const/16 v31, 0x0

    .line 367
    .line 368
    const/16 v32, 0x0

    .line 369
    .line 370
    const/16 v33, 0x0

    .line 371
    .line 372
    const/16 v35, 0x0

    .line 373
    .line 374
    const/16 v36, 0x0

    .line 375
    .line 376
    const/16 v37, 0x0

    .line 377
    .line 378
    const/16 v38, 0x0

    .line 379
    .line 380
    const/16 v39, 0x0

    .line 381
    .line 382
    const/16 v40, 0x0

    .line 383
    .line 384
    const/16 v41, 0x0

    .line 385
    .line 386
    const/16 v42, 0x0

    .line 387
    .line 388
    const/16 v44, 0x0

    .line 389
    .line 390
    const/16 v45, 0x0

    .line 391
    .line 392
    const/16 v46, 0x0

    .line 393
    .line 394
    const/16 v47, 0x0

    .line 395
    .line 396
    const/16 v48, 0x0

    .line 397
    .line 398
    const/16 v49, 0x0

    .line 399
    .line 400
    const/16 v50, 0x0

    .line 401
    .line 402
    const/16 v51, 0x0

    .line 403
    .line 404
    const/16 v52, 0x0

    .line 405
    .line 406
    const/16 v55, 0xfff

    .line 407
    .line 408
    if-nez v56, :cond_15

    .line 409
    .line 410
    move-object v15, v12

    .line 411
    const/16 v23, 0x0

    .line 412
    .line 413
    if-eqz v5, :cond_13

    .line 414
    .line 415
    if-eqz v10, :cond_13

    .line 416
    .line 417
    iget-object v2, v12, Lj18/bj9;->KZ:Ljava/util/List;

    .line 418
    .line 419
    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    .line 420
    .line 421
    .line 422
    move-result v2

    .line 423
    if-eqz v2, :cond_13

    .line 424
    .line 425
    iget-object v0, v10, Lj18/bj9;->KZ:Ljava/util/List;

    .line 426
    .line 427
    move-object/from16 v34, v0

    .line 428
    .line 429
    const/16 v43, 0x0

    .line 430
    .line 431
    const v53, 0x7fffffff

    .line 432
    .line 433
    .line 434
    const/16 v54, -0x1

    .line 435
    .line 436
    invoke-static/range {v15 .. v55}, Lj18/bj9;->B38(Lj18/bj9;Ljava/lang/String;Lj18/bc8;JLp80/n;Ljava/util/List;ZLjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/LinkedHashMap;Ljava/util/List;Ljava/lang/Boolean;Lj18/dr9;Lp80/n;Ljava/lang/String;Lp51/k;Ljava/lang/String;Ljava/util/List;Lj18/cv1;Lj18/cv5;Lj18/bj2;ZLj18/dg;ZZLjava/lang/String;Lj18/bd3;Ljava/util/List;Ljava/util/List;Ljava/util/LinkedHashMap;Ljava/lang/String;Lj18/c88;Ljava/lang/Integer;Ljava/lang/Boolean;Lj18/ds0;Ljava/lang/Boolean;III)Lj18/bj9;

    .line 437
    .line 438
    .line 439
    move-result-object v15

    .line 440
    :cond_13
    const/4 v2, 0x0

    .line 441
    if-eqz v10, :cond_14

    .line 442
    .line 443
    iget-object v2, v10, Lj18/bj9;->LX:Lj18/bd3;

    .line 444
    .line 445
    :cond_14
    instance-of v2, v2, Lj18/bd0;

    .line 446
    .line 447
    if-eqz v2, :cond_15

    .line 448
    .line 449
    iget-object v2, v15, Lj18/bj9;->LX:Lj18/bd3;

    .line 450
    .line 451
    instance-of v2, v2, Lj18/bd0;

    .line 452
    .line 453
    if-nez v2, :cond_15

    .line 454
    .line 455
    iget-object v2, v10, Lj18/bj9;->K6:Lp80/n;

    .line 456
    .line 457
    iget-object v4, v15, Lj18/bj9;->K6:Lp80/n;

    .line 458
    .line 459
    invoke-static {v2, v4}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 460
    .line 461
    .line 462
    move-result v2

    .line 463
    if-eqz v2, :cond_15

    .line 464
    .line 465
    iget-object v0, v10, Lj18/bj9;->LX:Lj18/bd3;

    .line 466
    .line 467
    move-object/from16 v43, v0

    .line 468
    .line 469
    const/16 v34, 0x0

    .line 470
    .line 471
    const/16 v53, -0x1

    .line 472
    .line 473
    const v54, -0x20000001

    .line 474
    .line 475
    .line 476
    invoke-static/range {v15 .. v55}, Lj18/bj9;->B38(Lj18/bj9;Ljava/lang/String;Lj18/bc8;JLp80/n;Ljava/util/List;ZLjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/LinkedHashMap;Ljava/util/List;Ljava/lang/Boolean;Lj18/dr9;Lp80/n;Ljava/lang/String;Lp51/k;Ljava/lang/String;Ljava/util/List;Lj18/cv1;Lj18/cv5;Lj18/bj2;ZLj18/dg;ZZLjava/lang/String;Lj18/bd3;Ljava/util/List;Ljava/util/List;Ljava/util/LinkedHashMap;Ljava/lang/String;Lj18/c88;Ljava/lang/Integer;Ljava/lang/Boolean;Lj18/ds0;Ljava/lang/Boolean;III)Lj18/bj9;

    .line 477
    .line 478
    .line 479
    move-result-object v15

    .line 480
    :cond_15
    iget-object v4, v15, Lj18/bj9;->KD:Ljava/util/List;

    .line 481
    .line 482
    const/4 v2, 0x0

    .line 483
    if-eqz v10, :cond_16

    .line 484
    .line 485
    iget-object v2, v10, Lj18/bj9;->KD:Ljava/util/List;

    .line 486
    .line 487
    :cond_16
    if-nez v2, :cond_17

    .line 488
    .line 489
    sget-object v2, Lp52/b9;->CF:Lp52/b9;

    .line 490
    .line 491
    :cond_17
    new-instance v5, Ljava/util/ArrayList;

    .line 492
    .line 493
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 494
    .line 495
    .line 496
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 497
    .line 498
    .line 499
    move-result-object v23

    .line 500
    :goto_5
    invoke-interface/range {v23 .. v23}, Ljava/util/Iterator;->hasNext()Z

    .line 501
    .line 502
    .line 503
    move-result v2

    .line 504
    if-eqz v2, :cond_1b

    .line 505
    .line 506
    invoke-interface/range {v23 .. v23}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 507
    .line 508
    .line 509
    move-result-object v43

    .line 510
    move-object/from16 v54, v43

    .line 511
    .line 512
    check-cast v54, Lj18/bc9;

    .line 513
    .line 514
    if-eqz v4, :cond_18

    .line 515
    .line 516
    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    .line 517
    .line 518
    .line 519
    move-result v34

    .line 520
    if-nez v34, :cond_1a

    .line 521
    .line 522
    :cond_18
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 523
    .line 524
    .line 525
    move-result-object v34

    .line 526
    :cond_19
    invoke-interface/range {v34 .. v34}, Ljava/util/Iterator;->hasNext()Z

    .line 527
    .line 528
    .line 529
    move-result v53

    .line 530
    if-eqz v53, :cond_1a

    .line 531
    .line 532
    invoke-interface/range {v34 .. v34}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 533
    .line 534
    .line 535
    move-result-object v2

    .line 536
    check-cast v2, Lj18/bc9;

    .line 537
    .line 538
    iget-object v2, v2, Lj18/bc9;->B:Ljava/lang/String;

    .line 539
    .line 540
    move-object/from16 v0, v54

    .line 541
    .line 542
    iget-object v0, v0, Lj18/bc9;->B:Ljava/lang/String;

    .line 543
    .line 544
    invoke-static {v2, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 545
    .line 546
    .line 547
    move-result v0

    .line 548
    if-eqz v0, :cond_19

    .line 549
    .line 550
    goto :goto_5

    .line 551
    :cond_1a
    move-object/from16 v0, v43

    .line 552
    .line 553
    invoke-virtual {v5, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 554
    .line 555
    .line 556
    goto :goto_5

    .line 557
    :cond_1b
    invoke-virtual {v5}, Ljava/util/ArrayList;->isEmpty()Z

    .line 558
    .line 559
    .line 560
    move-result v0

    .line 561
    const/16 v34, 0x0

    .line 562
    .line 563
    const/16 v43, 0x0

    .line 564
    .line 565
    if-nez v0, :cond_1c

    .line 566
    .line 567
    invoke-static {v4, v5}, Lp52/b2;->CZ(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/ArrayList;

    .line 568
    .line 569
    .line 570
    move-result-object v23

    .line 571
    const/16 v53, -0x4001

    .line 572
    .line 573
    const/16 v54, -0x1

    .line 574
    .line 575
    invoke-static/range {v15 .. v55}, Lj18/bj9;->B38(Lj18/bj9;Ljava/lang/String;Lj18/bc8;JLp80/n;Ljava/util/List;ZLjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/LinkedHashMap;Ljava/util/List;Ljava/lang/Boolean;Lj18/dr9;Lp80/n;Ljava/lang/String;Lp51/k;Ljava/lang/String;Ljava/util/List;Lj18/cv1;Lj18/cv5;Lj18/bj2;ZLj18/dg;ZZLjava/lang/String;Lj18/bd3;Ljava/util/List;Ljava/util/List;Ljava/util/LinkedHashMap;Ljava/lang/String;Lj18/c88;Ljava/lang/Integer;Ljava/lang/Boolean;Lj18/ds0;Ljava/lang/Boolean;III)Lj18/bj9;

    .line 576
    .line 577
    .line 578
    move-result-object v15

    .line 579
    :cond_1c
    if-eqz v56, :cond_1d

    .line 580
    .line 581
    move-object v10, v12

    .line 582
    :cond_1d
    if-eqz v10, :cond_1e

    .line 583
    .line 584
    iget-object v0, v10, Lj18/bj9;->LV:Ljava/lang/String;

    .line 585
    .line 586
    move-object/from16 v42, v0

    .line 587
    .line 588
    :cond_1e
    iget-object v0, v12, Lj18/bj9;->JX:Ljava/lang/String;

    .line 589
    .line 590
    new-instance v4, Lk32/d5;

    .line 591
    .line 592
    invoke-direct {v4, v0}, Lk32/d5;-><init>(Ljava/lang/String;)V

    .line 593
    .line 594
    .line 595
    iget-object v0, v15, Lj18/bj9;->LV:Ljava/lang/String;

    .line 596
    .line 597
    if-nez v0, :cond_1f

    .line 598
    .line 599
    if-eqz v42, :cond_1f

    .line 600
    .line 601
    const/16 v23, 0x0

    .line 602
    .line 603
    const/16 v53, -0x1

    .line 604
    .line 605
    const v54, -0x8000001

    .line 606
    .line 607
    .line 608
    invoke-static/range {v15 .. v55}, Lj18/bj9;->B38(Lj18/bj9;Ljava/lang/String;Lj18/bc8;JLp80/n;Ljava/util/List;ZLjava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/LinkedHashMap;Ljava/util/List;Ljava/lang/Boolean;Lj18/dr9;Lp80/n;Ljava/lang/String;Lp51/k;Ljava/lang/String;Ljava/util/List;Lj18/cv1;Lj18/cv5;Lj18/bj2;ZLj18/dg;ZZLjava/lang/String;Lj18/bd3;Ljava/util/List;Ljava/util/List;Ljava/util/LinkedHashMap;Ljava/lang/String;Lj18/c88;Ljava/lang/Integer;Ljava/lang/Boolean;Lj18/ds0;Ljava/lang/Boolean;III)Lj18/bj9;

    .line 609
    .line 610
    .line 611
    move-result-object v15

    .line 612
    :cond_1f
    invoke-interface {v6, v4, v15}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 613
    .line 614
    .line 615
    goto/16 :goto_4

    .line 616
    .line 617
    :cond_20
    invoke-interface {v6}, Lp83/k;->build()Lp83/l;

    .line 618
    .line 619
    .line 620
    move-result-object v0

    .line 621
    iget-object v2, v8, Lf84/dl;->N:Lh9/cj;

    .line 622
    .line 623
    invoke-virtual {v2, v0}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    .line 624
    .line 625
    .line 626
    if-eqz v5, :cond_2a

    .line 627
    .line 628
    invoke-virtual/range {p1 .. p1}, Lg04/bf;->B()V

    .line 629
    .line 630
    .line 631
    new-instance v4, Ljava/util/ArrayList;

    .line 632
    .line 633
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 634
    .line 635
    .line 636
    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    .line 637
    .line 638
    .line 639
    move-result v6

    .line 640
    const/4 v3, 0x0

    .line 641
    :cond_21
    :goto_6
    if-ge v3, v6, :cond_22

    .line 642
    .line 643
    invoke-virtual {v9, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 644
    .line 645
    .line 646
    move-result-object v5

    .line 647
    add-int/lit8 v3, v3, 0x1

    .line 648
    .line 649
    move-object v0, v5

    .line 650
    check-cast v0, Lj18/bj9;

    .line 651
    .line 652
    invoke-virtual {v8}, Lf84/dl;->FR()Lp83/l;

    .line 653
    .line 654
    .line 655
    move-result-object v2

    .line 656
    iget-object v10, v0, Lj18/bj9;->JX:Ljava/lang/String;

    .line 657
    .line 658
    new-instance v12, Lk32/d5;

    .line 659
    .line 660
    invoke-direct {v12, v10}, Lk32/d5;-><init>(Ljava/lang/String;)V

    .line 661
    .line 662
    .line 663
    invoke-interface {v2, v12}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 664
    .line 665
    .line 666
    move-result-object v2

    .line 667
    invoke-static {v2, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 668
    .line 669
    .line 670
    move-result v0

    .line 671
    if-eqz v0, :cond_21

    .line 672
    .line 673
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 674
    .line 675
    .line 676
    goto :goto_6

    .line 677
    :cond_22
    new-instance v5, Ljava/util/HashSet;

    .line 678
    .line 679
    invoke-direct {v5}, Ljava/util/HashSet;-><init>()V

    .line 680
    .line 681
    .line 682
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    .line 683
    .line 684
    .line 685
    move-result v6

    .line 686
    const/4 v3, 0x0

    .line 687
    :goto_7
    if-ge v3, v6, :cond_23

    .line 688
    .line 689
    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 690
    .line 691
    .line 692
    move-result-object v0

    .line 693
    add-int/lit8 v3, v3, 0x1

    .line 694
    .line 695
    check-cast v0, Lj18/bj9;

    .line 696
    .line 697
    iget-object v0, v0, Lj18/bj9;->JX:Ljava/lang/String;

    .line 698
    .line 699
    invoke-static {v0, v5}, Ld54/ss;->B0(Ljava/lang/String;Ljava/util/HashSet;)V

    .line 700
    .line 701
    .line 702
    goto :goto_7

    .line 703
    :cond_23
    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    .line 704
    .line 705
    .line 706
    move-result v12

    .line 707
    const/4 v4, 0x0

    .line 708
    :cond_24
    :goto_8
    if-ge v4, v12, :cond_2a

    .line 709
    .line 710
    invoke-virtual {v9, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 711
    .line 712
    .line 713
    move-result-object v6

    .line 714
    add-int/lit8 v4, v4, 0x1

    .line 715
    .line 716
    check-cast v6, Lj18/bj9;

    .line 717
    .line 718
    const-string v0, "attached_outputs_updated"

    .line 719
    .line 720
    invoke-static {v6, v0}, Lf84/q;->B(Lj18/bj9;Ljava/lang/String;)Lq14/b4;

    .line 721
    .line 722
    .line 723
    move-result-object v0

    .line 724
    if-eqz v0, :cond_28

    .line 725
    .line 726
    const-string v2, "root"

    .line 727
    .line 728
    invoke-virtual {v0, v2}, Lq14/b4;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 729
    .line 730
    .line 731
    move-result-object v3

    .line 732
    instance-of v0, v3, Lq14/b9;

    .line 733
    .line 734
    if-eqz v0, :cond_25

    .line 735
    .line 736
    check-cast v3, Lq14/b9;

    .line 737
    .line 738
    goto :goto_9

    .line 739
    :cond_25
    const/4 v3, 0x0

    .line 740
    :goto_9
    if-eqz v3, :cond_27

    .line 741
    .line 742
    invoke-virtual {v3}, Lq14/b9;->D()Z

    .line 743
    .line 744
    .line 745
    move-result v0

    .line 746
    if-nez v0, :cond_26

    .line 747
    .line 748
    const/4 v3, 0x0

    .line 749
    :cond_26
    if-eqz v3, :cond_27

    .line 750
    .line 751
    invoke-virtual {v3}, Lq14/b9;->B()Ljava/lang/String;

    .line 752
    .line 753
    .line 754
    move-result-object v3

    .line 755
    goto :goto_a

    .line 756
    :cond_27
    const/4 v3, 0x0

    .line 757
    :goto_a
    if-nez v3, :cond_29

    .line 758
    .line 759
    :cond_28
    const/4 v3, 0x0

    .line 760
    :cond_29
    if-eqz v3, :cond_24

    .line 761
    .line 762
    iget-object v6, v6, Lj18/bj9;->JX:Ljava/lang/String;

    .line 763
    .line 764
    iget-object v0, v8, Lf84/dl;->Z:Lh9/cj;

    .line 765
    .line 766
    iget-object v10, v8, Lf84/dl;->Z:Lh9/cj;

    .line 767
    .line 768
    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    .line 769
    .line 770
    .line 771
    move-result-object v0

    .line 772
    check-cast v0, Lp83/n;

    .line 773
    .line 774
    new-instance v2, Lk32/d5;

    .line 775
    .line 776
    invoke-direct {v2, v6}, Lk32/d5;-><init>(Ljava/lang/String;)V

    .line 777
    .line 778
    .line 779
    invoke-interface {v0, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 780
    .line 781
    .line 782
    move-result v0

    .line 783
    if-nez v0, :cond_24

    .line 784
    .line 785
    invoke-virtual {v10}, Lh9/cj;->getValue()Ljava/lang/Object;

    .line 786
    .line 787
    .line 788
    move-result-object v0

    .line 789
    check-cast v0, Lp83/n;

    .line 790
    .line 791
    new-instance v2, Lk32/d5;

    .line 792
    .line 793
    invoke-direct {v2, v6}, Lk32/d5;-><init>(Ljava/lang/String;)V

    .line 794
    .line 795
    .line 796
    invoke-interface {v0, v2}, Lp83/n;->add(Ljava/lang/Object;)Lp83/n;

    .line 797
    .line 798
    .line 799
    move-result-object v0

    .line 800
    invoke-virtual {v10, v0}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    .line 801
    .line 802
    .line 803
    new-instance v0, Lk32/d5;

    .line 804
    .line 805
    invoke-direct {v0, v3}, Lk32/d5;-><init>(Ljava/lang/String;)V

    .line 806
    .line 807
    .line 808
    invoke-virtual {v5, v0}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 809
    .line 810
    .line 811
    move-result v0

    .line 812
    if-nez v0, :cond_24

    .line 813
    .line 814
    invoke-virtual {v8}, Lf84/dl;->FR()Lp83/l;

    .line 815
    .line 816
    .line 817
    move-result-object v0

    .line 818
    invoke-static {v0, v3}, Ld98/fq;->H(Lp83/l;Ljava/lang/String;)Ljava/lang/Object;

    .line 819
    .line 820
    .line 821
    move-result-object v0

    .line 822
    check-cast v0, Lj18/bj9;

    .line 823
    .line 824
    if-eqz v0, :cond_24

    .line 825
    .line 826
    invoke-virtual {v0}, Lj18/bj9;->B57()Z

    .line 827
    .line 828
    .line 829
    move-result v2

    .line 830
    if-eqz v2, :cond_24

    .line 831
    .line 832
    iget-object v0, v0, Lj18/bj9;->K2:Lj18/bc8;

    .line 833
    .line 834
    instance-of v0, v0, Lj18/bc7;

    .line 835
    .line 836
    if-nez v0, :cond_24

    .line 837
    .line 838
    invoke-static {v14, v3}, Lf80/d;->S(Lg04/bf;Ljava/lang/String;)V

    .line 839
    .line 840
    .line 841
    goto/16 :goto_8

    .line 842
    .line 843
    :cond_2a
    iget-object v0, v11, Lcom/anthropic/claude/conversation/channel/f;->K2:Lb05/b6;

    .line 844
    .line 845
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 846
    .line 847
    .line 848
    invoke-virtual/range {v58 .. v58}, Lh9/cj;->getValue()Ljava/lang/Object;

    .line 849
    .line 850
    .line 851
    move-result-object v0

    .line 852
    check-cast v0, Lp83/l;

    .line 853
    .line 854
    invoke-interface {v0}, Lp83/l;->builder()Lp83/k;

    .line 855
    .line 856
    .line 857
    move-result-object v10

    .line 858
    invoke-virtual {v13}, Ljava/util/ArrayList;->size()I

    .line 859
    .line 860
    .line 861
    move-result v15

    .line 862
    const/4 v4, 0x0

    .line 863
    :cond_2b
    :goto_b
    if-ge v4, v15, :cond_31

    .line 864
    .line 865
    invoke-virtual {v13, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 866
    .line 867
    .line 868
    move-result-object v3

    .line 869
    add-int/lit8 v4, v4, 0x1

    .line 870
    .line 871
    check-cast v3, Lj18/bj9;

    .line 872
    .line 873
    iget-object v0, v3, Lj18/bj9;->K1:Lj18/b97;

    .line 874
    .line 875
    instance-of v0, v0, Lj18/b94;

    .line 876
    .line 877
    const/4 v2, 0x0

    .line 878
    if-eqz v0, :cond_2c

    .line 879
    .line 880
    iget-boolean v0, v3, Lj18/bj9;->L2:Z

    .line 881
    .line 882
    if-eqz v0, :cond_2c

    .line 883
    .line 884
    iget-object v0, v3, Lj18/bj9;->K2:Lj18/bc8;

    .line 885
    .line 886
    instance-of v0, v0, Lj18/bc1;

    .line 887
    .line 888
    if-eqz v0, :cond_2c

    .line 889
    .line 890
    const/4 v2, 0x1

    .line 891
    :cond_2c
    iget-object v12, v3, Lj18/bj9;->JZ:Ljava/lang/String;

    .line 892
    .line 893
    if-eqz v2, :cond_2b

    .line 894
    .line 895
    invoke-virtual {v8}, Lf84/dl;->FZ()Lf84/c3;

    .line 896
    .line 897
    .line 898
    move-result-object v0

    .line 899
    invoke-virtual {v0, v12}, Lf84/c3;->B(Ljava/lang/String;)Z

    .line 900
    .line 901
    .line 902
    move-result v0

    .line 903
    if-nez v0, :cond_2b

    .line 904
    .line 905
    new-instance v0, Lj18/ds2;

    .line 906
    .line 907
    invoke-direct {v0, v12}, Lj18/ds2;-><init>(Ljava/lang/String;)V

    .line 908
    .line 909
    .line 910
    invoke-interface {v10, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 911
    .line 912
    .line 913
    move-result-object v5

    .line 914
    check-cast v5, Lj18/bj9;

    .line 915
    .line 916
    if-eqz v5, :cond_30

    .line 917
    .line 918
    iget-object v0, v5, Lj18/bj9;->JX:Ljava/lang/String;

    .line 919
    .line 920
    iget-object v2, v3, Lj18/bj9;->JX:Ljava/lang/String;

    .line 921
    .line 922
    invoke-static {v0, v2}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 923
    .line 924
    .line 925
    move-result v0

    .line 926
    if-eqz v0, :cond_2f

    .line 927
    .line 928
    iget-object v6, v5, Lj18/bj9;->K6:Lp80/n;

    .line 929
    .line 930
    if-nez v6, :cond_2d

    .line 931
    .line 932
    iget-object v6, v5, Lj18/bj9;->K5:Lp80/n;

    .line 933
    .line 934
    :cond_2d
    iget-object v0, v3, Lj18/bj9;->K6:Lp80/n;

    .line 935
    .line 936
    if-nez v0, :cond_2e

    .line 937
    .line 938
    iget-object v0, v3, Lj18/bj9;->K5:Lp80/n;

    .line 939
    .line 940
    :cond_2e
    invoke-virtual {v6, v0}, Lp80/n;->B(Lp80/n;)I

    .line 941
    .line 942
    .line 943
    move-result v0

    .line 944
    if-lez v0, :cond_30

    .line 945
    .line 946
    goto :goto_b

    .line 947
    :cond_2f
    sget-object v0, Lf84/dq;->B:Lp55/b;

    .line 948
    .line 949
    iget-object v0, v0, Lp55/b;->CF:[Lp69/g;

    .line 950
    .line 951
    invoke-static {v5, v3, v0}, Lp55/c;->F(Ljava/lang/Object;Ljava/lang/Object;[Lp69/g;)I

    .line 952
    .line 953
    .line 954
    move-result v0

    .line 955
    if-gtz v0, :cond_2b

    .line 956
    .line 957
    :cond_30
    new-instance v0, Lj18/ds2;

    .line 958
    .line 959
    invoke-direct {v0, v12}, Lj18/ds2;-><init>(Ljava/lang/String;)V

    .line 960
    .line 961
    .line 962
    invoke-interface {v10, v0, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 963
    .line 964
    .line 965
    goto :goto_b

    .line 966
    :cond_31
    invoke-interface {v10}, Lp83/k;->build()Lp83/l;

    .line 967
    .line 968
    .line 969
    move-result-object v0

    .line 970
    move-object/from16 v2, v58

    .line 971
    .line 972
    invoke-virtual {v2, v0}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    .line 973
    .line 974
    .line 975
    iget-object v0, v11, Lcom/anthropic/claude/conversation/channel/f;->KB:Lf84/b1;

    .line 976
    .line 977
    if-eqz p3, :cond_32

    .line 978
    .line 979
    invoke-virtual {v0, v8, v9}, Lf84/b1;->H(Lf84/dl;Ljava/util/List;)V

    .line 980
    .line 981
    .line 982
    goto :goto_c

    .line 983
    :cond_32
    invoke-virtual {v0, v8}, Lf84/b1;->G(Lf84/dl;)V

    .line 984
    .line 985
    .line 986
    :goto_c
    invoke-virtual {v11, v8}, Lcom/anthropic/claude/conversation/channel/f;->DJ(Lf84/dl;)V

    .line 987
    .line 988
    .line 989
    invoke-virtual {v11, v14, v7}, Lcom/anthropic/claude/conversation/channel/f;->DQ(Lg04/bf;Ljava/util/Set;)V

    .line 990
    .line 991
    .line 992
    invoke-static/range {p1 .. p1}, Lcom/anthropic/claude/conversation/channel/f;->DZ(Lg04/bf;)V

    .line 993
    .line 994
    .line 995
    new-instance v4, Ljava/util/ArrayList;

    .line 996
    .line 997
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 998
    .line 999
    .line 1000
    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    .line 1001
    .line 1002
    .line 1003
    move-result v6

    .line 1004
    const/4 v3, 0x0

    .line 1005
    :cond_33
    :goto_d
    if-ge v3, v6, :cond_35

    .line 1006
    .line 1007
    invoke-virtual {v9, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1008
    .line 1009
    .line 1010
    move-result-object v5

    .line 1011
    add-int/lit8 v3, v3, 0x1

    .line 1012
    .line 1013
    move-object v0, v5

    .line 1014
    check-cast v0, Lj18/bj9;

    .line 1015
    .line 1016
    const-string v2, "safety_banner"

    .line 1017
    .line 1018
    invoke-static {v0, v2}, Lf84/q;->B(Lj18/bj9;Ljava/lang/String;)Lq14/b4;

    .line 1019
    .line 1020
    .line 1021
    move-result-object v2

    .line 1022
    if-nez v2, :cond_34

    .line 1023
    .line 1024
    invoke-static {v0}, Lj18/d48;->B(Lj18/bj9;)Z

    .line 1025
    .line 1026
    .line 1027
    move-result v2

    .line 1028
    if-nez v2, :cond_34

    .line 1029
    .line 1030
    iget-object v0, v0, Lj18/bj9;->K2:Lj18/bc8;

    .line 1031
    .line 1032
    instance-of v0, v0, Lj18/bb0;

    .line 1033
    .line 1034
    if-eqz v0, :cond_33

    .line 1035
    .line 1036
    :cond_34
    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1037
    .line 1038
    .line 1039
    goto :goto_d

    .line 1040
    :cond_35
    invoke-static {v13, v4}, Lp52/b2;->CZ(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/ArrayList;

    .line 1041
    .line 1042
    .line 1043
    move-result-object v0

    .line 1044
    invoke-virtual {v1}, Lh9/cj;->getValue()Ljava/lang/Object;

    .line 1045
    .line 1046
    .line 1047
    move-result-object v2

    .line 1048
    check-cast v2, Lj18/bj9;

    .line 1049
    .line 1050
    invoke-static {v2}, Lp52/v;->V(Ljava/lang/Object;)Ljava/util/List;

    .line 1051
    .line 1052
    .line 1053
    move-result-object v2

    .line 1054
    invoke-static {v0, v2}, Lp52/b2;->CZ(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/ArrayList;

    .line 1055
    .line 1056
    .line 1057
    move-result-object v0

    .line 1058
    sget-object v2, Lf84/dq;->B:Lp55/b;

    .line 1059
    .line 1060
    invoke-static {v0, v2}, Lp52/b2;->CM(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/lang/Object;

    .line 1061
    .line 1062
    .line 1063
    move-result-object v0

    .line 1064
    check-cast v0, Lj18/bj9;

    .line 1065
    .line 1066
    invoke-virtual {v1, v0}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    .line 1067
    .line 1068
    .line 1069
    invoke-virtual/range {p0 .. p1}, Lcom/anthropic/claude/conversation/channel/f;->DL(Lg04/bf;)V

    .line 1070
    .line 1071
    .line 1072
    invoke-virtual/range {p1 .. p1}, Lg04/bf;->B()V

    .line 1073
    .line 1074
    .line 1075
    new-instance v4, Ljava/util/ArrayList;

    .line 1076
    .line 1077
    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    .line 1078
    .line 1079
    .line 1080
    invoke-virtual {v9}, Ljava/util/ArrayList;->size()I

    .line 1081
    .line 1082
    .line 1083
    move-result v7

    .line 1084
    const/4 v3, 0x0

    .line 1085
    :cond_36
    :goto_e
    if-ge v3, v7, :cond_38

    .line 1086
    .line 1087
    invoke-virtual {v9, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 1088
    .line 1089
    .line 1090
    move-result-object v6

    .line 1091
    add-int/lit8 v3, v3, 0x1

    .line 1092
    .line 1093
    move-object v5, v6

    .line 1094
    check-cast v5, Lj18/bj9;

    .line 1095
    .line 1096
    invoke-virtual {v5}, Lj18/bj9;->B57()Z

    .line 1097
    .line 1098
    .line 1099
    move-result v0

    .line 1100
    if-eqz v0, :cond_36

    .line 1101
    .line 1102
    iget-wide v0, v5, Lj18/bj9;->K7:J

    .line 1103
    .line 1104
    const-wide/16 v12, 0x0

    .line 1105
    .line 1106
    cmp-long v0, v0, v12

    .line 1107
    .line 1108
    if-lez v0, :cond_36

    .line 1109
    .line 1110
    invoke-virtual {v8}, Lf84/dl;->FX()Lp83/l;

    .line 1111
    .line 1112
    .line 1113
    move-result-object v0

    .line 1114
    iget-object v1, v5, Lj18/bj9;->JX:Ljava/lang/String;

    .line 1115
    .line 1116
    invoke-static {v0, v1}, Ld98/fq;->H(Lp83/l;Ljava/lang/String;)Ljava/lang/Object;

    .line 1117
    .line 1118
    .line 1119
    move-result-object v0

    .line 1120
    check-cast v0, Lf84/c1;

    .line 1121
    .line 1122
    if-eqz v0, :cond_37

    .line 1123
    .line 1124
    instance-of v0, v0, Lf84/bw;

    .line 1125
    .line 1126
    if-eqz v0, :cond_36

    .line 1127
    .line 1128
    :cond_37
    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 1129
    .line 1130
    .line 1131
    goto :goto_e

    .line 1132
    :cond_38
    new-instance v0, Lf84/c2;

    .line 1133
    .line 1134
    const/4 v1, 0x1

    .line 1135
    invoke-direct {v0, v1}, Lf84/c2;-><init>(B)V

    .line 1136
    .line 1137
    .line 1138
    invoke-static {v4, v0}, Lp52/b2;->DD(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    .line 1139
    .line 1140
    .line 1141
    move-result-object v0

    .line 1142
    const/16 v1, 0x14

    .line 1143
    .line 1144
    invoke-static {v0, v1}, Lp52/b2;->DJ(Ljava/lang/Iterable;I)Ljava/util/List;

    .line 1145
    .line 1146
    .line 1147
    move-result-object v3

    .line 1148
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    .line 1149
    .line 1150
    .line 1151
    move-result v0

    .line 1152
    if-nez v0, :cond_3b

    .line 1153
    .line 1154
    invoke-virtual {v8}, Lf84/dl;->FX()Lp83/l;

    .line 1155
    .line 1156
    .line 1157
    move-result-object v5

    .line 1158
    const/16 v0, 0xa

    .line 1159
    .line 1160
    invoke-static {v3, v0}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    .line 1161
    .line 1162
    .line 1163
    move-result v0

    .line 1164
    invoke-static {v0}, Lp52/bl;->B7(I)I

    .line 1165
    .line 1166
    .line 1167
    move-result v0

    .line 1168
    const/16 v1, 0x10

    .line 1169
    .line 1170
    if-ge v0, v1, :cond_39

    .line 1171
    .line 1172
    move v0, v1

    .line 1173
    :cond_39
    new-instance v4, Ljava/util/LinkedHashMap;

    .line 1174
    .line 1175
    invoke-direct {v4, v0}, Ljava/util/LinkedHashMap;-><init>(I)V

    .line 1176
    .line 1177
    .line 1178
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 1179
    .line 1180
    .line 1181
    move-result-object v16

    .line 1182
    :goto_f
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    .line 1183
    .line 1184
    .line 1185
    move-result v0

    .line 1186
    if-eqz v0, :cond_3a

    .line 1187
    .line 1188
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1189
    .line 1190
    .line 1191
    move-result-object v0

    .line 1192
    check-cast v0, Lj18/bj9;

    .line 1193
    .line 1194
    iget-object v0, v0, Lj18/bj9;->JX:Ljava/lang/String;

    .line 1195
    .line 1196
    new-instance v1, Lk32/d5;

    .line 1197
    .line 1198
    invoke-direct {v1, v0}, Lk32/d5;-><init>(Ljava/lang/String;)V

    .line 1199
    .line 1200
    .line 1201
    sget-object v0, Lf84/bz;->CH:Lf84/bz;

    .line 1202
    .line 1203
    invoke-interface {v4, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 1204
    .line 1205
    .line 1206
    goto :goto_f

    .line 1207
    :cond_3a
    invoke-interface {v5, v4}, Lp83/l;->putAll(Ljava/util/Map;)Lp83/l;

    .line 1208
    .line 1209
    .line 1210
    move-result-object v0

    .line 1211
    invoke-virtual {v8, v0}, Lf84/dl;->G7(Lp83/l;)V

    .line 1212
    .line 1213
    .line 1214
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 1215
    .line 1216
    .line 1217
    move-result-object v16

    .line 1218
    :goto_10
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    .line 1219
    .line 1220
    .line 1221
    move-result v0

    .line 1222
    if-eqz v0, :cond_3b

    .line 1223
    .line 1224
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 1225
    .line 1226
    .line 1227
    move-result-object v0

    .line 1228
    check-cast v0, Lj18/bj9;

    .line 1229
    .line 1230
    new-instance v1, Lf84/db;

    .line 1231
    .line 1232
    iget-object v2, v0, Lj18/bj9;->JZ:Ljava/lang/String;

    .line 1233
    .line 1234
    iget-wide v3, v0, Lj18/bj9;->K7:J

    .line 1235
    .line 1236
    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 1237
    .line 1238
    .line 1239
    move-result-object v0

    .line 1240
    invoke-direct {v1, v0, v2}, Lf84/db;-><init>(Ljava/lang/Long;Ljava/lang/String;)V

    .line 1241
    .line 1242
    .line 1243
    invoke-virtual {v14, v1}, Lg04/bf;->D(Lg04/b6;)V

    .line 1244
    .line 1245
    .line 1246
    goto :goto_10

    .line 1247
    :cond_3b
    invoke-virtual {v11, v8}, Lcom/anthropic/claude/conversation/channel/f;->CD(Lf84/dl;)V

    .line 1248
    .line 1249
    .line 1250
    return-void
.end method

.method public final F3(Lg04/bf;Lj18/bj9;)V
    .locals 5

    invoke-virtual {p1}, Lg04/bf;->B()V

    iget-object v3, p1, Lg04/bf;->C:Lf60/db;

    check-cast v3, Lf84/dl;

    invoke-virtual {v3}, Lf84/dl;->FJ()Lp83/n;

    move-result-object v0

    iget-object v1, p2, Lj18/bj9;->JZ:Ljava/lang/String;

    iget-object v4, p2, Lj18/bj9;->JX:Ljava/lang/String;

    new-instance v2, Lk32/d5;

    invoke-direct {v2, v1}, Lk32/d5;-><init>(Ljava/lang/String;)V

    invoke-interface {v0, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {v3}, Lf84/dl;->FR()Lp83/l;

    move-result-object v0

    invoke-static {v0, v4}, Ld98/fq;->B4(Lp83/l;Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {v3}, Lf84/dl;->FK()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-static {v3, p2}, Lcom/anthropic/claude/conversation/channel/f;->CS(Lf84/dl;Lj18/bj9;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {v3}, Lf84/dl;->FJ()Lp83/n;

    move-result-object v0

    new-instance v1, Lk32/d5;

    invoke-direct {v1, v4}, Lk32/d5;-><init>(Ljava/lang/String;)V

    invoke-interface {v0, v1}, Lp83/n;->DB(Ljava/lang/Object;)Lp83/n;

    move-result-object v0

    iget-object v1, v3, Lf84/dl;->BK:Lh9/cj;

    invoke-virtual {v1, v0}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    :cond_0
    invoke-static {p2}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p2

    const/4 v0, 0x0

    invoke-virtual {p0, p1, p2, v0}, Lcom/anthropic/claude/conversation/channel/f;->F2(Lg04/bf;Ljava/util/List;Z)V

    return-void
.end method

.method public final H()Lp93/p;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/conversation/channel/f;->K1:Lp93/cd;

    return-object v0
.end method

.method public final N()Lf60/bd;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/conversation/channel/f;->KP:Lf84/cn;

    return-object v0
.end method

.method public final Z(Lf60/fp;)V
    .locals 2

    new-instance v0, Lf84/c6;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lf84/c6;-><init>(Lcom/anthropic/claude/conversation/channel/f;B)V

    iget-object p0, p0, Lcom/anthropic/claude/conversation/channel/f;->KF:Lg04/b2;

    invoke-virtual {p0, v0}, Lg04/b2;->C(Lp69/g;)Lp90/cx;

    new-instance v0, Lf78/b7;

    const/4 v1, 0x2

    invoke-direct {v0, p1, v1}, Lf78/b7;-><init>(Ljava/lang/Object;B)V

    invoke-virtual {p0, v0}, Lg04/b2;->C(Lp69/g;)Lp90/cx;

    return-void
.end method

.method public final close()V
    .locals 0

    return-void
.end method
