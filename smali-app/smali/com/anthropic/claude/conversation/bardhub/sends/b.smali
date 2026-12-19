.class public abstract Lcom/anthropic/claude/conversation/bardhub/sends/b;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final B:Ljava/util/Set;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    sget-object v0, Ld87/s;->JX:Ld87/s;

    sget-object v1, Ld87/s;->CK:Ld87/s;

    sget-object v2, Ld87/s;->CL:Ld87/s;

    filled-new-array {v0, v1, v2}, [Ld87/s;

    move-result-object v0

    invoke-static {v0}, Lp52/t;->D9([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v0

    sput-object v0, Lcom/anthropic/claude/conversation/bardhub/sends/b;->B:Ljava/util/Set;

    return-void
.end method

.method public static final B(Lf62/dm;Lg04/bf;JLjava/lang/Throwable;Ld27/d;)V
    .locals 7

    iget-object v0, p0, Lf62/dm;->L2:Ld87/b4;

    invoke-virtual {v0, p2, p3}, Ld87/b4;->Q(J)Ld87/t;

    move-result-object v2

    const/4 v5, 0x0

    if-eqz v2, :cond_0

    invoke-virtual {v2}, Ld87/t;->G()Ld87/q;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ld87/q;->N()Ld87/m;

    move-result-object v5

    :cond_0
    if-eqz v2, :cond_1

    invoke-virtual {v2}, Ld87/t;->B1()Z

    move-result v0

    const/4 v1, 0x1

    const/4 v4, 0x1

    if-eq v0, v1, :cond_2

    :cond_1
    const/4 v4, 0x0

    :cond_2
    if-eqz v4, :cond_3

    invoke-static {p0, p1, v2}, Lp6/f;->BW(Lf62/dm;Lg04/bf;Ld87/t;)Z

    move-result v0

    const/4 v6, 0x1

    if-nez v0, :cond_4

    :cond_3
    const/4 v6, 0x0

    :cond_4
    iget-object v0, p0, Lf62/dm;->L2:Ld87/b4;

    invoke-virtual {v0, p2, p3, p4}, Ld87/b4;->B(JLjava/lang/Throwable;)Ljava/util/List;

    move-result-object v0

    invoke-static {p0, p1, v0}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->CM(Lf62/dm;Lg04/bf;Ljava/util/List;)V

    new-instance v3, Lf60/dg;

    instance-of v0, p5, Ld27/c;

    const/4 v1, 0x0

    if-eqz v0, :cond_5

    sget-object v0, Lf70/v;->B:Lq14/w;

    invoke-static {p4}, Lf70/v;->B(Ljava/lang/Throwable;)Lcom/anthropic/claude/api/errors/b;

    move-result-object v1

    :cond_5
    invoke-direct {v3, p5, v1}, Lf60/dg;-><init>(Ld27/d;Lcom/anthropic/claude/api/errors/b;)V

    move-object p5, v3

    if-nez v6, :cond_6

    if-eqz v5, :cond_6

    move-object p4, v5

    invoke-static/range {p0 .. p5}, Lp6/f;->V(Lf62/dm;Lg04/bf;JLd87/m;Lf60/dj;)V

    :cond_6
    if-eqz v4, :cond_7

    invoke-virtual {v2}, Ld87/t;->M()Ld87/s;

    move-result-object v0

    sget-object v1, Ld87/s;->JZ:Ld87/s;

    if-ne v0, v1, :cond_7

    invoke-static {p0, p1, p2, p3, v3}, Lp6/f;->M(Lf62/dm;Lg04/bf;JLf60/dj;)V

    :cond_7
    const/4 p4, 0x0

    if-eqz v4, :cond_8

    invoke-virtual {v2}, Ld87/t;->M()Ld87/s;

    move-result-object v0

    sget-object v1, Ld87/s;->K5:Ld87/s;

    if-ne v0, v1, :cond_8

    invoke-static/range {p0 .. p5}, Lp6/f;->V(Lf62/dm;Lg04/bf;JLd87/m;Lf60/dj;)V

    :cond_8
    if-eqz v4, :cond_9

    invoke-virtual {v2}, Ld87/t;->M()Ld87/s;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    packed-switch v0, :pswitch_data_0

    :pswitch_0
    invoke-static/range {p0 .. p5}, Lp6/f;->V(Lf62/dm;Lg04/bf;JLd87/m;Lf60/dj;)V

    :cond_9
    :pswitch_1
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_1
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_1
        :pswitch_1
        :pswitch_1
    .end packed-switch
.end method

.method public static final B0(Lf62/dm;Lf62/jc;Ljava/lang/Throwable;)Z
    .locals 2

    iget-object v0, p0, Lf62/dm;->CF:Lf78/g;

    iget-object v0, v0, Lf78/g;->C:Ljava/lang/String;

    invoke-static {v0}, Lf60/gz;->H(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0, p1}, Lf62/dm;->DN(Lf62/jc;)Z

    move-result p0

    if-eqz p0, :cond_0

    sget-object v0, Lf70/v;->B:Lq14/w;

    invoke-static {p2}, Lf70/v;->B4(Ljava/lang/Throwable;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-static {p2}, Lf70/v;->B(Ljava/lang/Throwable;)Lcom/anthropic/claude/api/errors/b;

    move-result-object p2

    if-eqz p2, :cond_0

    invoke-static {p2}, Lf60/gz;->G(Lcom/anthropic/claude/api/errors/b;)Z

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    return v1

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public static final B1(Lf62/dm;Lf62/jc;J)Z
    .locals 7

    iget-object v0, p1, Lf62/jc;->B:Lg04/f;

    invoke-virtual {v0}, Lg04/f;->C9()Lp83/j;

    move-result-object v0

    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_0
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, Lf88/kv;

    if-eqz v1, :cond_0

    invoke-virtual {v5, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    move-result v6

    const/4 v4, 0x0

    :cond_2
    const/4 v3, 0x0

    if-ge v4, v6, :cond_3

    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    add-int/lit8 v4, v4, 0x1

    move-object v0, v3

    check-cast v0, Lf88/kv;

    iget-object v1, v0, Lf88/kv;->G:Ljava/lang/Long;

    if-eqz v1, :cond_2

    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v1

    cmp-long v1, v1, p2

    if-nez v1, :cond_2

    iget-boolean v0, v0, Lf88/kv;->K:Z

    if-eqz v0, :cond_2

    :cond_3
    check-cast v3, Lf88/kv;

    if-nez v3, :cond_4

    const/4 v0, 0x0

    return v0

    :cond_4
    invoke-virtual {p1}, Lf62/jc;->FL()Lf62/k0;

    move-result-object p1

    iget-object v0, p1, Lf62/k0;->G:Lc61/kw;

    const/4 v1, 0x0

    if-eqz v0, :cond_5

    invoke-static {v0}, Lf70/j;->C(Lc61/kw;)Lc61/vn;

    move-result-object v1

    :cond_5
    const/4 v2, 0x0

    if-eqz v1, :cond_7

    iget-boolean v0, v3, Lf88/kv;->C:Z

    if-nez v0, :cond_6

    iget-boolean v0, v3, Lf88/kv;->H:Z

    if-nez v0, :cond_6

    iget-boolean v0, p0, Lf62/dm;->NK:Z

    if-eqz v0, :cond_8

    :cond_6
    const/4 v2, 0x1

    goto :goto_1

    :cond_7
    iget-object v0, p0, Lf62/dm;->L2:Ld87/b4;

    invoke-virtual {v0, p2, p3}, Ld87/b4;->Q(J)Ld87/t;

    move-result-object v0

    if-eqz v0, :cond_8

    invoke-virtual {v0}, Ld87/t;->K()Z

    move-result v0

    const/4 v1, 0x1

    if-eq v0, v1, :cond_6

    :cond_8
    :goto_1
    if-eqz v2, :cond_9

    iget-object p0, p0, Lf62/dm;->M2:Ljava/util/HashSet;

    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-virtual {p0, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    :cond_9
    return v2
.end method

.method public static final B2(Lf62/dm;Lg04/bf;JLjava/lang/Throwable;ZLd27/d;Lf60/d4;)V
    .locals 1

    if-nez p5, :cond_0

    move-object p5, p6

    invoke-static/range {p0 .. p5}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->B(Lf62/dm;Lg04/bf;JLjava/lang/Throwable;Ld27/d;)V

    :cond_0
    invoke-static {p0, p2, p3}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->C4(Lf62/dm;J)V

    if-eqz p7, :cond_1

    const/4 v0, 0x0

    invoke-static {p0, p1, p7, v0}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->BB(Lf62/dm;Lg04/bf;Lf60/d8;Ljava/lang/String;)V

    :cond_1
    return-void
.end method

.method public static final B3(Lf62/dm;Lg04/bf;J)V
    .locals 6

    iget-object v0, p0, Lf62/dm;->L2:Ld87/b4;

    invoke-virtual {v0, p2, p3}, Ld87/b4;->Q(J)Ld87/t;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ld87/t;->B1()Z

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    new-instance v4, Lcom/anthropic/claude/conversation/bardhub/AskEnded;

    invoke-direct {v4}, Lcom/anthropic/claude/conversation/bardhub/AskEnded;-><init>()V

    move-object v0, p0

    move-object v1, p1

    move-wide v2, p2

    const/4 v5, 0x0

    invoke-static/range {v0 .. v5}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->B(Lf62/dm;Lg04/bf;JLjava/lang/Throwable;Ld27/d;)V

    invoke-static {p0, p2, p3}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->C4(Lf62/dm;J)V

    :cond_0
    return-void
.end method

.method public static final B4(Lf62/dm;Lg04/bf;JLd87/z;)V
    .locals 1

    invoke-static {p0, p1, p2, p3}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->F1(Lf62/dm;Lg04/bf;J)V

    iget-object v0, p0, Lf62/dm;->L2:Ld87/b4;

    invoke-virtual {v0, p2, p3, p4}, Ld87/b4;->V(JLd87/z;)V

    invoke-static {p0, p2, p3}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->C4(Lf62/dm;J)V

    return-void
.end method

.method public static B5(Lf62/dm;Lg04/bf;Lc61/ch6;Ljava/lang/Long;Ljava/lang/Boolean;ZZZJZI)Ld87/t;
    .locals 64

    .line 1
    sget-object v11, Ld87/s;->KG:Ld87/s;

    .line 2
    .line 3
    sget-object v7, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 4
    .line 5
    and-int/lit8 v0, p11, 0x4

    .line 6
    .line 7
    const/4 v14, 0x0

    .line 8
    if-eqz v0, :cond_0

    .line 9
    .line 10
    invoke-static/range {p2 .. p2}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->DQ(Lc61/ch6;)Ld87/s;

    .line 11
    .line 12
    .line 13
    move-result-object v11

    .line 14
    if-nez v11, :cond_0

    .line 15
    .line 16
    const-string v0, "PerformActionRequest case not handled by the pending mutations"

    .line 17
    .line 18
    invoke-static {v0}, Lp99/d;->Q(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    return-object v14

    .line 22
    :cond_0
    and-int/lit8 v0, p11, 0x8

    .line 23
    .line 24
    if-eqz v0, :cond_1

    .line 25
    .line 26
    const/16 p3, 0x0

    .line 27
    .line 28
    :cond_1
    and-int/lit8 v0, p11, 0x10

    .line 29
    .line 30
    if-eqz v0, :cond_2

    .line 31
    .line 32
    const/16 p4, 0x0

    .line 33
    .line 34
    :cond_2
    and-int/lit8 v0, p11, 0x20

    .line 35
    .line 36
    if-eqz v0, :cond_3

    .line 37
    .line 38
    const/4 v7, 0x0

    .line 39
    :cond_3
    and-int/lit8 v0, p11, 0x40

    .line 40
    .line 41
    if-eqz v0, :cond_4

    .line 42
    .line 43
    const/16 p5, 0x0

    .line 44
    .line 45
    :cond_4
    move/from16 v3, p11

    .line 46
    .line 47
    and-int/lit16 v0, v3, 0x80

    .line 48
    .line 49
    if-eqz v0, :cond_5

    .line 50
    .line 51
    const/16 p6, 0x0

    .line 52
    .line 53
    :cond_5
    and-int/lit16 v0, v3, 0x100

    .line 54
    .line 55
    if-eqz v0, :cond_6

    .line 56
    .line 57
    const/16 p7, 0x0

    .line 58
    .line 59
    :cond_6
    and-int/lit16 v0, v3, 0x200

    .line 60
    .line 61
    move-object/from16 v9, p0

    .line 62
    .line 63
    if-eqz v0, :cond_7

    .line 64
    .line 65
    iget-object v0, v9, Lf62/dm;->K1:Le92/bb;

    .line 66
    .line 67
    invoke-virtual {v0}, Le92/bb;->invoke()Ljava/lang/Object;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    check-cast v0, Ljava/lang/Number;

    .line 72
    .line 73
    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    .line 74
    .line 75
    .line 76
    move-result-wide p8

    .line 77
    :cond_7
    and-int/lit16 v0, v3, 0x400

    .line 78
    .line 79
    if-eqz v0, :cond_8

    .line 80
    .line 81
    const/16 p10, 0x1

    .line 82
    .line 83
    :cond_8
    iget-object v4, v9, Lf62/dm;->L3:Lh9/cj;

    .line 84
    .line 85
    iget-object v8, v9, Lf62/dm;->L2:Ld87/b4;

    .line 86
    .line 87
    move-object/from16 v10, p2

    .line 88
    .line 89
    iget-object v3, v10, Lc61/ch6;->CL:Lc61/d46;

    .line 90
    .line 91
    invoke-virtual/range {p1 .. p1}, Lg04/bf;->B()V

    .line 92
    .line 93
    .line 94
    invoke-virtual {v4}, Lh9/cj;->getValue()Ljava/lang/Object;

    .line 95
    .line 96
    .line 97
    move-result-object v0

    .line 98
    check-cast v0, Ljava/lang/Boolean;

    .line 99
    .line 100
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 101
    .line 102
    .line 103
    move-result v0

    .line 104
    if-eqz v0, :cond_a

    .line 105
    .line 106
    invoke-virtual {v8}, Ld87/b4;->H()Z

    .line 107
    .line 108
    .line 109
    move-result v0

    .line 110
    if-nez v0, :cond_a

    .line 111
    .line 112
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 113
    .line 114
    invoke-virtual {v4, v0}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    .line 115
    .line 116
    .line 117
    const-string v0, "hub mutation session rotated: the account signed in again"

    .line 118
    .line 119
    new-array v1, v14, [Lg59/b2;

    .line 120
    .line 121
    invoke-virtual {v9, v0, v1}, Lf62/dm;->F9(Ljava/lang/String;[Lg59/b2;)V

    .line 122
    .line 123
    .line 124
    const/16 v0, 0x1a

    .line 125
    .line 126
    invoke-static {v0}, Lg73/c;->B(I)[B

    .line 127
    .line 128
    .line 129
    move-result-object v6

    .line 130
    new-instance v4, Ljava/lang/StringBuilder;

    .line 131
    .line 132
    const/16 v0, 0x22

    .line 133
    .line 134
    invoke-direct {v4, v0}, Ljava/lang/StringBuilder;-><init>(I)V

    .line 135
    .line 136
    .line 137
    const-string v0, "mutsess_"

    .line 138
    .line 139
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 140
    .line 141
    .line 142
    array-length v12, v6

    .line 143
    const/4 v5, 0x0

    .line 144
    :goto_0
    if-ge v5, v12, :cond_9

    .line 145
    .line 146
    aget-byte v0, v6, v5

    .line 147
    .line 148
    and-int/lit8 v0, v0, 0x1f

    .line 149
    .line 150
    const-string v1, "0123456789abcdefghjkmnpqrstvwxyz"

    .line 151
    .line 152
    invoke-virtual {v1, v0}, Ljava/lang/String;->charAt(I)C

    .line 153
    .line 154
    .line 155
    move-result v0

    .line 156
    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 157
    .line 158
    .line 159
    add-int/lit8 v5, v5, 0x1

    .line 160
    .line 161
    goto :goto_0

    .line 162
    :cond_9
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    iget-object v1, v8, Ld87/b4;->B:Lh9/cj;

    .line 167
    .line 168
    invoke-virtual {v1, v0}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    .line 169
    .line 170
    .line 171
    iget-object v1, v8, Ld87/b4;->C:Lj4/b4;

    .line 172
    .line 173
    invoke-virtual {v1, v0}, Lj4/b4;->add(Ljava/lang/Object;)Z

    .line 174
    .line 175
    .line 176
    iget-object v0, v8, Ld87/b4;->D:Ljava/util/HashMap;

    .line 177
    .line 178
    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    .line 179
    .line 180
    .line 181
    :cond_a
    const-wide/16 v17, 0x1

    .line 182
    .line 183
    const/16 v23, 0x0

    .line 184
    .line 185
    const/16 v30, 0x0

    .line 186
    .line 187
    if-eqz p3, :cond_d

    .line 188
    .line 189
    invoke-virtual/range {p3 .. p3}, Ljava/lang/Long;->longValue()J

    .line 190
    .line 191
    .line 192
    move-result-wide v4

    .line 193
    iget-object v15, v8, Ld87/b4;->F:Lh9/cg;

    .line 194
    .line 195
    iget-object v12, v8, Ld87/b4;->M:Lj4/b1;

    .line 196
    .line 197
    iget-object v13, v8, Ld87/b4;->H:Lj4/b1;

    .line 198
    .line 199
    move-object/from16 v7, p3

    .line 200
    .line 201
    invoke-virtual {v13, v7}, Lj4/b1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 202
    .line 203
    .line 204
    move-result-object v16

    .line 205
    if-eqz v16, :cond_c

    .line 206
    .line 207
    check-cast v16, Ld87/t;

    .line 208
    .line 209
    invoke-virtual/range {v16 .. v16}, Ld87/t;->R()Ljava/lang/Long;

    .line 210
    .line 211
    .line 212
    move-result-object v0

    .line 213
    if-nez v0, :cond_b

    .line 214
    .line 215
    invoke-virtual {v12, v7}, Lj4/b1;->containsKey(Ljava/lang/Object;)Z

    .line 216
    .line 217
    .line 218
    move-result v0

    .line 219
    if-nez v0, :cond_b

    .line 220
    .line 221
    invoke-virtual {v15}, Lh9/cg;->N()J

    .line 222
    .line 223
    .line 224
    move-result-wide v0

    .line 225
    add-long v0, v0, v17

    .line 226
    .line 227
    iget-object v2, v8, Ld87/b4;->F:Lh9/cg;

    .line 228
    .line 229
    invoke-virtual {v2, v0, v1}, Lh9/cg;->P(J)V

    .line 230
    .line 231
    .line 232
    new-instance v6, Ld87/t;

    .line 233
    .line 234
    invoke-virtual {v15}, Lh9/cg;->N()J

    .line 235
    .line 236
    .line 237
    move-result-wide v26

    .line 238
    invoke-virtual {v8}, Ld87/b4;->L()Ljava/lang/String;

    .line 239
    .line 240
    .line 241
    move-result-object v28

    .line 242
    invoke-virtual/range {v16 .. v16}, Ld87/t;->M()Ld87/s;

    .line 243
    .line 244
    .line 245
    move-result-object v29

    .line 246
    invoke-virtual/range {v16 .. v16}, Ld87/t;->F()Z

    .line 247
    .line 248
    .line 249
    move-result v31

    .line 250
    invoke-virtual/range {v16 .. v16}, Ld87/t;->G()Ld87/q;

    .line 251
    .line 252
    .line 253
    move-result-object v14

    .line 254
    const/4 v15, 0x0

    .line 255
    const/16 v16, 0x0

    .line 256
    .line 257
    const/16 v17, 0x0

    .line 258
    .line 259
    const/16 v18, 0x0

    .line 260
    .line 261
    const/16 v19, 0x0

    .line 262
    .line 263
    const/16 v20, 0x0

    .line 264
    .line 265
    const/16 v21, 0x0

    .line 266
    .line 267
    const/16 v22, 0x0

    .line 268
    .line 269
    const/16 v24, 0x0

    .line 270
    .line 271
    const/16 v25, 0x7fe

    .line 272
    .line 273
    invoke-static/range {v14 .. v25}, Ld87/q;->B(Ld87/q;Ld87/m;Ld87/p;Ld87/b3;ZLjava/util/Map;Lc61/cl9;Ljava/lang/String;ZLc61/d46;ZI)Ld87/q;

    .line 274
    .line 275
    .line 276
    move-result-object v32

    .line 277
    move-object/from16 v25, v6

    .line 278
    .line 279
    move-object/from16 v33, p3

    .line 280
    .line 281
    const v34, 0x1fd84

    .line 282
    .line 283
    .line 284
    invoke-direct/range {v25 .. v34}, Ld87/t;-><init>(JLjava/lang/String;Ld87/s;ZZLd87/q;Ljava/lang/Long;I)V

    .line 285
    .line 286
    .line 287
    invoke-virtual {v6}, Ld87/t;->W()J

    .line 288
    .line 289
    .line 290
    move-result-wide v0

    .line 291
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 292
    .line 293
    .line 294
    move-result-object v0

    .line 295
    invoke-virtual {v13, v0, v6}, Lj4/b1;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 296
    .line 297
    .line 298
    invoke-virtual {v6}, Ld87/t;->W()J

    .line 299
    .line 300
    .line 301
    move-result-wide v0

    .line 302
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 303
    .line 304
    .line 305
    move-result-object v0

    .line 306
    invoke-virtual {v12, v7, v0}, Lj4/b1;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 307
    .line 308
    .line 309
    invoke-virtual {v6}, Ld87/t;->W()J

    .line 310
    .line 311
    .line 312
    move-result-wide v0

    .line 313
    invoke-virtual {v8, v0, v1}, Ld87/b4;->B0(J)V

    .line 314
    .line 315
    .line 316
    goto :goto_3

    .line 317
    :cond_b
    const-string v0, "v"

    .line 318
    .line 319
    const-string v1, " was already sent again"

    .line 320
    .line 321
    invoke-static {v4, v5, v0, v1}, Ld98/fq;->K(JLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 322
    .line 323
    .line 324
    move-result-object v0

    .line 325
    invoke-static {v0}, Lp99/d;->L(Ljava/lang/Object;)V

    .line 326
    .line 327
    .line 328
    return-object v14

    .line 329
    :cond_c
    const-string v0, "no mutation v"

    .line 330
    .line 331
    const-string v1, " to send again"

    .line 332
    .line 333
    invoke-static {v4, v5, v0, v1}, Ld98/fq;->K(JLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 334
    .line 335
    .line 336
    move-result-object v0

    .line 337
    invoke-static {v0}, Lp99/d;->L(Ljava/lang/Object;)V

    .line 338
    .line 339
    .line 340
    return-object v14

    .line 341
    :cond_d
    iget-object v0, v8, Ld87/b4;->F:Lh9/cg;

    .line 342
    .line 343
    invoke-virtual {v0}, Lh9/cg;->N()J

    .line 344
    .line 345
    .line 346
    move-result-wide v1

    .line 347
    add-long v1, v1, v17

    .line 348
    .line 349
    invoke-virtual {v0, v1, v2}, Lh9/cg;->P(J)V

    .line 350
    .line 351
    .line 352
    new-instance v6, Ld87/t;

    .line 353
    .line 354
    invoke-virtual {v0}, Lh9/cg;->N()J

    .line 355
    .line 356
    .line 357
    move-result-wide v16

    .line 358
    invoke-virtual {v8}, Ld87/b4;->L()Ljava/lang/String;

    .line 359
    .line 360
    .line 361
    move-result-object v18

    .line 362
    if-eqz p4, :cond_e

    .line 363
    .line 364
    invoke-virtual/range {p4 .. p4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 365
    .line 366
    .line 367
    move-result v20

    .line 368
    goto :goto_1

    .line 369
    :cond_e
    iget-boolean v0, v11, Ld87/s;->CG:Z

    .line 370
    .line 371
    move/from16 v20, v0

    .line 372
    .line 373
    :goto_1
    if-eqz v7, :cond_f

    .line 374
    .line 375
    invoke-virtual {v7}, Ljava/lang/Boolean;->booleanValue()Z

    .line 376
    .line 377
    .line 378
    move-result v21

    .line 379
    goto :goto_2

    .line 380
    :cond_f
    iget-boolean v0, v11, Ld87/s;->CH:Z

    .line 381
    .line 382
    move/from16 v21, v0

    .line 383
    .line 384
    :goto_2
    new-instance v22, Ld87/q;

    .line 385
    .line 386
    move-wide/from16 v0, p8

    .line 387
    .line 388
    move-object/from16 v2, v22

    .line 389
    .line 390
    const/16 v4, 0x7ef

    .line 391
    .line 392
    invoke-direct {v2, v0, v1, v4}, Ld87/q;-><init>(JI)V

    .line 393
    .line 394
    .line 395
    move-object v15, v6

    .line 396
    move-object/from16 v19, v11

    .line 397
    .line 398
    const v24, 0x1ff84

    .line 399
    .line 400
    .line 401
    invoke-direct/range {v15 .. v24}, Ld87/t;-><init>(JLjava/lang/String;Ld87/s;ZZLd87/q;Ljava/lang/Long;I)V

    .line 402
    .line 403
    .line 404
    iget-object v0, v8, Ld87/b4;->H:Lj4/b1;

    .line 405
    .line 406
    invoke-virtual {v6}, Ld87/t;->W()J

    .line 407
    .line 408
    .line 409
    move-result-wide v1

    .line 410
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 411
    .line 412
    .line 413
    move-result-object v1

    .line 414
    invoke-virtual {v0, v1, v6}, Lj4/b1;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 415
    .line 416
    .line 417
    :goto_3
    iget-object v0, v10, Lc61/ch6;->KH:Lc61/dh;

    .line 418
    .line 419
    if-eqz v0, :cond_10

    .line 420
    .line 421
    invoke-virtual {v0}, Lc61/dh;->D()Lc61/cc0;

    .line 422
    .line 423
    .line 424
    move-result-object v0

    .line 425
    if-eqz v0, :cond_10

    .line 426
    .line 427
    invoke-virtual {v0}, Lc61/cc0;->F()J

    .line 428
    .line 429
    .line 430
    move-result-wide v0

    .line 431
    invoke-virtual {v8, v0, v1}, Ld87/b4;->Q(J)Ld87/t;

    .line 432
    .line 433
    .line 434
    move-result-object v0

    .line 435
    if-eqz v0, :cond_12

    .line 436
    .line 437
    invoke-virtual {v0}, Ld87/t;->K()Z

    .line 438
    .line 439
    .line 440
    move-result v0

    .line 441
    const/4 v1, 0x1

    .line 442
    if-ne v0, v1, :cond_12

    .line 443
    .line 444
    goto :goto_4

    .line 445
    :cond_10
    iget-object v0, v10, Lc61/ch6;->KB:Lc61/bt;

    .line 446
    .line 447
    if-nez v0, :cond_11

    .line 448
    .line 449
    iget-object v0, v10, Lc61/ch6;->KD:Lc61/c54;

    .line 450
    .line 451
    if-nez v0, :cond_11

    .line 452
    .line 453
    iget-object v0, v10, Lc61/ch6;->KC:Lc61/br;

    .line 454
    .line 455
    if-eqz v0, :cond_12

    .line 456
    .line 457
    invoke-virtual {v0}, Lc61/br;->M()Lc61/bk;

    .line 458
    .line 459
    .line 460
    move-result-object v1

    .line 461
    if-nez v1, :cond_12

    .line 462
    .line 463
    invoke-virtual {v0}, Lc61/br;->L()Lc61/bp;

    .line 464
    .line 465
    .line 466
    move-result-object v0

    .line 467
    if-nez v0, :cond_12

    .line 468
    .line 469
    :cond_11
    iget-object v0, v9, Lf62/dm;->MJ:Ljava/lang/Long;

    .line 470
    .line 471
    if-eqz v0, :cond_13

    .line 472
    .line 473
    :cond_12
    invoke-static/range {p2 .. p2}, Lf08/b;->BQ(Lc61/ch6;)Z

    .line 474
    .line 475
    .line 476
    move-result v0

    .line 477
    const/4 v1, 0x0

    .line 478
    if-eqz v0, :cond_14

    .line 479
    .line 480
    :cond_13
    :goto_4
    move-object v1, v6

    .line 481
    :cond_14
    if-eqz v1, :cond_15

    .line 482
    .line 483
    invoke-virtual {v1}, Ld87/t;->W()J

    .line 484
    .line 485
    .line 486
    move-result-wide v0

    .line 487
    invoke-virtual {v8, v0, v1}, Ld87/b4;->B1(J)Ld87/t;

    .line 488
    .line 489
    .line 490
    move-result-object v0

    .line 491
    if-eqz v0, :cond_15

    .line 492
    .line 493
    move-object v6, v0

    .line 494
    :cond_15
    iget-object v0, v9, Lf62/dm;->CJ:Lf62/h3;

    .line 495
    .line 496
    iget-object v0, v0, Lf62/h3;->M:Lf77/g;

    .line 497
    .line 498
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 499
    .line 500
    .line 501
    invoke-static {v6}, Ld87/b4;->R(Ld87/t;)Lc61/cc0;

    .line 502
    .line 503
    .line 504
    move-result-object v1

    .line 505
    invoke-virtual {v1}, Lc61/cc0;->D()Ljava/lang/String;

    .line 506
    .line 507
    .line 508
    move-result-object v1

    .line 509
    invoke-virtual {v0, v1}, Lf77/g;->B(Ljava/lang/String;)V

    .line 510
    .line 511
    .line 512
    iget-boolean v0, v9, Lf62/dm;->KT:Z

    .line 513
    .line 514
    move-object/from16 v12, p1

    .line 515
    .line 516
    if-eqz v0, :cond_18

    .line 517
    .line 518
    invoke-static {}, Lf69/b;->C()Ljava/util/Set;

    .line 519
    .line 520
    .line 521
    move-result-object v0

    .line 522
    invoke-interface {v0, v11}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 523
    .line 524
    .line 525
    move-result v0

    .line 526
    if-nez v0, :cond_17

    .line 527
    .line 528
    const/4 v0, 0x0

    .line 529
    if-eqz v3, :cond_16

    .line 530
    .line 531
    invoke-virtual {v3}, Lc61/d46;->X()Ljava/lang/String;

    .line 532
    .line 533
    .line 534
    move-result-object v0

    .line 535
    :cond_16
    if-eqz v0, :cond_18

    .line 536
    .line 537
    :cond_17
    invoke-virtual/range {p1 .. p1}, Lg04/bf;->B()V

    .line 538
    .line 539
    .line 540
    iget-object v0, v12, Lg04/bf;->C:Lf60/db;

    .line 541
    .line 542
    check-cast v0, Lf62/jc;

    .line 543
    .line 544
    invoke-static {v0}, Lf69/b;->M(Lf62/jc;)V

    .line 545
    .line 546
    .line 547
    :cond_18
    invoke-static {v6}, Ld87/b4;->R(Ld87/t;)Lc61/cc0;

    .line 548
    .line 549
    .line 550
    move-result-object v0

    .line 551
    move/from16 v1, p5

    .line 552
    .line 553
    invoke-static {v9, v0, v3, v1}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->G(Lf62/dm;Lc61/cc0;Lc61/d46;Z)Lc61/h;

    .line 554
    .line 555
    .line 556
    move-result-object v13

    .line 557
    const/16 v16, 0x0

    .line 558
    .line 559
    const/16 v17, 0x0

    .line 560
    .line 561
    const/16 v18, 0x0

    .line 562
    .line 563
    const/16 v19, 0x0

    .line 564
    .line 565
    const/16 v20, 0x0

    .line 566
    .line 567
    if-eqz v3, :cond_1a

    .line 568
    .line 569
    invoke-virtual {v13}, Lc61/h;->M()Lc61/g1;

    .line 570
    .line 571
    .line 572
    move-result-object v0

    .line 573
    const/4 v15, 0x0

    .line 574
    if-eqz v0, :cond_19

    .line 575
    .line 576
    invoke-static {v9, v0}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->Z(Lf62/dm;Lc61/g1;)Lc61/g1;

    .line 577
    .line 578
    .line 579
    move-result-object v15

    .line 580
    :cond_19
    const/4 v14, 0x0

    .line 581
    const v21, 0x3ffffbf

    .line 582
    .line 583
    .line 584
    invoke-static/range {v13 .. v21}, Lc61/h;->L(Lc61/h;Lc61/cc0;Lc61/g1;Ljava/lang/String;Lc61/bf8;ZLjava/lang/String;Lc61/bt2;I)Lc61/h;

    .line 585
    .line 586
    .line 587
    move-result-object v13

    .line 588
    :cond_1a
    if-eqz p6, :cond_1c

    .line 589
    .line 590
    invoke-virtual/range {p0 .. p0}, Lf62/dm;->DD()Z

    .line 591
    .line 592
    .line 593
    move-result v0

    .line 594
    if-eqz v0, :cond_1c

    .line 595
    .line 596
    invoke-virtual {v13}, Lc61/h;->M()Lc61/g1;

    .line 597
    .line 598
    .line 599
    move-result-object v14

    .line 600
    const/4 v15, 0x0

    .line 601
    if-eqz v14, :cond_1b

    .line 602
    .line 603
    const/16 v21, 0x0

    .line 604
    .line 605
    const/16 v22, 0x0

    .line 606
    .line 607
    const/16 v24, 0x0

    .line 608
    .line 609
    const/16 v25, 0x0

    .line 610
    .line 611
    const/16 v26, 0x0

    .line 612
    .line 613
    const/16 v27, 0x0

    .line 614
    .line 615
    const/16 v28, 0x0

    .line 616
    .line 617
    const/16 v29, 0x0

    .line 618
    .line 619
    const/16 v31, 0x0

    .line 620
    .line 621
    const/16 v32, 0x0

    .line 622
    .line 623
    const/16 v33, 0x0

    .line 624
    .line 625
    const/16 v34, 0x0

    .line 626
    .line 627
    const/16 v35, 0x0

    .line 628
    .line 629
    const/16 v36, 0x0

    .line 630
    .line 631
    const/16 v37, 0x0

    .line 632
    .line 633
    const/16 v38, 0x0

    .line 634
    .line 635
    const/16 v39, 0x0

    .line 636
    .line 637
    const/16 v40, 0x0

    .line 638
    .line 639
    const/16 v41, 0x0

    .line 640
    .line 641
    const/16 v42, 0x0

    .line 642
    .line 643
    const/16 v43, 0x0

    .line 644
    .line 645
    const/16 v44, 0x0

    .line 646
    .line 647
    const/16 v45, 0x0

    .line 648
    .line 649
    const/16 v46, 0x0

    .line 650
    .line 651
    const/16 v47, 0x0

    .line 652
    .line 653
    const/16 v48, 0x0

    .line 654
    .line 655
    const/16 v49, 0x0

    .line 656
    .line 657
    const/16 v50, 0x0

    .line 658
    .line 659
    const/16 v51, 0x0

    .line 660
    .line 661
    const/16 v52, 0x0

    .line 662
    .line 663
    const/16 v53, 0x0

    .line 664
    .line 665
    const/16 v54, 0x0

    .line 666
    .line 667
    const/16 v55, 0x0

    .line 668
    .line 669
    const/16 v56, 0x0

    .line 670
    .line 671
    const/16 v57, 0x0

    .line 672
    .line 673
    const/16 v58, 0x0

    .line 674
    .line 675
    const/16 v59, 0x0

    .line 676
    .line 677
    const v60, -0x2000001

    .line 678
    .line 679
    .line 680
    const/16 v61, -0x1

    .line 681
    .line 682
    const/16 v62, -0x1

    .line 683
    .line 684
    const v63, 0x1fffff

    .line 685
    .line 686
    .line 687
    invoke-static/range {v14 .. v63}, Lc61/g1;->L(Lc61/g1;ZZZZZZZZZZZZZZZZZZZZZZZZZZZZZZZZZZZZZZZZZLc61/zv;Ljava/lang/String;ZLjava/lang/String;IIII)Lc61/g1;

    .line 688
    .line 689
    .line 690
    move-result-object v15

    .line 691
    :cond_1b
    const/4 v14, 0x0

    .line 692
    const v21, 0x3ffffbf

    .line 693
    .line 694
    .line 695
    invoke-static/range {v13 .. v21}, Lc61/h;->L(Lc61/h;Lc61/cc0;Lc61/g1;Ljava/lang/String;Lc61/bf8;ZLjava/lang/String;Lc61/bt2;I)Lc61/h;

    .line 696
    .line 697
    .line 698
    move-result-object v13

    .line 699
    :cond_1c
    new-instance v0, Lf62/f8;

    .line 700
    .line 701
    move/from16 v18, p7

    .line 702
    .line 703
    const/4 v14, 0x0

    .line 704
    const/4 v15, 0x0

    .line 705
    const v21, 0x3dfffff

    .line 706
    .line 707
    .line 708
    invoke-static/range {v13 .. v21}, Lc61/h;->L(Lc61/h;Lc61/cc0;Lc61/g1;Ljava/lang/String;Lc61/bf8;ZLjava/lang/String;Lc61/bt2;I)Lc61/h;

    .line 709
    .line 710
    .line 711
    move-result-object v14

    .line 712
    move-object v13, v10

    .line 713
    const/16 v18, 0x0

    .line 714
    .line 715
    const/16 v21, -0x2

    .line 716
    .line 717
    const v22, 0x7ffffff

    .line 718
    .line 719
    .line 720
    invoke-static/range {v13 .. v22}, Lc61/ch6;->L(Lc61/ch6;Lc61/h;Lc61/d46;Lc61/f64;Lc61/cm0;Lc61/b20;Lc61/t8;Lc61/mj;II)Lc61/ch6;

    .line 721
    .line 722
    .line 723
    move-result-object v1

    .line 724
    invoke-direct {v0, v1}, Lf62/f8;-><init>(Lc61/ch6;)V

    .line 725
    .line 726
    .line 727
    invoke-virtual {v12, v0}, Lg04/bf;->D(Lg04/b6;)V

    .line 728
    .line 729
    .line 730
    invoke-virtual {v6}, Ld87/t;->L()Z

    .line 731
    .line 732
    .line 733
    move-result v0

    .line 734
    if-eqz v0, :cond_1d

    .line 735
    .line 736
    new-instance v0, Lf62/gf;

    .line 737
    .line 738
    invoke-virtual {v6}, Ld87/t;->W()J

    .line 739
    .line 740
    .line 741
    move-result-wide v4

    .line 742
    sget-object v1, Lf62/kg;->CH:Lf62/kg;

    .line 743
    .line 744
    const-wide/16 v2, 0x1388

    .line 745
    .line 746
    invoke-direct/range {v0 .. v5}, Lf62/gf;-><init>(Lf62/kg;JJ)V

    .line 747
    .line 748
    .line 749
    invoke-virtual {v12, v0}, Lg04/bf;->D(Lg04/b6;)V

    .line 750
    .line 751
    .line 752
    :cond_1d
    iget-object v3, v10, Lc61/ch6;->CN:Lc61/d08;

    .line 753
    .line 754
    if-eqz v3, :cond_1e

    .line 755
    .line 756
    invoke-virtual {v6}, Ld87/t;->W()J

    .line 757
    .line 758
    .line 759
    move-result-wide v4

    .line 760
    invoke-virtual {v6}, Ld87/t;->G()Ld87/q;

    .line 761
    .line 762
    .line 763
    move-result-object v13

    .line 764
    new-instance v15, Ld87/p;

    .line 765
    .line 766
    invoke-virtual {v3}, Lc61/d08;->F()Ljava/lang/String;

    .line 767
    .line 768
    .line 769
    move-result-object v0

    .line 770
    invoke-virtual {v3}, Lc61/d08;->D()Ljava/lang/String;

    .line 771
    .line 772
    .line 773
    move-result-object v1

    .line 774
    invoke-direct {v15, v0, v1}, Ld87/p;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 775
    .line 776
    .line 777
    move/from16 v17, p10

    .line 778
    .line 779
    const/4 v14, 0x0

    .line 780
    const/16 v21, 0x0

    .line 781
    .line 782
    const/16 v22, 0x0

    .line 783
    .line 784
    const/16 v24, 0x7f5

    .line 785
    .line 786
    invoke-static/range {v13 .. v24}, Ld87/q;->B(Ld87/q;Ld87/m;Ld87/p;Ld87/b3;ZLjava/util/Map;Lc61/cl9;Ljava/lang/String;ZLc61/d46;ZI)Ld87/q;

    .line 787
    .line 788
    .line 789
    move-result-object v0

    .line 790
    invoke-virtual {v8, v4, v5, v0}, Ld87/b4;->B2(JLd87/q;)V

    .line 791
    .line 792
    .line 793
    invoke-virtual {v6}, Ld87/t;->W()J

    .line 794
    .line 795
    .line 796
    move-result-wide v0

    .line 797
    invoke-static {v9, v12, v0, v1, v3}, Lf75/h;->M(Lf62/dm;Lg04/bf;JLc61/d08;)V

    .line 798
    .line 799
    .line 800
    :cond_1e
    return-object v6
.end method

.method public static final B6(Lf62/dm;Lg04/bf;Lf60/hf;Lf60/hb;Z)Lf34/g;
    .locals 57

    move-object/from16 v9, p0

    iget-object v0, v9, Lf62/dm;->L2:Ld87/b4;

    move-object/from16 v56, v0

    iget-object v0, v9, Lf62/dm;->KB:Lf62/jm;

    move-object/from16 v45, v0

    iget-object v10, v9, Lf62/dm;->CJ:Lf62/h3;

    iget-object v0, v9, Lf62/dm;->CG:Lf62/n;

    move-object/from16 v48, v0

    invoke-virtual/range {p1 .. p1}, Lg04/bf;->B()V

    move-object/from16 v0, p1

    iget-object v8, v0, Lg04/bf;->C:Lf60/db;

    check-cast v8, Lf62/jc;

    invoke-virtual/range {p1 .. p1}, Lg04/bf;->B()V

    iget-boolean v0, v8, Lf62/jc;->F:Z

    if-nez v0, :cond_4

    invoke-virtual {v8}, Lf62/jc;->C0()Lf62/t;

    move-result-object v0

    iget-object v0, v0, Lf62/t;->B:Lp83/l;

    sget-object v3, Ld87/d;->CG:Ld87/d;

    invoke-interface {v0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lf71/s;

    if-eqz v0, :cond_0

    iget-object v0, v0, Lf71/s;->B:Ld87/m;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    instance-of v1, v0, Ld87/h;

    nop

    if-eqz v1, :cond_1

    check-cast v0, Ld87/h;

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_1
    sget-boolean v1, Lf70/bd;->B:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    iget-object v0, v0, Ld87/h;->JX:Lc61/ln;

    if-eqz v0, :cond_2

    iget-object v1, v0, Lc61/ln;->JX:Ljava/lang/Integer;

    :cond_2
    invoke-static {v1}, Lf70/bd;->B(Ljava/lang/Integer;)Z

    move-result v2

    move-object v0, v9

    move-object/from16 v1, p1

    const/4 v7, 0x0

    if-eqz v2, :cond_3

    invoke-static {v8, v3}, Lp6/f;->CM(Lf62/jc;Ld87/d;)Lf71/s;

    move-result-object v5

    if-eqz v5, :cond_3

    iget-object v2, v5, Lf71/s;->B:Ld87/m;

    iget-object v3, v5, Lf71/s;->C:Lp83/j;

    iget-boolean v4, v5, Lf71/s;->F:Z

    iget-wide v5, v5, Lf71/s;->G:J

    invoke-static/range {v0 .. v7}, Lp6/f;->B4(Lf62/dm;Lg04/bf;Ld87/m;Ljava/util/List;ZJZ)V

    :cond_3
    sget-object v2, Ld87/d;->CJ:Ld87/d;

    invoke-static {v8, v2}, Lp6/f;->CM(Lf62/jc;Ld87/d;)Lf71/s;

    move-result-object v5

    if-eqz v5, :cond_4

    iget-object v2, v5, Lf71/s;->B:Ld87/m;

    iget-object v3, v5, Lf71/s;->C:Lp83/j;

    iget-boolean v4, v5, Lf71/s;->F:Z

    iget-wide v5, v5, Lf71/s;->G:J

    invoke-static/range {v0 .. v7}, Lp6/f;->B4(Lf62/dm;Lg04/bf;Ld87/m;Ljava/util/List;ZJZ)V

    :cond_4
    invoke-interface/range {v48 .. v48}, Lf62/n;->GX()V

    iget-boolean v0, v8, Lf62/jc;->F:Z

    iget-object v1, v8, Lf62/jc;->BH:Lh9/cj;

    move-object/from16 v50, v1

    iget-object v1, v8, Lf62/jc;->BW:Lh9/cj;

    move-object/from16 v51, v1

    if-eqz v0, :cond_5

    invoke-virtual {v8}, Lf62/jc;->FL()Lf62/k0;

    move-result-object v0

    iget-object v0, v0, Lf62/k0;->K:Lf88/f1;

    const/4 v1, 0x1

    if-eqz v0, :cond_6

    :cond_5
    const/4 v1, 0x0

    :cond_6
    iget-object v4, v8, Lf62/jc;->B:Lg04/f;

    move-object/from16 v49, v4

    if-eqz v1, :cond_8

    invoke-virtual {v8}, Lf62/jc;->CX()Lf88/l6;

    move-result-object v0

    if-nez v0, :cond_8

    invoke-interface/range {p2 .. p2}, Lf60/hf;->CG()Lf60/jn;

    move-result-object v0

    invoke-interface {v0}, Lf60/jn;->N()Lf60/h6;

    move-result-object v0

    invoke-virtual {v0}, Lf60/h6;->B40()Lf60/gd;

    move-result-object v0

    if-eqz v0, :cond_7

    new-instance v1, Lf88/l3;

    invoke-virtual {v0}, Lf60/gd;->B38()Lf88/kx;

    move-result-object v0

    invoke-direct {v1, v0}, Lf88/l3;-><init>(Lf88/kx;)V

    goto :goto_2

    :cond_7
    sget-object v1, Lf88/l4;->CH:Lf88/l4;

    :goto_2
    iget-object v0, v8, Lf62/jc;->BR:Lh9/cj;

    invoke-virtual {v0, v1}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    :cond_8
    invoke-virtual/range {p0 .. p0}, Lf62/dm;->DL()Z

    move-result v0

    const/4 v7, 0x0

    if-eqz v0, :cond_9

    invoke-virtual {v8}, Lf62/jc;->DR()Lf60/gq;

    move-result-object v0

    if-nez v0, :cond_9

    invoke-interface/range {p2 .. p2}, Lf60/hf;->CG()Lf60/jn;

    move-result-object v0

    invoke-static {v0}, Lf04/fx;->BD(Lf60/jn;)Lf60/g5;

    move-result-object v0

    if-eqz v0, :cond_9

    new-instance v1, Lf60/gq;

    invoke-virtual {v0}, Lf60/g5;->D()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0, v7}, Lf60/gq;-><init>(Ljava/lang/String;I)V

    iget-object v0, v8, Lf62/jc;->BL:Lh9/cj;

    invoke-virtual {v0, v1}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    :cond_9
    invoke-interface/range {p2 .. p2}, Lf60/hf;->CG()Lf60/jn;

    move-result-object v0

    invoke-interface {v0}, Lf60/jn;->N()Lf60/h6;

    move-result-object v0

    invoke-virtual {v0}, Lf60/h6;->B45()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    const/16 v47, 0x0

    if-nez v0, :cond_a

    iget-object v0, v9, Lf62/dm;->CH:Le92/kl;

    iget-object v0, v0, Le92/kl;->L:Ljava/lang/Object;

    check-cast v0, Ld98/b12;

    invoke-virtual {v0}, Ld98/b12;->invoke()Ljava/lang/Object;

    move-result-object v47

    check-cast v47, Lf77/b;

    :cond_a
    invoke-virtual/range {p0 .. p0}, Lf62/dm;->DL()Z

    move-result v0

    if-eqz v0, :cond_b

    iget-object v0, v10, Lf62/h3;->BG:Lf11/f;

    invoke-virtual {v0}, Lf11/f;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const/4 v3, 0x0

    if-eqz v0, :cond_c

    :cond_b
    const/4 v3, 0x1

    :cond_c
    if-nez p4, :cond_d

    invoke-virtual/range {p0 .. p0}, Lf62/dm;->DL()Z

    move-result v0

    if-eqz v0, :cond_d

    iget-object v0, v4, Lg04/f;->N:Lf75/q;

    iget-object v1, v10, Lf62/h3;->BH:Le32/fn;

    invoke-virtual {v1}, Le32/fn;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    invoke-virtual {v0, v1}, Lf75/q;->L(Z)V

    :cond_d
    invoke-interface/range {p2 .. p2}, Lf60/hf;->CG()Lf60/jn;

    move-result-object v0

    move-object/from16 v1, p3

    invoke-static {v9, v8, v0, v1}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->BT(Lf62/dm;Lf62/jc;Lf60/jn;Lf60/hb;)Lc61/d46;

    move-result-object v21

    sget-object v55, Lp52/b9;->CF:Lp52/b9;

    move-object/from16 v23, v55

    const/16 v18, 0x0

    if-eqz v3, :cond_1b

    invoke-interface/range {p2 .. p2}, Lf60/hf;->CG()Lf60/jn;

    move-result-object v0

    invoke-interface {v0}, Lf60/jn;->N()Lf60/h6;

    move-result-object v17

    invoke-virtual/range {v17 .. v17}, Lf60/h6;->B46()Ljava/util/List;

    move-result-object v1

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :cond_e
    :goto_3
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_f

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    instance-of v2, v1, Lc91/bz$b;

    if-eqz v2, :cond_e

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_f
    new-instance v12, Ljava/util/ArrayList;

    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v1

    const/4 v3, 0x0

    :cond_10
    :goto_4
    if-ge v3, v1, :cond_11

    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    add-int/lit8 v3, v3, 0x1

    move-object v2, v4

    check-cast v2, Lc91/bz$b;

    iget-object v5, v9, Lf62/dm;->JX:Lf98/l;

    invoke-virtual {v2}, Lc91/bz$b;->B()Ljava/lang/String;

    move-result-object v2

    iget-object v5, v5, Lf98/l;->B:Lk09/p8;

    invoke-interface {v5, v2}, Lk09/p8;->G(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_10

    invoke-virtual {v12, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_4

    :cond_11
    sget-object v0, Lf70/b4;->B:Lf70/b4;

    new-instance v13, Ljava/util/ArrayList;

    const/16 v11, 0xa

    invoke-static {v12, v11}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v0

    invoke-direct {v13, v0}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v12}, Ljava/util/ArrayList;->size()I

    move-result v15

    const/4 v14, 0x0

    :goto_5
    if-ge v14, v15, :cond_12

    invoke-virtual {v12, v14}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v16

    add-int/lit8 v14, v14, 0x1

    check-cast v16, Lc91/bz$b;

    new-instance v0, Lc61/g9;

    invoke-virtual/range {v16 .. v16}, Lc91/bz$b;->B()Ljava/lang/String;

    move-result-object v1

    invoke-virtual/range {v16 .. v16}, Lc91/bz$b;->D()Ljava/lang/String;

    move-result-object v2

    invoke-virtual/range {v16 .. v16}, Lc91/bz$b;->F()Lc91/w;

    move-result-object v3

    invoke-virtual {v3}, Lc91/w;->B38()Ljava/lang/String;

    move-result-object v3

    invoke-virtual/range {v16 .. v16}, Lc91/bz$b;->G()Ljava/lang/String;

    move-result-object v4

    const/4 v5, 0x0

    const/16 v6, 0x17f0

    invoke-direct/range {v0 .. v6}, Lc61/g9;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    invoke-virtual {v13, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_5

    :cond_12
    new-instance v0, Lf62/ck;

    const/4 v1, 0x4

    invoke-direct {v0, v9, v1}, Lf62/ck;-><init>(Lf62/dm;B)V

    const-string v1, "hub_view_tools_threw"

    const-string v2, "hub: HubViewTools.toolsToDeclare threw, so this send declares no view tools"

    move-object/from16 v3, v55

    invoke-static {v3, v1, v2, v0}, Lf62/dm;->F5(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Lp69/b;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/List;

    const/4 v0, 0x0

    if-eqz v47, :cond_18

    sget-object v0, Lf77/d;->B:Lf77/d;

    invoke-virtual/range {v47 .. v47}, Lf77/b;->getTitle()Ljava/lang/String;

    move-result-object v4

    invoke-virtual/range {v17 .. v17}, Lf60/h6;->B45()Ljava/util/List;

    move-result-object v0

    if-eqz v0, :cond_14

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_14

    :cond_13
    const/4 v5, 0x0

    goto :goto_6

    :cond_14
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :cond_15
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_13

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc84/g8;

    invoke-virtual {v0}, Lc84/g8;->B38()Ljava/lang/String;

    move-result-object v0

    const/4 v5, 0x1

    if-eqz v0, :cond_15

    :goto_6
    invoke-virtual/range {v47 .. v47}, Lf77/b;->B39()Z

    move-result v0

    if-eqz v0, :cond_16

    const/4 v0, 0x1

    if-nez v45, :cond_17

    :cond_16
    const/4 v0, 0x0

    :cond_17
    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    xor-int/lit8 v1, v1, 0x1

    invoke-static {v4, v5, v0, v1}, Lf77/d;->C(Ljava/lang/String;ZZZ)Lc61/g9;

    move-result-object v0

    :cond_18
    invoke-static {v0}, Lp52/v;->V(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-static {v13, v0}, Lp52/b2;->CZ(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/ArrayList;

    move-result-object v4

    new-instance v12, Ljava/util/ArrayList;

    invoke-static {v3, v11}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v0

    invoke-direct {v12, v0}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v20

    :goto_7
    invoke-interface/range {v20 .. v20}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1a

    invoke-interface/range {v20 .. v20}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc22/cc;

    invoke-virtual {v0}, Lc22/cc;->getName()Ljava/lang/String;

    move-result-object v14

    invoke-virtual {v0}, Lc22/cc;->getDescription()Ljava/lang/String;

    move-result-object v15

    invoke-virtual {v0}, Lc22/cc;->B38()Ljava/lang/String;

    move-result-object v16

    invoke-virtual {v0}, Lc22/cc;->getTitle()Ljava/lang/String;

    move-result-object v17

    invoke-virtual/range {v17 .. v17}, Ljava/lang/String;->length()I

    move-result v0

    if-gtz v0, :cond_19

    const/16 v17, 0x0

    :cond_19
    new-instance v13, Lc61/g9;

    const/16 v19, 0x1ff0

    invoke-direct/range {v13 .. v19}, Lc61/g9;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZI)V

    invoke-virtual {v12, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_7

    :cond_1a
    invoke-static {v4, v12}, Lp52/b2;->CZ(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/ArrayList;

    move-result-object v23

    :cond_1b
    move-object/from16 v12, v21

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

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

    const v43, -0x8001

    const v44, 0x7fffffff

    invoke-static/range {v12 .. v44}, Lc61/d46;->L(Lc61/d46;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lc61/bw8;Lc61/f30;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/List;Lc61/fc;Ljava/util/List;Lc61/z8;Lc61/qs;Ljava/lang/String;Lc61/cj0;Ljava/util/List;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Lc61/d48;Ljava/lang/Boolean;Ljava/util/ArrayList;Lc61/ch2;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/String;Ljava/util/List;II)Lc61/d46;

    move-result-object v54

    invoke-virtual/range {v54 .. v54}, Lc61/d46;->N()Ljava/util/List;

    move-result-object v0

    const/4 v3, 0x0

    const/4 v11, 0x1

    if-eqz v0, :cond_1c

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_1f

    :cond_1c
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v20

    :cond_1d
    invoke-interface/range {v20 .. v20}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1f

    invoke-interface/range {v20 .. v20}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v16

    check-cast v16, Lc61/g9;

    invoke-virtual/range {v16 .. v16}, Lc61/g9;->L()Ljava/lang/String;

    move-result-object v0

    const-string v1, "widget_context_v0"

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1d

    if-eqz v45, :cond_1e

    invoke-virtual/range {v16 .. v16}, Lc61/g9;->L()Ljava/lang/String;

    move-result-object v0

    invoke-static {}, Li02/fm;->B()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1, v0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eq v0, v11, :cond_1d

    :cond_1e
    add-int/2addr v3, v11

    if-gez v3, :cond_1d

    invoke-static {}, Lp52/v;->B2()V

    throw v7

    :cond_1f
    invoke-interface/range {p2 .. p2}, Lf60/hf;->CG()Lf60/jn;

    move-result-object v0

    invoke-interface {v0}, Lf60/jn;->N()Lf60/h6;

    move-result-object v0

    invoke-virtual {v0}, Lf60/h6;->B46()Ljava/util/List;

    move-result-object v0

    const/4 v4, 0x0

    if-eqz v0, :cond_20

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_22

    :cond_20
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :cond_21
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_22

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc91/bz;

    instance-of v0, v0, Lc91/bz$b;

    if-eqz v0, :cond_21

    add-int/2addr v4, v11

    if-gez v4, :cond_21

    invoke-static {}, Lp52/v;->B2()V

    throw v7

    :cond_22
    sub-int/2addr v4, v3

    if-lez v4, :cond_23

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    new-instance v3, Lg59/b2;

    const-string v1, "declared"

    invoke-direct {v3, v1, v0}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    new-instance v1, Lg59/b2;

    const-string v2, "undeclared"

    invoke-direct {v1, v2, v0}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    filled-new-array {v3, v1}, [Lg59/b2;

    move-result-object v0

    const-string v1, "hub declares client tools; custom tools stay undeclared (no runner fulfils them)"

    invoke-virtual {v9, v1, v0}, Lf62/dm;->F9(Ljava/lang/String;[Lg59/b2;)V

    :cond_23
    invoke-interface/range {p2 .. p2}, Lf60/hf;->getIntent()Lf88/k7;

    move-result-object v0

    invoke-virtual {v0}, Lf88/k7;->B47()Ljava/lang/Long;

    move-result-object v0

    if-eqz v0, :cond_24

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v45

    goto :goto_8

    :cond_24
    iget-object v0, v9, Lf62/dm;->K1:Le92/bb;

    invoke-virtual {v0}, Le92/bb;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v45

    :goto_8
    invoke-interface/range {p2 .. p2}, Lf60/hf;->CG()Lf60/jn;

    move-result-object v0

    invoke-static {v0}, Lf04/fx;->BD(Lf60/jn;)Lf60/g5;

    move-result-object v0

    if-eqz v0, :cond_25

    invoke-static {v8}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->DG(Lf62/jc;)Z

    move-result v0

    if-eqz v0, :cond_2a

    :cond_25
    invoke-virtual/range {v56 .. v56}, Ld87/b4;->K()Ljava/util/List;

    move-result-object v0

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :cond_26
    :goto_9
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_27

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    move-object v0, v4

    check-cast v0, Ld87/t;

    invoke-virtual {v0}, Ld87/t;->H()Ld87/r;

    move-result-object v1

    if-nez v1, :cond_26

    invoke-virtual {v0}, Ld87/t;->Z()Z

    move-result v1

    if-nez v1, :cond_26

    invoke-virtual {v0}, Ld87/t;->G()Ld87/q;

    move-result-object v0

    invoke-virtual {v0}, Ld87/q;->N()Ld87/m;

    move-result-object v0

    if-eqz v0, :cond_26

    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_9

    :cond_27
    new-instance v6, Ljava/util/ArrayList;

    const/16 v0, 0xa

    invoke-static {v3, v0}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v0

    invoke-direct {v6, v0}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v5

    const/4 v4, 0x0

    :goto_a
    if-ge v4, v5, :cond_28

    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    add-int/2addr v4, v11

    check-cast v0, Ld87/t;

    invoke-virtual {v0}, Ld87/t;->G()Ld87/q;

    move-result-object v0

    invoke-virtual {v0}, Ld87/q;->L()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-virtual {v6, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_a

    :cond_28
    invoke-virtual {v8}, Lf62/jc;->C0()Lf62/t;

    move-result-object v0

    iget-object v0, v0, Lf62/t;->B:Lp83/l;

    sget-object v1, Ld87/d;->CG:Ld87/d;

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lf71/s;

    const/4 v1, 0x0

    if-eqz v0, :cond_29

    iget-wide v0, v0, Lf71/s;->G:J

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    :cond_29
    invoke-static/range {v45 .. v46}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    filled-new-array {v1, v0}, [Ljava/lang/Long;

    move-result-object v0

    invoke-static {v0}, Lp52/t;->C0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-static {v6, v0}, Lp52/b2;->CZ(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/ArrayList;

    move-result-object v0

    invoke-static {v0}, Lp52/b2;->CT(Ljava/lang/Iterable;)Ljava/lang/Comparable;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v45

    :cond_2a
    invoke-interface/range {p2 .. p2}, Lf60/hf;->CG()Lf60/jn;

    move-result-object v0

    invoke-static {v0}, Lf04/fx;->BD(Lf60/jn;)Lf60/g5;

    move-result-object v16

    if-eqz v16, :cond_2b

    invoke-interface/range {p2 .. p2}, Lf60/hf;->CG()Lf60/jn;

    move-result-object v0

    invoke-interface {v0}, Lf60/jn;->N()Lf60/h6;

    move-result-object v0

    invoke-virtual {v0}, Lf60/h6;->B47()Z

    move-result v0

    if-nez v0, :cond_2b

    invoke-virtual {v8}, Lf62/jc;->BR()Lk32/fc;

    move-result-object v0

    new-instance v1, Lk32/fc;

    invoke-virtual/range {v16 .. v16}, Lf60/g5;->C()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Lk32/fc;-><init>(Ljava/lang/String;)V

    invoke-static {v0, v1}, Lk26/h;->R(Lk32/fc;Lk32/fc;)Lk32/fc;

    move-result-object v0

    iget-object v1, v8, Lf62/jc;->BS:Lh9/cj;

    invoke-virtual {v1, v0}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    :cond_2b
    sget-object v0, Ld87/d;->CG:Ld87/d;

    invoke-static {v8, v0}, Lp6/f;->CM(Lf62/jc;Ld87/d;)Lf71/s;

    move-result-object v0

    const/4 v2, 0x0

    if-eqz v0, :cond_2c

    invoke-static {v8}, Lp6/f;->B2(Lf62/jc;)V

    iget-object v2, v0, Lf71/s;->C:Lp83/j;

    :cond_2c
    if-nez v2, :cond_2d

    move-object/from16 v2, v55

    :cond_2d
    invoke-virtual {v8}, Lf62/jc;->M()Lf88/f1;

    move-result-object v0

    if-eqz v0, :cond_2e

    iget-boolean v0, v0, Lf88/f1;->B:Z

    if-eq v0, v11, :cond_2f

    :cond_2e
    invoke-virtual/range {v54 .. v54}, Lc61/d46;->B2()Z

    move-result v0

    const/16 v52, 0x0

    if-eqz v0, :cond_30

    :cond_2f
    const/16 v52, 0x1

    :cond_30
    invoke-interface/range {p2 .. p2}, Lf60/hf;->CG()Lf60/jn;

    move-result-object v0

    invoke-interface {v0}, Lf60/jn;->N()Lf60/h6;

    move-result-object v0

    invoke-virtual {v0}, Lf60/h6;->B43()Lf88/kx;

    move-result-object v4

    if-eqz v4, :cond_31

    sget-object v0, Lf88/kx;->CH:Lf88/kx;

    if-eq v4, v0, :cond_31

    invoke-virtual {v8, v4}, Lf62/jc;->G9(Lf88/kx;)V

    :cond_31
    move-object/from16 v0, p2

    instance-of v0, v0, Lf60/hc;

    move/from16 v53, v0

    const/4 v0, 0x0

    if-eqz v53, :cond_32

    move-object/from16 v0, p2

    check-cast v0, Lf60/hc;

    :cond_32
    const/4 v1, 0x0

    if-eqz v0, :cond_33

    invoke-virtual {v0}, Lf60/hc;->B49()Ljava/lang/Boolean;

    move-result-object v0

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    :cond_33
    if-nez v1, :cond_35

    invoke-virtual {v8}, Lf62/jc;->DJ()Lf88/kx;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_34

    invoke-static {v0}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->BH(Lf88/kx;)Lf88/kx;

    move-result-object v1

    :cond_34
    invoke-virtual {v8, v1}, Lf62/jc;->G9(Lf88/kx;)V

    :cond_35
    invoke-static {v9, v8}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->DF(Lf62/dm;Lf62/jc;)V

    invoke-virtual {v8}, Lf62/jc;->DJ()Lf88/kx;

    move-result-object v0

    if-nez v0, :cond_37

    sget-object v0, Lf88/kx;->CH:Lf88/kx;

    if-ne v4, v0, :cond_36

    if-eqz p4, :cond_38

    :cond_36
    const/4 v4, 0x0

    goto :goto_b

    :cond_37
    move-object v4, v0

    :cond_38
    :goto_b
    move-object/from16 v3, v56

    const-wide/16 v0, 0x0

    const-wide v5, 0x7fffffffffffffffL

    invoke-virtual {v3, v0, v1, v5, v6}, Ld87/b4;->B3(JJ)Ljava/util/ArrayList;

    move-result-object v6

    invoke-virtual {v6}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_3a

    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    move-result v5

    const/4 v3, 0x0

    :cond_39
    if-ge v3, v5, :cond_3a

    invoke-virtual {v6, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    add-int/2addr v3, v11

    check-cast v0, Lc61/ln;

    iget-object v0, v0, Lc61/ln;->JX:Ljava/lang/Integer;

    if-eqz v0, :cond_39

    const/4 v4, 0x0

    :cond_3a
    invoke-static/range {p2 .. p2}, Lf52/f;->B7(Ljava/lang/Object;)I

    move-result v0

    const/4 v1, -0x1

    if-eq v0, v1, :cond_77

    const-string v23, "hub: the edit-names-message flag read threw, so this edit names no message"

    const-string v5, "hub_edit_names_message_flag_threw"

    const/16 v14, 0x1c

    if-eqz v0, :cond_4c

    move-object/from16 v0, p2

    check-cast v0, Lf60/hc;

    invoke-virtual {v0}, Lf60/hc;->B51()Lf60/jl;

    move-result-object v0

    invoke-virtual {v0}, Lf60/jl;->B39()Lf60/jr;

    move-result-object v3

    instance-of v0, v3, Lf60/jq;

    if-eqz v0, :cond_3b

    check-cast v3, Lf60/jq;

    goto :goto_c

    :cond_3b
    const/4 v3, 0x0

    :goto_c
    if-eqz v3, :cond_4b

    iget-boolean v0, v9, Lf62/dm;->LG:Z

    if-nez v0, :cond_3d

    if-nez v52, :cond_3c

    invoke-virtual {v8}, Lf62/jc;->M()Lf88/f1;

    move-result-object v0

    if-eqz v0, :cond_3c

    iget-object v0, v0, Lf88/f1;->B2:Lf88/m3;

    if-eqz v0, :cond_3c

    invoke-virtual {v0}, Lf88/m3;->BJ()Z

    move-result v0

    if-ne v0, v11, :cond_3c

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    new-instance v1, Le77/bh;

    invoke-direct {v1, v9, v11, v14}, Le77/bh;-><init>(Ljava/lang/Object;ZB)V

    move-object/from16 v6, v23

    invoke-static {v0, v5, v6, v1}, Lf62/dm;->F5(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Lp69/b;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_3d

    :cond_3c
    const/4 v3, 0x0

    :cond_3d
    if-eqz v3, :cond_4b

    invoke-virtual/range {v49 .. v49}, Lg04/f;->C1()Lf88/dx;

    move-result-object v12

    if-nez v12, :cond_3e

    invoke-virtual {v3}, Lf60/jq;->C()Ljava/lang/String;

    move-result-object v0

    goto :goto_d

    :cond_3e
    invoke-virtual {v3}, Lf60/jq;->C()Ljava/lang/String;

    move-result-object v20

    if-eqz v20, :cond_48

    new-instance v6, Lk32/d5;

    move-object/from16 v0, v20

    invoke-direct {v6, v0}, Lk32/d5;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3}, Lf60/jq;->D()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_3f

    new-instance v1, Lk32/d5;

    invoke-direct {v1, v0}, Lk32/d5;-><init>(Ljava/lang/String;)V

    :cond_3f
    filled-new-array {v6, v1}, [Lk32/d5;

    move-result-object v0

    invoke-static {v0}, Lp52/t;->C0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v16

    iget-object v0, v12, Lf88/dx;->B:Lp83/l;

    check-cast v16, Ljava/util/ArrayList;

    invoke-virtual/range {v16 .. v16}, Ljava/util/ArrayList;->size()I

    move-result v29

    const/4 v6, 0x0

    :cond_40
    move/from16 v1, v29

    const/4 v3, 0x0

    if-ge v6, v1, :cond_41

    move-object/from16 v1, v16

    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    add-int/2addr v6, v11

    move-object v1, v3

    check-cast v1, Lk32/d5;

    iget-object v1, v1, Lk32/d5;->B:Ljava/lang/String;

    invoke-static {v0, v1}, Ld98/fq;->B4(Lp83/l;Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_40

    :cond_41
    check-cast v3, Lk32/d5;

    const/4 v0, 0x0

    if-eqz v3, :cond_42

    iget-object v0, v3, Lk32/d5;->B:Ljava/lang/String;

    :cond_42
    if-nez v0, :cond_45

    new-instance v3, Lk32/d5;

    move-object/from16 v0, v20

    invoke-direct {v3, v0}, Lk32/d5;-><init>(Ljava/lang/String;)V

    invoke-virtual {v8}, Lf62/jc;->S()Lf62/g;

    move-result-object v0

    if-eqz v0, :cond_43

    invoke-virtual {v0}, Lf62/g;->C()Z

    move-result v0

    if-eq v0, v11, :cond_44

    :cond_43
    const/4 v3, 0x0

    :cond_44
    const/4 v0, 0x0

    if-eqz v3, :cond_45

    iget-object v0, v3, Lk32/d5;->B:Ljava/lang/String;

    :cond_45
    const/4 v1, 0x0

    if-eqz v0, :cond_46

    new-instance v1, Lk32/d5;

    invoke-direct {v1, v0}, Lk32/d5;-><init>(Ljava/lang/String;)V

    :cond_46
    const/4 v0, 0x0

    if-eqz v1, :cond_47

    iget-object v0, v1, Lk32/d5;->B:Ljava/lang/String;

    :cond_47
    if-nez v0, :cond_49

    :cond_48
    iget-object v0, v12, Lf88/dx;->C:Ljava/lang/String;

    :cond_49
    :goto_d
    const/4 v1, 0x0

    if-eqz v0, :cond_4a

    new-instance v1, Lk32/d5;

    invoke-direct {v1, v0}, Lk32/d5;-><init>(Ljava/lang/String;)V

    :cond_4a
    if-eqz v1, :cond_4b

    iget-object v6, v1, Lk32/d5;->B:Ljava/lang/String;

    goto :goto_e

    :cond_4b
    const/4 v6, 0x0

    goto :goto_e

    :cond_4c
    invoke-virtual/range {v49 .. v49}, Lg04/f;->C1()Lf88/dx;

    move-result-object v0

    if-eqz v0, :cond_4b

    iget-object v6, v0, Lf88/dx;->C:Ljava/lang/String;

    :goto_e
    iget-object v0, v10, Lf62/h3;->B9:Lf11/f;

    invoke-virtual {v0}, Lf11/f;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v10

    const/4 v0, 0x0

    if-eqz v53, :cond_4d

    move-object/from16 v0, p2

    check-cast v0, Lf60/hc;

    :cond_4d
    if-eqz v0, :cond_4e

    invoke-virtual {v0}, Lf60/hc;->B51()Lf60/jl;

    move-result-object v0

    if-eqz v0, :cond_4e

    invoke-virtual {v0}, Lf60/jl;->B39()Lf60/jr;

    move-result-object v0

    goto :goto_f

    :cond_4e
    const/4 v0, 0x0

    :goto_f
    instance-of v1, v0, Lf60/jq;

    nop

    if-eqz v1, :cond_4f

    check-cast v0, Lf60/jq;

    goto :goto_10

    :cond_4f
    const/4 v0, 0x0

    :goto_10
    const/4 v1, 0x0

    if-eqz v0, :cond_52

    invoke-virtual {v0}, Lf60/jq;->D()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_52

    new-instance v3, Lk32/d5;

    invoke-direct {v3, v0}, Lk32/d5;-><init>(Ljava/lang/String;)V

    iget-object v12, v3, Lk32/d5;->B:Ljava/lang/String;

    iget-object v0, v8, Lf62/jc;->CM:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_50

    invoke-virtual {v8}, Lf62/jc;->BL()Lf88/dx;

    move-result-object v0

    invoke-static {v0, v12}, Lf81/b9;->BM(Lf88/dx;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_50

    sget-object v0, Lf60/h9;->CH:Lf60/h9;

    move-object/from16 v12, p3

    invoke-virtual {v12, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_51

    :cond_50
    const/4 v3, 0x0

    :cond_51
    if-eqz v3, :cond_52

    iget-object v1, v3, Lk32/d5;->B:Ljava/lang/String;

    :cond_52
    if-eqz v1, :cond_55

    new-instance v3, Lk32/d5;

    invoke-direct {v3, v1}, Lk32/d5;-><init>(Ljava/lang/String;)V

    invoke-virtual {v8}, Lf62/jc;->FL()Lf62/k0;

    move-result-object v0

    iget-object v0, v0, Lf62/k0;->K:Lf88/f1;

    if-eqz v0, :cond_53

    iget-object v0, v0, Lf88/f1;->B2:Lf88/m3;

    invoke-virtual {v0}, Lf88/m3;->BJ()Z

    move-result v0

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    new-instance v12, Le77/bh;

    invoke-direct {v12, v9, v0, v14}, Le77/bh;-><init>(Ljava/lang/Object;ZB)V

    move-object/from16 v0, v23

    invoke-static {v1, v5, v0, v12}, Lf62/dm;->F5(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Lp69/b;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eq v0, v11, :cond_54

    :cond_53
    const/4 v3, 0x0

    :cond_54
    if-eqz v3, :cond_55

    iget-object v0, v3, Lk32/d5;->B:Ljava/lang/String;

    goto :goto_11

    :cond_55
    const/4 v0, 0x0

    :goto_11
    move-object/from16 v1, v54

    move-object/from16 v3, p2

    invoke-static {v3, v1, v10, v0}, Lf70/b5;->L(Lf60/hf;Lc61/d46;ZLjava/lang/String;)Lc61/d46;

    move-result-object v3

    const/16 v9, 0x3e

    const/16 v23, 0x0

    if-eqz v4, :cond_58

    invoke-virtual {v3}, Lc61/d46;->Z()Lc61/f30;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_56

    invoke-virtual {v0}, Lc61/f30;->M()Lc61/ln;

    move-result-object v0

    if-eqz v0, :cond_56

    iget-object v1, v0, Lc61/ln;->JX:Ljava/lang/Integer;

    :cond_56
    if-nez v1, :cond_58

    invoke-static {v4}, Lf70/bd;->D(Lf88/kx;)Lc61/cj0;

    move-result-object v29

    new-instance v4, Lc61/f30;

    invoke-virtual {v3}, Lc61/d46;->Z()Lc61/f30;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_57

    invoke-virtual {v0}, Lc61/f30;->M()Lc61/ln;

    move-result-object v1

    :cond_57
    new-instance v12, Lc61/ln;

    move-object/from16 v0, v29

    iget-byte v0, v0, Lc61/cj0;->CF:B

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v16

    const/4 v14, 0x0

    const v20, 0x1fffdff

    invoke-direct/range {v12 .. v20}, Lc61/ln;-><init>(Ljava/lang/Boolean;Lc61/c52;Lc61/d04;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lc61/dp0;I)V

    invoke-static {v1, v12}, Lq33/k;->Q(Lc61/ln;Lc61/ln;)Lc61/ln;

    move-result-object v0

    invoke-direct {v4, v0, v7, v9}, Lc61/f30;-><init>(Lc61/ln;Ljava/lang/Boolean;I)V

    move-object v12, v3

    move-object/from16 v18, v4

    const/16 v16, 0x0

    const/16 v20, 0x0

    const/16 v43, -0x81

    const v44, 0x7ffffff7

    invoke-static/range {v12 .. v44}, Lc61/d46;->L(Lc61/d46;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lc61/bw8;Lc61/f30;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/List;Lc61/fc;Ljava/util/List;Lc61/z8;Lc61/qs;Ljava/lang/String;Lc61/cj0;Ljava/util/List;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Lc61/d48;Ljava/lang/Boolean;Ljava/util/ArrayList;Lc61/ch2;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/String;Ljava/util/List;II)Lc61/d46;

    move-result-object v3

    :cond_58
    invoke-interface/range {v48 .. v48}, Lf62/n;->DQ()Lf62/j7;

    move-result-object v4

    const/16 v16, 0x0

    const/16 v18, 0x0

    const/16 v20, 0x0

    const/16 v29, 0x0

    if-eqz v4, :cond_5d

    invoke-virtual {v4}, Lf62/j7;->C()Lp69/g;

    move-result-object v0

    new-instance v12, Lc61/ch6;

    move-object v14, v3

    const/16 v38, -0x3

    const v39, 0x7ffffff

    invoke-direct/range {v12 .. v39}, Lc61/ch6;-><init>(Lc61/h;Lc61/d46;Lc61/ds2;Lc61/d08;Lc61/c78;Lc61/cw6;Lc61/f30;Lc61/dw6;Lc61/dt0;Lc61/f64;Lc61/dg0;Lc61/bx6;Lc61/b20;Lc61/t8;Lc61/wg;Lc61/bc_;Lc61/bt;Lc61/br;Lc61/c54;Lc61/dr8;Lc61/dc8;Lc61/dh;Lc61/c70;Lc61/sq;Lc61/mj;II)V

    invoke-interface {v0, v12}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_59

    const/4 v4, 0x0

    :cond_59
    if-eqz v4, :cond_5d

    const/4 v0, 0x0

    if-eqz v53, :cond_5a

    move-object/from16 v0, p2

    check-cast v0, Lf60/hc;

    :cond_5a
    const/4 v1, 0x0

    if-eqz v0, :cond_5b

    invoke-virtual {v0}, Lf60/hc;->B40()Ljava/util/List;

    move-result-object v1

    :cond_5b
    if-eqz v1, :cond_5c

    move-object/from16 v55, v1

    :cond_5c
    invoke-virtual {v4}, Lf62/j7;->B()Ljava/lang/String;

    move-result-object v0

    move-object/from16 v1, v55

    invoke-static {v3, v1, v0}, Lf66/f;->G(Lc61/d46;Ljava/util/List;Ljava/lang/String;)Lc61/d46;

    move-result-object v3

    :cond_5d
    if-nez v6, :cond_5e

    const/4 v6, 0x0

    :cond_5e
    move-object v12, v3

    move-object/from16 v41, v6

    const/4 v14, 0x0

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/16 v43, -0x1

    const v44, 0x7bffffff

    invoke-static/range {v12 .. v44}, Lc61/d46;->L(Lc61/d46;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lc61/bw8;Lc61/f30;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/List;Lc61/fc;Ljava/util/List;Lc61/z8;Lc61/qs;Ljava/lang/String;Lc61/cj0;Ljava/util/List;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Lc61/d48;Ljava/lang/Boolean;Ljava/util/ArrayList;Lc61/ch2;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/String;Ljava/util/List;II)Lc61/d46;

    move-result-object v3

    invoke-interface/range {p2 .. p2}, Lf60/hf;->CG()Lf60/jn;

    move-result-object v20

    invoke-virtual {v8}, Lf62/jc;->C0()Lf62/t;

    move-result-object v0

    iget-object v0, v0, Lf62/t;->B:Lp83/l;

    sget-object v1, Ld87/d;->CK:Ld87/d;

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lf71/s;

    if-eqz v0, :cond_5f

    iget-object v0, v0, Lf71/s;->B:Ld87/m;

    goto :goto_12

    :cond_5f
    const/4 v0, 0x0

    :goto_12
    instance-of v1, v0, Ld87/j;

    nop

    if-eqz v1, :cond_60

    check-cast v0, Ld87/j;

    goto :goto_13

    :cond_60
    const/4 v0, 0x0

    :goto_13
    const/4 v4, 0x0

    if-eqz v0, :cond_61

    iget-object v4, v0, Ld87/j;->B:Ljava/util/List;

    :cond_61
    invoke-static/range {v20 .. v20}, Lf04/fx;->BD(Lf60/jn;)Lf60/g5;

    move-result-object v0

    if-eqz v0, :cond_64

    if-eqz v4, :cond_64

    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_64

    invoke-static {v8}, Lf60/dc;->N(Lf60/db;)Ljava/util/LinkedHashSet;

    move-result-object v0

    sget-object v1, Lf88/dz;->KC:Lf88/dz;

    invoke-interface {v0, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_64

    new-instance v5, Lc61/f30;

    invoke-virtual {v3}, Lc61/d46;->Z()Lc61/f30;

    move-result-object v0

    if-eqz v0, :cond_62

    invoke-virtual {v0}, Lc61/f30;->M()Lc61/ln;

    move-result-object v12

    if-nez v12, :cond_63

    :cond_62
    new-instance v12, Lc61/ln;

    const v20, 0x1ffffff

    invoke-direct/range {v12 .. v20}, Lc61/ln;-><init>(Ljava/lang/Boolean;Lc61/c52;Lc61/d04;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lc61/dp0;I)V

    :cond_63
    new-instance v0, Lc61/dp0;

    invoke-direct {v0, v4}, Lc61/dp0;-><init>(Ljava/util/List;)V

    const v1, 0x17fffff

    invoke-static {v12, v7, v0, v1}, Lc61/ln;->L(Lc61/ln;Ljava/lang/String;Lc61/dp0;I)Lc61/ln;

    move-result-object v0

    invoke-direct {v5, v0, v7, v9}, Lc61/f30;-><init>(Lc61/ln;Ljava/lang/Boolean;I)V

    move-object v12, v3

    move-object/from16 v18, v5

    const/16 v20, 0x0

    const/16 v41, 0x0

    const/16 v43, -0x81

    const v44, 0x7fffffff

    invoke-static/range {v12 .. v44}, Lc61/d46;->L(Lc61/d46;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lc61/bw8;Lc61/f30;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/List;Lc61/fc;Ljava/util/List;Lc61/z8;Lc61/qs;Ljava/lang/String;Lc61/cj0;Ljava/util/List;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Lc61/d48;Ljava/lang/Boolean;Ljava/util/ArrayList;Lc61/ch2;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/String;Ljava/util/List;II)Lc61/d46;

    move-result-object v3

    :cond_64
    move-object/from16 v0, v48

    invoke-interface {v0, v3}, Lf62/n;->FC(Lc61/d46;)Lc61/d46;

    move-result-object v14

    new-instance v12, Lc61/ch6;

    const/16 v18, 0x0

    const/16 v20, 0x0

    const/16 v38, -0x3

    const v39, 0x7ffffff

    invoke-direct/range {v12 .. v39}, Lc61/ch6;-><init>(Lc61/h;Lc61/d46;Lc61/ds2;Lc61/d08;Lc61/c78;Lc61/cw6;Lc61/f30;Lc61/dw6;Lc61/dt0;Lc61/f64;Lc61/dg0;Lc61/bx6;Lc61/b20;Lc61/t8;Lc61/wg;Lc61/bc_;Lc61/bt;Lc61/br;Lc61/c54;Lc61/dr8;Lc61/dc8;Lc61/dh;Lc61/c70;Lc61/sq;Lc61/mj;II)V

    if-nez p4, :cond_65

    const/4 v0, 0x1

    if-eqz v52, :cond_66

    :cond_65
    const/4 v0, 0x0

    :cond_66
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v19

    invoke-interface/range {p2 .. p2}, Lf60/hf;->CG()Lf60/jn;

    move-result-object v0

    invoke-static {v0}, Lf04/fx;->BD(Lf60/jn;)Lf60/g5;

    move-result-object v0

    const/16 v20, 0x1

    if-nez v0, :cond_67

    const/16 v20, 0x0

    :cond_67
    move-object/from16 v15, p0

    move-object/from16 v16, p1

    move-object/from16 v17, v12

    move-wide/from16 v23, v45

    const/16 v26, 0x5ac

    invoke-static/range {v15 .. v26}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->B5(Lf62/dm;Lg04/bf;Lc61/ch6;Ljava/lang/Long;Ljava/lang/Boolean;ZZZJZI)Ld87/t;

    move-result-object v9

    if-eqz v47, :cond_6b

    invoke-virtual/range {v51 .. v51}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map;

    new-instance v15, Ljava/util/LinkedHashMap;

    invoke-interface {v0}, Ljava/util/Map;->size()I

    move-result v1

    invoke-static {v1}, Lp52/bl;->B7(I)I

    move-result v1

    invoke-direct {v15, v1}, Ljava/util/LinkedHashMap;-><init>(I)V

    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :goto_14
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_68

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map$Entry;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v1

    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    sget-object v3, Lf77/d;->B:Lf77/d;

    invoke-static {v0, v7}, Lf77/d;->J(Ljava/util/List;Z)Ljava/util/ArrayList;

    move-result-object v0

    invoke-interface {v15, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_14

    :cond_68
    invoke-virtual {v9}, Ld87/t;->W()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v3

    sget-object v0, Lf77/d;->B:Lf77/d;

    invoke-interface/range {p2 .. p2}, Lf60/hf;->CG()Lf60/jn;

    move-result-object v0

    invoke-interface {v0}, Lf60/jn;->N()Lf60/h6;

    move-result-object v0

    invoke-virtual {v0}, Lf60/h6;->B45()Ljava/util/List;

    move-result-object v0

    invoke-virtual/range {v47 .. v47}, Lf77/b;->B40()Z

    move-result v1

    invoke-static {v0, v1}, Lf77/d;->J(Ljava/util/List;Z)Ljava/util/ArrayList;

    move-result-object v0

    new-instance v1, Lp51/k;

    invoke-direct {v1, v3, v0}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {v15, v1}, Lp52/bk;->BL(Ljava/util/Map;Lp51/k;)Ljava/util/Map;

    move-result-object v16

    invoke-interface/range {v16 .. v16}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    sget-object v1, Lp55/f;->CF:Lp55/f;

    invoke-static {v0, v1}, Lp52/b2;->DD(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    move-result-object v0

    const/16 v1, 0x20

    invoke-static {v0, v1}, Lp52/b2;->DJ(Ljava/lang/Iterable;I)Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, Lp52/b2;->DZ(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v4

    new-instance v3, Ljava/util/LinkedHashMap;

    invoke-direct {v3}, Ljava/util/LinkedHashMap;-><init>()V

    invoke-interface/range {v16 .. v16}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v17

    :cond_69
    :goto_15
    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_6a

    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v16

    check-cast v16, Ljava/util/Map$Entry;

    invoke-interface/range {v16 .. v16}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-interface {v4, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_69

    invoke-interface/range {v16 .. v16}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v0

    invoke-interface/range {v16 .. v16}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v3, v0, v1}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_15

    :cond_6a
    move-object/from16 v0, v51

    invoke-virtual {v0, v3}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    :cond_6b
    invoke-virtual/range {v50 .. v50}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lf62/jr;

    if-eqz v3, :cond_6d

    invoke-virtual/range {v54 .. v54}, Lc61/d46;->V()Lc61/c98;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_6c

    invoke-virtual {v0}, Lc61/c98;->L()Ljava/lang/String;

    move-result-object v1

    :cond_6c
    iget-object v0, v3, Lf62/jr;->B:Ljava/lang/String;

    invoke-static {v1, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_6d

    iget-object v0, v3, Lf62/jr;->B:Ljava/lang/String;

    iget-wide v3, v3, Lf62/jr;->C:J

    new-instance v1, Lf62/jr;

    invoke-direct {v1, v0, v3, v4, v11}, Lf62/jr;-><init>(Ljava/lang/String;JZ)V

    move-object/from16 v0, v50

    invoke-virtual {v0, v1}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    :cond_6d
    iget-object v0, v8, Lf62/jc;->BJ:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lf62/jq;

    if-eqz v3, :cond_6f

    iget-object v0, v3, Lf62/jq;->C:Ljava/lang/Long;

    if-nez v0, :cond_6f

    invoke-virtual/range {v54 .. v54}, Lc61/d46;->V()Lc61/c98;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_6e

    invoke-virtual {v0}, Lc61/c98;->L()Ljava/lang/String;

    move-result-object v1

    :cond_6e
    iget-object v0, v3, Lf62/jq;->B:Ljava/lang/String;

    invoke-static {v1, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_6f

    invoke-virtual {v9}, Ld87/t;->W()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    iget-object v1, v3, Lf62/jq;->B:Ljava/lang/String;

    new-instance v3, Lf62/jq;

    invoke-direct {v3, v0, v1}, Lf62/jq;-><init>(Ljava/lang/Long;Ljava/lang/String;)V

    invoke-virtual {v8, v3}, Lf62/jc;->G6(Lf62/jq;)V

    :cond_6f
    invoke-virtual {v9}, Ld87/t;->W()J

    move-result-wide v0

    invoke-static {v8, v0, v1, v2}, Lp6/f;->P(Lf62/jc;JLjava/util/List;)V

    invoke-virtual {v9}, Ld87/t;->W()J

    move-result-wide v3

    invoke-virtual {v9}, Ld87/t;->G()Ld87/q;

    move-result-object v25

    invoke-virtual/range {v54 .. v54}, Lc61/d46;->Z()Lc61/f30;

    move-result-object v0

    const/16 v26, 0x0

    if-eqz v0, :cond_70

    invoke-virtual {v0}, Lc61/f30;->M()Lc61/ln;

    move-result-object v0

    if-eqz v0, :cond_70

    new-instance v26, Ld87/h;

    move-object/from16 v1, v26

    invoke-direct {v1, v0, v7}, Ld87/h;-><init>(Lc61/ln;Z)V

    :cond_70
    invoke-interface/range {p2 .. p2}, Lf60/hf;->CG()Lf60/jn;

    move-result-object v0

    invoke-interface {v0}, Lf60/jn;->N()Lf60/h6;

    move-result-object v0

    invoke-virtual {v0}, Lf60/h6;->B39()Lc84/bn;

    move-result-object v0

    if-eqz v0, :cond_71

    iget v0, v0, Lc84/bn;->B:I

    const-string v1, "Anthropic-Client-Content-Width"

    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v0

    invoke-static {v1, v0}, Ljava/util/Collections;->singletonMap(Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/Map;

    move-result-object v30

    invoke-virtual/range {v30 .. v30}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :cond_71
    if-nez v30, :cond_72

    sget-object v30, Lp52/bb;->CF:Lp52/bb;

    :cond_72
    invoke-interface/range {p2 .. p2}, Lf60/hf;->CG()Lf60/jn;

    move-result-object v0

    invoke-interface {v0}, Lf60/jn;->N()Lf60/h6;

    move-result-object v0

    invoke-virtual {v0}, Lf60/h6;->B41()Lf60/fb;

    move-result-object v0

    if-eqz v0, :cond_73

    new-instance v31, Lc61/cl9;

    invoke-virtual {v0}, Lf60/fb;->B38()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0}, Lf60/fb;->B39()Ljava/lang/String;

    move-result-object v0

    move-object/from16 v2, v31

    invoke-direct {v2, v1, v0}, Lc61/cl9;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    :cond_73
    invoke-virtual {v14}, Lc61/d46;->T()Ljava/lang/String;

    move-result-object v32

    invoke-virtual/range {v32 .. v32}, Ljava/lang/String;->length()I

    move-result v0

    if-gtz v0, :cond_74

    const/16 v32, 0x0

    :cond_74
    invoke-virtual {v9}, Ld87/t;->M()Ld87/s;

    move-result-object v0

    sget-object v1, Ld87/s;->CK:Ld87/s;

    if-eq v0, v1, :cond_75

    const/4 v14, 0x0

    :cond_75
    invoke-interface/range {p2 .. p2}, Lf60/hf;->CG()Lf60/jn;

    move-result-object v0

    invoke-static {v0}, Lf04/fx;->BD(Lf60/jn;)Lf60/g5;

    move-result-object v0

    const/16 v35, 0x1

    if-nez v0, :cond_76

    const/16 v35, 0x0

    :cond_76
    move-object/from16 v34, v14

    const/16 v36, 0x11e

    invoke-static/range {v25 .. v36}, Ld87/q;->B(Ld87/q;Ld87/m;Ld87/p;Ld87/b3;ZLjava/util/Map;Lc61/cl9;Ljava/lang/String;ZLc61/d46;ZI)Ld87/q;

    move-result-object v0

    move-object/from16 v1, v56

    invoke-virtual {v1, v3, v4, v0}, Ld87/b4;->B2(JLd87/q;)V

    new-instance v0, Lf34/g;

    invoke-direct {v0, v9, v7}, Lf34/g;-><init>(Ld87/t;I)V

    return-object v0

    :cond_77
    invoke-static {}, Lo80/k;->X()V

    return-object v7
.end method

.method public static final B7(Lf62/dm;Lf62/jc;Lc61/kw;Ljava/lang/String;Ljava/lang/String;)Z
    .locals 2

    invoke-virtual {p1}, Lf62/jc;->M()Lf88/f1;

    move-result-object p1

    if-eqz p1, :cond_1

    iget-object v0, p1, Lf88/f1;->B2:Lf88/m3;

    invoke-virtual {v0}, Lf88/m3;->BJ()Z

    move-result v1

    if-nez v1, :cond_0

    invoke-virtual {v0}, Lf88/m3;->Z()Lf88/m9;

    move-result-object v1

    if-nez v1, :cond_0

    invoke-virtual {v0}, Lf88/m3;->BB()Lf88/vv;

    move-result-object v0

    if-eqz v0, :cond_1

    :cond_0
    iget-object v0, p2, Lc61/kw;->CM:Lc61/kq;

    sget-object v1, Lc61/kq;->CN:Lc61/kq;

    if-ne v0, v1, :cond_1

    invoke-static {p2}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->DH(Lc61/kw;)Ljava/util/Set;

    move-result-object p2

    invoke-static {p0, p2, p3, p4}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->C9(Lf62/dm;Ljava/util/Set;Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_1

    const/4 v0, 0x1

    return v0

    :cond_1
    const/4 v0, 0x0

    return v0
.end method

.method public static final B8(Lf62/jc;Lf88/kt;)Z
    .locals 4

    iget-object v0, p1, Lf88/kt;->CF:Lf88/k3;

    if-nez v0, :cond_2

    invoke-virtual {p0}, Lf62/jc;->FL()Lf62/k0;

    move-result-object p0

    iget-object v3, p0, Lf62/k0;->G:Lc61/kw;

    const/4 v2, 0x0

    if-eqz v3, :cond_1

    iget-object v0, v3, Lc61/kw;->CM:Lc61/kq;

    sget-object v1, Lc61/kq;->CN:Lc61/kq;

    if-eq v0, v1, :cond_0

    const/4 v3, 0x0

    :cond_0
    if-eqz v3, :cond_1

    iget-object v2, v3, Lc61/kw;->KP:Ljava/lang/String;

    :cond_1
    iget-object p1, p1, Lf88/kt;->CG:Lf88/k3;

    iget-object v0, p1, Lf88/k3;->B:Ljava/lang/String;

    invoke-static {v2, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    const/4 v0, 0x1

    return v0

    :cond_2
    const/4 v0, 0x0

    return v0
.end method

.method public static final B9(Lf62/dm;Lg04/bf;Ljava/lang/Exception;Ljava/lang/Long;Lp69/g;)I
    .locals 11

    invoke-virtual {p1}, Lg04/bf;->B()V

    iget-object v0, p1, Lg04/bf;->C:Lf60/db;

    check-cast v0, Lf62/jc;

    iget-object v0, v0, Lf62/jc;->B:Lg04/f;

    invoke-virtual {v0}, Lg04/f;->C9()Lp83/j;

    move-result-object v0

    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_0
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, Lf88/kt;

    if-eqz v1, :cond_0

    invoke-virtual {v6, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    move-result v10

    const/4 v4, 0x0

    const/4 v5, 0x0

    :cond_2
    :goto_1
    if-ge v4, v10, :cond_5

    invoke-virtual {v6, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    add-int/lit8 v4, v4, 0x1

    check-cast v3, Lf88/kt;

    iget-object v0, v3, Lf88/kt;->CF:Lf88/k3;

    if-eqz v0, :cond_2

    iget-object v9, v0, Lf88/k3;->B:Ljava/lang/String;

    iget-object v0, v3, Lf88/kt;->CK:Ljava/lang/Long;

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v7

    if-eqz p3, :cond_3

    invoke-virtual {p3}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    cmp-long v0, v7, v0

    if-lez v0, :cond_2

    :cond_3
    iget-object v0, v3, Lf88/kt;->KB:Lf88/m0;

    invoke-interface {v0}, Lf88/m0;->isOpen()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {p4, v3}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-static {p0, v3}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->DB(Lf62/dm;Lf88/kt;)Z

    move-result v0

    if-nez v0, :cond_2

    invoke-static {p0, v9}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->CX(Lf62/dm;Ljava/lang/String;)Lc61/c68;

    move-result-object v0

    if-nez v0, :cond_2

    iget-object v0, p0, Lf62/dm;->L2:Ld87/b4;

    invoke-virtual {v0, v7, v8}, Ld87/b4;->Q(J)Ld87/t;

    move-result-object v0

    if-eqz v0, :cond_4

    invoke-static {p0, p1, v0}, Lp6/f;->BW(Lf62/dm;Lg04/bf;Ld87/t;)Z

    :cond_4
    new-instance v0, Ld87/v;

    invoke-direct {v0, p2}, Ld87/v;-><init>(Ljava/lang/Throwable;)V

    invoke-static {p0, p1, v7, v8, v0}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->B4(Lf62/dm;Lg04/bf;JLd87/z;)V

    invoke-static {p0, v7, v8, p2}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->D7(Lf62/dm;JLjava/lang/Throwable;)Z

    move-result v0

    const/4 v1, 0x0

    const/16 v2, 0x8

    invoke-static {p2, v9, v0, v1, v2}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->F(Ljava/lang/Throwable;Ljava/lang/String;ZZI)Lf60/d4;

    move-result-object v0

    iget-object v1, v3, Lf88/kt;->CG:Lf88/k3;

    iget-object v1, v1, Lf88/k3;->B:Ljava/lang/String;

    invoke-static {p0, p1, v0, v1}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->BB(Lf62/dm;Lg04/bf;Lf60/d8;Ljava/lang/String;)V

    add-int/lit8 v5, v5, 0x1

    goto :goto_1

    :cond_5
    return v5
.end method

.method public static final BB(Lf62/dm;Lg04/bf;Lf60/d8;Ljava/lang/String;)V
    .locals 4

    invoke-virtual {p1}, Lg04/bf;->B()V

    iget-object v2, p1, Lg04/bf;->C:Lf60/db;

    move-object v3, v2

    check-cast v3, Lg04/h;

    new-instance v0, Lf62/c6;

    const/16 v1, 0xd

    invoke-direct {v0, p0, v1}, Lf62/c6;-><init>(Lf62/dm;B)V

    invoke-static {v3, v0}, Lf89/p;->BV(Lg04/h;Lp69/g;)V

    invoke-virtual {p1}, Lg04/bf;->B()V

    invoke-virtual {p1}, Lg04/bf;->B()V

    iget-object v0, p1, Lg04/bf;->F:Lg04/b3;

    invoke-static {v3, p2, v0, p3}, Lf07/bv;->B0(Lg04/h;Lf60/d8;Lg04/b3;Ljava/lang/String;)V

    invoke-virtual {p1}, Lg04/bf;->B()V

    invoke-static {v2, p2}, Lf60/gz;->F(Lf60/db;Lf60/d8;)Lf60/dq;

    move-result-object p2

    if-eqz p2, :cond_0

    new-instance v0, Lf62/dq;

    invoke-direct {v0, p2}, Lf62/dq;-><init>(Lf60/f6;)V

    invoke-virtual {p1, v0}, Lg04/bf;->D(Lg04/b6;)V

    :cond_0
    return-void
.end method

.method public static final BC(Lf62/n;Ljava/lang/Throwable;)Ld27/b;
    .locals 14

    sget-object v0, Lf70/v;->B:Lq14/w;

    invoke-static {p1}, Lf70/v;->BR(Ljava/lang/Throwable;)Ld27/d;

    move-result-object p1

    invoke-static {p1}, Lf04/f2;->D3(Ld27/d;)Ld27/d;

    move-result-object v0

    invoke-interface {p0, v0}, Lf62/n;->N0(Ld27/d;)Ljava/lang/String;

    move-result-object v2

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    new-instance v13, Ld27/b;

    new-instance v0, Lcom/anthropic/claude/api/errors/ClaudeApiError$OtherApiError;

    const-string v1, "model_pick_failed"

    const-string v7, "user_facing"

    move-object v5, v2

    const/4 v4, 0x0

    const/4 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/16 v12, 0x1fa8

    invoke-direct/range {v0 .. v12}, Lcom/anthropic/claude/api/errors/ClaudeApiError$OtherApiError;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    const/16 v1, 0xc

    invoke-direct {v13, v3, v0, v3, v1}, Ld27/b;-><init>(ILcom/anthropic/claude/api/errors/b;Lp80/j;I)V

    return-object v13

    :cond_0
    return-object v3
.end method

.method public static final BD(Ljava/lang/Throwable;)Ld27/c;
    .locals 3

    invoke-static {p0}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->R(Ljava/lang/Throwable;)Lp78/r;

    move-result-object v0

    invoke-interface {v0}, Lp78/r;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    move-object v0, v1

    check-cast v0, Ljava/lang/Throwable;

    instance-of v0, v0, Ljava/io/IOException;

    if-eqz v0, :cond_0

    :cond_1
    check-cast v1, Ljava/lang/Throwable;

    if-eqz v1, :cond_2

    move-object p0, v1

    :cond_2
    new-instance v0, Ld27/c;

    invoke-direct {v0, p0}, Ld27/c;-><init>(Ljava/lang/Throwable;)V

    return-object v0
.end method

.method public static final BF(Lf60/dd;)Z
    .locals 1

    invoke-static {p0}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->D6(Lf60/dd;)Z

    move-result v0

    if-nez v0, :cond_0

    sget-object v0, Lf60/dd;->CL:Lf60/dd;

    if-eq p0, v0, :cond_0

    const/4 v0, 0x0

    return v0

    :cond_0
    const/4 v0, 0x1

    return v0
.end method

.method public static final BG(Lf62/dm;)J
    .locals 2

    iget-object p0, p0, Lf62/dm;->MP:Ld87/b;

    iget-object v0, p0, Ld87/b;->G:Ljava/lang/Long;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    return-wide v0

    :cond_0
    iget-wide v0, p0, Ld87/b;->F:J

    return-wide v0
.end method

.method public static final BH(Lf88/kx;)Lf88/kx;
    .locals 1

    sget-object v0, Lf88/kx;->CK:Lf88/kx;

    if-ne p0, v0, :cond_0

    sget-object p0, Lf88/kx;->CG:Lf88/kx;

    :cond_0
    return-object p0
.end method

.method public static final BJ(Lf62/dm;Lg04/bf;JLjava/lang/Throwable;)V
    .locals 1

    iget-object p0, p0, Lf62/dm;->N8:Ljava/util/HashMap;

    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-virtual {p0, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lf71/c;

    return-void
.end method

.method public static final BK(Lf62/dm;Lg04/bf;JLjava/lang/Throwable;)V
    .locals 4

    sget-object v0, Lf70/v;->B:Lq14/w;

    invoke-static {p4}, Lf70/v;->B(Ljava/lang/Throwable;)Lcom/anthropic/claude/api/errors/b;

    move-result-object v0

    if-eqz v0, :cond_0

    const/4 p4, 0x0

    :cond_0
    new-instance v0, Lcom/anthropic/claude/conversation/bardhub/SendGivenUpBehindAnotherSend;

    invoke-direct {v0, p4}, Lcom/anthropic/claude/conversation/bardhub/SendGivenUpBehindAnotherSend;-><init>(Ljava/lang/Throwable;)V

    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    new-instance v2, Lf70/x;

    const/16 v3, 0x19

    invoke-direct {v2, v3}, Lf70/x;-><init>(B)V

    invoke-static {p0, p1, v0, v1, v2}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->B9(Lf62/dm;Lg04/bf;Ljava/lang/Exception;Ljava/lang/Long;Lp69/g;)I

    move-result p1

    if-lez p1, :cond_1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    new-instance v3, Lg59/b2;

    const-string v1, "sends"

    invoke-direct {v3, v1, v0}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    new-instance v1, Lg59/b2;

    const-string v2, "behind"

    invoke-direct {v1, v2, v0}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    filled-new-array {v3, v1}, [Lg59/b2;

    move-result-object v0

    const-string v1, "hub sends given up behind a send the queue gave up on"

    invoke-virtual {p0, v1, v0}, Lf62/dm;->F9(Ljava/lang/String;[Lg59/b2;)V

    :cond_1
    return-void
.end method

.method public static final BL(Lf62/dm;Lg04/bf;J)Z
    .locals 6

    invoke-virtual {p1}, Lg04/bf;->B()V

    iget-object v4, p1, Lg04/bf;->C:Lf60/db;

    check-cast v4, Lf62/jc;

    invoke-static {p0, v4, p2, p3}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->D2(Lf62/dm;Lf62/jc;J)Lf88/kt;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    iget-object v1, v0, Lf88/kt;->KB:Lf88/m0;

    :cond_0
    sget-object v0, Lf88/lw;->CH:Lf88/lw;

    invoke-static {v1, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_5

    iget-object v0, v4, Lf62/jc;->B:Lg04/f;

    invoke-virtual {v0}, Lg04/f;->C9()Lp83/j;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Lp52/b;

    invoke-virtual {v1}, Lp52/b;->B()I

    move-result v1

    invoke-interface {v0, v1}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    move-result-object v5

    :cond_1
    invoke-interface {v5}, Ljava/util/ListIterator;->hasPrevious()Z

    move-result v0

    const/4 v3, 0x0

    if-eqz v0, :cond_2

    invoke-interface {v5}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    move-result-object v3

    move-object v0, v3

    check-cast v0, Lf88/kw;

    instance-of v1, v0, Lf88/kv;

    if-eqz v1, :cond_1

    check-cast v0, Lf88/kv;

    iget-boolean v0, v0, Lf88/kv;->J:Z

    if-eqz v0, :cond_1

    :cond_2
    instance-of v0, v3, Lf88/kv;

    nop

    if-nez v0, :cond_3

    const/4 v3, 0x0

    goto :goto_0

    :cond_3
    check-cast v3, Lf88/kv;

    :goto_0
    if-eqz v3, :cond_5

    iget-object v0, v3, Lf88/kv;->G:Ljava/lang/Long;

    if-eqz v0, :cond_5

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    cmp-long v2, v0, p2

    if-ltz v2, :cond_5

    iget-object v2, p0, Lf62/dm;->L2:Ld87/b4;

    invoke-virtual {v2, v0, v1}, Ld87/b4;->Q(J)Ld87/t;

    move-result-object v0

    if-eqz v0, :cond_4

    invoke-virtual {v0}, Ld87/t;->H()Ld87/r;

    move-result-object v1

    if-nez v1, :cond_5

    invoke-virtual {v0}, Ld87/t;->K()Z

    move-result v0

    if-nez v0, :cond_5

    :cond_4
    invoke-static {p0, v4, p2, p3}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->DL(Lf62/dm;Lf62/jc;J)Ljava/lang/IllegalStateException;

    move-result-object v4

    move-object v0, p0

    move-object v1, p1

    move-wide v2, p2

    const/4 v5, 0x1

    invoke-static/range {v0 .. v5}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->BM(Lf62/dm;Lg04/bf;JLjava/lang/IllegalStateException;Z)V

    return v5

    :cond_5
    const/4 v0, 0x0

    return v0
.end method

.method public static final BM(Lf62/dm;Lg04/bf;JLjava/lang/IllegalStateException;Z)V
    .locals 10

    invoke-virtual {p1}, Lg04/bf;->B()V

    iget-object v4, p1, Lg04/bf;->C:Lf60/db;

    check-cast v4, Lf62/jc;

    invoke-static {p0, v4, p2, p3}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->D2(Lf62/dm;Lf62/jc;J)Lf88/kt;

    move-result-object v3

    iget-object v5, p0, Lf62/dm;->L2:Ld87/b4;

    if-eqz v3, :cond_9

    iget-object v0, v3, Lf88/kt;->KB:Lf88/m0;

    invoke-interface {v0}, Lf88/m0;->XP()Z

    move-result v0

    if-nez v0, :cond_0

    const/4 v3, 0x0

    :cond_0
    if-eqz v3, :cond_9

    iget-object v0, p0, Lf62/dm;->ML:Lf78/q;

    iget-object v1, v5, Ld87/b4;->F:Lh9/cg;

    invoke-virtual {v1}, Lh9/cg;->N()J

    move-result-wide v1

    iput-wide v1, v0, Lf78/q;->B:J

    invoke-virtual {p1}, Lg04/bf;->B()V

    invoke-virtual {v4}, Lf62/jc;->FJ()Lf78/bj;

    move-result-object v0

    if-eqz v0, :cond_1

    iget-wide v0, v0, Lf78/bj;->B:J

    cmp-long v0, v0, p2

    const/4 v9, 0x1

    if-eqz v0, :cond_2

    :cond_1
    const/4 v9, 0x0

    :cond_2
    invoke-static {p0, p1, p2, p3}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->F1(Lf62/dm;Lg04/bf;J)V

    invoke-virtual {v5, p2, p3}, Ld87/b4;->Q(J)Ld87/t;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Ld87/t;->H()Ld87/r;

    move-result-object v1

    :cond_3
    if-nez v1, :cond_4

    iget-object v0, p0, Lf62/dm;->MD:Ljava/util/HashSet;

    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v0

    const/4 v8, 0x0

    if-eqz v0, :cond_5

    :cond_4
    const/4 v8, 0x1

    :cond_5
    invoke-virtual {v3}, Lf88/kt;->D()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    const/16 v2, 0x8

    invoke-static {p4, v0, v8, v1, v2}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->F(Ljava/lang/Throwable;Ljava/lang/String;ZZI)Lf60/d4;

    move-result-object v7

    move-object v0, p0

    move-object v1, p1

    move-wide v2, p2

    move-object v4, p4

    const/4 v5, 0x0

    const/4 v6, 0x0

    invoke-static/range {v0 .. v7}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->B2(Lf62/dm;Lg04/bf;JLjava/lang/Throwable;ZLd27/d;Lf60/d4;)V

    invoke-static {p0, p1, p2, p3, p4}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->BK(Lf62/dm;Lg04/bf;JLjava/lang/Throwable;)V

    instance-of v0, p4, Lcom/anthropic/claude/conversation/bardhub/sends/SendWithdrawnByStop;

    const-string v3, "maybe_on_server"

    const-string v4, "version"

    if-eqz v0, :cond_6

    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    new-instance v5, Lg59/b2;

    invoke-direct {v5, v4, v0}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v8}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    new-instance v4, Lg59/b2;

    invoke-direct {v4, v3, v0}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {p5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    new-instance v3, Lg59/b2;

    const-string v1, "with_queued_stop"

    invoke-direct {v3, v1, v0}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    new-instance v6, Lg59/b2;

    const-string v1, "refused_for_sign_in"

    invoke-direct {v6, v1, v0}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v9}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    new-instance v1, Lg59/b2;

    const-string v2, "card_was_up"

    invoke-direct {v1, v2, v0}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    filled-new-array {v5, v4, v3, v6, v1}, [Lg59/b2;

    move-result-object v0

    const-string v1, "hub send withdrawn by the user\'s stop"

    invoke-virtual {p0, v1, v0}, Lf62/dm;->F9(Ljava/lang/String;[Lg59/b2;)V

    return-void

    :cond_6
    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    new-instance v5, Lg59/b2;

    invoke-direct {v5, v4, v0}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    instance-of v0, p4, Lcom/anthropic/claude/conversation/bardhub/SendGivenUpWithoutSignIn;

    if-eqz v0, :cond_7

    check-cast p4, Lcom/anthropic/claude/conversation/bardhub/SendGivenUpWithoutSignIn;

    goto :goto_0

    :cond_7
    const/4 p4, 0x0

    :goto_0
    const/4 v0, 0x0

    if-eqz p4, :cond_8

    invoke-virtual {p4}, Lcom/anthropic/claude/conversation/bardhub/SendGivenUpWithoutSignIn;->B()Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    :cond_8
    new-instance v1, Lg59/b2;

    const-string v2, "by_stop"

    invoke-direct {v1, v2, v0}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v8}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    new-instance v2, Lg59/b2;

    invoke-direct {v2, v3, v0}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    filled-new-array {v5, v1, v2}, [Lg59/b2;

    move-result-object v0

    const-string v1, "hub send given up without sign-in"

    invoke-virtual {p0, v1, v0}, Lf62/dm;->F9(Ljava/lang/String;[Lg59/b2;)V

    :cond_9
    return-void
.end method

.method public static final BN(Lf62/dm;Lg04/bf;Ld87/t;Ljava/lang/Throwable;)V
    .locals 11

    invoke-virtual {p2}, Ld87/t;->G()Ld87/q;

    move-result-object v0

    invoke-virtual {v0}, Ld87/q;->N()Ld87/m;

    move-result-object v0

    instance-of v1, v0, Ld87/h;

    if-eqz v1, :cond_0

    check-cast v0, Ld87/h;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    const/4 v1, 0x0

    if-eqz v0, :cond_1

    iget-object v0, v0, Ld87/h;->JX:Lc61/ln;

    if-eqz v0, :cond_1

    iget-object v1, v0, Lc61/ln;->JX:Ljava/lang/Integer;

    :cond_1
    sget-byte v0, Lf70/bd;->D:B

    if-eqz v1, :cond_f

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    if-ne v1, v0, :cond_f

    if-eqz p3, :cond_2

    sget-object v0, Lf70/v;->B:Lq14/w;

    invoke-static {p3}, Lf70/v;->B(Ljava/lang/Throwable;)Lcom/anthropic/claude/api/errors/b;

    move-result-object v0

    if-eqz v0, :cond_3

    :cond_2
    const/4 p3, 0x0

    :cond_3
    invoke-virtual {p1}, Lg04/bf;->B()V

    iget-object v8, p1, Lg04/bf;->C:Lf60/db;

    move-object v0, v8

    check-cast v0, Lf62/jc;

    iget-object v0, v0, Lf62/jc;->B:Lg04/f;

    invoke-virtual {v0}, Lg04/f;->C9()Lp83/j;

    move-result-object v0

    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_4
    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_5

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, Lf88/kt;

    if-eqz v1, :cond_4

    invoke-virtual {v5, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_5
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    move-result v6

    const/4 v4, 0x0

    :cond_6
    :goto_2
    if-ge v4, v6, :cond_7

    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    add-int/lit8 v4, v4, 0x1

    move-object v1, v0

    check-cast v1, Lf88/kt;

    iget-object v2, p0, Lf62/dm;->L2:Ld87/b4;

    invoke-static {v2, p2, v1}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->F0(Ld87/b4;Ld87/t;Lf88/kt;)Z

    move-result v1

    if-eqz v1, :cond_6

    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_7
    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v10

    const/4 v4, 0x0

    :cond_8
    :goto_3
    if-ge v4, v10, :cond_c

    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v9

    add-int/lit8 v4, v4, 0x1

    move-object v0, v9

    check-cast v0, Lf88/kt;

    iget-object v0, v0, Lf88/kt;->CK:Ljava/lang/Long;

    if-eqz v0, :cond_b

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v6

    iget-object v0, p0, Lf62/dm;->MD:Ljava/util/HashSet;

    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_8

    iget-object v0, p0, Lf62/dm;->MF:Lf62/cl;

    if-eqz v0, :cond_9

    invoke-virtual {v0}, Lf62/cl;->B39()J

    move-result-wide v0

    cmp-long v0, v0, v6

    if-eqz v0, :cond_8

    :cond_9
    iget-object v0, p0, Lf62/dm;->L2:Ld87/b4;

    invoke-virtual {v0, v6, v7}, Ld87/b4;->Q(J)Ld87/t;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_a

    invoke-virtual {v0}, Ld87/t;->H()Ld87/r;

    move-result-object v1

    :cond_a
    if-nez v1, :cond_8

    invoke-virtual {v5, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_b
    const-string v0, "Required value was null."

    invoke-static {v0}, Lp99/d;->Q(Ljava/lang/String;)V

    return-void

    :cond_c
    new-instance v6, Ljava/util/HashSet;

    invoke-direct {v6}, Ljava/util/HashSet;-><init>()V

    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    move-result v7

    const/4 v4, 0x0

    :goto_4
    if-ge v4, v7, :cond_d

    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    add-int/lit8 v4, v4, 0x1

    check-cast v0, Lf88/kt;

    iget-object v0, v0, Lf88/kt;->CG:Lf88/k3;

    iget-object v0, v0, Lf88/k3;->B:Ljava/lang/String;

    invoke-static {v0, v6}, Ld54/ss;->B0(Ljava/lang/String;Ljava/util/HashSet;)V

    goto :goto_4

    :cond_d
    new-instance v0, Lcom/anthropic/claude/conversation/bardhub/SendGivenUpBehindAnotherSend;

    invoke-direct {v0, p3}, Lcom/anthropic/claude/conversation/bardhub/SendGivenUpBehindAnotherSend;-><init>(Ljava/lang/Throwable;)V

    invoke-virtual {p2}, Ld87/t;->W()J

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    new-instance v2, Le52/g5;

    const/4 v4, 0x2

    invoke-direct {v2, v6, v4}, Le52/g5;-><init>(Ljava/util/HashSet;B)V

    invoke-static {p0, p1, v0, v1, v2}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->B9(Lf62/dm;Lg04/bf;Ljava/lang/Exception;Ljava/lang/Long;Lp69/g;)I

    move-result v5

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v6

    const/4 v4, 0x0

    :goto_5
    if-ge v4, v6, :cond_e

    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    add-int/lit8 v4, v4, 0x1

    check-cast v0, Lf88/kt;

    invoke-virtual {p1}, Lg04/bf;->B()V

    move-object v1, v8

    check-cast v1, Lg04/h;

    iget-object v0, v0, Lf88/kt;->CG:Lf88/k3;

    iget-object v0, v0, Lf88/k3;->B:Ljava/lang/String;

    const/4 v2, 0x1

    invoke-static {v1, v0, v2}, Lf89/p;->CP(Lg04/h;Ljava/lang/String;Z)V

    goto :goto_5

    :cond_e
    if-lez v5, :cond_f

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    new-instance v3, Lg59/b2;

    const-string v1, "sends"

    invoke-direct {v3, v1, v0}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p2}, Ld87/t;->W()J

    move-result-wide p2

    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    new-instance v1, Lg59/b2;

    const-string v2, "behind"

    invoke-direct {v1, v2, v0}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    filled-new-array {v3, v1}, [Lg59/b2;

    move-result-object v0

    const-string v1, "hub sends given up behind a pick of Plan that did not apply"

    invoke-virtual {p0, v1, v0}, Lf62/dm;->F9(Ljava/lang/String;[Lg59/b2;)V

    :cond_f
    return-void
.end method

.method public static final BP(Lf62/dm;Lg04/bf;Ljava/util/Set;)V
    .locals 48

    move-object/from16 v8, p0

    iget-object v11, v8, Lf62/dm;->L2:Ld87/b4;

    iget-object v0, v11, Ld87/b4;->K:Lj4/x;

    iget-object v1, v11, Ld87/b4;->K:Lj4/x;

    move-object/from16 v44, v1

    invoke-static {v0}, Lj4/z;->G(Lj4/x;)Lj4/b7;

    move-result-object v0

    iget-object v0, v0, Lj4/b7;->D:Li5/c;

    new-instance v46, Ljava/util/ArrayList;

    invoke-direct/range {v46 .. v46}, Ljava/util/ArrayList;-><init>()V

    const/4 v7, 0x0

    invoke-virtual {v0, v7}, Lp52/h;->listIterator(I)Ljava/util/ListIterator;

    move-result-object v16

    :cond_0
    :goto_0
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v0, v3

    check-cast v0, Ld87/b2;

    if-eqz p2, :cond_1

    invoke-virtual {v0}, Ld87/b2;->B39()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    move-object/from16 v1, p2

    invoke-interface {v1, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    :cond_1
    move-object/from16 v0, v46

    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_2
    invoke-virtual/range {v46 .. v46}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_35

    invoke-virtual/range {v46 .. v46}, Ljava/util/ArrayList;->size()I

    move-result v45

    const/16 v47, 0x0

    :goto_1
    move/from16 v0, v47

    move/from16 v1, v45

    if-ge v0, v1, :cond_35

    move-object/from16 v1, v46

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v42

    add-int/lit8 v47, v0, 0x1

    check-cast v42, Ld87/b2;

    invoke-virtual/range {v42 .. v42}, Ld87/b2;->B39()J

    move-result-wide v0

    invoke-virtual {v11, v0, v1}, Ld87/b4;->Q(J)Ld87/t;

    move-result-object v13

    if-eqz v13, :cond_34

    new-instance v12, Lcom/anthropic/claude/conversation/bardhub/HubMutationRejectedException;

    invoke-virtual/range {v42 .. v42}, Ld87/b2;->B38()Lc61/cb8;

    move-result-object v0

    invoke-direct {v12, v0}, Lcom/anthropic/claude/conversation/bardhub/HubMutationRejectedException;-><init>(Lc61/cb8;)V

    invoke-virtual/range {p1 .. p1}, Lg04/bf;->B()V

    move-object/from16 v10, p1

    iget-object v9, v10, Lg04/bf;->C:Lf60/db;

    check-cast v9, Lf62/jc;

    invoke-virtual {v13}, Ld87/t;->M()Ld87/s;

    move-result-object v0

    invoke-static {v0}, Lg04/b;->B1(Ljava/lang/Enum;)Lg59/m;

    move-result-object v0

    const-string v1, "kind"

    invoke-static {v1, v0}, Lg04/b;->BC(Ljava/lang/String;Lg59/m;)Lg59/b2;

    move-result-object v3

    invoke-virtual {v12}, Lcom/anthropic/claude/conversation/bardhub/HubMutationRejectedException;->B()Lc61/cb8;

    move-result-object v0

    invoke-virtual {v0}, Lc61/cb8;->L()Lc61/dt2;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Lc61/dt2;->N()Ljava/lang/String;

    move-result-object v1

    :cond_3
    invoke-static {v1}, Lf93/h;->C6(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_4

    new-instance v1, Lg59/m;

    invoke-direct {v1, v0}, Lg59/m;-><init>(Ljava/lang/String;)V

    :cond_4
    const-string v0, "error_type"

    invoke-static {v0, v1}, Lg04/b;->BC(Ljava/lang/String;Lg59/m;)Lg59/b2;

    move-result-object v4

    invoke-static {v12}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->DZ(Lcom/anthropic/claude/conversation/bardhub/HubMutationRejectedException;)Ld27/b;

    move-result-object v0

    const/4 v1, 0x1

    if-nez v0, :cond_5

    const/4 v1, 0x0

    :cond_5
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    new-instance v1, Lg59/b2;

    const-string v2, "has_copy"

    invoke-direct {v1, v2, v0}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    filled-new-array {v3, v4, v1}, [Lg59/b2;

    move-result-object v0

    const-string v1, "hub mutation refused by the server"

    invoke-virtual {v8, v1, v0}, Lf62/dm;->F9(Ljava/lang/String;[Lg59/b2;)V

    invoke-virtual {v13}, Ld87/t;->M()Ld87/s;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    move-object v0, v8

    move-object v1, v10

    const/4 v4, 0x0

    const/4 v6, 0x1

    packed-switch v2, :pswitch_data_0

    :pswitch_0
    invoke-virtual {v13}, Ld87/t;->W()J

    move-result-wide v2

    new-instance v5, Lf60/dg;

    invoke-static {v12}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->DZ(Lcom/anthropic/claude/conversation/bardhub/HubMutationRejectedException;)Ld27/b;

    move-result-object v9

    if-nez v9, :cond_6

    invoke-static {v12}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->BD(Ljava/lang/Throwable;)Ld27/c;

    move-result-object v9

    :cond_6
    invoke-direct {v5, v9}, Lf60/dg;-><init>(Ld27/d;)V

    invoke-static/range {v0 .. v5}, Lp6/f;->V(Lf62/dm;Lg04/bf;JLd87/m;Lf60/dj;)V

    goto/16 :goto_6

    :pswitch_1
    invoke-virtual {v13}, Ld87/t;->W()J

    move-result-wide v2

    invoke-static {v8, v10, v2, v3}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->F1(Lf62/dm;Lg04/bf;J)V

    invoke-virtual {v13}, Ld87/t;->W()J

    move-result-wide v2

    new-instance v5, Lf60/dg;

    sget-object v9, Lf70/v;->B:Lq14/w;

    invoke-static {v12}, Lf70/v;->BR(Ljava/lang/Throwable;)Ld27/d;

    move-result-object v9

    invoke-direct {v5, v9}, Lf60/dg;-><init>(Ld27/d;)V

    invoke-static/range {v0 .. v5}, Lp6/f;->V(Lf62/dm;Lg04/bf;JLd87/m;Lf60/dj;)V

    invoke-virtual {v13}, Ld87/t;->W()J

    move-result-wide v0

    invoke-static {v8, v10, v0, v1, v12}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->BJ(Lf62/dm;Lg04/bf;JLjava/lang/Throwable;)V

    goto/16 :goto_6

    :pswitch_2
    invoke-virtual {v13}, Ld87/t;->W()J

    move-result-wide v2

    new-instance v4, Lf74/f;

    invoke-static {v12}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->DZ(Lcom/anthropic/claude/conversation/bardhub/HubMutationRejectedException;)Ld27/b;

    move-result-object v5

    if-nez v5, :cond_7

    invoke-static {v12}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->BD(Ljava/lang/Throwable;)Ld27/c;

    move-result-object v5

    :cond_7
    sget-object v9, Lf70/v;->B:Lq14/w;

    invoke-virtual {v12}, Lcom/anthropic/claude/conversation/bardhub/HubMutationRejectedException;->B()Lc61/cb8;

    move-result-object v9

    invoke-static {v9}, Lf70/v;->BQ(Lc61/cb8;)Z

    move-result v9

    invoke-direct {v4, v5, v9}, Lf74/f;-><init>(Ld27/d;Z)V

    new-instance v5, Lg59/m;

    const-string v9, "refused by an error ack"

    invoke-direct {v5, v9}, Lg59/m;-><init>(Ljava/lang/String;)V

    invoke-static/range {v0 .. v5}, Lf07/bv;->X(Lf62/dm;Lg04/bf;JLf74/g;Lg59/m;)V

    goto/16 :goto_6

    :pswitch_3
    invoke-virtual {v13}, Ld87/t;->W()J

    move-result-wide v2

    new-instance v5, Lf60/dg;

    invoke-static {v12}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->DZ(Lcom/anthropic/claude/conversation/bardhub/HubMutationRejectedException;)Ld27/b;

    move-result-object v9

    if-nez v9, :cond_8

    invoke-static {v12}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->BD(Ljava/lang/Throwable;)Ld27/c;

    move-result-object v9

    :cond_8
    invoke-direct {v5, v9}, Lf60/dg;-><init>(Ld27/d;)V

    invoke-static/range {v0 .. v5}, Lp6/f;->V(Lf62/dm;Lg04/bf;JLd87/m;Lf60/dj;)V

    goto/16 :goto_6

    :pswitch_4
    new-instance v3, Lf62/dq;

    new-instance v4, Lf60/dk;

    invoke-static {v12}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->DZ(Lcom/anthropic/claude/conversation/bardhub/HubMutationRejectedException;)Ld27/b;

    move-result-object v0

    if-nez v0, :cond_9

    invoke-static {v12}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->BD(Ljava/lang/Throwable;)Ld27/c;

    move-result-object v0

    :cond_9
    invoke-direct {v4, v0}, Lf60/dk;-><init>(Ld27/d;)V

    invoke-direct {v3, v4}, Lf62/dq;-><init>(Lf60/f6;)V

    invoke-virtual {v10, v3}, Lg04/bf;->D(Lg04/b6;)V

    invoke-static {v10, v13}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->J(Lg04/bf;Ld87/t;)V

    goto/16 :goto_6

    :pswitch_5
    invoke-virtual/range {p1 .. p1}, Lg04/bf;->B()V

    invoke-virtual {v13}, Ld87/t;->G()Ld87/q;

    move-result-object v0

    invoke-virtual {v0}, Ld87/q;->C()Ld87/p;

    move-result-object v16

    if-eqz v16, :cond_13

    invoke-virtual/range {v16 .. v16}, Ld87/p;->getId()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v13}, Ld87/t;->W()J

    move-result-wide v0

    invoke-static {v8, v0, v1, v3}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->L(Lf62/dm;JLjava/lang/String;)Z

    move-result v17

    if-eqz v17, :cond_a

    sget-object v4, Lf75/h;->B:Lc72/bt;

    goto :goto_2

    :cond_a
    invoke-virtual {v12}, Lcom/anthropic/claude/conversation/bardhub/HubMutationRejectedException;->C()Lf63/m;

    move-result-object v0

    if-eqz v0, :cond_b

    invoke-virtual/range {v16 .. v16}, Ld87/p;->B02()Ljava/lang/String;

    move-result-object v1

    invoke-static {v9, v0, v3, v1}, Lf75/h;->K(Lf62/jc;Lf63/m;Ljava/lang/String;Ljava/lang/String;)Lc72/c2;

    move-result-object v4

    goto :goto_2

    :cond_b
    new-instance v4, Lc72/bv;

    const-string v0, "refused"

    const-string v1, "api_error"

    const/16 v2, 0xc

    invoke-direct {v4, v2, v1, v7, v0}, Lc72/bv;-><init>(ILjava/lang/String;ZLjava/lang/String;)V

    :goto_2
    invoke-virtual {v13}, Ld87/t;->W()J

    move-result-wide v0

    invoke-static {v10, v0, v1, v4}, Lf75/h;->D(Lg04/bf;JLc72/c2;)V

    if-nez v17, :cond_33

    invoke-virtual {v12}, Lcom/anthropic/claude/conversation/bardhub/HubMutationRejectedException;->C()Lf63/m;

    move-result-object v0

    if-eqz v0, :cond_c

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    if-eq v0, v6, :cond_12

    :cond_c
    invoke-virtual {v12}, Lcom/anthropic/claude/conversation/bardhub/HubMutationRejectedException;->B()Lc61/cb8;

    move-result-object v0

    invoke-virtual {v0}, Lc61/cb8;->L()Lc61/dt2;

    move-result-object v0

    if-eqz v0, :cond_d

    invoke-virtual {v0}, Lc61/dt2;->M()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_d

    invoke-static {v0}, Lk33/t;->B5(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Lp79/x;->D1(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_e

    :cond_d
    const/4 v4, 0x0

    :cond_e
    new-instance v5, Lf88/jc;

    invoke-virtual {v12}, Lcom/anthropic/claude/conversation/bardhub/HubMutationRejectedException;->C()Lf63/m;

    move-result-object v0

    sget-object v1, Lf63/m;->CG:Lf63/m;

    const/4 v2, 0x1

    if-eq v0, v1, :cond_f

    const/4 v2, 0x0

    :cond_f
    invoke-direct {v5, v4, v2}, Lf88/jc;-><init>(Ljava/lang/String;Z)V

    invoke-static {v12}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->DZ(Lcom/anthropic/claude/conversation/bardhub/HubMutationRejectedException;)Ld27/b;

    move-result-object v4

    if-nez v4, :cond_10

    invoke-static {v12}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->BD(Ljava/lang/Throwable;)Ld27/c;

    move-result-object v4

    invoke-virtual {v9}, Lf62/jc;->CZ()Lf63/h;

    move-result-object v0

    iget-object v0, v0, Lf63/h;->G:Lp83/n;

    new-instance v1, Lk32/cj;

    invoke-direct {v1, v3}, Lk32/cj;-><init>(Ljava/lang/String;)V

    invoke-interface {v0, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_10

    const/4 v4, 0x0

    :cond_10
    invoke-virtual {v13}, Ld87/t;->G()Ld87/q;

    move-result-object v0

    invoke-virtual {v0}, Ld87/q;->D()Z

    move-result v0

    if-nez v0, :cond_11

    const/4 v4, 0x0

    :cond_11
    invoke-virtual {v9}, Lf62/jc;->CZ()Lf63/h;

    move-result-object v0

    invoke-virtual/range {v16 .. v16}, Ld87/p;->B02()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v3, v1, v5, v4}, Lf63/h;->D(Ljava/lang/String;Ljava/lang/String;Lf88/jf;Ld27/d;)Lf63/h;

    move-result-object v0

    invoke-virtual {v9, v0}, Lf62/jc;->G7(Lf63/h;)V

    goto/16 :goto_6

    :cond_12
    invoke-virtual {v9}, Lf62/jc;->CZ()Lf63/h;

    move-result-object v0

    invoke-virtual/range {v16 .. v16}, Ld87/p;->B02()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Lf88/jd;

    invoke-direct {v2}, Lf88/jd;-><init>()V

    invoke-virtual {v0, v3, v1, v2, v7}, Lf63/h;->D(Ljava/lang/String;Ljava/lang/String;Lf88/jf;Ld27/d;)Lf63/h;

    move-result-object v0

    invoke-virtual {v9, v0}, Lf62/jc;->G7(Lf63/h;)V

    goto/16 :goto_6

    :cond_13
    const-string v0, "an answer\'s mutation names the ask it answered"

    invoke-static {v0}, Lp99/d;->Q(Ljava/lang/String;)V

    return-void

    :pswitch_6
    invoke-virtual {v13}, Ld87/t;->G()Ld87/q;

    move-result-object v2

    invoke-virtual {v2}, Ld87/q;->N()Ld87/m;

    move-result-object v4

    if-eqz v4, :cond_33

    invoke-virtual {v13}, Ld87/t;->W()J

    move-result-wide v2

    new-instance v5, Lf60/dg;

    invoke-static {v12}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->DZ(Lcom/anthropic/claude/conversation/bardhub/HubMutationRejectedException;)Ld27/b;

    move-result-object v9

    if-nez v9, :cond_14

    invoke-static {v12}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->BD(Ljava/lang/Throwable;)Ld27/c;

    move-result-object v9

    :cond_14
    invoke-direct {v5, v9}, Lf60/dg;-><init>(Ld27/d;)V

    invoke-static/range {v0 .. v5}, Lp6/f;->V(Lf62/dm;Lg04/bf;JLd87/m;Lf60/dj;)V

    goto/16 :goto_6

    :pswitch_7
    invoke-static {v12}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->DZ(Lcom/anthropic/claude/conversation/bardhub/HubMutationRejectedException;)Ld27/b;

    move-result-object v9

    invoke-virtual {v13}, Ld87/t;->G()Ld87/q;

    move-result-object v2

    invoke-virtual {v2}, Ld87/q;->N()Ld87/m;

    move-result-object v4

    if-eqz v4, :cond_15

    invoke-virtual {v13}, Ld87/t;->W()J

    move-result-wide v2

    new-instance v5, Lf60/dg;

    invoke-direct {v5, v9}, Lf60/dg;-><init>(Ld27/d;)V

    invoke-static/range {v0 .. v5}, Lp6/f;->V(Lf62/dm;Lg04/bf;JLd87/m;Lf60/dj;)V

    :cond_15
    invoke-virtual {v13}, Ld87/t;->W()J

    move-result-wide v0

    new-instance v2, Lf60/dg;

    invoke-direct {v2, v9}, Lf60/dg;-><init>(Ld27/d;)V

    invoke-static {v8, v10, v0, v1, v2}, Lp6/f;->M(Lf62/dm;Lg04/bf;JLf60/dj;)V

    invoke-static {v8, v10, v13, v7}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->BN(Lf62/dm;Lg04/bf;Ld87/t;Ljava/lang/Throwable;)V

    goto/16 :goto_6

    :pswitch_8
    invoke-virtual {v13}, Ld87/t;->W()J

    move-result-wide v0

    invoke-static {v9, v0, v1}, Lf07/bs;->BQ(Lf62/jc;J)Z

    move-result v0

    if-eqz v0, :cond_16

    invoke-static {v10, v12}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->K(Lg04/bf;Lcom/anthropic/claude/conversation/bardhub/HubMutationRejectedException;)V

    goto/16 :goto_6

    :cond_16
    invoke-virtual {v13}, Ld87/t;->W()J

    move-result-wide v0

    iget-object v2, v8, Lf62/dm;->M2:Ljava/util/HashSet;

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-virtual {v2, v0}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_17

    invoke-virtual {v13}, Ld87/t;->W()J

    move-result-wide v0

    invoke-virtual {v8, v10, v0, v1}, Lf62/dm;->G9(Lg04/bf;J)V

    goto/16 :goto_6

    :cond_17
    invoke-virtual {v13}, Ld87/t;->W()J

    move-result-wide v0

    invoke-static {v9, v0, v1}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->DP(Lf62/jc;J)Z

    move-result v0

    if-nez v0, :cond_33

    invoke-virtual {v13}, Ld87/t;->W()J

    move-result-wide v0

    invoke-static {v9, v0, v1}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->D1(Lf62/jc;J)Z

    move-result v0

    if-nez v0, :cond_33

    invoke-static {v10, v12}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->K(Lg04/bf;Lcom/anthropic/claude/conversation/bardhub/HubMutationRejectedException;)V

    goto/16 :goto_6

    :pswitch_9
    invoke-virtual/range {p1 .. p1}, Lg04/bf;->B()V

    iget-object v2, v9, Lf62/jc;->B:Lg04/f;

    invoke-virtual {v2}, Lg04/f;->DW()Lf88/kt;

    move-result-object v2

    if-eqz v2, :cond_18

    invoke-virtual {v13}, Ld87/t;->W()J

    move-result-wide v3

    iget-object v2, v2, Lf88/kt;->CK:Ljava/lang/Long;

    if-eqz v2, :cond_18

    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    move-result-wide v14

    cmp-long v2, v3, v14

    const/16 v22, 0x1

    if-eqz v2, :cond_19

    :cond_18
    const/16 v22, 0x0

    :cond_19
    if-eqz v22, :cond_1a

    invoke-static {v9}, Lg04/b8;->H(Lg04/h;)V

    :cond_1a
    invoke-virtual {v13}, Ld87/t;->W()J

    move-result-wide v2

    invoke-static {v8, v9, v2, v3}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->D2(Lf62/dm;Lf62/jc;J)Lf88/kt;

    move-result-object v3

    const/4 v14, 0x0

    if-eqz v3, :cond_1b

    iget-object v14, v3, Lf88/kt;->CF:Lf88/k3;

    :cond_1b
    if-eqz v3, :cond_1c

    if-eqz v14, :cond_1c

    iget-object v2, v3, Lf88/kt;->KB:Lf88/m0;

    invoke-interface {v2}, Lf88/m0;->isOpen()Z

    move-result v2

    const/16 v17, 0x1

    if-nez v2, :cond_1d

    :cond_1c
    const/16 v17, 0x0

    :cond_1d
    if-eqz v3, :cond_1e

    iget-object v2, v3, Lf88/kt;->KB:Lf88/m0;

    invoke-interface {v2}, Lf88/m0;->isOpen()Z

    move-result v2

    const/16 v19, 0x1

    if-eqz v2, :cond_1f

    :cond_1e
    const/16 v19, 0x0

    :cond_1f
    invoke-virtual {v13}, Ld87/t;->W()J

    move-result-wide v4

    invoke-static {v8, v10, v4, v5}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->F1(Lf62/dm;Lg04/bf;J)V

    iget-object v2, v8, Lf62/dm;->MD:Ljava/util/HashSet;

    invoke-virtual {v13}, Ld87/t;->W()J

    move-result-wide v4

    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v4

    invoke-virtual {v2, v4}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_20

    invoke-virtual {v13}, Ld87/t;->W()J

    move-result-wide v4

    invoke-virtual {v11, v4, v5}, Ld87/b4;->Z(J)Ld87/t;

    move-result-object v2

    if-nez v2, :cond_20

    if-eqz v3, :cond_21

    iget-boolean v2, v3, Lf88/kt;->JZ:Z

    if-ne v2, v6, :cond_21

    :cond_20
    invoke-virtual {v9}, Lf62/jc;->FL()Lf62/k0;

    move-result-object v2

    iget-boolean v4, v2, Lf62/k0;->Z:Z

    if-nez v4, :cond_22

    iget-object v2, v2, Lf62/k0;->F:Lf88/f1;

    if-eqz v2, :cond_22

    :cond_21
    const/4 v4, 0x0

    goto :goto_3

    :cond_22
    const/4 v4, 0x1

    :goto_3
    const-string v2, "version"

    if-eqz v3, :cond_28

    invoke-virtual {v12}, Lcom/anthropic/claude/conversation/bardhub/HubMutationRejectedException;->G()Z

    move-result v5

    if-eqz v5, :cond_28

    if-nez v4, :cond_28

    invoke-virtual {v12}, Lcom/anthropic/claude/conversation/bardhub/HubMutationRejectedException;->D()Z

    move-result v5

    if-nez v5, :cond_28

    invoke-virtual/range {p1 .. p1}, Lg04/bf;->B()V

    invoke-virtual {v13}, Ld87/t;->G()Ld87/q;

    move-result-object v43

    invoke-virtual/range {v43 .. v43}, Ld87/q;->J()Lc61/d46;

    move-result-object v16

    if-eqz v16, :cond_28

    iget-object v5, v3, Lf88/kt;->KB:Lf88/m0;

    invoke-interface {v5}, Lf88/m0;->QZ()Z

    move-result v5

    if-eqz v5, :cond_23

    invoke-virtual {v13}, Ld87/t;->W()J

    move-result-wide v5

    invoke-static {v8, v9, v5, v6}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->DC(Lf62/dm;Lf62/jc;J)Z

    move-result v5

    if-eqz v5, :cond_24

    :cond_23
    const/16 v16, 0x0

    :cond_24
    if-eqz v16, :cond_28

    invoke-virtual {v13}, Ld87/t;->W()J

    move-result-wide v20

    iget-object v5, v11, Ld87/b4;->F:Lh9/cg;

    invoke-virtual {v5}, Lh9/cg;->N()J

    move-result-wide v5

    cmp-long v5, v20, v5

    if-nez v5, :cond_28

    invoke-virtual {v9}, Lf62/jc;->C0()Lf62/t;

    move-result-object v5

    iget-object v5, v5, Lf62/t;->B:Lp83/l;

    invoke-interface {v5}, Ljava/util/Map;->isEmpty()Z

    move-result v5

    if-eqz v5, :cond_28

    iget-object v5, v9, Lf62/jc;->B:Lg04/f;

    invoke-virtual {v5}, Lg04/f;->C9()Lp83/j;

    move-result-object v5

    if-eqz v5, :cond_25

    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    move-result v6

    if-nez v6, :cond_27

    :cond_25
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v18

    :cond_26
    invoke-interface/range {v18 .. v18}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_27

    invoke-interface/range {v18 .. v18}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lf88/kw;

    instance-of v6, v5, Lf88/kt;

    if-eqz v6, :cond_26

    check-cast v5, Lf88/kt;

    iget-object v6, v5, Lf88/kt;->CG:Lf88/k3;

    iget-object v6, v6, Lf88/k3;->B:Ljava/lang/String;

    iget-object v15, v3, Lf88/kt;->CG:Lf88/k3;

    iget-object v15, v15, Lf88/k3;->B:Ljava/lang/String;

    invoke-static {v6, v15}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_26

    iget-object v5, v5, Lf88/kt;->KB:Lf88/m0;

    instance-of v6, v5, Lf88/lt;

    if-nez v6, :cond_28

    invoke-interface {v5}, Lf88/m0;->QZ()Z

    move-result v5

    if-eqz v5, :cond_26

    goto/16 :goto_4

    :cond_27
    iget-boolean v5, v3, Lf88/kt;->K6:Z

    if-nez v5, :cond_28

    invoke-static {v11, v3}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->BQ(Ld87/b4;Lf88/kt;)Z

    move-result v5

    if-nez v5, :cond_28

    invoke-static/range {v44 .. v44}, Lj4/z;->G(Lj4/x;)Lj4/b7;

    move-result-object v5

    iget-object v5, v5, Lj4/b7;->D:Li5/c;

    invoke-virtual {v5}, Lp52/b;->B()I

    move-result v5

    const/4 v6, 0x1

    if-gt v5, v6, :cond_28

    new-instance v14, Lc61/ch6;

    const/4 v15, 0x0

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

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/16 v40, -0x3

    const v41, 0x7ffffff

    invoke-direct/range {v14 .. v41}, Lc61/ch6;-><init>(Lc61/h;Lc61/d46;Lc61/ds2;Lc61/d08;Lc61/c78;Lc61/cw6;Lc61/f30;Lc61/dw6;Lc61/dt0;Lc61/f64;Lc61/dg0;Lc61/bx6;Lc61/b20;Lc61/t8;Lc61/wg;Lc61/bc_;Lc61/bt;Lc61/br;Lc61/c54;Lc61/dr8;Lc61/dc8;Lc61/dh;Lc61/c70;Lc61/sq;Lc61/mj;II)V

    invoke-virtual {v13}, Ld87/t;->L()Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v21

    invoke-virtual/range {v43 .. v43}, Ld87/q;->F()Z

    move-result v22

    move-object/from16 v17, p0

    move-object/from16 v18, p1

    move-object/from16 v19, v14

    const-wide/16 v25, 0x0

    const/16 v28, 0x7ac

    invoke-static/range {v17 .. v28}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->B5(Lf62/dm;Lg04/bf;Lc61/ch6;Ljava/lang/Long;Ljava/lang/Boolean;ZZZJZI)Ld87/t;

    move-result-object v0

    invoke-virtual {v0}, Ld87/t;->W()J

    move-result-wide v14

    move-object/from16 v28, v43

    const/16 v39, 0x5ff

    invoke-static/range {v28 .. v39}, Ld87/q;->B(Ld87/q;Ld87/m;Ld87/p;Ld87/b3;ZLjava/util/Map;Lc61/cl9;Ljava/lang/String;ZLc61/d46;ZI)Ld87/q;

    move-result-object v0

    invoke-virtual {v11, v14, v15, v0}, Ld87/b4;->B2(JLd87/q;)V

    invoke-virtual {v13}, Ld87/t;->W()J

    move-result-wide v0

    const/16 v39, 0x5fe

    invoke-static/range {v28 .. v39}, Ld87/q;->B(Ld87/q;Ld87/m;Ld87/p;Ld87/b3;ZLjava/util/Map;Lc61/cl9;Ljava/lang/String;ZLc61/d46;ZI)Ld87/q;

    move-result-object v3

    invoke-virtual {v11, v0, v1, v3}, Ld87/b4;->B2(JLd87/q;)V

    invoke-virtual {v13}, Ld87/t;->W()J

    move-result-wide v0

    invoke-static {v9, v0, v1, v14, v15}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->CN(Lf62/jc;JJ)V

    iget-object v0, v8, Lf62/dm;->MC:Ljava/util/HashMap;

    invoke-virtual/range {v16 .. v16}, Lc61/d46;->T()Ljava/lang/String;

    move-result-object v1

    new-instance v3, Lf62/cp;

    invoke-direct {v3, v14, v15}, Lf62/cp;-><init>(J)V

    invoke-virtual {v0, v1, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v9, v7}, Lf62/jc;->G5(Lcom/anthropic/claude/api/errors/b;)V

    invoke-virtual {v13}, Ld87/t;->W()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    new-instance v1, Lg59/b2;

    invoke-direct {v1, v2, v0}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {v14, v15}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    new-instance v2, Lg59/b2;

    const-string v3, "as"

    invoke-direct {v2, v3, v0}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    filled-new-array {v1, v2}, [Lg59/b2;

    move-result-object v0

    const-string v1, "hub send refused as retryable; sent again once"

    invoke-virtual {v8, v1, v0}, Lf62/dm;->F9(Ljava/lang/String;[Lg59/b2;)V

    goto/16 :goto_6

    :cond_28
    :goto_4
    if-eqz v17, :cond_2b

    iget-object v5, v3, Lf88/kt;->KB:Lf88/m0;

    sget-object v6, Lf88/lv;->CH:Lf88/lv;

    invoke-static {v5, v6}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_2b

    invoke-virtual {v12}, Lcom/anthropic/claude/conversation/bardhub/HubMutationRejectedException;->H()Z

    move-result v5

    if-eqz v5, :cond_2b

    invoke-virtual/range {p1 .. p1}, Lg04/bf;->B()V

    iget-object v4, v10, Lg04/bf;->F:Lg04/b3;

    invoke-static {v9, v3, v4}, Lf89/p;->D0(Lg04/h;Lf88/kt;Lg04/b3;)V

    iget-object v3, v14, Lf88/k3;->B:Ljava/lang/String;

    invoke-static {v8, v3}, Lf76/bj;->B3(Lf62/dm;Ljava/lang/String;)Lc61/c68;

    move-result-object v3

    if-eqz v3, :cond_2a

    invoke-virtual {v3}, Lc61/c68;->BB()Lc61/c67;

    move-result-object v4

    sget-object v5, Lc61/c67;->CJ:Lc61/c67;

    if-eq v4, v5, :cond_29

    const/4 v3, 0x0

    :cond_29
    if-eqz v3, :cond_2a

    invoke-virtual/range {p1 .. p1}, Lg04/bf;->B()V

    iget-object v4, v9, Lf62/jc;->R:Lj4/b1;

    invoke-virtual {v3}, Lc61/c68;->W()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v4, v3}, Lj4/b1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    if-nez v5, :cond_2a

    new-instance v5, Lf62/kh;

    invoke-direct {v5, v7, v7}, Lf62/kh;-><init>(Ljava/lang/Long;Z)V

    invoke-virtual {v4, v3, v5}, Lj4/b1;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_2a
    iget-object v3, v14, Lf88/k3;->B:Ljava/lang/String;

    const/4 v4, 0x1

    invoke-static {v8, v10, v3, v4}, Lf07/bs;->B7(Lf62/dm;Lg04/bf;Ljava/lang/String;Z)V

    invoke-virtual {v13}, Ld87/t;->W()J

    move-result-wide v3

    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v3

    new-instance v4, Lg59/b2;

    invoke-direct {v4, v2, v3}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    filled-new-array {v4}, [Lg59/b2;

    move-result-object v2

    const-string v3, "hub send taken back on another device: withdrawn"

    invoke-virtual {v8, v3, v2}, Lf62/dm;->F9(Ljava/lang/String;[Lg59/b2;)V

    goto :goto_5

    :cond_2b
    if-eqz v17, :cond_2c

    invoke-virtual {v3}, Lf88/kt;->D()Ljava/lang/String;

    move-result-object v2

    xor-int/lit8 v3, v4, 0x1

    invoke-static {v12, v2, v4, v3}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->D(Ljava/lang/Throwable;Ljava/lang/String;ZZ)Lf60/d4;

    move-result-object v2

    invoke-static {v8, v10, v2, v7}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->BB(Lf62/dm;Lg04/bf;Lf60/d8;Ljava/lang/String;)V

    goto :goto_5

    :cond_2c
    if-nez v19, :cond_32

    if-nez v22, :cond_2d

    invoke-static {v9}, Lf62/jd;->G(Lf62/jc;)Z

    move-result v2

    const/4 v5, 0x1

    if-nez v2, :cond_2e

    :cond_2d
    const/4 v5, 0x0

    :cond_2e
    if-eqz v3, :cond_2f

    if-nez v5, :cond_2f

    invoke-virtual {v3}, Lf88/kt;->D()Ljava/lang/String;

    move-result-object v2

    xor-int/lit8 v6, v4, 0x1

    invoke-static {v12, v2, v4, v6}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->D(Ljava/lang/Throwable;Ljava/lang/String;ZZ)Lf60/d4;

    move-result-object v2

    invoke-static {v8, v10, v2, v7}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->BB(Lf62/dm;Lg04/bf;Lf60/d8;Ljava/lang/String;)V

    :cond_2f
    if-eqz v3, :cond_31

    invoke-virtual {v3}, Lf88/kt;->F()Ljava/lang/String;

    move-result-object v2

    iget-object v3, v3, Lf88/kt;->CG:Lf88/k3;

    const/4 v4, 0x0

    if-eqz v2, :cond_30

    new-instance v4, Lk32/d5;

    invoke-direct {v4, v2}, Lk32/d5;-><init>(Ljava/lang/String;)V

    :cond_30
    iget-object v2, v3, Lf88/k3;->B:Ljava/lang/String;

    new-instance v6, Lk32/d5;

    invoke-direct {v6, v2}, Lk32/d5;-><init>(Ljava/lang/String;)V

    filled-new-array {v4, v6}, [Lk32/d5;

    move-result-object v2

    invoke-static {v2}, Lp52/bs;->BD([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v2

    invoke-static {v9, v2}, Lf04/ds;->D0(Lg04/h;Ljava/util/Set;)V

    sget-object v2, Lf88/kr;->CH:Lf88/kr;

    iget-object v3, v3, Lf88/k3;->B:Ljava/lang/String;

    invoke-static {v9, v2, v3}, Lf89/p;->CR(Lg04/h;Lf88/ks;Ljava/lang/String;)V

    :cond_31
    if-eqz v5, :cond_32

    invoke-static {v10, v12}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->K(Lg04/bf;Lcom/anthropic/claude/conversation/bardhub/HubMutationRejectedException;)V

    :cond_32
    :goto_5
    invoke-static {v8, v10, v13}, Lp6/f;->BW(Lf62/dm;Lg04/bf;Ld87/t;)Z

    move-result v2

    if-nez v2, :cond_33

    invoke-virtual {v13}, Ld87/t;->G()Ld87/q;

    move-result-object v2

    invoke-virtual {v2}, Ld87/q;->N()Ld87/m;

    move-result-object v4

    if-eqz v4, :cond_33

    invoke-virtual {v13}, Ld87/t;->W()J

    move-result-wide v2

    new-instance v5, Lf60/dg;

    invoke-direct {v5, v7}, Lf60/dg;-><init>(Ld27/d;)V

    invoke-static/range {v0 .. v5}, Lp6/f;->V(Lf62/dm;Lg04/bf;JLd87/m;Lf60/dj;)V

    :cond_33
    :goto_6
    :pswitch_a
    invoke-static/range {v42 .. v42}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, Lp52/b2;->DZ(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v0

    check-cast v0, Ljava/util/Collection;

    move-object/from16 v1, v44

    invoke-virtual {v1, v0}, Lj4/x;->removeAll(Ljava/util/Collection;)Z

    goto/16 :goto_1

    :cond_34
    const-string v0, "a refused version has no pending mutation"

    invoke-static {v0}, Lp99/d;->Q(Ljava/lang/String;)V

    :cond_35
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_9
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_7
        :pswitch_6
        :pswitch_7
        :pswitch_5
        :pswitch_a
        :pswitch_a
        :pswitch_4
        :pswitch_6
        :pswitch_3
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_2
        :pswitch_2
        :pswitch_a
        :pswitch_0
        :pswitch_1
    .end packed-switch
.end method

.method public static final BQ(Ld87/b4;Lf88/kt;)Z
    .locals 4

    invoke-virtual {p0}, Ld87/b4;->K()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_3

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ld87/t;

    invoke-virtual {v2}, Ld87/t;->G()Ld87/q;

    move-result-object v0

    invoke-virtual {v0}, Ld87/q;->N()Ld87/m;

    move-result-object v0

    instance-of v1, v0, Ld87/h;

    if-eqz v1, :cond_1

    check-cast v0, Ld87/h;

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    const/4 v1, 0x0

    if-eqz v0, :cond_2

    iget-object v0, v0, Ld87/h;->JX:Lc61/ln;

    if-eqz v0, :cond_2

    iget-object v1, v0, Lc61/ln;->JX:Ljava/lang/Integer;

    :cond_2
    sget-byte v0, Lf70/bd;->D:B

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    if-ne v1, v0, :cond_0

    invoke-virtual {v2}, Ld87/t;->Z()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-static {p0, v2, p1}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->F0(Ld87/b4;Ld87/t;Lf88/kt;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_3
    const/4 v0, 0x0

    return v0
.end method

.method public static final BR(Lf62/dm;Lf62/jc;Ld87/t;)Z
    .locals 2

    if-eqz p2, :cond_1

    invoke-virtual {p2}, Ld87/t;->W()J

    move-result-wide v0

    invoke-static {p0, p1, v0, v1}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->D2(Lf62/dm;Lf62/jc;J)Lf88/kt;

    move-result-object p0

    if-eqz p0, :cond_1

    iget-object p1, p1, Lf62/jc;->B:Lg04/f;

    invoke-virtual {p1}, Lg04/f;->BC()Lp83/l;

    move-result-object v0

    iget-object v1, p0, Lf88/kt;->CG:Lf88/k3;

    iget-object v1, v1, Lf88/k3;->B:Ljava/lang/String;

    invoke-static {v0, v1}, Ld98/fq;->H(Lp83/l;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lf88/tp;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lf88/tp;->D()Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    :cond_0
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v1, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    return v0

    :cond_1
    const/4 v0, 0x0

    return v0
.end method

.method public static final BS(Lf62/dm;Lf88/tp;)Ljava/util/LinkedHashSet;
    .locals 4

    invoke-virtual {p1}, Lf88/tp;->F()Lf88/k7;

    move-result-object p1

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Lf88/k7;->FJ()Ljava/lang/String;

    move-result-object v0

    :cond_0
    invoke-static {v0}, Lp52/bs;->BC(Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v2

    move-object v0, v2

    check-cast v0, Ljava/lang/Iterable;

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_1
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-static {p0, v0}, Lf76/bj;->B3(Lf62/dm;Ljava/lang/String;)Lc61/c68;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Lc61/c68;->W()Ljava/lang/String;

    move-result-object v1

    :cond_2
    if-eqz v1, :cond_1

    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_3
    invoke-static {v2, p1}, Lp52/bs;->B8(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/LinkedHashSet;

    move-result-object v0

    return-object v0
.end method

.method public static final BT(Lf62/dm;Lf62/jc;Lf60/jn;Lf60/hb;)Lc61/d46;
    .locals 34

    move-object/from16 v6, p0

    iget-object v8, v6, Lf62/dm;->CJ:Lf62/h3;

    invoke-virtual/range {p1 .. p1}, Lf62/jc;->BM()Ljava/lang/String;

    move-result-object v4

    invoke-static/range {p2 .. p2}, Lf04/fx;->BD(Lf60/jn;)Lf60/g5;

    move-result-object v16

    const/4 v2, 0x0

    if-eqz v16, :cond_3

    invoke-virtual/range {p1 .. p1}, Lf62/jc;->BR()Lk32/fc;

    move-result-object v3

    invoke-interface/range {p2 .. p2}, Lf60/jn;->N()Lf60/h6;

    move-result-object v0

    invoke-virtual {v0}, Lf60/h6;->B47()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v3, 0x0

    :cond_0
    new-instance v0, Lk32/fc;

    invoke-virtual/range {v16 .. v16}, Lf60/g5;->C()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Lk32/fc;-><init>(Ljava/lang/String;)V

    invoke-static {v3, v0}, Lk26/h;->R(Lk32/fc;Lk32/fc;)Lk32/fc;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    iget-object v1, v0, Lk32/fc;->B:Ljava/lang/String;

    :cond_1
    const/4 v0, 0x0

    if-eqz v1, :cond_2

    invoke-static {v1}, Lk32/bs;->B(Ljava/lang/String;)Lk32/bs;

    move-result-object v0

    :cond_2
    if-eqz v0, :cond_3

    invoke-virtual {v0}, Lk32/bs;->F()Ljava/lang/String;

    move-result-object v2

    :cond_3
    move-object/from16 v0, p2

    move-object/from16 v1, p3

    invoke-static {v0, v1, v4, v2}, Lf70/b5;->M(Lf60/jn;Lf60/hb;Ljava/lang/String;Ljava/lang/String;)Lc61/d46;

    move-result-object v1

    invoke-static/range {p2 .. p2}, Lf04/fx;->BD(Lf60/jn;)Lf60/g5;

    move-result-object v0

    const/4 v4, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    if-eqz v0, :cond_7

    invoke-interface/range {p2 .. p2}, Lf60/jn;->N()Lf60/h6;

    move-result-object v0

    invoke-virtual {v0}, Lf60/h6;->B44()Ljava/lang/String;

    move-result-object v3

    invoke-interface/range {p2 .. p2}, Lf60/jn;->N()Lf60/h6;

    move-result-object v0

    invoke-virtual {v0}, Lf60/h6;->NR()Ljava/lang/String;

    move-result-object v4

    sget-object v11, Lf60/j0;->CH:Lf60/j0;

    move-object v10, v11

    if-eqz v3, :cond_4

    new-instance v10, Lf60/hz;

    new-instance v0, Lk32/fh;

    invoke-direct {v0, v3}, Lk32/fh;-><init>(Ljava/lang/String;)V

    invoke-direct {v10, v0}, Lf60/hz;-><init>(Ljava/lang/Object;)V

    :cond_4
    if-eqz v4, :cond_5

    new-instance v11, Lf60/hz;

    new-instance v0, Lk32/ff;

    invoke-direct {v0, v4}, Lk32/ff;-><init>(Ljava/lang/String;)V

    invoke-direct {v11, v0}, Lf60/hz;-><init>(Ljava/lang/Object;)V

    :cond_5
    new-instance v9, Lf60/k0;

    const/16 v18, 0x0

    const/16 v19, 0x3fc

    invoke-direct/range {v9 .. v19}, Lf60/k0;-><init>(Lf60/j1;Lf60/j1;Lf60/j1;Lf60/j1;Lf88/kx;Ljava/lang/Boolean;Ljava/util/Map;Ljava/util/List;ZI)V

    sget-boolean v0, Lf70/bd;->B:Z

    invoke-interface/range {p2 .. p2}, Lf60/jn;->N()Lf60/h6;

    move-result-object v0

    invoke-virtual {v0}, Lf60/h6;->B42()Z

    move-result v0

    if-eqz v0, :cond_6

    new-instance v11, Lf60/hz;

    const-string v0, "advanced"

    invoke-static {v0}, Lk32/dt;->B(Ljava/lang/String;)Lk32/dt;

    move-result-object v0

    invoke-direct {v11, v0}, Lf60/hz;-><init>(Ljava/lang/Object;)V

    const/4 v10, 0x0

    const/16 v18, 0x3fb

    invoke-static/range {v9 .. v18}, Lf60/k0;->B(Lf60/k0;Lf60/j1;Lf60/hz;Lf60/j1;Lf88/kx;Ljava/lang/Boolean;Ljava/util/Map;ZZI)Lf60/k0;

    move-result-object v9

    :cond_6
    invoke-static {v9}, Lf70/bd;->H(Lf60/k0;)Lc61/ln;

    move-result-object v4

    :cond_7
    invoke-interface/range {p2 .. p2}, Lf60/jn;->N()Lf60/h6;

    move-result-object v0

    invoke-virtual {v0}, Lf60/h6;->B40()Lf60/gd;

    move-result-object v0

    const/4 v5, 0x0

    if-eqz v0, :cond_9

    invoke-virtual {v0}, Lf60/gd;->HL()Z

    move-result v2

    if-nez v2, :cond_8

    const/4 v0, 0x0

    :cond_8
    if-eqz v0, :cond_9

    invoke-virtual {v0}, Lf60/gd;->B38()Lf88/kx;

    move-result-object v5

    :cond_9
    iget-object v0, v6, Lf62/dm;->L2:Ld87/b4;

    move-object/from16 v6, p1

    invoke-static {v6, v0}, Lp6/f;->CP(Lf62/jc;Ld87/b4;)Lc61/ln;

    move-result-object v0

    invoke-static {v6, v0}, Lp6/f;->CS(Lf62/jc;Lc61/ln;)Lc61/ln;

    move-result-object v3

    if-eqz v4, :cond_a

    invoke-static {v3, v4}, Lq33/k;->Q(Lc61/ln;Lc61/ln;)Lc61/ln;

    move-result-object v3

    :cond_a
    sget-object v0, Lf88/kx;->CG:Lf88/kx;

    if-ne v5, v0, :cond_b

    if-eqz v3, :cond_b

    iget-object v0, v3, Lc61/ln;->JX:Ljava/lang/Integer;

    sget-byte v2, Lf70/bd;->C:B

    if-eqz v0, :cond_b

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-eq v0, v2, :cond_d

    :cond_b
    sget-boolean v0, Lf70/bd;->B:Z

    const/4 v0, 0x0

    if-eqz v3, :cond_c

    iget-object v0, v3, Lc61/ln;->JX:Ljava/lang/Integer;

    :cond_c
    invoke-static {v0}, Lf70/bd;->B(Ljava/lang/Integer;)Z

    move-result v0

    if-eqz v0, :cond_f

    :cond_d
    if-eqz v3, :cond_e

    invoke-static {v3}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->F7(Lc61/ln;)Lc61/ln;

    move-result-object v3

    goto :goto_0

    :cond_e
    const/4 v3, 0x0

    :cond_f
    :goto_0
    const/4 v2, 0x0

    const/4 v7, 0x0

    if-eqz v3, :cond_10

    new-instance v7, Lc61/f30;

    const/16 v0, 0x3e

    invoke-direct {v7, v3, v12, v0}, Lc61/f30;-><init>(Lc61/ln;Ljava/lang/Boolean;I)V

    :cond_10
    iget-boolean v0, v6, Lf62/jc;->F:Z

    const/16 v18, 0x0

    if-eqz v0, :cond_14

    invoke-virtual/range {p1 .. p1}, Lf62/jc;->FL()Lf62/k0;

    move-result-object v0

    iget-object v0, v0, Lf62/k0;->K:Lf88/f1;

    if-nez v0, :cond_14

    invoke-virtual/range {p1 .. p1}, Lf62/jc;->CX()Lf88/l6;

    move-result-object v3

    sget-object v4, Lf88/l4;->CH:Lf88/l4;

    if-nez v3, :cond_11

    invoke-interface/range {p2 .. p2}, Lf60/jn;->N()Lf60/h6;

    move-result-object v0

    invoke-virtual {v0}, Lf60/h6;->B40()Lf60/gd;

    move-result-object v0

    move-object v3, v4

    if-eqz v0, :cond_11

    new-instance v3, Lf88/l3;

    invoke-virtual {v0}, Lf60/gd;->B38()Lf88/kx;

    move-result-object v0

    invoke-direct {v3, v0}, Lf88/l3;-><init>(Lf88/kx;)V

    :cond_11
    instance-of v0, v3, Lf88/l3;

    if-eqz v0, :cond_12

    check-cast v3, Lf88/l3;

    iget-object v0, v3, Lf88/l3;->CF:Lf88/kx;

    invoke-static {v0}, Lf70/bd;->D(Lf88/kx;)Lc61/cj0;

    move-result-object v18

    goto :goto_1

    :cond_12
    sget-object v0, Lf88/l2;->CH:Lf88/l2;

    invoke-virtual {v3, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_13

    invoke-virtual {v3, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_13

    sget-object v0, Lf88/l5;->CH:Lf88/l5;

    invoke-virtual {v3, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_13

    invoke-static {}, Lo80/k;->X()V

    return-object v12

    :cond_13
    sget-object v18, Lc61/cj0;->CH:Lc61/cj0;

    :cond_14
    :goto_1
    iget-object v0, v8, Lf62/h3;->H:Le92/bb;

    invoke-virtual {v0}, Le92/bb;->invoke()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/String;

    iget-object v0, v8, Lf62/h3;->J:Ld17/b;

    iget-object v0, v0, Ld17/b;->CG:Lg30/h;

    invoke-static {v0}, Lf07/bs;->C0(Lg30/h;)Ljava/lang/String;

    move-result-object v10

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v8, 0x0

    const/4 v11, 0x0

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

    const/16 v32, -0x1881

    const v33, 0x7ffffff7

    invoke-static/range {v1 .. v33}, Lc61/d46;->L(Lc61/d46;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lc61/bw8;Lc61/f30;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/List;Lc61/fc;Ljava/util/List;Lc61/z8;Lc61/qs;Ljava/lang/String;Lc61/cj0;Ljava/util/List;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Lc61/d48;Ljava/lang/Boolean;Ljava/util/ArrayList;Lc61/ch2;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/String;Ljava/util/List;II)Lc61/d46;

    move-result-object v0

    invoke-virtual/range {p1 .. p1}, Lf62/jc;->DR()Lf60/gq;

    move-result-object v1

    if-eqz v1, :cond_17

    invoke-virtual/range {p0 .. p1}, Lf62/dm;->DN(Lf62/jc;)Z

    move-result v7

    if-nez v7, :cond_15

    const/4 v1, 0x0

    :cond_15
    if-eqz v1, :cond_17

    invoke-virtual {v1}, Lf60/gq;->B38()Ljava/lang/String;

    move-result-object v7

    if-nez v7, :cond_16

    const/4 v7, 0x0

    :cond_16
    const/4 v1, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/16 v18, 0x0

    const/16 v31, -0x101

    const v32, 0x7fffffff

    invoke-static/range {v0 .. v32}, Lc61/d46;->L(Lc61/d46;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lc61/bw8;Lc61/f30;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/List;Lc61/fc;Ljava/util/List;Lc61/z8;Lc61/qs;Ljava/lang/String;Lc61/cj0;Ljava/util/List;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Lc61/d48;Ljava/lang/Boolean;Ljava/util/ArrayList;Lc61/ch2;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/String;Ljava/util/List;II)Lc61/d46;

    move-result-object v0

    return-object v0

    :cond_17
    return-object v0
.end method

.method public static final BV(Lf62/dm;J)Z
    .locals 2

    iget-object p0, p0, Lf62/dm;->L2:Ld87/b4;

    iget-object v0, p0, Ld87/b4;->G:Lh9/cg;

    invoke-virtual {v0}, Lh9/cg;->N()J

    move-result-wide v0

    cmp-long v0, v0, p1

    const/4 v1, 0x1

    if-gez v0, :cond_1

    invoke-virtual {p0, p1, p2}, Ld87/b4;->N(J)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0, p1, p2}, Ld87/b4;->Q(J)Ld87/t;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ld87/t;->Z()Z

    move-result v0

    if-eq v0, v1, :cond_1

    :cond_0
    const/4 v0, 0x0

    return v0

    :cond_1
    return v1
.end method

.method public static final BW(Lf62/dm;Lf62/jc;Lf88/kt;)Z
    .locals 2

    iget-boolean v0, p2, Lf88/kt;->CP:Z

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Lf62/jc;->FL()Lf62/k0;

    move-result-object p1

    iget-object v0, p1, Lf62/k0;->F:Lf88/f1;

    if-eqz v0, :cond_0

    iget-object v0, v0, Lf88/f1;->B2:Lf88/m3;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lf88/m3;->BJ()Z

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    iget-object p2, p2, Lf88/kt;->CF:Lf88/k3;

    if-eqz p2, :cond_0

    iget-object v0, p2, Lf88/k3;->B:Ljava/lang/String;

    invoke-static {p0, v0}, Lf76/bj;->B3(Lf62/dm;Ljava/lang/String;)Lc61/c68;

    move-result-object v0

    if-nez v0, :cond_0

    return v1

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public static final BX(Lf62/dm;Lf62/jc;Lf88/kt;J)V
    .locals 3

    iget-object p0, p0, Lf62/dm;->MD:Ljava/util/HashSet;

    iget-object v0, p2, Lf88/kt;->CK:Ljava/lang/Long;

    invoke-static {p0, v0}, Lp52/b2;->BQ(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p2, Lf88/kt;->CF:Lf88/k3;

    const/4 v2, 0x0

    if-eqz v0, :cond_0

    new-instance v2, Lf62/j8;

    iget-object v0, v0, Lf88/k3;->B:Ljava/lang/String;

    iget-object p2, p2, Lf88/kt;->CG:Lf88/k3;

    iget-object v1, p2, Lf88/k3;->B:Ljava/lang/String;

    invoke-direct {v2, v0, v1, p3, p4}, Lf62/j8;-><init>(Ljava/lang/String;Ljava/lang/String;J)V

    :cond_0
    iget-object p1, p1, Lf62/jc;->S:Lh9/cj;

    invoke-virtual {p1, v2}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    :cond_1
    return-void
.end method

.method public static final BZ(Lf62/dm;Lc61/ch6;)Ld87/s;
    .locals 2

    iget-object v0, p1, Lc61/ch6;->CK:Lc61/h;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lc61/h;->N()Lc61/cc0;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lc61/cc0;->F()J

    move-result-wide v0

    iget-object p0, p0, Lf62/dm;->L2:Ld87/b4;

    invoke-virtual {p0, v0, v1}, Ld87/b4;->Q(J)Ld87/t;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ld87/t;->M()Ld87/s;

    move-result-object v0

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    invoke-static {p1}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->DQ(Lc61/ch6;)Ld87/s;

    move-result-object p1

    if-eqz p1, :cond_1

    return-object p1

    :cond_1
    const-string v0, "PerformActionRequest case not handled by the pending mutations"

    invoke-static {v0}, Lp99/d;->Q(Ljava/lang/String;)V

    const/4 v0, 0x0

    return-object v0
.end method

.method public static final C(Lf62/dm;Lg04/bf;Lc61/ch6;Ljava/lang/Throwable;Z)V
    .locals 23

    move-object/from16 v8, p0

    iget-object v4, v8, Lf62/dm;->CF:Lf78/g;

    iget-object v14, v8, Lf62/dm;->L2:Ld87/b4;

    move-object/from16 v12, p1

    iget-object v11, v12, Lg04/bf;->C:Lf60/db;

    move-object/from16 v7, p2

    iget-object v0, v7, Lc61/ch6;->CK:Lc61/h;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lc61/h;->N()Lc61/cc0;

    move-result-object v1

    :cond_0
    if-eqz v1, :cond_7e

    invoke-virtual {v1}, Lc61/cc0;->F()J

    move-result-wide v9

    invoke-static {v8, v7}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->BZ(Lf62/dm;Lc61/ch6;)Ld87/s;

    move-result-object v2

    iget-boolean v3, v2, Ld87/s;->CJ:Z

    if-nez v3, :cond_1

    invoke-virtual {v14, v9, v10}, Ld87/b4;->F(J)Ljava/util/List;

    move-result-object v0

    invoke-static {v8, v12, v0}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->CM(Lf62/dm;Lg04/bf;Ljava/util/List;)V

    :cond_1
    invoke-virtual {v14, v9, v10}, Ld87/b4;->Q(J)Ld87/t;

    move-result-object v21

    if-eqz v21, :cond_2

    invoke-virtual/range {v21 .. v21}, Ld87/t;->R()Ljava/lang/Long;

    move-result-object v0

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    move-object v11, v8

    move-wide v13, v9

    move-object/from16 v15, p3

    const/16 v16, 0x0

    invoke-static/range {v11 .. v16}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->B(Lf62/dm;Lg04/bf;JLjava/lang/Throwable;Ld27/d;)V

    const/4 v2, 0x0

    invoke-static {v8, v12, v2}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->BP(Lf62/dm;Lg04/bf;Ljava/util/Set;)V

    invoke-static {v8, v0, v1}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->CT(Lf62/dm;J)V

    return-void

    :cond_2
    if-eqz v21, :cond_3

    invoke-virtual/range {v21 .. v21}, Ld87/t;->Z()Z

    move-result v0

    const/4 v1, 0x1

    const/4 v6, 0x1

    if-eq v0, v1, :cond_4

    :cond_3
    const/4 v6, 0x0

    :cond_4
    const/4 v0, 0x0

    if-eqz v21, :cond_5

    invoke-virtual/range {v21 .. v21}, Ld87/t;->H()Ld87/r;

    move-result-object v0

    :cond_5
    const/16 v22, 0x1

    if-nez v0, :cond_6

    const/16 v22, 0x0

    :cond_6
    if-nez v3, :cond_8

    const/4 v0, 0x0

    if-eqz v21, :cond_7

    invoke-virtual/range {v21 .. v21}, Ld87/t;->P()Ld87/z;

    move-result-object v0

    :cond_7
    instance-of v0, v0, Ld87/x;

    if-nez v0, :cond_68

    :cond_8
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    move-result v3

    sget-object v16, Lf60/df;->CH:Lf60/df;

    sget-object v15, Ld87/w;->CH:Ld87/w;

    move-object v0, v8

    move-object v1, v12

    move-object/from16 v13, p3

    const/4 v5, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    packed-switch v3, :pswitch_data_0

    :pswitch_0
    if-eqz p4, :cond_9

    if-nez v6, :cond_9

    invoke-virtual/range {p1 .. p1}, Lg04/bf;->B()V

    check-cast v11, Lf62/jc;

    invoke-static {v11, v2}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->CR(Lf62/jc;Ld87/s;)V

    :cond_9
    if-nez v6, :cond_b

    invoke-static/range {p3 .. p3}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->F9(Ljava/lang/Throwable;)Ld27/b;

    move-result-object v16

    if-nez v16, :cond_a

    invoke-static/range {p3 .. p3}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->BD(Ljava/lang/Throwable;)Ld27/c;

    move-result-object v16

    :cond_a
    move-object v11, v8

    move-wide v13, v9

    move-object/from16 v15, p3

    invoke-static/range {v11 .. v16}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->B(Lf62/dm;Lg04/bf;JLjava/lang/Throwable;Ld27/d;)V

    :cond_b
    invoke-static {v8, v9, v10}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->C4(Lf62/dm;J)V

    return-void

    :pswitch_1
    if-eqz v22, :cond_c

    iget-object v2, v8, Lf62/dm;->N8:Ljava/util/HashMap;

    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lf71/c;

    :cond_c
    if-eqz v21, :cond_d

    invoke-virtual/range {v21 .. v21}, Ld87/t;->B1()Z

    move-result v2

    const/4 v3, 0x1

    const/4 v7, 0x1

    if-eq v2, v3, :cond_e

    :cond_d
    const/4 v7, 0x0

    :cond_e
    if-eqz v6, :cond_f

    invoke-static {v8, v12, v9, v10}, Lf71/n;->C(Lf62/dm;Lg04/bf;J)V

    goto :goto_0

    :cond_f
    sget-object v2, Lf70/v;->B:Lq14/w;

    invoke-static/range {p3 .. p3}, Lf70/v;->BR(Ljava/lang/Throwable;)Ld27/d;

    move-result-object v5

    move-wide v2, v9

    move-object v4, v13

    invoke-static/range {v0 .. v5}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->B(Lf62/dm;Lg04/bf;JLjava/lang/Throwable;Ld27/d;)V

    :goto_0
    if-eqz v7, :cond_10

    if-nez v6, :cond_10

    invoke-static {v8, v12, v9, v10, v13}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->BJ(Lf62/dm;Lg04/bf;JLjava/lang/Throwable;)V

    :cond_10
    invoke-static {v8, v9, v10}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->C4(Lf62/dm;J)V

    return-void

    :pswitch_2
    move-wide v2, v9

    move-object v4, v13

    invoke-static/range {v0 .. v5}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->B(Lf62/dm;Lg04/bf;JLjava/lang/Throwable;Ld27/d;)V

    invoke-static {v8, v9, v10}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->C4(Lf62/dm;J)V

    return-void

    :pswitch_3
    move-wide v2, v9

    move-object v4, v13

    invoke-static/range {v0 .. v5}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->B(Lf62/dm;Lg04/bf;JLjava/lang/Throwable;Ld27/d;)V

    invoke-static {v8, v9, v10}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->C4(Lf62/dm;J)V

    if-nez v6, :cond_12

    invoke-static/range {p3 .. p3}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->R(Ljava/lang/Throwable;)Lp78/r;

    move-result-object v4

    invoke-interface {v4}, Lp78/r;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :cond_11
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    const/4 v4, 0x1

    if-eqz v5, :cond_13

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Throwable;

    instance-of v4, v4, Lcom/anthropic/claude/conversation/bardhub/SendWithdrawnOnDevice;

    if-eqz v4, :cond_11

    :cond_12
    const/4 v4, 0x0

    :cond_13
    invoke-static/range {p2 .. p2}, Lf08/b;->BD(Lc61/ch6;)Z

    move-result v5

    if-eqz v5, :cond_14

    sget-object v5, Lf70/v;->B:Lq14/w;

    invoke-static/range {p3 .. p3}, Lf70/v;->B4(Ljava/lang/Throwable;)Z

    move-result v5

    if-nez v5, :cond_14

    invoke-static/range {p3 .. p3}, Lf70/v;->M(Ljava/lang/Throwable;)Z

    move-result v5

    const/4 v6, 0x1

    if-eqz v5, :cond_15

    :cond_14
    const/4 v6, 0x0

    :cond_15
    if-eqz v4, :cond_16

    if-eqz v6, :cond_16

    new-instance v5, Lg59/m;

    const-string v4, "may have been delivered"

    invoke-direct {v5, v4}, Lg59/m;-><init>(Ljava/lang/String;)V

    sget-object v4, Lf74/c;->CH:Lf74/c;

    invoke-static/range {v0 .. v5}, Lf07/bv;->X(Lf62/dm;Lg04/bf;JLf74/g;Lg59/m;)V

    return-void

    :cond_16
    if-eqz v4, :cond_68

    invoke-static/range {p3 .. p3}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->F9(Ljava/lang/Throwable;)Ld27/b;

    move-result-object v13

    if-nez v13, :cond_17

    invoke-static/range {p3 .. p3}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->BD(Ljava/lang/Throwable;)Ld27/c;

    move-result-object v13

    :cond_17
    sget-object v0, Lf70/v;->B:Lq14/w;

    invoke-static/range {p3 .. p3}, Lf70/v;->M(Ljava/lang/Throwable;)Z

    move-result v14

    move-wide v10, v9

    move-object v9, v12

    move-object/from16 v12, p3

    invoke-static/range {v8 .. v14}, Lf07/bv;->N(Lf62/dm;Lg04/bf;JLjava/lang/Throwable;Ld27/d;Z)V

    return-void

    :pswitch_4
    iget-object v5, v7, Lc61/ch6;->K7:Lc61/t8;

    if-eqz v22, :cond_1d

    if-eqz v5, :cond_1d

    invoke-virtual {v5}, Lc61/t8;->D()Ljava/lang/String;

    move-result-object v7

    invoke-virtual/range {p1 .. p1}, Lg04/bf;->B()V

    move-object v12, v11

    check-cast v12, Lf62/jc;

    invoke-virtual {v12}, Lf62/jc;->BL()Lf88/dx;

    move-result-object v2

    iget-object v2, v2, Lf88/dx;->B:Lp83/l;

    invoke-static {v2, v7}, Ld98/fq;->H(Lp83/l;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lf88/k3;

    const/4 v3, 0x0

    if-eqz v2, :cond_18

    iget-object v3, v2, Lf88/k3;->C1:Lf88/pl;

    :cond_18
    const/4 v4, 0x0

    if-eqz v3, :cond_19

    invoke-virtual {v3}, Lf88/pl;->B38()Ljava/lang/String;

    move-result-object v4

    :cond_19
    if-nez v4, :cond_1a

    const-string v4, ""

    :cond_1a
    if-eqz v3, :cond_1b

    invoke-virtual {v3}, Lf88/pl;->DF()Ljava/lang/String;

    move-result-object v2

    if-nez v2, :cond_1c

    :cond_1b
    invoke-virtual/range {p1 .. p1}, Lg04/bf;->B()V

    iget-object v2, v12, Lf62/jc;->B:Lg04/f;

    iget-object v2, v2, Lg04/f;->G:Lf88/f7;

    invoke-static {v2, v7}, Lf88/f8;->L(Lf88/f7;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    :cond_1c
    invoke-static {v2}, Lp79/x;->FG(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v4, v2}, Le8/l;->W(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v5}, Lc61/t8;->F()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    const/4 v3, 0x1

    if-nez v2, :cond_1e

    :cond_1d
    const/4 v3, 0x0

    :cond_1e
    if-nez v6, :cond_22

    if-eqz v3, :cond_1f

    invoke-virtual {v14, v9, v10, v15}, Ld87/b4;->V(JLd87/z;)V

    move-object v11, v8

    move-object v12, v1

    move-wide v13, v9

    const/4 v15, 0x0

    invoke-static/range {v11 .. v16}, Lp6/f;->V(Lf62/dm;Lg04/bf;JLd87/m;Lf60/dj;)V

    move-object/from16 v15, p3

    const/16 v16, 0x0

    invoke-static/range {v11 .. v16}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->B(Lf62/dm;Lg04/bf;JLjava/lang/Throwable;Ld27/d;)V

    goto :goto_1

    :cond_1f
    if-eqz p4, :cond_20

    invoke-virtual/range {p1 .. p1}, Lg04/bf;->B()V

    check-cast v11, Lf62/jc;

    sget-object v2, Ld87/s;->K9:Ld87/s;

    invoke-static {v11, v2}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->CR(Lf62/jc;Ld87/s;)V

    :cond_20
    invoke-static/range {p3 .. p3}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->F9(Ljava/lang/Throwable;)Ld27/b;

    move-result-object v5

    if-nez v5, :cond_21

    invoke-static/range {p3 .. p3}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->BD(Ljava/lang/Throwable;)Ld27/c;

    move-result-object v5

    :cond_21
    move-wide v2, v9

    move-object v4, v13

    invoke-static/range {v0 .. v5}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->B(Lf62/dm;Lg04/bf;JLjava/lang/Throwable;Ld27/d;)V

    :cond_22
    :goto_1
    invoke-static {v8, v9, v10}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->C4(Lf62/dm;J)V

    return-void

    :pswitch_5
    invoke-virtual/range {p1 .. p1}, Lg04/bf;->B()V

    check-cast v11, Lf62/jc;

    invoke-virtual {v11}, Lf62/jc;->D7()Lf69/w;

    move-result-object v2

    sget-object v3, Lf69/w;->CH:Lf69/w;

    if-ne v2, v3, :cond_27

    invoke-virtual/range {p1 .. p1}, Lg04/bf;->B()V

    invoke-virtual {v11}, Lf62/jc;->B7()Lf60/hg;

    move-result-object v2

    iget-object v2, v2, Lf60/hg;->C:Lp83/f;

    if-eqz v2, :cond_23

    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_26

    :cond_23
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :cond_24
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_26

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lf88/jt;

    invoke-virtual {v2}, Lf88/jt;->B38()Ljava/lang/String;

    move-result-object v2

    iget-object v3, v7, Lc61/ch6;->KF:Lc61/dr8;

    const/4 v4, 0x0

    if-eqz v3, :cond_25

    invoke-virtual {v3}, Lc61/dr8;->D()Ljava/lang/String;

    move-result-object v4

    :cond_25
    invoke-static {v2, v4}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_24

    goto :goto_2

    :cond_26
    const/4 v3, 0x0

    goto :goto_3

    :cond_27
    :goto_2
    const/4 v3, 0x1

    :goto_3
    if-eqz p4, :cond_28

    if-nez v6, :cond_28

    if-eqz v3, :cond_28

    invoke-virtual/range {p1 .. p1}, Lg04/bf;->B()V

    sget-object v2, Ld87/s;->K5:Ld87/s;

    invoke-static {v11, v2}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->CR(Lf62/jc;Ld87/s;)V

    :cond_28
    if-nez v6, :cond_2a

    invoke-static/range {p3 .. p3}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->BD(Ljava/lang/Throwable;)Ld27/c;

    move-result-object v5

    if-nez v3, :cond_29

    const/4 v5, 0x0

    :cond_29
    move-wide v2, v9

    move-object v4, v13

    invoke-static/range {v0 .. v5}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->B(Lf62/dm;Lg04/bf;JLjava/lang/Throwable;Ld27/d;)V

    :cond_2a
    invoke-static {v8, v9, v10}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->C4(Lf62/dm;J)V

    return-void

    :pswitch_6
    move-object v1, v8

    move-object v2, v12

    move-wide v3, v9

    move-object v5, v13

    const/4 v7, 0x0

    const/4 v8, 0x0

    invoke-static/range {v1 .. v8}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->B2(Lf62/dm;Lg04/bf;JLjava/lang/Throwable;ZLd27/d;Lf60/d4;)V

    if-nez v6, :cond_68

    new-instance v0, Lf62/dq;

    new-instance v1, Lf60/dk;

    invoke-static/range {p3 .. p3}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->BD(Ljava/lang/Throwable;)Ld27/c;

    move-result-object v2

    invoke-direct {v1, v2}, Lf60/dk;-><init>(Ld27/d;)V

    invoke-direct {v0, v1}, Lf62/dq;-><init>(Lf60/f6;)V

    invoke-virtual {v12, v0}, Lg04/bf;->D(Lg04/b6;)V

    move-object/from16 v0, v21

    invoke-static {v12, v0}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->J(Lg04/bf;Ld87/t;)V

    return-void

    :pswitch_7
    move-object v11, v8

    move-wide v13, v9

    move-object/from16 v15, p3

    const/16 v16, 0x0

    invoke-static/range {v11 .. v18}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->B2(Lf62/dm;Lg04/bf;JLjava/lang/Throwable;ZLd27/d;Lf60/d4;)V

    if-nez v6, :cond_68

    new-instance v0, Lf62/dq;

    new-instance v1, Lf60/dk;

    invoke-static/range {p3 .. p3}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->BD(Ljava/lang/Throwable;)Ld27/c;

    move-result-object v2

    invoke-direct {v1, v2}, Lf60/dk;-><init>(Ld27/d;)V

    invoke-direct {v0, v1}, Lf62/dq;-><init>(Lf60/f6;)V

    invoke-virtual {v12, v0}, Lg04/bf;->D(Lg04/b6;)V

    return-void

    :pswitch_8
    invoke-virtual/range {p1 .. p1}, Lg04/bf;->B()V

    check-cast v11, Lf62/jc;

    iget-object v3, v7, Lc61/ch6;->K0:Lc61/dw6;

    const-string v0, "cause"

    invoke-static {v0, v13}, Lg04/b;->BH(Ljava/lang/String;Ljava/lang/Throwable;)Lg59/b2;

    move-result-object v4

    const/4 v0, 0x0

    if-eqz v3, :cond_2b

    invoke-virtual {v3}, Lc61/dw6;->L()Ljava/lang/String;

    move-result-object v0

    :cond_2b
    const/4 v1, 0x0

    if-eqz v0, :cond_2c

    new-instance v1, Lg59/m;

    invoke-direct {v1, v0}, Lg59/m;-><init>(Ljava/lang/String;)V

    :cond_2c
    const-string v0, "tool_use"

    invoke-static {v0, v1}, Lg04/b;->BC(Ljava/lang/String;Lg59/m;)Lg59/b2;

    move-result-object v0

    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    new-instance v2, Lg59/b2;

    const-string v5, "version"

    invoke-direct {v2, v5, v1}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    filled-new-array {v4, v0, v2}, [Lg59/b2;

    move-result-object v13

    if-nez v6, :cond_30

    invoke-static/range {p3 .. p3}, Lg59/q;->J(Ljava/lang/Throwable;)Z

    move-result v0

    if-nez v0, :cond_2d

    new-instance v3, Lf62/g4;

    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-static/range {p3 .. p3}, Li3/b;->B4(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "hub client tool result submit gave up; the server turn waits on it: "

    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    invoke-direct {v3, v0}, Lf62/g4;-><init>(Ljava/lang/IllegalStateException;)V

    invoke-virtual {v12, v3}, Lg04/bf;->D(Lg04/b6;)V

    goto/16 :goto_4

    :cond_2d
    const/4 v5, 0x3

    if-eqz v3, :cond_2f

    invoke-virtual {v11}, Lf62/jc;->B0()Lf62/h;

    move-result-object v0

    iget-object v0, v0, Lf62/h;->J:Lp83/l;

    invoke-virtual {v3}, Lc61/dw6;->L()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2f

    invoke-virtual {v11}, Lf62/jc;->B0()Lf62/h;

    move-result-object v0

    iget-object v0, v0, Lf62/h;->G:Lp83/l;

    invoke-virtual {v3}, Lc61/dw6;->L()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    if-nez v4, :cond_2e

    invoke-static {v13, v5}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lg59/b2;

    const-string v1, "hub client tool result not delivered; given up, its call\'s block unknown"

    invoke-virtual {v8, v1, v0}, Lf62/dm;->F9(Ljava/lang/String;[Lg59/b2;)V

    new-instance v0, Lf62/g4;

    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "hub client tool result not delivered and its call\'s block was never recorded, so it cannot be sent again; the server turn waits on it"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    invoke-direct {v0, v1}, Lf62/g4;-><init>(Ljava/lang/IllegalStateException;)V

    invoke-virtual {v12, v0}, Lg04/bf;->D(Lg04/b6;)V

    goto :goto_4

    :cond_2e
    invoke-virtual {v11}, Lf62/jc;->B0()Lf62/h;

    move-result-object v14

    invoke-virtual {v11}, Lf62/jc;->B0()Lf62/h;

    move-result-object v0

    iget-object v0, v0, Lf62/h;->J:Lp83/l;

    invoke-virtual {v3}, Lc61/dw6;->L()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Lf62/k6;

    invoke-direct {v2, v3, v4}, Lf62/k6;-><init>(Lc61/dw6;Ljava/lang/String;)V

    invoke-interface {v0, v1, v2}, Lp83/l;->BB(Ljava/lang/Object;Ljava/lang/Object;)Lp83/l;

    move-result-object v21

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v22, 0x3f

    invoke-static/range {v14 .. v22}, Lf62/h;->B(Lf62/h;Lp83/n;Lp83/j;Lp83/n;Lp83/n;Lp83/l;Ljava/lang/String;Lp83/l;I)Lf62/h;

    move-result-object v0

    invoke-virtual {v11, v0}, Lf62/jc;->G0(Lf62/h;)V

    invoke-static {v13, v5}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lg59/b2;

    const-string v1, "hub client tool result not delivered; kept to send again once the stream is back with its call still open"

    invoke-virtual {v8, v1, v0}, Lf62/dm;->F9(Ljava/lang/String;[Lg59/b2;)V

    goto :goto_4

    :cond_2f
    invoke-static {v13, v5}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lg59/b2;

    const-string v1, "hub client tool result not delivered, its second try spent; given up"

    invoke-virtual {v8, v1, v0}, Lf62/dm;->F9(Ljava/lang/String;[Lg59/b2;)V

    new-instance v0, Lf62/g4;

    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v2, "hub client tool result not delivered on its second try either; the server turn waits on it"

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    invoke-direct {v0, v1}, Lf62/g4;-><init>(Ljava/lang/IllegalStateException;)V

    invoke-virtual {v12, v0}, Lg04/bf;->D(Lg04/b6;)V

    :cond_30
    :goto_4
    move-object v7, v8

    move-object v8, v12

    move-object/from16 v11, p3

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    invoke-static/range {v7 .. v14}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->B2(Lf62/dm;Lg04/bf;JLjava/lang/Throwable;ZLd27/d;Lf60/d4;)V

    return-void

    :pswitch_9
    invoke-virtual/range {p1 .. p1}, Lg04/bf;->B()V

    check-cast v11, Lf62/jc;

    iget-object v3, v7, Lc61/ch6;->CN:Lc61/d08;

    if-eqz v3, :cond_31

    invoke-virtual {v3}, Lc61/d08;->F()Ljava/lang/String;

    move-result-object v0

    invoke-static {v8, v9, v10, v0}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->L(Lf62/dm;JLjava/lang/String;)Z

    move-result v0

    const/4 v2, 0x1

    if-nez v0, :cond_32

    :cond_31
    const/4 v2, 0x0

    :cond_32
    if-nez v6, :cond_33

    if-nez v2, :cond_33

    sget-object v0, Lf70/v;->B:Lq14/w;

    invoke-static/range {p3 .. p3}, Lf70/v;->BF(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lf08/b;->BX(Ljava/lang/String;)Lf63/m;

    move-result-object v5

    :cond_33
    invoke-virtual {v14, v9, v10}, Ld87/b4;->Q(J)Ld87/t;

    move-result-object v0

    if-eqz v0, :cond_34

    invoke-virtual {v0}, Ld87/t;->G()Ld87/q;

    move-result-object v0

    if-eqz v0, :cond_34

    invoke-virtual {v0}, Ld87/q;->D()Z

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_35

    :cond_34
    const/4 v1, 0x0

    :cond_35
    const/4 v7, 0x0

    if-eqz v3, :cond_36

    if-nez v5, :cond_36

    invoke-virtual {v14}, Ld87/b4;->J()Z

    move-result v0

    if-nez v0, :cond_36

    if-nez v1, :cond_36

    sget-object v0, Lf70/v;->B:Lq14/w;

    invoke-static/range {p3 .. p3}, Lf70/v;->B0(Ljava/lang/Throwable;)Z

    move-result v0

    if-eqz v0, :cond_36

    invoke-static/range {p3 .. p3}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->F9(Ljava/lang/Throwable;)Ld27/b;

    move-result-object v7

    :cond_36
    iget-object v0, v8, Lf62/dm;->M5:Ljava/util/HashSet;

    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v4

    invoke-virtual {v0, v4}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    move-result v16

    if-nez v6, :cond_3b

    if-eqz v3, :cond_3b

    if-eqz v2, :cond_37

    sget-object v0, Lf75/h;->B:Lc72/bt;

    goto :goto_5

    :cond_37
    if-eqz v5, :cond_38

    invoke-virtual {v3}, Lc61/d08;->F()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v3}, Lc61/d08;->D()Ljava/lang/String;

    move-result-object v4

    invoke-static {v11, v5, v0, v4}, Lf75/h;->K(Lf62/jc;Lf63/m;Ljava/lang/String;Ljava/lang/String;)Lc72/c2;

    move-result-object v0

    goto :goto_5

    :cond_38
    invoke-static/range {p0 .. p0}, Lf75/h;->H(Lf62/dm;)Lf75/b;

    move-result-object v0

    invoke-virtual {v0}, Lf75/b;->D()Z

    move-result v0

    if-eqz v0, :cond_39

    const/4 v0, 0x1

    if-eqz v16, :cond_3a

    :cond_39
    const/4 v0, 0x0

    :cond_3a
    invoke-static {v13, v0}, Lf75/h;->C(Ljava/lang/Throwable;Z)Lc72/c2;

    move-result-object v0

    :goto_5
    invoke-static {v12, v9, v10, v0}, Lf75/h;->D(Lg04/bf;JLc72/c2;)V

    :cond_3b
    if-nez v6, :cond_3f

    if-eqz v3, :cond_3f

    if-nez v2, :cond_3f

    invoke-virtual {v3}, Lc61/d08;->F()Ljava/lang/String;

    move-result-object v13

    if-nez v5, :cond_3d

    if-eqz v7, :cond_3c

    new-instance v4, Lf88/jc;

    iget-object v0, v7, Ld27/b;->CG:Lcom/anthropic/claude/api/errors/b;

    invoke-static {v0}, Lc98/n;->D(Lcom/anthropic/claude/api/errors/b;)Ljava/lang/String;

    move-result-object v0

    const/4 v14, 0x2

    invoke-direct {v4, v0, v14}, Lf88/jc;-><init>(Ljava/lang/String;I)V

    goto :goto_6

    :cond_3c
    new-instance v4, Lf88/jb;

    invoke-direct {v4}, Lf88/jb;-><init>()V

    goto :goto_6

    :cond_3d
    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    const/4 v14, 0x1

    if-eq v0, v14, :cond_3e

    new-instance v4, Lf88/jc;

    const/4 v0, 0x0

    invoke-direct {v4, v0, v14}, Lf88/jc;-><init>(Ljava/lang/String;I)V

    goto :goto_6

    :cond_3e
    new-instance v4, Lf88/jd;

    invoke-direct {v4}, Lf88/jd;-><init>()V

    :goto_6
    invoke-virtual {v11}, Lf62/jc;->CZ()Lf63/h;

    move-result-object v0

    invoke-virtual {v3}, Lc61/d08;->D()Ljava/lang/String;

    move-result-object v14

    invoke-virtual {v0, v13, v14, v4, v7}, Lf63/h;->D(Ljava/lang/String;Ljava/lang/String;Lf88/jf;Ld27/d;)Lf63/h;

    move-result-object v0

    invoke-virtual {v11, v0}, Lf62/jc;->G7(Lf63/h;)V

    :cond_3f
    move-object v13, v8

    move-object v14, v12

    move-wide v15, v9

    move-object/from16 v17, p3

    invoke-static/range {v13 .. v20}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->B2(Lf62/dm;Lg04/bf;JLjava/lang/Throwable;ZLd27/d;Lf60/d4;)V

    if-eqz v3, :cond_40

    invoke-virtual {v3}, Lc61/d08;->F()Ljava/lang/String;

    move-result-object v0

    invoke-static {v11, v0}, Lb0/c;->X(Lf62/jc;Ljava/lang/String;)Z

    move-result v0

    const/4 v4, 0x1

    if-nez v0, :cond_41

    :cond_40
    const/4 v4, 0x0

    :cond_41
    iget-object v0, v8, Lf62/dm;->M3:Ljava/util/HashSet;

    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v8

    invoke-virtual {v0, v8}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    move-result v16

    invoke-static {v11}, Lf62/jd;->C(Lf62/jc;)Lf88/kv;

    move-result-object v0

    if-eqz v0, :cond_43

    const/4 v0, 0x0

    if-eqz v3, :cond_42

    invoke-virtual {v3}, Lc61/d08;->D()Ljava/lang/String;

    move-result-object v0

    :cond_42
    invoke-virtual {v11, v0}, Lf62/jc;->B(Ljava/lang/String;)Z

    move-result v0

    const/4 v3, 0x1

    if-nez v0, :cond_44

    :cond_43
    const/4 v3, 0x0

    :cond_44
    if-nez v6, :cond_68

    if-nez v2, :cond_68

    if-nez v5, :cond_68

    if-nez v7, :cond_68

    if-nez v4, :cond_68

    if-nez v16, :cond_68

    if-nez v3, :cond_68

    if-nez v1, :cond_68

    new-instance v0, Lf62/dq;

    new-instance v1, Lf60/dk;

    invoke-static/range {p3 .. p3}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->BD(Ljava/lang/Throwable;)Ld27/c;

    move-result-object v2

    invoke-direct {v1, v2}, Lf60/dk;-><init>(Ld27/d;)V

    invoke-direct {v0, v1}, Lf62/dq;-><init>(Lf60/f6;)V

    invoke-virtual {v12, v0}, Lg04/bf;->D(Lg04/b6;)V

    return-void

    :pswitch_a
    invoke-virtual/range {p1 .. p1}, Lg04/bf;->B()V

    check-cast v11, Lf62/jc;

    invoke-static {v11, v9, v10}, Lp6/f;->C5(Lf62/jc;J)Lf88/kn;

    move-result-object v16

    iget-object v3, v11, Lf62/jc;->B:Lg04/f;

    const/4 v0, 0x0

    if-eqz v16, :cond_45

    invoke-virtual/range {v16 .. v16}, Lf88/kn;->B40()Lf60/gc;

    move-result-object v0

    :cond_45
    instance-of v1, v0, Lf60/g9;

    nop

    if-eqz v1, :cond_46

    check-cast v0, Lf60/g9;

    goto :goto_7

    :cond_46
    const/4 v0, 0x0

    :goto_7
    if-eqz v0, :cond_47

    invoke-virtual {v0}, Lf60/g9;->B38()Lc84/p;

    move-result-object v5

    :cond_47
    if-eqz v16, :cond_49

    if-eqz v5, :cond_49

    invoke-virtual {v5}, Lc84/p;->BV()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_49

    if-eqz v22, :cond_49

    invoke-virtual/range {p1 .. p1}, Lg04/bf;->B()V

    invoke-virtual {v3}, Lg04/f;->C1()Lf88/dx;

    move-result-object v0

    const/4 v2, 0x0

    if-eqz v0, :cond_48

    iget-object v0, v0, Lf88/dx;->B:Lp83/l;

    if-eqz v0, :cond_48

    invoke-virtual/range {v16 .. v16}, Lf88/kn;->DL()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Ld98/fq;->H(Lp83/l;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lf88/k3;

    if-eqz v0, :cond_48

    iget-object v2, v0, Lf88/k3;->B3:Lc84/p;

    :cond_48
    invoke-static {v2, v5}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_49

    invoke-virtual {v14, v9, v10, v15}, Ld87/b4;->V(JLd87/z;)V

    move-object v7, v8

    move-object v8, v12

    move-object v11, v13

    const/4 v12, 0x0

    invoke-static/range {v7 .. v12}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->B(Lf62/dm;Lg04/bf;JLjava/lang/Throwable;Ld27/d;)V

    return-void

    :cond_49
    if-eqz v16, :cond_4b

    invoke-virtual/range {v16 .. v16}, Lf88/kn;->B40()Lf60/gc;

    move-result-object v4

    invoke-virtual/range {p1 .. p1}, Lg04/bf;->B()V

    invoke-virtual {v3}, Lg04/f;->C1()Lf88/dx;

    move-result-object v0

    const/4 v2, 0x0

    if-eqz v0, :cond_4a

    iget-object v0, v0, Lf88/dx;->B:Lp83/l;

    if-eqz v0, :cond_4a

    invoke-virtual/range {v16 .. v16}, Lf88/kn;->DL()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Ld98/fq;->H(Lp83/l;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lf88/k3;

    if-eqz v0, :cond_4a

    iget-object v2, v0, Lf88/k3;->B3:Lc84/p;

    :cond_4a
    invoke-interface {v4, v2}, Lf60/gc;->H6(Lc84/p;)Z

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_4c

    :cond_4b
    const/4 v1, 0x0

    :cond_4c
    if-eqz p4, :cond_4d

    if-eqz v1, :cond_4d

    invoke-virtual/range {p1 .. p1}, Lg04/bf;->B()V

    sget-object v0, Ld87/s;->JZ:Ld87/s;

    invoke-static {v11, v0}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->CR(Lf62/jc;Ld87/s;)V

    :cond_4d
    invoke-static/range {p3 .. p3}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->BD(Ljava/lang/Throwable;)Ld27/c;

    move-result-object v7

    move-object v1, v8

    move-object v2, v12

    move-wide v3, v9

    move-object v5, v13

    const/4 v8, 0x0

    invoke-static/range {v1 .. v8}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->B2(Lf62/dm;Lg04/bf;JLjava/lang/Throwable;ZLd27/d;Lf60/d4;)V

    return-void

    :pswitch_b
    invoke-virtual/range {p1 .. p1}, Lg04/bf;->B()V

    check-cast v11, Lf62/jc;

    invoke-virtual {v14, v9, v10}, Ld87/b4;->Q(J)Ld87/t;

    move-result-object v2

    const/4 v4, 0x0

    if-eqz v2, :cond_4e

    invoke-virtual {v2}, Ld87/t;->Q()Ld87/m;

    move-result-object v4

    :cond_4e
    iget-object v3, v8, Lf62/dm;->M4:Ljava/util/HashSet;

    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v5

    invoke-virtual {v3, v5}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    move-result v19

    invoke-virtual {v11}, Lf62/jc;->FL()Lf62/k0;

    move-result-object v3

    iget-object v5, v3, Lf62/k0;->G:Lc61/kw;

    if-eqz v5, :cond_4f

    invoke-virtual {v11}, Lf62/jc;->BT()Lf62/k;

    move-result-object v3

    iget-boolean v3, v3, Lf62/k;->D:Z

    if-eqz v3, :cond_50

    :cond_4f
    const/4 v5, 0x0

    :cond_50
    if-eqz v4, :cond_54

    if-eqz v5, :cond_54

    invoke-virtual {v2}, Ld87/t;->G()Ld87/q;

    move-result-object v3

    invoke-virtual {v3}, Ld87/q;->K()Z

    move-result v3

    if-nez v3, :cond_54

    iget-object v3, v14, Ld87/b4;->H:Lj4/b1;

    iget-object v3, v3, Lj4/b1;->CJ:Lj4/t;

    iget-object v7, v3, Lj4/t;->CF:Lj4/b1;

    invoke-virtual {v7}, Lj4/b1;->isEmpty()Z

    move-result v7

    if-nez v7, :cond_53

    invoke-virtual {v3}, Lj4/t;->iterator()Ljava/util/Iterator;

    move-result-object v18

    :cond_51
    move-object/from16 v3, v18

    check-cast v3, Lj4/bb;

    invoke-virtual {v3}, Lj4/bb;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_53

    move-object/from16 v3, v18

    check-cast v3, Lj4/b9;

    invoke-virtual {v3}, Lj4/b9;->next()Ljava/lang/Object;

    move-result-object v17

    check-cast v17, Ld87/t;

    invoke-virtual/range {v17 .. v17}, Ld87/t;->W()J

    move-result-wide v20

    cmp-long v3, v20, v9

    if-gez v3, :cond_51

    invoke-virtual/range {v17 .. v17}, Ld87/t;->B1()Z

    move-result v3

    if-nez v3, :cond_52

    invoke-virtual/range {v17 .. v17}, Ld87/t;->P()Ld87/z;

    move-result-object v3

    instance-of v3, v3, Ld87/v;

    if-eqz v3, :cond_51

    invoke-virtual/range {v17 .. v17}, Ld87/t;->J()Z

    move-result v3

    if-eqz v3, :cond_51

    :cond_52
    invoke-virtual/range {v17 .. v17}, Ld87/t;->G()Ld87/q;

    move-result-object v3

    invoke-virtual {v3}, Ld87/q;->N()Ld87/m;

    move-result-object v3

    if-eqz v3, :cond_51

    invoke-interface {v3, v4}, Ld87/m;->V4(Ld87/m;)Z

    move-result v3

    const/4 v7, 0x1

    if-ne v3, v7, :cond_51

    goto :goto_8

    :cond_53
    invoke-interface {v4, v5}, Ld87/m;->S1(Lc61/kw;)Z

    move-result v3

    if-eqz v3, :cond_54

    move-wide v2, v9

    move-object/from16 v5, v16

    invoke-static/range {v0 .. v5}, Lp6/f;->V(Lf62/dm;Lg04/bf;JLd87/m;Lf60/dj;)V

    invoke-virtual {v14, v9, v10, v15}, Ld87/b4;->V(JLd87/z;)V

    move-object v4, v13

    const/4 v5, 0x0

    invoke-static/range {v0 .. v5}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->B(Lf62/dm;Lg04/bf;JLjava/lang/Throwable;Ld27/d;)V

    return-void

    :cond_54
    :goto_8
    if-eqz v4, :cond_55

    if-eqz v5, :cond_55

    invoke-interface {v4, v5}, Ld87/m;->S1(Lc61/kw;)Z

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_56

    :cond_55
    const/4 v1, 0x0

    :cond_56
    if-eqz v2, :cond_57

    if-eqz p4, :cond_57

    if-eqz v1, :cond_57

    invoke-virtual {v2}, Ld87/t;->M()Ld87/s;

    move-result-object v0

    invoke-static {v11, v0}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->CR(Lf62/jc;Ld87/s;)V

    :cond_57
    invoke-static/range {p3 .. p3}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->R(Ljava/lang/Throwable;)Lp78/r;

    move-result-object v0

    invoke-interface {v0}, Lp78/r;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :cond_58
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_59

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Throwable;

    instance-of v0, v0, Lcom/anthropic/claude/conversation/bardhub/SendWithdrawnOnDevice;

    const/16 v20, 0x0

    if-eqz v0, :cond_58

    goto :goto_9

    :cond_59
    if-eqz v19, :cond_5a

    new-instance v20, Ld27/c;

    new-instance v0, Lcom/anthropic/claude/api/result/ChangeDroppedAtSignInException;

    invoke-direct {v0}, Lcom/anthropic/claude/api/result/ChangeDroppedAtSignInException;-><init>()V

    move-object/from16 v1, v20

    invoke-direct {v1, v0}, Ld27/c;-><init>(Ljava/lang/Throwable;)V

    goto :goto_9

    :cond_5a
    invoke-static/range {p3 .. p3}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->F9(Ljava/lang/Throwable;)Ld27/b;

    move-result-object v20

    if-nez v20, :cond_5d

    const/4 v0, 0x0

    if-eqz v2, :cond_5b

    invoke-virtual {v2}, Ld87/t;->M()Ld87/s;

    move-result-object v0

    :cond_5b
    sget-object v1, Ld87/s;->JX:Ld87/s;

    const/16 v20, 0x0

    if-ne v0, v1, :cond_5c

    iget-object v0, v8, Lf62/dm;->CG:Lf62/n;

    invoke-static {v0, v13}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->BC(Lf62/n;Ljava/lang/Throwable;)Ld27/b;

    move-result-object v20

    :cond_5c
    if-nez v20, :cond_5d

    invoke-static/range {p3 .. p3}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->BD(Ljava/lang/Throwable;)Ld27/c;

    move-result-object v20

    :cond_5d
    :goto_9
    move-object v14, v8

    move-object v15, v12

    move-wide/from16 v16, v9

    move-object/from16 v18, p3

    move/from16 v19, v6

    const/16 v21, 0x0

    invoke-static/range {v14 .. v21}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->B2(Lf62/dm;Lg04/bf;JLjava/lang/Throwable;ZLd27/d;Lf60/d4;)V

    if-eqz v2, :cond_68

    if-nez v6, :cond_68

    invoke-static {v8, v12, v2, v13}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->BN(Lf62/dm;Lg04/bf;Ld87/t;Ljava/lang/Throwable;)V

    return-void

    :pswitch_c
    iget-object v3, v7, Lc61/ch6;->CM:Lc61/ds2;

    if-eqz v3, :cond_5e

    if-nez v6, :cond_5e

    instance-of v0, v13, Lcom/anthropic/claude/bardhub/BardError$Retryable;

    if-eqz v0, :cond_5e

    invoke-virtual {v14, v9, v10}, Ld87/b4;->Q(J)Ld87/t;

    move-result-object v0

    if-eqz v0, :cond_5e

    invoke-virtual {v0}, Ld87/t;->B0()Z

    move-result v0

    const/4 v1, 0x1

    if-eq v0, v1, :cond_5f

    :cond_5e
    const/4 v3, 0x0

    :cond_5f
    move-object v13, v8

    move-object v14, v12

    move-wide v15, v9

    move-object/from16 v17, p3

    invoke-static/range {v13 .. v20}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->B2(Lf62/dm;Lg04/bf;JLjava/lang/Throwable;ZLd27/d;Lf60/d4;)V

    iget-object v0, v8, Lf62/dm;->M2:Ljava/util/HashSet;

    if-eqz v3, :cond_60

    invoke-static {v8, v12, v9, v10, v3}, Lf07/bs;->CF(Lf62/dm;Lg04/bf;JLc61/ds2;)Z

    move-result v1

    if-nez v1, :cond_68

    :cond_60
    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_62

    invoke-static/range {p3 .. p3}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->R(Ljava/lang/Throwable;)Lp78/r;

    move-result-object v1

    invoke-interface {v1}, Lp78/r;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :cond_61
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_62

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Throwable;

    instance-of v1, v1, Lcom/anthropic/claude/conversation/bardhub/SendWithdrawnOnDevice;

    if-eqz v1, :cond_61

    invoke-virtual {v8, v12, v9, v10}, Lf62/dm;->G9(Lg04/bf;J)V

    return-void

    :cond_62
    if-nez v6, :cond_63

    invoke-virtual/range {p1 .. p1}, Lg04/bf;->B()V

    move-object v1, v11

    check-cast v1, Lf62/jc;

    invoke-static {v1, v9, v10}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->DP(Lf62/jc;J)Z

    move-result v2

    if-nez v2, :cond_63

    invoke-virtual/range {p1 .. p1}, Lg04/bf;->B()V

    invoke-static {v1, v9, v10}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->D1(Lf62/jc;J)Z

    move-result v1

    const/4 v3, 0x0

    if-eqz v1, :cond_64

    :cond_63
    const/4 v3, 0x1

    :cond_64
    if-nez v3, :cond_65

    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_65

    if-eqz p4, :cond_65

    invoke-virtual/range {p1 .. p1}, Lg04/bf;->B()V

    move-object v1, v11

    check-cast v1, Lf62/jc;

    sget-object v2, Ld87/s;->CM:Ld87/s;

    invoke-static {v1, v2}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->CR(Lf62/jc;Ld87/s;)V

    :cond_65
    if-nez v6, :cond_66

    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_66

    invoke-virtual {v8, v12, v9, v10}, Lf62/dm;->G9(Lg04/bf;J)V

    :cond_66
    if-nez v3, :cond_68

    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_67

    invoke-virtual/range {p1 .. p1}, Lg04/bf;->B()V

    check-cast v11, Lf62/jc;

    invoke-static {v11, v9, v10}, Lf07/bs;->BQ(Lf62/jc;J)Z

    move-result v0

    if-eqz v0, :cond_68

    :cond_67
    new-instance v0, Lf62/dq;

    new-instance v1, Lf60/dk;

    invoke-static/range {p3 .. p3}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->BD(Ljava/lang/Throwable;)Ld27/c;

    move-result-object v2

    invoke-direct {v1, v2}, Lf60/dk;-><init>(Ld27/d;)V

    invoke-direct {v0, v1}, Lf62/dq;-><init>(Lf60/f6;)V

    invoke-virtual {v12, v0}, Lg04/bf;->D(Lg04/b6;)V

    :cond_68
    return-void

    :pswitch_d
    invoke-virtual/range {p1 .. p1}, Lg04/bf;->B()V

    check-cast v11, Lf62/jc;

    iget-object v0, v11, Lf62/jc;->B:Lg04/f;

    invoke-virtual {v0}, Lg04/f;->DW()Lf88/kt;

    move-result-object v0

    if-eqz v0, :cond_69

    iget-object v0, v0, Lf88/kt;->CK:Ljava/lang/Long;

    if-eqz v0, :cond_69

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    cmp-long v0, v9, v0

    const/4 v3, 0x1

    if-eqz v0, :cond_6a

    :cond_69
    const/4 v3, 0x0

    :cond_6a
    invoke-virtual {v14, v9, v10}, Ld87/b4;->Q(J)Ld87/t;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_6b

    invoke-virtual {v0}, Ld87/t;->P()Ld87/z;

    move-result-object v1

    :cond_6b
    const/4 v0, 0x1

    if-nez v1, :cond_6c

    const/4 v0, 0x0

    :cond_6c
    move-object v12, v13

    if-eqz v6, :cond_6e

    if-eqz v3, :cond_6d

    invoke-static/range {p1 .. p1}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->DN(Lg04/bf;)V

    :cond_6d
    move-wide v10, v9

    move-object/from16 v9, p1

    const/4 v13, 0x1

    const/4 v14, 0x0

    const/4 v15, 0x0

    invoke-static/range {v8 .. v15}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->B2(Lf62/dm;Lg04/bf;JLjava/lang/Throwable;ZLd27/d;Lf60/d4;)V

    return-void

    :cond_6e
    if-eqz v0, :cond_6f

    if-nez v3, :cond_6f

    move-wide v10, v9

    move-object/from16 v9, p1

    const/4 v13, 0x0

    invoke-static/range {v8 .. v13}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->B(Lf62/dm;Lg04/bf;JLjava/lang/Throwable;Ld27/d;)V

    return-void

    :cond_6f
    invoke-static {v8, v11, v9, v10}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->DC(Lf62/dm;Lf62/jc;J)Z

    move-result v0

    if-eqz v0, :cond_71

    if-eqz v3, :cond_70

    invoke-static/range {p1 .. p1}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->DN(Lg04/bf;)V

    :cond_70
    move-wide v10, v9

    move-object/from16 v9, p1

    const/4 v13, 0x0

    invoke-static/range {v8 .. v13}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->B(Lf62/dm;Lg04/bf;JLjava/lang/Throwable;Ld27/d;)V

    return-void

    :cond_71
    if-eqz v3, :cond_72

    invoke-static {v11}, Lg04/b8;->H(Lg04/h;)V

    :cond_72
    invoke-static {v8, v11, v9, v10}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->D2(Lf62/dm;Lf62/jc;J)Lf88/kt;

    move-result-object v0

    if-eqz v0, :cond_73

    iget-boolean v0, v0, Lf88/kt;->JZ:Z

    const/4 v1, 0x1

    if-eq v0, v1, :cond_74

    :cond_73
    iget-object v0, v8, Lf62/dm;->MD:Ljava/util/HashSet;

    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v0

    const/4 v3, 0x0

    if-eqz v0, :cond_75

    :cond_74
    const/4 v3, 0x1

    :cond_75
    invoke-static {v8, v11, v13}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->B0(Lf62/dm;Lf62/jc;Ljava/lang/Throwable;)Z

    move-result v0

    if-nez v0, :cond_76

    iget-object v0, v4, Lf78/g;->C:Ljava/lang/String;

    invoke-static {v0}, Lf60/gz;->H(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_77

    invoke-virtual {v8, v11}, Lf62/dm;->DN(Lf62/jc;)Z

    move-result v0

    if-eqz v0, :cond_77

    instance-of v0, v13, Lcom/anthropic/claude/bardhub/BardError$Retryable;

    if-eqz v0, :cond_77

    sget-object v0, Lf70/v;->B:Lq14/w;

    invoke-static/range {p3 .. p3}, Lf70/v;->H(Ljava/lang/Throwable;)Li28/b;

    move-result-object v0

    sget-object v1, Li28/b;->K1:Li28/b;

    if-ne v0, v1, :cond_77

    :cond_76
    sget-object v0, Lf70/v;->B:Lq14/w;

    invoke-static/range {p3 .. p3}, Lf70/v;->B5(Ljava/lang/Throwable;)Ljava/lang/Boolean;

    move-result-object v0

    iget-object v1, v8, Lf62/dm;->CJ:Lf62/h3;

    iget-object v1, v1, Lf62/h3;->BK:Lf11/l;

    invoke-virtual {v1, v0}, Lf11/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v1, v11, Lf62/jc;->B:Lg04/f;

    iget-object v1, v1, Lg04/f;->N:Lf75/q;

    invoke-virtual {v1, v0, v3}, Lf75/q;->W(Ljava/lang/Boolean;Z)V

    :cond_77
    invoke-static {v8, v11, v9, v10}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->D2(Lf62/dm;Lf62/jc;J)Lf88/kt;

    move-result-object v16

    const/4 v14, 0x0

    if-eqz v16, :cond_7d

    invoke-static {v8, v11, v13}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->B0(Lf62/dm;Lf62/jc;Ljava/lang/Throwable;)Z

    move-result v0

    if-nez v0, :cond_7b

    iget-boolean v0, v4, Lf78/g;->D:Z

    if-eqz v0, :cond_78

    invoke-virtual/range {p0 .. p0}, Lf62/dm;->DL()Z

    move-result v0

    if-nez v0, :cond_78

    invoke-static/range {p3 .. p3}, Lf70/v;->S(Ljava/lang/Throwable;)Z

    move-result v0

    if-nez v0, :cond_7b

    :cond_78
    invoke-virtual/range {v16 .. v16}, Lf88/kt;->D()Ljava/lang/String;

    move-result-object v4

    invoke-static {v8, v9, v10, v13}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->D7(Lf62/dm;JLjava/lang/Throwable;)Z

    move-result v5

    invoke-static {v8, v9, v10, v13}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->D8(Lf62/dm;JLjava/lang/Throwable;)Z

    move-result v0

    if-eqz v0, :cond_79

    invoke-virtual/range {p0 .. p0}, Lf62/dm;->DL()Z

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_7a

    if-eqz v3, :cond_7a

    :cond_79
    const/4 v1, 0x0

    :cond_7a
    invoke-static {v13, v4, v5, v1}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->D(Ljava/lang/Throwable;Ljava/lang/String;ZZ)Lf60/d4;

    move-result-object v14

    goto :goto_a

    :cond_7b
    if-nez v3, :cond_7c

    invoke-static {v8, v11, v13}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->B0(Lf62/dm;Lf62/jc;Ljava/lang/Throwable;)Z

    move-result v0

    if-eqz v0, :cond_7c

    invoke-virtual/range {v16 .. v16}, Lf88/kt;->D()Ljava/lang/String;

    move-result-object v0

    invoke-static {v8, v9, v10, v13}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->D8(Lf62/dm;JLjava/lang/Throwable;)Z

    move-result v1

    const/4 v3, 0x4

    invoke-static {v13, v0, v5, v1, v3}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->F(Ljava/lang/Throwable;Ljava/lang/String;ZZI)Lf60/d4;

    move-result-object v0

    const/16 v1, 0xff

    invoke-static {v0, v5, v5, v1}, Lf60/d4;->B38(Lf60/d4;Ljava/lang/String;ZI)Lf60/d4;

    move-result-object v14

    goto :goto_a

    :cond_7c
    new-instance v0, Lcom/anthropic/claude/conversation/bardhub/RefusedForThisAttempt;

    sget-object v1, Lf70/v;->B:Lq14/w;

    invoke-static/range {p3 .. p3}, Lf70/v;->B(Ljava/lang/Throwable;)Lcom/anthropic/claude/api/errors/b;

    move-result-object v1

    invoke-direct {v0, v1}, Lcom/anthropic/claude/conversation/bardhub/RefusedForThisAttempt;-><init>(Lcom/anthropic/claude/api/errors/b;)V

    invoke-virtual/range {v16 .. v16}, Lf88/kt;->D()Ljava/lang/String;

    move-result-object v1

    const/16 v4, 0x8

    invoke-static {v0, v1, v3, v5, v4}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->F(Ljava/lang/Throwable;Ljava/lang/String;ZZI)Lf60/d4;

    move-result-object v14

    :cond_7d
    :goto_a
    move-object v7, v8

    move-object/from16 v8, p1

    move-object v11, v13

    const/4 v12, 0x0

    const/4 v13, 0x0

    invoke-static/range {v7 .. v14}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->B2(Lf62/dm;Lg04/bf;JLjava/lang/Throwable;ZLd27/d;Lf60/d4;)V

    return-void

    :cond_7e
    const-string v0, "a request without a mutation id reached the mutation queue"

    invoke-static {v0}, Lp99/d;->Q(Ljava/lang/String;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_d
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_b
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_b
        :pswitch_5
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_4
        :pswitch_3
        :pswitch_3
        :pswitch_2
        :pswitch_0
        :pswitch_1
    .end packed-switch
.end method

.method public static final C0(Lf62/dm;Ljava/lang/String;)Z
    .locals 4

    iget-object v0, p0, Lf62/dm;->LB:Le37/c6;

    iget-object v0, v0, Le37/c6;->K:Ljava/lang/Object;

    check-cast v0, Ld88/c;

    iget-object v2, v0, Ld88/c;->B:Lc61/kw;

    const/4 v3, 0x0

    if-eqz v2, :cond_1

    iget-object v0, v2, Lc61/kw;->CM:Lc61/kq;

    sget-object v1, Lc61/kq;->CN:Lc61/kq;

    if-eq v0, v1, :cond_0

    const/4 v2, 0x0

    :cond_0
    if-eqz v2, :cond_1

    iget-object v3, v2, Lc61/kw;->KN:Ljava/lang/String;

    :cond_1
    invoke-static {p0, p1}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->C1(Lf62/dm;Ljava/lang/String;)Lp78/r;

    move-result-object p1

    invoke-interface {p1}, Lp78/r;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lc61/c68;

    invoke-virtual {v2}, Lc61/c68;->W()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v3}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    iget-object v0, p0, Lf62/dm;->LM:Le92/hm;

    iget-object v0, v0, Le92/hm;->CG:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    invoke-static {v2, v0}, Lf70/b5;->D(Lc61/c68;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_2

    :cond_3
    const/4 v0, 0x1

    return v0

    :cond_4
    const/4 v0, 0x0

    return v0
.end method

.method public static final C1(Lf62/dm;Ljava/lang/String;)Lp78/r;
    .locals 4

    invoke-static {p0, p1}, Lf76/bj;->B3(Lf62/dm;Ljava/lang/String;)Lc61/c68;

    move-result-object v3

    if-eqz v3, :cond_1

    invoke-static {v3}, Ld88/f;->K(Lc61/c68;)Z

    move-result v0

    if-nez v0, :cond_0

    const/4 v3, 0x0

    :cond_0
    if-eqz v3, :cond_1

    iget-object p0, p0, Lf62/dm;->LB:Le37/c6;

    iget-object v0, p0, Le37/c6;->K:Ljava/lang/Object;

    check-cast v0, Ld88/c;

    iget-object v0, v0, Ld88/c;->C:Ljava/util/LinkedHashMap;

    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    new-instance v1, Lp52/b0;

    const/4 v2, 0x1

    invoke-direct {v1, v0, v2}, Lp52/b0;-><init>(Ljava/lang/Object;B)V

    new-instance v0, Lf44/mp;

    const/16 v2, 0x19

    invoke-direct {v0, v3, v2}, Lf44/mp;-><init>(Ljava/lang/Object;B)V

    invoke-static {v1, v0}, Lp78/t;->BR(Lp78/r;Lp69/g;)Lp78/l;

    move-result-object v0

    return-object v0

    :cond_1
    sget-object v0, Lp78/j;->B:Lp78/j;

    return-object v0
.end method

.method public static final C2(Lf62/jc;Lf88/tp;)Ljava/lang/String;
    .locals 7

    invoke-virtual {p0}, Lf62/jc;->C3()Ljava/lang/String;

    move-result-object v0

    const/4 v6, 0x0

    if-eqz v0, :cond_6

    new-instance v3, Lk32/d5;

    invoke-direct {v3, v0}, Lk32/d5;-><init>(Ljava/lang/String;)V

    iget-object v0, v3, Lk32/d5;->B:Ljava/lang/String;

    invoke-virtual {p0}, Lf62/jc;->BL()Lf88/dx;

    move-result-object v1

    iget-object v1, v1, Lf88/dx;->B:Lp83/l;

    invoke-static {v1, v0}, Ld98/fq;->H(Lp83/l;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lf88/k3;

    if-eqz v0, :cond_0

    iget-object v0, v0, Lf88/k3;->C4:Ljava/lang/String;

    if-eqz v0, :cond_1

    :cond_0
    const/4 v3, 0x0

    :cond_1
    const/4 v4, 0x0

    if-eqz v3, :cond_2

    iget-object v4, v3, Lk32/d5;->B:Ljava/lang/String;

    :cond_2
    if-eqz v4, :cond_6

    invoke-virtual {p0}, Lf62/jc;->BL()Lf88/dx;

    move-result-object v0

    iget-object v0, v0, Lf88/dx;->B:Lp83/l;

    iget-object v1, p1, Lf88/tp;->C:Ljava/lang/String;

    invoke-static {v0, v1}, Ld98/fq;->B4(Lp83/l;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_6

    invoke-virtual {p0}, Lf62/jc;->BL()Lf88/dx;

    move-result-object v0

    invoke-static {v0, p1}, Lg04/b8;->BL(Lf88/dx;Lf88/tp;)Ljava/util/ArrayList;

    move-result-object v0

    invoke-static {v0}, Lp52/b2;->DR(Ljava/lang/Iterable;)Ljava/util/HashSet;

    move-result-object v5

    invoke-virtual {p0}, Lf62/jc;->BL()Lf88/dx;

    move-result-object v0

    iget-object v0, v0, Lf88/dx;->B:Lp83/l;

    invoke-virtual {p1}, Lf88/tp;->C()Ljava/lang/String;

    move-result-object p1

    invoke-static {v0, p1}, Ld98/fq;->H(Lp83/l;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lf88/k3;

    const/4 v3, 0x0

    if-eqz v0, :cond_3

    iget-object v3, v0, Lf88/k3;->C:Ljava/lang/String;

    :cond_3
    new-instance p1, Lk32/d5;

    invoke-direct {p1, v4}, Lk32/d5;-><init>(Ljava/lang/String;)V

    iget-object v0, p1, Lk32/d5;->B:Ljava/lang/String;

    invoke-virtual {p0}, Lf62/jc;->BL()Lf88/dx;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, Lf88/dw;

    invoke-direct {v1, p0, v0, v6}, Lf88/dw;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    new-instance v0, Lf53/d4;

    const/4 v2, 0x6

    invoke-direct {v0, v3, v2}, Lf53/d4;-><init>(Ljava/lang/String;B)V

    new-instance v2, Lp78/d;

    const/4 v3, 0x1

    invoke-direct {v2, v1, v0, v3}, Lp78/d;-><init>(Lp78/r;Lp69/g;B)V

    new-instance p0, Lp78/k;

    invoke-direct {p0, v2}, Lp78/k;-><init>(Lp78/d;)V

    :cond_4
    invoke-virtual {p0}, Lp78/k;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_5

    invoke-virtual {p0}, Lp78/k;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lf88/k3;

    iget-object v0, v0, Lf88/k3;->B:Ljava/lang/String;

    invoke-static {v0, v5}, Ld54/ss;->B7(Ljava/lang/String;Ljava/util/HashSet;)Z

    move-result v0

    if-eqz v0, :cond_4

    goto :goto_0

    :cond_5
    const/4 p1, 0x0

    :goto_0
    if-eqz p1, :cond_6

    iget-object v0, p1, Lk32/d5;->B:Ljava/lang/String;

    return-object v0

    :cond_6
    return-object v6
.end method

.method public static final C3(Lf62/dm;Lg04/bf;)V
    .locals 10

    iget-object v5, p0, Lf62/dm;->L2:Ld87/b4;

    invoke-virtual {p1}, Lg04/bf;->B()V

    iget-object v4, p1, Lg04/bf;->C:Lf60/db;

    check-cast v4, Lf62/jc;

    invoke-static {v4}, Lf62/jd;->C(Lf62/jc;)Lf88/kv;

    move-result-object v0

    if-eqz v0, :cond_6

    iget-object v0, v0, Lf88/kv;->G:Ljava/lang/Long;

    if-eqz v0, :cond_6

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v6

    invoke-virtual {p0}, Lf62/dm;->DC()Ld87/t;

    move-result-object v3

    if-eqz v3, :cond_0

    invoke-virtual {v3}, Ld87/t;->M()Ld87/s;

    move-result-object v0

    sget-object v1, Ld87/s;->KG:Ld87/s;

    if-eq v0, v1, :cond_0

    invoke-static {p0, v4, v3}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->D5(Lf62/dm;Lf62/jc;Ld87/t;)Z

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual {v3}, Ld87/t;->P()Ld87/z;

    move-result-object v0

    instance-of v0, v0, Ld87/x;

    if-nez v0, :cond_1

    :cond_0
    const/4 v3, 0x0

    :cond_1
    if-eqz v3, :cond_2

    new-instance v0, Lf62/fw;

    invoke-virtual {v3}, Ld87/t;->W()J

    move-result-wide v1

    invoke-direct {v0, v1, v2}, Lf62/fw;-><init>(J)V

    invoke-virtual {p1, v0}, Lg04/bf;->D(Lg04/b6;)V

    return-void

    :cond_2
    iget-object v3, p0, Lf62/dm;->MF:Lf62/cl;

    if-eqz v3, :cond_6

    invoke-virtual {v3}, Lf62/cl;->B39()J

    move-result-wide v0

    iget-object v2, p0, Lf62/dm;->MJ:Ljava/lang/Long;

    if-eqz v2, :cond_3

    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    move-result-wide v8

    cmp-long v0, v0, v8

    if-nez v0, :cond_3

    const/4 v3, 0x0

    :cond_3
    if-eqz v3, :cond_6

    invoke-virtual {v3}, Lf62/cl;->B38()Z

    move-result v0

    if-nez v0, :cond_6

    invoke-virtual {v3}, Lf62/cl;->B39()J

    move-result-wide v0

    invoke-static {p0, v4, v0, v1}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->D2(Lf62/dm;Lf62/jc;J)Lf88/kt;

    move-result-object p0

    if-eqz p0, :cond_6

    iget-object v0, p0, Lf88/kt;->KB:Lf88/m0;

    invoke-interface {v0}, Lf88/m0;->isOpen()Z

    move-result v1

    if-eqz v1, :cond_6

    sget-object v1, Lf88/lw;->CH:Lf88/lw;

    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_6

    invoke-virtual {v4}, Lf62/jc;->J()Lf60/dd;

    move-result-object v0

    invoke-static {v0}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->D6(Lf60/dd;)Z

    move-result v0

    if-eqz v0, :cond_6

    invoke-virtual {v5}, Ld87/b4;->K()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_5

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_4
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_5

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ld87/t;

    invoke-virtual {v3}, Ld87/t;->W()J

    move-result-wide v0

    cmp-long v0, v0, v6

    if-gez v0, :cond_4

    invoke-virtual {v3}, Ld87/t;->H()Ld87/r;

    move-result-object v0

    if-nez v0, :cond_4

    invoke-virtual {v3}, Ld87/t;->K()Z

    move-result v0

    if-nez v0, :cond_4

    invoke-virtual {v3}, Ld87/t;->W()J

    move-result-wide v0

    invoke-virtual {v5, v0, v1}, Ld87/b4;->N(J)Z

    move-result v0

    if-nez v0, :cond_4

    invoke-virtual {v3}, Ld87/t;->M()Ld87/s;

    move-result-object v0

    sget-object v1, Ld87/s;->CK:Ld87/s;

    if-eq v0, v1, :cond_4

    invoke-virtual {v3}, Ld87/t;->M()Ld87/s;

    move-result-object v0

    sget-object v1, Ld87/s;->CL:Ld87/s;

    if-eq v0, v1, :cond_4

    invoke-virtual {v3}, Ld87/t;->M()Ld87/s;

    move-result-object v0

    sget-object v1, Ld87/s;->K6:Ld87/s;

    if-eq v0, v1, :cond_4

    goto :goto_0

    :cond_5
    new-instance v0, Lf62/gg;

    invoke-direct {v0, v6, v7}, Lf62/gg;-><init>(J)V

    invoke-virtual {p1, v0}, Lg04/bf;->D(Lg04/b6;)V

    :cond_6
    :goto_0
    return-void
.end method

.method public static final C4(Lf62/dm;J)V
    .locals 5

    iget-object v0, p0, Lf62/dm;->L2:Ld87/b4;

    iget-object v0, v0, Ld87/b4;->K:Lj4/x;

    invoke-static {v0}, Lj4/z;->G(Lj4/x;)Lj4/b7;

    move-result-object v0

    iget-object v0, v0, Lj4/b7;->D:Li5/c;

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lp52/h;->listIterator(I)Ljava/util/ListIterator;

    move-result-object v4

    :cond_0
    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Ld87/b2;

    invoke-virtual {v1}, Ld87/b2;->B39()J

    move-result-wide v1

    cmp-long v1, v1, p1

    if-nez v1, :cond_0

    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_2

    iget-object p0, p0, Lf62/dm;->L2:Ld87/b4;

    iget-object v0, p0, Ld87/b4;->K:Lj4/x;

    invoke-static {v3}, Lp52/b2;->DZ(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v1

    check-cast v1, Ljava/util/Collection;

    invoke-virtual {v0, v1}, Lj4/x;->removeAll(Ljava/util/Collection;)Z

    :cond_2
    return-void
.end method

.method public static final C5(Lf62/dm;Lg04/bf;Lf88/kt;Lc61/c68;)V
    .locals 6

    if-eqz p3, :cond_4

    invoke-static {p3}, Ld88/f;->K(Lc61/c68;)Z

    move-result p3

    const/4 v0, 0x1

    if-ne p3, v0, :cond_4

    invoke-virtual {p1}, Lg04/bf;->B()V

    iget-object v2, p1, Lg04/bf;->C:Lf60/db;

    check-cast v2, Lf62/jc;

    iget-object v5, p2, Lf88/kt;->CK:Ljava/lang/Long;

    iget-object v3, p2, Lf88/kt;->CG:Lf88/k3;

    iget-boolean v4, p2, Lf88/kt;->K9:Z

    iget-object v0, v2, Lf62/jc;->B:Lg04/f;

    invoke-virtual {v0}, Lg04/f;->DW()Lf88/kt;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    iget-object v1, v0, Lf88/kt;->CK:Ljava/lang/Long;

    :cond_0
    invoke-static {v5, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v4, :cond_2

    invoke-static {p0, p2}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->DB(Lf62/dm;Lf88/kt;)Z

    move-result v0

    if-eqz v0, :cond_2

    if-eqz v5, :cond_1

    invoke-static {p1}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->DN(Lg04/bf;)V

    :cond_1
    iget-object v0, v3, Lf88/k3;->B:Ljava/lang/String;

    invoke-static {v2, v0}, Lf89/p;->BW(Lg04/h;Ljava/lang/String;)V

    return-void

    :cond_2
    iget-boolean v0, p0, Lf62/dm;->KR:Z

    if-eqz v0, :cond_4

    invoke-virtual {v2}, Lf62/jc;->R()Z

    move-result v0

    if-nez v0, :cond_4

    iget-object v0, p2, Lf88/kt;->CF:Lf88/k3;

    if-eqz v0, :cond_4

    if-nez v4, :cond_3

    invoke-static {p0, p2}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->DB(Lf62/dm;Lf88/kt;)Z

    move-result p0

    if-eqz p0, :cond_4

    :cond_3
    iget-object v0, v3, Lf88/k3;->B:Ljava/lang/String;

    invoke-static {v2, v0}, Lf89/p;->BP(Lg04/h;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_4

    if-eqz v5, :cond_4

    invoke-static {p1}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->DN(Lg04/bf;)V

    :cond_4
    return-void
.end method

.method public static final C6(Lf62/dm;Ljava/lang/String;)Z
    .locals 1

    invoke-static {p0, p1}, Lf76/bj;->B3(Lf62/dm;Ljava/lang/String;)Lc61/c68;

    move-result-object p0

    const/4 p1, 0x0

    if-eqz p0, :cond_0

    invoke-static {p0}, Ld88/f;->K(Lc61/c68;)Z

    move-result p0

    const/4 v0, 0x1

    xor-int/2addr p0, v0

    if-ne p0, v0, :cond_0

    return v0

    :cond_0
    return p1
.end method

.method public static final C7(Lf62/dm;Lg04/bf;)V
    .locals 8

    invoke-virtual {p1}, Lg04/bf;->B()V

    iget-object v0, p1, Lg04/bf;->C:Lf60/db;

    check-cast v0, Lf62/jc;

    iget-object v0, v0, Lf62/jc;->B:Lg04/f;

    invoke-virtual {v0}, Lg04/f;->C9()Lp83/j;

    move-result-object v0

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_0
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, Lf88/kt;

    if-eqz v1, :cond_0

    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v7

    const/4 v2, 0x0

    :cond_2
    :goto_1
    if-ge v2, v7, :cond_3

    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v6

    add-int/lit8 v2, v2, 0x1

    move-object v5, v6

    check-cast v5, Lf88/kt;

    iget-object v0, v5, Lf88/kt;->KB:Lf88/m0;

    invoke-interface {v0}, Lf88/m0;->isOpen()Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, v5, Lf88/kt;->KB:Lf88/m0;

    sget-object v1, Lf88/lw;->CH:Lf88/lw;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, Lf62/dm;->ML:Lf78/q;

    iget-object v1, v5, Lf88/kt;->CK:Ljava/lang/Long;

    invoke-virtual {v0, v1}, Lf78/q;->B(Ljava/lang/Long;)Z

    move-result v0

    if-nez v0, :cond_2

    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_3
    new-instance p0, Ljava/util/HashSet;

    invoke-direct {p0}, Ljava/util/HashSet;-><init>()V

    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v3

    const/4 v2, 0x0

    :cond_4
    :goto_2
    if-ge v2, v3, :cond_5

    invoke-virtual {v4, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    add-int/lit8 v2, v2, 0x1

    check-cast v0, Lf88/kt;

    iget-object v0, v0, Lf88/kt;->CK:Ljava/lang/Long;

    if-eqz v0, :cond_4

    invoke-virtual {p0, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_5
    invoke-virtual {p0}, Ljava/util/HashSet;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_6

    new-instance v0, Lf62/fx;

    invoke-direct {v0, p0}, Lf62/fx;-><init>(Ljava/util/HashSet;)V

    invoke-virtual {p1, v0}, Lg04/bf;->D(Lg04/b6;)V

    :cond_6
    return-void
.end method

.method public static final C8(Lc61/kw;)Ljava/util/Set;
    .locals 2

    const/4 v0, 0x0

    if-eqz p0, :cond_0

    iget-object v0, p0, Lc61/kw;->CM:Lc61/kq;

    :cond_0
    sget-object v1, Lc61/kq;->CK:Lc61/kq;

    if-eq v0, v1, :cond_2

    const/4 v0, 0x0

    if-eqz p0, :cond_1

    iget-object v0, p0, Lc61/kw;->CM:Lc61/kq;

    :cond_1
    sget-object v1, Lc61/kq;->CN:Lc61/kq;

    if-eq v0, v1, :cond_2

    sget-object v0, Lp52/bc_;->CF:Lp52/bc_;

    return-object v0

    :cond_2
    invoke-static {p0}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->DH(Lc61/kw;)Ljava/util/Set;

    move-result-object v0

    return-object v0
.end method

.method public static final C9(Lf62/dm;Ljava/util/Set;Ljava/lang/String;Ljava/lang/String;)Z
    .locals 2

    move-object v0, p1

    check-cast v0, Ljava/util/Collection;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_2

    move-object v1, p1

    check-cast v1, Ljava/lang/Iterable;

    invoke-static {v1, p2}, Lp52/b2;->BQ(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    invoke-interface {p1, p3}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_1

    const/4 v0, 0x0

    if-eqz p2, :cond_0

    invoke-static {p0, p2}, Lf76/bj;->B3(Lf62/dm;Ljava/lang/String;)Lc61/c68;

    move-result-object p0

    if-eqz p0, :cond_0

    invoke-virtual {p0}, Lc61/c68;->W()Ljava/lang/String;

    move-result-object v0

    :cond_0
    invoke-static {v1, v0}, Lp52/b2;->BQ(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    :cond_1
    const/4 v0, 0x1

    return v0

    :cond_2
    const/4 v0, 0x0

    return v0
.end method

.method public static final CB(Ljava/lang/String;Ljava/util/Collection;)Ljava/lang/String;
    .locals 6

    const/4 v0, 0x0

    :goto_0
    add-int/lit8 v5, v0, 0x1

    invoke-interface {p1}, Ljava/util/Collection;->size()I

    move-result v1

    if-ge v0, v1, :cond_3

    move-object v0, p1

    check-cast v0, Ljava/lang/Iterable;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    const/4 v2, 0x0

    if-eqz v0, :cond_2

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, Lf88/k3;

    iget-boolean v0, v3, Lf88/k3;->M:Z

    if-nez v0, :cond_0

    iget-object v0, v3, Lf88/k3;->D:Lc84/d0;

    sget-object v1, Lc84/d0;->CG:Lc84/d0;

    if-ne v0, v1, :cond_0

    invoke-static {v3}, Lf70/b5;->X(Lf88/k3;)Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, v3, Lf88/k3;->C:Ljava/lang/String;

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    invoke-virtual {v0, p0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    :cond_1
    if-eqz v1, :cond_0

    :cond_2
    check-cast v2, Lf88/k3;

    if-eqz v2, :cond_3

    iget-object p0, v2, Lf88/k3;->B:Ljava/lang/String;

    move v0, v5

    goto :goto_0

    :cond_3
    return-object p0
.end method

.method public static final CC(Lf62/dm;Lf62/jc;JLjava/lang/String;Ljava/lang/String;Z)Lf73/v;
    .locals 14

    .line 1
    invoke-virtual {p1}, Lf62/jc;->FL()Lf62/k0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    iget-object v8, p1, Lf62/jc;->CD:Lh9/cg;

    .line 6
    .line 7
    iget-object v3, v0, Lf62/k0;->G:Lc61/kw;

    .line 8
    .line 9
    iget-boolean v9, v0, Lf62/k0;->B7:Z

    .line 10
    .line 11
    const/4 v4, 0x0

    .line 12
    if-eqz v3, :cond_0

    .line 13
    .line 14
    invoke-static {v3}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->DH(Lc61/kw;)Ljava/util/Set;

    .line 15
    .line 16
    .line 17
    move-result-object v4

    .line 18
    :cond_0
    sget-object v6, Lp52/bc_;->CF:Lp52/bc_;

    .line 19
    .line 20
    if-nez v4, :cond_1

    .line 21
    .line 22
    move-object v4, v6

    .line 23
    :cond_1
    move-object/from16 v12, p4

    .line 24
    .line 25
    move-object/from16 v13, p5

    .line 26
    .line 27
    const/4 v5, 0x0

    .line 28
    if-eqz v3, :cond_3

    .line 29
    .line 30
    iget-object v7, v3, Lc61/kw;->KN:Ljava/lang/String;

    .line 31
    .line 32
    iget-object v0, v3, Lc61/kw;->KP:Ljava/lang/String;

    .line 33
    .line 34
    invoke-static {v0, v13}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 35
    .line 36
    .line 37
    move-result v0

    .line 38
    if-eqz v0, :cond_3

    .line 39
    .line 40
    if-eqz v7, :cond_2

    .line 41
    .line 42
    invoke-virtual {v7}, Ljava/lang/String;->length()I

    .line 43
    .line 44
    .line 45
    move-result v0

    .line 46
    if-eqz v0, :cond_2

    .line 47
    .line 48
    invoke-virtual {v7, v12}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 49
    .line 50
    .line 51
    move-result v0

    .line 52
    if-eqz v0, :cond_3

    .line 53
    .line 54
    :cond_2
    const/4 v5, 0x1

    .line 55
    :cond_3
    if-nez p6, :cond_4

    .line 56
    .line 57
    if-eqz v5, :cond_28

    .line 58
    .line 59
    :cond_4
    const/4 v7, 0x0

    .line 60
    if-eqz v9, :cond_6

    .line 61
    .line 62
    invoke-virtual {v8}, Lh9/cg;->N()J

    .line 63
    .line 64
    .line 65
    move-result-wide v0

    .line 66
    cmp-long v0, v0, p2

    .line 67
    .line 68
    if-ltz v0, :cond_7

    .line 69
    .line 70
    :cond_5
    const/4 v7, 0x1

    .line 71
    goto :goto_0

    .line 72
    :cond_6
    iget-object v0, p1, Lf62/jc;->CC:Lh9/cg;

    .line 73
    .line 74
    invoke-virtual {v0}, Lh9/cg;->N()J

    .line 75
    .line 76
    .line 77
    move-result-wide v0

    .line 78
    cmp-long v0, v0, p2

    .line 79
    .line 80
    if-gez v0, :cond_5

    .line 81
    .line 82
    :cond_7
    :goto_0
    if-nez v5, :cond_8

    .line 83
    .line 84
    if-nez v7, :cond_8

    .line 85
    .line 86
    iget-object v0, p1, Lf62/jc;->CF:Lh9/cj;

    .line 87
    .line 88
    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    check-cast v0, Ljava/util/Set;

    .line 93
    .line 94
    invoke-static {v13, v0}, Ld54/ss;->B8(Ljava/lang/String;Ljava/util/Set;)Z

    .line 95
    .line 96
    .line 97
    move-result v0

    .line 98
    const/4 v10, 0x0

    .line 99
    if-eqz v0, :cond_9

    .line 100
    .line 101
    :cond_8
    const/4 v10, 0x1

    .line 102
    :cond_9
    if-nez v10, :cond_c

    .line 103
    .line 104
    if-eqz p4, :cond_b

    .line 105
    .line 106
    invoke-static {p0, v12}, Lf76/bj;->B3(Lf62/dm;Ljava/lang/String;)Lc61/c68;

    .line 107
    .line 108
    .line 109
    move-result-object v0

    .line 110
    if-eqz v0, :cond_b

    .line 111
    .line 112
    invoke-virtual {v0}, Lc61/c68;->S()Ljava/util/List;

    .line 113
    .line 114
    .line 115
    move-result-object v0

    .line 116
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 117
    .line 118
    .line 119
    move-result v1

    .line 120
    if-nez v1, :cond_b

    .line 121
    .line 122
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 123
    .line 124
    .line 125
    move-result-object v11

    .line 126
    :cond_a
    invoke-interface {v11}, Ljava/util/Iterator;->hasNext()Z

    .line 127
    .line 128
    .line 129
    move-result v0

    .line 130
    if-eqz v0, :cond_b

    .line 131
    .line 132
    invoke-interface {v11}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    move-result-object v0

    .line 136
    check-cast v0, Lp48/c;

    .line 137
    .line 138
    invoke-virtual {v0}, Lp48/c;->D()Ljava/lang/String;

    .line 139
    .line 140
    .line 141
    move-result-object v0

    .line 142
    sget-object v1, Lc61/b68;->K9:Lc61/b65;

    .line 143
    .line 144
    iget-object v1, v1, Lp48/r;->C:Ljava/lang/String;

    .line 145
    .line 146
    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 147
    .line 148
    .line 149
    move-result v0

    .line 150
    if-eqz v0, :cond_a

    .line 151
    .line 152
    goto :goto_1

    .line 153
    :cond_b
    const/4 v11, 0x0

    .line 154
    goto :goto_2

    .line 155
    :cond_c
    :goto_1
    const/4 v11, 0x1

    .line 156
    :goto_2
    if-nez v5, :cond_e

    .line 157
    .line 158
    iget-object v0, p0, Lf62/dm;->L2:Ld87/b4;

    .line 159
    .line 160
    move-wide/from16 v1, p2

    .line 161
    .line 162
    invoke-virtual {v0, v1, v2}, Ld87/b4;->Q(J)Ld87/t;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    const/4 v1, 0x0

    .line 167
    if-eqz v0, :cond_d

    .line 168
    .line 169
    invoke-virtual {v0}, Ld87/t;->M()Ld87/s;

    .line 170
    .line 171
    .line 172
    move-result-object v1

    .line 173
    :cond_d
    sget-object v0, Ld87/s;->CK:Ld87/s;

    .line 174
    .line 175
    const/4 v2, 0x0

    .line 176
    if-ne v1, v0, :cond_f

    .line 177
    .line 178
    :cond_e
    const/4 v2, 0x1

    .line 179
    :cond_f
    if-eqz v3, :cond_10

    .line 180
    .line 181
    invoke-static {p0, p1, v3, v12, v13}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->B7(Lf62/dm;Lf62/jc;Lc61/kw;Ljava/lang/String;Ljava/lang/String;)Z

    .line 182
    .line 183
    .line 184
    move-result v0

    .line 185
    const/4 v1, 0x1

    .line 186
    if-nez v0, :cond_11

    .line 187
    .line 188
    :cond_10
    const/4 v1, 0x0

    .line 189
    :cond_11
    if-eqz v2, :cond_1e

    .line 190
    .line 191
    if-nez v11, :cond_12

    .line 192
    .line 193
    if-nez v1, :cond_12

    .line 194
    .line 195
    if-eqz p4, :cond_1e

    .line 196
    .line 197
    invoke-static {p0, v12}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->C0(Lf62/dm;Ljava/lang/String;)Z

    .line 198
    .line 199
    .line 200
    move-result v0

    .line 201
    if-eqz v0, :cond_1e

    .line 202
    .line 203
    :cond_12
    invoke-static {p0, p1, v12, v13}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->D4(Lf62/dm;Lf62/jc;Ljava/lang/String;Ljava/lang/String;)Z

    .line 204
    .line 205
    .line 206
    move-result v0

    .line 207
    if-eqz v0, :cond_1e

    .line 208
    .line 209
    if-eqz v3, :cond_16

    .line 210
    .line 211
    invoke-static {p0, p1, v3, v12, v13}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->B7(Lf62/dm;Lf62/jc;Lc61/kw;Ljava/lang/String;Ljava/lang/String;)Z

    .line 212
    .line 213
    .line 214
    move-result p1

    .line 215
    if-eqz p1, :cond_16

    .line 216
    .line 217
    iget-object p1, v3, Lc61/kw;->KN:Ljava/lang/String;

    .line 218
    .line 219
    if-eqz p1, :cond_15

    .line 220
    .line 221
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 222
    .line 223
    .line 224
    move-result v0

    .line 225
    if-gtz v0, :cond_13

    .line 226
    .line 227
    const/4 p1, 0x0

    .line 228
    :cond_13
    if-eqz p1, :cond_15

    .line 229
    .line 230
    if-eqz p4, :cond_15

    .line 231
    .line 232
    invoke-static {p0, v12}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->C1(Lf62/dm;Ljava/lang/String;)Lp78/r;

    .line 233
    .line 234
    .line 235
    move-result-object v0

    .line 236
    invoke-interface {v0}, Lp78/r;->iterator()Ljava/util/Iterator;

    .line 237
    .line 238
    .line 239
    move-result-object p2

    .line 240
    :cond_14
    invoke-interface/range {p2 .. p2}, Ljava/util/Iterator;->hasNext()Z

    .line 241
    .line 242
    .line 243
    move-result v0

    .line 244
    if-eqz v0, :cond_15

    .line 245
    .line 246
    invoke-interface/range {p2 .. p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 247
    .line 248
    .line 249
    move-result-object v0

    .line 250
    check-cast v0, Lc61/c68;

    .line 251
    .line 252
    invoke-virtual {v0}, Lc61/c68;->W()Ljava/lang/String;

    .line 253
    .line 254
    .line 255
    move-result-object v0

    .line 256
    invoke-static {v0, p1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 257
    .line 258
    .line 259
    move-result v0

    .line 260
    if-eqz v0, :cond_14

    .line 261
    .line 262
    goto :goto_3

    .line 263
    :cond_15
    sget-object v0, Lf73/v;->CM:Lf73/v;

    .line 264
    .line 265
    return-object v0

    .line 266
    :cond_16
    :goto_3
    const/4 v0, 0x0

    .line 267
    if-eqz v3, :cond_17

    .line 268
    .line 269
    iget-object v0, v3, Lc61/kw;->CM:Lc61/kq;

    .line 270
    .line 271
    :cond_17
    sget-object v1, Lc61/kq;->CJ:Lc61/kq;

    .line 272
    .line 273
    if-ne v0, v1, :cond_1d

    .line 274
    .line 275
    if-eqz v11, :cond_1d

    .line 276
    .line 277
    if-nez v10, :cond_18

    .line 278
    .line 279
    sget-object v0, Lf73/v;->CL:Lf73/v;

    .line 280
    .line 281
    return-object v0

    .line 282
    :cond_18
    if-nez v5, :cond_19

    .line 283
    .line 284
    if-nez v7, :cond_19

    .line 285
    .line 286
    sget-object v0, Lf73/v;->CK:Lf73/v;

    .line 287
    .line 288
    return-object v0

    .line 289
    :cond_19
    invoke-interface {v4}, Ljava/util/Set;->isEmpty()Z

    .line 290
    .line 291
    .line 292
    move-result v0

    .line 293
    if-eqz v0, :cond_1b

    .line 294
    .line 295
    if-eqz v9, :cond_1a

    .line 296
    .line 297
    sget-object v0, Lf73/v;->CP:Lf73/v;

    .line 298
    .line 299
    return-object v0

    .line 300
    :cond_1a
    sget-object v0, Lf73/v;->CH:Lf73/v;

    .line 301
    .line 302
    return-object v0

    .line 303
    :cond_1b
    invoke-static {p0, v4, v12, v13}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->C9(Lf62/dm;Ljava/util/Set;Ljava/lang/String;Ljava/lang/String;)Z

    .line 304
    .line 305
    .line 306
    move-result p0

    .line 307
    if-eqz p0, :cond_1c

    .line 308
    .line 309
    sget-object v0, Lf73/v;->CG:Lf73/v;

    .line 310
    .line 311
    return-object v0

    .line 312
    :cond_1c
    sget-object v0, Lf73/v;->CJ:Lf73/v;

    .line 313
    .line 314
    return-object v0

    .line 315
    :cond_1d
    sget-object v0, Lf73/v;->CN:Lf73/v;

    .line 316
    .line 317
    return-object v0

    .line 318
    :cond_1e
    if-eqz p6, :cond_28

    .line 319
    .line 320
    if-eqz p4, :cond_28

    .line 321
    .line 322
    iget-object v0, p1, Lf62/jc;->B:Lg04/f;

    .line 323
    .line 324
    invoke-virtual {v0}, Lg04/f;->BC()Lp83/l;

    .line 325
    .line 326
    .line 327
    move-result-object v0

    .line 328
    invoke-static {v0, v13}, Ld98/fq;->H(Lp83/l;Ljava/lang/String;)Ljava/lang/Object;

    .line 329
    .line 330
    .line 331
    move-result-object v0

    .line 332
    check-cast v0, Lf88/tp;

    .line 333
    .line 334
    const/4 v3, 0x0

    .line 335
    if-eqz v0, :cond_1f

    .line 336
    .line 337
    iget-object v3, v0, Lf88/tp;->F:Ljava/util/Set;

    .line 338
    .line 339
    :cond_1f
    if-nez v3, :cond_20

    .line 340
    .line 341
    move-object v3, v6

    .line 342
    :cond_20
    invoke-virtual {p1}, Lf62/jc;->FL()Lf62/k0;

    .line 343
    .line 344
    .line 345
    move-result-object p1

    .line 346
    iget-object v5, p1, Lf62/k0;->B6:Lc61/f20;

    .line 347
    .line 348
    if-eqz v5, :cond_28

    .line 349
    .line 350
    invoke-virtual {v8}, Lh9/cg;->N()J

    .line 351
    .line 352
    .line 353
    move-result-wide v0

    .line 354
    cmp-long v0, v0, p2

    .line 355
    .line 356
    if-ltz v0, :cond_28

    .line 357
    .line 358
    iget-object v4, p1, Lf62/k0;->J:Ljava/lang/String;

    .line 359
    .line 360
    iget-object v0, p1, Lf62/k0;->B:Lf60/dd;

    .line 361
    .line 362
    invoke-static {v0}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->BF(Lf60/dd;)Z

    .line 363
    .line 364
    .line 365
    move-result v0

    .line 366
    const/4 v2, 0x1

    .line 367
    if-eqz v0, :cond_25

    .line 368
    .line 369
    invoke-static {v4, v12}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 370
    .line 371
    .line 372
    move-result v0

    .line 373
    if-nez v0, :cond_24

    .line 374
    .line 375
    iget-object v0, p1, Lf62/k0;->G:Lc61/kw;

    .line 376
    .line 377
    const/4 v1, 0x0

    .line 378
    if-eqz v0, :cond_21

    .line 379
    .line 380
    invoke-static {v0}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->DH(Lc61/kw;)Ljava/util/Set;

    .line 381
    .line 382
    .line 383
    move-result-object v1

    .line 384
    :cond_21
    if-eqz v1, :cond_22

    .line 385
    .line 386
    move-object v6, v1

    .line 387
    :cond_22
    invoke-interface {v6, v13}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 388
    .line 389
    .line 390
    move-result v0

    .line 391
    if-nez v0, :cond_24

    .line 392
    .line 393
    if-eqz v4, :cond_23

    .line 394
    .line 395
    invoke-static {v4, v3}, Ld54/ss;->B8(Ljava/lang/String;Ljava/util/Set;)Z

    .line 396
    .line 397
    .line 398
    move-result v0

    .line 399
    if-eq v0, v2, :cond_24

    .line 400
    .line 401
    :cond_23
    if-eqz v4, :cond_24

    .line 402
    .line 403
    invoke-static {p0, v4}, Lf76/bj;->B6(Lf62/dm;Ljava/lang/String;)Z

    .line 404
    .line 405
    .line 406
    move-result v0

    .line 407
    if-eq v0, v2, :cond_25

    .line 408
    .line 409
    :cond_24
    const/4 v4, 0x1

    .line 410
    goto :goto_4

    .line 411
    :cond_25
    const/4 v4, 0x0

    .line 412
    :goto_4
    iget-object v0, v5, Lc61/f20;->CK:Lc61/f19;

    .line 413
    .line 414
    sget-object v1, Lc61/f19;->CK:Lc61/f19;

    .line 415
    .line 416
    if-ne v0, v1, :cond_28

    .line 417
    .line 418
    iget-object v0, v5, Lc61/f20;->CJ:Ljava/lang/String;

    .line 419
    .line 420
    invoke-static {v0, v12}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 421
    .line 422
    .line 423
    move-result v0

    .line 424
    if-eqz v0, :cond_28

    .line 425
    .line 426
    if-nez v4, :cond_28

    .line 427
    .line 428
    invoke-static {p0, v12}, Lf76/bj;->B9(Lf62/dm;Ljava/lang/String;)Z

    .line 429
    .line 430
    .line 431
    move-result v0

    .line 432
    if-eqz v0, :cond_28

    .line 433
    .line 434
    invoke-static/range {p4 .. p4}, Lp52/v;->B1(Ljava/lang/Object;)Ljava/util/Set;

    .line 435
    .line 436
    .line 437
    move-result-object v0

    .line 438
    invoke-static {p0, v0, v2}, Lf76/bj;->B5(Lf62/dm;Ljava/util/Set;Z)Ljava/util/ArrayList;

    .line 439
    .line 440
    .line 441
    move-result-object p0

    .line 442
    invoke-virtual {p0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 443
    .line 444
    .line 445
    move-result v0

    .line 446
    if-nez v0, :cond_27

    .line 447
    .line 448
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    .line 449
    .line 450
    .line 451
    move-result v5

    .line 452
    const/4 v4, 0x0

    .line 453
    :cond_26
    if-ge v4, v5, :cond_27

    .line 454
    .line 455
    invoke-virtual {p0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 456
    .line 457
    .line 458
    move-result-object v0

    .line 459
    add-int/2addr v4, v2

    .line 460
    check-cast v0, Lk32/d5;

    .line 461
    .line 462
    iget-object v0, v0, Lk32/d5;->B:Ljava/lang/String;

    .line 463
    .line 464
    invoke-static {v0, v3}, Ld54/ss;->B8(Ljava/lang/String;Ljava/util/Set;)Z

    .line 465
    .line 466
    .line 467
    move-result v0

    .line 468
    if-nez v0, :cond_26

    .line 469
    .line 470
    goto :goto_5

    .line 471
    :cond_27
    sget-object v0, Lf73/v;->JX:Lf73/v;

    .line 472
    .line 473
    return-object v0

    .line 474
    :cond_28
    :goto_5
    const/4 v0, 0x0

    .line 475
    return-object v0
.end method

.method public static final CD(Lc61/c68;Ljava/lang/String;)Lcom/anthropic/claude/conversation/bardhub/HubConversationStatusException;
    .locals 6

    new-instance v0, Lcom/anthropic/claude/conversation/bardhub/HubConversationStatusException;

    invoke-virtual {p0}, Lc61/c68;->B7()Lc61/cn2;

    move-result-object v1

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Lc61/cn2;->M()Ljava/lang/Boolean;

    move-result-object v2

    :cond_0
    invoke-virtual {p0}, Lc61/c68;->B7()Lc61/cn2;

    move-result-object p0

    const/4 v1, 0x0

    if-eqz p0, :cond_1

    invoke-virtual {p0}, Lc61/cn2;->N()Lc61/bn0;

    move-result-object v1

    :cond_1
    sget-object v3, Lc61/bn0;->KJ:Lc61/bn0;

    const/4 v5, 0x1

    if-eq v1, v3, :cond_2

    const/4 v5, 0x0

    :cond_2
    const-string v3, "conversation entered error state"

    move-object v4, p1

    const/4 v1, 0x4

    invoke-direct/range {v0 .. v5}, Lcom/anthropic/claude/conversation/bardhub/HubConversationStatusException;-><init>(ILjava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Z)V

    return-object v0
.end method

.method public static synthetic CF(Lc61/c68;)Lcom/anthropic/claude/conversation/bardhub/HubConversationStatusException;
    .locals 1

    invoke-static {p0}, Lf70/b5;->S(Lc61/c68;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p0, v0}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->CD(Lc61/c68;Ljava/lang/String;)Lcom/anthropic/claude/conversation/bardhub/HubConversationStatusException;

    move-result-object v0

    return-object v0
.end method

.method public static final CG(Lf62/dm;Lf62/jc;)Ljava/util/ArrayList;
    .locals 9

    iget-object v4, p1, Lf62/jc;->B:Lg04/f;

    invoke-virtual {v4}, Lg04/f;->DW()Lf88/kt;

    move-result-object v3

    sget-object v5, Lf88/lz;->CH:Lf88/lz;

    if-nez v3, :cond_7

    invoke-virtual {v4}, Lg04/f;->C9()Lp83/j;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Lp52/b;

    invoke-virtual {v1}, Lp52/b;->B()I

    move-result v1

    invoke-interface {v0, v1}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    move-result-object v6

    :cond_0
    invoke-interface {v6}, Ljava/util/ListIterator;->hasPrevious()Z

    move-result v0

    const/4 v3, 0x0

    if-eqz v0, :cond_1

    invoke-interface {v6}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    move-result-object v3

    move-object v0, v3

    check-cast v0, Lf88/kw;

    instance-of v1, v0, Lf88/kt;

    if-eqz v1, :cond_0

    check-cast v0, Lf88/kt;

    iget-object v0, v0, Lf88/kt;->KB:Lf88/m0;

    invoke-static {v0, v5}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    :cond_1
    instance-of v0, v3, Lf88/kt;

    nop

    if-eqz v0, :cond_2

    check-cast v3, Lf88/kt;

    goto :goto_0

    :cond_2
    const/4 v3, 0x0

    :goto_0
    if-nez v3, :cond_7

    invoke-virtual {v4}, Lg04/f;->C9()Lp83/j;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Lp52/b;

    invoke-virtual {v1}, Lp52/b;->B()I

    move-result v1

    invoke-interface {v0, v1}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    move-result-object v4

    :cond_3
    invoke-interface {v4}, Ljava/util/ListIterator;->hasPrevious()Z

    move-result v0

    const/4 v3, 0x0

    if-eqz v0, :cond_4

    invoke-interface {v4}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    move-result-object v3

    move-object v0, v3

    check-cast v0, Lf88/kw;

    instance-of v0, v0, Lf88/kt;

    if-eqz v0, :cond_3

    :cond_4
    instance-of v0, v3, Lf88/kt;

    nop

    if-eqz v0, :cond_5

    check-cast v3, Lf88/kt;

    goto :goto_1

    :cond_5
    const/4 v3, 0x0

    :goto_1
    if-eqz v3, :cond_6

    iget-object p0, p0, Lf62/dm;->L2:Ld87/b4;

    iget-object v0, v3, Lf88/kt;->CK:Ljava/lang/Long;

    if-eqz v0, :cond_6

    iget-object v1, p0, Ld87/b4;->H:Lj4/b1;

    invoke-virtual {v1, v0}, Lj4/b1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ld87/t;

    if-eqz v0, :cond_6

    invoke-virtual {v0}, Ld87/t;->B1()Z

    move-result v0

    const/4 v1, 0x1

    if-eq v0, v1, :cond_7

    :cond_6
    const/4 v3, 0x0

    :cond_7
    const/4 v1, 0x0

    if-eqz v3, :cond_8

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    new-instance v1, Lp51/k;

    invoke-direct {v1, v3, v0}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    :cond_8
    invoke-static {v1}, Lp52/v;->V(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v7

    iget-object p1, p1, Lf62/jc;->B:Lg04/f;

    invoke-virtual {p1}, Lg04/f;->C9()Lp83/j;

    move-result-object v0

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_9
    :goto_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_a

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, Lf88/kt;

    if-eqz v1, :cond_9

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_a
    new-instance p0, Ljava/util/ArrayList;

    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result v8

    const/4 v4, 0x0

    :cond_b
    :goto_3
    if-ge v4, v8, :cond_d

    invoke-virtual {p1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v6

    add-int/lit8 v4, v4, 0x1

    move-object v0, v6

    check-cast v0, Lf88/kt;

    if-eq v0, v3, :cond_b

    iget-object v1, v0, Lf88/kt;->KB:Lf88/m0;

    sget-object v2, Lf88/lx;->CH:Lf88/lx;

    invoke-static {v1, v2}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_c

    iget-object v0, v0, Lf88/kt;->KB:Lf88/m0;

    invoke-static {v0, v5}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_b

    :cond_c
    invoke-virtual {p0, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_d
    new-instance v4, Ljava/util/ArrayList;

    const/16 v0, 0xa

    invoke-static {p0, v0}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v0

    invoke-direct {v4, v0}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    move-result v5

    const/4 v3, 0x0

    :goto_4
    if-ge v3, v5, :cond_e

    invoke-virtual {p0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    add-int/lit8 v3, v3, 0x1

    check-cast v0, Lf88/kt;

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    new-instance v2, Lp51/k;

    invoke-direct {v2, v0, v1}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v4, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_4

    :cond_e
    invoke-static {v7, v4}, Lp52/b2;->CZ(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/ArrayList;

    move-result-object v0

    return-object v0
.end method

.method public static CH(Lf62/dm;JLf88/jm;Lf73/t;)Ljava/lang/Object;
    .locals 11

    .line 1
    iget-object v3, p4, Lf73/t;->CK:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    iget-byte v0, p4, Lf73/t;->CL:B

    .line 7
    .line 8
    sget-object v10, Lp59/b;->CF:Lp59/b;

    .line 9
    .line 10
    const/4 v1, 0x1

    .line 11
    const/4 v2, 0x2

    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    if-eq v0, v1, :cond_0

    .line 15
    .line 16
    if-ne v0, v2, :cond_5

    .line 17
    .line 18
    return-object v3

    .line 19
    :cond_0
    iget-wide v8, p4, Lf73/t;->CJ:J

    .line 20
    .line 21
    iget-wide v5, p4, Lf73/t;->CH:J

    .line 22
    .line 23
    iget-wide p1, p4, Lf73/t;->CG:J

    .line 24
    .line 25
    iget-object p0, p4, Lf73/t;->CF:Lf62/dm;

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_1
    invoke-static {p0}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->BG(Lf62/dm;)J

    .line 29
    .line 30
    .line 31
    move-result-wide v5

    .line 32
    iget-object v0, p0, Lf62/dm;->CN:Lb64/q;

    .line 33
    .line 34
    iget-object v0, v0, Lb64/q;->CG:Ljava/lang/Object;

    .line 35
    .line 36
    check-cast v0, Ld98/nv;

    .line 37
    .line 38
    invoke-virtual {v0}, Ld98/nv;->invoke()Ljava/lang/Object;

    .line 39
    .line 40
    .line 41
    move-result-object v0

    .line 42
    check-cast v0, Ljava/lang/Number;

    .line 43
    .line 44
    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    .line 45
    .line 46
    .line 47
    move-result-wide v8

    .line 48
    new-instance v3, Lf62/d6;

    .line 49
    .line 50
    invoke-direct {v3, p0, p3, v1}, Lf62/d6;-><init>(Lf62/dm;Lf88/jm;B)V

    .line 51
    .line 52
    .line 53
    iput-object p0, p4, Lf73/t;->CF:Lf62/dm;

    .line 54
    .line 55
    iput-wide p1, p4, Lf73/t;->CG:J

    .line 56
    .line 57
    iput-wide v5, p4, Lf73/t;->CH:J

    .line 58
    .line 59
    iput-wide v8, p4, Lf73/t;->CJ:J

    .line 60
    .line 61
    iput-byte v1, p4, Lf73/t;->CL:B

    .line 62
    .line 63
    invoke-static {v5, v6, v3, p4}, Lp90/b9;->C1(JLp69/j;Lp58/f;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object v3

    .line 67
    if-eq v3, v10, :cond_4

    .line 68
    .line 69
    :goto_0
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 70
    .line 71
    invoke-static {v3, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 72
    .line 73
    .line 74
    move-result v1

    .line 75
    if-eqz v1, :cond_2

    .line 76
    .line 77
    return-object v0

    .line 78
    :cond_2
    iget-object v0, p0, Lf62/dm;->CN:Lb64/q;

    .line 79
    .line 80
    iget-object v0, v0, Lb64/q;->CG:Ljava/lang/Object;

    .line 81
    .line 82
    check-cast v0, Ld98/nv;

    .line 83
    .line 84
    invoke-virtual {v0}, Ld98/nv;->invoke()Ljava/lang/Object;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    check-cast v0, Ljava/lang/Number;

    .line 89
    .line 90
    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    .line 91
    .line 92
    .line 93
    move-result-wide v0

    .line 94
    sub-long/2addr v0, v8

    .line 95
    sub-long v3, v5, v0

    .line 96
    .line 97
    const-wide/16 v0, 0x0

    .line 98
    .line 99
    cmp-long v0, v3, v0

    .line 100
    .line 101
    if-lez v0, :cond_3

    .line 102
    .line 103
    const/4 v0, 0x0

    .line 104
    iput-object v0, p4, Lf73/t;->CF:Lf62/dm;

    .line 105
    .line 106
    iput-wide p1, p4, Lf73/t;->CG:J

    .line 107
    .line 108
    iput-wide v5, p4, Lf73/t;->CH:J

    .line 109
    .line 110
    iput-wide v8, p4, Lf73/t;->CJ:J

    .line 111
    .line 112
    iput-byte v2, p4, Lf73/t;->CL:B

    .line 113
    .line 114
    move-object v0, p0

    .line 115
    move-wide v1, p1

    .line 116
    move-object v5, p4

    .line 117
    const/4 v6, 0x2

    .line 118
    invoke-static/range {v0 .. v6}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->N(Lf62/dm;JJLp58/f;I)Ljava/lang/Object;

    .line 119
    .line 120
    .line 121
    move-result-object p4

    .line 122
    if-eq p4, v10, :cond_4

    .line 123
    .line 124
    return-object p4

    .line 125
    :cond_3
    iget-object p3, p0, Lf62/dm;->LH:Lg04/b2;

    .line 126
    .line 127
    new-instance v1, Lf06/r;

    .line 128
    .line 129
    move-object v2, p0

    .line 130
    move-wide v3, p1

    .line 131
    const/4 v7, 0x1

    .line 132
    invoke-direct/range {v1 .. v7}, Lf06/r;-><init>(Ljava/lang/Object;JJB)V

    .line 133
    .line 134
    .line 135
    const/4 v0, 0x0

    .line 136
    iput-object v0, p4, Lf73/t;->CF:Lf62/dm;

    .line 137
    .line 138
    iput-wide p1, p4, Lf73/t;->CG:J

    .line 139
    .line 140
    iput-wide v5, p4, Lf73/t;->CH:J

    .line 141
    .line 142
    iput-wide v8, p4, Lf73/t;->CJ:J

    .line 143
    .line 144
    const/4 v0, 0x3

    .line 145
    iput-byte v0, p4, Lf73/t;->CL:B

    .line 146
    .line 147
    invoke-virtual {p3, v1, p4}, Lg04/b2;->G(Lp69/g;Lp58/f;)Ljava/lang/Object;

    .line 148
    .line 149
    .line 150
    move-result-object v0

    .line 151
    if-ne v0, v10, :cond_5

    .line 152
    .line 153
    :cond_4
    return-object v10

    .line 154
    :cond_5
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 155
    .line 156
    return-object v0
.end method

.method public static final CJ(Lf62/dm;Ld87/s;Ljava/lang/Long;Lf88/jm;)V
    .locals 6

    if-eqz p2, :cond_0

    iget-object v0, p0, Lf62/dm;->M2:Ljava/util/HashSet;

    invoke-virtual {v0, p2}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_0

    new-instance v0, Lg59/m;

    const-string v1, "withdraw"

    invoke-direct {v0, v1}, Lg59/m;-><init>(Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    invoke-static {p1}, Lg04/b;->B1(Ljava/lang/Enum;)Lg59/m;

    move-result-object v0

    :goto_0
    const-string v1, "action"

    invoke-static {v1, v0}, Lg04/b;->BC(Ljava/lang/String;Lg59/m;)Lg59/b2;

    move-result-object v4

    invoke-virtual {p3}, Lf88/jm;->B40()Lf88/hp;

    move-result-object v0

    invoke-static {v0}, Lg04/b;->B1(Ljava/lang/Enum;)Lg59/m;

    move-result-object v0

    const-string v1, "step_up"

    invoke-static {v1, v0}, Lg04/b;->BC(Ljava/lang/String;Lg59/m;)Lg59/b2;

    move-result-object v5

    invoke-virtual {p3}, Lf88/jm;->B39()Z

    move-result p3

    invoke-static {p3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    new-instance v2, Lg59/b2;

    const-string v1, "for_session"

    invoke-direct {v2, v1, v0}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p0}, Lf62/dm;->DD()Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    new-instance v3, Lg59/b2;

    const-string v1, "step_up_possible"

    invoke-direct {v3, v1, v0}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p0, Lf62/dm;->KD:Lk26/bk;

    if-eqz v0, :cond_1

    invoke-static {v0}, Lg04/b;->B1(Ljava/lang/Enum;)Lg59/m;

    move-result-object v0

    goto :goto_1

    :cond_1
    new-instance v0, Lg59/m;

    const-string v1, "unknown"

    invoke-direct {v0, v1}, Lg59/m;-><init>(Ljava/lang/String;)V

    :goto_1
    const-string v1, "session_kind"

    invoke-static {v1, v0}, Lg04/b;->BC(Ljava/lang/String;Lg59/m;)Lg59/b2;

    move-result-object v0

    filled-new-array {v4, v5, v2, v3, v0}, [Lg59/b2;

    move-result-object v0

    const-string v1, "hub action refused and given up without a step-up"

    invoke-virtual {p0, v1, v0}, Lf62/dm;->F9(Ljava/lang/String;[Lg59/b2;)V

    return-void
.end method

.method public static final CK(Ljava/util/ArrayList;Ljava/util/Set;)Ljava/lang/String;
    .locals 5

    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    move-result v4

    const/4 v3, 0x0

    :cond_0
    const/4 v2, 0x0

    if-ge v3, v4, :cond_2

    invoke-virtual {p0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    add-int/lit8 v3, v3, 0x1

    move-object v0, v2

    check-cast v0, Lf88/tp;

    iget-object v1, v0, Lf88/tp;->C:Ljava/lang/String;

    invoke-interface {p1, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    move-object v1, p1

    check-cast v1, Ljava/lang/Iterable;

    iget-object v0, v0, Lf88/tp;->D:Ljava/lang/String;

    if-nez v0, :cond_1

    const/4 v0, 0x0

    :cond_1
    invoke-static {v1, v0}, Lp52/b2;->BQ(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    :cond_2
    check-cast v2, Lf88/tp;

    if-eqz v2, :cond_3

    iget-object v0, v2, Lf88/tp;->C:Ljava/lang/String;

    return-object v0

    :cond_3
    const/4 v0, 0x0

    return-object v0
.end method

.method public static final CL(Lf62/dm;Lg04/bf;Ljava/lang/Long;Lcom/anthropic/claude/bardhub/BardError$Terminal;)Lf73/b2;
    .locals 5

    invoke-virtual {p1}, Lg04/bf;->B()V

    iget-object v3, p1, Lg04/bf;->C:Lf60/db;

    check-cast v3, Lf62/jc;

    if-eqz p2, :cond_0

    invoke-virtual {p2}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    sget-object v2, Ld87/x;->CH:Ld87/x;

    invoke-static {p0, p1, v0, v1, v2}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->B4(Lf62/dm;Lg04/bf;JLd87/z;)V

    :cond_0
    iget-object v0, v3, Lf62/jc;->BX:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/anthropic/claude/api/errors/b;

    const/4 v4, 0x0

    invoke-virtual {v3, v4}, Lf62/jc;->G5(Lcom/anthropic/claude/api/errors/b;)V

    new-instance v1, Lf73/b2;

    const-string v2, ""

    invoke-static {v0, v2, v4, p3}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->DS(Lcom/anthropic/claude/api/errors/b;Ljava/lang/String;Lc61/bn0;Lcom/anthropic/claude/bardhub/BardError$Terminal;)Lf60/d6;

    move-result-object p3

    invoke-direct {v1, p3}, Lf73/b2;-><init>(Lf60/d8;)V

    return-object v1
.end method

.method public static final CM(Lf62/dm;Lg04/bf;Ljava/util/List;)V
    .locals 4

    invoke-interface {p2}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    new-instance v1, Lg59/b2;

    const-string v2, "count"

    invoke-direct {v1, v2, v0}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    filled-new-array {v1}, [Lg59/b2;

    move-result-object v0

    const-string v1, "hub held events released off the stream"

    invoke-virtual {p0, v1, v0}, Lf62/dm;->F9(Ljava/lang/String;[Lg59/b2;)V

    :cond_0
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lc61/dt4;

    iget-object v0, p0, Lf62/dm;->CF:Lf78/g;

    iget-object v0, v0, Lf78/g;->C:Ljava/lang/String;

    invoke-virtual {p1}, Lg04/bf;->B()V

    iget-object v1, p1, Lg04/bf;->F:Lg04/b3;

    iget-wide v1, v1, Lg04/b3;->B:J

    invoke-static {v3, v0, v1, v2}, Lf76/k;->B(Lc61/dt4;Ljava/lang/String;J)Lf76/bd;

    move-result-object v0

    const/4 v1, 0x1

    const/4 v2, 0x0

    invoke-static {p0, v0, v1, v2}, Lf76/bj;->R(Lf62/dm;Lf76/bd;ZLjava/lang/Long;)V

    invoke-static {p0, p1, v0}, Lf76/bj;->D(Lf62/dm;Lg04/bf;Lf76/bd;)V

    goto :goto_0

    :cond_1
    return-void
.end method

.method public static final CN(Lf62/jc;JJ)V
    .locals 26

    move-object/from16 v8, p0

    iget-object v4, v8, Lf62/jc;->BW:Lh9/cj;

    iget-object v5, v8, Lf62/jc;->BV:Lh9/cj;

    iget-object v6, v8, Lf62/jc;->B:Lg04/f;

    invoke-virtual {v6}, Lg04/f;->C9()Lp83/j;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Lp52/b;

    invoke-virtual {v1}, Lp52/b;->B()I

    move-result v1

    invoke-interface {v0, v1}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    move-result-object v16

    :cond_0
    invoke-interface/range {v16 .. v16}, Ljava/util/ListIterator;->hasPrevious()Z

    move-result v0

    const/4 v3, -0x1

    if-eqz v0, :cond_1

    invoke-interface/range {v16 .. v16}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lf88/kw;

    instance-of v0, v3, Lf88/kt;

    if-eqz v0, :cond_0

    check-cast v3, Lf88/kt;

    iget-object v0, v3, Lf88/kt;->KB:Lf88/m0;

    invoke-interface {v0}, Lf88/m0;->isOpen()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, v3, Lf88/kt;->CK:Ljava/lang/Long;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    cmp-long v0, v0, p1

    if-nez v0, :cond_0

    invoke-interface/range {v16 .. v16}, Ljava/util/ListIterator;->nextIndex()I

    move-result v3

    :cond_1
    if-ltz v3, :cond_8

    invoke-virtual {v6}, Lg04/f;->C9()Lp83/j;

    move-result-object v7

    invoke-virtual {v6}, Lg04/f;->C9()Lp83/j;

    move-result-object v0

    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v9

    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    check-cast v9, Lf88/kt;

    invoke-static/range {p3 .. p4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v14

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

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

    const v25, 0x3fffef

    invoke-static/range {v9 .. v25}, Lf88/kt;->B(Lf88/kt;Lf88/k3;Lf88/k3;Ljava/lang/String;ZLjava/lang/Long;Lf88/ls;ZLjava/lang/String;Ljava/lang/Integer;ZZZZZLf88/m0;I)Lf88/kt;

    move-result-object v0

    check-cast v7, Lp84/b;

    invoke-interface {v7, v3, v0}, Lp83/j;->set(ILjava/lang/Object;)Lp83/j;

    move-result-object v0

    invoke-virtual {v8, v0}, Lf62/jc;->BZ(Lp83/j;)V

    invoke-virtual {v5}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map;

    invoke-static/range {p1 .. p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lf73/w;

    if-eqz v3, :cond_2

    invoke-virtual {v5}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map;

    invoke-static/range {p1 .. p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    invoke-static {v0, v1}, Lp52/bk;->BF(Ljava/util/Map;Ljava/lang/Object;)Ljava/util/Map;

    move-result-object v0

    invoke-static/range {p3 .. p4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    new-instance v2, Lp51/k;

    invoke-direct {v2, v1, v3}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {v0, v2}, Lp52/bk;->BL(Ljava/util/Map;Lp51/k;)Ljava/util/Map;

    move-result-object v0

    invoke-virtual {v5, v0}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    :cond_2
    invoke-virtual {v4}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map;

    invoke-static/range {p1 .. p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/List;

    if-eqz v3, :cond_3

    invoke-virtual {v4}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map;

    invoke-static/range {p1 .. p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    invoke-static {v0, v1}, Lp52/bk;->BF(Ljava/util/Map;Ljava/lang/Object;)Ljava/util/Map;

    move-result-object v0

    invoke-static/range {p3 .. p4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    new-instance v2, Lp51/k;

    invoke-direct {v2, v1, v3}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {v0, v2}, Lp52/bk;->BL(Ljava/util/Map;Lp51/k;)Ljava/util/Map;

    move-result-object v0

    invoke-virtual {v4, v0}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    :cond_3
    invoke-virtual/range {p0 .. p0}, Lf62/jc;->C0()Lf62/t;

    move-result-object v0

    iget-object v0, v0, Lf62/t;->C:Lp83/l;

    invoke-static/range {p1 .. p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lp83/j;

    if-eqz v3, :cond_4

    invoke-virtual/range {p0 .. p0}, Lf62/jc;->C0()Lf62/t;

    move-result-object v9

    invoke-virtual/range {p0 .. p0}, Lf62/jc;->C0()Lf62/t;

    move-result-object v0

    iget-object v0, v0, Lf62/t;->C:Lp83/l;

    invoke-static/range {p1 .. p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    invoke-interface {v0, v1}, Lp83/l;->B5(Ljava/lang/Object;)Lp83/l;

    move-result-object v0

    invoke-static/range {p3 .. p4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    invoke-interface {v0, v1, v3}, Lp83/l;->BB(Ljava/lang/Object;Ljava/lang/Object;)Lp83/l;

    move-result-object v11

    const/16 v14, 0xd

    invoke-static/range {v9 .. v14}, Lf62/t;->B38(Lf62/t;Lp83/l;Lp83/l;Lf62/s;Lp83/j;I)Lf62/t;

    move-result-object v0

    invoke-virtual {v8, v0}, Lf62/jc;->G3(Lf62/t;)V

    :cond_4
    iget-object v0, v8, Lf62/jc;->BJ:Lh9/cj;

    invoke-virtual {v0}, Lh9/cj;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lf62/jq;

    if-eqz v3, :cond_7

    iget-object v0, v3, Lf62/jq;->C:Ljava/lang/Long;

    if-eqz v0, :cond_5

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    cmp-long v0, v0, p1

    if-eqz v0, :cond_6

    :cond_5
    const/4 v3, 0x0

    :cond_6
    if-eqz v3, :cond_7

    invoke-static/range {p3 .. p4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    iget-object v1, v3, Lf62/jq;->B:Ljava/lang/String;

    new-instance v2, Lf62/jq;

    invoke-direct {v2, v0, v1}, Lf62/jq;-><init>(Ljava/lang/Long;Ljava/lang/String;)V

    invoke-virtual {v8, v2}, Lf62/jc;->G6(Lf62/jq;)V

    :cond_7
    return-void

    :cond_8
    const-string v0, "no open send numbered "

    const-string v1, " to renumber"

    move-wide/from16 v2, p1

    invoke-static {v2, v3, v0, v1}, Ld98/fq;->K(JLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lp99/d;->L(Ljava/lang/Object;)V

    return-void
.end method

.method public static final CP(Lf62/dm;Lf62/jc;Ljava/lang/String;Lf88/tp;Lp69/g;)Lf88/tp;
    .locals 57

    move-object/from16 v8, p1

    iget-object v3, v8, Lf62/jc;->B:Lg04/f;

    invoke-virtual {v3}, Lg04/f;->BC()Lp83/l;

    move-result-object v4

    new-instance v2, Lk32/d5;

    move-object/from16 v6, p2

    invoke-direct {v2, v6}, Lk32/d5;-><init>(Ljava/lang/String;)V

    move-object/from16 v5, p3

    iget v0, v5, Lf88/tp;->BW:I

    iget-object v7, v5, Lf88/tp;->C:Ljava/lang/String;

    const/4 v1, 0x2

    if-eq v0, v1, :cond_0

    const/4 v0, 0x0

    :cond_0
    if-nez v0, :cond_1

    iget v0, v5, Lf88/tp;->BV:I

    :cond_1
    move-object v9, v5

    move/from16 v42, v0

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

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/16 v40, 0x0

    const/16 v41, 0x0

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

    const v55, -0x41c00001    # -0.18749999f

    const v56, 0xfffb

    invoke-static/range {v9 .. v56}, Lf88/tp;->B(Lf88/tp;Lf88/tq;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;ILjava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Lf88/jg;Lf88/tm;Ljava/lang/Long;Ljava/lang/Long;Lf88/jh;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Long;Ljava/lang/Long;ZLf88/p;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;ILjava/lang/String;ZZIIILf60/d8;Ljava/lang/Long;Ljava/lang/Long;ZLf88/dj;Lc70/mp;Lc89/q;Ljava/lang/Long;Ljava/lang/Long;Lf88/tt;II)Lf88/tp;

    move-result-object v0

    invoke-interface {v4, v2, v0}, Lp83/l;->BB(Ljava/lang/Object;Ljava/lang/Object;)Lp83/l;

    move-result-object v0

    invoke-virtual {v8, v0}, Lf62/jc;->B3(Lp83/l;)V

    invoke-virtual {v3}, Lg04/f;->BC()Lp83/l;

    move-result-object v0

    invoke-static {v0, v6}, Ld98/fq;->H(Lp83/l;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    const-string v15, "Required value was null."

    if-eqz v0, :cond_7

    check-cast v0, Lf88/tp;

    move-object/from16 v1, p0

    const/4 v2, 0x1

    invoke-static {v1, v8, v6, v0, v2}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->D9(Lf62/dm;Lf62/jc;Ljava/lang/String;Lf88/tp;Z)Ljava/util/ArrayList;

    move-result-object v14

    invoke-virtual {v14}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_4

    invoke-static {v1, v7}, Lf76/bj;->B7(Lf62/dm;Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_4

    invoke-static {v14}, Lp52/b2;->CC(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lk32/d5;

    iget-object v4, v0, Lk32/d5;->B:Ljava/lang/String;

    invoke-static {v14}, Lp52/b2;->C1(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v2

    move-object v0, v2

    check-cast v0, Lk32/d5;

    iget-object v0, v0, Lk32/d5;->B:Ljava/lang/String;

    invoke-static {v14}, Lp52/b2;->CC(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lk32/d5;

    iget-object v1, v1, Lk32/d5;->B:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    const/4 v2, 0x0

    :cond_2
    check-cast v2, Lk32/d5;

    const/4 v0, 0x0

    if-eqz v2, :cond_3

    iget-object v0, v2, Lk32/d5;->B:Ljava/lang/String;

    :cond_3
    new-instance v1, Lf72/bc_;

    const/4 v2, 0x3

    invoke-direct {v1, v4, v0, v2}, Lf72/bc_;-><init>(Ljava/lang/String;Ljava/lang/String;B)V

    invoke-static {v8, v7, v1}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->DX(Lf62/jc;Ljava/lang/String;Lp69/g;)V

    :cond_4
    const/4 v0, 0x0

    if-eqz p2, :cond_5

    new-instance v0, Lg59/m;

    invoke-direct {v0, v6}, Lg59/m;-><init>(Ljava/lang/String;)V

    :cond_5
    const-string v1, "placeholder"

    invoke-static {v1, v0}, Lg04/b;->BC(Ljava/lang/String;Lg59/m;)Lg59/b2;

    move-result-object v0

    move-object/from16 v1, p4

    invoke-interface {v1, v0}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v3}, Lg04/f;->BC()Lp83/l;

    move-result-object v0

    invoke-static {v0, v6}, Ld98/fq;->H(Lp83/l;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_6

    check-cast v0, Lf88/tp;

    return-object v0

    :cond_6
    invoke-static {v15}, Lp99/d;->Q(Ljava/lang/String;)V

    return-object v10

    :cond_7
    invoke-static {v15}, Lp99/d;->Q(Ljava/lang/String;)V

    return-object v10
.end method

.method public static final CQ(Lf62/jc;Ljava/lang/String;Lf88/tp;)Ljava/util/LinkedHashSet;
    .locals 9

    iget-object v0, p0, Lf62/jc;->B:Lg04/f;

    invoke-virtual {v0}, Lg04/f;->BC()Lp83/l;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v5

    check-cast v5, Lp83/g;

    invoke-virtual {p2}, Lf88/tp;->G()Z

    move-result v0

    const/4 v8, 0x2

    if-nez v0, :cond_0

    iget p2, p2, Lf88/tp;->BW:I

    if-eq p2, v8, :cond_0

    sget-object p2, Lp52/bc_;->CF:Lp52/bc_;

    goto :goto_3

    :cond_0
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    move-object v0, v4

    check-cast v0, Ljava/util/Map$Entry;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lk32/d5;

    iget-object v0, v0, Lk32/d5;->B:Ljava/lang/String;

    invoke-static {v0, p1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v7

    const/4 v2, 0x0

    :cond_2
    :goto_1
    if-ge v2, v7, :cond_3

    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v6

    add-int/lit8 v2, v2, 0x1

    move-object v0, v6

    check-cast v0, Ljava/util/Map$Entry;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lf88/tp;

    invoke-virtual {v1}, Lf88/tp;->J()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lf88/tp;

    iget-object v0, v0, Lf88/tp;->BJ:Lf60/d8;

    if-eqz v0, :cond_2

    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_3
    new-instance p2, Ljava/util/HashSet;

    invoke-direct {p2}, Ljava/util/HashSet;-><init>()V

    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v3

    const/4 v2, 0x0

    :goto_2
    if-ge v2, v3, :cond_4

    invoke-virtual {v4, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    add-int/lit8 v2, v2, 0x1

    check-cast v0, Ljava/util/Map$Entry;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lk32/d5;

    iget-object v0, v0, Lk32/d5;->B:Ljava/lang/String;

    invoke-static {v0, p2}, Ld54/ss;->B0(Ljava/lang/String;Ljava/util/HashSet;)V

    goto :goto_2

    :cond_4
    :goto_3
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_5
    :goto_4
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_6

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    move-object v0, v4

    check-cast v0, Ljava/util/Map$Entry;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lk32/d5;

    iget-object v1, v1, Lk32/d5;->B:Ljava/lang/String;

    invoke-static {v1, p1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v0

    invoke-interface {p2, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_5

    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_4

    :cond_6
    new-instance v6, Ljava/util/HashSet;

    invoke-direct {v6}, Ljava/util/HashSet;-><init>()V

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result p1

    const/4 v3, 0x0

    :goto_5
    if-ge v3, p1, :cond_7

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    add-int/lit8 v3, v3, 0x1

    check-cast v4, Ljava/util/Map$Entry;

    const/4 v0, 0x3

    new-array v5, v0, [Lk32/d5;

    invoke-interface {v4}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v0

    const/4 v1, 0x0

    aput-object v0, v5, v1

    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lf88/tp;

    iget-object v0, v0, Lf88/tp;->C:Ljava/lang/String;

    new-instance v1, Lk32/d5;

    invoke-direct {v1, v0}, Lk32/d5;-><init>(Ljava/lang/String;)V

    const/4 v0, 0x1

    aput-object v1, v5, v0

    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lf88/tp;

    invoke-virtual {v0}, Lf88/tp;->C()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Lk32/d5;

    invoke-direct {v1, v0}, Lk32/d5;-><init>(Ljava/lang/String;)V

    aput-object v1, v5, v8

    invoke-static {v5}, Lp52/v;->T([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-static {v6, v0}, Lp52/b7;->BB(Ljava/util/Collection;Ljava/lang/Iterable;)V

    goto :goto_5

    :cond_7
    iget-object p0, p0, Lf62/jc;->B:Lg04/f;

    invoke-virtual {p0}, Lg04/f;->C9()Lp83/j;

    move-result-object v0

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_8
    :goto_6
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_9

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, Lf88/kt;

    if-eqz v1, :cond_8

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_6

    :cond_9
    new-instance p0, Ljava/util/ArrayList;

    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result v3

    const/4 v2, 0x0

    :cond_a
    :goto_7
    if-ge v2, v3, :cond_b

    invoke-virtual {p1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    add-int/lit8 v2, v2, 0x1

    move-object v1, v0

    check-cast v1, Lf88/kt;

    iget-object v1, v1, Lf88/kt;->KB:Lf88/m0;

    invoke-interface {v1}, Lf88/m0;->isOpen()Z

    move-result v1

    if-eqz v1, :cond_a

    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_7

    :cond_b
    new-instance v3, Ljava/util/ArrayList;

    const/16 v0, 0xa

    invoke-static {p0, v0}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v0

    invoke-direct {v3, v0}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    move-result v4

    const/4 v2, 0x0

    :goto_8
    if-ge v2, v4, :cond_c

    invoke-virtual {p0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    add-int/lit8 v2, v2, 0x1

    check-cast v0, Lf88/kt;

    iget-object v0, v0, Lf88/kt;->CG:Lf88/k3;

    iget-object v0, v0, Lf88/k3;->B:Ljava/lang/String;

    invoke-static {v0, v3}, Ld54/ss;->Z(Ljava/lang/String;Ljava/util/ArrayList;)V

    goto :goto_8

    :cond_c
    invoke-static {v6, v3}, Lp52/bs;->B8(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/LinkedHashSet;

    move-result-object v0

    return-object v0
.end method

.method public static final CR(Lf62/jc;Ld87/s;)V
    .locals 4

    new-instance v3, Lf62/hl;

    invoke-direct {v3, p1}, Lf62/hl;-><init>(Ld87/s;)V

    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v0

    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v0, v1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, Lp51/k;

    const-string v2, "kind"

    invoke-direct {v1, v2, v0}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v1}, [Lp51/k;

    move-result-object v0

    new-instance v1, Lf67/v;

    const/4 v2, 0x5

    invoke-direct {v1, p1, v2}, Lf67/v;-><init>(Ljava/lang/Object;B)V

    invoke-static {p0, v3, v0, v1}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->CS(Lf62/jc;Lf62/hk;[Lp51/k;Lp69/b;)V

    return-void
.end method

.method public static final CS(Lf62/jc;Lf62/hk;[Lp51/k;Lp69/b;)V
    .locals 7

    invoke-virtual {p0}, Lf62/jc;->FB()Lp83/n;

    move-result-object v0

    invoke-interface {v0, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0}, Lf62/jc;->FB()Lp83/n;

    move-result-object v0

    invoke-interface {v0, p1}, Lp83/n;->DB(Ljava/lang/Object;)Lp83/n;

    move-result-object v0

    iget-object v1, p0, Lf62/jc;->F6:Lh9/cj;

    invoke-virtual {v1, v0}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    sget-object v0, Lg59/b1;->B:Lg59/b1;

    new-instance v1, Lcom/anthropic/claude/core/telemetry/SilentException;

    invoke-interface {p3}, Lp69/b;->invoke()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-direct {v1, v2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    new-instance v3, Lc13/q;

    const/4 v2, 0x3

    invoke-direct {v3, v2}, Lc13/q;-><init>(I)V

    invoke-virtual {p0}, Lf62/jc;->FL()Lf62/k0;

    move-result-object v2

    iget-object v2, v2, Lf62/k0;->B:Lf60/dd;

    invoke-virtual {v2}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v2

    new-instance v4, Lp51/k;

    const-string v5, "server_status"

    invoke-direct {v4, v5, v2}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v3, v4}, Lc13/q;->B(Ljava/lang/Object;)V

    invoke-virtual {p0}, Lf62/jc;->BT()Lf62/k;

    move-result-object v2

    iget-boolean v2, v2, Lf62/k;->B:Z

    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    new-instance v4, Lp51/k;

    const-string v5, "connected"

    invoke-direct {v4, v5, v2}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v3, v4}, Lc13/q;->B(Ljava/lang/Object;)V

    invoke-virtual {v3, p2}, Lc13/q;->C(Ljava/lang/Object;)V

    iget-object v2, v3, Lc13/q;->B:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v3

    new-array v3, v3, [Lp51/k;

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v2

    check-cast v2, [Lp51/k;

    invoke-static {v2}, Lp52/bk;->BC([Lp51/k;)Ljava/util/Map;

    move-result-object v2

    invoke-static {p0, v2}, Lf60/b1;->H(Lf60/db;Ljava/util/Map;)Ljava/util/Map;

    move-result-object v4

    const-string v2, "hub_store"

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    filled-new-array {v2, p1}, [Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lp52/v;->T([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v5

    sget-object v3, Lg59/z;->CG:Lg59/z;

    const/4 v2, 0x0

    const/16 v6, 0x12

    invoke-static/range {v0 .. v6}, Lg59/b1;->M(Lg59/b1;Ljava/lang/Throwable;Ljava/lang/String;Lg59/z;Ljava/util/Map;Ljava/util/List;I)V

    return-void
.end method

.method public static final CT(Lf62/dm;J)V
    .locals 11

    iget-object v0, p0, Lf62/dm;->L2:Ld87/b4;

    iget-object p0, p0, Lf62/dm;->K1:Le92/bb;

    invoke-virtual {p0}, Le92/bb;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->longValue()J

    move-result-wide v3

    iget-object v10, v0, Ld87/b4;->H:Lj4/b1;

    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-virtual {v10, v0}, Lj4/b1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ld87/t;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Ld87/t;->H()Ld87/r;

    move-result-object v1

    move-object v2, v0

    if-eqz v1, :cond_0

    const/4 v2, 0x0

    const/4 v5, 0x3

    invoke-static {v1, v3, v4, v2, v5}, Ld87/r;->B38(Ld87/r;JZI)Ld87/r;

    move-result-object v5

    const/4 v1, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const v9, 0x1f7ff

    invoke-static/range {v0 .. v9}, Ld87/t;->B(Ld87/t;Ljava/lang/String;Ld87/q;Ljava/lang/Long;Ld87/z;Ld87/r;Ld87/bm;Ljava/lang/Long;ZI)Ld87/t;

    move-result-object v2

    :cond_0
    if-eq v2, v0, :cond_1

    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-virtual {v10, v0, v2}, Lj4/b1;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    return-void
.end method

.method public static final CV(Lf62/dm;Lg04/bf;)V
    .locals 3

    invoke-virtual {p1}, Lg04/bf;->B()V

    iget-object v0, p1, Lg04/bf;->C:Lf60/db;

    check-cast v0, Lf62/jc;

    invoke-virtual {v0}, Lf62/jc;->FJ()Lf78/bj;

    move-result-object v1

    if-eqz v1, :cond_0

    invoke-virtual {p1}, Lg04/bf;->B()V

    iget-object v0, v0, Lf62/jc;->F5:Lh9/cj;

    const/4 v2, 0x0

    invoke-virtual {v0, v2}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    iget-wide v0, v1, Lf78/bj;->B:J

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    new-instance v1, Lg59/b2;

    const-string v2, "version"

    invoke-direct {v1, v2, v0}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    filled-new-array {v1}, [Lg59/b2;

    move-result-object v0

    const-string v1, "hub send waiting on sign-in resumed"

    invoke-virtual {p0, v1, v0}, Lf62/dm;->F9(Ljava/lang/String;[Lg59/b2;)V

    iget-object p0, p0, Lf62/dm;->MG:Lp90/b0;

    if-eqz p0, :cond_0

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {p0, v0}, Lp90/cm;->C5(Ljava/lang/Object;)Z

    :cond_0
    return-void
.end method

.method public static final CW(Lf62/dm;Lf62/jc;Lf88/tp;)Z
    .locals 3

    invoke-static {p0, p2}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->BS(Lf62/dm;Lf88/tp;)Ljava/util/LinkedHashSet;

    move-result-object p0

    iget-object p1, p1, Lf62/jc;->B:Lg04/f;

    invoke-virtual {p1}, Lg04/f;->C9()Lp83/j;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_5

    :cond_0
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_5

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lf88/kw;

    instance-of v0, v2, Lf88/kt;

    if-eqz v0, :cond_1

    check-cast v2, Lf88/kt;

    iget-object v0, v2, Lf88/kt;->KB:Lf88/m0;

    invoke-interface {v0}, Lf88/m0;->isOpen()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {v2}, Lf88/kt;->F()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_2

    const/4 v0, 0x0

    :cond_2
    invoke-static {p0, v0}, Lp52/b2;->BQ(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4

    iget-object v0, v2, Lf88/kt;->CH:Ljava/lang/String;

    if-nez v0, :cond_3

    const/4 v0, 0x0

    :cond_3
    invoke-static {p0, v0}, Lp52/b2;->BQ(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    :cond_4
    const/4 v0, 0x1

    return v0

    :cond_5
    const/4 v0, 0x0

    return v0
.end method

.method public static final CX(Lf62/dm;Ljava/lang/String;)Lc61/c68;
    .locals 6

    invoke-static {p0, p1}, Lf76/bj;->B3(Lf62/dm;Ljava/lang/String;)Lc61/c68;

    move-result-object v2

    iget-object v3, p0, Lf62/dm;->MC:Ljava/util/HashMap;

    if-eqz v2, :cond_2

    invoke-virtual {v3, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lf62/cp;

    if-eqz v0, :cond_1

    invoke-static {v2}, Lf70/b5;->V(Lc61/c68;)Z

    move-result v1

    if-nez v1, :cond_0

    invoke-virtual {v3, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    return-object v2

    :cond_0
    invoke-virtual {v0}, Lf62/cp;->B39()Ljava/lang/Long;

    move-result-object v0

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v4

    iget-object p0, p0, Lf62/dm;->LB:Le37/c6;

    iget-object v0, p0, Le37/c6;->K:Ljava/lang/Object;

    check-cast v0, Ld88/c;

    invoke-virtual {v2}, Lc61/c68;->W()Ljava/lang/String;

    move-result-object v1

    iget-object v0, v0, Ld88/c;->L:Ljava/util/LinkedHashMap;

    invoke-virtual {v0, v1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Long;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    cmp-long v0, v0, v4

    if-lez v0, :cond_2

    invoke-virtual {v3, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    return-object v2

    :cond_2
    const/4 v0, 0x0

    return-object v0
.end method

.method public static final CZ(Lf62/dm;Lf62/jc;Ld87/t;)Z
    .locals 3

    invoke-virtual {p2}, Ld87/t;->M()Ld87/s;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    const/4 v2, 0x1

    if-eqz v0, :cond_0

    if-ne v0, v2, :cond_2

    invoke-virtual {p2}, Ld87/t;->W()J

    move-result-wide v0

    invoke-static {p0, p1, v0, v1}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->D2(Lf62/dm;Lf62/jc;J)Lf88/kt;

    move-result-object p1

    if-eqz p1, :cond_2

    iget-object v0, p1, Lf88/kt;->CG:Lf88/k3;

    iget-object v0, v0, Lf88/k3;->B:Ljava/lang/String;

    invoke-static {p0, v0}, Lf76/bj;->B6(Lf62/dm;Ljava/lang/String;)Z

    move-result p0

    xor-int/lit8 v0, p0, 0x1

    return v0

    :cond_0
    invoke-virtual {p2}, Ld87/t;->W()J

    move-result-wide v0

    invoke-static {p0, p1, v0, v1}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->D2(Lf62/dm;Lf62/jc;J)Lf88/kt;

    move-result-object p1

    if-eqz p1, :cond_2

    invoke-virtual {p1}, Lf88/kt;->F()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    invoke-static {p0, v0}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->CX(Lf62/dm;Ljava/lang/String;)Lc61/c68;

    move-result-object v1

    :cond_1
    if-nez v1, :cond_2

    iget-object v0, p1, Lf88/kt;->CG:Lf88/k3;

    iget-object v0, v0, Lf88/k3;->B:Ljava/lang/String;

    invoke-static {p0, v0}, Lf76/bj;->B6(Lf62/dm;Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_2

    return v2

    :cond_2
    const/4 v0, 0x0

    return v0
.end method

.method public static final D(Ljava/lang/Throwable;Ljava/lang/String;ZZ)Lf60/d4;
    .locals 12

    .line 1
    instance-of v0, p0, Lcom/anthropic/claude/conversation/bardhub/sends/SendWithdrawnByStop;

    .line 2
    .line 3
    move v5, p2

    .line 4
    move v6, p3

    .line 5
    const/4 v4, 0x0

    .line 6
    const/4 v7, 0x0

    .line 7
    const/4 v8, 0x0

    .line 8
    if-nez v0, :cond_b

    .line 9
    .line 10
    instance-of v9, p0, Lcom/anthropic/claude/conversation/bardhub/HubMutationRejectedException;

    .line 11
    .line 12
    const/4 v0, 0x0

    .line 13
    if-eqz v9, :cond_0

    .line 14
    .line 15
    move-object v0, p0

    .line 16
    check-cast v0, Lcom/anthropic/claude/conversation/bardhub/HubMutationRejectedException;

    .line 17
    .line 18
    :cond_0
    const/4 v1, 0x1

    .line 19
    if-eqz v0, :cond_1

    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/anthropic/claude/conversation/bardhub/HubMutationRejectedException;->J()Z

    .line 22
    .line 23
    .line 24
    move-result v0

    .line 25
    if-eq v0, v1, :cond_b

    .line 26
    .line 27
    :cond_1
    sget-object v0, Lf70/v;->B:Lq14/w;

    .line 28
    .line 29
    invoke-static {p0}, Lf70/v;->B(Ljava/lang/Throwable;)Lcom/anthropic/claude/api/errors/b;

    .line 30
    .line 31
    .line 32
    move-result-object v2

    .line 33
    invoke-static {p0, v2}, Lf70/v;->BK(Ljava/lang/Throwable;Lcom/anthropic/claude/api/errors/b;)Lf88/cw;

    .line 34
    .line 35
    .line 36
    move-result-object v3

    .line 37
    const/4 v0, 0x0

    .line 38
    if-eqz v9, :cond_2

    .line 39
    .line 40
    move-object v0, p0

    .line 41
    check-cast v0, Lcom/anthropic/claude/conversation/bardhub/HubMutationRejectedException;

    .line 42
    .line 43
    :cond_2
    if-eqz v0, :cond_3

    .line 44
    .line 45
    invoke-virtual {v0}, Lcom/anthropic/claude/conversation/bardhub/HubMutationRejectedException;->D()Z

    .line 46
    .line 47
    .line 48
    move-result v0

    .line 49
    if-eq v0, v1, :cond_5

    .line 50
    .line 51
    :cond_3
    instance-of v0, p0, Lcom/anthropic/claude/conversation/bardhub/HubConversationStatusException;

    .line 52
    .line 53
    const/4 v11, 0x0

    .line 54
    if-eqz v0, :cond_4

    .line 55
    .line 56
    move-object v11, p0

    .line 57
    check-cast v11, Lcom/anthropic/claude/conversation/bardhub/HubConversationStatusException;

    .line 58
    .line 59
    :cond_4
    const/4 v10, 0x0

    .line 60
    if-eqz v11, :cond_6

    .line 61
    .line 62
    invoke-virtual {v11}, Lcom/anthropic/claude/conversation/bardhub/HubConversationStatusException;->B()Z

    .line 63
    .line 64
    .line 65
    move-result v0

    .line 66
    if-ne v0, v1, :cond_6

    .line 67
    .line 68
    :cond_5
    const/4 v10, 0x1

    .line 69
    :cond_6
    const/4 v0, 0x0

    .line 70
    if-eqz v9, :cond_7

    .line 71
    .line 72
    move-object v0, p0

    .line 73
    check-cast v0, Lcom/anthropic/claude/conversation/bardhub/HubMutationRejectedException;

    .line 74
    .line 75
    :cond_7
    if-eqz v0, :cond_8

    .line 76
    .line 77
    invoke-virtual {v0}, Lcom/anthropic/claude/conversation/bardhub/HubMutationRejectedException;->F()Z

    .line 78
    .line 79
    .line 80
    move-result v0

    .line 81
    const/4 v9, 0x1

    .line 82
    if-eq v0, v1, :cond_9

    .line 83
    .line 84
    :cond_8
    const/4 v9, 0x0

    .line 85
    :cond_9
    new-instance v0, Lf60/d4;

    .line 86
    .line 87
    instance-of v11, v3, Lf88/ct;

    .line 88
    .line 89
    if-eqz v11, :cond_a

    .line 90
    .line 91
    check-cast v3, Lf88/ct;

    .line 92
    .line 93
    invoke-static {p0}, Lf70/v;->BG(Ljava/lang/Throwable;)Ljava/util/Set;

    .line 94
    .line 95
    .line 96
    move-result-object p0

    .line 97
    invoke-static {v3, p0, v10, v9}, Lf88/ct;->B38(Lf88/ct;Ljava/util/Set;ZZ)Lf88/ct;

    .line 98
    .line 99
    .line 100
    move-result-object v3

    .line 101
    :cond_a
    move-object v1, p1

    .line 102
    const/16 v9, 0x192

    .line 103
    .line 104
    invoke-direct/range {v0 .. v9}, Lf60/d4;-><init>(Ljava/lang/String;Lcom/anthropic/claude/api/errors/b;Lf88/cw;Lf60/d6;ZZZZI)V

    .line 105
    .line 106
    .line 107
    return-object v0

    .line 108
    :cond_b
    new-instance v0, Lf60/d4;

    .line 109
    .line 110
    sget-object v3, Lf88/cv;->CH:Lf88/cv;

    .line 111
    .line 112
    move-object v1, p1

    .line 113
    const/4 v2, 0x0

    .line 114
    const/16 v9, 0x196

    .line 115
    .line 116
    invoke-direct/range {v0 .. v9}, Lf60/d4;-><init>(Ljava/lang/String;Lcom/anthropic/claude/api/errors/b;Lf88/cw;Lf60/d6;ZZZZI)V

    .line 117
    .line 118
    .line 119
    return-object v0
.end method

.method public static final D0(Lf62/dm;Lf62/jc;)Lf88/tp;
    .locals 7

    iget-object v0, p1, Lf62/jc;->B:Lg04/f;

    invoke-virtual {v0}, Lg04/f;->BC()Lp83/l;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_0
    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    move-object v3, v5

    check-cast v3, Ljava/util/Map$Entry;

    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lf88/tp;

    invoke-static {v0}, Lf60/d9;->J(Lf88/tp;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lf88/tp;

    invoke-static {p0, p1, v0}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->DV(Lf62/dm;Lf62/jc;Lf88/tp;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lf88/tp;

    invoke-static {p1, v0}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->DT(Lf62/jc;Lf88/tp;)Lf88/kt;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-static {p0, v0}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->DB(Lf62/dm;Lf88/kt;)Z

    move-result v0

    if-eqz v0, :cond_0

    :cond_1
    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_2
    invoke-virtual {p1}, Lf62/jc;->FL()Lf62/k0;

    move-result-object v0

    iget-object v0, v0, Lf62/k0;->G:Lc61/kw;

    invoke-static {v0}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->C8(Lc61/kw;)Ljava/util/Set;

    move-result-object p0

    move-object v0, p0

    check-cast v0, Ljava/util/Collection;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_7

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result p1

    const/4 v4, 0x0

    :cond_3
    const/4 v3, 0x0

    if-ge v4, p1, :cond_5

    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    add-int/lit8 v4, v4, 0x1

    move-object v5, v3

    check-cast v5, Ljava/util/Map$Entry;

    invoke-interface {v5}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lk32/d5;

    iget-object v0, v0, Lk32/d5;->B:Ljava/lang/String;

    invoke-interface {p0, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_5

    invoke-interface {v5}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lf88/tp;

    iget-object v0, v0, Lf88/tp;->C:Ljava/lang/String;

    invoke-interface {p0, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_5

    invoke-interface {v5}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lf88/tp;

    invoke-virtual {v0}, Lf88/tp;->C()Ljava/lang/String;

    move-result-object v0

    invoke-interface {p0, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_5

    move-object v6, p0

    check-cast v6, Ljava/lang/Iterable;

    invoke-interface {v5}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lf88/tp;

    invoke-virtual {v0}, Lf88/tp;->F()Lf88/k7;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_4

    invoke-virtual {v0}, Lf88/k7;->FJ()Ljava/lang/String;

    move-result-object v1

    :cond_4
    invoke-static {v6, v1}, Lp52/b2;->BQ(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    :cond_5
    check-cast v3, Ljava/util/Map$Entry;

    if-eqz v3, :cond_6

    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lf88/tp;

    return-object v0

    :cond_6
    const/4 v0, 0x0

    return-object v0

    :cond_7
    new-instance p0, Ljava/util/ArrayList;

    const/16 v0, 0xa

    invoke-static {v2, v0}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v0

    invoke-direct {p0, v0}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v4

    const/4 v3, 0x0

    :goto_1
    if-ge v3, v4, :cond_8

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    add-int/lit8 v3, v3, 0x1

    check-cast v0, Ljava/util/Map$Entry;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lf88/tp;

    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_8
    invoke-virtual {p1}, Lf62/jc;->FL()Lf62/k0;

    move-result-object v0

    iget-object v2, v0, Lf62/k0;->C:Ljava/lang/String;

    if-nez v2, :cond_9

    invoke-static {p0}, Lp52/b2;->C3(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lf88/tp;

    return-object v0

    :cond_9
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    move-result v6

    const/4 v4, 0x0

    :cond_a
    const/4 v3, 0x0

    if-ge v4, v6, :cond_e

    invoke-virtual {p0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    add-int/lit8 v4, v4, 0x1

    move-object v5, v3

    check-cast v5, Lf88/tp;

    iget-object v0, v5, Lf88/tp;->C:Ljava/lang/String;

    invoke-static {v0, v2}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_e

    invoke-virtual {v5}, Lf88/tp;->C()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v2}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_e

    invoke-static {p1, v5}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->DT(Lf62/jc;Lf88/tp;)Lf88/kt;

    move-result-object v0

    if-eqz v0, :cond_b

    invoke-virtual {v0}, Lf88/kt;->F()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_c

    :cond_b
    const/4 v0, 0x0

    :cond_c
    invoke-static {v0, v2}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_e

    invoke-virtual {v5}, Lf88/tp;->F()Lf88/k7;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_d

    invoke-virtual {v0}, Lf88/k7;->FJ()Ljava/lang/String;

    move-result-object v1

    :cond_d
    invoke-static {v1, v2}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_a

    :cond_e
    check-cast v3, Lf88/tp;

    if-nez v3, :cond_f

    invoke-static {p0}, Lp52/b2;->C3(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lf88/tp;

    return-object v0

    :cond_f
    return-object v3
.end method

.method public static final D1(Lf62/jc;J)Z
    .locals 5

    invoke-virtual {p0}, Lf62/jc;->FK()Lp83/l;

    move-result-object v0

    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lf62/j9;

    const/4 v2, 0x0

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Lf62/j9;->B()Ljava/util/Set;

    move-result-object v4

    invoke-virtual {p0}, Lf62/jc;->BL()Lf88/dx;

    move-result-object p0

    iget-object v0, p0, Lf88/dx;->F:Ljava/util/List;

    const/4 v3, 0x0

    if-eqz v0, :cond_0

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_2

    :cond_0
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lf88/k3;

    invoke-static {v0}, Lb0/c;->BJ(Lf88/k3;)Z

    move-result v1

    if-eqz v1, :cond_1

    iget-object v0, v0, Lf88/k3;->B:Ljava/lang/String;

    new-instance v1, Lk32/d5;

    invoke-direct {v1, v0}, Lk32/d5;-><init>(Ljava/lang/String;)V

    move-object v0, v4

    check-cast v0, Ljava/util/HashSet;

    invoke-virtual {v0, v1}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    add-int/lit8 v3, v3, 0x1

    if-gez v3, :cond_1

    invoke-static {}, Lp52/v;->B2()V

    throw v2

    :cond_2
    check-cast v4, Ljava/util/HashSet;

    invoke-virtual {v4}, Ljava/util/HashSet;->size()I

    move-result v0

    if-ge v3, v0, :cond_3

    const/4 v0, 0x1

    return v0

    :cond_3
    return v2
.end method

.method public static final D2(Lf62/dm;Lf62/jc;J)Lf88/kt;
    .locals 3

    iget-object p0, p0, Lf62/dm;->L2:Ld87/b4;

    invoke-virtual {p0, p2, p3}, Ld87/b4;->Q(J)Ld87/t;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ld87/t;->R()Ljava/lang/Long;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide p2

    :cond_0
    iget-object p1, p1, Lf62/jc;->B:Lg04/f;

    invoke-virtual {p1}, Lg04/f;->C9()Lp83/j;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Lp52/b;

    invoke-virtual {v1}, Lp52/b;->B()I

    move-result v1

    invoke-interface {v0, v1}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    move-result-object p0

    :cond_1
    invoke-interface {p0}, Ljava/util/ListIterator;->hasPrevious()Z

    move-result v0

    const/4 v2, 0x0

    if-eqz v0, :cond_2

    invoke-interface {p0}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    move-result-object v2

    move-object v0, v2

    check-cast v0, Lf88/kw;

    instance-of v1, v0, Lf88/kt;

    if-eqz v1, :cond_1

    check-cast v0, Lf88/kt;

    iget-object v0, v0, Lf88/kt;->CK:Ljava/lang/Long;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    cmp-long v0, v0, p2

    if-nez v0, :cond_1

    :cond_2
    instance-of v0, v2, Lf88/kt;

    nop

    if-eqz v0, :cond_3

    check-cast v2, Lf88/kt;

    return-object v2

    :cond_3
    const/4 v0, 0x0

    return-object v0
.end method

.method public static final D3(Lf62/dm;Lf62/jc;Lf88/kt;)Ljava/lang/String;
    .locals 2

    iget-object v0, p2, Lf88/kt;->CF:Lf88/k3;

    if-nez v0, :cond_1

    iget-object p0, p0, Lf62/dm;->L2:Ld87/b4;

    iget-object v0, p2, Lf88/kt;->CK:Ljava/lang/Long;

    if-eqz v0, :cond_2

    iget-object v1, p0, Ld87/b4;->H:Lj4/b1;

    invoke-virtual {v1, v0}, Lj4/b1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ld87/t;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ld87/t;->M()Ld87/s;

    move-result-object v1

    :cond_0
    sget-object v0, Ld87/s;->CL:Ld87/s;

    if-eq v1, v0, :cond_2

    :cond_1
    invoke-virtual {p2}, Lf88/kt;->F()Ljava/lang/String;

    move-result-object p2

    if-nez p2, :cond_3

    :cond_2
    const-string v0, ""

    return-object v0

    :cond_3
    iget-object p1, p1, Lf62/jc;->B:Lg04/f;

    iget-object v0, p1, Lg04/f;->G:Lf88/f7;

    invoke-static {v0, p2}, Lf88/f8;->L(Lf88/f7;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public static final D4(Lf62/dm;Lf62/jc;Ljava/lang/String;Ljava/lang/String;)Z
    .locals 5

    if-eqz p2, :cond_5

    iget-object v0, p1, Lf62/jc;->B:Lg04/f;

    invoke-virtual {v0}, Lg04/f;->BC()Lp83/l;

    move-result-object v0

    invoke-static {v0, p3}, Ld98/fq;->H(Lp83/l;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lf88/tp;

    const/4 v3, 0x0

    if-eqz v0, :cond_0

    iget-object v3, v0, Lf88/tp;->F:Ljava/util/Set;

    :cond_0
    if-nez v3, :cond_1

    sget-object v3, Lp52/bc_;->CF:Lp52/bc_;

    :cond_1
    invoke-virtual {p1}, Lf62/jc;->FL()Lf62/k0;

    move-result-object v0

    iget-object v0, v0, Lf62/k0;->G:Lc61/kw;

    if-eqz v0, :cond_5

    invoke-static {v0}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->DH(Lc61/kw;)Ljava/util/Set;

    move-result-object v1

    iget-object v2, v0, Lc61/kw;->CM:Lc61/kq;

    sget-object v4, Lc61/kq;->CJ:Lc61/kq;

    if-eq v2, v4, :cond_2

    invoke-static {p0, p1, v0, p2, p3}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->B7(Lf62/dm;Lf62/jc;Lc61/kw;Ljava/lang/String;Ljava/lang/String;)Z

    move-result p1

    if-nez p1, :cond_2

    invoke-static {p0, v1, p2, p3}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->C9(Lf62/dm;Ljava/util/Set;Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_5

    invoke-static {p0, p2}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->C0(Lf62/dm;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_5

    :cond_2
    invoke-static {p0, p2}, Lf76/bj;->B9(Lf62/dm;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_5

    invoke-static {p0, p3}, Lf76/bj;->B7(Lf62/dm;Ljava/lang/String;)Z

    move-result p3

    if-nez p3, :cond_5

    invoke-static {p2}, Lp52/v;->B1(Ljava/lang/Object;)Ljava/util/Set;

    move-result-object p2

    const/4 v1, 0x1

    invoke-static {p0, p2, v1}, Lf76/bj;->B5(Lf62/dm;Ljava/util/Set;Z)Ljava/util/ArrayList;

    move-result-object p0

    invoke-virtual {p0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_4

    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    move-result p1

    const/4 v4, 0x0

    :cond_3
    if-ge v4, p1, :cond_4

    invoke-virtual {p0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    add-int/2addr v4, v1

    check-cast v0, Lk32/d5;

    iget-object v0, v0, Lk32/d5;->B:Ljava/lang/String;

    invoke-static {v0, v3}, Ld54/ss;->B8(Ljava/lang/String;Ljava/util/Set;)Z

    move-result v0

    if-nez v0, :cond_3

    goto :goto_0

    :cond_4
    return v1

    :cond_5
    :goto_0
    const/4 v0, 0x0

    return v0
.end method

.method public static final D5(Lf62/dm;Lf62/jc;Ld87/t;)Z
    .locals 2

    invoke-virtual {p2}, Ld87/t;->Z()Z

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual {p2}, Ld87/t;->W()J

    move-result-wide v0

    invoke-static {p0, p1, v0, v1}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->D2(Lf62/dm;Lf62/jc;J)Lf88/kt;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    iget-object v1, v0, Lf88/kt;->KB:Lf88/m0;

    :cond_0
    sget-object v0, Lf88/kq;->CH:Lf88/kq;

    invoke-static {v1, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual {p2}, Ld87/t;->W()J

    move-result-wide v0

    invoke-static {p0, p1, v0, v1}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->DC(Lf62/dm;Lf62/jc;J)Z

    move-result v0

    if-nez v0, :cond_1

    const/4 v0, 0x0

    return v0

    :cond_1
    const/4 v0, 0x1

    return v0
.end method

.method public static final D6(Lf60/dd;)Z
    .locals 1

    sget-object v0, Lf60/dd;->CG:Lf60/dd;

    if-eq p0, v0, :cond_0

    sget-object v0, Lf60/dd;->CJ:Lf60/dd;

    if-eq p0, v0, :cond_0

    sget-object v0, Lf60/dd;->CH:Lf60/dd;

    if-eq p0, v0, :cond_0

    const/4 v0, 0x0

    return v0

    :cond_0
    const/4 v0, 0x1

    return v0
.end method

.method public static final D7(Lf62/dm;JLjava/lang/Throwable;)Z
    .locals 3

    instance-of v0, p3, Lcom/anthropic/claude/conversation/bardhub/SendGivenUpBehindAnotherSend;

    if-nez v0, :cond_3

    iget-object v0, p0, Lf62/dm;->L2:Ld87/b4;

    invoke-virtual {v0, p1, p2}, Ld87/b4;->Q(J)Ld87/t;

    move-result-object v2

    if-eqz v2, :cond_3

    invoke-static {p3}, Lg59/q;->R(Ljava/lang/Throwable;)Z

    move-result v0

    if-nez v0, :cond_1

    invoke-static {p3}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->R(Ljava/lang/Throwable;)Lp78/r;

    move-result-object p3

    invoke-interface {p3}, Lp78/r;->iterator()Ljava/util/Iterator;

    move-result-object p3

    :cond_0
    invoke-interface {p3}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    invoke-interface {p3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Throwable;

    instance-of v0, v0, Ld85/x;

    if-eqz v0, :cond_0

    :cond_1
    const/4 v1, 0x1

    :cond_2
    invoke-virtual {v2}, Ld87/t;->H()Ld87/r;

    move-result-object v0

    if-nez v0, :cond_4

    invoke-virtual {v2}, Ld87/t;->J()Z

    move-result v0

    if-eqz v0, :cond_3

    if-eqz v1, :cond_4

    iget-object p0, p0, Lf62/dm;->MD:Ljava/util/HashSet;

    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-virtual {p0, v0}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4

    :cond_3
    const/4 v0, 0x0

    return v0

    :cond_4
    const/4 v0, 0x1

    return v0
.end method

.method public static final D8(Lf62/dm;JLjava/lang/Throwable;)Z
    .locals 1

    iget-object p0, p0, Lf62/dm;->L2:Ld87/b4;

    invoke-virtual {p0, p1, p2}, Ld87/b4;->Q(J)Ld87/t;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Ld87/t;->H()Ld87/r;

    move-result-object v0

    if-nez v0, :cond_1

    sget-object v0, Lf70/v;->B:Lq14/w;

    invoke-static {p3}, Lf70/v;->B4(Ljava/lang/Throwable;)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-static {p3}, Lf70/v;->BJ(Ljava/lang/Throwable;)Z

    move-result v0

    if-nez v0, :cond_1

    invoke-static {p3}, Lf70/v;->B(Ljava/lang/Throwable;)Lcom/anthropic/claude/api/errors/b;

    move-result-object p3

    const/4 v0, 0x0

    if-eqz p3, :cond_0

    invoke-static {p3}, Lc98/n;->D(Lcom/anthropic/claude/api/errors/b;)Ljava/lang/String;

    move-result-object v0

    :cond_0
    if-eqz v0, :cond_1

    const/4 v0, 0x1

    return v0

    :cond_1
    const/4 v0, 0x0

    return v0
.end method

.method public static final D9(Lf62/dm;Lf62/jc;Ljava/lang/String;Lf88/tp;Z)Ljava/util/ArrayList;
    .locals 7

    invoke-static {p0, p3}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->BS(Lf62/dm;Lf88/tp;)Ljava/util/LinkedHashSet;

    move-result-object v0

    invoke-static {p0, v0, p4}, Lf76/bj;->B5(Lf62/dm;Ljava/util/Set;Z)Ljava/util/ArrayList;

    move-result-object v4

    new-instance p0, Ljava/util/ArrayList;

    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v6

    const/4 v2, 0x0

    :cond_0
    :goto_0
    if-ge v2, v6, :cond_1

    invoke-virtual {v4, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    add-int/lit8 v2, v2, 0x1

    move-object v0, v5

    check-cast v0, Lk32/d5;

    iget-object v3, v0, Lk32/d5;->B:Ljava/lang/String;

    iget-object v0, p3, Lf88/tp;->C:Ljava/lang/String;

    invoke-static {v3, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-static {p1, p2, p3}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->CQ(Lf62/jc;Ljava/lang/String;Lf88/tp;)Ljava/util/LinkedHashSet;

    move-result-object v0

    new-instance v1, Lk32/d5;

    invoke-direct {v1, v3}, Lk32/d5;-><init>(Ljava/lang/String;)V

    invoke-interface {v0, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p3, Lf88/tp;->F:Ljava/util/Set;

    invoke-static {v3, v0}, Ld54/ss;->B8(Ljava/lang/String;Ljava/util/Set;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    return-object p0
.end method

.method public static final DB(Lf62/dm;Lf88/kt;)Z
    .locals 2

    iget-object p1, p1, Lf88/kt;->CK:Ljava/lang/Long;

    if-eqz p1, :cond_1

    iget-object p0, p0, Lf62/dm;->L2:Ld87/b4;

    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    invoke-virtual {p0, v0, v1}, Ld87/b4;->Q(J)Ld87/t;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Ld87/t;->Z()Z

    move-result v1

    if-nez v1, :cond_0

    invoke-virtual {v0}, Ld87/t;->T()Z

    move-result v0

    if-eqz v0, :cond_1

    :cond_0
    const/4 v0, 0x1

    return v0

    :cond_1
    const/4 v0, 0x0

    return v0
.end method

.method public static final DC(Lf62/dm;Lf62/jc;J)Z
    .locals 3

    invoke-static {p0, p1, p2, p3}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->D2(Lf62/dm;Lf62/jc;J)Lf88/kt;

    move-result-object v2

    if-eqz v2, :cond_3

    iget-object v0, v2, Lf88/kt;->KB:Lf88/m0;

    invoke-interface {v0}, Lf88/m0;->isOpen()Z

    move-result v0

    if-nez v0, :cond_0

    const/4 v2, 0x0

    :cond_0
    if-eqz v2, :cond_3

    invoke-virtual {p1}, Lf62/jc;->CJ()Ljava/lang/String;

    move-result-object p1

    iget-object v0, v2, Lf88/kt;->CG:Lf88/k3;

    iget-object v0, v0, Lf88/k3;->B:Ljava/lang/String;

    const/4 v1, 0x0

    if-eqz p1, :cond_1

    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    :cond_1
    if-nez v1, :cond_2

    iget-object v0, v2, Lf88/kt;->CF:Lf88/k3;

    if-eqz v0, :cond_3

    iget-object v0, v0, Lf88/k3;->B:Ljava/lang/String;

    invoke-static {p0, v0}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->CX(Lf62/dm;Ljava/lang/String;)Lc61/c68;

    move-result-object p0

    if-eqz p0, :cond_3

    invoke-static {p0}, Lf70/b5;->V(Lc61/c68;)Z

    move-result v0

    if-nez v0, :cond_3

    :cond_2
    const/4 v0, 0x1

    return v0

    :cond_3
    const/4 v0, 0x0

    return v0
.end method

.method public static final DD(Lf62/dm;Lc61/ln;JLjava/util/Set;)Lc61/ln;
    .locals 7

    iget-object v0, p0, Lf62/dm;->L2:Ld87/b4;

    move-wide v1, p2

    move-object v3, p4

    const-wide/16 v4, 0x0

    const/4 v6, 0x4

    invoke-static/range {v0 .. v6}, Ld87/b4;->B5(Ld87/b4;JLjava/util/Set;JI)Ljava/util/ArrayList;

    move-result-object p0

    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    move-result v3

    const/4 v0, 0x0

    :goto_0
    if-ge v0, v3, :cond_0

    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    add-int/lit8 v0, v0, 0x1

    check-cast v1, Ld87/m;

    invoke-static {v1, p1}, Lp6/f;->R(Ld87/m;Lc61/ln;)Lc61/ln;

    move-result-object p1

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_6

    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    move-result p4

    const/4 v4, 0x0

    :cond_1
    if-ge v4, p4, :cond_6

    invoke-virtual {p0, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    add-int/lit8 v4, v4, 0x1

    check-cast v3, Ld87/m;

    instance-of v0, v3, Ld87/h;

    if-eqz v0, :cond_2

    check-cast v3, Ld87/h;

    goto :goto_1

    :cond_2
    const/4 v3, 0x0

    :goto_1
    const/4 v1, 0x0

    if-eqz v3, :cond_3

    iget-object v0, v3, Ld87/h;->JX:Lc61/ln;

    if-eqz v0, :cond_3

    iget-object v1, v0, Lc61/ln;->JX:Ljava/lang/Integer;

    :cond_3
    if-eqz v1, :cond_1

    sget-boolean v0, Lf70/bd;->B:Z

    const/4 v0, 0x0

    if-eqz p1, :cond_4

    iget-object v0, p1, Lc61/ln;->JX:Ljava/lang/Integer;

    :cond_4
    invoke-static {v0}, Lf70/bd;->B(Ljava/lang/Integer;)Z

    move-result v0

    if-eqz v0, :cond_6

    if-eqz p1, :cond_5

    invoke-static {p1}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->F7(Lc61/ln;)Lc61/ln;

    move-result-object v0

    return-object v0

    :cond_5
    const/4 v0, 0x0

    return-object v0

    :cond_6
    return-object p1
.end method

.method public static final DF(Lf62/dm;Lf62/jc;)V
    .locals 5

    iget-object p0, p0, Lf62/dm;->LB:Le37/c6;

    invoke-virtual {p1}, Lf62/jc;->DJ()Lf88/kx;

    move-result-object v4

    if-eqz v4, :cond_5

    iget-object v0, p0, Le37/c6;->K:Ljava/lang/Object;

    check-cast v0, Ld88/c;

    invoke-virtual {v0}, Ld88/c;->F()Ld88/l;

    move-result-object v0

    if-nez v0, :cond_6

    iget-object v0, p0, Le37/c6;->K:Ljava/lang/Object;

    check-cast v0, Ld88/c;

    iget-object v0, v0, Ld88/c;->C:Ljava/util/LinkedHashMap;

    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;

    move-result-object v3

    check-cast v3, Ljava/lang/Iterable;

    instance-of v0, v3, Ljava/util/Collection;

    if-eqz v0, :cond_0

    move-object v0, v3

    check-cast v0, Ljava/util/Collection;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_2

    :cond_0
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lc61/c68;

    invoke-virtual {v0}, Lc61/c68;->B9()Lc61/d18;

    move-result-object v1

    sget-object v2, Lc61/d18;->CJ:Lc61/d18;

    if-ne v1, v2, :cond_1

    invoke-static {v0}, Ld88/f;->K(Lc61/c68;)Z

    move-result v0

    if-eqz v0, :cond_1

    goto :goto_0

    :cond_2
    iget-object v0, p1, Lf62/jc;->B:Lg04/f;

    invoke-virtual {v0}, Lg04/f;->C9()Lp83/j;

    move-result-object v0

    if-eqz v0, :cond_3

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_5

    :cond_3
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_4
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_5

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lf88/kw;

    instance-of v1, v0, Lf88/kt;

    if-eqz v1, :cond_4

    check-cast v0, Lf88/kt;

    iget-object v0, v0, Lf88/kt;->KB:Lf88/m0;

    instance-of v0, v0, Lf88/lt;

    if-eqz v0, :cond_4

    invoke-static {v4}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->BH(Lf88/kx;)Lf88/kx;

    move-result-object v0

    invoke-virtual {p1, v0}, Lf62/jc;->G9(Lf88/kx;)V

    :cond_5
    return-void

    :cond_6
    :goto_0
    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Lf62/jc;->G9(Lf88/kx;)V

    return-void
.end method

.method public static final DG(Lf62/jc;)Z
    .locals 3

    iget-object p0, p0, Lf62/jc;->B:Lg04/f;

    invoke-virtual {p0}, Lg04/f;->BC()Lp83/l;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v2

    check-cast v2, Ljava/lang/Iterable;

    instance-of v0, v2, Ljava/util/Collection;

    if-eqz v0, :cond_0

    move-object v0, v2

    check-cast v0, Ljava/util/Collection;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_2

    :cond_0
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lf88/tp;

    invoke-virtual {v0}, Lf88/tp;->F()Lf88/k7;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lf88/k7;->B40()Z

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_1

    return v1

    :cond_2
    const/4 v0, 0x0

    return v0
.end method

.method public static final DH(Lc61/kw;)Ljava/util/Set;
    .locals 3

    iget-object v2, p0, Lc61/kw;->KN:Ljava/lang/String;

    if-eqz v2, :cond_0

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v0

    if-gtz v0, :cond_1

    :cond_0
    const/4 v2, 0x0

    :cond_1
    iget-object v0, p0, Lc61/kw;->KP:Ljava/lang/String;

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v1

    if-gtz v1, :cond_3

    :cond_2
    const/4 v0, 0x0

    :cond_3
    filled-new-array {v2, v0}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lp52/bs;->BD([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v0

    return-object v0
.end method

.method public static final DJ(Lf62/dm;Lf62/jc;Ljava/util/Map$Entry;Ljava/util/Set;)Z
    .locals 6

    invoke-interface {p2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lf88/tp;

    check-cast p3, Ljava/lang/Iterable;

    instance-of v4, p3, Ljava/util/Collection;

    if-eqz v4, :cond_0

    move-object v0, p3

    check-cast v0, Ljava/util/Collection;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_2

    :cond_0
    invoke-interface {p3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_1
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-interface {p2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lk32/d5;

    iget-object v0, v0, Lk32/d5;->B:Ljava/lang/String;

    invoke-static {v3, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_8

    iget-object v0, v2, Lf88/tp;->C:Ljava/lang/String;

    invoke-static {v3, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_8

    invoke-virtual {v2}, Lf88/tp;->C()Ljava/lang/String;

    move-result-object v0

    invoke-static {v3, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    goto :goto_1

    :cond_2
    invoke-static {p0, p1, v2}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->CW(Lf62/dm;Lf62/jc;Lf88/tp;)Z

    move-result v0

    if-nez v0, :cond_9

    if-eqz v4, :cond_3

    move-object v0, p3

    check-cast v0, Ljava/util/Collection;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_9

    :cond_3
    invoke-interface {p3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_4
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_9

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-static {p0, v2}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->BS(Lf62/dm;Lf88/tp;)Ljava/util/LinkedHashSet;

    move-result-object v1

    invoke-interface {v1, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-interface {p2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lk32/d5;

    iget-object v0, v0, Lk32/d5;->B:Ljava/lang/String;

    invoke-static {p1, v0, v2}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->CQ(Lf62/jc;Ljava/lang/String;Lf88/tp;)Ljava/util/LinkedHashSet;

    move-result-object p1

    new-instance p0, Ljava/util/HashSet;

    invoke-direct {p0}, Ljava/util/HashSet;-><init>()V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_5

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lk32/d5;

    iget-object v0, v0, Lk32/d5;->B:Ljava/lang/String;

    invoke-virtual {p0, v0}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_5
    if-eqz v4, :cond_6

    move-object v0, p3

    check-cast v0, Ljava/util/Collection;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_8

    :cond_6
    invoke-interface {p3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_7
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_8

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-virtual {p0, v0}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_7

    goto :goto_2

    :cond_8
    :goto_1
    const/4 v0, 0x1

    return v0

    :cond_9
    :goto_2
    const/4 v0, 0x0

    return v0
.end method

.method public static final DK(Lf62/dm;Lf62/jc;Lf88/kt;)Z
    .locals 5

    iget-object v0, p1, Lf62/jc;->B:Lg04/f;

    invoke-virtual {v0}, Lg04/f;->BC()Lp83/l;

    move-result-object v0

    iget-object v1, p2, Lf88/kt;->CG:Lf88/k3;

    iget-object v1, v1, Lf88/k3;->B:Ljava/lang/String;

    invoke-static {v0, v1}, Ld98/fq;->H(Lp83/l;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lf88/tp;

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Lf88/tp;->J()Z

    move-result v0

    if-nez v0, :cond_2

    iget-object p2, p2, Lf88/kt;->CK:Ljava/lang/Long;

    if-eqz p2, :cond_2

    iget-object v0, p0, Lf62/dm;->L2:Ld87/b4;

    invoke-virtual {p2}, Ljava/lang/Number;->longValue()J

    move-result-wide v1

    invoke-virtual {v0, v1, v2}, Ld87/b4;->Q(J)Ld87/t;

    move-result-object v3

    if-eqz v3, :cond_2

    invoke-virtual {v3}, Ld87/t;->B1()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-virtual {v3}, Ld87/t;->Z()Z

    move-result v0

    if-nez v0, :cond_2

    invoke-virtual {v3}, Ld87/t;->H()Ld87/r;

    move-result-object v0

    if-nez v0, :cond_2

    invoke-virtual {v3}, Ld87/t;->W()J

    move-result-wide v0

    invoke-static {p0, p1, v0, v1}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->DC(Lf62/dm;Lf62/jc;J)Z

    move-result p1

    if-nez p1, :cond_2

    iget-object v4, p0, Lf62/dm;->MF:Lf62/cl;

    if-eqz v4, :cond_1

    invoke-virtual {v4}, Lf62/cl;->B39()J

    move-result-wide v0

    invoke-virtual {v3}, Ld87/t;->W()J

    move-result-wide v2

    cmp-long v0, v0, v2

    if-eqz v0, :cond_0

    const/4 v4, 0x0

    :cond_0
    if-eqz v4, :cond_1

    invoke-virtual {v4}, Lf62/cl;->B38()Z

    move-result v0

    xor-int/lit8 v0, v0, 0x1

    return v0

    :cond_1
    const/4 v0, 0x1

    return v0

    :cond_2
    const/4 v0, 0x0

    return v0
.end method

.method public static final DL(Lf62/dm;Lf62/jc;J)Ljava/lang/IllegalStateException;
    .locals 4

    iget-object p1, p1, Lf62/jc;->B:Lg04/f;

    invoke-virtual {p1}, Lg04/f;->C9()Lp83/j;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_1

    :cond_0
    const/4 v3, 0x0

    goto :goto_0

    :cond_1
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lf88/kw;

    instance-of v0, v3, Lf88/kt;

    if-eqz v0, :cond_2

    check-cast v3, Lf88/kt;

    iget-object v0, v3, Lf88/kt;->KB:Lf88/m0;

    invoke-interface {v0}, Lf88/m0;->isOpen()Z

    move-result v1

    if-eqz v1, :cond_2

    sget-object v1, Lf88/lw;->CH:Lf88/lw;

    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, v3, Lf88/kt;->CK:Ljava/lang/Long;

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    cmp-long v0, v0, p2

    const/4 v3, 0x1

    if-lez v0, :cond_2

    :goto_0
    iget-object v0, p0, Lf62/dm;->L2:Ld87/b4;

    invoke-virtual {v0, p2, p3}, Ld87/b4;->Q(J)Ld87/t;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Ld87/t;->H()Ld87/r;

    move-result-object v1

    :cond_3
    const/4 v2, 0x1

    if-nez v1, :cond_4

    iget-object p0, p0, Lf62/dm;->MD:Ljava/util/HashSet;

    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-virtual {p0, v0}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4

    const/4 v2, 0x0

    :cond_4
    if-eqz v3, :cond_5

    if-nez v2, :cond_5

    new-instance v0, Lcom/anthropic/claude/conversation/bardhub/SendGivenUpWithoutSignIn;

    const-string v1, "before the user\'s Stop, with messages queued behind it"

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Lcom/anthropic/claude/conversation/bardhub/SendGivenUpWithoutSignIn;-><init>(Ljava/lang/String;Z)V

    return-object v0

    :cond_5
    new-instance v0, Lcom/anthropic/claude/conversation/bardhub/sends/SendWithdrawnByStop;

    invoke-direct {v0}, Lcom/anthropic/claude/conversation/bardhub/sends/SendWithdrawnByStop;-><init>()V

    return-object v0
.end method

.method public static final DM(Lf62/dm;Lf62/jc;Lf88/kt;)Lf88/kv;
    .locals 4

    iget-object p1, p1, Lf62/jc;->B:Lg04/f;

    invoke-virtual {p1}, Lg04/f;->C9()Lp83/j;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Lp52/b;

    invoke-virtual {v1}, Lp52/b;->B()I

    move-result v1

    invoke-interface {v0, v1}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    move-result-object p1

    :cond_0
    invoke-interface {p1}, Ljava/util/ListIterator;->hasPrevious()Z

    move-result v0

    const/4 v2, 0x0

    if-eqz v0, :cond_1

    invoke-interface {p1}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    move-result-object v2

    move-object v0, v2

    check-cast v0, Lf88/kw;

    instance-of v1, v0, Lf88/kv;

    if-eqz v1, :cond_0

    check-cast v0, Lf88/kv;

    iget-boolean v0, v0, Lf88/kv;->J:Z

    if-eqz v0, :cond_0

    :cond_1
    instance-of v0, v2, Lf88/kv;

    nop

    if-eqz v0, :cond_2

    check-cast v2, Lf88/kv;

    goto :goto_0

    :cond_2
    const/4 v2, 0x0

    :goto_0
    if-eqz v2, :cond_7

    iget-object v0, v2, Lf88/kv;->B:Ljava/lang/String;

    iget-object p2, p2, Lf88/kt;->CG:Lf88/k3;

    iget-object v1, p2, Lf88/k3;->B:Ljava/lang/String;

    const/4 v3, 0x0

    if-eqz v0, :cond_3

    invoke-virtual {v0, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v3

    :cond_3
    iget-object v0, v2, Lf88/kv;->G:Ljava/lang/Long;

    if-eqz v0, :cond_5

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    iget-object p0, p0, Lf62/dm;->L2:Ld87/b4;

    invoke-virtual {p0, v0, v1}, Ld87/b4;->Q(J)Ld87/t;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_4

    invoke-virtual {v0}, Ld87/t;->H()Ld87/r;

    move-result-object v1

    :cond_4
    const/4 v0, 0x1

    if-eqz v1, :cond_6

    :cond_5
    const/4 v0, 0x0

    :cond_6
    if-eqz v3, :cond_7

    if-eqz v0, :cond_7

    return-object v2

    :cond_7
    const/4 v0, 0x0

    return-object v0
.end method

.method public static final DN(Lg04/bf;)V
    .locals 5

    invoke-virtual {p0}, Lg04/bf;->B()V

    iget-object v2, p0, Lg04/bf;->C:Lf60/db;

    check-cast v2, Lf62/jc;

    invoke-virtual {p0}, Lg04/bf;->B()V

    iget-object p0, p0, Lg04/bf;->F:Lg04/b3;

    iget-wide v3, p0, Lg04/b3;->B:J

    iget-object v0, v2, Lf62/jc;->B:Lg04/f;

    invoke-virtual {v0}, Lg04/f;->DW()Lf88/kt;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    iget-object v0, v0, Lf88/kt;->CG:Lf88/k3;

    iget-object v1, v0, Lf88/k3;->B:Ljava/lang/String;

    :cond_0
    sget-object v0, Lf88/lp;->CH:Lf88/lp;

    invoke-static {v2, v0, v3, v4, v1}, Lg04/b8;->D(Lg04/h;Lf88/lq;JLjava/lang/String;)V

    return-void
.end method

.method public static final DP(Lf62/jc;J)Z
    .locals 5

    iget-object v0, p0, Lf62/jc;->B:Lg04/f;

    invoke-virtual {v0}, Lg04/f;->C9()Lp83/j;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Lp52/b;

    invoke-virtual {v1}, Lp52/b;->B()I

    move-result v1

    invoke-interface {v0, v1}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    move-result-object v4

    :cond_0
    invoke-interface {v4}, Ljava/util/ListIterator;->hasPrevious()Z

    move-result v0

    const/4 v3, 0x0

    if-eqz v0, :cond_1

    invoke-interface {v4}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    move-result-object v3

    move-object v0, v3

    check-cast v0, Lf88/kw;

    instance-of v1, v0, Lf88/kv;

    if-eqz v1, :cond_0

    check-cast v0, Lf88/kv;

    iget-object v0, v0, Lf88/kv;->G:Ljava/lang/Long;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    cmp-long v0, v0, p1

    if-nez v0, :cond_0

    :cond_1
    check-cast v3, Lf88/kv;

    if-eqz v3, :cond_3

    iget-object v0, v3, Lf88/kv;->M:Lf88/vx;

    sget-object v1, Lf88/kq;->CH:Lf88/kq;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    const/4 v2, 0x1

    if-nez v0, :cond_4

    iget-object v3, v3, Lf88/kv;->B:Ljava/lang/String;

    if-eqz v3, :cond_3

    iget-object p0, p0, Lf62/jc;->B:Lg04/f;

    invoke-virtual {p0}, Lg04/f;->C1()Lf88/dx;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    iget-object v0, v0, Lf88/dx;->B:Lp83/l;

    if-eqz v0, :cond_2

    invoke-static {v0, v3}, Ld98/fq;->H(Lp83/l;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lf88/k3;

    :cond_2
    if-eqz v1, :cond_3

    invoke-virtual {v1}, Lf88/k3;->C()Ljava/lang/String;

    move-result-object v0

    const-string v1, "user_canceled"

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eq v0, v2, :cond_4

    :cond_3
    const/4 v0, 0x0

    return v0

    :cond_4
    return v2
.end method

.method public static final DQ(Lc61/ch6;)Ld87/s;
    .locals 3

    iget-object v2, p0, Lc61/ch6;->KG:Lc61/dc8;

    iget-object v0, p0, Lc61/ch6;->CL:Lc61/d46;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lc61/d46;->R()Lc61/bw8;

    move-result-object v0

    sget-object v1, Lc61/bw8;->CK:Lc61/bw8;

    if-ne v0, v1, :cond_0

    sget-object v0, Ld87/s;->CL:Ld87/s;

    return-object v0

    :cond_0
    sget-object v0, Ld87/s;->CK:Ld87/s;

    return-object v0

    :cond_1
    iget-object v0, p0, Lc61/ch6;->CM:Lc61/ds2;

    if-eqz v0, :cond_2

    sget-object v0, Ld87/s;->CM:Ld87/s;

    return-object v0

    :cond_2
    iget-object v0, p0, Lc61/ch6;->CN:Lc61/d08;

    if-eqz v0, :cond_3

    sget-object v0, Ld87/s;->K0:Ld87/s;

    return-object v0

    :cond_3
    iget-object v0, p0, Lc61/ch6;->JZ:Lc61/f30;

    if-eqz v0, :cond_4

    sget-object v0, Ld87/s;->CN:Ld87/s;

    return-object v0

    :cond_4
    iget-object v0, p0, Lc61/ch6;->JX:Lc61/cw6;

    if-eqz v0, :cond_5

    sget-object v0, Ld87/s;->CP:Ld87/s;

    return-object v0

    :cond_5
    iget-object v0, p0, Lc61/ch6;->K4:Lc61/dg0;

    if-eqz v0, :cond_6

    sget-object v0, Ld87/s;->JX:Ld87/s;

    return-object v0

    :cond_6
    iget-object v0, p0, Lc61/ch6;->CP:Lc61/c78;

    if-eqz v0, :cond_7

    sget-object v0, Ld87/s;->JZ:Ld87/s;

    return-object v0

    :cond_7
    iget-object v0, p0, Lc61/ch6;->K0:Lc61/dw6;

    if-eqz v0, :cond_8

    sget-object v0, Ld87/s;->K1:Ld87/s;

    return-object v0

    :cond_8
    iget-object v0, p0, Lc61/ch6;->K1:Lc61/dt0;

    if-eqz v0, :cond_9

    sget-object v0, Ld87/s;->K2:Ld87/s;

    return-object v0

    :cond_9
    iget-object v0, p0, Lc61/ch6;->K5:Lc61/bx6;

    if-eqz v0, :cond_a

    sget-object v0, Ld87/s;->K3:Ld87/s;

    return-object v0

    :cond_a
    iget-object v0, p0, Lc61/ch6;->K9:Lc61/bc_;

    if-eqz v0, :cond_b

    sget-object v0, Ld87/s;->K4:Ld87/s;

    return-object v0

    :cond_b
    iget-object v0, p0, Lc61/ch6;->KB:Lc61/bt;

    if-nez v0, :cond_15

    iget-object v0, p0, Lc61/ch6;->KH:Lc61/dh;

    if-nez v0, :cond_15

    iget-object v0, p0, Lc61/ch6;->KF:Lc61/dr8;

    if-eqz v0, :cond_c

    sget-object v0, Ld87/s;->K5:Ld87/s;

    return-object v0

    :cond_c
    iget-object v0, p0, Lc61/ch6;->KJ:Lc61/c70;

    if-eqz v0, :cond_d

    sget-object v0, Ld87/s;->K6:Ld87/s;

    return-object v0

    :cond_d
    iget-object v0, p0, Lc61/ch6;->KC:Lc61/br;

    if-eqz v0, :cond_e

    sget-object v0, Ld87/s;->KC:Ld87/s;

    return-object v0

    :cond_e
    iget-object v0, p0, Lc61/ch6;->KD:Lc61/c54;

    if-eqz v0, :cond_f

    sget-object v0, Ld87/s;->K7:Ld87/s;

    return-object v0

    :cond_f
    iget-object v0, p0, Lc61/ch6;->K6:Lc61/b20;

    if-eqz v0, :cond_10

    sget-object v0, Ld87/s;->K8:Ld87/s;

    return-object v0

    :cond_10
    iget-object p0, p0, Lc61/ch6;->K7:Lc61/t8;

    if-eqz p0, :cond_11

    sget-object v0, Ld87/s;->K9:Ld87/s;

    return-object v0

    :cond_11
    const/4 v0, 0x0

    if-eqz v2, :cond_12

    invoke-virtual {v2}, Lc61/dc8;->M()Lc61/dc3;

    move-result-object v0

    :cond_12
    if-eqz v0, :cond_13

    sget-object v0, Ld87/s;->KF:Ld87/s;

    return-object v0

    :cond_13
    const/4 v0, 0x0

    if-eqz v2, :cond_14

    sget-object v0, Ld87/s;->KD:Ld87/s;

    :cond_14
    return-object v0

    :cond_15
    sget-object v0, Ld87/s;->KB:Ld87/s;

    return-object v0
.end method

.method public static final DR(Ld87/b4;Lc61/ch6;)Ld87/t;
    .locals 3

    iget-object p1, p1, Lc61/ch6;->CK:Lc61/h;

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Lc61/h;->N()Lc61/cc0;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lc61/cc0;->F()J

    move-result-wide v0

    invoke-virtual {p0, v0, v1}, Ld87/b4;->Q(J)Ld87/t;

    move-result-object v2

    if-eqz v2, :cond_1

    invoke-virtual {v2}, Ld87/t;->R()Ljava/lang/Long;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    invoke-virtual {p0, v0, v1}, Ld87/b4;->Q(J)Ld87/t;

    move-result-object v0

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    return-object v2

    :cond_1
    const/4 v0, 0x0

    return-object v0
.end method

.method public static final DS(Lcom/anthropic/claude/api/errors/b;Ljava/lang/String;Lc61/bn0;Lcom/anthropic/claude/bardhub/BardError$Terminal;)Lf60/d6;
    .locals 7

    if-nez p0, :cond_2

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    if-gtz v0, :cond_0

    const/4 p1, 0x0

    :cond_0
    const/4 p0, 0x0

    if-eqz p1, :cond_1

    sget-object v0, Lf70/v;->B:Lq14/w;

    invoke-static {p1, p2}, Lf70/v;->L(Ljava/lang/String;Lc61/bn0;)Lcom/anthropic/claude/api/errors/ClaudeApiError$OtherApiError;

    move-result-object p0

    :cond_1
    if-nez p0, :cond_2

    const/4 p0, 0x0

    if-eqz p3, :cond_2

    sget-object v0, Lf70/v;->B:Lq14/w;

    invoke-static {p3}, Lf70/v;->B(Ljava/lang/Throwable;)Lcom/anthropic/claude/api/errors/b;

    move-result-object p0

    :cond_2
    if-eqz p0, :cond_3

    new-instance v6, Lf88/ct;

    const/4 v0, 0x0

    const/16 v1, 0xe

    invoke-direct {v6, p0, v0, v1}, Lf88/ct;-><init>(Lcom/anthropic/claude/api/errors/b;ZI)V

    goto :goto_0

    :cond_3
    if-eqz p3, :cond_4

    sget-object v0, Lf70/v;->B:Lq14/w;

    invoke-static {p3}, Lf70/v;->BL(Ljava/lang/Throwable;)Lf88/cw;

    move-result-object v6

    goto :goto_0

    :cond_4
    new-instance v6, Lf88/cq;

    new-instance v0, Lcom/anthropic/claude/conversation/bardhub/HubConversationStatusException;

    const-string v3, "conversation entered error state"

    const/16 v1, 0x1e

    const/4 v2, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    invoke-direct/range {v0 .. v5}, Lcom/anthropic/claude/conversation/bardhub/HubConversationStatusException;-><init>(ILjava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Z)V

    move-object v1, v0

    move-object v0, v6

    const/4 v3, 0x0

    const/16 v5, 0xe

    invoke-direct/range {v0 .. v5}, Lf88/cq;-><init>(Ljava/lang/Throwable;Ljava/lang/Boolean;Lf88/cp;Lf88/ct;I)V

    :goto_0
    new-instance v0, Lf60/d6;

    sget-object v1, Lc61/bn0;->K9:Lc61/bn0;

    const/4 v2, 0x1

    if-eq p2, v1, :cond_5

    const/4 v2, 0x0

    :cond_5
    invoke-direct {v0, v6, v2}, Lf60/d6;-><init>(Lf88/cw;Z)V

    return-object v0
.end method

.method public static final DT(Lf62/jc;Lf88/tp;)Lf88/kt;
    .locals 4

    iget-object p0, p0, Lf62/jc;->B:Lg04/f;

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

    const/4 v2, 0x0

    if-eqz v0, :cond_1

    invoke-interface {p0}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, Lf88/kw;

    instance-of v0, v3, Lf88/kt;

    if-eqz v0, :cond_0

    check-cast v3, Lf88/kt;

    iget-object v0, v3, Lf88/kt;->KB:Lf88/m0;

    invoke-interface {v0}, Lf88/m0;->isOpen()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, v3, Lf88/kt;->CG:Lf88/k3;

    iget-object v0, v0, Lf88/k3;->B:Ljava/lang/String;

    iget-object v1, p1, Lf88/tp;->C:Ljava/lang/String;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    :cond_1
    instance-of v0, v2, Lf88/kt;

    nop

    if-eqz v0, :cond_2

    check-cast v2, Lf88/kt;

    return-object v2

    :cond_2
    const/4 v0, 0x0

    return-object v0
.end method

.method public static final DV(Lf62/dm;Lf62/jc;Lf88/tp;)Z
    .locals 3

    invoke-static {p1, p2}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->DT(Lf62/jc;Lf88/tp;)Lf88/kt;

    move-result-object p1

    if-eqz p1, :cond_1

    iget-object v0, p1, Lf88/kt;->KB:Lf88/m0;

    invoke-interface {v0}, Lf88/m0;->XT()Z

    move-result v0

    const/4 v2, 0x1

    if-nez v0, :cond_0

    invoke-virtual {p1}, Lf88/kt;->F()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_1

    new-instance v1, Lk32/d5;

    invoke-direct {v1, v0}, Lk32/d5;-><init>(Ljava/lang/String;)V

    iget-object v0, v1, Lk32/d5;->B:Ljava/lang/String;

    invoke-static {p0, v0}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->C6(Lf62/dm;Ljava/lang/String;)Z

    move-result v0

    if-ne v0, v2, :cond_1

    :cond_0
    return v2

    :cond_1
    const/4 v0, 0x0

    return v0
.end method

.method public static final DW(Lf62/dm;Lf62/jc;)Z
    .locals 5

    iget-object v0, p1, Lf62/jc;->B:Lg04/f;

    invoke-virtual {v0}, Lg04/f;->DW()Lf88/kt;

    move-result-object v0

    if-eqz v0, :cond_5

    iget-object v0, v0, Lf88/kt;->CK:Ljava/lang/Long;

    if-eqz v0, :cond_5

    iget-object v1, p0, Lf62/dm;->L2:Ld87/b4;

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v2

    invoke-virtual {v1, v2, v3}, Ld87/b4;->Q(J)Ld87/t;

    move-result-object v3

    if-eqz v3, :cond_5

    invoke-virtual {v3}, Ld87/t;->H()Ld87/r;

    move-result-object v0

    if-nez v0, :cond_0

    invoke-virtual {v3}, Ld87/t;->Z()Z

    move-result v0

    if-eqz v0, :cond_1

    :cond_0
    const/4 v3, 0x0

    :cond_1
    if-eqz v3, :cond_5

    invoke-virtual {p1}, Lf62/jc;->FL()Lf62/k0;

    move-result-object v0

    iget-object v4, v0, Lf62/k0;->J:Ljava/lang/String;

    if-eqz v4, :cond_5

    invoke-virtual {v3}, Ld87/t;->W()J

    move-result-wide v0

    invoke-static {p0, p1, v0, v1}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->DC(Lf62/dm;Lf62/jc;J)Z

    move-result p0

    if-nez p0, :cond_5

    invoke-virtual {p1}, Lf62/jc;->BL()Lf88/dx;

    move-result-object p1

    invoke-virtual {p1}, Lf88/dx;->C()Ljava/util/List;

    move-result-object v0

    if-eqz v0, :cond_2

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_4

    :cond_2
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_3
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lf88/k3;

    iget-object v0, v0, Lf88/k3;->B:Ljava/lang/String;

    invoke-static {v0, v4}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    goto :goto_0

    :cond_4
    const/4 v0, 0x1

    return v0

    :cond_5
    :goto_0
    const/4 v0, 0x0

    return v0
.end method

.method public static final DX(Lf62/jc;Ljava/lang/String;Lp69/g;)V
    .locals 6

    iget-object v4, p0, Lf62/jc;->B:Lg04/f;

    invoke-virtual {v4}, Lg04/f;->BC()Lp83/l;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_0
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    const/4 v3, 0x0

    if-eqz v0, :cond_1

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v0, v3

    check-cast v0, Ljava/util/Map$Entry;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lf88/tp;

    invoke-virtual {v1}, Lf88/tp;->J()Z

    move-result v1

    if-nez v1, :cond_0

    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lf88/tp;

    iget-object v0, v0, Lf88/tp;->C:Ljava/lang/String;

    invoke-static {v0, p1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    :cond_1
    check-cast v3, Ljava/util/Map$Entry;

    if-nez v3, :cond_2

    return-void

    :cond_2
    invoke-virtual {v4}, Lg04/f;->BC()Lp83/l;

    move-result-object v0

    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v1

    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v2

    invoke-interface {p2, v2}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    invoke-interface {v0, v1, p2}, Lp83/l;->BB(Ljava/lang/Object;Ljava/lang/Object;)Lp83/l;

    move-result-object v0

    invoke-virtual {p0, v0}, Lf62/jc;->B3(Lp83/l;)V

    return-void
.end method

.method public static final DZ(Lcom/anthropic/claude/conversation/bardhub/HubMutationRejectedException;)Ld27/b;
    .locals 4

    sget-object v0, Lf70/v;->B:Lq14/w;

    invoke-virtual {p0}, Lcom/anthropic/claude/conversation/bardhub/HubMutationRejectedException;->B()Lc61/cb8;

    move-result-object p0

    invoke-static {p0}, Lf70/v;->B7(Lc61/cb8;)Lcom/anthropic/claude/api/errors/b;

    move-result-object v0

    invoke-static {v0}, Lc98/n;->C(Lcom/anthropic/claude/api/errors/b;)Z

    move-result v1

    if-nez v1, :cond_0

    const/4 v0, 0x0

    :cond_0
    const/4 v2, 0x0

    if-eqz v0, :cond_1

    new-instance v1, Ld27/b;

    const/16 v3, 0xc

    invoke-direct {v1, v2, v0, v2, v3}, Ld27/b;-><init>(ILcom/anthropic/claude/api/errors/b;Lp80/j;I)V

    return-object v1

    :cond_1
    return-object v2
.end method

.method public static synthetic F(Ljava/lang/Throwable;Ljava/lang/String;ZZI)Lf60/d4;
    .locals 1

    and-int/lit8 v0, p4, 0x4

    if-eqz v0, :cond_0

    const/4 p2, 0x0

    :cond_0
    and-int/lit8 v0, p4, 0x8

    if-eqz v0, :cond_1

    const/4 p3, 0x0

    :cond_1
    invoke-static {p0, p1, p2, p3}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->D(Ljava/lang/Throwable;Ljava/lang/String;ZZ)Lf60/d4;

    move-result-object v0

    return-object v0
.end method

.method public static final F0(Ld87/b4;Ld87/t;Lf88/kt;)Z
    .locals 5

    iget-object v2, p2, Lf88/kt;->CK:Ljava/lang/Long;

    if-eqz v2, :cond_3

    invoke-virtual {v2}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    invoke-virtual {p1}, Ld87/t;->W()J

    move-result-wide v3

    cmp-long v0, v0, v3

    if-gtz v0, :cond_0

    const/4 v2, 0x0

    :cond_0
    if-eqz v2, :cond_3

    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    invoke-virtual {p1}, Ld87/t;->W()J

    move-result-wide p1

    invoke-virtual {p0, p1, p2, v0, v1}, Ld87/b4;->B3(JJ)Ljava/util/ArrayList;

    move-result-object p0

    invoke-virtual {p0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_2

    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    move-result p1

    const/4 v2, 0x0

    :cond_1
    if-ge v2, p1, :cond_2

    invoke-virtual {p0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    add-int/lit8 v2, v2, 0x1

    check-cast v0, Lc61/ln;

    iget-object v0, v0, Lc61/ln;->JX:Ljava/lang/Integer;

    if-eqz v0, :cond_1

    goto :goto_0

    :cond_2
    const/4 v0, 0x1

    return v0

    :cond_3
    :goto_0
    const/4 v0, 0x0

    return v0
.end method

.method public static final F1(Lf62/dm;Lg04/bf;J)V
    .locals 6

    iget-object v0, p0, Lf62/dm;->L2:Ld87/b4;

    invoke-virtual {v0, p2, p3}, Ld87/b4;->Q(J)Ld87/t;

    move-result-object v0

    iget-object v1, p0, Lf62/dm;->L2:Ld87/b4;

    invoke-virtual {v1, p2, p3}, Ld87/b4;->Z(J)Ld87/t;

    move-result-object v1

    filled-new-array {v0, v1}, [Ld87/t;

    move-result-object v0

    invoke-static {v0}, Lp52/t;->C0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v4

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    check-cast v4, Ljava/util/ArrayList;

    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v5

    const/4 v3, 0x0

    :cond_0
    :goto_0
    if-ge v3, v5, :cond_1

    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    add-int/lit8 v3, v3, 0x1

    move-object v1, v0

    check-cast v1, Ld87/t;

    invoke-virtual {v1}, Ld87/t;->H()Ld87/r;

    move-result-object v1

    if-nez v1, :cond_0

    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    new-instance v3, Ljava/util/ArrayList;

    const/16 v0, 0xa

    invoke-static {v2, v0}, Lp52/b3;->B5(Ljava/lang/Iterable;I)I

    move-result v0

    invoke-direct {v3, v0}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v5

    const/4 v4, 0x0

    :goto_1
    if-ge v4, v5, :cond_2

    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    add-int/lit8 v4, v4, 0x1

    check-cast v0, Ld87/t;

    invoke-virtual {v0}, Ld87/t;->W()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_2
    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_3

    new-instance v0, Lf62/gv;

    invoke-direct {v0, v3}, Lf62/gv;-><init>(Ljava/util/List;)V

    invoke-virtual {p1, v0}, Lg04/bf;->D(Lg04/b6;)V

    :cond_3
    invoke-virtual {p1}, Lg04/bf;->B()V

    iget-object v2, p1, Lg04/bf;->C:Lf60/db;

    check-cast v2, Lf62/jc;

    invoke-virtual {v2}, Lf62/jc;->FJ()Lf78/bj;

    move-result-object v0

    if-eqz v0, :cond_4

    iget-wide v0, v0, Lf78/bj;->B:J

    cmp-long v0, v0, p2

    if-nez v0, :cond_4

    invoke-virtual {p1}, Lg04/bf;->B()V

    iget-object v0, v2, Lf62/jc;->F5:Lh9/cj;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    iget-object p0, p0, Lf62/dm;->MG:Lp90/b0;

    if-eqz p0, :cond_4

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {p0, v0}, Lp90/cm;->C5(Ljava/lang/Object;)Z

    :cond_4
    return-void
.end method

.method public static final F2(Lf62/dm;Lg04/bf;Lf88/kv;)V
    .locals 5

    iget-object v0, p2, Lf88/kv;->G:Ljava/lang/Long;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v3

    invoke-static {p0, p1, v3, v4}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->F1(Lf62/dm;Lg04/bf;J)V

    iget-object v0, p0, Lf62/dm;->M2:Ljava/util/HashSet;

    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lf62/dm;->L2:Ld87/b4;

    new-instance v1, Lcom/anthropic/claude/conversation/bardhub/sends/SendWithdrawnByStop;

    invoke-direct {v1}, Lcom/anthropic/claude/conversation/bardhub/sends/SendWithdrawnByStop;-><init>()V

    invoke-virtual {v0, v3, v4, v1}, Ld87/b4;->B(JLjava/lang/Throwable;)Ljava/util/List;

    move-result-object v0

    invoke-static {p0, p1, v0}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->CM(Lf62/dm;Lg04/bf;Ljava/util/List;)V

    :cond_0
    invoke-virtual {p1}, Lg04/bf;->B()V

    iget-object v3, p1, Lg04/bf;->C:Lf60/db;

    check-cast v3, Lg04/h;

    sget-object v0, Lf88/kp;->CH:Lf88/kp;

    iget-wide v1, p2, Lf88/kv;->D:J

    invoke-static {v3, v0, v1, v2}, Lg04/b8;->BH(Lg04/h;Lf88/ks;J)V

    invoke-virtual {p1}, Lg04/bf;->B()V

    iget-wide v0, p2, Lf88/kv;->D:J

    invoke-static {v3, v0, v1}, Lg04/b8;->BQ(Lg04/h;J)V

    iget-wide v0, p2, Lf88/kv;->D:J

    invoke-virtual {p0, v0, v1}, Lf62/dm;->D8(J)V

    return-void
.end method

.method public static F3(Lf62/dm;Lg04/bf;JLjava/lang/Throwable;I)Z
    .locals 6

    and-int/lit8 v0, p5, 0x4

    const/4 v4, 0x1

    if-eqz v0, :cond_0

    const/4 v4, 0x0

    :cond_0
    and-int/lit8 v0, p5, 0x8

    if-eqz v0, :cond_1

    const/4 p4, 0x0

    :cond_1
    invoke-virtual {p1}, Lg04/bf;->B()V

    iget-object v5, p1, Lg04/bf;->C:Lf60/db;

    check-cast v5, Lf62/jc;

    iget-object v0, v5, Lf62/jc;->B:Lg04/f;

    invoke-virtual {v0}, Lg04/f;->DW()Lf88/kt;

    move-result-object v2

    if-eqz v2, :cond_4

    iget-object v0, v2, Lf88/kt;->CK:Ljava/lang/Long;

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    cmp-long v0, v0, p2

    if-eqz v0, :cond_3

    :cond_2
    const/4 v2, 0x0

    :cond_3
    if-eqz v2, :cond_4

    invoke-static {p0, v5, v2}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->DM(Lf62/dm;Lf62/jc;Lf88/kt;)Lf88/kv;

    move-result-object v3

    if-eqz v3, :cond_4

    invoke-static {p0, v5, v2}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->DK(Lf62/dm;Lf62/jc;Lf88/kt;)Z

    move-result v0

    if-eqz v0, :cond_4

    move-object v0, p0

    move-object v1, p1

    move-object v5, p4

    invoke-static/range {v0 .. v5}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->F4(Lf62/dm;Lg04/bf;Lf88/kt;Lf88/kv;ZLjava/lang/Throwable;)V

    const/4 v0, 0x1

    return v0

    :cond_4
    const/4 v0, 0x0

    return v0
.end method

.method public static final F4(Lf62/dm;Lg04/bf;Lf88/kt;Lf88/kv;ZLjava/lang/Throwable;)V
    .locals 10

    .line 1
    invoke-virtual {p1}, Lg04/bf;->B()V

    .line 2
    .line 3
    .line 4
    iget-object v8, p1, Lg04/bf;->C:Lf60/db;

    .line 5
    .line 6
    check-cast v8, Lf62/jc;

    .line 7
    .line 8
    iget-object v0, p2, Lf88/kt;->CK:Ljava/lang/Long;

    .line 9
    .line 10
    if-eqz v0, :cond_a

    .line 11
    .line 12
    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    .line 13
    .line 14
    .line 15
    move-result-wide v2

    .line 16
    if-eqz p3, :cond_0

    .line 17
    .line 18
    iget-wide v0, p3, Lf88/kv;->D:J

    .line 19
    .line 20
    invoke-virtual {p0, p1, v0, v1}, Lf62/dm;->FZ(Lg04/bf;J)V

    .line 21
    .line 22
    .line 23
    iget-wide v0, p3, Lf88/kv;->F:J

    .line 24
    .line 25
    invoke-static {p0, v8, p2, v0, v1}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->BX(Lf62/dm;Lf62/jc;Lf88/kt;J)V

    .line 26
    .line 27
    .line 28
    :cond_0
    if-eqz p4, :cond_3

    .line 29
    .line 30
    if-eqz p3, :cond_1

    .line 31
    .line 32
    invoke-static {p0, p1, p3}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->F2(Lf62/dm;Lg04/bf;Lf88/kv;)V

    .line 33
    .line 34
    .line 35
    :cond_1
    invoke-static {p0, v8, v2, v3}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->DL(Lf62/dm;Lf62/jc;J)Ljava/lang/IllegalStateException;

    .line 36
    .line 37
    .line 38
    move-result-object p4

    .line 39
    const/4 p5, 0x0

    .line 40
    if-eqz p3, :cond_2

    .line 41
    .line 42
    const/4 p5, 0x1

    .line 43
    :cond_2
    move-wide p2, v2

    .line 44
    invoke-static/range {p0 .. p5}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->BM(Lf62/dm;Lg04/bf;JLjava/lang/IllegalStateException;Z)V

    .line 45
    .line 46
    .line 47
    return-void

    .line 48
    :cond_3
    invoke-static {p0, p1, v2, v3}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->F1(Lf62/dm;Lg04/bf;J)V

    .line 49
    .line 50
    .line 51
    if-eqz p3, :cond_4

    .line 52
    .line 53
    invoke-static {p0, p1, p3}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->F2(Lf62/dm;Lg04/bf;Lf88/kv;)V

    .line 54
    .line 55
    .line 56
    :cond_4
    iget-object v0, p0, Lf62/dm;->MD:Ljava/util/HashSet;

    .line 57
    .line 58
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 59
    .line 60
    .line 61
    move-result-object v1

    .line 62
    invoke-virtual {v0, v1}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    .line 63
    .line 64
    .line 65
    move-result v9

    .line 66
    new-instance v4, Lcom/anthropic/claude/conversation/bardhub/sends/SendWithdrawnByStop;

    .line 67
    .line 68
    invoke-direct {v4}, Lcom/anthropic/claude/conversation/bardhub/sends/SendWithdrawnByStop;-><init>()V

    .line 69
    .line 70
    .line 71
    invoke-virtual {p2}, Lf88/kt;->D()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    const/4 v1, 0x0

    .line 76
    const/16 v5, 0x8

    .line 77
    .line 78
    invoke-static {v4, v0, v9, v1, v5}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->F(Ljava/lang/Throwable;Ljava/lang/String;ZZI)Lf60/d4;

    .line 79
    .line 80
    .line 81
    move-result-object v7

    .line 82
    move-object v0, p0

    .line 83
    move-object v1, p1

    .line 84
    const/4 v5, 0x0

    .line 85
    const/4 v6, 0x0

    .line 86
    invoke-static/range {v0 .. v7}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->B2(Lf62/dm;Lg04/bf;JLjava/lang/Throwable;ZLd27/d;Lf60/d4;)V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v8}, Lf62/jc;->FL()Lf62/k0;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    iget-boolean v0, v0, Lf62/k0;->N:Z

    .line 94
    .line 95
    const/4 v6, 0x1

    .line 96
    if-nez v0, :cond_5

    .line 97
    .line 98
    iget-object v0, v8, Lf62/jc;->B:Lg04/f;

    .line 99
    .line 100
    invoke-virtual {v0}, Lg04/f;->BC()Lp83/l;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    iget-object p2, p2, Lf88/kt;->CG:Lf88/k3;

    .line 105
    .line 106
    iget-object v1, p2, Lf88/k3;->B:Ljava/lang/String;

    .line 107
    .line 108
    invoke-static {v0, v1}, Ld98/fq;->H(Lp83/l;Ljava/lang/String;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    check-cast v0, Lf88/tp;

    .line 113
    .line 114
    if-eqz v0, :cond_5

    .line 115
    .line 116
    invoke-static {v0}, Lg04/b8;->T(Lf88/tp;)Z

    .line 117
    .line 118
    .line 119
    move-result v0

    .line 120
    if-ne v0, v6, :cond_5

    .line 121
    .line 122
    const/4 v5, 0x1

    .line 123
    :cond_5
    if-eqz v5, :cond_7

    .line 124
    .line 125
    if-eqz p5, :cond_6

    .line 126
    .line 127
    move-object v4, p5

    .line 128
    :cond_6
    invoke-static {p0, p1, v2, v3, v4}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->BK(Lf62/dm;Lg04/bf;JLjava/lang/Throwable;)V

    .line 129
    .line 130
    .line 131
    :cond_7
    if-eqz v5, :cond_8

    .line 132
    .line 133
    if-eqz v9, :cond_8

    .line 134
    .line 135
    invoke-virtual {p1}, Lg04/bf;->B()V

    .line 136
    .line 137
    .line 138
    iget-object v0, v8, Lf62/jc;->DQ:Lh9/cj;

    .line 139
    .line 140
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 141
    .line 142
    invoke-virtual {v0, v1}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    .line 143
    .line 144
    .line 145
    invoke-virtual {p1}, Lg04/bf;->B()V

    .line 146
    .line 147
    .line 148
    iget-object v0, v8, Lf62/jc;->DR:Lh9/cj;

    .line 149
    .line 150
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 151
    .line 152
    invoke-virtual {v0, v1}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    .line 153
    .line 154
    .line 155
    new-instance v0, Lf62/f9;

    .line 156
    .line 157
    invoke-direct {v0, v6}, Lf62/f9;-><init>(Z)V

    .line 158
    .line 159
    .line 160
    invoke-virtual {p1, v0}, Lg04/bf;->D(Lg04/b6;)V

    .line 161
    .line 162
    .line 163
    :cond_8
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 164
    .line 165
    .line 166
    move-result-object v0

    .line 167
    new-instance v3, Lg59/b2;

    .line 168
    .line 169
    const-string v1, "version"

    .line 170
    .line 171
    invoke-direct {v3, v1, v0}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    .line 172
    .line 173
    .line 174
    invoke-static {v9}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 175
    .line 176
    .line 177
    move-result-object v0

    .line 178
    new-instance v4, Lg59/b2;

    .line 179
    .line 180
    const-string v1, "maybe_on_server"

    .line 181
    .line 182
    invoke-direct {v4, v1, v0}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    .line 183
    .line 184
    .line 185
    const/4 v0, 0x0

    .line 186
    if-eqz p3, :cond_9

    .line 187
    .line 188
    const/4 v0, 0x1

    .line 189
    :cond_9
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 190
    .line 191
    .line 192
    move-result-object v0

    .line 193
    new-instance v1, Lg59/b2;

    .line 194
    .line 195
    const-string v2, "with_queued_stop"

    .line 196
    .line 197
    invoke-direct {v1, v2, v0}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    .line 198
    .line 199
    .line 200
    filled-new-array {v3, v4, v1}, [Lg59/b2;

    .line 201
    .line 202
    .line 203
    move-result-object v0

    .line 204
    const-string v1, "hub send withdrawn by the user\'s stop"

    .line 205
    .line 206
    invoke-virtual {p0, v1, v0}, Lf62/dm;->F9(Ljava/lang/String;[Lg59/b2;)V

    .line 207
    .line 208
    .line 209
    return-void

    .line 210
    :cond_a
    const-string v0, "Required value was null."

    .line 211
    .line 212
    invoke-static {v0}, Lp99/d;->Q(Ljava/lang/String;)V

    .line 213
    .line 214
    .line 215
    return-void
.end method

.method public static synthetic F5(Lf62/dm;Lg04/bf;Lf88/kt;Lf88/kv;ZLjava/lang/Throwable;I)V
    .locals 1

    and-int/lit8 v0, p6, 0x8

    if-eqz v0, :cond_0

    const/4 p4, 0x0

    :cond_0
    and-int/lit8 v0, p6, 0x10

    if-eqz v0, :cond_1

    const/4 p5, 0x0

    :cond_1
    invoke-static/range {p0 .. p5}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->F4(Lf62/dm;Lg04/bf;Lf88/kt;Lf88/kv;ZLjava/lang/Throwable;)V

    return-void
.end method

.method public static final F6(Lf62/dm;Ljava/lang/String;)Lc61/c68;
    .locals 3

    invoke-static {p0, p1}, Lf76/bj;->B3(Lf62/dm;Ljava/lang/String;)Lc61/c68;

    move-result-object v2

    if-eqz v2, :cond_3

    invoke-static {v2}, Lf70/b5;->V(Lc61/c68;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {v2}, Lc61/c68;->BB()Lc61/c67;

    move-result-object v0

    sget-object v1, Lc61/c67;->CJ:Lc61/c67;

    if-ne v0, v1, :cond_3

    :cond_0
    invoke-virtual {v2}, Lc61/c68;->B7()Lc61/cn2;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lc61/cn2;->L()Ljava/lang/Boolean;

    move-result-object v0

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    :cond_1
    if-eqz v1, :cond_3

    invoke-static {p0, p1}, Lf76/bj;->B9(Lf62/dm;Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_3

    iget-object p0, p0, Lf62/dm;->LM:Le92/hm;

    invoke-virtual {p0, p1}, Le92/hm;->B9(Ljava/lang/String;)Lc61/c68;

    move-result-object p1

    if-eqz p1, :cond_2

    invoke-static {p1}, Ld88/f;->K(Lc61/c68;)Z

    move-result v0

    const/4 v1, 0x1

    if-eq v0, v1, :cond_3

    :cond_2
    return-object v2

    :cond_3
    const/4 v0, 0x0

    return-object v0
.end method

.method public static final F7(Lc61/ln;)Lc61/ln;
    .locals 9

    const v0, 0x1fffdff

    const/4 v1, 0x0

    invoke-static {p0, v1, v1, v0}, Lc61/ln;->L(Lc61/ln;Ljava/lang/String;Lc61/dp0;I)Lc61/ln;

    move-result-object p0

    new-instance v0, Lc61/ln;

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const v8, 0x1ffffff

    invoke-direct/range {v0 .. v8}, Lc61/ln;-><init>(Ljava/lang/Boolean;Lc61/c52;Lc61/d04;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lc61/dp0;I)V

    invoke-virtual {p0, v0}, Lc61/ln;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    return-object p0

    :cond_0
    return-object v1
.end method

.method public static final F8(Lf62/dm;Lc61/d46;J)Lc61/d46;
    .locals 33

    move-object/from16 v0, p0

    iget-object v0, v0, Lf62/dm;->L2:Ld87/b4;

    iget-object v0, v0, Ld87/b4;->H:Lj4/b1;

    iget-object v0, v0, Lj4/b1;->CJ:Lj4/t;

    iget-object v1, v0, Lj4/t;->CF:Lj4/b1;

    invoke-virtual {v1}, Lj4/b1;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_2

    invoke-virtual {v0}, Lj4/t;->iterator()Ljava/util/Iterator;

    move-result-object v17

    :cond_0
    move-object/from16 v0, v17

    check-cast v0, Lj4/bb;

    invoke-virtual {v0}, Lj4/bb;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    move-object/from16 v0, v17

    check-cast v0, Lj4/b9;

    invoke-virtual {v0}, Lj4/b9;->next()Ljava/lang/Object;

    move-result-object v16

    check-cast v16, Ld87/t;

    invoke-virtual/range {v16 .. v16}, Ld87/t;->W()J

    move-result-wide v0

    cmp-long v0, v0, p2

    if-lez v0, :cond_0

    invoke-virtual/range {v16 .. v16}, Ld87/t;->B1()Z

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual/range {v16 .. v16}, Ld87/t;->P()Ld87/z;

    move-result-object v0

    instance-of v0, v0, Ld87/w;

    if-eqz v0, :cond_0

    :cond_1
    invoke-virtual/range {v16 .. v16}, Ld87/t;->G()Ld87/q;

    move-result-object v0

    invoke-virtual {v0}, Ld87/q;->N()Ld87/m;

    move-result-object v0

    instance-of v0, v0, Ld87/g;

    if-eqz v0, :cond_0

    move-object/from16 v0, p1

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

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, -0x41

    const v32, 0x7fffffff

    invoke-static/range {v0 .. v32}, Lc61/d46;->L(Lc61/d46;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lc61/bw8;Lc61/f30;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/ArrayList;Ljava/util/List;Lc61/fc;Ljava/util/List;Lc61/z8;Lc61/qs;Ljava/lang/String;Lc61/cj0;Ljava/util/List;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Lc61/d48;Ljava/lang/Boolean;Ljava/util/ArrayList;Lc61/ch2;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/String;Ljava/util/List;II)Lc61/d46;

    move-result-object v0

    return-object v0

    :cond_2
    return-object p1
.end method

.method public static final F9(Ljava/lang/Throwable;)Ld27/b;
    .locals 4

    sget-object v0, Lf70/v;->B:Lq14/w;

    invoke-static {p0}, Lf70/v;->B4(Ljava/lang/Throwable;)Z

    move-result v0

    if-nez v0, :cond_0

    const/4 p0, 0x0

    :cond_0
    const/4 v1, 0x0

    if-eqz p0, :cond_3

    invoke-static {p0}, Lf70/v;->B(Ljava/lang/Throwable;)Lcom/anthropic/claude/api/errors/b;

    move-result-object v3

    if-eqz v3, :cond_3

    invoke-virtual {v3}, Lcom/anthropic/claude/api/errors/b;->B7()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-static {v3}, Lc98/n;->D(Lcom/anthropic/claude/api/errors/b;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_2

    :cond_1
    const/4 v3, 0x0

    :cond_2
    if-eqz v3, :cond_3

    new-instance v0, Ld27/b;

    const/16 v2, 0xc

    invoke-direct {v0, v1, v3, v1, v2}, Ld27/b;-><init>(ILcom/anthropic/claude/api/errors/b;Lp80/j;I)V

    return-object v0

    :cond_3
    return-object v1
.end method

.method public static final G(Lf62/dm;Lc61/cc0;Lc61/d46;Z)Lc61/h;
    .locals 6

    iget-object v0, p0, Lf62/dm;->CF:Lf78/g;

    iget-object v2, v0, Lf78/g;->C:Ljava/lang/String;

    invoke-static {p0, p2, p3}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->Q(Lf62/dm;Lc61/d46;Z)Lc61/g1;

    move-result-object v3

    iget-boolean v0, v0, Lf78/g;->D:Z

    const/4 v4, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lf62/dm;->DL()Z

    move-result p0

    if-nez p0, :cond_0

    const/4 v4, 0x1

    :cond_0
    new-instance v0, Lc61/h;

    move-object v1, p1

    const v5, 0x3fbffbc

    invoke-direct/range {v0 .. v5}, Lc61/h;-><init>(Lc61/cc0;Ljava/lang/String;Lc61/g1;ZI)V

    return-object v0
.end method

.method public static final H(Lf62/dm;Lg04/bf;)V
    .locals 19

    .line 1
    invoke-virtual/range {p1 .. p1}, Lg04/bf;->B()V

    .line 2
    .line 3
    .line 4
    move-object/from16 v11, p1

    .line 5
    .line 6
    iget-object v10, v11, Lg04/bf;->C:Lf60/db;

    .line 7
    .line 8
    check-cast v10, Lf62/jc;

    .line 9
    .line 10
    iget-object v0, v10, Lf62/jc;->B:Lg04/f;

    .line 11
    .line 12
    invoke-virtual {v0}, Lg04/f;->C9()Lp83/j;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    new-instance v5, Ljava/util/ArrayList;

    .line 17
    .line 18
    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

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
    invoke-virtual {v5, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 40
    .line 41
    .line 42
    goto :goto_0

    .line 43
    :cond_1
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    .line 44
    .line 45
    .line 46
    move-result v9

    .line 47
    const/4 v3, 0x0

    .line 48
    :cond_2
    :goto_1
    move-object/from16 v8, p0

    .line 49
    .line 50
    const/4 v13, 0x1

    .line 51
    if-ge v3, v9, :cond_9

    .line 52
    .line 53
    invoke-virtual {v5, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v4

    .line 57
    add-int/2addr v3, v13

    .line 58
    check-cast v4, Lf88/kt;

    .line 59
    .line 60
    invoke-virtual {v4}, Lf88/kt;->F()Ljava/lang/String;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    iget-object v6, v4, Lf88/kt;->CF:Lf88/k3;

    .line 65
    .line 66
    iget-object v7, v4, Lf88/kt;->CG:Lf88/k3;

    .line 67
    .line 68
    if-eqz v0, :cond_2

    .line 69
    .line 70
    invoke-static {v8, v0}, Lf76/bj;->B3(Lf62/dm;Ljava/lang/String;)Lc61/c68;

    .line 71
    .line 72
    .line 73
    move-result-object v16

    .line 74
    invoke-virtual {v4}, Lf88/kt;->G()Z

    .line 75
    .line 76
    .line 77
    move-result v0

    .line 78
    const/4 v2, 0x0

    .line 79
    const/4 v12, 0x4

    .line 80
    if-eqz v0, :cond_6

    .line 81
    .line 82
    const/4 v0, 0x0

    .line 83
    if-eqz v16, :cond_3

    .line 84
    .line 85
    invoke-virtual/range {v16 .. v16}, Lc61/c68;->BB()Lc61/c67;

    .line 86
    .line 87
    .line 88
    move-result-object v0

    .line 89
    :cond_3
    sget-object v1, Lc61/c67;->CJ:Lc61/c67;

    .line 90
    .line 91
    if-ne v0, v1, :cond_4

    .line 92
    .line 93
    iget-object v0, v7, Lf88/k3;->B:Ljava/lang/String;

    .line 94
    .line 95
    invoke-static {v10, v0}, Lf89/p;->BN(Lg04/h;Ljava/lang/String;)V

    .line 96
    .line 97
    .line 98
    goto :goto_1

    .line 99
    :cond_4
    if-eqz v16, :cond_2

    .line 100
    .line 101
    invoke-static/range {v16 .. v16}, Lf70/b5;->V(Lc61/c68;)Z

    .line 102
    .line 103
    .line 104
    move-result v0

    .line 105
    if-ne v0, v13, :cond_2

    .line 106
    .line 107
    invoke-static/range {v16 .. v16}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->CF(Lc61/c68;)Lcom/anthropic/claude/conversation/bardhub/HubConversationStatusException;

    .line 108
    .line 109
    .line 110
    move-result-object v0

    .line 111
    const/4 v1, 0x0

    .line 112
    if-eqz v6, :cond_5

    .line 113
    .line 114
    iget-object v1, v6, Lf88/k3;->B:Ljava/lang/String;

    .line 115
    .line 116
    :cond_5
    invoke-static {v0, v1, v2, v13, v12}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->F(Ljava/lang/Throwable;Ljava/lang/String;ZZI)Lf60/d4;

    .line 117
    .line 118
    .line 119
    move-result-object v0

    .line 120
    iget-object v1, v7, Lf88/k3;->B:Ljava/lang/String;

    .line 121
    .line 122
    invoke-static {v8, v11, v0, v1}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->BB(Lf62/dm;Lg04/bf;Lf60/d8;Ljava/lang/String;)V

    .line 123
    .line 124
    .line 125
    goto :goto_1

    .line 126
    :cond_6
    iget-boolean v0, v4, Lf88/kt;->K0:Z

    .line 127
    .line 128
    if-eqz v0, :cond_2

    .line 129
    .line 130
    iget-object v0, v4, Lf88/kt;->KB:Lf88/m0;

    .line 131
    .line 132
    sget-object v1, Lf88/lv;->CH:Lf88/lv;

    .line 133
    .line 134
    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 135
    .line 136
    .line 137
    move-result v0

    .line 138
    if-eqz v0, :cond_2

    .line 139
    .line 140
    if-eqz v16, :cond_8

    .line 141
    .line 142
    invoke-static/range {v16 .. v16}, Lf70/b5;->V(Lc61/c68;)Z

    .line 143
    .line 144
    .line 145
    move-result v0

    .line 146
    if-ne v0, v13, :cond_8

    .line 147
    .line 148
    invoke-static/range {v16 .. v16}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->CF(Lc61/c68;)Lcom/anthropic/claude/conversation/bardhub/HubConversationStatusException;

    .line 149
    .line 150
    .line 151
    move-result-object v0

    .line 152
    const/4 v1, 0x0

    .line 153
    if-eqz v6, :cond_7

    .line 154
    .line 155
    iget-object v1, v6, Lf88/k3;->B:Ljava/lang/String;

    .line 156
    .line 157
    :cond_7
    invoke-static {v0, v1, v2, v13, v12}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->F(Ljava/lang/Throwable;Ljava/lang/String;ZZI)Lf60/d4;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    iget-object v1, v7, Lf88/k3;->B:Ljava/lang/String;

    .line 162
    .line 163
    invoke-static {v8, v11, v0, v1}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->BB(Lf62/dm;Lg04/bf;Lf60/d8;Ljava/lang/String;)V

    .line 164
    .line 165
    .line 166
    goto :goto_1

    .line 167
    :cond_8
    if-nez v16, :cond_2

    .line 168
    .line 169
    invoke-virtual {v10}, Lf62/jc;->D7()Lf69/w;

    .line 170
    .line 171
    .line 172
    move-result-object v0

    .line 173
    sget-object v1, Lf69/w;->CH:Lf69/w;

    .line 174
    .line 175
    if-ne v0, v1, :cond_2

    .line 176
    .line 177
    iget-object v0, v7, Lf88/k3;->B:Ljava/lang/String;

    .line 178
    .line 179
    invoke-static {v10, v0}, Lf89/p;->BM(Lg04/h;Ljava/lang/String;)V

    .line 180
    .line 181
    .line 182
    goto/16 :goto_1

    .line 183
    .line 184
    :cond_9
    invoke-virtual {v10}, Lf62/jc;->FL()Lf62/k0;

    .line 185
    .line 186
    .line 187
    move-result-object v0

    .line 188
    iget-object v15, v0, Lf62/k0;->C:Ljava/lang/String;

    .line 189
    .line 190
    iget-object v0, v10, Lf62/jc;->B:Lg04/f;

    .line 191
    .line 192
    invoke-virtual {v0}, Lg04/f;->C9()Lp83/j;

    .line 193
    .line 194
    .line 195
    move-result-object v0

    .line 196
    new-instance v18, Ljava/util/ArrayList;

    .line 197
    .line 198
    invoke-direct/range {v18 .. v18}, Ljava/util/ArrayList;-><init>()V

    .line 199
    .line 200
    .line 201
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 202
    .line 203
    .line 204
    move-result-object v16

    .line 205
    :cond_a
    :goto_2
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    .line 206
    .line 207
    .line 208
    move-result v0

    .line 209
    if-eqz v0, :cond_b

    .line 210
    .line 211
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 212
    .line 213
    .line 214
    move-result-object v0

    .line 215
    instance-of v1, v0, Lf88/kt;

    .line 216
    .line 217
    if-eqz v1, :cond_a

    .line 218
    .line 219
    move-object/from16 v1, v18

    .line 220
    .line 221
    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 222
    .line 223
    .line 224
    goto :goto_2

    .line 225
    :cond_b
    invoke-virtual/range {v18 .. v18}, Ljava/util/ArrayList;->size()I

    .line 226
    .line 227
    .line 228
    move-result v16

    .line 229
    const/4 v12, 0x0

    .line 230
    :cond_c
    :goto_3
    move/from16 v0, v16

    .line 231
    .line 232
    if-ge v12, v0, :cond_25

    .line 233
    .line 234
    move-object/from16 v0, v18

    .line 235
    .line 236
    invoke-virtual {v0, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 237
    .line 238
    .line 239
    move-result-object v9

    .line 240
    add-int/2addr v12, v13

    .line 241
    check-cast v9, Lf88/kt;

    .line 242
    .line 243
    invoke-virtual {v9}, Lf88/kt;->F()Ljava/lang/String;

    .line 244
    .line 245
    .line 246
    move-result-object v6

    .line 247
    iget-object v14, v9, Lf88/kt;->CK:Ljava/lang/Long;

    .line 248
    .line 249
    iget-boolean v0, v9, Lf88/kt;->K9:Z

    .line 250
    .line 251
    move/from16 v17, v0

    .line 252
    .line 253
    iget-object v4, v9, Lf88/kt;->CG:Lf88/k3;

    .line 254
    .line 255
    iget-object v3, v9, Lf88/kt;->KB:Lf88/m0;

    .line 256
    .line 257
    if-eqz v6, :cond_c

    .line 258
    .line 259
    invoke-interface {v3}, Lf88/m0;->XP()Z

    .line 260
    .line 261
    .line 262
    move-result v1

    .line 263
    if-eqz v1, :cond_c

    .line 264
    .line 265
    invoke-static {v8, v6}, Lf76/bj;->B3(Lf62/dm;Ljava/lang/String;)Lc61/c68;

    .line 266
    .line 267
    .line 268
    move-result-object v7

    .line 269
    invoke-interface {v3}, Lf88/m0;->XT()Z

    .line 270
    .line 271
    .line 272
    move-result v2

    .line 273
    const/4 v1, 0x0

    .line 274
    if-eqz v2, :cond_f

    .line 275
    .line 276
    if-eqz v7, :cond_d

    .line 277
    .line 278
    invoke-static {v7}, Ld88/f;->K(Lc61/c68;)Z

    .line 279
    .line 280
    .line 281
    move-result v2

    .line 282
    if-eq v2, v13, :cond_e

    .line 283
    .line 284
    :cond_d
    iget-object v2, v4, Lf88/k3;->B:Ljava/lang/String;

    .line 285
    .line 286
    invoke-static {v8, v2}, Lf76/bj;->B6(Lf62/dm;Ljava/lang/String;)Z

    .line 287
    .line 288
    .line 289
    move-result v2

    .line 290
    if-nez v2, :cond_e

    .line 291
    .line 292
    iget-object v2, v4, Lf88/k3;->B:Ljava/lang/String;

    .line 293
    .line 294
    invoke-static {v15, v2}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 295
    .line 296
    .line 297
    move-result v2

    .line 298
    if-eqz v2, :cond_f

    .line 299
    .line 300
    :cond_e
    const/4 v1, 0x1

    .line 301
    :cond_f
    const-string v2, "version"

    .line 302
    .line 303
    if-nez v1, :cond_23

    .line 304
    .line 305
    if-nez v0, :cond_14

    .line 306
    .line 307
    const/4 v5, 0x0

    .line 308
    if-eqz v7, :cond_10

    .line 309
    .line 310
    invoke-virtual {v7}, Lc61/c68;->BB()Lc61/c67;

    .line 311
    .line 312
    .line 313
    move-result-object v5

    .line 314
    :cond_10
    sget-object v0, Lc61/c67;->CJ:Lc61/c67;

    .line 315
    .line 316
    if-ne v5, v0, :cond_14

    .line 317
    .line 318
    invoke-virtual {v10}, Lf62/jc;->FL()Lf62/k0;

    .line 319
    .line 320
    .line 321
    move-result-object v0

    .line 322
    iget-object v5, v0, Lf62/k0;->B8:Ljava/lang/String;

    .line 323
    .line 324
    if-eqz v5, :cond_11

    .line 325
    .line 326
    iget-object v0, v0, Lf62/k0;->F:Lf88/f1;

    .line 327
    .line 328
    if-eqz v0, :cond_12

    .line 329
    .line 330
    iget-boolean v0, v0, Lf88/f1;->W:Z

    .line 331
    .line 332
    if-ne v0, v13, :cond_12

    .line 333
    .line 334
    :cond_11
    const/4 v5, 0x0

    .line 335
    :cond_12
    if-eqz v5, :cond_13

    .line 336
    .line 337
    invoke-static {v5}, Lp52/v;->B1(Ljava/lang/Object;)Ljava/util/Set;

    .line 338
    .line 339
    .line 340
    move-result-object v0

    .line 341
    iget-object v5, v4, Lf88/k3;->B:Ljava/lang/String;

    .line 342
    .line 343
    invoke-static {v8, v0, v6, v5}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->C9(Lf62/dm;Ljava/util/Set;Ljava/lang/String;Ljava/lang/String;)Z

    .line 344
    .line 345
    .line 346
    move-result v0

    .line 347
    goto :goto_4

    .line 348
    :cond_13
    invoke-virtual {v7}, Lc61/c68;->B7()Lc61/cn2;

    .line 349
    .line 350
    .line 351
    move-result-object v0

    .line 352
    if-eqz v0, :cond_14

    .line 353
    .line 354
    invoke-virtual {v0}, Lc61/cn2;->P()Ljava/lang/Boolean;

    .line 355
    .line 356
    .line 357
    move-result-object v0

    .line 358
    sget-object v5, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 359
    .line 360
    invoke-static {v0, v5}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 361
    .line 362
    .line 363
    move-result v0

    .line 364
    goto :goto_4

    .line 365
    :cond_14
    const/4 v0, 0x0

    .line 366
    :goto_4
    if-nez v0, :cond_23

    .line 367
    .line 368
    const/4 v0, 0x0

    .line 369
    if-eqz v7, :cond_15

    .line 370
    .line 371
    invoke-virtual {v7}, Lc61/c68;->BB()Lc61/c67;

    .line 372
    .line 373
    .line 374
    move-result-object v0

    .line 375
    :cond_15
    sget-object v1, Lc61/c67;->CJ:Lc61/c67;

    .line 376
    .line 377
    const/4 v6, 0x1

    .line 378
    if-eq v0, v1, :cond_16

    .line 379
    .line 380
    const/4 v6, 0x0

    .line 381
    :cond_16
    sget-object v0, Lf88/lw;->CH:Lf88/lw;

    .line 382
    .line 383
    invoke-virtual {v3, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 384
    .line 385
    .line 386
    move-result v0

    .line 387
    if-eqz v0, :cond_17

    .line 388
    .line 389
    invoke-static {v8, v9}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->DB(Lf62/dm;Lf88/kt;)Z

    .line 390
    .line 391
    .line 392
    move-result v0

    .line 393
    if-nez v0, :cond_18

    .line 394
    .line 395
    :cond_17
    if-eqz v6, :cond_22

    .line 396
    .line 397
    :cond_18
    invoke-virtual {v10}, Lf62/jc;->FL()Lf62/k0;

    .line 398
    .line 399
    .line 400
    move-result-object v0

    .line 401
    iget-object v0, v0, Lf62/k0;->B:Lf60/dd;

    .line 402
    .line 403
    invoke-static {v0}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->BF(Lf60/dd;)Z

    .line 404
    .line 405
    .line 406
    move-result v0

    .line 407
    if-eqz v0, :cond_1a

    .line 408
    .line 409
    invoke-virtual {v10}, Lf62/jc;->FL()Lf62/k0;

    .line 410
    .line 411
    .line 412
    move-result-object v0

    .line 413
    iget-object v0, v0, Lf62/k0;->F:Lf88/f1;

    .line 414
    .line 415
    if-eqz v0, :cond_19

    .line 416
    .line 417
    iget-boolean v0, v0, Lf88/f1;->W:Z

    .line 418
    .line 419
    if-eq v0, v13, :cond_1a

    .line 420
    .line 421
    :cond_19
    const/4 v5, 0x1

    .line 422
    goto :goto_5

    .line 423
    :cond_1a
    const/4 v5, 0x0

    .line 424
    :goto_5
    sget-object v0, Lf88/lx;->CH:Lf88/lx;

    .line 425
    .line 426
    invoke-virtual {v3, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 427
    .line 428
    .line 429
    move-result v0

    .line 430
    if-eqz v0, :cond_1b

    .line 431
    .line 432
    if-nez v17, :cond_1b

    .line 433
    .line 434
    new-instance v0, Lg59/b2;

    .line 435
    .line 436
    invoke-direct {v0, v2, v14}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    .line 437
    .line 438
    .line 439
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 440
    .line 441
    .line 442
    move-result-object v1

    .line 443
    new-instance v2, Lg59/b2;

    .line 444
    .line 445
    const-string v3, "behindAnotherTurn"

    .line 446
    .line 447
    invoke-direct {v2, v3, v1}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    .line 448
    .line 449
    .line 450
    filled-new-array {v0, v2}, [Lg59/b2;

    .line 451
    .line 452
    .line 453
    move-result-object v0

    .line 454
    const-string v1, "hub send from idle chat queued by server"

    .line 455
    .line 456
    invoke-virtual {v8, v1, v0}, Lf62/dm;->F9(Ljava/lang/String;[Lg59/b2;)V

    .line 457
    .line 458
    .line 459
    goto :goto_6

    .line 460
    :cond_1b
    invoke-interface {v3}, Lf88/m0;->XT()Z

    .line 461
    .line 462
    .line 463
    move-result v0

    .line 464
    if-eqz v0, :cond_1c

    .line 465
    .line 466
    if-nez v17, :cond_1c

    .line 467
    .line 468
    if-eqz v5, :cond_1c

    .line 469
    .line 470
    new-instance v0, Lg59/b2;

    .line 471
    .line 472
    invoke-direct {v0, v2, v14}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    .line 473
    .line 474
    .line 475
    filled-new-array {v0}, [Lg59/b2;

    .line 476
    .line 477
    .line 478
    move-result-object v0

    .line 479
    const-string v1, "hub queued send from idle chat now waits behind another turn"

    .line 480
    .line 481
    invoke-virtual {v8, v1, v0}, Lf62/dm;->F9(Ljava/lang/String;[Lg59/b2;)V

    .line 482
    .line 483
    .line 484
    :cond_1c
    :goto_6
    iget-object v1, v4, Lf88/k3;->B:Ljava/lang/String;

    .line 485
    .line 486
    const/4 v2, 0x0

    .line 487
    if-eqz v6, :cond_1d

    .line 488
    .line 489
    invoke-static {v7}, Lf70/b5;->S(Lc61/c68;)Ljava/lang/String;

    .line 490
    .line 491
    .line 492
    move-result-object v2

    .line 493
    :cond_1d
    const/4 v3, 0x0

    .line 494
    if-eqz v6, :cond_1e

    .line 495
    .line 496
    invoke-static {v7}, Lf70/b5;->R(Lc61/c68;)Ljava/lang/Integer;

    .line 497
    .line 498
    .line 499
    move-result-object v3

    .line 500
    :cond_1e
    if-eqz v6, :cond_20

    .line 501
    .line 502
    invoke-virtual {v7}, Lc61/c68;->B7()Lc61/cn2;

    .line 503
    .line 504
    .line 505
    move-result-object v0

    .line 506
    const/4 v14, 0x0

    .line 507
    if-eqz v0, :cond_1f

    .line 508
    .line 509
    invoke-virtual {v0}, Lc61/cn2;->L()Ljava/lang/Boolean;

    .line 510
    .line 511
    .line 512
    move-result-object v0

    .line 513
    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 514
    .line 515
    invoke-static {v0, v4}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 516
    .line 517
    .line 518
    move-result v14

    .line 519
    :cond_1f
    const/4 v4, 0x1

    .line 520
    if-nez v14, :cond_21

    .line 521
    .line 522
    :cond_20
    const/4 v4, 0x0

    .line 523
    :cond_21
    move-object v0, v10

    .line 524
    invoke-static/range {v0 .. v6}, Lf89/p;->BQ(Lg04/h;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;ZZZ)V

    .line 525
    .line 526
    .line 527
    :cond_22
    invoke-static {v8, v11, v9, v7}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->C5(Lf62/dm;Lg04/bf;Lf88/kt;Lc61/c68;)V

    .line 528
    .line 529
    .line 530
    goto/16 :goto_3

    .line 531
    .line 532
    :cond_23
    invoke-interface {v3}, Lf88/m0;->XT()Z

    .line 533
    .line 534
    .line 535
    move-result v0

    .line 536
    if-eqz v0, :cond_24

    .line 537
    .line 538
    if-nez v1, :cond_24

    .line 539
    .line 540
    new-instance v0, Lg59/b2;

    .line 541
    .line 542
    invoke-direct {v0, v2, v14}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    .line 543
    .line 544
    .line 545
    filled-new-array {v0}, [Lg59/b2;

    .line 546
    .line 547
    .line 548
    move-result-object v0

    .line 549
    const-string v1, "hub queued send from idle chat no longer held by server"

    .line 550
    .line 551
    invoke-virtual {v8, v1, v0}, Lf62/dm;->F9(Ljava/lang/String;[Lg59/b2;)V

    .line 552
    .line 553
    .line 554
    :cond_24
    iget-object v0, v4, Lf88/k3;->B:Ljava/lang/String;

    .line 555
    .line 556
    invoke-virtual/range {p1 .. p1}, Lg04/bf;->B()V

    .line 557
    .line 558
    .line 559
    iget-object v1, v11, Lg04/bf;->F:Lg04/b3;

    .line 560
    .line 561
    invoke-static {v10, v0, v1}, Lf89/p;->BT(Lg04/h;Ljava/lang/String;Lg04/b3;)V

    .line 562
    .line 563
    .line 564
    invoke-static {v8, v11, v9, v7}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->C5(Lf62/dm;Lg04/bf;Lf88/kt;Lc61/c68;)V

    .line 565
    .line 566
    .line 567
    goto/16 :goto_3

    .line 568
    .line 569
    :cond_25
    return-void
.end method

.method public static final J(Lg04/bf;Ld87/t;)V
    .locals 5

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Ld87/t;->G()Ld87/q;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Ld87/q;->M()Ld87/b3;

    move-result-object v0

    if-eqz v0, :cond_0

    new-instance v1, Lf62/dq;

    new-instance v2, Lf60/dl;

    invoke-virtual {v0}, Ld87/b3;->B39()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0}, Ld87/b3;->B38()Ljava/lang/String;

    move-result-object v0

    const/4 v4, 0x0

    invoke-direct {v2, v3, v0, v4}, Lf60/dl;-><init>(Ljava/lang/String;Ljava/lang/String;I)V

    invoke-direct {v1, v2}, Lf62/dq;-><init>(Lf60/f6;)V

    invoke-virtual {p0, v1}, Lg04/bf;->D(Lg04/b6;)V

    :cond_0
    return-void
.end method

.method public static final K(Lg04/bf;Lcom/anthropic/claude/conversation/bardhub/HubMutationRejectedException;)V
    .locals 2

    invoke-static {p1}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->DZ(Lcom/anthropic/claude/conversation/bardhub/HubMutationRejectedException;)Ld27/b;

    move-result-object p1

    if-eqz p1, :cond_0

    new-instance v0, Lf62/dq;

    new-instance v1, Lf60/dk;

    invoke-direct {v1, p1}, Lf60/dk;-><init>(Ld27/d;)V

    invoke-direct {v0, v1}, Lf62/dq;-><init>(Lf60/f6;)V

    invoke-virtual {p0, v0}, Lg04/bf;->D(Lg04/b6;)V

    :cond_0
    return-void
.end method

.method public static final L(Lf62/dm;JLjava/lang/String;)Z
    .locals 3

    iget-object p0, p0, Lf62/dm;->L2:Ld87/b4;

    invoke-virtual {p0, p1, p2}, Ld87/b4;->S(J)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_2

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ld87/t;

    invoke-virtual {v2}, Ld87/t;->J()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {v2}, Ld87/t;->M()Ld87/s;

    move-result-object v0

    sget-object v1, Ld87/s;->K0:Ld87/s;

    if-ne v0, v1, :cond_0

    invoke-virtual {v2}, Ld87/t;->G()Ld87/q;

    move-result-object v0

    invoke-virtual {v0}, Ld87/q;->C()Ld87/p;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Ld87/p;->getId()Ljava/lang/String;

    move-result-object v1

    :cond_1
    invoke-static {v1, p3}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_2
    const/4 v0, 0x0

    return v0
.end method

.method public static M(Lf62/dm;JZZJLf73/n;)Ljava/lang/Object;
    .locals 12

    move/from16 v2, p4

    move v4, p3

    move-wide/from16 v6, p5

    move-object/from16 v8, p7

    iget-object v3, v8, Lf73/n;->CN:Ljava/lang/Object;

    iget-byte v0, v8, Lf73/n;->CP:B

    sget-object v5, Lp59/b;->CF:Lp59/b;

    const/4 v1, 0x1

    if-eqz v0, :cond_3

    if-eq v0, v1, :cond_2

    const/4 v1, 0x2

    if-eq v0, v1, :cond_1

    const/4 v1, 0x3

    if-eq v0, v1, :cond_0

    iget-object v9, v8, Lf73/n;->CH:Lp70/b7;

    iget-object v10, v8, Lf73/n;->CG:Lp90/z;

    iget-object p0, v8, Lf73/n;->CF:Lf62/dm;

    :try_start_0
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_4

    :catchall_0
    move-exception p4

    goto/16 :goto_6

    :cond_0
    iget-wide v6, v8, Lf73/n;->CK:J

    iget-boolean v2, v8, Lf73/n;->CM:Z

    iget-boolean v4, v8, Lf73/n;->CL:Z

    iget-wide p1, v8, Lf73/n;->CJ:J

    iget-object v9, v8, Lf73/n;->CH:Lp70/b7;

    iget-object v10, v8, Lf73/n;->CG:Lp90/z;

    iget-object p0, v8, Lf73/n;->CF:Lf62/dm;

    :try_start_1
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto/16 :goto_2

    :catchall_1
    move-exception p4

    goto/16 :goto_6

    :cond_1
    iget-wide v6, v8, Lf73/n;->CK:J

    iget-boolean v2, v8, Lf73/n;->CM:Z

    iget-boolean v4, v8, Lf73/n;->CL:Z

    iget-wide p1, v8, Lf73/n;->CJ:J

    iget-object v9, v8, Lf73/n;->CH:Lp70/b7;

    iget-object v10, v8, Lf73/n;->CG:Lp90/z;

    iget-object p0, v8, Lf73/n;->CF:Lf62/dm;

    :try_start_2
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    goto :goto_1

    :catchall_2
    move-exception p4

    goto/16 :goto_6

    :cond_2
    iget-wide v6, v8, Lf73/n;->CK:J

    iget-boolean v2, v8, Lf73/n;->CM:Z

    iget-boolean v4, v8, Lf73/n;->CL:Z

    iget-wide p1, v8, Lf73/n;->CJ:J

    iget-object v9, v8, Lf73/n;->CH:Lp70/b7;

    iget-object v10, v8, Lf73/n;->CG:Lp90/z;

    iget-object p0, v8, Lf73/n;->CF:Lf62/dm;

    :try_start_3
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    goto :goto_0

    :catchall_3
    move-exception p4

    goto/16 :goto_6

    :cond_3
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    invoke-static {}, Lp90/b9;->C()Lp90/b0;

    move-result-object v10

    new-instance v9, Lp70/b7;

    invoke-direct {v9}, Ljava/lang/Object;-><init>()V

    :try_start_4
    iget-object v3, p0, Lf62/dm;->LH:Lg04/b2;

    new-instance v11, Lf73/l;

    move-object p3, v10

    move-object/from16 p4, v9

    move/from16 p5, v4

    move/from16 p6, v2

    invoke-direct/range {v11 .. v18}, Lf73/l;-><init>(Lf62/dm;JLp90/b0;Lp70/b7;ZZ)V

    iput-object p0, v8, Lf73/n;->CF:Lf62/dm;

    iput-object v10, v8, Lf73/n;->CG:Lp90/z;

    iput-object v9, v8, Lf73/n;->CH:Lp70/b7;

    iput-wide p1, v8, Lf73/n;->CJ:J

    iput-boolean v4, v8, Lf73/n;->CL:Z

    iput-boolean v2, v8, Lf73/n;->CM:Z

    iput-wide v6, v8, Lf73/n;->CK:J

    iput-byte v1, v8, Lf73/n;->CP:B

    invoke-virtual {v3, v11, v8}, Lg04/b2;->G(Lp69/g;Lp58/f;)Ljava/lang/Object;

    move-result-object v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_8

    if-eq v0, v5, :cond_7

    :goto_0
    :try_start_5
    iget-object v0, v9, Lp70/b7;->CF:Ljava/lang/Object;

    if-nez v0, :cond_4

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    iget-object v1, p0, Lf62/dm;->LH:Lg04/b2;

    new-instance v2, Lf73/m;

    const/4 v3, 0x0

    invoke-direct {v2, v9, p0, v10, v3}, Lf73/m;-><init>(Lp70/b7;Lf62/dm;Lp90/z;B)V

    invoke-virtual {v1, v2}, Lg04/b2;->C(Lp69/g;)Lp90/cx;

    return-object v0

    :catchall_4
    move-exception p4

    goto/16 :goto_6

    :cond_4
    :try_start_6
    new-instance v3, Ld71/rp;

    const/4 v0, 0x2

    invoke-direct {v3, v10, v0}, Ld71/rp;-><init>(Lp90/z;B)V

    iput-object p0, v8, Lf73/n;->CF:Lf62/dm;

    iput-object v10, v8, Lf73/n;->CG:Lp90/z;

    iput-object v9, v8, Lf73/n;->CH:Lp70/b7;

    iput-wide p1, v8, Lf73/n;->CJ:J

    iput-boolean v4, v8, Lf73/n;->CL:Z

    iput-boolean v2, v8, Lf73/n;->CM:Z

    iput-wide v6, v8, Lf73/n;->CK:J

    iput-byte v0, v8, Lf73/n;->CP:B

    invoke-static {v6, v7, v3, v8}, Lp90/b9;->C1(JLp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v3
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    if-eq v3, v5, :cond_7

    :goto_1
    :try_start_7
    check-cast v3, Ljava/lang/Boolean;
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_7

    if-eqz v3, :cond_5

    iget-object v0, p0, Lf62/dm;->LH:Lg04/b2;

    new-instance v1, Lf73/m;

    const/4 v2, 0x1

    invoke-direct {v1, v9, p0, v10, v2}, Lf73/m;-><init>(Lp70/b7;Lf62/dm;Lp90/z;B)V

    invoke-virtual {v0, v1}, Lg04/b2;->C(Lp69/g;)Lp90/cx;

    return-object v3

    :cond_5
    :try_start_8
    iget-object v11, p0, Lf62/dm;->LH:Lg04/b2;

    new-instance v3, Lf73/k;

    invoke-direct {v3, p0, p1, p2}, Lf73/k;-><init>(Lf62/dm;J)V

    iput-object p0, v8, Lf73/n;->CF:Lf62/dm;

    iput-object v10, v8, Lf73/n;->CG:Lp90/z;

    iput-object v9, v8, Lf73/n;->CH:Lp70/b7;

    iput-wide p1, v8, Lf73/n;->CJ:J

    iput-boolean v4, v8, Lf73/n;->CL:Z

    iput-boolean v2, v8, Lf73/n;->CM:Z

    iput-wide v6, v8, Lf73/n;->CK:J

    const/4 v0, 0x3

    iput-byte v0, v8, Lf73/n;->CP:B

    invoke-virtual {v11, v3, v8}, Lg04/b2;->J(Lp69/g;Lp58/f;)Ljava/lang/Object;

    move-result-object v3
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_7

    if-eq v3, v5, :cond_7

    :goto_2
    :try_start_9
    check-cast v3, Ljava/lang/Boolean;

    const/4 v0, 0x0

    if-eqz v3, :cond_6

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    goto :goto_3

    :catchall_5
    move-exception p4

    goto :goto_6

    :cond_6
    :goto_3
    const/4 v1, 0x0

    if-nez v0, :cond_9

    move-object v0, v10

    check-cast v0, Lp90/cm;

    invoke-virtual {v0}, Lp90/cm;->S()Z

    move-result v0

    if-eqz v0, :cond_9

    iput-object p0, v8, Lf73/n;->CF:Lf62/dm;

    iput-object v10, v8, Lf73/n;->CG:Lp90/z;

    iput-object v9, v8, Lf73/n;->CH:Lp70/b7;

    iput-wide p1, v8, Lf73/n;->CJ:J

    iput-boolean v4, v8, Lf73/n;->CL:Z

    iput-boolean v2, v8, Lf73/n;->CM:Z

    iput-wide v6, v8, Lf73/n;->CK:J

    const/4 v0, 0x4

    iput-byte v0, v8, Lf73/n;->CP:B

    move-object v0, v10

    check-cast v0, Lp90/b0;

    invoke-virtual {v0, v8}, Lp90/cm;->V(Lp58/f;)Ljava/lang/Object;

    move-result-object v3
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_5

    if-ne v3, v5, :cond_8

    :cond_7
    return-object v5

    :cond_8
    :goto_4
    :try_start_a
    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    goto :goto_5

    :catchall_6
    move-exception p4

    goto :goto_6

    :cond_9
    :goto_5
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_6

    iget-object v1, p0, Lf62/dm;->LH:Lg04/b2;

    new-instance v2, Lf73/m;

    const/4 v3, 0x1

    invoke-direct {v2, v9, p0, v10, v3}, Lf73/m;-><init>(Lp70/b7;Lf62/dm;Lp90/z;B)V

    invoke-virtual {v1, v2}, Lg04/b2;->C(Lp69/g;)Lp90/cx;

    return-object v0

    :catchall_7
    move-exception p4

    goto :goto_6

    :catchall_8
    move-exception p4

    :goto_6
    iget-object v0, p0, Lf62/dm;->LH:Lg04/b2;

    new-instance v1, Lf73/m;

    const/4 v2, 0x1

    invoke-direct {v1, v9, p0, v10, v2}, Lf73/m;-><init>(Lp70/b7;Lf62/dm;Lp90/z;B)V

    invoke-virtual {v0, v1}, Lg04/b2;->C(Lp69/g;)Lp90/cx;

    throw p4
.end method

.method public static N(Lf62/dm;JJLp58/f;I)Ljava/lang/Object;
    .locals 8

    and-int/lit8 v0, p6, 0x2

    const/4 v3, 0x1

    if-eqz v0, :cond_0

    const/4 v3, 0x0

    :cond_0
    and-int/lit8 v0, p6, 0x4

    const/4 v4, 0x1

    if-eqz v0, :cond_1

    const/4 v4, 0x0

    :cond_1
    and-int/lit8 v0, p6, 0x8

    if-eqz v0, :cond_2

    invoke-static {p0}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->BG(Lf62/dm;)J

    move-result-wide p3

    :cond_2
    new-instance v7, Lf73/n;

    invoke-direct {v7, p5}, Lf73/n;-><init>(Lp58/f;)V

    move-object v0, p0

    move-wide v1, p1

    move-wide v5, p3

    invoke-static/range {v0 .. v7}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->M(Lf62/dm;JZZJLf73/n;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public static final P(Lp70/b7;Lf62/dm;Lp90/z;Lg04/bf;)V
    .locals 3

    iget-object v2, p3, Lg04/bf;->C:Lf60/db;

    iget-object v0, p0, Lp70/b7;->CF:Ljava/lang/Object;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {p3}, Lg04/bf;->B()V

    check-cast v2, Lf62/jc;

    invoke-virtual {v2}, Lf62/jc;->FJ()Lf78/bj;

    move-result-object v0

    iget-object p0, p0, Lp70/b7;->CF:Ljava/lang/Object;

    invoke-static {v0, p0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p3}, Lg04/bf;->B()V

    iget-object v0, v2, Lf62/jc;->F5:Lh9/cj;

    invoke-virtual {v0, v1}, Lh9/cj;->setValue(Ljava/lang/Object;)V

    :cond_0
    iget-object v0, p1, Lf62/dm;->MG:Lp90/b0;

    if-ne v0, p2, :cond_1

    iput-object v1, p1, Lf62/dm;->MG:Lp90/b0;

    :cond_1
    return-void
.end method

.method public static final Q(Lf62/dm;Lc61/d46;Z)Lc61/g1;
    .locals 58

    if-eqz p1, :cond_0

    invoke-virtual/range {p1 .. p1}, Lc61/d46;->B2()Z

    move-result v0

    const/4 v1, 0x1

    if-eq v0, v1, :cond_2

    :cond_0
    invoke-virtual/range {p0 .. p0}, Lf62/dm;->DB()Lf62/jc;

    move-result-object v0

    invoke-virtual {v0}, Lf62/jc;->M()Lf88/f1;

    move-result-object v0

    move/from16 v1, p2

    if-eqz v0, :cond_1

    iget-boolean v0, v0, Lf88/f1;->B:Z

    xor-int/lit8 v1, v0, 0x1

    :cond_1
    const/4 v3, 0x1

    if-nez v1, :cond_3

    :cond_2
    const/4 v3, 0x0

    :cond_3
    move-object/from16 v7, p0

    iget-boolean v5, v7, Lf62/dm;->K4:Z

    iget-object v8, v7, Lf62/dm;->KN:Lc61/g1;

    iget-object v4, v7, Lf62/dm;->CJ:Lf62/h3;

    const/4 v11, 0x0

    if-eqz v5, :cond_4

    if-eqz v3, :cond_4

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const-string v1, "hub: DrawsConnectorSetupCard.now() threw, so this action declares no setup card"

    iget-object v2, v4, Lf62/h3;->BR:Le92/bl;

    const-string v6, "hub_connector_setup_card_threw"

    invoke-static {v0, v6, v1, v2}, Lf62/dm;->F5(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Lp69/b;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_4

    const/4 v11, 0x1

    :cond_4
    const/16 v44, 0x0

    if-eqz v5, :cond_5

    if-eqz v3, :cond_5

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const-string v1, "hub: DrawsGuidedStepsOffer.now() threw, so this action declares no offer card"

    iget-object v2, v4, Lf62/h3;->BS:Lf4/b5;

    const-string v6, "hub_guided_steps_offer_threw"

    invoke-static {v0, v6, v1, v2}, Lf62/dm;->F5(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Lp69/b;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_5

    const/16 v44, 0x1

    :cond_5
    const/4 v2, 0x0

    if-eqz v3, :cond_8

    invoke-virtual/range {p0 .. p0}, Lf62/dm;->DB()Lf62/jc;

    move-result-object v0

    invoke-static {v0}, Lf60/gz;->J(Lf60/db;)Z

    move-result v0

    if-nez v0, :cond_8

    if-nez p2, :cond_7

    invoke-virtual/range {p0 .. p0}, Lf62/dm;->DB()Lf62/jc;

    move-result-object v0

    invoke-virtual {v0}, Lf62/jc;->FL()Lf62/k0;

    move-result-object v0

    iget-object v1, v0, Lf62/k0;->K:Lf88/f1;

    if-eqz v1, :cond_6

    iget-boolean v1, v1, Lf88/f1;->B:Z

    if-nez v1, :cond_6

    iget-object v0, v0, Lf62/k0;->J:Ljava/lang/String;

    if-nez v0, :cond_7

    :cond_6
    invoke-virtual/range {p0 .. p0}, Lf62/dm;->DB()Lf62/jc;

    move-result-object v0

    invoke-static {v0}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->DG(Lf62/jc;)Z

    move-result v0

    if-eqz v0, :cond_8

    :cond_7
    const/4 v2, 0x1

    :cond_8
    const/4 v14, 0x0

    if-eqz v5, :cond_9

    if-eqz v2, :cond_9

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const-string v1, "hub: DrawsReviewItemCard.now() threw, so this action declares no review item card"

    iget-object v2, v4, Lf62/h3;->BT:Lf4/b5;

    const-string v5, "hub_review_item_card_threw"

    invoke-static {v0, v5, v1, v2}, Lf62/dm;->F5(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Lp69/b;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_9

    const/4 v14, 0x1

    :cond_9
    const/4 v15, 0x0

    if-eqz v3, :cond_a

    iget-boolean v0, v8, Lc61/g1;->KF:Z

    if-eqz v0, :cond_a

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const-string v1, "hub: DrawsMapsFromPlaceIds.now() threw, so this action declares no map from place ids"

    iget-object v2, v4, Lf62/h3;->BV:Le92/bl;

    const-string v3, "hub_map_from_place_ids_threw"

    invoke-static {v0, v3, v1, v2}, Lf62/dm;->F5(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Lp69/b;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_a

    const/4 v15, 0x1

    :cond_a
    iget-boolean v0, v8, Lc61/g1;->LZ:Z

    const/16 v43, 0x0

    if-eqz v0, :cond_b

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const-string v1, "hub: DrawsDashboardCard.now() threw, so this action declares no dashboard card"

    iget-object v2, v4, Lf62/h3;->BW:Le92/bl;

    const-string v3, "hub_dashboard_card_threw"

    invoke-static {v0, v3, v1, v2}, Lf62/dm;->F5(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Lp69/b;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_b

    const/16 v43, 0x1

    :cond_b
    const-string v0, "hub: reading a card\'s flag threw, so this action declares no flagged card"

    iget-object v1, v7, Lf62/dm;->K6:Lf62/cb;

    sget-object v2, Lp52/bc_;->CF:Lp52/bc_;

    const-string v5, "hub_flagged_cards_threw"

    invoke-static {v2, v5, v0, v1}, Lf62/dm;->F5(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Lp69/b;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/Set;

    const-string v0, "hub: reading a card\'s flag threw, so this action asks for no card part by part"

    iget-object v1, v4, Lf62/h3;->C4:Lf11/f;

    invoke-static {v2, v5, v0, v1}, Lf62/dm;->F5(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Lp69/b;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/util/Set;

    sget-object v0, Lf78/r;->B:Lc61/g1;

    iget-boolean v0, v8, Lc61/g1;->L0:Z

    const/16 v20, 0x0

    if-eqz v0, :cond_c

    sget-object v0, Lk16/s;->CG:Lk16/s;

    invoke-interface {v3, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_c

    const/16 v20, 0x1

    :cond_c
    iget-boolean v0, v8, Lc61/g1;->L1:Z

    const/16 v21, 0x0

    if-eqz v0, :cond_d

    sget-object v0, Lk16/s;->CH:Lk16/s;

    invoke-interface {v3, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_d

    const/16 v21, 0x1

    :cond_d
    iget-boolean v0, v8, Lc61/g1;->L2:Z

    const/16 v22, 0x0

    if-eqz v0, :cond_e

    sget-object v0, Lk16/s;->CJ:Lk16/s;

    invoke-interface {v3, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_e

    const/16 v22, 0x1

    :cond_e
    iget-boolean v0, v8, Lc61/g1;->LX:Z

    const/16 v42, 0x0

    if-eqz v0, :cond_f

    sget-object v0, Lk16/s;->CK:Lk16/s;

    invoke-interface {v3, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_f

    const/16 v42, 0x1

    :cond_f
    iget-boolean v0, v8, Lc61/g1;->L3:Z

    const/16 v23, 0x0

    if-eqz v0, :cond_10

    sget-object v0, Lk16/s;->CM:Lk16/s;

    invoke-interface {v3, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_10

    const/16 v23, 0x1

    :cond_10
    iget-boolean v0, v8, Lc61/g1;->L4:Z

    const/16 v24, 0x0

    if-eqz v0, :cond_11

    sget-object v0, Lk16/s;->CL:Lk16/s;

    invoke-interface {v3, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_11

    const/16 v24, 0x1

    :cond_11
    iget-boolean v0, v8, Lc61/g1;->L5:Z

    const/16 v25, 0x0

    if-eqz v0, :cond_12

    sget-object v0, Lk16/s;->CN:Lk16/s;

    invoke-interface {v3, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_12

    const/16 v25, 0x1

    :cond_12
    iget-boolean v0, v8, Lc61/g1;->L6:Z

    const/16 v26, 0x0

    if-eqz v0, :cond_13

    sget-object v0, Lk16/s;->CP:Lk16/s;

    invoke-interface {v3, v0}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_13

    const/16 v26, 0x1

    :cond_13
    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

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

    const/16 v45, 0x0

    const/16 v46, 0x0

    const/16 v47, 0x0

    const/16 v48, 0x0

    const/16 v49, 0x0

    const/16 v50, 0x0

    const/16 v51, 0x0

    const/16 v52, 0x0

    const/16 v53, 0x0

    const v54, -0x40208001

    const v55, -0x1fc00001

    const v56, -0xd000001

    const v57, 0x1fffff

    invoke-static/range {v8 .. v57}, Lc61/g1;->L(Lc61/g1;ZZZZZZZZZZZZZZZZZZZZZZZZZZZZZZZZZZZZZZZZZLc61/zv;Ljava/lang/String;ZLjava/lang/String;IIII)Lc61/g1;

    move-result-object v0

    iget-object v1, v7, Lf62/dm;->KM:Ljava/util/Set;

    check-cast v1, Ljava/lang/Iterable;

    check-cast v4, Ljava/lang/Iterable;

    invoke-static {v1, v4}, Lp52/b2;->C6(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/LinkedHashSet;

    move-result-object v1

    invoke-static {v0, v1}, Lf78/r;->B(Lc61/g1;Ljava/util/Set;)Lc61/g1;

    move-result-object v7

    const/4 v8, 0x0

    const/4 v11, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v42, 0x0

    const/16 v43, 0x0

    const/16 v53, -0x1

    const/16 v54, -0x1

    const v55, -0x20000001

    move/from16 v56, v57

    invoke-static/range {v7 .. v56}, Lc61/g1;->L(Lc61/g1;ZZZZZZZZZZZZZZZZZZZZZZZZZZZZZZZZZZZZZZZZZLc61/zv;Ljava/lang/String;ZLjava/lang/String;IIII)Lc61/g1;

    move-result-object v0

    return-object v0
.end method

.method public static final R(Ljava/lang/Throwable;)Lp78/r;
    .locals 2

    new-instance v0, Lf70/x;

    const/16 v1, 0x17

    invoke-direct {v0, v1}, Lf70/x;-><init>(B)V

    invoke-static {p0, v0}, Lp78/t;->BZ(Ljava/lang/Object;Lp69/g;)Lp78/r;

    move-result-object p0

    const/16 v0, 0x64

    invoke-static {p0, v0}, Lp78/t;->C8(Lp78/r;I)Lp78/r;

    move-result-object v0

    return-object v0
.end method

.method public static S(Lf62/dm;Lc61/ch6;Ld87/s;Lf88/jm;JLf73/p;)Ljava/lang/Object;
    .locals 14

    move-object/from16 v6, p3

    move-object/from16 v8, p2

    move-wide/from16 v11, p4

    move-object/from16 v1, p6

    iget-object v3, v1, Lf73/p;->JX:Ljava/lang/Object;

    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-byte v7, v1, Lf73/p;->JZ:B

    const-string v2, "step_up"

    const-string p5, "action"

    const-string p2, "version"

    sget-object v13, Lp59/b;->CF:Lp59/b;

    if-eqz v7, :cond_2

    iget v10, v1, Lf73/p;->CP:I

    iget-wide v4, v1, Lf73/p;->CN:J

    const/4 v0, 0x1

    if-eq v7, v0, :cond_1

    const/4 v0, 0x2

    if-eq v7, v0, :cond_0

    iget-object v9, v1, Lf73/p;->CL:Lf78/bm;

    iget-object v3, v1, Lf73/p;->CK:Lf78/bm;

    iget-object v7, v1, Lf73/p;->CJ:Lg59/m;

    iget-object v6, v1, Lf73/p;->CH:Lf88/jm;

    iget-object p0, v1, Lf73/p;->CF:Lf62/dm;

    goto/16 :goto_2

    :cond_0
    iget-wide v11, v1, Lf73/p;->CM:J

    iget-object v9, v1, Lf73/p;->CL:Lf78/bm;

    iget-object v3, v1, Lf73/p;->CK:Lf78/bm;

    iget-object v7, v1, Lf73/p;->CJ:Lg59/m;

    iget-object v6, v1, Lf73/p;->CH:Lf88/jm;

    iget-object v8, v1, Lf73/p;->CG:Ld87/s;

    iget-object p0, v1, Lf73/p;->CF:Lf62/dm;

    goto/16 :goto_1

    :cond_1
    iget-wide v11, v1, Lf73/p;->CM:J

    iget-object v7, v1, Lf73/p;->CJ:Lg59/m;

    iget-object v6, v1, Lf73/p;->CH:Lf88/jm;

    iget-object v8, v1, Lf73/p;->CG:Ld87/s;

    iget-object p0, v1, Lf73/p;->CF:Lf62/dm;

    goto :goto_0

    :cond_2
    iget-object p1, p1, Lc61/ch6;->CK:Lc61/h;

    if-eqz p1, :cond_d

    invoke-virtual {p1}, Lc61/h;->N()Lc61/cc0;

    move-result-object v0

    if-eqz v0, :cond_d

    invoke-virtual {v0}, Lc61/cc0;->F()J

    move-result-wide v4

    sget-object v0, Ld87/s;->K0:Ld87/s;

    if-eq v8, v0, :cond_3

    sget-object v0, Ld87/s;->CP:Ld87/s;

    if-eq v8, v0, :cond_3

    sget-object v0, Ld87/s;->JZ:Ld87/s;

    const/4 v10, 0x0

    if-ne v8, v0, :cond_4

    :cond_3
    const/4 v10, 0x1

    :cond_4
    invoke-static {v8}, Lg04/b;->B1(Ljava/lang/Enum;)Lg59/m;

    move-result-object v7

    new-instance v0, Ljava/lang/Long;

    invoke-direct {v0, v4, v5}, Ljava/lang/Long;-><init>(J)V

    new-instance v3, Lg59/b2;

    move-object/from16 v9, p2

    invoke-direct {v3, v9, v0}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    move-object/from16 v0, p5

    invoke-static {v0, v7}, Lg04/b;->BC(Ljava/lang/String;Lg59/m;)Lg59/b2;

    move-result-object p4

    invoke-virtual/range {p3 .. p3}, Lf88/jm;->B40()Lf88/hp;

    move-result-object v0

    invoke-static {v0}, Lg04/b;->B1(Ljava/lang/Enum;)Lg59/m;

    move-result-object v0

    invoke-static {v2, v0}, Lg04/b;->BC(Ljava/lang/String;Lg59/m;)Lg59/b2;

    move-result-object p3

    invoke-virtual {v6}, Lf88/jm;->B39()Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    new-instance v0, Lg59/b2;

    const-string v9, "for_session"

    invoke-direct {v0, v9, p1}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    move-object/from16 v9, p3

    move-object/from16 p1, p4

    filled-new-array {v3, p1, v9, v0}, [Lg59/b2;

    move-result-object v0

    const-string v3, "hub action refused for a step-up"

    invoke-virtual {p0, v3, v0}, Lf62/dm;->F9(Ljava/lang/String;[Lg59/b2;)V

    new-instance v3, Lf36/g9;

    const/4 v0, 0x3

    invoke-direct {v3, p0, v6, v10, v0}, Lf36/g9;-><init>(Ljava/lang/Object;Ljava/lang/Object;ZB)V

    iput-object p0, v1, Lf73/p;->CF:Lf62/dm;

    iput-object v8, v1, Lf73/p;->CG:Ld87/s;

    iput-object v6, v1, Lf73/p;->CH:Lf88/jm;

    iput-object v7, v1, Lf73/p;->CJ:Lg59/m;

    iput-wide v11, v1, Lf73/p;->CM:J

    iput-wide v4, v1, Lf73/p;->CN:J

    iput v10, v1, Lf73/p;->CP:I

    const/4 v0, 0x1

    iput-byte v0, v1, Lf73/p;->JZ:B

    invoke-static {v11, v12, v3, v1}, Lp90/b9;->C1(JLp69/j;Lp58/f;)Ljava/lang/Object;

    move-result-object v3

    if-eq v3, v13, :cond_8

    :goto_0
    check-cast v3, Lf78/bm;

    sget-object v0, Lf78/bm;->CH:Lf78/bm;

    move-object v9, v0

    if-eqz v3, :cond_5

    move-object v9, v3

    :cond_5
    sget-object p1, Ld87/s;->K0:Ld87/s;

    if-ne v8, p1, :cond_6

    if-ne v3, v0, :cond_6

    iget-object v0, p0, Lf62/dm;->LH:Lg04/b2;

    move-object/from16 p3, v0

    new-instance p1, Lf73/k;

    const/4 v0, 0x0

    invoke-direct {p1, p0, v4, v5, v0}, Lf73/k;-><init>(Lf62/dm;JB)V

    iput-object p0, v1, Lf73/p;->CF:Lf62/dm;

    iput-object v8, v1, Lf73/p;->CG:Ld87/s;

    iput-object v6, v1, Lf73/p;->CH:Lf88/jm;

    iput-object v7, v1, Lf73/p;->CJ:Lg59/m;

    iput-object v3, v1, Lf73/p;->CK:Lf78/bm;

    iput-object v9, v1, Lf73/p;->CL:Lf78/bm;

    iput-wide v11, v1, Lf73/p;->CM:J

    iput-wide v4, v1, Lf73/p;->CN:J

    iput v10, v1, Lf73/p;->CP:I

    const/4 v0, 0x2

    iput-byte v0, v1, Lf73/p;->JZ:B

    move-object/from16 v0, p3

    invoke-virtual {v0, p1, v1}, Lg04/b2;->G(Lp69/g;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    if-eq v0, v13, :cond_8

    :cond_6
    :goto_1
    sget-object v0, Ld87/s;->JX:Ld87/s;

    if-eq v8, v0, :cond_7

    sget-object v0, Ld87/s;->CN:Ld87/s;

    if-ne v8, v0, :cond_9

    :cond_7
    sget-object v0, Lf78/bm;->CG:Lf78/bm;

    if-ne v9, v0, :cond_9

    iget-object p1, p0, Lf62/dm;->LH:Lg04/b2;

    new-instance v8, Lf73/k;

    const/4 v0, 0x1

    invoke-direct {v8, p0, v4, v5, v0}, Lf73/k;-><init>(Lf62/dm;JB)V

    iput-object p0, v1, Lf73/p;->CF:Lf62/dm;

    const/4 v0, 0x0

    iput-object v0, v1, Lf73/p;->CG:Ld87/s;

    iput-object v6, v1, Lf73/p;->CH:Lf88/jm;

    iput-object v7, v1, Lf73/p;->CJ:Lg59/m;

    iput-object v3, v1, Lf73/p;->CK:Lf78/bm;

    iput-object v9, v1, Lf73/p;->CL:Lf78/bm;

    iput-wide v11, v1, Lf73/p;->CM:J

    iput-wide v4, v1, Lf73/p;->CN:J

    iput v10, v1, Lf73/p;->CP:I

    const/4 v0, 0x3

    iput-byte v0, v1, Lf73/p;->JZ:B

    invoke-virtual {p1, v8, v1}, Lg04/b2;->G(Lp69/g;Lp58/f;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v13, :cond_9

    :cond_8
    return-object v13

    :cond_9
    :goto_2
    new-instance v0, Ljava/lang/Long;

    invoke-direct {v0, v4, v5}, Ljava/lang/Long;-><init>(J)V

    new-instance v4, Lg59/b2;

    move-object/from16 v1, p2

    invoke-direct {v4, v1, v0}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    move-object/from16 v0, p5

    invoke-static {v0, v7}, Lg04/b;->BC(Ljava/lang/String;Lg59/m;)Lg59/b2;

    move-result-object v5

    invoke-virtual {v6}, Lf88/jm;->B40()Lf88/hp;

    move-result-object v0

    invoke-static {v0}, Lg04/b;->B1(Ljava/lang/Enum;)Lg59/m;

    move-result-object v0

    invoke-static {v2, v0}, Lg04/b;->BC(Ljava/lang/String;Lg59/m;)Lg59/b2;

    move-result-object v6

    if-eqz v3, :cond_a

    invoke-static {v3}, Lg04/b;->B1(Ljava/lang/Enum;)Lg59/m;

    move-result-object v0

    goto :goto_3

    :cond_a
    new-instance v0, Lg59/m;

    const-string v1, "timed_out"

    invoke-direct {v0, v1}, Lg59/m;-><init>(Ljava/lang/String;)V

    :goto_3
    const-string v1, "ended"

    invoke-static {v1, v0}, Lg04/b;->BC(Ljava/lang/String;Lg59/m;)Lg59/b2;

    move-result-object v7

    sget-object v3, Lf78/bm;->CF:Lf78/bm;

    const/4 v0, 0x0

    if-ne v9, v3, :cond_b

    const/4 v0, 0x1

    :cond_b
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    new-instance v1, Lg59/b2;

    const-string v2, "sent_again"

    invoke-direct {v1, v2, v0}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    filled-new-array {v4, v5, v6, v7, v1}, [Lg59/b2;

    move-result-object v0

    const-string v1, "hub action step-up ended"

    invoke-virtual {p0, v1, v0}, Lf62/dm;->F9(Ljava/lang/String;[Lg59/b2;)V

    const/4 v0, 0x0

    if-ne v9, v3, :cond_c

    const/4 v0, 0x1

    :cond_c
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :cond_d
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object v0
.end method

.method public static T(Lf62/dm;Lc61/ch6;Lcom/anthropic/claude/bardhub/BardError$Terminal;Ljava/util/List;Lf73/q;)Ljava/lang/Object;
    .locals 11

    .line 1
    sget-object v5, Lf88/jl;->CH:Lf88/jl;

    .line 2
    .line 3
    iget-object v3, p4, Lf73/q;->JZ:Ljava/lang/Object;

    .line 4
    .line 5
    sget-object v10, Lp59/b;->CF:Lp59/b;

    .line 6
    .line 7
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    .line 8
    .line 9
    .line 10
    iget-byte v0, p4, Lf73/q;->K0:B

    .line 11
    .line 12
    packed-switch v0, :pswitch_data_0

    .line 13
    .line 14
    .line 15
    iget v3, p4, Lf73/q;->JX:I

    .line 16
    .line 17
    goto/16 :goto_a

    .line 18
    .line 19
    :pswitch_0
    iget v9, p4, Lf73/q;->CP:I

    .line 20
    .line 21
    iget-wide v7, p4, Lf73/q;->CN:J

    .line 22
    .line 23
    iget-object p1, p4, Lf73/q;->CG:Lc61/ch6;

    .line 24
    .line 25
    iget-object p0, p4, Lf73/q;->CF:Lf62/dm;

    .line 26
    .line 27
    goto/16 :goto_7

    .line 28
    .line 29
    :pswitch_1
    iget v9, p4, Lf73/q;->CP:I

    .line 30
    .line 31
    iget-wide v7, p4, Lf73/q;->CN:J

    .line 32
    .line 33
    iget-object p1, p4, Lf73/q;->CG:Lc61/ch6;

    .line 34
    .line 35
    iget-object p0, p4, Lf73/q;->CF:Lf62/dm;

    .line 36
    .line 37
    goto/16 :goto_5

    .line 38
    .line 39
    :pswitch_2
    iget v9, p4, Lf73/q;->CP:I

    .line 40
    .line 41
    iget-wide v7, p4, Lf73/q;->CN:J

    .line 42
    .line 43
    iget-object p1, p4, Lf73/q;->CG:Lc61/ch6;

    .line 44
    .line 45
    iget-object p0, p4, Lf73/q;->CF:Lf62/dm;

    .line 46
    .line 47
    goto/16 :goto_4

    .line 48
    .line 49
    :pswitch_3
    iget v9, p4, Lf73/q;->CP:I

    .line 50
    .line 51
    iget-wide v7, p4, Lf73/q;->CN:J

    .line 52
    .line 53
    iget-object p1, p4, Lf73/q;->CG:Lc61/ch6;

    .line 54
    .line 55
    iget-object p0, p4, Lf73/q;->CF:Lf62/dm;

    .line 56
    .line 57
    goto/16 :goto_8

    .line 58
    .line 59
    :pswitch_4
    iget v9, p4, Lf73/q;->CP:I

    .line 60
    .line 61
    iget-wide v7, p4, Lf73/q;->CN:J

    .line 62
    .line 63
    iget-object v3, p4, Lf73/q;->CM:Lf88/jm;

    .line 64
    .line 65
    iget-object v5, p4, Lf73/q;->CL:Lf88/jl;

    .line 66
    .line 67
    iget-object v4, p4, Lf73/q;->CK:Ljava/lang/Long;

    .line 68
    .line 69
    iget-object v2, p4, Lf73/q;->CJ:Ld87/s;

    .line 70
    .line 71
    iget-object p1, p4, Lf73/q;->CG:Lc61/ch6;

    .line 72
    .line 73
    iget-object p0, p4, Lf73/q;->CF:Lf62/dm;

    .line 74
    .line 75
    goto/16 :goto_2

    .line 76
    .line 77
    :pswitch_5
    iget-object v3, p4, Lf73/q;->CM:Lf88/jm;

    .line 78
    .line 79
    iget-object v5, p4, Lf73/q;->CL:Lf88/jl;

    .line 80
    .line 81
    iget-object v4, p4, Lf73/q;->CK:Ljava/lang/Long;

    .line 82
    .line 83
    iget-object v2, p4, Lf73/q;->CJ:Ld87/s;

    .line 84
    .line 85
    iget-object p3, p4, Lf73/q;->CH:Ljava/util/List;

    .line 86
    .line 87
    iget-object p1, p4, Lf73/q;->CG:Lc61/ch6;

    .line 88
    .line 89
    iget-object p0, p4, Lf73/q;->CF:Lf62/dm;

    .line 90
    .line 91
    goto/16 :goto_0

    .line 92
    .line 93
    :pswitch_6
    invoke-static {p0, p1}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->BZ(Lf62/dm;Lc61/ch6;)Ld87/s;

    .line 94
    .line 95
    .line 96
    move-result-object v2

    .line 97
    iget-object v3, p0, Lf62/dm;->L2:Ld87/b4;

    .line 98
    .line 99
    iget-object v0, p1, Lc61/ch6;->CK:Lc61/h;

    .line 100
    .line 101
    const/4 v4, 0x0

    .line 102
    if-eqz v0, :cond_0

    .line 103
    .line 104
    invoke-virtual {v0}, Lc61/h;->N()Lc61/cc0;

    .line 105
    .line 106
    .line 107
    move-result-object v0

    .line 108
    if-eqz v0, :cond_0

    .line 109
    .line 110
    invoke-virtual {v0}, Lc61/cc0;->F()J

    .line 111
    .line 112
    .line 113
    move-result-wide v0

    .line 114
    new-instance v4, Ljava/lang/Long;

    .line 115
    .line 116
    invoke-direct {v4, v0, v1}, Ljava/lang/Long;-><init>(J)V

    .line 117
    .line 118
    .line 119
    :cond_0
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 120
    .line 121
    .line 122
    move-result v0

    .line 123
    const/4 v8, 0x1

    .line 124
    packed-switch v0, :pswitch_data_1

    .line 125
    .line 126
    .line 127
    :pswitch_7
    iget-object v0, p1, Lc61/ch6;->KC:Lc61/br;

    .line 128
    .line 129
    const/4 v1, 0x0

    .line 130
    if-eqz v0, :cond_1

    .line 131
    .line 132
    invoke-virtual {v0}, Lc61/br;->M()Lc61/bk;

    .line 133
    .line 134
    .line 135
    move-result-object v1

    .line 136
    if-nez v1, :cond_1

    .line 137
    .line 138
    invoke-virtual {v0}, Lc61/br;->N()Lc61/bm;

    .line 139
    .line 140
    .line 141
    move-result-object v1

    .line 142
    :cond_1
    if-nez v1, :cond_5

    .line 143
    .line 144
    invoke-static {p1}, Lf08/b;->BQ(Lc61/ch6;)Z

    .line 145
    .line 146
    .line 147
    move-result p1

    .line 148
    if-nez p1, :cond_2

    .line 149
    .line 150
    invoke-static {p2, v5}, Lf04/fs;->BZ(Ljava/lang/Throwable;Lf88/jl;)Lf88/jm;

    .line 151
    .line 152
    .line 153
    move-result-object p2

    .line 154
    if-eqz p2, :cond_2

    .line 155
    .line 156
    invoke-static {p0, v2, v4, p2}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->CJ(Lf62/dm;Ld87/s;Ljava/lang/Long;Lf88/jm;)V

    .line 157
    .line 158
    .line 159
    :cond_2
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 160
    .line 161
    return-object v0

    .line 162
    :pswitch_8
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 163
    .line 164
    return-object v0

    .line 165
    :pswitch_9
    if-eqz v4, :cond_5

    .line 166
    .line 167
    invoke-virtual {v4}, Ljava/lang/Number;->longValue()J

    .line 168
    .line 169
    .line 170
    move-result-wide v0

    .line 171
    invoke-virtual {v3, v0, v1}, Ld87/b4;->Q(J)Ld87/t;

    .line 172
    .line 173
    .line 174
    move-result-object v0

    .line 175
    if-eqz v0, :cond_5

    .line 176
    .line 177
    invoke-virtual {v0}, Ld87/t;->G()Ld87/q;

    .line 178
    .line 179
    .line 180
    move-result-object v0

    .line 181
    if-eqz v0, :cond_5

    .line 182
    .line 183
    invoke-virtual {v0}, Ld87/q;->D()Z

    .line 184
    .line 185
    .line 186
    move-result v0

    .line 187
    if-nez v0, :cond_5

    .line 188
    .line 189
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 190
    .line 191
    return-object v0

    .line 192
    :pswitch_a
    if-eqz v4, :cond_3

    .line 193
    .line 194
    invoke-virtual {v4}, Ljava/lang/Number;->longValue()J

    .line 195
    .line 196
    .line 197
    move-result-wide v0

    .line 198
    invoke-virtual {v3, v0, v1}, Ld87/b4;->Q(J)Ld87/t;

    .line 199
    .line 200
    .line 201
    move-result-object v0

    .line 202
    if-eqz v0, :cond_3

    .line 203
    .line 204
    invoke-virtual {v0}, Ld87/t;->G()Ld87/q;

    .line 205
    .line 206
    .line 207
    move-result-object v0

    .line 208
    if-eqz v0, :cond_3

    .line 209
    .line 210
    invoke-virtual {v0}, Ld87/q;->D()Z

    .line 211
    .line 212
    .line 213
    move-result v0

    .line 214
    if-eq v0, v8, :cond_5

    .line 215
    .line 216
    :cond_3
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 217
    .line 218
    return-object v0

    .line 219
    :pswitch_b
    invoke-static {p2, v5}, Lf04/fs;->BZ(Ljava/lang/Throwable;Lf88/jl;)Lf88/jm;

    .line 220
    .line 221
    .line 222
    move-result-object p2

    .line 223
    if-eqz p2, :cond_4

    .line 224
    .line 225
    invoke-static {p0, v2, v4, p2}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->CJ(Lf62/dm;Ld87/s;Ljava/lang/Long;Lf88/jm;)V

    .line 226
    .line 227
    .line 228
    :cond_4
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 229
    .line 230
    return-object v0

    .line 231
    :pswitch_c
    sget-object v5, Lf88/jl;->CG:Lf88/jl;

    .line 232
    .line 233
    :cond_5
    :pswitch_d
    invoke-static {p2, v5}, Lf04/fs;->BZ(Ljava/lang/Throwable;Lf88/jl;)Lf88/jm;

    .line 234
    .line 235
    .line 236
    move-result-object v3

    .line 237
    if-nez v3, :cond_6

    .line 238
    .line 239
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 240
    .line 241
    return-object v0

    .line 242
    :cond_6
    iget-object v7, p0, Lf62/dm;->LH:Lg04/b2;

    .line 243
    .line 244
    new-instance v6, Lf44/r5;

    .line 245
    .line 246
    const/16 v0, 0x1b

    .line 247
    .line 248
    invoke-direct {v6, p0, p1, v0}, Lf44/r5;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 249
    .line 250
    .line 251
    iput-object p0, p4, Lf73/q;->CF:Lf62/dm;

    .line 252
    .line 253
    iput-object p1, p4, Lf73/q;->CG:Lc61/ch6;

    .line 254
    .line 255
    iput-object p3, p4, Lf73/q;->CH:Ljava/util/List;

    .line 256
    .line 257
    iput-object v2, p4, Lf73/q;->CJ:Ld87/s;

    .line 258
    .line 259
    iput-object v4, p4, Lf73/q;->CK:Ljava/lang/Long;

    .line 260
    .line 261
    iput-object v5, p4, Lf73/q;->CL:Lf88/jl;

    .line 262
    .line 263
    iput-object v3, p4, Lf73/q;->CM:Lf88/jm;

    .line 264
    .line 265
    iput-byte v8, p4, Lf73/q;->K0:B

    .line 266
    .line 267
    invoke-virtual {v7, v6, p4}, Lg04/b2;->G(Lp69/g;Lp58/f;)Ljava/lang/Object;

    .line 268
    .line 269
    .line 270
    move-result-object v0

    .line 271
    if-eq v0, v10, :cond_16

    .line 272
    .line 273
    :goto_0
    sget-object v0, Ld87/s;->K4:Ld87/s;

    .line 274
    .line 275
    const-wide/16 v7, 0x0

    .line 276
    .line 277
    if-ne v2, v0, :cond_7

    .line 278
    .line 279
    invoke-static {p0, v4}, Lf07/b5;->W(Lf62/dm;Ljava/lang/Long;)J

    .line 280
    .line 281
    .line 282
    move-result-wide v7

    .line 283
    :cond_7
    if-ne v2, v0, :cond_8

    .line 284
    .line 285
    const-wide/16 v0, 0x0

    .line 286
    .line 287
    cmp-long v0, v7, v0

    .line 288
    .line 289
    if-gtz v0, :cond_8

    .line 290
    .line 291
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 292
    .line 293
    return-object v0

    .line 294
    :cond_8
    if-eqz p3, :cond_a

    .line 295
    .line 296
    invoke-interface {p3}, Ljava/util/Collection;->isEmpty()Z

    .line 297
    .line 298
    .line 299
    move-result v0

    .line 300
    if-eqz v0, :cond_a

    .line 301
    .line 302
    :cond_9
    const/4 v9, 0x0

    .line 303
    goto :goto_1

    .line 304
    :cond_a
    invoke-interface {p3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 305
    .line 306
    .line 307
    move-result-object p2

    .line 308
    :cond_b
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    .line 309
    .line 310
    .line 311
    move-result v0

    .line 312
    if-eqz v0, :cond_9

    .line 313
    .line 314
    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 315
    .line 316
    .line 317
    move-result-object v0

    .line 318
    check-cast v0, Lcom/anthropic/claude/bardhub/BardError$Terminal;

    .line 319
    .line 320
    invoke-static {v0}, Lf04/fs;->C0(Ljava/lang/Throwable;)Lf88/hp;

    .line 321
    .line 322
    .line 323
    move-result-object v0

    .line 324
    invoke-virtual {v3}, Lf88/jm;->B40()Lf88/hp;

    .line 325
    .line 326
    .line 327
    move-result-object v1

    .line 328
    const/4 v9, 0x1

    .line 329
    if-ne v0, v1, :cond_b

    .line 330
    .line 331
    :goto_1
    if-eqz v9, :cond_c

    .line 332
    .line 333
    sget-object v0, Ld87/s;->K0:Ld87/s;

    .line 334
    .line 335
    if-ne v2, v0, :cond_c

    .line 336
    .line 337
    if-eqz v4, :cond_c

    .line 338
    .line 339
    iget-object p2, p0, Lf62/dm;->LH:Lg04/b2;

    .line 340
    .line 341
    new-instance v6, Lf44/r5;

    .line 342
    .line 343
    const/16 v0, 0x1c

    .line 344
    .line 345
    invoke-direct {v6, p0, v4, v0}, Lf44/r5;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 346
    .line 347
    .line 348
    iput-object p0, p4, Lf73/q;->CF:Lf62/dm;

    .line 349
    .line 350
    iput-object p1, p4, Lf73/q;->CG:Lc61/ch6;

    .line 351
    .line 352
    const/4 v0, 0x0

    .line 353
    iput-object v0, p4, Lf73/q;->CH:Ljava/util/List;

    .line 354
    .line 355
    iput-object v2, p4, Lf73/q;->CJ:Ld87/s;

    .line 356
    .line 357
    iput-object v4, p4, Lf73/q;->CK:Ljava/lang/Long;

    .line 358
    .line 359
    iput-object v5, p4, Lf73/q;->CL:Lf88/jl;

    .line 360
    .line 361
    iput-object v3, p4, Lf73/q;->CM:Lf88/jm;

    .line 362
    .line 363
    iput-wide v7, p4, Lf73/q;->CN:J

    .line 364
    .line 365
    iput v9, p4, Lf73/q;->CP:I

    .line 366
    .line 367
    const/4 v0, 0x2

    .line 368
    iput-byte v0, p4, Lf73/q;->K0:B

    .line 369
    .line 370
    invoke-virtual {p2, v6, p4}, Lg04/b2;->G(Lp69/g;Lp58/f;)Ljava/lang/Object;

    .line 371
    .line 372
    .line 373
    move-result-object v0

    .line 374
    if-eq v0, v10, :cond_16

    .line 375
    .line 376
    :cond_c
    :goto_2
    if-nez v9, :cond_13

    .line 377
    .line 378
    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    .line 379
    .line 380
    .line 381
    move-result v0

    .line 382
    const/4 v1, 0x1

    .line 383
    const/4 v6, 0x0

    .line 384
    if-eq v0, v1, :cond_12

    .line 385
    .line 386
    const/4 v1, 0x2

    .line 387
    if-eq v0, v1, :cond_e

    .line 388
    .line 389
    :cond_d
    :goto_3
    const/4 v0, 0x0

    .line 390
    goto/16 :goto_9

    .line 391
    .line 392
    :cond_e
    sget-object v5, Ld87/s;->K0:Ld87/s;

    .line 393
    .line 394
    move-object v0, p0

    .line 395
    move-object v1, p1

    .line 396
    if-ne v2, v5, :cond_10

    .line 397
    .line 398
    invoke-virtual {p0}, Lf62/dm;->DD()Z

    .line 399
    .line 400
    .line 401
    move-result v5

    .line 402
    if-eqz v5, :cond_f

    .line 403
    .line 404
    iput-object p0, p4, Lf73/q;->CF:Lf62/dm;

    .line 405
    .line 406
    iput-object p1, p4, Lf73/q;->CG:Lc61/ch6;

    .line 407
    .line 408
    iput-object v6, p4, Lf73/q;->CH:Ljava/util/List;

    .line 409
    .line 410
    iput-object v6, p4, Lf73/q;->CJ:Ld87/s;

    .line 411
    .line 412
    iput-object v6, p4, Lf73/q;->CK:Ljava/lang/Long;

    .line 413
    .line 414
    iput-object v6, p4, Lf73/q;->CL:Lf88/jl;

    .line 415
    .line 416
    iput-object v6, p4, Lf73/q;->CM:Lf88/jm;

    .line 417
    .line 418
    iput-wide v7, p4, Lf73/q;->CN:J

    .line 419
    .line 420
    iput v9, p4, Lf73/q;->CP:I

    .line 421
    .line 422
    const/4 v4, 0x4

    .line 423
    iput-byte v4, p4, Lf73/q;->K0:B

    .line 424
    .line 425
    invoke-static {p0}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->BG(Lf62/dm;)J

    .line 426
    .line 427
    .line 428
    move-result-wide v4

    .line 429
    new-instance v6, Lf73/p;

    .line 430
    .line 431
    invoke-direct {v6, p4}, Lf73/p;-><init>(Lp58/f;)V

    .line 432
    .line 433
    .line 434
    invoke-static/range {v0 .. v6}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->S(Lf62/dm;Lc61/ch6;Ld87/s;Lf88/jm;JLf73/p;)Ljava/lang/Object;

    .line 435
    .line 436
    .line 437
    move-result-object v3

    .line 438
    if-eq v3, v10, :cond_16

    .line 439
    .line 440
    :goto_4
    check-cast v3, Ljava/lang/Boolean;

    .line 441
    .line 442
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 443
    .line 444
    .line 445
    move-result v0

    .line 446
    goto/16 :goto_9

    .line 447
    .line 448
    :cond_f
    invoke-static {p0, v2, v4, v3}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->CJ(Lf62/dm;Ld87/s;Ljava/lang/Long;Lf88/jm;)V

    .line 449
    .line 450
    .line 451
    goto :goto_3

    .line 452
    :cond_10
    sget-object v4, Ld87/s;->K4:Ld87/s;

    .line 453
    .line 454
    if-ne v2, v4, :cond_11

    .line 455
    .line 456
    invoke-virtual {p0}, Lf62/dm;->DD()Z

    .line 457
    .line 458
    .line 459
    move-result v4

    .line 460
    if-eqz v4, :cond_d

    .line 461
    .line 462
    iput-object p0, p4, Lf73/q;->CF:Lf62/dm;

    .line 463
    .line 464
    iput-object p1, p4, Lf73/q;->CG:Lc61/ch6;

    .line 465
    .line 466
    iput-object v6, p4, Lf73/q;->CH:Ljava/util/List;

    .line 467
    .line 468
    iput-object v6, p4, Lf73/q;->CJ:Ld87/s;

    .line 469
    .line 470
    iput-object v6, p4, Lf73/q;->CK:Ljava/lang/Long;

    .line 471
    .line 472
    iput-object v6, p4, Lf73/q;->CL:Lf88/jl;

    .line 473
    .line 474
    iput-object v6, p4, Lf73/q;->CM:Lf88/jm;

    .line 475
    .line 476
    iput-wide v7, p4, Lf73/q;->CN:J

    .line 477
    .line 478
    iput v9, p4, Lf73/q;->CP:I

    .line 479
    .line 480
    const/4 v4, 0x5

    .line 481
    iput-byte v4, p4, Lf73/q;->K0:B

    .line 482
    .line 483
    new-instance v6, Lf73/p;

    .line 484
    .line 485
    invoke-direct {v6, p4}, Lf73/p;-><init>(Lp58/f;)V

    .line 486
    .line 487
    .line 488
    move-wide v4, v7

    .line 489
    invoke-static/range {v0 .. v6}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->S(Lf62/dm;Lc61/ch6;Ld87/s;Lf88/jm;JLf73/p;)Ljava/lang/Object;

    .line 490
    .line 491
    .line 492
    move-result-object v3

    .line 493
    if-eq v3, v10, :cond_16

    .line 494
    .line 495
    :goto_5
    check-cast v3, Ljava/lang/Boolean;

    .line 496
    .line 497
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 498
    .line 499
    .line 500
    move-result v0

    .line 501
    if-eqz v0, :cond_d

    .line 502
    .line 503
    :goto_6
    const/4 v0, 0x1

    .line 504
    goto :goto_9

    .line 505
    :cond_11
    invoke-virtual {p0}, Lf62/dm;->DD()Z

    .line 506
    .line 507
    .line 508
    move-result v4

    .line 509
    if-eqz v4, :cond_d

    .line 510
    .line 511
    iput-object p0, p4, Lf73/q;->CF:Lf62/dm;

    .line 512
    .line 513
    iput-object p1, p4, Lf73/q;->CG:Lc61/ch6;

    .line 514
    .line 515
    iput-object v6, p4, Lf73/q;->CH:Ljava/util/List;

    .line 516
    .line 517
    iput-object v6, p4, Lf73/q;->CJ:Ld87/s;

    .line 518
    .line 519
    iput-object v6, p4, Lf73/q;->CK:Ljava/lang/Long;

    .line 520
    .line 521
    iput-object v6, p4, Lf73/q;->CL:Lf88/jl;

    .line 522
    .line 523
    iput-object v6, p4, Lf73/q;->CM:Lf88/jm;

    .line 524
    .line 525
    iput-wide v7, p4, Lf73/q;->CN:J

    .line 526
    .line 527
    iput v9, p4, Lf73/q;->CP:I

    .line 528
    .line 529
    const/4 v4, 0x6

    .line 530
    iput-byte v4, p4, Lf73/q;->K0:B

    .line 531
    .line 532
    invoke-static {p0}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->BG(Lf62/dm;)J

    .line 533
    .line 534
    .line 535
    move-result-wide v4

    .line 536
    new-instance v6, Lf73/p;

    .line 537
    .line 538
    invoke-direct {v6, p4}, Lf73/p;-><init>(Lp58/f;)V

    .line 539
    .line 540
    .line 541
    invoke-static/range {v0 .. v6}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->S(Lf62/dm;Lc61/ch6;Ld87/s;Lf88/jm;JLf73/p;)Ljava/lang/Object;

    .line 542
    .line 543
    .line 544
    move-result-object v3

    .line 545
    if-eq v3, v10, :cond_16

    .line 546
    .line 547
    :goto_7
    check-cast v3, Ljava/lang/Boolean;

    .line 548
    .line 549
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 550
    .line 551
    .line 552
    move-result v0

    .line 553
    if-eqz v0, :cond_d

    .line 554
    .line 555
    goto :goto_6

    .line 556
    :cond_12
    iget-object v0, p0, Lf62/dm;->CJ:Lf62/h3;

    .line 557
    .line 558
    iget-object v0, v0, Lf62/h3;->W:Lf11/f;

    .line 559
    .line 560
    invoke-virtual {v0}, Lf11/f;->invoke()Ljava/lang/Object;

    .line 561
    .line 562
    .line 563
    move-result-object v0

    .line 564
    check-cast v0, Ljava/lang/Boolean;

    .line 565
    .line 566
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 567
    .line 568
    .line 569
    move-result v0

    .line 570
    if-eqz v0, :cond_d

    .line 571
    .line 572
    iput-object p0, p4, Lf73/q;->CF:Lf62/dm;

    .line 573
    .line 574
    iput-object p1, p4, Lf73/q;->CG:Lc61/ch6;

    .line 575
    .line 576
    iput-object v6, p4, Lf73/q;->CH:Ljava/util/List;

    .line 577
    .line 578
    iput-object v6, p4, Lf73/q;->CJ:Ld87/s;

    .line 579
    .line 580
    iput-object v6, p4, Lf73/q;->CK:Ljava/lang/Long;

    .line 581
    .line 582
    iput-object v6, p4, Lf73/q;->CL:Lf88/jl;

    .line 583
    .line 584
    iput-object v6, p4, Lf73/q;->CM:Lf88/jm;

    .line 585
    .line 586
    iput-wide v7, p4, Lf73/q;->CN:J

    .line 587
    .line 588
    iput v9, p4, Lf73/q;->CP:I

    .line 589
    .line 590
    const/4 v0, 0x3

    .line 591
    iput-byte v0, p4, Lf73/q;->K0:B

    .line 592
    .line 593
    new-instance v0, Lf73/r;

    .line 594
    .line 595
    invoke-direct {v0, p4}, Lf73/r;-><init>(Lp58/f;)V

    .line 596
    .line 597
    .line 598
    invoke-static {p0, p1, v3, v0}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->V(Lf62/dm;Lc61/ch6;Lf88/jm;Lf73/r;)Ljava/lang/Object;

    .line 599
    .line 600
    .line 601
    move-result-object v3

    .line 602
    if-eq v3, v10, :cond_16

    .line 603
    .line 604
    :goto_8
    check-cast v3, Ljava/lang/Boolean;

    .line 605
    .line 606
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 607
    .line 608
    .line 609
    move-result v0

    .line 610
    if-eqz v0, :cond_d

    .line 611
    .line 612
    goto :goto_6

    .line 613
    :goto_9
    const/4 v3, 0x1

    .line 614
    if-nez v0, :cond_14

    .line 615
    .line 616
    :cond_13
    const/4 v3, 0x0

    .line 617
    :cond_14
    if-eqz v3, :cond_15

    .line 618
    .line 619
    iget-object v0, p0, Lf62/dm;->CJ:Lf62/h3;

    .line 620
    .line 621
    iget-object v0, v0, Lf62/h3;->T:Li17/h;

    .line 622
    .line 623
    iget-object v1, v0, Li17/h;->B:Lh42/n;

    .line 624
    .line 625
    invoke-virtual {v1}, Lh42/n;->invoke()Ljava/lang/Object;

    .line 626
    .line 627
    .line 628
    move-result-object v1

    .line 629
    check-cast v1, Ljava/lang/Long;

    .line 630
    .line 631
    iput-object v1, v0, Li17/h;->C:Ljava/lang/Long;

    .line 632
    .line 633
    :cond_15
    iget-object v5, p0, Lf62/dm;->LH:Lg04/b2;

    .line 634
    .line 635
    new-instance v4, Lf44/q2;

    .line 636
    .line 637
    const/4 v0, 0x3

    .line 638
    invoke-direct {v4, v3, p0, p1, v0}, Lf44/q2;-><init>(ZLjava/lang/Object;Ljava/lang/Object;B)V

    .line 639
    .line 640
    .line 641
    const/4 v6, 0x0

    .line 642
    iput-object v6, p4, Lf73/q;->CF:Lf62/dm;

    .line 643
    .line 644
    iput-object v6, p4, Lf73/q;->CG:Lc61/ch6;

    .line 645
    .line 646
    iput-object v6, p4, Lf73/q;->CH:Ljava/util/List;

    .line 647
    .line 648
    iput-object v6, p4, Lf73/q;->CJ:Ld87/s;

    .line 649
    .line 650
    iput-object v6, p4, Lf73/q;->CK:Ljava/lang/Long;

    .line 651
    .line 652
    iput-object v6, p4, Lf73/q;->CL:Lf88/jl;

    .line 653
    .line 654
    iput-object v6, p4, Lf73/q;->CM:Lf88/jm;

    .line 655
    .line 656
    iput-wide v7, p4, Lf73/q;->CN:J

    .line 657
    .line 658
    iput v9, p4, Lf73/q;->CP:I

    .line 659
    .line 660
    iput v3, p4, Lf73/q;->JX:I

    .line 661
    .line 662
    const/4 v0, 0x7

    .line 663
    iput-byte v0, p4, Lf73/q;->K0:B

    .line 664
    .line 665
    invoke-virtual {v5, v4, p4}, Lg04/b2;->G(Lp69/g;Lp58/f;)Ljava/lang/Object;

    .line 666
    .line 667
    .line 668
    move-result-object p4

    .line 669
    if-ne p4, v10, :cond_17

    .line 670
    .line 671
    :cond_16
    return-object v10

    .line 672
    :cond_17
    :goto_a
    const/4 v0, 0x1

    .line 673
    if-nez v3, :cond_18

    .line 674
    .line 675
    const/4 v0, 0x0

    .line 676
    :cond_18
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 677
    .line 678
    .line 679
    move-result-object v0

    .line 680
    return-object v0

    .line 681
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    .line 682
    .line 683
    .line 684
    .line 685
    .line 686
    .line 687
    .line 688
    .line 689
    .line 690
    .line 691
    .line 692
    .line 693
    .line 694
    .line 695
    .line 696
    .line 697
    .line 698
    .line 699
    :pswitch_data_1
    .packed-switch 0x0
        :pswitch_c
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_8
        :pswitch_8
        :pswitch_d
        :pswitch_7
        :pswitch_d
        :pswitch_7
        :pswitch_d
        :pswitch_d
        :pswitch_7
        :pswitch_7
        :pswitch_8
        :pswitch_8
        :pswitch_a
    .end packed-switch
.end method

.method public static V(Lf62/dm;Lc61/ch6;Lf88/jm;Lf73/r;)Ljava/lang/Object;
    .locals 12

    move-object v5, p3

    iget-object v6, v5, Lf73/r;->CK:Ljava/lang/Object;

    iget-byte v0, v5, Lf73/r;->CL:B

    const-string v7, "step_up"

    const-string p3, "version"

    sget-object v11, Lp59/b;->CF:Lp59/b;

    const/4 v3, 0x1

    const/4 v4, 0x3

    packed-switch v0, :pswitch_data_0

    iget-wide v8, v5, Lf73/r;->CJ:J

    iget-object p2, v5, Lf73/r;->CN:Ljava/lang/Object;

    check-cast p2, Lf88/jm;

    iget-object p0, v5, Lf73/r;->CM:Ljava/lang/Object;

    check-cast p0, Lf62/dm;

    :try_start_0
    invoke-static {v6}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto/16 :goto_5

    :catchall_0
    move-exception p3

    goto/16 :goto_a

    :pswitch_0
    iget p1, v5, Lf73/r;->CG:I

    iget-boolean v10, v5, Lf73/r;->CH:Z

    iget-wide v8, v5, Lf73/r;->CJ:J

    iget-object p2, v5, Lf73/r;->CN:Ljava/lang/Object;

    check-cast p2, Lf88/jm;

    iget-object p0, v5, Lf73/r;->CM:Ljava/lang/Object;

    check-cast p0, Lf62/dm;

    :try_start_1
    invoke-static {v6}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto/16 :goto_4

    :catchall_1
    move-exception p3

    goto/16 :goto_a

    :pswitch_1
    iget p1, v5, Lf73/r;->CG:I

    iget-boolean v10, v5, Lf73/r;->CH:Z

    iget-wide v8, v5, Lf73/r;->CJ:J

    iget-object p2, v5, Lf73/r;->CN:Ljava/lang/Object;

    check-cast p2, Lf88/jm;

    iget-object p0, v5, Lf73/r;->CM:Ljava/lang/Object;

    check-cast p0, Lf62/dm;

    :try_start_2
    invoke-static {v6}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    goto/16 :goto_3

    :pswitch_2
    iget-wide v8, v5, Lf73/r;->CJ:J

    iget-object p2, v5, Lf73/r;->CN:Ljava/lang/Object;

    check-cast p2, Lf88/jm;

    iget-object p0, v5, Lf73/r;->CM:Ljava/lang/Object;

    check-cast p0, Lf62/dm;

    :try_start_3
    invoke-static {v6}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    goto/16 :goto_8

    :pswitch_3
    iget-wide v8, v5, Lf73/r;->CJ:J

    iget-object p2, v5, Lf73/r;->CN:Ljava/lang/Object;

    check-cast p2, Lf88/jm;

    iget-object p0, v5, Lf73/r;->CM:Ljava/lang/Object;

    check-cast p0, Lf62/dm;

    :try_start_4
    invoke-static {v6}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    goto/16 :goto_6

    :pswitch_4
    iget-boolean v10, v5, Lf73/r;->CH:Z

    iget-wide v8, v5, Lf73/r;->CJ:J

    iget-object p2, v5, Lf73/r;->CN:Ljava/lang/Object;

    check-cast p2, Lf88/jm;

    iget-object p0, v5, Lf73/r;->CM:Ljava/lang/Object;

    check-cast p0, Lf62/dm;

    :try_start_5
    invoke-static {v6}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    goto/16 :goto_1

    :catchall_2
    move-exception p3

    goto/16 :goto_a

    :pswitch_5
    iget-wide v8, v5, Lf73/r;->CJ:J

    iget-object p2, v5, Lf73/r;->CN:Ljava/lang/Object;

    check-cast p2, Lf88/jm;

    iget-object p0, v5, Lf73/r;->CM:Ljava/lang/Object;

    check-cast p0, Lf62/dm;

    invoke-static {v6}, Lp51/j;->F(Ljava/lang/Object;)V

    goto :goto_0

    :pswitch_6
    invoke-static {v6}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-object p1, p1, Lc61/ch6;->CK:Lc61/h;

    if-eqz p1, :cond_c

    invoke-virtual {p1}, Lc61/h;->N()Lc61/cc0;

    move-result-object v0

    if-eqz v0, :cond_c

    invoke-virtual {v0}, Lc61/cc0;->F()J

    move-result-wide v8

    iget-object v0, p0, Lf62/dm;->L2:Ld87/b4;

    invoke-virtual {v0, v8, v9}, Ld87/b4;->Q(J)Ld87/t;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ld87/t;->R()Ljava/lang/Long;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v8

    :cond_0
    iget-object v6, p0, Lf62/dm;->LH:Lg04/b2;

    new-instance v0, Lf73/k;

    const/4 v1, 0x2

    invoke-direct {v0, p0, v8, v9, v1}, Lf73/k;-><init>(Lf62/dm;JB)V

    iput-object p0, v5, Lf73/r;->CM:Ljava/lang/Object;

    iput-object p2, v5, Lf73/r;->CN:Ljava/lang/Object;

    iput-wide v8, v5, Lf73/r;->CJ:J

    iput-byte v3, v5, Lf73/r;->CL:B

    invoke-virtual {v6, v0, v5}, Lg04/b2;->J(Lp69/g;Lp58/f;)Ljava/lang/Object;

    move-result-object v6

    if-eq v6, v11, :cond_9

    :goto_0
    check-cast v6, Ljava/lang/Boolean;

    if-eqz v6, :cond_b

    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v10

    if-eqz v10, :cond_1

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object v0

    :cond_1
    new-instance v0, Ljava/lang/Long;

    invoke-direct {v0, v8, v9}, Ljava/lang/Long;-><init>(J)V

    new-instance v6, Lg59/b2;

    move-object v1, p3

    invoke-direct {v6, v1, v0}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p2}, Lf88/jm;->B40()Lf88/hp;

    move-result-object v0

    invoke-static {v0}, Lg04/b;->B1(Ljava/lang/Enum;)Lg59/m;

    move-result-object v0

    invoke-static {v7, v0}, Lg04/b;->BC(Ljava/lang/String;Lg59/m;)Lg59/b2;

    move-result-object v0

    invoke-virtual {p2}, Lf88/jm;->B39()Z

    move-result v1

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    new-instance v2, Lg59/b2;

    const-string p1, "for_session"

    invoke-direct {v2, p1, v1}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    filled-new-array {v6, v0, v2}, [Lg59/b2;

    move-result-object v0

    const-string v1, "hub send refused for a step-up"

    invoke-virtual {p0, v1, v0}, Lf62/dm;->F9(Ljava/lang/String;[Lg59/b2;)V

    :try_start_6
    iget-object v0, p0, Lf62/dm;->CN:Lb64/q;

    iget-object v0, v0, Lb64/q;->CH:Ljava/lang/Object;

    check-cast v0, Lf75/q;

    invoke-virtual {v0}, Lf75/q;->BF()Z

    move-result v0

    if-eqz v0, :cond_3

    iget-boolean v0, p0, Lf62/dm;->KQ:Z

    if-eqz v0, :cond_3

    iget-object p1, p0, Lf62/dm;->LH:Lg04/b2;

    new-instance v6, Lf73/k;

    invoke-direct {v6, p0, v8, v9, v4}, Lf73/k;-><init>(Lf62/dm;JB)V

    iput-object p0, v5, Lf73/r;->CM:Ljava/lang/Object;

    iput-object p2, v5, Lf73/r;->CN:Ljava/lang/Object;

    iput-wide v8, v5, Lf73/r;->CJ:J

    iput-boolean v10, v5, Lf73/r;->CH:Z

    const/4 v0, 0x2

    iput-byte v0, v5, Lf73/r;->CL:B

    invoke-virtual {p1, v6, v5}, Lg04/b2;->J(Lp69/g;Lp58/f;)Ljava/lang/Object;

    move-result-object v6
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    if-eq v6, v11, :cond_9

    :goto_1
    :try_start_7
    check-cast v6, Ljava/lang/Boolean;

    const/4 v0, 0x0

    if-eqz v6, :cond_2

    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    :cond_2
    const/4 p1, 0x1

    if-eqz v0, :cond_3

    goto :goto_2

    :catchall_3
    move-exception p3

    goto/16 :goto_a

    :cond_3
    const/4 p1, 0x0

    :goto_2
    :try_start_8
    invoke-virtual {p2}, Lf88/jm;->B40()Lf88/hp;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    if-eq v0, v3, :cond_7

    iget-object v6, p0, Lf62/dm;->K3:Lf78/b2;

    iput-object p0, v5, Lf73/r;->CM:Ljava/lang/Object;

    iput-object p2, v5, Lf73/r;->CN:Ljava/lang/Object;

    iput-wide v8, v5, Lf73/r;->CJ:J

    iput-boolean v10, v5, Lf73/r;->CH:Z

    iput p1, v5, Lf73/r;->CG:I

    const/4 v0, 0x5

    iput-byte v0, v5, Lf73/r;->CL:B

    invoke-interface {v6, p2, v5}, Lf78/b2;->B(Lf88/jm;Lp58/f;)Ljava/lang/Object;

    move-result-object v6
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_7

    if-eq v6, v11, :cond_9

    :goto_3
    :try_start_9
    check-cast v6, Lf78/b1;

    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    if-eqz v0, :cond_6

    if-eq v0, v3, :cond_5

    :cond_4
    const/4 v3, 0x0

    goto/16 :goto_9

    :cond_5
    iput-object p0, v5, Lf73/r;->CM:Ljava/lang/Object;

    iput-object p2, v5, Lf73/r;->CN:Ljava/lang/Object;

    iput-wide v8, v5, Lf73/r;->CJ:J

    iput-boolean v10, v5, Lf73/r;->CH:Z

    iput p1, v5, Lf73/r;->CG:I

    const/4 v0, 0x6

    iput-byte v0, v5, Lf73/r;->CL:B
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_6

    move-object v0, p0

    move-wide v1, v8

    const-wide/16 v3, 0x0

    const/16 v6, 0xc

    :try_start_a
    invoke-static/range {v0 .. v6}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->N(Lf62/dm;JJLp58/f;I)Ljava/lang/Object;

    move-result-object v6
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    if-eq v6, v11, :cond_9

    :goto_4
    :try_start_b
    check-cast v6, Ljava/lang/Boolean;

    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_4

    iget-object v3, p0, Lf62/dm;->K3:Lf78/b2;

    iput-object p0, v5, Lf73/r;->CM:Ljava/lang/Object;

    iput-object p2, v5, Lf73/r;->CN:Ljava/lang/Object;

    iput-wide v8, v5, Lf73/r;->CJ:J

    iput-boolean v10, v5, Lf73/r;->CH:Z

    iput p1, v5, Lf73/r;->CG:I

    const/4 v0, 0x7

    iput-byte v0, v5, Lf73/r;->CL:B

    invoke-interface {v3, p2, v5}, Lf78/b2;->B(Lf88/jm;Lp58/f;)Ljava/lang/Object;

    move-result-object v6
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_4

    if-eq v6, v11, :cond_9

    :goto_5
    :try_start_c
    sget-object v0, Lf78/b1;->CF:Lf78/b1;
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_0

    if-ne v6, v0, :cond_4

    :cond_6
    const/4 v3, 0x1

    goto :goto_9

    :catchall_4
    move-exception p3

    goto :goto_a

    :catchall_5
    move-exception p3

    goto :goto_a

    :catchall_6
    move-exception p3

    goto :goto_a

    :catchall_7
    move-exception p3

    goto :goto_a

    :cond_7
    if-eqz p1, :cond_8

    :try_start_d
    iput-object p0, v5, Lf73/r;->CM:Ljava/lang/Object;

    iput-object p2, v5, Lf73/r;->CN:Ljava/lang/Object;

    iput-wide v8, v5, Lf73/r;->CJ:J

    iput-boolean v10, v5, Lf73/r;->CH:Z

    iput p1, v5, Lf73/r;->CG:I

    iput-byte v4, v5, Lf73/r;->CL:B

    new-instance v0, Lf73/t;

    invoke-direct {v0, v5}, Lf73/t;-><init>(Lp58/f;)V

    invoke-static {p0, v8, v9, p2, v0}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->CH(Lf62/dm;JLf88/jm;Lf73/t;)Ljava/lang/Object;

    move-result-object v6
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_7

    if-eq v6, v11, :cond_9

    :goto_6
    :try_start_e
    check-cast v6, Ljava/lang/Boolean;

    :goto_7
    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_0

    goto :goto_9

    :cond_8
    :try_start_f
    iput-object p0, v5, Lf73/r;->CM:Ljava/lang/Object;

    iput-object p2, v5, Lf73/r;->CN:Ljava/lang/Object;

    iput-wide v8, v5, Lf73/r;->CJ:J

    iput-boolean v10, v5, Lf73/r;->CH:Z

    iput p1, v5, Lf73/r;->CG:I

    const/4 v0, 0x4

    iput-byte v0, v5, Lf73/r;->CL:B
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_7

    move-object v0, p0

    move-wide v1, v8

    const-wide/16 v3, 0x0

    const/16 v6, 0xe

    :try_start_10
    invoke-static/range {v0 .. v6}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->N(Lf62/dm;JJLp58/f;I)Ljava/lang/Object;

    move-result-object v6
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_5

    if-ne v6, v11, :cond_a

    :cond_9
    return-object v11

    :cond_a
    :goto_8
    :try_start_11
    check-cast v6, Ljava/lang/Boolean;
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_0

    goto :goto_7

    :goto_9
    iget-object v0, p0, Lf62/dm;->LH:Lg04/b2;

    new-instance v1, Lf73/k;

    const/4 v2, 0x4

    invoke-direct {v1, p0, v8, v9, v2}, Lf73/k;-><init>(Lf62/dm;JB)V

    invoke-virtual {v0, v1}, Lg04/b2;->C(Lp69/g;)Lp90/cx;

    new-instance v0, Ljava/lang/Long;

    invoke-direct {v0, v8, v9}, Ljava/lang/Long;-><init>(J)V

    new-instance v4, Lg59/b2;

    move-object v1, p3

    invoke-direct {v4, v1, v0}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p2}, Lf88/jm;->B40()Lf88/hp;

    move-result-object v0

    invoke-static {v0}, Lg04/b;->B1(Ljava/lang/Enum;)Lg59/m;

    move-result-object v0

    invoke-static {v7, v0}, Lg04/b;->BC(Ljava/lang/String;Lg59/m;)Lg59/b2;

    move-result-object v0

    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    new-instance v2, Lg59/b2;

    const-string v5, "done"

    invoke-direct {v2, v5, v1}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    filled-new-array {v4, v0, v2}, [Lg59/b2;

    move-result-object v0

    const-string v1, "hub send step-up ended"

    invoke-virtual {p0, v1, v0}, Lf62/dm;->F9(Ljava/lang/String;[Lg59/b2;)V

    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0

    :goto_a
    iget-object v0, p0, Lf62/dm;->LH:Lg04/b2;

    new-instance v1, Lf73/k;

    const/4 v2, 0x4

    invoke-direct {v1, p0, v8, v9, v2}, Lf73/k;-><init>(Lf62/dm;JB)V

    invoke-virtual {v0, v1}, Lg04/b2;->C(Lp69/g;)Lp90/cx;

    throw p3

    :cond_b
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object v0

    :cond_c
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static final W(Lf62/dm;Lf62/jc;Ljava/util/Collection;)V
    .locals 17

    .line 1
    invoke-static/range {p0 .. p1}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->CG(Lf62/dm;Lf62/jc;)Ljava/util/ArrayList;

    .line 2
    .line 3
    .line 4
    move-result-object v8

    .line 5
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    .line 6
    .line 7
    .line 8
    move-result v14

    .line 9
    const/4 v6, 0x0

    .line 10
    :cond_0
    :goto_0
    if-ge v6, v14, :cond_a

    .line 11
    .line 12
    invoke-virtual {v8, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    add-int/lit8 v6, v6, 0x1

    .line 17
    .line 18
    check-cast v0, Lp51/k;

    .line 19
    .line 20
    iget-object v3, v0, Lp51/k;->CF:Ljava/lang/Object;

    .line 21
    .line 22
    check-cast v3, Lf88/kt;

    .line 23
    .line 24
    iget-object v0, v3, Lf88/kt;->CK:Ljava/lang/Long;

    .line 25
    .line 26
    iget-object v9, v3, Lf88/kt;->CG:Lf88/k3;

    .line 27
    .line 28
    if-eqz v0, :cond_0

    .line 29
    .line 30
    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    .line 31
    .line 32
    .line 33
    move-result-wide v10

    .line 34
    iget-object v0, v3, Lf88/kt;->KB:Lf88/m0;

    .line 35
    .line 36
    invoke-interface {v0}, Lf88/m0;->isOpen()Z

    .line 37
    .line 38
    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_0

    .line 41
    .line 42
    move-object/from16 v2, p0

    .line 43
    .line 44
    invoke-static {v2, v10, v11}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->BV(Lf62/dm;J)Z

    .line 45
    .line 46
    .line 47
    move-result v0

    .line 48
    if-eqz v0, :cond_0

    .line 49
    .line 50
    iget-object v7, v9, Lf88/k3;->B:Ljava/lang/String;

    .line 51
    .line 52
    move-object/from16 v15, p1

    .line 53
    .line 54
    iget-object v0, v15, Lf62/jc;->B:Lg04/f;

    .line 55
    .line 56
    invoke-virtual {v0}, Lg04/f;->BC()Lp83/l;

    .line 57
    .line 58
    .line 59
    move-result-object v0

    .line 60
    invoke-static {v0, v7}, Ld98/fq;->H(Lp83/l;Ljava/lang/String;)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object v0

    .line 64
    check-cast v0, Lf88/tp;

    .line 65
    .line 66
    const/4 v4, 0x0

    .line 67
    if-eqz v0, :cond_1

    .line 68
    .line 69
    iget-object v4, v0, Lf88/tp;->F:Ljava/util/Set;

    .line 70
    .line 71
    :cond_1
    if-nez v4, :cond_2

    .line 72
    .line 73
    sget-object v4, Lp52/bc_;->CF:Lp52/bc_;

    .line 74
    .line 75
    :cond_2
    invoke-virtual {v3}, Lf88/kt;->F()Ljava/lang/String;

    .line 76
    .line 77
    .line 78
    move-result-object v12

    .line 79
    if-nez v12, :cond_4

    .line 80
    .line 81
    :cond_3
    const/4 v4, 0x0

    .line 82
    goto :goto_1

    .line 83
    :cond_4
    move-object/from16 v0, p2

    .line 84
    .line 85
    check-cast v0, Ljava/lang/Iterable;

    .line 86
    .line 87
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    .line 88
    .line 89
    .line 90
    move-result-object v16

    .line 91
    :cond_5
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    .line 92
    .line 93
    .line 94
    move-result v0

    .line 95
    const/4 v5, 0x0

    .line 96
    if-eqz v0, :cond_7

    .line 97
    .line 98
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 99
    .line 100
    .line 101
    move-result-object v5

    .line 102
    move-object v3, v5

    .line 103
    check-cast v3, Lf88/k3;

    .line 104
    .line 105
    iget-boolean v0, v3, Lf88/k3;->M:Z

    .line 106
    .line 107
    iget-object v13, v3, Lf88/k3;->B:Ljava/lang/String;

    .line 108
    .line 109
    if-nez v0, :cond_5

    .line 110
    .line 111
    iget-object v0, v3, Lf88/k3;->C:Ljava/lang/String;

    .line 112
    .line 113
    const/4 v1, 0x0

    .line 114
    if-eqz v0, :cond_6

    .line 115
    .line 116
    invoke-virtual {v0, v12}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 117
    .line 118
    .line 119
    move-result v1

    .line 120
    :cond_6
    if-eqz v1, :cond_5

    .line 121
    .line 122
    iget-object v0, v3, Lf88/k3;->D:Lc84/d0;

    .line 123
    .line 124
    sget-object v1, Lc84/d0;->CG:Lc84/d0;

    .line 125
    .line 126
    if-ne v0, v1, :cond_5

    .line 127
    .line 128
    invoke-static {v3}, Lf70/b5;->X(Lf88/k3;)Z

    .line 129
    .line 130
    .line 131
    move-result v0

    .line 132
    if-nez v0, :cond_5

    .line 133
    .line 134
    iget-object v0, v9, Lf88/k3;->B:Ljava/lang/String;

    .line 135
    .line 136
    invoke-static {v13, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 137
    .line 138
    .line 139
    move-result v0

    .line 140
    if-nez v0, :cond_5

    .line 141
    .line 142
    invoke-static {v13, v4}, Ld54/ss;->B8(Ljava/lang/String;Ljava/util/Set;)Z

    .line 143
    .line 144
    .line 145
    move-result v0

    .line 146
    if-nez v0, :cond_5

    .line 147
    .line 148
    :cond_7
    check-cast v5, Lf88/k3;

    .line 149
    .line 150
    if-eqz v5, :cond_3

    .line 151
    .line 152
    iget-object v4, v5, Lf88/k3;->B:Ljava/lang/String;

    .line 153
    .line 154
    :goto_1
    if-eqz v4, :cond_0

    .line 155
    .line 156
    iget-object v0, v2, Lf62/dm;->L2:Ld87/b4;

    .line 157
    .line 158
    sget-object v1, Ld87/w;->CH:Ld87/w;

    .line 159
    .line 160
    invoke-virtual {v0, v10, v11, v1}, Ld87/b4;->V(JLd87/z;)V

    .line 161
    .line 162
    .line 163
    move-object/from16 v0, p2

    .line 164
    .line 165
    invoke-static {v4, v0}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->CB(Ljava/lang/String;Ljava/util/Collection;)Ljava/lang/String;

    .line 166
    .line 167
    .line 168
    move-result-object v5

    .line 169
    sget-object v0, Lf88/kq;->CH:Lf88/kq;

    .line 170
    .line 171
    invoke-static {v15, v0, v7}, Lf89/p;->CR(Lg04/h;Lf88/ks;Ljava/lang/String;)V

    .line 172
    .line 173
    .line 174
    const/4 v0, 0x0

    .line 175
    invoke-virtual {v15, v0}, Lf62/jc;->G5(Lcom/anthropic/claude/api/errors/b;)V

    .line 176
    .line 177
    .line 178
    new-instance v3, Lk32/d5;

    .line 179
    .line 180
    invoke-direct {v3, v4}, Lk32/d5;-><init>(Ljava/lang/String;)V

    .line 181
    .line 182
    .line 183
    iget-object v0, v3, Lk32/d5;->B:Ljava/lang/String;

    .line 184
    .line 185
    invoke-static {v0, v5}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 186
    .line 187
    .line 188
    move-result v0

    .line 189
    if-eqz v0, :cond_8

    .line 190
    .line 191
    const/4 v3, 0x0

    .line 192
    :cond_8
    const/4 v0, 0x0

    .line 193
    if-eqz v3, :cond_9

    .line 194
    .line 195
    iget-object v0, v3, Lk32/d5;->B:Ljava/lang/String;

    .line 196
    .line 197
    :cond_9
    new-instance v1, Lf72/bc_;

    .line 198
    .line 199
    const/4 v2, 0x3

    .line 200
    invoke-direct {v1, v5, v0, v2}, Lf72/bc_;-><init>(Ljava/lang/String;Ljava/lang/String;B)V

    .line 201
    .line 202
    .line 203
    invoke-static {v15, v7, v1}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->DX(Lf62/jc;Ljava/lang/String;Lp69/g;)V

    .line 204
    .line 205
    .line 206
    goto/16 :goto_0

    .line 207
    .line 208
    :cond_a
    return-void
.end method

.method public static final X(Lf62/dm;Lg04/bf;JLjava/lang/String;Lf73/v;)V
    .locals 10

    invoke-virtual {p1}, Lg04/bf;->B()V

    iget-object p1, p1, Lg04/bf;->C:Lf60/db;

    check-cast p1, Lf62/jc;

    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    new-instance v3, Lg59/b2;

    const-string v5, "version"

    invoke-direct {v3, v5, v0}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    const/4 v0, 0x0

    if-eqz p4, :cond_0

    new-instance v0, Lg59/m;

    invoke-direct {v0, p4}, Lg59/m;-><init>(Ljava/lang/String;)V

    :cond_0
    const-string v1, "placeholder"

    invoke-static {v1, v0}, Lg04/b;->BC(Ljava/lang/String;Lg59/m;)Lg59/b2;

    move-result-object v4

    const-string v0, "evidence"

    invoke-static {p5}, Lg04/b;->B1(Ljava/lang/Enum;)Lg59/m;

    move-result-object v1

    invoke-static {v0, v1}, Lg04/b;->BC(Ljava/lang/String;Lg59/m;)Lg59/b2;

    move-result-object v7

    invoke-virtual {p1}, Lf62/jc;->FL()Lf62/k0;

    move-result-object v0

    iget-object v6, p1, Lf62/jc;->B:Lg04/f;

    iget-boolean v0, v0, Lf62/k0;->B7:Z

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    new-instance v1, Lg59/b2;

    const-string v2, "statedByBase"

    invoke-direct {v1, v2, v0}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    filled-new-array {v3, v4, v7, v1}, [Lg59/b2;

    move-result-object v0

    const-string v1, "hub send ended with no reply"

    invoke-virtual {p0, v1, v0}, Lf62/dm;->F9(Ljava/lang/String;[Lg59/b2;)V

    iget-object v7, p0, Lf62/dm;->L2:Ld87/b4;

    sget-object v0, Ld87/w;->CH:Ld87/w;

    invoke-virtual {v7, p2, p3, v0}, Ld87/b4;->V(JLd87/z;)V

    invoke-virtual {v6}, Lg04/f;->BC()Lp83/l;

    move-result-object v0

    invoke-static {v0, p4}, Ld98/fq;->H(Lp83/l;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lf88/tp;

    if-eqz v0, :cond_4

    iget-object v4, v0, Lf88/tp;->B5:Lf88/p;

    if-eqz v4, :cond_4

    invoke-virtual {v4}, Lf88/p;->B38()J

    move-result-wide v8

    invoke-virtual {v6}, Lg04/f;->C9()Lp83/j;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Lp52/b;

    invoke-virtual {v1}, Lp52/b;->B()I

    move-result v1

    invoke-interface {v0, v1}, Ljava/util/List;->listIterator(I)Ljava/util/ListIterator;

    move-result-object v6

    :cond_1
    invoke-interface {v6}, Ljava/util/ListIterator;->hasPrevious()Z

    move-result v0

    const/4 v3, 0x0

    if-eqz v0, :cond_2

    invoke-interface {v6}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    move-result-object v3

    move-object v0, v3

    check-cast v0, Lf88/kw;

    instance-of v1, v0, Lf88/kv;

    if-eqz v1, :cond_1

    check-cast v0, Lf88/kv;

    iget-wide v0, v0, Lf88/kv;->D:J

    cmp-long v0, v0, v8

    if-nez v0, :cond_1

    :cond_2
    check-cast v3, Lf88/kw;

    const/4 v2, 0x0

    if-eqz v3, :cond_3

    check-cast v3, Lf88/kv;

    iget-object v0, v3, Lf88/kv;->G:Ljava/lang/Long;

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    invoke-virtual {v7, v0, v1}, Ld87/b4;->Q(J)Ld87/t;

    move-result-object v0

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Ld87/t;->V()Ld87/bm;

    move-result-object v2

    :cond_3
    sget-object v0, Ld87/bm;->CF:Ld87/bm;

    if-eq v2, v0, :cond_4

    invoke-virtual {v4}, Lf88/p;->B38()J

    move-result-wide v0

    invoke-static {p1, v0, v1}, Lg04/b8;->BQ(Lg04/h;J)V

    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    new-instance v1, Lg59/b2;

    invoke-direct {v1, v5, v0}, Lg59/b2;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    filled-new-array {v1}, [Lg59/b2;

    move-result-object v0

    const-string v1, "hub stop withdrawn: the turn ended with no reply"

    invoke-virtual {p0, v1, v0}, Lf62/dm;->F9(Ljava/lang/String;[Lg59/b2;)V

    :cond_4
    invoke-virtual {p1}, Lf62/jc;->BL()Lf88/dx;

    move-result-object v0

    iget-object v0, v0, Lf88/dx;->B:Lp83/l;

    invoke-static {v0, p4}, Ld98/fq;->H(Lp83/l;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lf88/k3;

    const/4 v3, 0x0

    if-eqz v0, :cond_5

    iget-object v3, v0, Lf88/k3;->C:Ljava/lang/String;

    :cond_5
    sget-object v0, Lf88/kq;->CH:Lf88/kq;

    invoke-static {p1, v0, p4}, Lf89/p;->CR(Lg04/h;Lf88/ks;Ljava/lang/String;)V

    if-eqz v3, :cond_6

    new-instance v0, Lk32/d5;

    invoke-direct {v0, p4}, Lk32/d5;-><init>(Ljava/lang/String;)V

    invoke-static {v0}, Lp52/v;->B1(Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v0

    new-instance v1, Lc68/cj;

    const/16 v2, 0xe

    invoke-direct {v1, v3, v2}, Lc68/cj;-><init>(Ljava/lang/String;B)V

    invoke-static {p1, v0, v1}, Lf89/p;->CL(Lg04/h;Ljava/util/Set;Lp69/g;)V

    :cond_6
    new-instance v0, Lf44/mp;

    const/16 v1, 0x1a

    invoke-direct {v0, p5, v1}, Lf44/mp;-><init>(Ljava/lang/Object;B)V

    invoke-static {p1, p4, v0}, Lcom/anthropic/claude/conversation/bardhub/sends/b;->DX(Lf62/jc;Ljava/lang/String;Lp69/g;)V

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Lf62/jc;->G5(Lcom/anthropic/claude/api/errors/b;)V

    return-void
.end method

.method public static final Z(Lf62/dm;Lc61/g1;)Lc61/g1;
    .locals 50

    invoke-virtual/range {p0 .. p0}, Lf62/dm;->DB()Lf62/jc;

    move-result-object v0

    iget-object v0, v0, Lf62/jc;->B:Lg04/f;

    iget-object v0, v0, Lg04/f;->N:Lf75/q;

    invoke-virtual {v0}, Lf75/q;->B0()Z

    move-result v0

    const/16 v44, 0x0

    if-eqz v0, :cond_0

    invoke-virtual/range {p0 .. p0}, Lf62/dm;->DL()Z

    move-result v0

    if-eqz v0, :cond_0

    const/16 v44, 0x1

    :cond_0
    move-object/from16 v0, p1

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

    const/16 v38, 0x0

    const/16 v39, 0x0

    const/16 v40, 0x0

    const/16 v41, 0x0

    const/16 v42, 0x0

    const/16 v43, 0x0

    const/16 v45, 0x0

    const/16 v46, -0x1

    const/16 v47, -0x1

    const/16 v48, -0x1

    const v49, 0x1dffff

    invoke-static/range {v0 .. v49}, Lc61/g1;->L(Lc61/g1;ZZZZZZZZZZZZZZZZZZZZZZZZZZZZZZZZZZZZZZZZZLc61/zv;Ljava/lang/String;ZLjava/lang/String;IIII)Lc61/g1;

    move-result-object v0

    return-object v0
.end method
