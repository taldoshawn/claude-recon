.class public final Lcom/anthropic/voiceclient/VoiceRedial;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final B:[J

.field public final C:[J


# direct methods
.method public constructor <init>(Ll37/b0;)V
    .locals 19

    .line 1
    invoke-direct/range {p0 .. p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/16 v0, 0x10

    .line 5
    .line 6
    new-array v0, v0, [J

    .line 7
    .line 8
    move-object/from16 v1, p0

    .line 9
    .line 10
    iput-object v0, v1, Lcom/anthropic/voiceclient/VoiceRedial;->C:[J

    .line 11
    .line 12
    sget-boolean v0, Ll37/n;->B:Z

    .line 13
    .line 14
    if-eqz v0, :cond_0

    .line 15
    .line 16
    move-object/from16 v1, p1

    .line 17
    .line 18
    iget v0, v1, Ll37/b0;->B:I

    .line 19
    .line 20
    move/from16 v18, v0

    .line 21
    .line 22
    iget-wide v2, v1, Ll37/b0;->D:J

    .line 23
    .line 24
    iget-wide v4, v1, Ll37/b0;->F:J

    .line 25
    .line 26
    iget-wide v6, v1, Ll37/b0;->H:D

    .line 27
    .line 28
    iget-wide v8, v1, Ll37/b0;->J:D

    .line 29
    .line 30
    iget v10, v1, Ll37/b0;->C:I

    .line 31
    .line 32
    iget-wide v11, v1, Ll37/b0;->G:J

    .line 33
    .line 34
    iget-boolean v13, v1, Ll37/b0;->K:Z

    .line 35
    .line 36
    iget-object v14, v1, Ll37/b0;->L:[I

    .line 37
    .line 38
    iget-object v15, v1, Ll37/b0;->M:[I

    .line 39
    .line 40
    iget-object v0, v1, Ll37/b0;->N:[I

    .line 41
    .line 42
    move-object/from16 v16, v0

    .line 43
    .line 44
    iget-object v0, v1, Ll37/b0;->P:[I

    .line 45
    .line 46
    move-object/from16 v17, v0

    .line 47
    .line 48
    move/from16 v0, v18

    .line 49
    .line 50
    const/4 v1, 0x0

    .line 51
    invoke-static/range {v0 .. v17}, Lcom/anthropic/voiceclient/VoiceRedial;->nativeOptions(IIJJDDIJZ[I[I[I[I)[J

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    move-object/from16 v2, p0

    .line 56
    .line 57
    iput-object v0, v2, Lcom/anthropic/voiceclient/VoiceRedial;->B:[J

    .line 58
    .line 59
    move-object v0, v2

    .line 60
    const-wide/16 v2, 0x0

    .line 61
    .line 62
    move-wide v4, v2

    .line 63
    move-wide v6, v2

    .line 64
    move-wide v8, v2

    .line 65
    invoke-virtual/range {v0 .. v9}, Lcom/anthropic/voiceclient/VoiceRedial;->G(IJJJJ)J

    .line 66
    .line 67
    .line 68
    return-void

    .line 69
    :cond_0
    const-string v0, "libvoiceclient is not available in this process"

    .line 70
    .line 71
    invoke-static {v0}, Lp99/d;->Q(Ljava/lang/String;)V

    .line 72
    .line 73
    .line 74
    const/4 v0, 0x0

    .line 75
    throw v0
.end method

.method public static D(Z)J
    .locals 2

    if-eqz p0, :cond_0

    const-wide/16 v0, 0x1

    return-wide v0

    :cond_0
    const-wide/16 v0, 0x0

    return-wide v0
.end method

.method private static native nativeOptions(IIJJDDIJZ[I[I[I[I)[J
.end method

.method private static native nativeStep([J[JIJJJJLjava/lang/String;)J
.end method


# virtual methods
.method public final B(ILjava/lang/String;ZZI)I
    .locals 10

    int-to-long v4, p1

    invoke-static {p3}, Lcom/anthropic/voiceclient/VoiceRedial;->D(Z)J

    move-result-wide v6

    invoke-static {p4}, Lcom/anthropic/voiceclient/VoiceRedial;->D(Z)J

    move-result-wide v8

    int-to-long p3, p5

    iget-object v1, p0, Lcom/anthropic/voiceclient/VoiceRedial;->B:[J

    iget-object v2, p0, Lcom/anthropic/voiceclient/VoiceRedial;->C:[J

    move-wide p0, p3

    const/4 v3, 0x6

    invoke-static/range {v1 .. v12}, Lcom/anthropic/voiceclient/VoiceRedial;->nativeStep([J[JIJJJJLjava/lang/String;)J

    move-result-wide v0

    long-to-int v0, v0

    return v0
.end method

.method public final C(ZZ)Z
    .locals 12

    invoke-static {p1}, Lcom/anthropic/voiceclient/VoiceRedial;->D(Z)J

    move-result-wide v3

    invoke-static {p2}, Lcom/anthropic/voiceclient/VoiceRedial;->D(Z)J

    move-result-wide v5

    iget-object v0, p0, Lcom/anthropic/voiceclient/VoiceRedial;->B:[J

    const/4 v1, 0x0

    const/4 v2, 0x2

    const-wide/16 v7, 0x0

    move-wide v9, v7

    const/4 v11, 0x0

    invoke-static/range {v0 .. v11}, Lcom/anthropic/voiceclient/VoiceRedial;->nativeStep([J[JIJJJJLjava/lang/String;)J

    move-result-wide v0

    cmp-long v0, v0, v7

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    return v11
.end method

.method public final F(I)Z
    .locals 12

    int-to-long v3, p1

    iget-object v0, p0, Lcom/anthropic/voiceclient/VoiceRedial;->B:[J

    const/4 v1, 0x0

    const/4 v2, 0x1

    const-wide/16 v5, 0x0

    move-wide v7, v5

    move-wide v9, v5

    const/4 v11, 0x0

    invoke-static/range {v0 .. v11}, Lcom/anthropic/voiceclient/VoiceRedial;->nativeStep([J[JIJJJJLjava/lang/String;)J

    move-result-wide v0

    cmp-long v0, v0, v5

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    return v11
.end method

.method public final G(IJJJJ)J
    .locals 6

    iget-object v1, p0, Lcom/anthropic/voiceclient/VoiceRedial;->C:[J

    iget-object v0, p0, Lcom/anthropic/voiceclient/VoiceRedial;->B:[J

    move v2, p1

    move-wide v3, p2

    move-wide v5, p4

    move-wide p1, p6

    move-wide p3, p8

    const/4 p5, 0x0

    invoke-static/range {v0 .. v11}, Lcom/anthropic/voiceclient/VoiceRedial;->nativeStep([J[JIJJJJLjava/lang/String;)J

    move-result-wide v0

    return-wide v0
.end method
