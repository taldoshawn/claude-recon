.class public final Lcom/anthropic/voice/internal/readaloud/d;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final synthetic B:Lh43/bv;

.field public final C:Lp51/p;

.field public final synthetic D:Lcom/anthropic/voice/internal/readaloud/h;

.field public final synthetic F:Ll25/dk;

.field public final synthetic G:Ll19/rw;

.field public final synthetic H:I

.field public final synthetic J:Lh34/kj;

.field public final synthetic K:Lf15/dz;


# direct methods
.method public constructor <init>(Lh43/bv;Lcom/anthropic/voice/internal/readaloud/h;Ll25/dk;Ll19/rw;ILh34/kj;Lf15/dz;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lcom/anthropic/voice/internal/readaloud/d;->D:Lcom/anthropic/voice/internal/readaloud/h;

    iput-object p3, p0, Lcom/anthropic/voice/internal/readaloud/d;->F:Ll25/dk;

    iput-object p4, p0, Lcom/anthropic/voice/internal/readaloud/d;->G:Ll19/rw;

    iput p5, p0, Lcom/anthropic/voice/internal/readaloud/d;->H:I

    iput-object p6, p0, Lcom/anthropic/voice/internal/readaloud/d;->J:Lh34/kj;

    iput-object p7, p0, Lcom/anthropic/voice/internal/readaloud/d;->K:Lf15/dz;

    iput-object p1, p0, Lcom/anthropic/voice/internal/readaloud/d;->B:Lh43/bv;

    new-instance v0, Ll19/kn;

    const/16 v1, 0x1b

    invoke-direct {v0, p2, p3, v1}, Ll19/kn;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    invoke-static {v0}, Lp51/j;->D(Lp69/b;)Lp51/p;

    move-result-object v0

    iput-object v0, p0, Lcom/anthropic/voice/internal/readaloud/d;->C:Lp51/p;

    return-void
.end method


# virtual methods
.method public final B(Lp90/c7;Ljava/lang/Integer;Ll25/cr;)Ljava/lang/Object;
    .locals 6

    iget-object v0, p3, Ll25/cr;->CG:Ljava/lang/Object;

    invoke-static {v0}, Lp51/j;->F(Ljava/lang/Object;)V

    iget-byte v4, p3, Ll25/cr;->CH:B

    iget-object v5, p0, Lcom/anthropic/voice/internal/readaloud/d;->F:Ll25/dk;

    iget-object v2, p0, Lcom/anthropic/voice/internal/readaloud/d;->D:Lcom/anthropic/voice/internal/readaloud/h;

    sget-object v3, Lp59/b;->CF:Lp59/b;

    const/4 v0, 0x1

    const/4 v1, 0x0

    if-eqz v4, :cond_0

    iget-object p2, p3, Ll25/cr;->CK:Ljava/lang/Object;

    check-cast p2, Ljava/lang/Integer;

    iget-object p1, p3, Ll25/cr;->CJ:Ljava/lang/Object;

    check-cast p1, Lp90/c7;

    if-eq v4, v0, :cond_1

    goto :goto_0

    :cond_0
    iput-object p1, p3, Ll25/cr;->CJ:Ljava/lang/Object;

    iput-object p2, p3, Ll25/cr;->CK:Ljava/lang/Object;

    iput-byte v0, p3, Ll25/cr;->CH:B

    new-instance v0, Ll25/dz;

    invoke-direct {v0, v2, p3, v1}, Ll25/dz;-><init>(Ljava/lang/Object;Lp58/f;B)V

    invoke-virtual {v2, v5, v0}, Lcom/anthropic/voice/internal/readaloud/h;->B3(Ll25/dk;Ll25/dz;)Ljava/lang/Object;

    move-result-object v0

    if-eq v0, v3, :cond_2

    :cond_1
    new-instance v4, Ll19/kn;

    const/16 v0, 0x1c

    invoke-direct {v4, p0, p2, v0}, Ll19/kn;-><init>(Ljava/lang/Object;Ljava/lang/Object;B)V

    iput-object v1, p3, Ll25/cr;->CJ:Ljava/lang/Object;

    iput-object v1, p3, Ll25/cr;->CK:Ljava/lang/Object;

    const/4 v0, 0x2

    iput-byte v0, p3, Ll25/cr;->CH:B

    new-instance v0, Ll25/dl;

    invoke-direct {v0, v2, p3}, Ll25/dl;-><init>(Lcom/anthropic/voice/internal/readaloud/h;Lp58/f;)V

    invoke-virtual {v2, p1, v5, v4, v0}, Lcom/anthropic/voice/internal/readaloud/h;->C(Lp90/c7;Ll25/dk;Lp69/b;Ll25/dl;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v3, :cond_3

    :cond_2
    return-object v3

    :cond_3
    :goto_0
    sget-object v0, Lp51/b2;->B:Lp51/b2;

    return-object v0
.end method

.method public final C(Lp69/l;Ll25/cr;)Ljava/lang/Comparable;
    .locals 11

    .line 1
    iget-object v3, p2, Ll25/cr;->CG:Ljava/lang/Object;

    .line 2
    .line 3
    sget-object v10, Lp59/b;->CF:Lp59/b;

    .line 4
    .line 5
    iget-byte v0, p2, Ll25/cr;->CH:B

    .line 6
    .line 7
    const/4 v6, 0x1

    .line 8
    const/4 v7, 0x2

    .line 9
    const/16 v8, 0x12

    .line 10
    .line 11
    if-eqz v0, :cond_2

    .line 12
    .line 13
    if-eq v0, v6, :cond_1

    .line 14
    .line 15
    if-eq v0, v7, :cond_0

    .line 16
    .line 17
    iget-object v9, p2, Ll25/cr;->CK:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v9, Ljava/lang/Throwable;

    .line 20
    .line 21
    iget-object v2, p2, Ll25/cr;->CJ:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v2, Ll14/d;

    .line 24
    .line 25
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    .line 26
    .line 27
    .line 28
    goto/16 :goto_3

    .line 29
    .line 30
    :cond_0
    iget-object v2, p2, Ll25/cr;->CJ:Ljava/lang/Object;

    .line 31
    .line 32
    check-cast v2, Ll14/d;

    .line 33
    .line 34
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    .line 35
    .line 36
    .line 37
    goto :goto_1

    .line 38
    :cond_1
    iget-object v2, p2, Ll25/cr;->CJ:Ljava/lang/Object;

    .line 39
    .line 40
    check-cast v2, Ll14/d;

    .line 41
    .line 42
    :try_start_0
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :catchall_0
    move-exception v9

    .line 47
    goto :goto_2

    .line 48
    :cond_2
    invoke-static {v3}, Lp51/j;->F(Ljava/lang/Object;)V

    .line 49
    .line 50
    .line 51
    :try_start_1
    iget-object v0, p0, Lcom/anthropic/voice/internal/readaloud/d;->C:Lp51/p;

    .line 52
    .line 53
    invoke-virtual {v0}, Lp51/p;->getValue()Ljava/lang/Object;

    .line 54
    .line 55
    .line 56
    move-result-object v0

    .line 57
    check-cast v0, Ll14/q;

    .line 58
    .line 59
    invoke-virtual {v0}, Ll14/q;->B()Ll14/d;

    .line 60
    .line 61
    .line 62
    move-result-object v2
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 63
    iget-object v0, p0, Lcom/anthropic/voice/internal/readaloud/d;->F:Ll25/dk;

    .line 64
    .line 65
    iput-object v2, v0, Ll25/dk;->JZ:Ll14/d;

    .line 66
    .line 67
    :try_start_2
    new-instance v0, Lh29/l;

    .line 68
    .line 69
    iget-object v3, p0, Lcom/anthropic/voice/internal/readaloud/d;->J:Lh34/kj;

    .line 70
    .line 71
    iget-object v4, p0, Lcom/anthropic/voice/internal/readaloud/d;->K:Lf15/dz;

    .line 72
    .line 73
    move-object v1, p1

    .line 74
    const/16 v5, 0x1a

    .line 75
    .line 76
    invoke-direct/range {v0 .. v5}, Lh29/l;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 77
    .line 78
    .line 79
    iput-object v2, p2, Ll25/cr;->CJ:Ljava/lang/Object;

    .line 80
    .line 81
    iput-byte v6, p2, Ll25/cr;->CH:B

    .line 82
    .line 83
    invoke-static {v0, p2}, Lp90/b9;->T(Lp69/j;Lp58/f;)Ljava/lang/Object;

    .line 84
    .line 85
    .line 86
    move-result-object v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 87
    if-eq v0, v10, :cond_4

    .line 88
    .line 89
    :goto_0
    sget-wide v5, Lcom/anthropic/voice/internal/readaloud/h;->CC:J

    .line 90
    .line 91
    iget-object v0, p0, Lcom/anthropic/voice/internal/readaloud/d;->D:Lcom/anthropic/voice/internal/readaloud/h;

    .line 92
    .line 93
    iget-object v4, v0, Lcom/anthropic/voice/internal/readaloud/h;->V:Lp90/b4;

    .line 94
    .line 95
    iput-object v2, p2, Ll25/cr;->CJ:Ljava/lang/Object;

    .line 96
    .line 97
    iput-byte v7, p2, Ll25/cr;->CH:B

    .line 98
    .line 99
    sget-object v0, Lp90/cr;->CG:Lp90/cr;

    .line 100
    .line 101
    new-instance v3, Lc86/r;

    .line 102
    .line 103
    move-object v7, v2

    .line 104
    invoke-direct/range {v3 .. v8}, Lc86/r;-><init>(Ljava/lang/Object;JLjava/lang/Object;B)V

    .line 105
    .line 106
    .line 107
    invoke-static {v0, v3, p2}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    .line 108
    .line 109
    .line 110
    move-result-object v3

    .line 111
    if-eq v3, v10, :cond_4

    .line 112
    .line 113
    :goto_1
    check-cast v3, Ljava/lang/Boolean;

    .line 114
    .line 115
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 116
    .line 117
    .line 118
    move-result v0

    .line 119
    if-nez v0, :cond_3

    .line 120
    .line 121
    iget-object v0, p0, Lcom/anthropic/voice/internal/readaloud/d;->D:Lcom/anthropic/voice/internal/readaloud/h;

    .line 122
    .line 123
    iget-object v1, p0, Lcom/anthropic/voice/internal/readaloud/d;->F:Ll25/dk;

    .line 124
    .line 125
    invoke-virtual {v0, v2, v1}, Lcom/anthropic/voice/internal/readaloud/h;->B0(Ll14/d;Ll25/dk;)V

    .line 126
    .line 127
    .line 128
    :cond_3
    iget-object v0, p0, Lcom/anthropic/voice/internal/readaloud/d;->F:Ll25/dk;

    .line 129
    .line 130
    invoke-virtual {v0, v2}, Ll25/dk;->H2(Ll14/d;)V

    .line 131
    .line 132
    .line 133
    sget-object v0, Lp80/j;->CG:Lp80/h;

    .line 134
    .line 135
    invoke-interface {v2}, Ll14/d;->GH()J

    .line 136
    .line 137
    .line 138
    move-result-wide v0

    .line 139
    const-wide/16 v2, 0x3e8

    .line 140
    .line 141
    mul-long/2addr v0, v2

    .line 142
    iget p0, p0, Lcom/anthropic/voice/internal/readaloud/d;->H:I

    .line 143
    .line 144
    int-to-long v2, p0

    .line 145
    div-long/2addr v0, v2

    .line 146
    sget-object v2, Lp80/m;->CJ:Lp80/m;

    .line 147
    .line 148
    invoke-static {v0, v1, v2}, Lp80/l;->X(JLp80/m;)J

    .line 149
    .line 150
    .line 151
    move-result-wide v0

    .line 152
    new-instance v2, Lp80/j;

    .line 153
    .line 154
    invoke-direct {v2, v0, v1}, Lp80/j;-><init>(J)V

    .line 155
    .line 156
    .line 157
    return-object v2

    .line 158
    :catchall_1
    move-exception v9

    .line 159
    :goto_2
    sget-wide v5, Lcom/anthropic/voice/internal/readaloud/h;->CC:J

    .line 160
    .line 161
    iget-object v0, p0, Lcom/anthropic/voice/internal/readaloud/d;->D:Lcom/anthropic/voice/internal/readaloud/h;

    .line 162
    .line 163
    iget-object v4, v0, Lcom/anthropic/voice/internal/readaloud/h;->V:Lp90/b4;

    .line 164
    .line 165
    iput-object v2, p2, Ll25/cr;->CJ:Ljava/lang/Object;

    .line 166
    .line 167
    iput-object v9, p2, Ll25/cr;->CK:Ljava/lang/Object;

    .line 168
    .line 169
    const/4 v0, 0x3

    .line 170
    iput-byte v0, p2, Ll25/cr;->CH:B

    .line 171
    .line 172
    sget-object v0, Lp90/cr;->CG:Lp90/cr;

    .line 173
    .line 174
    new-instance v3, Lc86/r;

    .line 175
    .line 176
    move-object v7, v2

    .line 177
    invoke-direct/range {v3 .. v8}, Lc86/r;-><init>(Ljava/lang/Object;JLjava/lang/Object;B)V

    .line 178
    .line 179
    .line 180
    invoke-static {v0, v3, p2}, Lp90/b9;->BX(Lp58/k;Lp69/j;Lp58/f;)Ljava/lang/Object;

    .line 181
    .line 182
    .line 183
    move-result-object v3

    .line 184
    if-ne v3, v10, :cond_5

    .line 185
    .line 186
    :cond_4
    return-object v10

    .line 187
    :cond_5
    :goto_3
    check-cast v3, Ljava/lang/Boolean;

    .line 188
    .line 189
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    .line 190
    .line 191
    .line 192
    move-result v0

    .line 193
    if-nez v0, :cond_6

    .line 194
    .line 195
    iget-object v0, p0, Lcom/anthropic/voice/internal/readaloud/d;->D:Lcom/anthropic/voice/internal/readaloud/h;

    .line 196
    .line 197
    iget-object v1, p0, Lcom/anthropic/voice/internal/readaloud/d;->F:Ll25/dk;

    .line 198
    .line 199
    invoke-virtual {v0, v2, v1}, Lcom/anthropic/voice/internal/readaloud/h;->B0(Ll14/d;Ll25/dk;)V

    .line 200
    .line 201
    .line 202
    :cond_6
    iget-object p0, p0, Lcom/anthropic/voice/internal/readaloud/d;->F:Ll25/dk;

    .line 203
    .line 204
    invoke-virtual {p0, v2}, Ll25/dk;->H2(Ll14/d;)V

    .line 205
    .line 206
    .line 207
    throw v9

    .line 208
    :catch_0
    move-exception v0

    .line 209
    new-instance v1, Lcom/anthropic/voice/internal/readaloud/AudioDecoderException;

    .line 210
    .line 211
    invoke-direct {v1, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/Throwable;)V

    .line 212
    .line 213
    .line 214
    throw v1
.end method

.method public final D(Ll09/h2;)V
    .locals 0

    iget-object p0, p0, Lcom/anthropic/voice/internal/readaloud/d;->B:Lh43/bv;

    invoke-virtual {p0, p1}, Lh43/bv;->BM(Ll09/h2;)V

    return-void
.end method
