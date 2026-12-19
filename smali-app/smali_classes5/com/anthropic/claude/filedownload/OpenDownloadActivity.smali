.class public final Lcom/anthropic/claude/filedownload/OpenDownloadActivity;
.super Landroid/app/Activity;
.source "SourceFile"


# static fields
.field public static final synthetic CF:I


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Landroid/app/Activity;-><init>()V

    return-void
.end method


# virtual methods
.method public final B()Lc70/pk;
    .locals 4

    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v0, "com.anthropic.claude.filedownload.extra.SOURCE"

    invoke-static {p0, v0}, Lg28/c;->Q(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    const/4 v0, 0x0

    if-eqz p0, :cond_2

    new-instance v1, Lp52/d;

    const/4 v2, 0x0

    sget-object v3, Lc70/pk;->KG:Lp61/c;

    invoke-direct {v1, v3, v2}, Lp52/d;-><init>(Ljava/lang/Object;B)V

    :cond_0
    invoke-virtual {v1}, Lp52/d;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-virtual {v1}, Lp52/d;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, Lc70/pk;

    invoke-virtual {v3}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3, p0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    move-object v0, v2

    :cond_1
    check-cast v0, Lc70/pk;

    :cond_2
    return-object v0
.end method

.method public final C(Lg16/m;)Z
    .locals 4

    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v1, "com.anthropic.claude.intent.extra.ACCOUNT_ID"

    invoke-static {v0, v1}, Lg28/c;->Q(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_0

    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v0, "com.anthropic.claude.intent.extra.ORGANIZATION_ID"

    invoke-static {p0, v0}, Lg28/c;->Q(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    if-nez v3, :cond_1

    :cond_0
    const/4 v0, 0x1

    return v0

    :cond_1
    const/4 v1, 0x0

    if-eqz p1, :cond_2

    invoke-virtual {p1}, Lg16/m;->J()Lg16/b2;

    move-result-object p1

    const-class v0, Lg53/m;

    invoke-virtual {p1, v0, v1}, Lg16/b2;->J(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg53/m;

    if-eqz v0, :cond_2

    invoke-virtual {v0, v2, v3}, Lg53/m;->BB(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_2

    const/4 v1, 0x1

    :cond_2
    xor-int/lit8 v0, v1, 0x1

    return v0
.end method

.method public final D(ILg16/m;)V
    .locals 13

    if-eqz p2, :cond_16

    invoke-virtual {p2}, Lg16/m;->J()Lg16/b2;

    move-result-object v0

    const-class v1, Lc68/b1;

    const/4 v3, 0x0

    invoke-virtual {v0, v1, v3}, Lg16/b2;->J(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Lc68/b1;

    if-eqz v12, :cond_16

    invoke-interface {v12}, Lc68/b1;->N()Ljava/lang/String;

    move-result-object v11

    const/4 v4, 0x0

    if-nez v11, :cond_1

    :cond_0
    :goto_0
    const/4 v11, 0x0

    goto :goto_1

    :cond_1
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v1, "com.anthropic.claude.intent.extra.ACCOUNT_ID"

    invoke-static {v0, v1}, Lg28/c;->Q(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v11}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p2}, Lg16/m;->J()Lg16/b2;

    move-result-object p2

    const-class v0, Lg56/g;

    invoke-virtual {p2, v0, v3}, Lg16/b2;->J(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg56/g;

    if-nez v0, :cond_2

    sget-object v0, Lg59/b1;->B:Lg59/b1;

    new-array v2, v3, [Lg59/b2;

    sget-object v0, Lg59/z;->CG:Lg59/z;

    const-string v1, "Download notification tap not reported: no record of who is signed in"

    const/16 v5, 0x38

    invoke-static/range {v0 .. v5}, Lg59/b1;->K(Lg59/z;Ljava/lang/String;[Lg59/b2;Ljava/lang/Enum;Ljava/util/List;I)V

    goto :goto_0

    :cond_2
    check-cast v0, Lg56/b9;

    invoke-virtual {v0}, Lg56/b9;->W()Ljava/util/LinkedHashSet;

    move-result-object v1

    invoke-static {v1, v11}, Lz7/d;->B6(Ljava/util/LinkedHashSet;Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual {v0, v11}, Lg56/b9;->H(Ljava/lang/String;)Lg56/b;

    move-result-object v0

    if-eqz v0, :cond_4

    invoke-interface {v12}, Lc68/b1;->P()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_3

    invoke-virtual {v0, v11}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    :cond_3
    if-eqz v1, :cond_0

    :cond_4
    :goto_1
    if-eqz v11, :cond_16

    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v1, "com.anthropic.claude.intent.extra.ORGANIZATION_ID"

    invoke-static {v0, v1}, Lg28/c;->Q(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    if-nez v10, :cond_6

    :cond_5
    const/4 v5, 0x0

    goto/16 :goto_9

    :cond_6
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v1, "com.anthropic.claude.filedownload.extra.NOTIFICATION"

    invoke-static {v0, v1}, Lg28/c;->Q(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    if-eqz p2, :cond_5

    sget-object v0, Lc70/pj;->CL:Lp61/c;

    invoke-virtual {v0}, Lp52/h;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_7
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    const/4 v6, 0x0

    if-eqz v0, :cond_8

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    move-object v0, v6

    check-cast v0, Lc70/pj;

    invoke-virtual {v0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, p2}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_7

    :cond_8
    check-cast v6, Lc70/pj;

    if-eqz v6, :cond_5

    invoke-virtual {p0}, Lcom/anthropic/claude/filedownload/OpenDownloadActivity;->B()Lc70/pk;

    move-result-object v9

    if-eqz v9, :cond_5

    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v0, "com.anthropic.claude.filedownload.extra.FILE_EXTENSION"

    invoke-static {p0, v0}, Lg28/c;->Q(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    if-eqz p0, :cond_5

    sget-object v0, Lg25/b4;->B:Ljava/util/Set;

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_9

    const-string v8, ""

    goto :goto_2

    :cond_9
    invoke-static {p0}, Lg25/b4;->D(Ljava/lang/String;)Z

    move-result v0

    const/4 v8, 0x0

    if-eqz v0, :cond_a

    invoke-static {p0}, Lg25/b4;->L(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    :cond_a
    :goto_2
    if-nez v8, :cond_15

    new-instance v8, Lcom/anthropic/claude/core/telemetry/SilentException;

    invoke-static {}, Lp52/v;->P()Lp53/d;

    move-result-object p2

    const/4 v5, 0x0

    :goto_3
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v0

    const/16 v2, 0x41

    if-ge v5, v0, :cond_c

    invoke-virtual {p0, v5}, Ljava/lang/String;->charAt(I)C

    move-result v0

    if-gt v2, v0, :cond_b

    const/16 v1, 0x5b

    if-ge v0, v1, :cond_b

    const-string v0, "uppercase letters"

    invoke-virtual {p2, v0}, Lp53/d;->add(Ljava/lang/Object;)Z

    goto :goto_4

    :cond_b
    add-int/lit8 v5, v5, 0x1

    goto :goto_3

    :cond_c
    :goto_4
    const/4 v0, 0x0

    :goto_5
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v1

    const/4 v7, 0x0

    if-ge v0, v1, :cond_e

    invoke-virtual {p0, v0}, Ljava/lang/String;->charAt(I)C

    move-result v1

    const/16 v5, 0x7f

    if-le v1, v5, :cond_d

    const-string v0, "non-ASCII characters"

    invoke-virtual {p2, v0}, Lp53/d;->add(Ljava/lang/Object;)Z

    goto :goto_6

    :cond_d
    add-int/lit8 v0, v0, 0x1

    goto :goto_5

    :cond_e
    :goto_6
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v0

    if-ge v7, v0, :cond_13

    invoke-virtual {p0, v7}, Ljava/lang/String;->charAt(I)C

    move-result v5

    const/16 v0, 0x7f

    if-gt v5, v0, :cond_12

    const/16 v0, 0x61

    if-gt v0, v5, :cond_f

    const/16 v0, 0x7b

    if-lt v5, v0, :cond_12

    :cond_f
    if-gt v2, v5, :cond_10

    const/16 v0, 0x5b

    if-lt v5, v0, :cond_12

    :cond_10
    const/16 v0, 0x30

    if-gt v0, v5, :cond_11

    const/16 v0, 0x3a

    if-lt v5, v0, :cond_12

    :cond_11
    const-string v0, "other symbols or spaces"

    invoke-virtual {p2, v0}, Lp53/d;->add(Ljava/lang/Object;)Z

    goto :goto_7

    :cond_12
    add-int/lit8 v7, v7, 0x1

    goto :goto_6

    :cond_13
    :goto_7
    invoke-static {p2}, Lp52/v;->J(Ljava/util/List;)Lp53/d;

    move-result-object v0

    invoke-virtual {v0}, Lp53/d;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_14

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v0

    const-string v1, " characters"

    invoke-static {v0, v1}, Lz7/d;->J(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto :goto_8

    :cond_14
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v7

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/16 v5, 0x3f

    invoke-static/range {v0 .. v5}, Lp52/b2;->C9(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lp69/g;I)Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, " characters, with "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    :goto_8
    const-string v1, "Download notification tap not reported to analytics: the notification\'s file extension is not 1 to 10 lowercase letters or digits ("

    const-string v2, "). Check the code that posts download notifications."

    invoke-static {v1, v0, v2}, Ld54/ss;->N(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v8, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    const/4 v0, 0x7

    invoke-static {v8, v4, v4, v0}, Lcom/anthropic/claude/core/telemetry/SilentException;->B(Lcom/anthropic/claude/core/telemetry/SilentException;Lg59/z;Ljava/util/List;I)V

    const/4 v8, 0x0

    :cond_15
    if-eqz v8, :cond_5

    new-instance v5, Lc70/cg;

    move v7, p1

    invoke-direct/range {v5 .. v10}, Lc70/cg;-><init>(Lc70/pj;ILjava/lang/String;Lc70/pk;Ljava/lang/String;)V

    :goto_9
    if-eqz v5, :cond_16

    new-instance v0, Lc68/b9;

    invoke-direct {v0, v11, v4}, Lc68/b9;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v12, v5, v0}, Lc68/b1;->L(Lc70/p;Lc68/bd;)V

    :cond_16
    return-void
.end method

.method public final onCreate(Landroid/os/Bundle;)V
    .locals 14

    .line 1
    invoke-super {p0, p1}, Landroid/app/Activity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    invoke-virtual {v0}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    .line 9
    .line 10
    .line 11
    move-result-object v7

    .line 12
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {v0}, Landroid/content/Intent;->getType()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v8

    .line 20
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 25
    .line 26
    .line 27
    const-string v1, "com.anthropic.claude.filedownload.extra.NOTIFICATION"

    .line 28
    .line 29
    invoke-static {v0, v1}, Lg28/c;->Q(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    const-string v1, "READY_TO_SAVE"

    .line 34
    .line 35
    invoke-static {v0, v1}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    const/4 v13, 0x2

    .line 40
    const/4 p1, 0x0

    .line 41
    if-eqz v0, :cond_1

    .line 42
    .line 43
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    .line 48
    .line 49
    .line 50
    move-result-object v1

    .line 51
    invoke-virtual {v0, v1}, Landroid/content/pm/PackageManager;->getLaunchIntentForPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    if-eqz v0, :cond_0

    .line 56
    .line 57
    invoke-virtual {v0, p1}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 58
    .line 59
    .line 60
    move-result-object v0

    .line 61
    const/high16 v1, 0x200000

    .line 62
    .line 63
    invoke-virtual {v0, v1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 68
    .line 69
    .line 70
    invoke-static {p0, v0}, Lj77/w;->BS(Landroid/app/Activity;Landroid/content/Intent;)V

    .line 71
    .line 72
    .line 73
    sget-object v0, Lg16/q;->C:Lg16/m;

    .line 74
    .line 75
    invoke-virtual {p0, v13, v0}, Lcom/anthropic/claude/filedownload/OpenDownloadActivity;->D(ILg16/m;)V

    .line 76
    .line 77
    .line 78
    goto/16 :goto_8

    .line 79
    .line 80
    :cond_0
    const-string v0, "Required value was null."

    .line 81
    .line 82
    invoke-static {v0}, Lp99/d;->Q(Ljava/lang/String;)V

    .line 83
    .line 84
    .line 85
    return-void

    .line 86
    :cond_1
    const/4 v4, 0x0

    .line 87
    if-eqz v7, :cond_12

    .line 88
    .line 89
    if-eqz v8, :cond_12

    .line 90
    .line 91
    sget-object v10, Lg16/q;->C:Lg16/m;

    .line 92
    .line 93
    const-string v9, ", cause="

    .line 94
    .line 95
    const-string v11, ", uriAuthority="

    .line 96
    .line 97
    sget-object v3, Lk64/k;->CG:Lk64/k;

    .line 98
    .line 99
    const/4 v0, 0x0

    .line 100
    if-eqz v10, :cond_2

    .line 101
    .line 102
    invoke-virtual {v10}, Lg16/m;->J()Lg16/b2;

    .line 103
    .line 104
    .line 105
    move-result-object v0

    .line 106
    const-class v1, Lk64/n;

    .line 107
    .line 108
    invoke-virtual {v0, v1, p1}, Lg16/b2;->J(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object v0

    .line 112
    check-cast v0, Lk64/n;

    .line 113
    .line 114
    :cond_2
    new-instance v1, Landroid/content/Intent;

    .line 115
    .line 116
    const-string v2, "android.intent.action.VIEW"

    .line 117
    .line 118
    invoke-direct {v1, v2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 119
    .line 120
    .line 121
    invoke-virtual {v1, v7, v8}, Landroid/content/Intent;->setDataAndType(Landroid/net/Uri;Ljava/lang/String;)Landroid/content/Intent;

    .line 122
    .line 123
    .line 124
    move-result-object v1

    .line 125
    const v2, 0x10000001

    .line 126
    .line 127
    .line 128
    invoke-virtual {v1, v2}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 129
    .line 130
    .line 131
    move-result-object v12

    .line 132
    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 133
    .line 134
    .line 135
    const/4 v2, 0x0

    .line 136
    const/4 v5, 0x0

    .line 137
    const/16 v6, 0x1a

    .line 138
    .line 139
    :try_start_0
    invoke-static {v7, p0}, Lg72/l;->L(Landroid/net/Uri;Landroid/content/Context;)Z

    .line 140
    .line 141
    .line 142
    move-result v1

    .line 143
    if-eqz v1, :cond_3

    .line 144
    .line 145
    invoke-virtual {p0, v10}, Lcom/anthropic/claude/filedownload/OpenDownloadActivity;->C(Lg16/m;)Z

    .line 146
    .line 147
    .line 148
    move-result v1

    .line 149
    if-eqz v1, :cond_3

    .line 150
    .line 151
    if-eqz v0, :cond_5

    .line 152
    .line 153
    const v1, 0x7f1428db

    .line 154
    .line 155
    .line 156
    invoke-static/range {v0 .. v6}, Lj78/cf;->CK(Lk64/n;ILjava/util/List;Lk64/k;Lk64/l;ZI)V
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 157
    .line 158
    .line 159
    goto :goto_2

    .line 160
    :catch_0
    move-exception v1

    .line 161
    goto :goto_1

    .line 162
    :catch_1
    move-exception v1

    .line 163
    const/4 v12, 0x1

    .line 164
    goto :goto_3

    .line 165
    :cond_3
    :try_start_1
    invoke-virtual {p0, v12}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_1
    .catch Landroid/content/ActivityNotFoundException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/lang/SecurityException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 166
    .line 167
    .line 168
    const/4 v0, 0x2

    .line 169
    goto/16 :goto_7

    .line 170
    .line 171
    :catch_2
    :try_start_2
    invoke-static {v7, p0}, Lg72/l;->L(Landroid/net/Uri;Landroid/content/Context;)Z

    .line 172
    .line 173
    .line 174
    move-result v1

    .line 175
    invoke-static {p0, v7, v8, v1, p1}, Lk28/b;->R(Landroid/content/Context;Landroid/net/Uri;Ljava/lang/String;ZLjava/lang/String;)Landroid/content/Intent;

    .line 176
    .line 177
    .line 178
    move-result-object v1

    .line 179
    invoke-virtual {p0, v1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    .line 180
    .line 181
    .line 182
    if-eqz v0, :cond_4

    .line 183
    .line 184
    const v1, 0x7f1428da

    .line 185
    .line 186
    .line 187
    invoke-static/range {v0 .. v6}, Lj78/cf;->CK(Lk64/n;ILjava/util/List;Lk64/k;Lk64/l;ZI)V
    :try_end_2
    .catch Ljava/lang/SecurityException; {:try_start_2 .. :try_end_2} :catch_3
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 188
    .line 189
    .line 190
    goto :goto_0

    .line 191
    :catch_3
    move-exception v1

    .line 192
    const/4 v12, 0x2

    .line 193
    goto :goto_3

    .line 194
    :cond_4
    :goto_0
    const/4 v0, 0x3

    .line 195
    goto/16 :goto_7

    .line 196
    .line 197
    :goto_1
    new-instance v12, Lcom/anthropic/claude/core/telemetry/SilentException;

    .line 198
    .line 199
    invoke-static {v7}, Lh34/j1;->W(Landroid/net/Uri;)Ljava/lang/String;

    .line 200
    .line 201
    .line 202
    move-result-object v7

    .line 203
    invoke-static {v1}, Li3/b;->B4(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    move-result-object v1

    .line 207
    const-string v13, "Download notification: failed to open or share the file: mimeType="

    .line 208
    .line 209
    invoke-static {v13, v8, v11, v7, v9}, Ld2/fn;->P(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 210
    .line 211
    .line 212
    move-result-object v7

    .line 213
    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 214
    .line 215
    .line 216
    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 217
    .line 218
    .line 219
    move-result-object v1

    .line 220
    invoke-direct {v12, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 221
    .line 222
    .line 223
    const/4 v1, 0x7

    .line 224
    invoke-static {v12, p1, p1, v1}, Lcom/anthropic/claude/core/telemetry/SilentException;->B(Lcom/anthropic/claude/core/telemetry/SilentException;Lg59/z;Ljava/util/List;I)V

    .line 225
    .line 226
    .line 227
    if-eqz v0, :cond_5

    .line 228
    .line 229
    const v1, 0x7f1428db

    .line 230
    .line 231
    .line 232
    invoke-static/range {v0 .. v6}, Lj78/cf;->CK(Lk64/n;ILjava/util/List;Lk64/k;Lk64/l;ZI)V

    .line 233
    .line 234
    .line 235
    :cond_5
    :goto_2
    const/4 v0, 0x4

    .line 236
    goto/16 :goto_7

    .line 237
    .line 238
    :goto_3
    new-instance v4, Lcom/anthropic/claude/core/telemetry/SilentException;

    .line 239
    .line 240
    invoke-static {v7}, Lh34/j1;->W(Landroid/net/Uri;)Ljava/lang/String;

    .line 241
    .line 242
    .line 243
    move-result-object v2

    .line 244
    invoke-static {v1}, Li3/b;->B4(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 245
    .line 246
    .line 247
    move-result-object v1

    .line 248
    const-string v3, "Download notification: file no longer readable: mimeType="

    .line 249
    .line 250
    invoke-static {v3, v8, v11, v2, v9}, Ld2/fn;->P(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 251
    .line 252
    .line 253
    move-result-object v2

    .line 254
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 255
    .line 256
    .line 257
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 258
    .line 259
    .line 260
    move-result-object v1

    .line 261
    invoke-direct {v4, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 262
    .line 263
    .line 264
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 265
    .line 266
    .line 267
    move-result-object v1

    .line 268
    invoke-virtual {v1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 269
    .line 270
    .line 271
    move-result-object v6

    .line 272
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    .line 273
    .line 274
    .line 275
    move-result-object v3

    .line 276
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 277
    .line 278
    .line 279
    const-string v1, "com.anthropic.claude.filedownload.extra.POSTED_AT"

    .line 280
    .line 281
    invoke-static {v3, v1}, Lg28/c;->R(Landroid/content/Intent;Ljava/lang/String;)Z

    .line 282
    .line 283
    .line 284
    move-result v2

    .line 285
    if-nez v2, :cond_6

    .line 286
    .line 287
    const/4 v3, 0x0

    .line 288
    :cond_6
    if-eqz v3, :cond_7

    .line 289
    .line 290
    const-wide/16 v8, 0x0

    .line 291
    .line 292
    invoke-static {v3, v1, v8, v9}, Lg28/c;->J(Landroid/content/Intent;Ljava/lang/String;J)J

    .line 293
    .line 294
    .line 295
    move-result-wide v1

    .line 296
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 297
    .line 298
    .line 299
    move-result-object v5

    .line 300
    :cond_7
    const/4 v3, 0x0

    .line 301
    if-eqz v10, :cond_8

    .line 302
    .line 303
    invoke-virtual {v10}, Lg16/m;->J()Lg16/b2;

    .line 304
    .line 305
    .line 306
    move-result-object v1

    .line 307
    const-class v2, Lg62/c;

    .line 308
    .line 309
    invoke-virtual {v1, v2, p1}, Lg16/b2;->J(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    .line 310
    .line 311
    .line 312
    move-result-object v1

    .line 313
    check-cast v1, Lg62/c;

    .line 314
    .line 315
    if-eqz v1, :cond_8

    .line 316
    .line 317
    invoke-interface {v1}, Lg62/c;->D()J

    .line 318
    .line 319
    .line 320
    move-result-wide v1

    .line 321
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 322
    .line 323
    .line 324
    move-result-object v3

    .line 325
    :cond_8
    invoke-virtual {p0}, Lcom/anthropic/claude/filedownload/OpenDownloadActivity;->B()Lc70/pk;

    .line 326
    .line 327
    .line 328
    move-result-object v8

    .line 329
    const/4 v1, 0x1

    .line 330
    if-eq v12, v1, :cond_a

    .line 331
    .line 332
    if-ne v12, v13, :cond_9

    .line 333
    .line 334
    const-string v1, "SHARE_SHEET"

    .line 335
    .line 336
    goto :goto_4

    .line 337
    :cond_9
    throw p1

    .line 338
    :cond_a
    const-string v1, "VIEWER"

    .line 339
    .line 340
    :goto_4
    sget-object v9, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    .line 341
    .line 342
    invoke-virtual {v1, v9}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 343
    .line 344
    .line 345
    move-result-object v1

    .line 346
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 347
    .line 348
    .line 349
    new-instance v11, Lp51/k;

    .line 350
    .line 351
    const-string v2, "download_refused_start"

    .line 352
    .line 353
    invoke-direct {v11, v2, v1}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 354
    .line 355
    .line 356
    if-eqz v8, :cond_b

    .line 357
    .line 358
    invoke-virtual {v8}, Ljava/lang/Enum;->name()Ljava/lang/String;

    .line 359
    .line 360
    .line 361
    move-result-object v1

    .line 362
    if-eqz v1, :cond_b

    .line 363
    .line 364
    invoke-virtual {v1, v9}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    .line 365
    .line 366
    .line 367
    move-result-object v1

    .line 368
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 369
    .line 370
    .line 371
    goto :goto_5

    .line 372
    :cond_b
    const-string v1, "unknown"

    .line 373
    .line 374
    :goto_5
    new-instance v9, Lp51/k;

    .line 375
    .line 376
    const-string v2, "download_tap_source"

    .line 377
    .line 378
    invoke-direct {v9, v2, v1}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 379
    .line 380
    .line 381
    sget v1, Lh34/cd;->C:I

    .line 382
    .line 383
    const-string v8, "posted_age_unknown"

    .line 384
    .line 385
    if-nez v5, :cond_c

    .line 386
    .line 387
    new-instance v3, Lp51/k;

    .line 388
    .line 389
    const-string v1, "not_recorded"

    .line 390
    .line 391
    invoke-direct {v3, v8, v1}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 392
    .line 393
    .line 394
    goto :goto_6

    .line 395
    :cond_c
    if-nez v3, :cond_d

    .line 396
    .line 397
    new-instance v3, Lp51/k;

    .line 398
    .line 399
    const-string v1, "no_clock"

    .line 400
    .line 401
    invoke-direct {v3, v8, v1}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 402
    .line 403
    .line 404
    goto :goto_6

    .line 405
    :cond_d
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 406
    .line 407
    .line 408
    move-result-wide v1

    .line 409
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    .line 410
    .line 411
    .line 412
    move-result-wide v12

    .line 413
    cmp-long v1, v1, v12

    .line 414
    .line 415
    if-gez v1, :cond_e

    .line 416
    .line 417
    new-instance v3, Lp51/k;

    .line 418
    .line 419
    const-string v1, "clock_moved_back"

    .line 420
    .line 421
    invoke-direct {v3, v8, v1}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 422
    .line 423
    .line 424
    goto :goto_6

    .line 425
    :cond_e
    sget-object v1, Lp80/j;->CG:Lp80/h;

    .line 426
    .line 427
    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    .line 428
    .line 429
    .line 430
    move-result-wide v1

    .line 431
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    .line 432
    .line 433
    .line 434
    move-result-wide v12

    .line 435
    sub-long/2addr v1, v12

    .line 436
    sget-object v3, Lp80/m;->CJ:Lp80/m;

    .line 437
    .line 438
    invoke-static {v1, v2, v3}, Lp80/l;->X(JLp80/m;)J

    .line 439
    .line 440
    .line 441
    move-result-wide v1

    .line 442
    sget-object v3, Lp80/m;->CL:Lp80/m;

    .line 443
    .line 444
    invoke-static {v1, v2, v3}, Lp80/j;->B6(JLp80/m;)J

    .line 445
    .line 446
    .line 447
    move-result-wide v1

    .line 448
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 449
    .line 450
    .line 451
    move-result-object v1

    .line 452
    new-instance v3, Lp51/k;

    .line 453
    .line 454
    const-string v2, "posted_minutes_ago"

    .line 455
    .line 456
    invoke-direct {v3, v2, v1}, Lp51/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 457
    .line 458
    .line 459
    :goto_6
    filled-new-array {v11, v9, v3}, [Lp51/k;

    .line 460
    .line 461
    .line 462
    move-result-object v1

    .line 463
    invoke-static {v1}, Lp52/bk;->BC([Lp51/k;)Ljava/util/Map;

    .line 464
    .line 465
    .line 466
    move-result-object v5

    .line 467
    const/4 v11, 0x0

    .line 468
    if-eqz v10, :cond_f

    .line 469
    .line 470
    invoke-virtual {v10}, Lg16/m;->J()Lg16/b2;

    .line 471
    .line 472
    .line 473
    move-result-object v1

    .line 474
    const-class v2, Lg12/b;

    .line 475
    .line 476
    invoke-virtual {v1, v2, p1}, Lg16/b2;->J(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    .line 477
    .line 478
    .line 479
    move-result-object v11

    .line 480
    check-cast v11, Lg12/b;

    .line 481
    .line 482
    :cond_f
    const/4 v1, 0x0

    .line 483
    if-eqz v10, :cond_10

    .line 484
    .line 485
    invoke-virtual {v10}, Lg16/m;->J()Lg16/b2;

    .line 486
    .line 487
    .line 488
    move-result-object v1

    .line 489
    const-class v2, Lg12/j;

    .line 490
    .line 491
    invoke-virtual {v1, v2, p1}, Lg16/b2;->J(Ljava/lang/Class;Lg16/b0;)Ljava/lang/Object;

    .line 492
    .line 493
    .line 494
    move-result-object v1

    .line 495
    check-cast v1, Lg12/j;

    .line 496
    .line 497
    :cond_10
    if-eqz v11, :cond_11

    .line 498
    .line 499
    if-eqz v1, :cond_11

    .line 500
    .line 501
    invoke-interface {v1}, Lg12/j;->C()Lp90/b4;

    .line 502
    .line 503
    .line 504
    move-result-object v1

    .line 505
    new-instance v3, Ld48/cm;

    .line 506
    .line 507
    move-object v8, v0

    .line 508
    const/16 v9, 0x16

    .line 509
    .line 510
    invoke-direct/range {v3 .. v9}, Ld48/cm;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;B)V

    .line 511
    .line 512
    .line 513
    const/4 v0, 0x2

    .line 514
    invoke-static {v11, v1, p1, v3, v0}, Lp90/b9;->BF(Lp90/b8;Lp58/k;ILp69/j;I)Lp90/cx;

    .line 515
    .line 516
    .line 517
    goto/16 :goto_2

    .line 518
    .line 519
    :cond_11
    invoke-static {v4, v5, p1, v0}, Lh34/j1;->B6(Lcom/anthropic/claude/core/telemetry/SilentException;Ljava/util/Map;ILk64/n;)V

    .line 520
    .line 521
    .line 522
    goto/16 :goto_2

    .line 523
    .line 524
    :goto_7
    invoke-virtual {p0, v0, v10}, Lcom/anthropic/claude/filedownload/OpenDownloadActivity;->D(ILg16/m;)V

    .line 525
    .line 526
    .line 527
    goto :goto_8

    .line 528
    :cond_12
    sget-object v0, Lg59/b1;->B:Lg59/b1;

    .line 529
    .line 530
    sget-object v0, Lg59/z;->CH:Lg59/z;

    .line 531
    .line 532
    new-array v2, p1, [Lg59/b2;

    .line 533
    .line 534
    const-string v1, "Download notification tapped without its file"

    .line 535
    .line 536
    const/4 v3, 0x0

    .line 537
    const/16 v5, 0x38

    .line 538
    .line 539
    invoke-static/range {v0 .. v5}, Lg59/b1;->K(Lg59/z;Ljava/lang/String;[Lg59/b2;Ljava/lang/Enum;Ljava/util/List;I)V

    .line 540
    .line 541
    .line 542
    :goto_8
    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    .line 543
    .line 544
    .line 545
    return-void
.end method
