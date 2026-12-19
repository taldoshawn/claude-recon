.class public final Lcom/anthropic/claude/app/shell/content/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lk58/bj;


# instance fields
.field public final B:Ld37/d6;

.field public final C:Lg20/b;

.field public final D:Le59/h;

.field public final F:Lp51/p;

.field public final G:Ld89/ln;

.field public final H:Ld54/v0;

.field public final J:Ljava/util/List;


# direct methods
.method public constructor <init>(Ld37/d6;Lg20/b;Le59/h;Lp51/p;Ld89/ln;Ld54/v0;Ljava/util/List;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/app/shell/content/h;->B:Ld37/d6;

    iput-object p2, p0, Lcom/anthropic/claude/app/shell/content/h;->C:Lg20/b;

    iput-object p3, p0, Lcom/anthropic/claude/app/shell/content/h;->D:Le59/h;

    iput-object p4, p0, Lcom/anthropic/claude/app/shell/content/h;->F:Lp51/p;

    iput-object p5, p0, Lcom/anthropic/claude/app/shell/content/h;->G:Ld89/ln;

    iput-object p6, p0, Lcom/anthropic/claude/app/shell/content/h;->H:Ld54/v0;

    iput-object p7, p0, Lcom/anthropic/claude/app/shell/content/h;->J:Ljava/util/List;

    return-void
.end method

.method public static final K(II)Ll04/dd;
    .locals 8

    new-instance v0, Ll04/dd;

    sget-object v1, Ld55/d3;->B:Ld55/d3;

    const-string v4, "chats"

    move v1, p1

    move v2, p0

    const/16 v3, 0xe0

    const/4 v5, 0x1

    const/4 v6, 0x1

    const/4 v7, 0x0

    invoke-direct/range {v0 .. v7}, Ll04/dd;-><init>(IIILjava/lang/String;ZZZ)V

    return-object v0
.end method


# virtual methods
.method public final C(Ll04/fd;)Lp69/g;
    .locals 2

    invoke-virtual {p1}, Ll04/fd;->D()Ljava/util/List;

    move-result-object p1

    invoke-static {p1}, Lp52/b2;->CF(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v1

    instance-of v0, v1, Lcom/anthropic/claude/app/shell/content/CoworkDetail$CoworkScheduledTask;

    if-eqz v0, :cond_0

    check-cast v1, Lcom/anthropic/claude/app/shell/content/CoworkDetail$CoworkScheduledTask;

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    if-eqz v1, :cond_1

    iget-object v0, p0, Lcom/anthropic/claude/app/shell/content/h;->C:Lg20/b;

    invoke-virtual {v0}, Lg20/b;->F()Lc78/fh;

    move-result-object v0

    invoke-virtual {v0}, Lc78/fh;->B()Z

    move-result v0

    if-nez v0, :cond_2

    :cond_1
    const/4 v0, 0x0

    return-object v0

    :cond_2
    new-instance v0, Lcom/anthropic/claude/app/shell/content/g;

    invoke-direct {v0, p0, v1}, Lcom/anthropic/claude/app/shell/content/g;-><init>(Lcom/anthropic/claude/app/shell/content/h;Lcom/anthropic/claude/app/shell/content/CoworkDetail$CoworkScheduledTask;)V

    return-object v0
.end method

.method public final D(Ll04/fd;)Lg35/h;
    .locals 2

    new-instance v1, Lg35/h;

    const v0, 0x7f142382

    invoke-direct {v1, v0}, Lg35/h;-><init>(I)V

    invoke-virtual {p1}, Ll04/fd;->D()Ljava/util/List;

    move-result-object p1

    invoke-static {p1}, Lp52/b2;->CF(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    instance-of v0, v0, Lcom/anthropic/claude/app/shell/content/CoworkDetail$CoworkScheduledTask;

    if-eqz v0, :cond_0

    iget-object p0, p0, Lcom/anthropic/claude/app/shell/content/h;->C:Lg20/b;

    invoke-virtual {p0}, Lg20/b;->F()Lc78/fh;

    move-result-object v0

    invoke-virtual {v0}, Lc78/fh;->B()Z

    move-result v0

    if-nez v0, :cond_0

    return-object v1

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public final F(Ld54/wc;Ll04/d;Ll04/fd;Ll04/c5;)Z
    .locals 6

    instance-of v0, p2, Ld55/ld;

    if-eqz v0, :cond_0

    check-cast p2, Ld55/ld;

    goto :goto_0

    :cond_0
    const/4 p2, 0x0

    :goto_0
    if-nez p2, :cond_1

    const/4 v0, 0x0

    return v0

    :cond_1
    iget-object v0, p2, Ld55/ld;->B:Lh63/b;

    iget-object v2, v0, Lh63/b;->B:Ljava/lang/String;

    iget-object v3, v0, Lh63/b;->C:Ljava/lang/String;

    new-instance v5, Ld55/dz;

    const/4 v0, 0x5

    invoke-direct {v5, p1, p4, v0}, Ld55/dz;-><init>(Ld54/wc;Ll04/c5;B)V

    move-object v0, p0

    move-object v1, p1

    move-object v4, p3

    invoke-virtual/range {v0 .. v5}, Lcom/anthropic/claude/app/shell/content/h;->L(Ld54/wc;Ljava/lang/String;Ljava/lang/String;Ll04/fd;Lp69/g;)V

    const/4 v0, 0x1

    return v0
.end method

.method public final H(Ld54/wc;Ll04/fd;Ljava/lang/String;Ll04/c5;)Z
    .locals 11

    .line 1
    invoke-static {p2}, Lcom/anthropic/claude/app/shell/content/f;->B(Ll04/fd;)Ld55/gw;

    .line 2
    .line 3
    .line 4
    move-result-object v3

    .line 5
    const/4 p3, 0x0

    .line 6
    if-eqz v3, :cond_1

    .line 7
    .line 8
    instance-of v0, v3, Ld55/gt;

    .line 9
    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    check-cast v3, Ld55/gt;

    .line 13
    .line 14
    invoke-virtual {v3}, Ld55/gt;->B38()Ljava/lang/String;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-virtual {v3}, Ld55/gt;->B39()Ljava/lang/String;

    .line 19
    .line 20
    .line 21
    move-result-object v3

    .line 22
    new-instance v5, Ld55/dz;

    .line 23
    .line 24
    const/4 v0, 0x6

    .line 25
    invoke-direct {v5, p1, p4, v0}, Ld55/dz;-><init>(Ld54/wc;Ll04/c5;B)V

    .line 26
    .line 27
    .line 28
    move-object v0, p0

    .line 29
    move-object v1, p1

    .line 30
    move-object v4, p2

    .line 31
    invoke-virtual/range {v0 .. v5}, Lcom/anthropic/claude/app/shell/content/h;->L(Ld54/wc;Ljava/lang/String;Ljava/lang/String;Ll04/fd;Lp69/g;)V

    .line 32
    .line 33
    .line 34
    const/4 v0, 0x1

    .line 35
    return v0

    .line 36
    :cond_0
    sget-object v0, Ld55/gv;->CH:Ld55/gv;

    .line 37
    .line 38
    invoke-virtual {v3, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 39
    .line 40
    .line 41
    move-result v0

    .line 42
    if-eqz v0, :cond_a

    .line 43
    .line 44
    iget-object v0, p0, Lcom/anthropic/claude/app/shell/content/h;->B:Ld37/d6;

    .line 45
    .line 46
    iget-object v4, v0, Ld37/d6;->G:Le58/bc_;

    .line 47
    .line 48
    iget-object v6, p1, Ld54/wc;->B:Ll04/b6;

    .line 49
    .line 50
    iget-object v0, v6, Ll04/b6;->D:Lp93/cz;

    .line 51
    .line 52
    invoke-interface {v0}, Lp93/cz;->getValue()Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    move-result-object v3

    .line 56
    check-cast v3, Ll04/cp;

    .line 57
    .line 58
    sget-object v0, Ld55/d3;->B:Ld55/d3;

    .line 59
    .line 60
    const-string v5, "chats"

    .line 61
    .line 62
    invoke-virtual {v3, v5}, Ll04/cp;->V(Ljava/lang/String;)Ll04/fq;

    .line 63
    .line 64
    .line 65
    move-result-object v0

    .line 66
    if-nez v0, :cond_2

    .line 67
    .line 68
    :cond_1
    return p3

    .line 69
    :cond_2
    sget-object v0, Ll04/c5;->CH:Ll04/c5;

    .line 70
    .line 71
    const/4 v1, 0x0

    .line 72
    if-eq p4, v0, :cond_3

    .line 73
    .line 74
    const/4 v1, 0x1

    .line 75
    :cond_3
    const/4 v7, 0x2

    .line 76
    if-nez v1, :cond_4

    .line 77
    .line 78
    const/4 v7, 0x0

    .line 79
    :cond_4
    iget-object v9, p0, Lcom/anthropic/claude/app/shell/content/h;->J:Ljava/util/List;

    .line 80
    .line 81
    iget-object v10, p0, Lcom/anthropic/claude/app/shell/content/h;->G:Ld89/ln;

    .line 82
    .line 83
    const/4 p2, 0x0

    .line 84
    if-eqz v1, :cond_5

    .line 85
    .line 86
    invoke-virtual {v10, p3}, Ld89/ln;->H(Lg74/b1;)Ljava/lang/String;

    .line 87
    .line 88
    .line 89
    move-result-object v0

    .line 90
    invoke-static {v3, v5, v0, v9}, Ld54/jw;->BZ(Ll04/cp;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Z

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    if-eqz v0, :cond_5

    .line 95
    .line 96
    const/4 p2, 0x1

    .line 97
    :cond_5
    invoke-virtual {p1}, Ld54/wc;->H()Z

    .line 98
    .line 99
    .line 100
    move-result v0

    .line 101
    iget-object v8, p0, Lcom/anthropic/claude/app/shell/content/h;->D:Le59/h;

    .line 102
    .line 103
    const/4 v2, 0x2

    .line 104
    if-eqz v0, :cond_6

    .line 105
    .line 106
    if-eqz p2, :cond_6

    .line 107
    .line 108
    invoke-static {v7, v2}, Lcom/anthropic/claude/app/shell/content/h;->K(II)Ll04/dd;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    invoke-virtual {v6, v0}, Ll04/b6;->J(Ll04/ck;)V

    .line 113
    .line 114
    .line 115
    goto :goto_0

    .line 116
    :cond_6
    invoke-virtual {p1}, Ld54/wc;->H()Z

    .line 117
    .line 118
    .line 119
    move-result v1

    .line 120
    iget-object v0, p1, Ld54/wc;->B:Ll04/b6;

    .line 121
    .line 122
    if-eqz v1, :cond_7

    .line 123
    .line 124
    iget-object p0, p0, Lcom/anthropic/claude/app/shell/content/h;->H:Ld54/v0;

    .line 125
    .line 126
    const/4 v3, 0x1

    .line 127
    invoke-virtual {p0, v5, v3}, Ld54/v0;->C(Ljava/lang/String;Z)I

    .line 128
    .line 129
    .line 130
    move-result v1

    .line 131
    invoke-static {v7, v1}, Lcom/anthropic/claude/app/shell/content/h;->K(II)Ll04/dd;

    .line 132
    .line 133
    .line 134
    move-result-object p4

    .line 135
    new-instance v2, Ld55/gp;

    .line 136
    .line 137
    invoke-direct {v2, v8, p3, v3}, Ld55/gp;-><init>(Ljava/lang/Object;ZB)V

    .line 138
    .line 139
    .line 140
    new-instance v3, Ld55/gp;

    .line 141
    .line 142
    const/4 v1, 0x2

    .line 143
    invoke-direct {v3, v8, v1}, Ld55/gp;-><init>(Ljava/lang/Object;B)V

    .line 144
    .line 145
    .line 146
    new-instance v5, Ld38/bl;

    .line 147
    .line 148
    const/4 v1, 0x4

    .line 149
    invoke-direct {v5, p1, v7, v1}, Ld38/bl;-><init>(Ljava/lang/Object;IB)V

    .line 150
    .line 151
    .line 152
    move-object v1, p4

    .line 153
    invoke-static/range {v0 .. v5}, Ld54/xw;->BW(Ll04/b6;Ll04/dd;Lp69/g;Lp69/g;Le58/bc_;Lp69/b;)V

    .line 154
    .line 155
    .line 156
    const/4 v3, 0x1

    .line 157
    invoke-virtual {p0, v6, v3, p3, v3}, Ld54/v0;->F(Ll04/b6;ZZZ)V

    .line 158
    .line 159
    .line 160
    goto :goto_0

    .line 161
    :cond_7
    invoke-static {v0, p3}, Ld54/xw;->B0(Ll04/b6;Z)Z

    .line 162
    .line 163
    .line 164
    move-result v0

    .line 165
    if-nez v0, :cond_8

    .line 166
    .line 167
    const/4 v0, 0x5

    .line 168
    invoke-static {v7, v0}, Lcom/anthropic/claude/app/shell/content/h;->K(II)Ll04/dd;

    .line 169
    .line 170
    .line 171
    move-result-object v0

    .line 172
    invoke-virtual {v6, v0}, Ll04/b6;->J(Ll04/ck;)V

    .line 173
    .line 174
    .line 175
    goto :goto_0

    .line 176
    :cond_8
    invoke-static {v7, v2}, Lcom/anthropic/claude/app/shell/content/h;->K(II)Ll04/dd;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    invoke-virtual {v6, v0}, Ll04/b6;->J(Ll04/ck;)V

    .line 181
    .line 182
    .line 183
    :goto_0
    if-eqz p2, :cond_9

    .line 184
    .line 185
    iget-object v0, p1, Ld54/wc;->B:Ll04/b6;

    .line 186
    .line 187
    new-instance v1, Ld55/gp;

    .line 188
    .line 189
    const/4 v2, 0x3

    .line 190
    invoke-direct {v1, v10, v2}, Ld55/gp;-><init>(Ljava/lang/Object;B)V

    .line 191
    .line 192
    .line 193
    invoke-virtual {p1}, Ld54/wc;->J()Lg74/b1;

    .line 194
    .line 195
    .line 196
    move-result-object v2

    .line 197
    new-instance v3, Ld55/gp;

    .line 198
    .line 199
    const/4 v5, 0x4

    .line 200
    invoke-direct {v3, v8, p3, v5}, Ld55/gp;-><init>(Ljava/lang/Object;ZB)V

    .line 201
    .line 202
    .line 203
    move-object v5, v9

    .line 204
    invoke-static/range {v0 .. v5}, Ld54/jw;->B1(Ll04/b6;Lp69/g;Lg74/b1;Lp69/g;Le58/bc_;Ljava/util/List;)V

    .line 205
    .line 206
    .line 207
    :cond_9
    const/4 v0, 0x1

    .line 208
    return v0

    .line 209
    :cond_a
    invoke-static {}, Lo80/k;->X()V

    .line 210
    .line 211
    .line 212
    return p3
.end method

.method public final L(Ld54/wc;Ljava/lang/String;Ljava/lang/String;Ll04/fd;Lp69/g;)V
    .locals 9

    iget-object v0, p1, Ld54/wc;->B:Ll04/b6;

    iget-object v0, v0, Ll04/b6;->D:Lp93/cz;

    invoke-interface {v0}, Lp93/cz;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll04/cp;

    const-string v1, "routines"

    invoke-virtual {v0, v1}, Ll04/cp;->V(Ljava/lang/String;)Ll04/fq;

    move-result-object v3

    if-eqz v3, :cond_0

    iget-object p0, p0, Lcom/anthropic/claude/app/shell/content/h;->C:Lg20/b;

    invoke-virtual {p0}, Lg20/b;->F()Lc78/fh;

    move-result-object v0

    invoke-virtual {v0}, Lc78/fh;->B()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v1, v3, Ll04/fq;->B:Ljava/lang/String;

    iget-object v0, v3, Ll04/fq;->C:Ll04/bb;

    iget-object v0, v0, Ll04/bb;->C:Lcom/anthropic/router/model/Destination;

    invoke-virtual {v3}, Ll04/fq;->D()Ljava/util/ArrayList;

    move-result-object v2

    invoke-static {v2, p2}, Lcom/anthropic/claude/app/shell/content/l;->C(Ljava/util/ArrayList;Ljava/lang/String;)Lcom/anthropic/router/model/Destination;

    move-result-object p2

    const/4 v2, 0x2

    new-array v2, v2, [Lcom/anthropic/router/model/Destination;

    const/4 v3, 0x0

    aput-object v0, v2, v3

    const/4 v0, 0x1

    aput-object p2, v2, v0

    invoke-static {v2}, Lp52/v;->T([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2

    move-object v0, p4

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/16 v8, 0x7c

    invoke-static/range {v0 .. v8}, Ll04/fd;->C(Ll04/fd;Ljava/lang/String;Ljava/util/List;Ll04/d0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)Ll04/fd;

    move-result-object p4

    invoke-interface {p5, p4}, Lp69/g;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void

    :cond_0
    const-string v0, "OnOpenScheduledTaskEffect"

    invoke-static {p1, p3, v0}, Ld54/wc;->L(Ld54/wc;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method
