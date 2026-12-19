.class public final synthetic Lcom/anthropic/claude/conversation/sse/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp69/g;


# instance fields
.field public final synthetic CF:Lf94/bc_;

.field public final synthetic CG:Lf60/hf;

.field public final synthetic CH:Lf60/hb;

.field public final synthetic CJ:Ljava/lang/Throwable;

.field public final synthetic CK:Lf94/d;


# direct methods
.method public synthetic constructor <init>(Lf94/bc_;Lf60/hf;Lf60/hb;Ljava/lang/Throwable;Lf94/d;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/conversation/sse/b;->CF:Lf94/bc_;

    iput-object p2, p0, Lcom/anthropic/claude/conversation/sse/b;->CG:Lf60/hf;

    iput-object p3, p0, Lcom/anthropic/claude/conversation/sse/b;->CH:Lf60/hb;

    iput-object p4, p0, Lcom/anthropic/claude/conversation/sse/b;->CJ:Ljava/lang/Throwable;

    iput-object p5, p0, Lcom/anthropic/claude/conversation/sse/b;->CK:Lf94/d;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 29

    move-object/from16 v8, p1

    check-cast v8, Lg04/bf;

    move-object/from16 v14, p0

    iget-object v10, v14, Lcom/anthropic/claude/conversation/sse/b;->CF:Lf94/bc_;

    iget-object v0, v10, Lf94/bc_;->KW:Le92/hm;

    move-object/from16 v27, v0

    invoke-virtual {v8}, Lg04/bf;->B()V

    iget-object v11, v8, Lg04/bf;->C:Lf60/db;

    check-cast v11, Lf94/cl;

    iget-object v4, v14, Lcom/anthropic/claude/conversation/sse/b;->CK:Lf94/d;

    iget-object v0, v4, Lf94/d;->G:Lc70/mp;

    invoke-static {v11, v0}, Lg04/b8;->B3(Lf94/cl;Lc70/mp;)V

    iget-object v0, v11, Lf94/cl;->B:Lg04/f;

    move-object/from16 v28, v0

    invoke-virtual {v11}, Lf94/cl;->G()Lf94/r;

    move-result-object v0

    instance-of v5, v0, Lf94/q;

    invoke-virtual {v11}, Lf94/cl;->BL()Lf88/dx;

    move-result-object v0

    invoke-virtual {v0}, Lf88/dx;->F()Lf88/kk;

    move-result-object v0

    iget-object v15, v0, Lf88/kk;->B:Lc89/f2;

    invoke-virtual {v11}, Lf94/cl;->G()Lf94/r;

    move-result-object v3

    instance-of v0, v3, Lf94/m;

    if-eqz v0, :cond_0

    check-cast v3, Lf94/m;

    goto :goto_0

    :cond_0
    const/4 v3, 0x0

    :goto_0
    iget-object v12, v14, Lcom/anthropic/claude/conversation/sse/b;->CG:Lf60/hf;

    iget-object v13, v14, Lcom/anthropic/claude/conversation/sse/b;->CJ:Ljava/lang/Throwable;

    if-eqz v3, :cond_1

    invoke-static {v13}, Lf94/bd;->K(Ljava/lang/Throwable;)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {v4, v12}, Lf94/d;->B(Lf60/hf;)Z

    move-result v0

    const/4 v9, 0x1

    if-eqz v0, :cond_2

    iget v0, v4, Lf94/d;->C:I

    if-gtz v0, :cond_2

    :cond_1
    const/4 v9, 0x0

    :cond_2
    invoke-static {v11, v12}, Lf94/bc_;->DB(Lf94/cl;Lf60/hf;)Z

    move-result v26

    const/4 v2, 0x1

    if-eqz v3, :cond_3

    iget-boolean v0, v3, Lf94/m;->CG:Z

    if-ne v0, v2, :cond_3

    instance-of v0, v13, Lcom/anthropic/claude/chat/parse/sse/ServerSentEventException;

    if-eqz v0, :cond_3

    instance-of v0, v12, Lf60/hc;

    const/4 v7, 0x1

    if-nez v0, :cond_4

    if-nez v26, :cond_4

    :cond_3
    const/4 v7, 0x0

    :cond_4
    if-eqz v3, :cond_5

    iget-object v4, v3, Lf94/m;->CF:Lf94/c;

    if-eqz v4, :cond_5

    if-nez v9, :cond_6

    if-nez v7, :cond_6

    :cond_5
    const/4 v4, 0x0

    :cond_6
    if-eqz v3, :cond_7

    iget-boolean v0, v3, Lf94/m;->CH:Z

    if-eq v0, v2, :cond_8

    :cond_7
    const/4 v3, 0x0

    if-eqz v26, :cond_9

    :cond_8
    const/4 v3, 0x1

    :cond_9
    const/4 v0, 0x1

    if-nez v4, :cond_a

    const/4 v0, 0x0

    :cond_a
    sget-object v1, Lf94/bd;->B:Ljava/util/List;

    const/4 v6, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    if-nez v5, :cond_11

    if-nez v0, :cond_11

    invoke-static {v13}, Lf94/bd;->R(Ljava/lang/Throwable;)Z

    move-result v0

    if-eqz v0, :cond_e

    instance-of v0, v13, Lcom/anthropic/claude/chat/parse/sse/ServerSentEventError;

    const/4 v1, 0x0

    if-eqz v0, :cond_b

    move-object v1, v13

    check-cast v1, Lcom/anthropic/claude/chat/parse/sse/ServerSentEventError;

    :cond_b
    const/4 v0, 0x0

    if-eqz v1, :cond_c

    iget-object v0, v1, Lcom/anthropic/claude/chat/parse/sse/ServerSentEventError;->CF:Lcom/anthropic/claude/api/errors/b;

    :cond_c
    const/4 v1, 0x0

    if-eqz v0, :cond_d

    invoke-virtual {v0}, Lcom/anthropic/claude/api/errors/b;->G()Ljava/lang/Boolean;

    move-result-object v0

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    :cond_d
    if-nez v1, :cond_e

    new-instance v9, Lf60/d6;

    invoke-static {v13}, Lf07/bv;->C8(Ljava/lang/Throwable;)Lf88/cw;

    move-result-object v0

    invoke-direct {v9, v0, v6}, Lf60/d6;-><init>(Lf88/cw;Z)V

    goto :goto_1

    :cond_e
    new-instance v9, Lf60/d4;

    instance-of v0, v13, Lcom/anthropic/claude/chat/parse/sse/ServerSentEventError;

    const/4 v1, 0x0

    if-eqz v0, :cond_f

    move-object v1, v13

    check-cast v1, Lcom/anthropic/claude/chat/parse/sse/ServerSentEventError;

    :cond_f
    const/16 v18, 0x0

    if-eqz v1, :cond_10

    iget-object v0, v1, Lcom/anthropic/claude/chat/parse/sse/ServerSentEventError;->CF:Lcom/anthropic/claude/api/errors/b;

    move-object/from16 v18, v0

    :cond_10
    invoke-static {v13}, Lf07/bv;->C8(Ljava/lang/Throwable;)Lf88/cw;

    move-result-object v19

    move-object/from16 v16, v9

    const/16 v17, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x1f3

    invoke-direct/range {v16 .. v25}, Lf60/d4;-><init>(Ljava/lang/String;Lcom/anthropic/claude/api/errors/b;Lf88/cw;Lf60/d6;ZZZZI)V

    goto :goto_1

    :cond_11
    new-instance v9, Lf60/d5;

    invoke-static {v13}, Lf07/bv;->C8(Ljava/lang/Throwable;)Lf88/cw;

    move-result-object v0

    invoke-direct {v9, v5, v0, v2}, Lf60/d5;-><init>(ZLf88/cw;Z)V

    :goto_1
    instance-of v0, v9, Lf60/d5;

    if-eqz v0, :cond_12

    if-eqz v7, :cond_12

    if-nez v3, :cond_12

    check-cast v9, Lf60/d5;

    iget-boolean v0, v9, Lf60/d5;->B:Z

    iget-object v1, v9, Lf60/d5;->C:Lf88/cw;

    new-instance v9, Lf60/d5;

    invoke-direct {v9, v0, v1, v6}, Lf60/d5;-><init>(ZLf88/cw;Z)V

    :cond_12
    invoke-virtual {v11}, Lf94/cl;->G()Lf94/r;

    move-result-object v0

    instance-of v1, v0, Lf94/p;

    if-eqz v1, :cond_13

    check-cast v0, Lf94/p;

    goto :goto_2

    :cond_13
    const/4 v0, 0x0

    :goto_2
    const/4 v3, 0x0

    if-eqz v0, :cond_14

    invoke-interface {v0}, Lf94/p;->FQ()Lf94/c;

    move-result-object v3

    :cond_14
    instance-of v7, v9, Lf60/d6;

    instance-of v0, v9, Lf60/d4;

    if-eqz v0, :cond_15

    if-eqz v26, :cond_15

    invoke-static {v11}, Lf04/ds;->C3(Lf94/cl;)Z

    move-result v0

    if-eqz v0, :cond_15

    invoke-static {v11}, Lf07/bv;->C3(Lg04/h;)V

    goto/16 :goto_6

    :cond_15
    if-nez v5, :cond_17

    if-nez v7, :cond_16

    instance-of v0, v13, Lcom/anthropic/claude/chat/parse/sse/ServerSentEventError;

    if-nez v0, :cond_17

    :cond_16
    invoke-virtual {v10, v8, v12, v7, v9}, Lf94/bc_;->BS(Lg04/bf;Lf60/hf;ZLf60/d8;)Lf60/d8;

    move-result-object v9

    goto/16 :goto_6

    :cond_17
    instance-of v0, v9, Lf60/d5;

    if-eqz v0, :cond_1e

    invoke-static {v13}, Lf94/bd;->R(Ljava/lang/Throwable;)Z

    move-result v0

    if-nez v0, :cond_1e

    invoke-static {v11, v12}, Lf94/bc_;->C2(Lf94/cl;Lf60/hf;)Z

    move-result v0

    if-nez v0, :cond_1e

    invoke-virtual {v8}, Lg04/bf;->B()V

    invoke-virtual/range {v28 .. v28}, Lg04/f;->CJ()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_1e

    invoke-virtual {v11}, Lf94/cl;->C5()Lp83/f;

    move-result-object v0

    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :cond_18
    :goto_3
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_19

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    instance-of v2, v0, Lf88/hq;

    if-eqz v2, :cond_18

    invoke-virtual {v7, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_19
    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    move-result v16

    const/4 v2, 0x0

    :cond_1a
    :goto_4
    move/from16 v0, v16

    if-ge v2, v0, :cond_1b

    invoke-virtual {v7, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v17

    add-int/lit8 v2, v2, 0x1

    move-object/from16 v0, v17

    check-cast v0, Lf88/hq;

    iget-object v0, v0, Lf88/hq;->G:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1a

    move-object/from16 v0, v17

    invoke-virtual {v5, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_4

    :cond_1b
    invoke-virtual {v5}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_1e

    invoke-virtual {v5}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_1d

    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    move-result v17

    const/4 v7, 0x0

    :cond_1c
    move/from16 v0, v17

    if-ge v7, v0, :cond_1d

    invoke-virtual {v5, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    add-int/lit8 v7, v7, 0x1

    check-cast v0, Lf88/hq;

    invoke-virtual/range {v27 .. v27}, Le92/hm;->T()Ljava/util/HashSet;

    move-result-object v16

    iget-object v0, v0, Lf88/hq;->C:Ljava/lang/String;

    move-object/from16 v2, v16

    invoke-virtual {v2, v0}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1c

    goto :goto_5

    :cond_1d
    iget-object v0, v11, Lf94/cl;->Q:Lh9/cj;

    new-instance v2, Lk32/d5;

    invoke-direct {v2, v1}, Lk32/d5;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v2}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    const-string v0, "client tool asks kept through the drop"

    new-array v1, v6, [Lg59/b2;

    invoke-virtual {v10, v0, v1}, Lf94/bc_;->CT(Ljava/lang/String;[Lg59/b2;)V

    new-instance v5, Lf94/bp;

    iget-object v0, v11, Lf94/cl;->R:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    sget-wide v16, Lf94/bd;->H:J

    invoke-static/range {v16 .. v17}, Lp80/j;->P(J)J

    move-result-wide v16

    add-long v0, v16, v0

    invoke-direct {v5, v0, v1}, Lf94/bp;-><init>(J)V

    invoke-virtual {v8, v5}, Lg04/bf;->D(Lg04/b6;)V

    :cond_1e
    :goto_5
    new-instance v0, Lf96/j;

    invoke-direct {v0, v9}, Lf96/j;-><init>(Lf60/d8;)V

    invoke-virtual {v10, v8, v0}, Lf94/bc_;->CX(Lg04/bf;Lf96/p;)V

    :goto_6
    instance-of v0, v13, Lcom/anthropic/claude/conversation/sse/SavedMessageNotAnsweredException;

    if-eqz v0, :cond_1f

    sget-object v0, Lf94/ch;->CH:Lf94/ch;

    invoke-virtual {v8, v0}, Lg04/bf;->D(Lg04/b6;)V

    :cond_1f
    instance-of v0, v9, Lf60/d5;

    if-eqz v0, :cond_35

    const/4 v0, 0x0

    if-eqz v3, :cond_20

    iget-object v0, v3, Lf94/c;->F:Ljava/lang/String;

    :cond_20
    sget-object v25, Lc84/c8;->CF:Lc84/c8;

    if-eqz v0, :cond_31

    iget-object v0, v10, Lf94/bc_;->KV:Lf95/p;

    move-object/from16 v16, v0

    iget-object v0, v3, Lf94/c;->F:Ljava/lang/String;

    move-object/from16 v18, v0

    iget-object v0, v3, Lf94/c;->B:Ljava/lang/String;

    move-object/from16 v19, v0

    iget-object v14, v3, Lf94/c;->D:Ljava/lang/String;

    iget-boolean v7, v3, Lf94/c;->H:Z

    iget-boolean v0, v3, Lf94/c;->J:Z

    move/from16 v23, v0

    move-object/from16 v0, v27

    iget-object v0, v0, Le92/hm;->CH:Ljava/lang/Object;

    check-cast v0, Lp83/l;

    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v17

    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    const/4 v4, 0x0

    if-eqz v0, :cond_23

    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_23

    move-object v0, v4

    check-cast v0, Lf88/v;

    iget-object v0, v0, Lf88/v;->B:Lf88/bc_;

    iget v5, v0, Lf88/bc_;->D:I

    :cond_21
    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Lf88/v;

    iget-object v1, v1, Lf88/v;->B:Lf88/bc_;

    iget v1, v1, Lf88/bc_;->D:I

    if-ge v5, v1, :cond_22

    move-object v4, v0

    move v5, v1

    :cond_22
    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-nez v0, :cond_21

    :cond_23
    check-cast v4, Lf88/v;

    const/16 v24, 0x0

    if-eqz v4, :cond_2b

    iget-object v0, v4, Lf88/v;->B:Lf88/bc_;

    if-eqz v0, :cond_2b

    invoke-virtual {v0}, Lf88/bc_;->K()Lc89/b6;

    move-result-object v4

    if-eqz v4, :cond_2b

    instance-of v0, v4, Lc89/dk;

    if-eqz v0, :cond_24

    const-string v24, "text"

    goto :goto_7

    :cond_24
    instance-of v0, v4, Lc89/f2;

    if-eqz v0, :cond_25

    const-string v24, "tool_use"

    goto :goto_7

    :cond_25
    instance-of v0, v4, Lc89/f0;

    if-eqz v0, :cond_26

    const-string v24, "tool_result"

    goto :goto_7

    :cond_26
    instance-of v0, v4, Lc89/dp;

    if-eqz v0, :cond_27

    const-string v24, "thinking"

    goto :goto_7

    :cond_27
    instance-of v0, v4, Lc89/fm;

    if-eqz v0, :cond_28

    const-string v24, "voice_note"

    goto :goto_7

    :cond_28
    instance-of v0, v4, Lc89/fh;

    if-eqz v0, :cond_29

    const-string v24, "bell"

    goto :goto_7

    :cond_29
    instance-of v0, v4, Lc89/bq;

    if-eqz v0, :cond_2a

    const-string v24, "flag"

    goto :goto_7

    :cond_2a
    const-string v24, "unknown"

    :cond_2b
    :goto_7
    iget-object v0, v3, Lf94/c;->C:Ljava/lang/String;

    move-object/from16 v20, v0

    invoke-static {v13}, Lf94/bd;->B(Ljava/lang/Throwable;)Lcom/anthropic/claude/api/errors/b;

    move-result-object v3

    if-eqz v3, :cond_2e

    instance-of v0, v3, Lcom/anthropic/claude/api/errors/ClaudeApiError$OverloadedApiError;

    if-eqz v0, :cond_2c

    sget-object v25, Lc84/c8;->CG:Lc84/c8;

    goto :goto_8

    :cond_2c
    instance-of v0, v3, Lcom/anthropic/claude/api/errors/ClaudeApiError$ServerError;

    if-eqz v0, :cond_2d

    sget-object v25, Lc84/c8;->CH:Lc84/c8;

    goto :goto_8

    :cond_2d
    sget-object v0, Lc98/d;->K8:Lc98/d;

    invoke-virtual {v3, v0}, Lcom/anthropic/claude/api/errors/b;->B9(Lc98/d;)Z

    move-result v0

    if-eqz v0, :cond_2e

    sget-object v25, Lc84/c8;->CJ:Lc84/c8;

    :cond_2e
    :goto_8
    invoke-static {v13}, Lf94/bd;->R(Ljava/lang/Throwable;)Z

    move-result v26

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v8}, Lg04/bf;->B()V

    iget-object v9, v8, Lg04/bf;->F:Lg04/b3;

    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v22

    move-object/from16 v17, v8

    const/16 v21, 0x1

    invoke-virtual/range {v16 .. v25}, Lf95/p;->B2(Lg04/bf;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;ZLjava/lang/String;Lc84/c8;)Lf88/lg;

    move-result-object v0

    const v1, 0x3ffef

    invoke-static {v0, v6, v6, v6, v1}, Lf88/lg;->B38(Lf88/lg;ZILf88/lf;I)Lf88/lg;

    move-result-object v3

    if-eqz v26, :cond_2f

    invoke-virtual {v8}, Lg04/bf;->B()V

    new-instance v0, Lf60/gs;

    sget-object v1, Lf60/gr;->CF:Lf60/gr;

    move-object/from16 v2, v25

    invoke-direct {v0, v1, v2}, Lf60/gs;-><init>(Lf60/gr;Lc84/c8;)V

    invoke-virtual {v11, v0}, Lf94/cl;->H(Lf60/gx;)V

    sget-object v0, Lf94/c8;->CH:Lf94/c8;

    invoke-virtual {v8, v0}, Lg04/bf;->D(Lg04/b6;)V

    invoke-virtual/range {v28 .. v28}, Lg04/f;->D9()Lp83/l;

    move-result-object v4

    invoke-virtual/range {v28 .. v28}, Lg04/f;->D9()Lp83/l;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Map;->size()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    new-instance v16, Lf88/lf;

    iget-wide v0, v9, Lg04/b3;->B:J

    move-wide/from16 v20, v0

    iget-boolean v0, v9, Lg04/b3;->D:Z

    move/from16 v22, v0

    const-string v19, "error"

    const/16 v17, 0x5

    const/16 v18, 0x0

    const-wide/16 v23, 0x0

    invoke-direct/range {v16 .. v24}, Lf88/lf;-><init>(IILjava/lang/String;JZJ)V

    move-object/from16 v0, v16

    const v1, 0x1ffff

    invoke-static {v3, v6, v6, v0, v1}, Lf88/lg;->B38(Lf88/lg;ZILf88/lf;I)Lf88/lg;

    move-result-object v0

    invoke-interface {v4, v5, v0}, Lp83/l;->BB(Ljava/lang/Object;Ljava/lang/Object;)Lp83/l;

    move-result-object v0

    move-object/from16 v1, v28

    iget-object v1, v1, Lg04/f;->B1:Lh9/cj;

    invoke-virtual {v1, v0}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    goto :goto_9

    :cond_2f
    invoke-static {v8, v3, v6, v14}, Lf95/p;->C(Lg04/bf;Lf88/lg;Ljava/lang/Long;Ljava/lang/String;)V

    :goto_9
    if-eqz v15, :cond_35

    invoke-static {v13}, Lf94/bd;->R(Ljava/lang/Throwable;)Z

    move-result v0

    if-nez v0, :cond_35

    invoke-virtual {v8}, Lg04/bf;->B()V

    iget-object v3, v15, Lc89/f2;->F:Ljava/lang/String;

    if-eqz v3, :cond_35

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v0

    if-gtz v0, :cond_30

    const/4 v3, 0x0

    :cond_30
    if-eqz v3, :cond_35

    iget-object v0, v11, Lf94/cl;->H:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Long;

    if-eqz v0, :cond_35

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v4

    new-instance v0, Lg04/w;

    invoke-direct {v0, v15}, Lg04/w;-><init>(Lc89/f2;)V

    invoke-static {v11, v0}, Lf04/dp;->M(Lg04/h;Lg04/z;)V

    iget-object v0, v11, Lf94/cl;->P:Lh9/cj;

    invoke-static {v3}, Lk32/fm;->B(Ljava/lang/String;)Lk32/fm;

    move-result-object v1

    invoke-virtual {v0, v1}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    new-instance v0, Lg59/b2;

    const-string v1, "toolUseId"

    invoke-direct {v0, v1, v3}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    filled-new-array {v0}, [Lg59/b2;

    move-result-object v0

    const-string v1, "tool approval kept through the drop"

    invoke-virtual {v10, v1, v0}, Lf94/bc_;->CT(Ljava/lang/String;[Lg59/b2;)V

    new-instance v0, Lf94/bq;

    sget-wide v1, Lf94/bd;->G:J

    invoke-static {v1, v2}, Lp80/j;->P(J)J

    move-result-wide v1

    add-long/2addr v1, v4

    invoke-direct {v0, v3, v1, v2}, Lf94/bq;-><init>(Ljava/lang/String;J)V

    invoke-virtual {v8, v0}, Lg04/bf;->D(Lg04/b6;)V

    goto :goto_a

    :cond_31
    if-eqz v4, :cond_35

    invoke-interface {v12}, Lf60/hf;->CG()Lf60/jn;

    move-result-object v18

    invoke-static/range {v18 .. v18}, Lf04/fx;->BD(Lf60/jn;)Lf60/g5;

    move-result-object v0

    if-eqz v0, :cond_32

    sget-object v0, Lf96/g;->CH:Lf96/g;

    invoke-virtual {v10, v8, v0}, Lf94/bc_;->CX(Lg04/bf;Lf96/p;)V

    :cond_32
    iget-object v3, v10, Lf94/bc_;->KV:Lf95/p;

    invoke-interface {v12}, Lf60/hf;->PV()Ljava/lang/String;

    move-result-object v16

    invoke-interface {v12}, Lf60/hf;->FJ()Ljava/lang/String;

    move-result-object v17

    invoke-interface/range {v18 .. v18}, Lf60/jn;->N()Lf60/h6;

    move-result-object v0

    iget-object v0, v0, Lf60/h6;->B:Ljava/lang/String;

    move-object/from16 v18, v0

    iget-object v4, v4, Lf94/c;->D:Ljava/lang/String;

    instance-of v0, v12, Lf60/hc;

    if-nez v0, :cond_33

    new-instance v0, Lf60/h7;

    invoke-interface {v12}, Lf60/hf;->FJ()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Lf60/h7;-><init>(Ljava/lang/String;)V

    iget-object v1, v14, Lcom/anthropic/claude/conversation/sse/b;->CH:Lf60/hb;

    invoke-static {v1, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_34

    :cond_33
    const/4 v1, 0x1

    :cond_34
    move-object v14, v3

    move-object v15, v8

    move-object/from16 v23, v25

    const/16 v19, 0x0

    invoke-virtual/range {v14 .. v23}, Lf95/p;->B2(Lg04/bf;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Boolean;ZLjava/lang/String;Lc84/c8;)Lf88/lg;

    move-result-object v0

    const v2, 0x3fff7

    invoke-static {v0, v1, v6, v6, v2}, Lf88/lg;->B38(Lf88/lg;ZILf88/lf;I)Lf88/lg;

    move-result-object v0

    invoke-static {v8, v0, v6, v4}, Lf95/p;->C(Lg04/bf;Lf88/lg;Ljava/lang/Long;Ljava/lang/String;)V

    :cond_35
    :goto_a
    invoke-static {v13}, Lf94/bd;->B(Ljava/lang/Throwable;)Lcom/anthropic/claude/api/errors/b;

    move-result-object v3

    instance-of v0, v3, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;

    if-eqz v0, :cond_36

    check-cast v3, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;

    goto :goto_b

    :cond_36
    const/4 v3, 0x0

    :goto_b
    if-eqz v3, :cond_38

    iget-object v0, v3, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->G:Lc98/g;

    if-eqz v0, :cond_37

    const/4 v3, 0x0

    :cond_37
    if-eqz v3, :cond_38

    iget-object v3, v3, Lcom/anthropic/claude/api/errors/ClaudeApiError$RateLimitApiError;->F:Lc92/b9;

    if-eqz v3, :cond_38

    new-instance v0, Lf96/m;

    new-instance v1, Lg04/r;

    invoke-direct {v1, v3}, Lg04/r;-><init>(Lc92/b9;)V

    invoke-direct {v0, v1}, Lf96/m;-><init>(Lg04/z;)V

    invoke-virtual {v10, v8, v0}, Lf94/bc_;->CX(Lg04/bf;Lf96/p;)V

    invoke-interface {v3}, Lc92/b9;->TT()Lc92/bz;

    move-result-object v0

    if-eqz v0, :cond_38

    iget-object v0, v0, Lc92/bz;->B:Lc92/bv;

    if-eqz v0, :cond_38

    new-instance v1, Lf96/k;

    invoke-static {v3}, Lc92/bb;->D(Lc92/b9;)Z

    move-result v2

    invoke-direct {v1, v0, v2}, Lf96/k;-><init>(Lc92/bv;Z)V

    invoke-virtual {v10, v8, v1}, Lf94/bc_;->CX(Lg04/bf;Lf96/p;)V

    :cond_38
    invoke-static {v11}, Lf04/dp;->B3(Lf94/cl;)V

    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method
