.class public final Lcom/anthropic/claude/conversation/sse/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp93/q;


# instance fields
.field public final synthetic CF:Lf94/bc_;

.field public final synthetic CG:Lf60/hf;

.field public final synthetic CH:Lp70/b2;

.field public final synthetic CJ:Lp70/b7;

.field public final synthetic CK:Lf94/d;

.field public final synthetic CL:Lcom/anthropic/claude/conversation/sse/g;

.field public final synthetic CM:Lf60/hb;


# direct methods
.method public constructor <init>(Lf94/bc_;Lf60/hf;Lp70/b2;Lp70/b7;Lf94/d;Lcom/anthropic/claude/conversation/sse/g;Lf60/hb;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/conversation/sse/d;->CF:Lf94/bc_;

    iput-object p2, p0, Lcom/anthropic/claude/conversation/sse/d;->CG:Lf60/hf;

    iput-object p3, p0, Lcom/anthropic/claude/conversation/sse/d;->CH:Lp70/b2;

    iput-object p4, p0, Lcom/anthropic/claude/conversation/sse/d;->CJ:Lp70/b7;

    iput-object p5, p0, Lcom/anthropic/claude/conversation/sse/d;->CK:Lf94/d;

    iput-object p6, p0, Lcom/anthropic/claude/conversation/sse/d;->CL:Lcom/anthropic/claude/conversation/sse/g;

    iput-object p7, p0, Lcom/anthropic/claude/conversation/sse/d;->CM:Lf60/hb;

    return-void
.end method


# virtual methods
.method public final B(Lc89/df;Lf72/x;)Ljava/lang/Object;
    .locals 29

    .line 64
    sget-object v12, Lp52/b9;->CF:Lp52/b9;

    move-object/from16 v0, p2

    iget-object v3, v0, Lf72/x;->CG:Ljava/lang/Object;

    .line 65
    sget-object v26, Lp59/b;->CF:Lp59/b;

    .line 66
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-boolean v0, v0, Lf72/x;->CH:Z

    move-object/from16 v10, p0

    if-nez v0, :cond_6f

    move-object/from16 v9, p1

    const/4 v5, 0x0

    const/4 v13, 0x1

    if-eqz p1, :cond_3

    .line 67
    instance-of v0, v9, Lc89/w;

    if-eqz v0, :cond_0

    .line 68
    iget-object v0, v10, Lcom/anthropic/claude/conversation/sse/d;->CF:Lf94/bc_;

    .line 69
    iget-object v0, v0, Lf94/bc_;->KK:Lp93/cl;

    .line 70
    new-instance v1, Lf60/dm;

    move-object v2, v9

    check-cast v2, Lc89/w;

    invoke-direct {v1, v2}, Lf60/dm;-><init>(Lc89/w;)V

    invoke-virtual {v0, v1}, Lp93/cl;->C(Ljava/lang/Object;)Z

    goto :goto_0

    .line 71
    :cond_0
    instance-of v0, v9, Lc89/cq;

    if-eqz v0, :cond_1

    .line 72
    iget-object v0, v10, Lcom/anthropic/claude/conversation/sse/d;->CF:Lf94/bc_;

    .line 73
    iget-object v0, v0, Lf94/bc_;->KK:Lp93/cl;

    .line 74
    sget-object v1, Lf60/dn;->CH:Lf60/dn;

    invoke-virtual {v0, v1}, Lp93/cl;->C(Ljava/lang/Object;)Z

    goto :goto_0

    .line 75
    :cond_1
    instance-of v0, v9, Lc89/d8;

    if-eqz v0, :cond_2

    .line 76
    iget-object v0, v10, Lcom/anthropic/claude/conversation/sse/d;->CF:Lf94/bc_;

    .line 77
    iget-object v6, v0, Lf94/bc_;->KF:Lm06/d;

    move-object v4, v9

    .line 78
    check-cast v4, Lc89/d8;

    .line 79
    new-instance v0, Lf88/n5;

    .line 80
    iget-object v1, v4, Lc89/d8;->B:Ljava/lang/String;

    .line 81
    iget-object v2, v4, Lc89/d8;->C:Ljava/lang/String;

    .line 82
    new-instance v3, Lf88/g;

    .line 83
    iget-object v7, v4, Lc89/d8;->F:Ljava/lang/String;

    .line 84
    invoke-direct {v3, v7}, Lf88/g;-><init>(Ljava/lang/String;)V

    .line 85
    iget-object v4, v4, Lc89/d8;->D:Lp80/n;

    .line 86
    invoke-virtual {v4}, Lp80/n;->K()J

    move-result-wide v7

    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v4

    .line 87
    invoke-direct/range {v0 .. v5}, Lf88/n5;-><init>(Ljava/lang/String;Ljava/lang/String;Lf88/g;Ljava/lang/Long;Z)V

    .line 88
    iget-object v1, v6, Lm06/d;->CJ:Ljava/lang/Object;

    check-cast v1, Lh9/cj;

    .line 89
    invoke-virtual {v1, v0}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    goto :goto_0

    .line 90
    :cond_2
    instance-of v0, v9, Lc89/bn;

    if-eqz v0, :cond_3

    move-object v0, v9

    .line 91
    check-cast v0, Lc89/bn;

    .line 92
    iget-object v0, v0, Lc89/bn;->B:Ljava/lang/Boolean;

    .line 93
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 94
    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    iget-object v0, v10, Lcom/anthropic/claude/conversation/sse/d;->CG:Lf60/hf;

    invoke-interface {v0}, Lf60/hf;->CG()Lf60/jn;

    move-result-object v0

    invoke-interface {v0}, Lf60/jn;->N()Lf60/h6;

    move-result-object v0

    .line 95
    iget-boolean v0, v0, Lf60/h6;->Q:Z

    if-nez v0, :cond_3

    .line 96
    iget-object v0, v10, Lcom/anthropic/claude/conversation/sse/d;->CH:Lp70/b2;

    iput-boolean v13, v0, Lp70/b2;->CF:Z

    .line 97
    :cond_3
    :goto_0
    iget-object v0, v10, Lcom/anthropic/claude/conversation/sse/d;->CJ:Lp70/b7;

    iget-object v8, v0, Lp70/b7;->CF:Ljava/lang/Object;

    check-cast v8, Lf97/r;

    .line 98
    iget-object v0, v8, Lf97/r;->H:Ld98/b43;

    .line 99
    sget-object v27, Le68/m;->CH:Le68/m;

    sget-object v28, Le68/l;->CH:Le68/l;

    iget-object v15, v8, Lf97/r;->C:Lq14/c;

    iget-object v6, v8, Lf97/r;->B:Le92/hm;

    iget-object v7, v8, Lf97/r;->P:Ljava/util/LinkedHashMap;

    iget-object v1, v8, Lf97/r;->N:Ljava/util/HashMap;

    iget-object v3, v8, Lf97/r;->M:Ljava/util/LinkedHashMap;

    .line 100
    instance-of v2, v9, Lc89/ck;

    if-eqz v2, :cond_6

    move-object v5, v9

    .line 101
    check-cast v5, Lc89/ck;

    .line 102
    iget-object v0, v5, Lc89/ck;->B:Lc89/t;

    .line 103
    iget-object v4, v0, Lc89/t;->B:Ljava/lang/String;

    .line 104
    iput-object v4, v8, Lf97/r;->S:Ljava/lang/String;

    const/4 v0, 0x0

    if-eqz v4, :cond_5

    .line 105
    iput-boolean v13, v8, Lf97/r;->T:Z

    .line 106
    invoke-virtual {v3}, Ljava/util/LinkedHashMap;->clear()V

    .line 107
    invoke-virtual {v1}, Ljava/util/HashMap;->clear()V

    .line 108
    invoke-virtual {v7}, Ljava/util/LinkedHashMap;->clear()V

    .line 109
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 110
    sget-object v0, Lp87/d;->CL:Lp87/d;

    .line 111
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 112
    iput-object v0, v6, Le92/hm;->CH:Ljava/lang/Object;

    .line 113
    iput-object v4, v6, Le92/hm;->CG:Ljava/lang/Object;

    .line 114
    invoke-static {}, Lp52/v;->P()Lp53/d;

    move-result-object v3

    .line 115
    iget-object v0, v5, Lc89/ck;->C:Ljava/lang/String;

    if-eqz v0, :cond_4

    .line 116
    new-instance v1, Lk32/d5;

    invoke-direct {v1, v0}, Lk32/d5;-><init>(Ljava/lang/String;)V

    .line 117
    iget-object v0, v1, Lk32/d5;->B:Ljava/lang/String;

    .line 118
    new-instance v1, Lf96/n;

    .line 119
    invoke-direct {v1, v0, v4}, Lf96/n;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 120
    invoke-virtual {v3, v1}, Lp53/d;->add(Ljava/lang/Object;)Z

    .line 121
    :cond_4
    new-instance v0, Lf96/c;

    .line 122
    iget-object v1, v5, Lc89/ck;->B:Lc89/t;

    .line 123
    iget-object v1, v1, Lc89/t;->C:Ljava/lang/String;

    .line 124
    invoke-direct {v0, v4, v1}, Lf96/c;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 125
    invoke-virtual {v3, v0}, Lp53/d;->add(Ljava/lang/Object;)Z

    .line 126
    invoke-static {v3}, Lp52/v;->J(Ljava/util/List;)Lp53/d;

    move-result-object v0

    :cond_5
    if-eqz v0, :cond_65

    move-object v12, v0

    goto/16 :goto_14

    .line 127
    :cond_6
    instance-of v2, v9, Lc89/bj;

    const/4 v14, 0x2

    const/16 v24, 0x0

    if-eqz v2, :cond_16

    .line 128
    invoke-static {}, Lp52/v;->P()Lp53/d;

    move-result-object v5

    move-object v11, v9

    .line 129
    check-cast v11, Lc89/bj;

    .line 130
    iget-object v7, v11, Lc89/bj;->C:Lc89/b6;

    .line 131
    iget-object v4, v8, Lf97/r;->M:Ljava/util/LinkedHashMap;

    invoke-virtual {v4}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    check-cast v0, Ljava/lang/Iterable;

    .line 132
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 133
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :cond_7
    :goto_1
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_8

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Lf97/q;

    .line 134
    iget-object v1, v1, Lf97/q;->D:Lc89/b6;

    .line 135
    instance-of v1, v1, Lc89/f8;

    if-eqz v1, :cond_7

    .line 136
    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    .line 137
    :cond_8
    invoke-virtual {v4}, Ljava/util/AbstractMap;->size()I

    move-result v0

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v1

    const/4 v2, 0x1

    if-gt v0, v1, :cond_9

    const/4 v2, 0x0

    .line 138
    :cond_9
    instance-of v0, v7, Lc89/f8;

    if-eqz v0, :cond_a

    if-nez v2, :cond_11

    .line 139
    :cond_a
    new-instance v12, Ljava/util/ArrayList;

    invoke-direct {v12, v14}, Ljava/util/ArrayList;-><init>(I)V

    if-nez v0, :cond_10

    .line 140
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_10

    .line 141
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v16

    .line 142
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_f

    .line 143
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    .line 144
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_d

    move-object v0, v3

    .line 145
    check-cast v0, Lf97/q;

    .line 146
    iget v6, v0, Lf97/q;->C:I

    .line 147
    :cond_b
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    .line 148
    check-cast v1, Lf97/q;

    .line 149
    iget v1, v1, Lf97/q;->C:I

    if-le v6, v1, :cond_c

    move-object v3, v0

    move v6, v1

    .line 150
    :cond_c
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-nez v0, :cond_b

    .line 151
    :cond_d
    check-cast v3, Lf97/q;

    .line 152
    iget-object v0, v3, Lf97/q;->B:Ljava/lang/String;

    .line 153
    new-instance v1, Lf97/j;

    .line 154
    invoke-direct {v1, v0}, Lf97/j;-><init>(Ljava/lang/String;)V

    .line 155
    invoke-virtual {v12, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 156
    invoke-virtual {v4}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :goto_2
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_e

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map$Entry;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v1

    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lf97/q;

    .line 157
    iget-object v2, v8, Lf97/r;->P:Ljava/util/LinkedHashMap;

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    .line 158
    iget-object v0, v0, Lf97/q;->D:Lc89/b6;

    .line 159
    invoke-interface {v2, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_2

    .line 160
    :cond_e
    invoke-virtual {v4}, Ljava/util/LinkedHashMap;->clear()V

    goto :goto_3

    .line 161
    :cond_f
    invoke-static {}, Lo80/k;->B1()V

    return-object v24

    .line 162
    :cond_10
    :goto_3
    new-instance v3, Lf97/q;

    invoke-virtual {v4}, Ljava/util/AbstractMap;->size()I

    move-result v0

    invoke-virtual {v8, v0}, Lf97/r;->B(I)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v4}, Ljava/util/AbstractMap;->size()I

    move-result v0

    invoke-direct {v3, v6, v0, v7}, Lf97/q;-><init>(Ljava/lang/String;ILc89/b6;)V

    .line 163
    iget v1, v11, Lc89/bj;->B:I

    .line 164
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-interface {v4, v1, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 165
    new-instance v1, Lf97/k;

    .line 166
    invoke-direct {v1, v6, v0, v7}, Lf97/k;-><init>(Ljava/lang/String;ILc89/b6;)V

    .line 167
    invoke-virtual {v12, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 168
    :cond_11
    invoke-interface {v12}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_12

    const/4 v12, 0x0

    :cond_12
    if-eqz v12, :cond_13

    invoke-virtual {v8, v12}, Lf97/r;->C(Ljava/util/List;)Lf96/h;

    move-result-object v0

    if-eqz v0, :cond_13

    invoke-virtual {v5, v0}, Lp53/d;->add(Ljava/lang/Object;)Z

    .line 169
    :cond_13
    iget-boolean v0, v8, Lf97/r;->Q:Z

    const/4 v7, 0x0

    if-eqz v0, :cond_14

    .line 170
    iput-boolean v7, v8, Lf97/r;->Q:Z

    .line 171
    new-instance v0, Lf96/m;

    sget-object v1, Lg04/m;->CH:Lg04/m;

    invoke-direct {v0, v1}, Lf96/m;-><init>(Lg04/z;)V

    invoke-virtual {v5, v0}, Lp53/d;->add(Ljava/lang/Object;)Z

    .line 172
    :cond_14
    iget-boolean v0, v8, Lf97/r;->R:Z

    if-eqz v0, :cond_15

    .line 173
    iput-boolean v7, v8, Lf97/r;->R:Z

    .line 174
    new-instance v0, Lf96/m;

    sget-object v1, Lg04/v;->CH:Lg04/v;

    invoke-direct {v0, v1}, Lf96/m;-><init>(Lg04/z;)V

    invoke-virtual {v5, v0}, Lp53/d;->add(Ljava/lang/Object;)Z

    .line 175
    :cond_15
    invoke-static {v5}, Lp52/v;->J(Ljava/util/List;)Lp53/d;

    move-result-object v12

    goto/16 :goto_14

    .line 176
    :cond_16
    instance-of v2, v9, Lc89/bc_;

    const/16 v19, 0x0

    const/16 v20, 0x0

    if-eqz v2, :cond_2b

    move-object v4, v9

    .line 177
    check-cast v4, Lc89/bc_;

    .line 178
    iget v0, v4, Lc89/bc_;->B:I

    .line 179
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v3, v0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lf97/q;

    const/4 v2, 0x0

    if-eqz v5, :cond_2a

    iget-object v6, v5, Lf97/q;->F:Ljava/lang/StringBuilder;

    iget-object v11, v5, Lf97/q;->B:Ljava/lang/String;

    .line 180
    iget-object v3, v4, Lc89/bc_;->C:Lc89/b9;

    if-eqz v3, :cond_28

    .line 181
    instance-of v0, v3, Lc89/dm;

    if-eqz v0, :cond_17

    .line 182
    new-instance v0, Lf97/d;

    check-cast v3, Lc89/dm;

    .line 183
    iget-object v1, v3, Lc89/dm;->B:Ljava/lang/String;

    .line 184
    invoke-direct {v0, v11, v1}, Lf97/d;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 185
    invoke-static {v0}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v12

    goto/16 :goto_4

    .line 186
    :cond_17
    instance-of v0, v3, Lc89/dr;

    if-eqz v0, :cond_18

    .line 187
    new-instance v0, Lf97/d;

    check-cast v3, Lc89/dr;

    .line 188
    iget-object v1, v3, Lc89/dr;->B:Ljava/lang/String;

    .line 189
    invoke-direct {v0, v11, v1}, Lf97/d;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 190
    invoke-static {v0}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v12

    goto/16 :goto_4

    .line 191
    :cond_18
    instance-of v0, v3, Lc89/fp;

    if-eqz v0, :cond_19

    .line 192
    new-instance v0, Lf97/d;

    check-cast v3, Lc89/fp;

    .line 193
    iget-object v1, v3, Lc89/fp;->B:Ljava/lang/String;

    .line 194
    invoke-direct {v0, v11, v1}, Lf97/d;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 195
    invoke-static {v0}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v12

    goto/16 :goto_4

    .line 196
    :cond_19
    instance-of v0, v3, Lc89/fk;

    if-eqz v0, :cond_1a

    .line 197
    new-instance v0, Lf97/d;

    check-cast v3, Lc89/fk;

    .line 198
    iget-object v1, v3, Lc89/fk;->B:Ljava/lang/String;

    .line 199
    invoke-direct {v0, v11, v1}, Lf97/d;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 200
    invoke-static {v0}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v12

    goto/16 :goto_4

    .line 201
    :cond_1a
    instance-of v0, v3, Lc89/bv;

    const/16 v21, 0x0

    if-eqz v0, :cond_1d

    .line 202
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->length()I

    move-result v0

    const/4 v7, 0x1

    if-eqz v0, :cond_1b

    const/4 v7, 0x0

    .line 203
    :cond_1b
    check-cast v3, Lc89/bv;

    .line 204
    iget-object v0, v3, Lc89/bv;->B:Ljava/lang/String;

    .line 205
    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 206
    iget-object v4, v5, Lf97/q;->D:Lc89/b6;

    .line 207
    instance-of v0, v4, Lc89/f2;

    if-eqz v0, :cond_28

    .line 208
    iget-object v0, v3, Lc89/bv;->B:Ljava/lang/String;

    .line 209
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    if-eqz v0, :cond_28

    .line 210
    iget-object v3, v3, Lc89/bv;->B:Ljava/lang/String;

    if-eqz v7, :cond_1c

    .line 211
    new-instance v0, Lf97/h;

    check-cast v4, Lc89/f2;

    new-instance v13, Lc91/cm;

    invoke-direct {v13, v3}, Lc91/cm;-><init>(Ljava/lang/String;)V

    move-object v12, v4

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v22, -0x11

    invoke-static/range {v12 .. v22}, Lc89/f2;->B(Lc89/f2;Lc91/cm;Ljava/lang/String;Lc91/c1;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Boolean;I)Lc89/f2;

    move-result-object v1

    .line 212
    invoke-direct {v0, v1, v11}, Lf97/h;-><init>(Lc89/b6;Ljava/lang/String;)V

    .line 213
    invoke-static {v0}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v12

    goto/16 :goto_4

    .line 214
    :cond_1c
    new-instance v0, Lf97/d;

    .line 215
    invoke-direct {v0, v11, v3}, Lf97/d;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 216
    invoke-static {v0}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v12

    goto/16 :goto_4

    .line 217
    :cond_1d
    instance-of v0, v3, Lc89/m;

    if-eqz v0, :cond_1e

    .line 218
    new-instance v0, Lf97/g;

    check-cast v3, Lc89/m;

    .line 219
    iget-object v1, v3, Lc89/m;->B:Lc85/b;

    .line 220
    invoke-direct {v0, v11, v1}, Lf97/g;-><init>(Ljava/lang/String;Lc85/b;)V

    .line 221
    invoke-static {v0}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v12

    goto :goto_4

    .line 222
    :cond_1e
    instance-of v0, v3, Lc89/k;

    if-eqz v0, :cond_1f

    .line 223
    new-instance v0, Lf97/f;

    check-cast v3, Lc89/k;

    .line 224
    iget-object v1, v3, Lc89/k;->B:Ljava/lang/String;

    .line 225
    invoke-direct {v0, v11, v1}, Lf97/f;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 226
    invoke-static {v0}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v12

    goto :goto_4

    .line 227
    :cond_1f
    instance-of v0, v3, Lc89/dv;

    if-eqz v0, :cond_20

    .line 228
    new-instance v0, Lf97/c;

    check-cast v3, Lc89/dv;

    .line 229
    iget-object v1, v3, Lc89/dv;->B:Lc89/ds;

    .line 230
    invoke-direct {v0, v11, v1}, Lf97/c;-><init>(Ljava/lang/String;Lc89/ds;)V

    .line 231
    invoke-static {v0}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v12

    goto :goto_4

    .line 232
    :cond_20
    instance-of v0, v3, Lc89/f4;

    if-eqz v0, :cond_28

    .line 233
    iget-object v4, v5, Lf97/q;->D:Lc89/b6;

    .line 234
    instance-of v0, v4, Lc89/f2;

    if-eqz v0, :cond_28

    .line 235
    check-cast v4, Lc89/f2;

    .line 236
    check-cast v3, Lc89/f4;

    .line 237
    iget-object v14, v3, Lc89/f4;->B:Ljava/lang/String;

    if-nez v14, :cond_21

    .line 238
    iget-object v14, v4, Lc89/f2;->H:Ljava/lang/String;

    .line 239
    :cond_21
    iget-object v15, v3, Lc89/f4;->C:Lc91/c1;

    if-nez v15, :cond_22

    .line 240
    iget-object v15, v4, Lc89/f2;->J:Lc91/c1;

    .line 241
    :cond_22
    iget-object v6, v3, Lc89/f4;->D:Ljava/lang/String;

    if-nez v6, :cond_23

    .line 242
    iget-object v6, v4, Lc89/f2;->K:Ljava/lang/String;

    .line 243
    :cond_23
    iget-object v7, v3, Lc89/f4;->F:Ljava/lang/String;

    if-nez v7, :cond_24

    .line 244
    iget-object v7, v4, Lc89/f2;->L:Ljava/lang/String;

    .line 245
    :cond_24
    iget-object v12, v3, Lc89/f4;->G:Ljava/lang/String;

    if-nez v12, :cond_25

    .line 246
    iget-object v12, v4, Lc89/f2;->P:Ljava/lang/String;

    .line 247
    :cond_25
    iget-object v13, v3, Lc89/f4;->H:Ljava/lang/String;

    if-nez v13, :cond_26

    .line 248
    iget-object v13, v4, Lc89/f2;->Q:Ljava/lang/String;

    .line 249
    :cond_26
    iget-object v0, v3, Lc89/f4;->J:Ljava/util/List;

    if-nez v0, :cond_27

    .line 250
    iget-object v0, v4, Lc89/f2;->R:Ljava/util/List;

    :cond_27
    move-object/from16 v16, v6

    move-object/from16 v17, v7

    move-object/from16 v18, v12

    move-object v12, v4

    move-object/from16 v19, v13

    move-object/from16 v20, v0

    const/4 v13, 0x0

    const/16 v22, -0x39e1

    .line 251
    invoke-static/range {v12 .. v22}, Lc89/f2;->B(Lc89/f2;Lc91/cm;Ljava/lang/String;Lc91/c1;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Boolean;I)Lc89/f2;

    move-result-object v0

    .line 252
    iput-object v0, v5, Lf97/q;->D:Lc89/b6;

    .line 253
    new-instance v1, Lf97/m;

    .line 254
    invoke-direct {v1, v0, v11}, Lf97/m;-><init>(Lc89/b6;Ljava/lang/String;)V

    .line 255
    invoke-static {v1}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v12

    .line 256
    :cond_28
    :goto_4
    invoke-interface {v12}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_29

    const/4 v12, 0x0

    :cond_29
    if-eqz v12, :cond_2a

    invoke-virtual {v8, v12}, Lf97/r;->C(Ljava/util/List;)Lf96/h;

    move-result-object v2

    :cond_2a
    invoke-static {v2}, Lp52/v;->V(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v12

    goto/16 :goto_14

    .line 257
    :cond_2b
    instance-of v2, v9, Lc89/bl;

    const/4 v4, 0x0

    if-eqz v2, :cond_45

    move-object v5, v9

    .line 258
    check-cast v5, Lc89/bl;

    .line 259
    iget v2, v5, Lc89/bl;->B:I

    .line 260
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v3, v2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Lf97/q;

    if-eqz v11, :cond_65

    .line 261
    iget-object v14, v11, Lf97/q;->B:Ljava/lang/String;

    iget-object v6, v11, Lf97/q;->F:Ljava/lang/StringBuilder;

    .line 262
    new-instance v13, Ljava/util/ArrayList;

    invoke-direct {v13}, Ljava/util/ArrayList;-><init>()V

    .line 263
    iget-object v12, v11, Lf97/q;->D:Lc89/b6;

    if-eqz v12, :cond_44

    .line 264
    instance-of v7, v12, Lc89/dk;

    const/4 v2, 0x0

    const/4 v3, 0x0

    if-eqz v7, :cond_2c

    .line 265
    iget-object v0, v5, Lc89/bl;->F:Ljava/lang/Boolean;

    .line 266
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3c

    .line 267
    check-cast v12, Lc89/dk;

    move-object v0, v12

    const/4 v1, 0x0

    const/16 v5, 0x3f

    invoke-static/range {v0 .. v5}, Lc89/dk;->B(Lc89/dk;Lp80/n;Lp80/n;Ljava/lang/String;Ljava/util/List;I)Lc89/dk;

    move-result-object v0

    .line 268
    iput-object v0, v11, Lf97/q;->D:Lc89/b6;

    .line 269
    new-instance v1, Lf97/m;

    .line 270
    invoke-direct {v1, v0, v14}, Lf97/m;-><init>(Lc89/b6;Ljava/lang/String;)V

    .line 271
    invoke-virtual {v13, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_c

    .line 272
    :cond_2c
    instance-of v4, v12, Lc89/f2;

    if-eqz v4, :cond_36

    .line 273
    iget-object v3, v8, Lf97/r;->S:Ljava/lang/String;

    .line 274
    iget-object v2, v8, Lf97/r;->J:Ld98/dk0;

    const/4 v4, 0x0

    if-eqz v3, :cond_2d

    .line 275
    new-instance v4, Lk32/d5;

    invoke-direct {v4, v3}, Lk32/d5;-><init>(Ljava/lang/String;)V

    .line 276
    :cond_2d
    invoke-virtual {v2, v12, v4}, Ld98/dk0;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    if-eqz v3, :cond_2f

    move-object v4, v12

    .line 277
    check-cast v4, Lc89/f2;

    invoke-static {v4}, Le68/q;->G(Lc89/f2;)Le68/p;

    move-result-object v2

    move-object/from16 v5, v28

    .line 278
    invoke-virtual {v2, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_2e

    .line 279
    iget-object v2, v8, Lf97/r;->F:Ld98/b43;

    .line 280
    iget-object v5, v4, Lc89/f2;->D:Ljava/lang/String;

    .line 281
    invoke-virtual {v2, v5}, Ld98/b43;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    const/4 v5, 0x1

    if-nez v2, :cond_30

    .line 282
    iget-object v2, v4, Lc89/f2;->B3:Ljava/lang/Boolean;

    .line 283
    sget-object v7, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v2, v7}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2f

    .line 284
    iget-object v2, v4, Lc89/f2;->D:Ljava/lang/String;

    .line 285
    invoke-virtual {v0, v2}, Ld98/b43;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_2f

    goto :goto_5

    :cond_2e
    move-object/from16 v4, v27

    .line 286
    invoke-virtual {v2, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_2f

    .line 287
    instance-of v2, v2, Le68/n;

    if-nez v2, :cond_2f

    .line 288
    invoke-static {}, Lo80/k;->X()V

    return-object v24

    :cond_2f
    const/4 v5, 0x0

    :cond_30
    :goto_5
    if-eqz v5, :cond_32

    .line 289
    iget-object v4, v8, Lf97/r;->G:Ld48/ct;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    const/4 v7, 0x0

    if-eqz v3, :cond_31

    .line 290
    new-instance v7, Lk32/d5;

    invoke-direct {v7, v3}, Lk32/d5;-><init>(Ljava/lang/String;)V

    .line 291
    :cond_31
    invoke-virtual {v4, v12, v2, v7}, Ld48/ct;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 292
    :cond_32
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->length()I

    move-result v2

    const/16 v22, 0x0

    if-nez v2, :cond_33

    :catchall_0
    :goto_6
    const/16 v16, 0x0

    goto :goto_8

    .line 293
    :cond_33
    :try_start_0
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    .line 294
    sget-object v2, Lc91/cn;->B:Lc91/cn;

    .line 295
    invoke-static {v2}, Lq10/b;->C(Lq09/d;)Lq09/d;

    move-result-object v2

    check-cast v2, Lq09/c;

    invoke-virtual {v15, v2, v3}, Lq14/c;->B(Lq09/c;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v16
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    goto :goto_7

    :catchall_1
    move-exception v2

    .line 296
    new-instance v16, Lp51/l;

    move-object/from16 v3, v16

    invoke-direct {v3, v2}, Lp51/l;-><init>(Ljava/lang/Throwable;)V

    .line 297
    :goto_7
    invoke-static/range {v16 .. v16}, Lp51/m;->B(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v2

    if-eqz v2, :cond_34

    .line 298
    :try_start_1
    invoke-static {v2}, Li3/b;->B4(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v3

    .line 299
    const-string v2, "tool_input_unreadable"

    filled-new-array {v2, v3}, [Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lp52/v;->T([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v16

    sget-object v17, Lg59/z;->CF:Lg59/z;

    const-string v18, "A tool call ended with input that was not valid JSON"

    const-string v2, "cause"

    .line 300
    invoke-static {v2, v3}, Ljava/util/Collections;->singletonMap(Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/Map;

    move-result-object v21

    invoke-virtual/range {v21 .. v21}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 v23, 0xb8

    .line 301
    invoke-static/range {v16 .. v23}, Lf04/dp;->C8(Ljava/util/List;Lg59/z;Ljava/lang/String;Ljava/lang/Throwable;ZLjava/util/Map;Ljava/lang/Throwable;I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_6

    .line 302
    :cond_34
    :goto_8
    check-cast v16, Lc91/cm;

    if-eqz v16, :cond_35

    move-object v15, v12

    .line 303
    check-cast v15, Lc89/f2;

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v21, 0x0

    const/16 v23, 0x0

    const/16 v25, -0x11

    invoke-static/range {v15 .. v25}, Lc89/f2;->B(Lc89/f2;Lc91/cm;Ljava/lang/String;Lc91/c1;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/Boolean;I)Lc89/f2;

    move-result-object v2

    .line 304
    iput-object v2, v11, Lf97/q;->D:Lc89/b6;

    .line 305
    new-instance v3, Lf97/h;

    .line 306
    invoke-direct {v3, v2, v14}, Lf97/h;-><init>(Lc89/b6;Ljava/lang/String;)V

    .line 307
    invoke-virtual {v13, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 308
    :cond_35
    check-cast v12, Lc89/f2;

    .line 309
    iget-object v3, v12, Lc89/f2;->F:Ljava/lang/String;

    if-eqz v5, :cond_3c

    if-eqz v3, :cond_3c

    .line 310
    iget-object v2, v12, Lc89/f2;->D:Ljava/lang/String;

    .line 311
    invoke-virtual {v0, v2}, Ld98/b43;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_3c

    .line 312
    invoke-virtual {v1, v3, v11}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto/16 :goto_d

    .line 313
    :cond_36
    instance-of v0, v12, Lc89/f0;

    if-eqz v0, :cond_3b

    .line 314
    iget-object v3, v8, Lf97/r;->K:Ld98/dk0;

    iget-object v0, v8, Lf97/r;->S:Ljava/lang/String;

    if-eqz v0, :cond_37

    .line 315
    new-instance v2, Lk32/d5;

    invoke-direct {v2, v0}, Lk32/d5;-><init>(Ljava/lang/String;)V

    .line 316
    :cond_37
    invoke-virtual {v3, v12, v2}, Ld98/dk0;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 317
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->length()I

    move-result v0

    const/4 v7, 0x0

    if-nez v0, :cond_38

    :catchall_2
    :goto_9
    const/4 v3, 0x0

    goto :goto_b

    .line 318
    :cond_38
    :try_start_2
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    .line 319
    new-instance v3, Lq13/g;

    sget-object v0, Lc91/c4;->D6:Lc91/c3;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 320
    const-class v0, Lc91/c4;

    invoke-static {v0}, Lg51/p;->C(Ljava/lang/Class;)Lq09/d;

    move-result-object v0

    .line 321
    invoke-direct {v3, v0, v7}, Lq13/g;-><init>(Lq09/d;B)V

    invoke-static {v3}, Lq10/b;->C(Lq09/d;)Lq09/d;

    move-result-object v0

    check-cast v0, Lq09/c;

    invoke-virtual {v15, v0, v4}, Lq14/c;->B(Lq09/c;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_3

    goto :goto_a

    :catchall_3
    move-exception v0

    .line 322
    new-instance v3, Lp51/l;

    invoke-direct {v3, v0}, Lp51/l;-><init>(Ljava/lang/Throwable;)V

    .line 323
    :goto_a
    invoke-static {v3}, Lp51/m;->B(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v16

    if-eqz v16, :cond_39

    .line 324
    :try_start_3
    sget-object v0, Lc92/k;->B:Lc92/h;

    sget-object v3, Lc92/j;->CJ:Lc92/j;

    const-string v4, "ToolResultContent"

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-static {v0}, Lp70/b8;->B(Ljava/lang/Class;)Lp70/h;

    move-result-object v0

    invoke-virtual {v0}, Lp70/h;->D()Ljava/lang/String;

    move-result-object v0

    invoke-static {v3, v4, v0}, Lc92/k;->B(Lc92/j;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    goto :goto_9

    .line 325
    :cond_39
    :goto_b
    check-cast v3, Ljava/util/List;

    if-eqz v3, :cond_3a

    move-object v0, v12

    .line 326
    check-cast v0, Lc89/f0;

    const v2, 0x1fffef

    invoke-static {v0, v3, v7, v2}, Lc89/f0;->B(Lc89/f0;Ljava/util/List;Lc91/c1;I)Lc89/f0;

    move-result-object v0

    .line 327
    iput-object v0, v11, Lf97/q;->D:Lc89/b6;

    .line 328
    new-instance v2, Lf97/h;

    .line 329
    invoke-direct {v2, v0, v14}, Lf97/h;-><init>(Lc89/b6;Ljava/lang/String;)V

    .line 330
    invoke-virtual {v13, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 331
    :cond_3a
    check-cast v12, Lc89/f0;

    .line 332
    iget-object v0, v12, Lc89/f0;->F:Ljava/lang/String;

    if-eqz v0, :cond_3c

    .line 333
    invoke-virtual {v1, v0}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lf97/q;

    if-eqz v0, :cond_3c

    new-instance v1, Lf97/l;

    .line 334
    iget-object v0, v0, Lf97/q;->B:Ljava/lang/String;

    .line 335
    invoke-direct {v1, v0}, Lf97/l;-><init>(Ljava/lang/String;)V

    .line 336
    invoke-virtual {v13, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_c

    .line 337
    :cond_3b
    instance-of v0, v12, Lc89/dp;

    if-eqz v0, :cond_3c

    .line 338
    check-cast v12, Lc89/dp;

    .line 339
    iget-object v1, v5, Lc89/bl;->C:Lp80/n;

    .line 340
    iget-object v4, v5, Lc89/bl;->G:Ljava/lang/Boolean;

    move-object v0, v12

    const/16 v5, 0x1d

    .line 341
    invoke-static/range {v0 .. v5}, Lc89/dp;->B38(Lc89/dp;Lp80/n;Ljava/lang/String;Lp83/j;Ljava/lang/Boolean;I)Lc89/dp;

    move-result-object v0

    .line 342
    iput-object v0, v11, Lf97/q;->D:Lc89/b6;

    .line 343
    new-instance v1, Lf97/m;

    .line 344
    invoke-direct {v1, v0, v14}, Lf97/m;-><init>(Lc89/b6;Ljava/lang/String;)V

    .line 345
    invoke-virtual {v13, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 346
    :cond_3c
    :goto_c
    new-instance v0, Lf97/l;

    .line 347
    invoke-direct {v0, v14}, Lf97/l;-><init>(Ljava/lang/String;)V

    .line 348
    invoke-virtual {v13, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :goto_d
    const/4 v7, 0x0

    .line 349
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 350
    invoke-static {}, Lp52/v;->P()Lp53/d;

    move-result-object v4

    .line 351
    invoke-virtual {v8, v13}, Lf97/r;->C(Ljava/util/List;)Lf96/h;

    move-result-object v0

    if-eqz v0, :cond_3d

    invoke-virtual {v4, v0}, Lp53/d;->add(Ljava/lang/Object;)Z

    .line 352
    :cond_3d
    iget-object v3, v11, Lf97/q;->D:Lc89/b6;

    .line 353
    instance-of v0, v3, Lc89/f2;

    if-eqz v0, :cond_3e

    check-cast v3, Lc89/f2;

    goto :goto_e

    :cond_3e
    const/4 v3, 0x0

    :goto_e
    if-eqz v3, :cond_41

    invoke-static {v3}, Le68/q;->G(Lc89/f2;)Le68/p;

    move-result-object v0

    .line 354
    instance-of v1, v0, Le68/n;

    if-nez v1, :cond_40

    move-object/from16 v1, v28

    .line 355
    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3f

    move-object/from16 v1, v27

    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3f

    .line 356
    invoke-static {}, Lo80/k;->X()V

    return-object v19

    :cond_3f
    const/4 v3, 0x0

    :cond_40
    if-eqz v3, :cond_41

    const/4 v0, 0x1

    .line 357
    iput-boolean v0, v8, Lf97/r;->R:Z

    .line 358
    new-instance v0, Lf96/m;

    new-instance v1, Lg04/w;

    invoke-direct {v1, v3}, Lg04/w;-><init>(Lc89/f2;)V

    invoke-direct {v0, v1}, Lf96/m;-><init>(Lg04/z;)V

    invoke-virtual {v4, v0}, Lp53/d;->add(Ljava/lang/Object;)Z

    .line 359
    :cond_41
    iget-object v0, v8, Lf97/r;->L:Ld98/dk2;

    .line 360
    iget-object v1, v11, Lf97/q;->D:Lc89/b6;

    .line 361
    invoke-virtual {v0, v1}, Ld98/dk2;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lk32/dx;

    const/4 v1, 0x0

    if-eqz v0, :cond_42

    .line 362
    iget-object v1, v0, Lk32/dx;->B:Ljava/lang/String;

    :cond_42
    if-eqz v1, :cond_43

    .line 363
    new-instance v0, Lk32/dx;

    invoke-direct {v0, v1}, Lk32/dx;-><init>(Ljava/lang/String;)V

    .line 364
    iget-object v0, v0, Lk32/dx;->B:Ljava/lang/String;

    .line 365
    new-instance v1, Lf96/m;

    new-instance v2, Lg04/t;

    .line 366
    iget-object v3, v11, Lf97/q;->B:Ljava/lang/String;

    .line 367
    invoke-direct {v2, v0, v3, v7}, Lg04/t;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 368
    invoke-direct {v1, v2}, Lf96/m;-><init>(Lg04/z;)V

    invoke-virtual {v4, v1}, Lp53/d;->add(Ljava/lang/Object;)Z

    .line 369
    :cond_43
    invoke-static {v4}, Lp52/v;->J(Ljava/util/List;)Lp53/d;

    move-result-object v12

    goto/16 :goto_14

    .line 370
    :cond_44
    invoke-static {}, Lo80/k;->X()V

    return-object v24

    .line 371
    :cond_45
    instance-of v0, v9, Lc89/bg;

    const/4 v11, 0x0

    if-eqz v0, :cond_55

    move-object v0, v9

    .line 372
    check-cast v0, Lc89/bg;

    .line 373
    iget-object v4, v0, Lc89/bg;->B:Ljava/lang/Integer;

    if-eqz v4, :cond_65

    .line 374
    new-instance v5, Ljava/util/LinkedHashMap;

    invoke-direct {v5}, Ljava/util/LinkedHashMap;-><init>()V

    .line 375
    invoke-virtual {v3}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v17

    :cond_46
    :goto_f
    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_47

    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v16

    check-cast v16, Ljava/util/Map$Entry;

    .line 376
    invoke-interface/range {v16 .. v16}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    move-result v0

    .line 377
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v2

    if-lt v0, v2, :cond_46

    .line 378
    invoke-interface/range {v16 .. v16}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v0

    invoke-interface/range {v16 .. v16}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v5, v0, v2}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_f

    .line 379
    :cond_47
    invoke-virtual {v5}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    move-result-object v17

    .line 380
    invoke-virtual {v3}, Ljava/util/LinkedHashMap;->keySet()Ljava/util/Set;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    check-cast v0, Ljava/lang/Iterable;

    .line 381
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    .line 382
    :cond_48
    :goto_10
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_49

    .line 383
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    .line 384
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v2

    if-lt v0, v2, :cond_48

    .line 385
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->remove()V

    goto :goto_10

    .line 386
    :cond_49
    invoke-virtual {v1}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    move-result-object v0

    check-cast v17, Ljava/lang/Iterable;

    invoke-static/range {v17 .. v17}, Lp52/b2;->DZ(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v1

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v0, v1}, Ljava/util/Collection;->removeAll(Ljava/util/Collection;)Z

    .line 387
    invoke-virtual {v7}, Ljava/util/LinkedHashMap;->keySet()Ljava/util/Set;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    check-cast v0, Ljava/lang/Iterable;

    .line 388
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    .line 389
    :cond_4a
    :goto_11
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_4b

    .line 390
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    .line 391
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v1

    if-lt v0, v1, :cond_4a

    .line 392
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->remove()V

    goto :goto_11

    .line 393
    :cond_4b
    invoke-static {}, Lp52/v;->P()Lp53/d;

    move-result-object v6

    .line 394
    invoke-interface/range {v17 .. v17}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    .line 395
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    const/4 v4, 0x0

    if-eqz v0, :cond_4e

    .line 396
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    .line 397
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_4e

    move-object v0, v4

    .line 398
    check-cast v0, Lf97/q;

    .line 399
    iget v5, v0, Lf97/q;->C:I

    .line 400
    :cond_4c
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    .line 401
    check-cast v1, Lf97/q;

    .line 402
    iget v1, v1, Lf97/q;->C:I

    if-le v5, v1, :cond_4d

    move-object v4, v0

    move v5, v1

    .line 403
    :cond_4d
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-nez v0, :cond_4c

    .line 404
    :cond_4e
    check-cast v4, Lf97/q;

    if-eqz v4, :cond_4f

    new-instance v0, Lf97/j;

    .line 405
    iget-object v1, v4, Lf97/q;->B:Ljava/lang/String;

    .line 406
    invoke-direct {v0, v1}, Lf97/j;-><init>(Ljava/lang/String;)V

    .line 407
    invoke-virtual {v6, v0}, Lp53/d;->add(Ljava/lang/Object;)Z

    .line 408
    :cond_4f
    invoke-virtual {v3}, Ljava/util/AbstractMap;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_51

    .line 409
    invoke-static {v7}, Lp52/bk;->BP(Ljava/util/Map;)Ljava/util/List;

    move-result-object v0

    invoke-virtual {v7}, Ljava/util/LinkedHashMap;->clear()V

    .line 410
    new-instance v4, Ljava/util/ArrayList;

    const/16 v1, 0xa

    invoke-static {v0, v1}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {v4, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 411
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :goto_12
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_50

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    .line 412
    check-cast v0, Lp51/k;

    .line 413
    iget-object v1, v0, Lp51/k;->CF:Ljava/lang/Object;

    .line 414
    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v17

    .line 415
    iget-object v5, v0, Lp51/k;->CG:Ljava/lang/Object;

    .line 416
    check-cast v5, Lc89/b6;

    .line 417
    new-instance v0, Lf97/q;

    invoke-virtual {v3}, Ljava/util/AbstractMap;->size()I

    move-result v1

    invoke-virtual {v8, v1}, Lf97/r;->B(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v3}, Ljava/util/AbstractMap;->size()I

    move-result v2

    invoke-direct {v0, v1, v2, v5}, Lf97/q;-><init>(Ljava/lang/String;ILc89/b6;)V

    .line 418
    invoke-static/range {v17 .. v17}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-interface {v3, v7, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 419
    new-instance v0, Lf97/k;

    .line 420
    invoke-direct {v0, v1, v2, v5}, Lf97/k;-><init>(Ljava/lang/String;ILc89/b6;)V

    .line 421
    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_12

    .line 422
    :cond_50
    invoke-virtual {v6, v4}, Lp53/d;->addAll(Ljava/util/Collection;)Z

    .line 423
    :cond_51
    invoke-static {v6}, Lp52/v;->J(Ljava/util/List;)Lp53/d;

    move-result-object v0

    .line 424
    invoke-virtual {v0}, Lp53/d;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_52

    const/4 v0, 0x0

    :cond_52
    if-eqz v0, :cond_53

    invoke-virtual {v8, v0}, Lf97/r;->C(Ljava/util/List;)Lf96/h;

    move-result-object v0

    if-eqz v0, :cond_53

    invoke-static {v0}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v11

    :cond_53
    if-eqz v11, :cond_65

    :cond_54
    move-object v12, v11

    goto/16 :goto_14

    .line 425
    :cond_55
    instance-of v0, v9, Lc89/c8;

    if-eqz v0, :cond_57

    move-object v0, v9

    .line 426
    check-cast v0, Lc89/c8;

    .line 427
    iget-object v0, v0, Lc89/c8;->B:Lc89/c6;

    if-eqz v0, :cond_56

    .line 428
    iget-object v0, v0, Lc89/c6;->B:Lc84/g3;

    if-eqz v0, :cond_56

    .line 429
    new-instance v1, Lf96/d;

    invoke-direct {v1, v0}, Lf96/d;-><init>(Lc84/g3;)V

    invoke-static {v1}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v11

    :cond_56
    if-nez v11, :cond_54

    goto/16 :goto_14

    .line 430
    :cond_57
    instance-of v0, v9, Lc89/cm;

    if-eqz v0, :cond_58

    .line 431
    iput-object v5, v6, Le92/hm;->CG:Ljava/lang/Object;

    .line 432
    iget-boolean v0, v8, Lf97/r;->T:Z

    if-eqz v0, :cond_65

    sget-object v0, Lf96/b;->CH:Lf96/b;

    invoke-static {v0}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v12

    goto/16 :goto_14

    .line 433
    :cond_58
    instance-of v0, v9, Lc89/ch;

    if-eqz v0, :cond_5a

    .line 434
    new-instance v4, Lf96/m;

    new-instance v0, Lg04/r;

    move-object v5, v9

    check-cast v5, Lc89/ch;

    .line 435
    iget-object v1, v5, Lc89/ch;->B:Lc92/b9;

    .line 436
    invoke-direct {v0, v1}, Lg04/r;-><init>(Lc92/b9;)V

    invoke-direct {v4, v0}, Lf96/m;-><init>(Lg04/z;)V

    .line 437
    invoke-interface {v1}, Lc92/b9;->TT()Lc92/bz;

    move-result-object v0

    const/4 v3, 0x0

    if-eqz v0, :cond_59

    .line 438
    iget-object v0, v0, Lc92/bz;->B:Lc92/bv;

    if-eqz v0, :cond_59

    .line 439
    new-instance v3, Lf96/k;

    .line 440
    iget-object v1, v5, Lc89/ch;->B:Lc92/b9;

    .line 441
    invoke-static {v1}, Lc92/bb;->D(Lc92/b9;)Z

    move-result v1

    invoke-direct {v3, v0, v1}, Lf96/k;-><init>(Lc92/bv;Z)V

    :cond_59
    new-array v0, v14, [Lf96/p;

    aput-object v4, v0, v24

    aput-object v3, v0, v13

    .line 442
    invoke-static {v0}, Lp52/t;->C0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v12

    goto/16 :goto_14

    .line 443
    :cond_5a
    instance-of v0, v9, Lc89/bz;

    if-eqz v0, :cond_5b

    .line 444
    iput-boolean v13, v8, Lf97/r;->Q:Z

    .line 445
    new-instance v8, Lf96/m;

    new-instance v11, Lg04/n;

    new-instance v0, Lf88/dh;

    move-object v2, v9

    check-cast v2, Lc89/bz;

    .line 446
    iget-object v1, v2, Lc89/bz;->C:Ljava/lang/String;

    .line 447
    iget-object v2, v2, Lc89/bz;->B:Ljava/lang/String;

    .line 448
    new-instance v3, Lf88/df;

    .line 449
    invoke-direct {v3, v5}, Lf88/df;-><init>(Ljava/lang/String;)V

    move-object v7, v1

    const/4 v6, 0x0

    .line 450
    invoke-direct/range {v0 .. v7}, Lf88/dh;-><init>(Ljava/lang/String;Ljava/lang/String;Lf88/dg;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 451
    invoke-direct {v11, v0}, Lg04/n;-><init>(Lf88/dh;)V

    invoke-direct {v8, v11}, Lf96/m;-><init>(Lg04/z;)V

    invoke-static {v8}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v12

    goto/16 :goto_14

    .line 452
    :cond_5b
    instance-of v0, v9, Lc89/s;

    if-eqz v0, :cond_5c

    .line 453
    new-instance v3, Lf96/m;

    new-instance v4, Lg04/j;

    new-instance v0, Lc89/q;

    move-object v1, v9

    check-cast v1, Lc89/s;

    .line 454
    iget-object v2, v1, Lc89/s;->B:Lc89/p;

    .line 455
    iget-object v1, v1, Lc89/s;->C:Ljava/lang/String;

    .line 456
    invoke-direct {v0, v2, v1}, Lc89/q;-><init>(Lc89/p;Ljava/lang/String;)V

    invoke-direct {v4, v0}, Lg04/j;-><init>(Lc89/q;)V

    invoke-direct {v3, v4}, Lf96/m;-><init>(Lg04/z;)V

    .line 457
    invoke-static {v3}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v12

    goto :goto_14

    .line 458
    :cond_5c
    instance-of v0, v9, Lc89/cp;

    if-eqz v0, :cond_5d

    .line 459
    new-instance v0, Lf96/m;

    new-instance v1, Lg04/q;

    move-object v2, v9

    check-cast v2, Lc89/cp;

    .line 460
    invoke-direct {v1, v2, v5}, Lg04/q;-><init>(Lc89/cp;Ljava/lang/String;)V

    .line 461
    invoke-direct {v0, v1}, Lf96/m;-><init>(Lg04/z;)V

    invoke-static {v0}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v12

    goto :goto_14

    .line 462
    :cond_5d
    instance-of v0, v9, Lc89/bn;

    if-eqz v0, :cond_5e

    .line 463
    sget-object v0, Lf96/g;->CH:Lf96/g;

    invoke-static {v0}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v12

    goto :goto_14

    .line 464
    :cond_5e
    instance-of v0, v9, Lc89/c3;

    if-eqz v0, :cond_64

    move-object v5, v9

    .line 465
    check-cast v5, Lc89/c3;

    .line 466
    iget-object v1, v5, Lc89/c3;->B:Ljava/lang/String;

    const/4 v0, 0x0

    if-eqz v1, :cond_63

    .line 467
    new-instance v0, Lf96/f;

    .line 468
    iget-object v2, v5, Lc89/c3;->C:Ljava/util/List;

    .line 469
    iget-boolean v3, v5, Lc89/c3;->D:Z

    .line 470
    iget-object v6, v5, Lc89/c3;->F:Ljava/lang/String;

    if-eqz v6, :cond_61

    .line 471
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v4

    if-eqz v4, :cond_61

    .line 472
    sget-object v4, Lc84/fk;->CL:Lp61/c;

    .line 473
    invoke-virtual {v4}, Lp52/h;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :cond_5f
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    const/4 v4, 0x0

    if-eqz v7, :cond_60

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    move-object v7, v4

    check-cast v7, Lc84/fk;

    invoke-virtual {v7}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v7

    invoke-static {v7, v6}, Lp79/b5;->BX(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v7

    if-eqz v7, :cond_5f

    :cond_60
    check-cast v4, Lc84/fk;

    if-nez v4, :cond_62

    sget-object v4, Lc84/fk;->CJ:Lc84/fk;

    goto :goto_13

    :cond_61
    sget-object v4, Lc84/fk;->CF:Lc84/fk;

    .line 474
    :cond_62
    :goto_13
    iget-object v5, v5, Lc89/c3;->G:Lc84/fj;

    .line 475
    invoke-direct/range {v0 .. v5}, Lf96/f;-><init>(Ljava/lang/String;Ljava/util/List;ZLc84/fk;Lc84/fj;)V

    .line 476
    :cond_63
    invoke-static {v0}, Lp52/v;->V(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v12

    goto :goto_14

    .line 477
    :cond_64
    instance-of v0, v9, Lc89/w;

    if-nez v0, :cond_65

    instance-of v0, v9, Lc89/cq;

    if-nez v0, :cond_65

    instance-of v0, v9, Lc89/c1;

    if-nez v0, :cond_65

    instance-of v0, v9, Lc89/d8;

    .line 478
    :cond_65
    :goto_14
    iget-object v4, v10, Lcom/anthropic/claude/conversation/sse/d;->CG:Lf60/hf;

    iget-object v6, v10, Lcom/anthropic/claude/conversation/sse/d;->CM:Lf60/hb;

    .line 479
    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    .line 480
    invoke-interface {v12}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :cond_66
    :goto_15
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_69

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v0, v3

    check-cast v0, Lf96/p;

    .line 481
    instance-of v1, v0, Lf96/n;

    if-eqz v1, :cond_68

    check-cast v0, Lf96/n;

    .line 482
    iget-object v0, v0, Lf96/n;->B:Ljava/lang/String;

    .line 483
    invoke-static {v4, v6}, Lf94/bd;->S(Lf60/hf;Lf60/hb;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    if-eqz v1, :cond_67

    .line 484
    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    :cond_67
    if-nez v2, :cond_66

    .line 485
    :cond_68
    invoke-virtual {v5, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_15

    .line 486
    :cond_69
    iget-object v0, v10, Lcom/anthropic/claude/conversation/sse/d;->CK:Lf94/d;

    .line 487
    iget v0, v0, Lf94/d;->H:I

    const/4 v1, 0x2

    if-ne v0, v1, :cond_6e

    .line 488
    iget-object v0, v10, Lcom/anthropic/claude/conversation/sse/d;->CG:Lf60/hf;

    invoke-interface {v0}, Lf60/hf;->FJ()Ljava/lang/String;

    move-result-object v6

    .line 489
    sget-object v0, Lf94/bd;->B:Ljava/util/List;

    .line 490
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    move-result v8

    const/4 v4, 0x0

    const/4 v7, 0x0

    :cond_6a
    :goto_16
    if-ge v4, v8, :cond_6d

    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    add-int/lit8 v4, v4, 0x1

    check-cast v3, Lf96/p;

    if-eqz v3, :cond_6a

    .line 491
    instance-of v0, v3, Lf96/c;

    if-eqz v0, :cond_6c

    .line 492
    check-cast v3, Lf96/c;

    .line 493
    iget-object v0, v3, Lf96/c;->C:Ljava/lang/String;

    if-eqz v0, :cond_6b

    .line 494
    invoke-virtual {v0, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_6b

    .line 495
    new-instance v0, Lcom/anthropic/claude/conversation/sse/SavedMessageNotAnsweredException;

    invoke-direct {v0, v6}, Lcom/anthropic/claude/conversation/sse/SavedMessageNotAnsweredException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_6b
    const/4 v7, 0x1

    goto :goto_16

    .line 496
    :cond_6c
    instance-of v0, v3, Lf96/n;

    if-eqz v0, :cond_6a

    .line 497
    check-cast v3, Lf96/n;

    .line 498
    iget-object v0, v3, Lf96/n;->B:Ljava/lang/String;

    .line 499
    invoke-static {v0, v6}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_6a

    .line 500
    new-instance v0, Lcom/anthropic/claude/conversation/sse/SavedMessageNotAnsweredException;

    invoke-direct {v0, v6}, Lcom/anthropic/claude/conversation/sse/SavedMessageNotAnsweredException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_6d
    if-eqz v7, :cond_6e

    .line 501
    iget-object v0, v10, Lcom/anthropic/claude/conversation/sse/d;->CK:Lf94/d;

    const/4 v1, 0x3

    .line 502
    iput v1, v0, Lf94/d;->H:I

    .line 503
    :cond_6e
    invoke-virtual {v5}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_70

    .line 504
    iget-object v0, v10, Lcom/anthropic/claude/conversation/sse/d;->CF:Lf94/bc_;

    .line 505
    iget-object v1, v0, Lf94/bc_;->KN:Lg04/b2;

    .line 506
    iget-object v2, v10, Lcom/anthropic/claude/conversation/sse/d;->CH:Lp70/b2;

    new-instance v3, Lf94/v;

    invoke-direct {v3, v5, v9, v2, v0}, Lf94/v;-><init>(Ljava/util/ArrayList;Lc89/df;Lp70/b2;Lf94/bc_;)V

    move-object/from16 v0, p2

    const/4 v2, 0x1

    iput-boolean v2, v0, Lf72/x;->CH:Z

    invoke-virtual {v1, v3, v0}, Lg04/b2;->J(Lp69/g;Lp58/f;)Ljava/lang/Object;

    move-result-object v3

    move-object/from16 v0, v26

    if-ne v3, v0, :cond_6f

    return-object v26

    .line 507
    :cond_6f
    check-cast v3, Ljava/lang/Boolean;

    if-eqz v3, :cond_70

    .line 508
    iget-object v0, v10, Lcom/anthropic/claude/conversation/sse/d;->CL:Lcom/anthropic/claude/conversation/sse/g;

    if-eqz v0, :cond_70

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    .line 509
    iput-boolean v1, v0, Lcom/anthropic/claude/conversation/sse/g;->F:Z

    .line 510
    :cond_70
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method

.method public final emit(Ljava/lang/Object;Lp58/f;)Ljava/lang/Object;
    .locals 2

    check-cast p1, Lc89/df;

    new-instance v0, Lf72/x;

    const/16 v1, 0x13

    invoke-direct {v0, p0, p2, v1}, Lf72/x;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {p0, p1, v0}, Lcom/anthropic/claude/conversation/sse/d;->B(Lc89/df;Lf72/x;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method
