.class public final Lcom/anthropic/voiceclient/VoiceCapture;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/AutoCloseable;


# instance fields
.field public final CF:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

.field public CG:J


# direct methods
.method public constructor <init>(JJLl37/j;)V
    .locals 36

    .line 1
    invoke-direct/range {p0 .. p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;-><init>()V

    .line 7
    .line 8
    .line 9
    move-object/from16 v1, p0

    .line 10
    .line 11
    iput-object v0, v1, Lcom/anthropic/voiceclient/VoiceCapture;->CF:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    .line 12
    .line 13
    sget-boolean v0, Ll37/n;->B:Z

    .line 14
    .line 15
    const/16 v33, 0x0

    .line 16
    .line 17
    if-eqz v0, :cond_3

    .line 18
    .line 19
    const-wide/16 v34, 0x0

    .line 20
    .line 21
    cmp-long v0, p1, v34

    .line 22
    .line 23
    if-eqz v0, :cond_2

    .line 24
    .line 25
    cmp-long v0, p3, v34

    .line 26
    .line 27
    if-eqz v0, :cond_1

    .line 28
    .line 29
    move-object/from16 v1, p5

    .line 30
    .line 31
    iget-boolean v4, v1, Ll37/j;->B:Z

    .line 32
    .line 33
    iget-boolean v5, v1, Ll37/j;->C:Z

    .line 34
    .line 35
    iget-boolean v6, v1, Ll37/j;->D:Z

    .line 36
    .line 37
    iget v7, v1, Ll37/j;->G:I

    .line 38
    .line 39
    iget-boolean v8, v1, Ll37/j;->F:Z

    .line 40
    .line 41
    iget v9, v1, Ll37/j;->H:F

    .line 42
    .line 43
    iget v10, v1, Ll37/j;->J:I

    .line 44
    .line 45
    iget v11, v1, Ll37/j;->K:I

    .line 46
    .line 47
    iget v12, v1, Ll37/j;->L:I

    .line 48
    .line 49
    iget v13, v1, Ll37/j;->M:I

    .line 50
    .line 51
    iget v14, v1, Ll37/j;->N:I

    .line 52
    .line 53
    iget-boolean v15, v1, Ll37/j;->S:Z

    .line 54
    .line 55
    iget v0, v1, Ll37/j;->P:I

    .line 56
    .line 57
    move/from16 v16, v0

    .line 58
    .line 59
    iget v0, v1, Ll37/j;->Q:I

    .line 60
    .line 61
    move/from16 v17, v0

    .line 62
    .line 63
    iget v0, v1, Ll37/j;->R:I

    .line 64
    .line 65
    move/from16 v18, v0

    .line 66
    .line 67
    iget v0, v1, Ll37/j;->T:I

    .line 68
    .line 69
    move/from16 v19, v0

    .line 70
    .line 71
    iget-short v0, v1, Ll37/j;->V:S

    .line 72
    .line 73
    move/from16 v20, v0

    .line 74
    .line 75
    iget-byte v0, v1, Ll37/j;->W:B

    .line 76
    .line 77
    move/from16 v21, v0

    .line 78
    .line 79
    iget-boolean v0, v1, Ll37/j;->X:Z

    .line 80
    .line 81
    move/from16 v22, v0

    .line 82
    .line 83
    iget-short v0, v1, Ll37/j;->Z:S

    .line 84
    .line 85
    move/from16 v23, v0

    .line 86
    .line 87
    iget v0, v1, Ll37/j;->B0:I

    .line 88
    .line 89
    move/from16 v24, v0

    .line 90
    .line 91
    iget-boolean v0, v1, Ll37/j;->B1:Z

    .line 92
    .line 93
    move/from16 v29, v0

    .line 94
    .line 95
    iget-boolean v0, v1, Ll37/j;->B2:Z

    .line 96
    .line 97
    move/from16 v31, v0

    .line 98
    .line 99
    iget v0, v1, Ll37/j;->B3:I

    .line 100
    .line 101
    and-int/lit8 v32, v0, 0xf

    .line 102
    .line 103
    move-wide/from16 v0, p1

    .line 104
    .line 105
    move-wide/from16 v2, p3

    .line 106
    .line 107
    const/16 v25, 0x1

    .line 108
    .line 109
    const/16 v26, 0x64

    .line 110
    .line 111
    const/16 v27, 0x14

    .line 112
    .line 113
    const/16 v28, 0xfa0

    .line 114
    .line 115
    const/16 v30, 0x1e

    .line 116
    .line 117
    invoke-static/range {v0 .. v32}, Lcom/anthropic/voiceclient/VoiceCapture;->nativeCreate(JJZZZIZFIIIIIZIIIIIIIIIZIIIZIZI)J

    .line 118
    .line 119
    .line 120
    move-result-wide v0

    .line 121
    move-object/from16 v2, p0

    .line 122
    .line 123
    iput-wide v0, v2, Lcom/anthropic/voiceclient/VoiceCapture;->CG:J

    .line 124
    .line 125
    cmp-long v0, v0, v34

    .line 126
    .line 127
    if-eqz v0, :cond_0

    .line 128
    .line 129
    return-void

    .line 130
    :cond_0
    new-instance v3, Ljava/lang/StringBuilder;

    .line 131
    .line 132
    const-string v0, "VoiceCapture could not be created (sampleRate="

    .line 133
    .line 134
    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 135
    .line 136
    .line 137
    move-object/from16 v1, p5

    .line 138
    .line 139
    iget v0, v1, Ll37/j;->J:I

    .line 140
    .line 141
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 142
    .line 143
    .line 144
    const-string v0, ", frameSamples="

    .line 145
    .line 146
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 147
    .line 148
    .line 149
    iget v0, v1, Ll37/j;->T:I

    .line 150
    .line 151
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 152
    .line 153
    .line 154
    const-string v0, ", ringMs="

    .line 155
    .line 156
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 157
    .line 158
    .line 159
    iget-short v0, v1, Ll37/j;->V:S

    .line 160
    .line 161
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 162
    .line 163
    .line 164
    const-string v0, ", maxBacklogMs="

    .line 165
    .line 166
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 167
    .line 168
    .line 169
    iget-byte v0, v1, Ll37/j;->W:B

    .line 170
    .line 171
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 172
    .line 173
    .line 174
    const-string v0, ", packetQueue="

    .line 175
    .line 176
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 177
    .line 178
    .line 179
    iget-boolean v0, v1, Ll37/j;->X:Z

    .line 180
    .line 181
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 182
    .line 183
    .line 184
    const-string v0, ", holdMs="

    .line 185
    .line 186
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 187
    .line 188
    .line 189
    iget-short v0, v1, Ll37/j;->Z:S

    .line 190
    .line 191
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 192
    .line 193
    .line 194
    const-string v0, ", threadNice="

    .line 195
    .line 196
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 197
    .line 198
    .line 199
    iget v0, v1, Ll37/j;->B0:I

    .line 200
    .line 201
    const-string v1, ", undatedGuardMs=100, dateMarginMs=20, mostAudioHeldMs=4000, apmMemoryMs=30). Either one of these, or one of the Opus encoder\'s settings, is out of the range that VoiceCapture.Settings names, or libanthropic_apm or libanthropic_opus is too old for this libvoiceclient"

    .line 202
    .line 203
    invoke-static {v3, v1, v0}, Ld98/fq;->M(Ljava/lang/StringBuilder;Ljava/lang/String;I)Ljava/lang/String;

    .line 204
    .line 205
    .line 206
    move-result-object v0

    .line 207
    invoke-static {v0}, Lp99/d;->B3(Ljava/lang/String;)V

    .line 208
    .line 209
    .line 210
    throw v33

    .line 211
    :cond_1
    const-string v0, "opusEncoderApi is 0: libanthropic_opus is not loaded, or is too old to have OpusEncoder.nativeApi()"

    .line 212
    .line 213
    invoke-static {v0}, Lp99/d;->B3(Ljava/lang/String;)V

    .line 214
    .line 215
    .line 216
    throw v33

    .line 217
    :cond_2
    const-string v0, "apmApi is 0: libanthropic_apm is not loaded, or is too old to have AudioProcessor.cInterface()"

    .line 218
    .line 219
    invoke-static {v0}, Lp99/d;->B3(Ljava/lang/String;)V

    .line 220
    .line 221
    .line 222
    throw v33

    .line 223
    :cond_3
    const-string v0, "libvoiceclient is not available in this process"

    .line 224
    .line 225
    invoke-static {v0}, Lp99/d;->Q(Ljava/lang/String;)V

    .line 226
    .line 227
    .line 228
    throw v33
.end method

.method public static bridge synthetic B(JZ)V
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/anthropic/voiceclient/VoiceCapture;->nativeAppSound(JZ)V

    return-void
.end method

.method public static bridge synthetic B4(IJ)V
    .locals 0

    invoke-static {p1, p2, p0}, Lcom/anthropic/voiceclient/VoiceCapture;->nativeWithheld(JI)V

    return-void
.end method

.method public static BC()J
    .locals 2

    sget-boolean v0, Ll37/n;->B:Z

    if-eqz v0, :cond_0

    invoke-static {}, Lcom/anthropic/voiceclient/VoiceCapture;->nativeDeviceApi()J

    move-result-wide v0

    return-wide v0

    :cond_0
    const-wide/16 v0, 0x0

    return-wide v0
.end method

.method public static synthetic BH(JJ)J
    .locals 2

    invoke-static {p0, p1, p2, p3}, Lcom/anthropic/voiceclient/VoiceCapture;->nativeIsHeardBy(JJ)Z

    move-result v0

    if-eqz v0, :cond_0

    const-wide/16 v0, 0x1

    return-wide v0

    :cond_0
    const-wide/16 v0, 0x0

    return-wide v0
.end method

.method public static bridge synthetic F(J[D)I
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/anthropic/voiceclient/VoiceCapture;->nativeNextReport(J[D)I

    move-result p0

    return p0
.end method

.method public static bridge synthetic J(J)V
    .locals 0

    invoke-static {p0, p1}, Lcom/anthropic/voiceclient/VoiceCapture;->nativeRelease(J)V

    return-void
.end method

.method public static bridge synthetic S(IIJZ)Z
    .locals 0

    invoke-static {p2, p3, p0, p4, p1}, Lcom/anthropic/voiceclient/VoiceCapture;->nativeRouteIs(JIZI)Z

    move-result p0

    return p0
.end method

.method public static bridge synthetic W(J)I
    .locals 0

    invoke-static {p0, p1}, Lcom/anthropic/voiceclient/VoiceCapture;->nativeRoutesForgotten(J)I

    move-result p0

    return p0
.end method

.method private static native nativeAllowOnDelivery(JJJ)I
.end method

.method private static native nativeAllowUntil(JJJ)Z
.end method

.method private static native nativeAppSound(JZ)V
.end method

.method private static native nativeAwaitEvents(JI)I
.end method

.method private static native nativeCreate(JJZZZIZFIIIIIZIIIIIIIIIZIIIZIZI)J
.end method

.method private static native nativeDeviceApi()J
.end method

.method private static native nativeIsHeardBy(JJ)Z
.end method

.method private static native nativeMeasureReplies(JJJ)Z
.end method

.method private static native nativeMeters(J[D)I
.end method

.method private static native nativeMostFrames(JZ)I
.end method

.method private static native nativeNextReport(J[D)I
.end method

.method private static native nativeNoteAnswer(JJ)Z
.end method

.method private static native nativeReadPacket(J[BI)I
.end method

.method private static native nativeRelease(J)V
.end method

.method private static native nativeReportTotals(J[D)I
.end method

.method private static native nativeRetain(J)V
.end method

.method private static native nativeRevoke(J)V
.end method

.method private static native nativeRouteIs(JIZI)Z
.end method

.method private static native nativeRoutesForgotten(J)I
.end method

.method private static native nativeSendTo(JIJ)V
.end method

.method private static native nativeShut(J)V
.end method

.method private static native nativeStats(J)[J
.end method

.method private static native nativeWithheld(JI)V
.end method


# virtual methods
.method public final B5(JJ)I
    .locals 4

    iget-object v2, p0, Lcom/anthropic/voiceclient/VoiceCapture;->CF:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v2}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V

    :try_start_0
    iget-wide v3, p0, Lcom/anthropic/voiceclient/VoiceCapture;->CG:J

    const-wide/16 v0, 0x0

    cmp-long v0, v3, v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-static/range {v3 .. v8}, Lcom/anthropic/voiceclient/VoiceCapture;->nativeAllowOnDelivery(JJJ)I

    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_0
    invoke-virtual {v2}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    return v1

    :catchall_0
    move-exception v0

    invoke-virtual {v2}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    throw v0
.end method

.method public final B9(I)I
    .locals 6

    iget-object v3, p0, Lcom/anthropic/voiceclient/VoiceCapture;->CF:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v3}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V

    :try_start_0
    iget-wide v0, p0, Lcom/anthropic/voiceclient/VoiceCapture;->CG:J

    const-wide/16 v4, 0x0

    cmp-long v2, v0, v4

    const/4 v4, 0x4

    if-eqz v2, :cond_0

    invoke-static {v0, v1, p1}, Lcom/anthropic/voiceclient/VoiceCapture;->nativeAwaitEvents(JI)I

    move-result v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_0
    invoke-virtual {v3}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    return v4

    :catchall_0
    move-exception v0

    invoke-virtual {v3}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    throw v0
.end method

.method public final BG()J
    .locals 6

    iget-object v3, p0, Lcom/anthropic/voiceclient/VoiceCapture;->CF:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v3}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V

    :try_start_0
    iget-wide v0, p0, Lcom/anthropic/voiceclient/VoiceCapture;->CG:J

    const-wide/16 v4, 0x0

    cmp-long v2, v0, v4

    if-eqz v2, :cond_0

    invoke-static {v0, v1}, Lcom/anthropic/voiceclient/VoiceCapture;->nativeRetain(J)V

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    :goto_0
    iget-wide v0, p0, Lcom/anthropic/voiceclient/VoiceCapture;->CG:J
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v3}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v2

    invoke-virtual {v2}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    return-wide v0

    :goto_1
    invoke-virtual {v3}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    throw v0
.end method

.method public final BM(Lcom/anthropic/voiceclient/VoicePlayout;)Ll37/h;
    .locals 11

    const/4 v8, 0x0

    if-nez p1, :cond_0

    return-object v8

    :cond_0
    iget-object v6, p0, Lcom/anthropic/voiceclient/VoiceCapture;->CF:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v6}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V

    :try_start_0
    iget-wide v0, p0, Lcom/anthropic/voiceclient/VoiceCapture;->CG:J

    const-wide/16 v9, 0x0

    cmp-long v2, v0, v9

    if-eqz v2, :cond_4

    iget-object v7, p1, Lcom/anthropic/voiceclient/VoicePlayout;->CF:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v7}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v2

    invoke-virtual {v2}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    iget-boolean v4, p1, Lcom/anthropic/voiceclient/VoicePlayout;->CH:Z

    move-wide v2, v9

    if-eqz v4, :cond_1

    iget-wide v2, p1, Lcom/anthropic/voiceclient/VoicePlayout;->CG:J

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_1
    :goto_0
    cmp-long v4, v2, v9

    if-eqz v4, :cond_2

    move-wide v4, v9

    invoke-static/range {v0 .. v5}, Lcom/anthropic/voiceclient/VoiceCapture;->nativeMeasureReplies(JJJ)Z

    move-result v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    const-wide/16 v3, 0x1

    if-nez v2, :cond_3

    :cond_2
    move-wide v3, v9

    :cond_3
    :try_start_2
    invoke-virtual {v7}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v2

    invoke-virtual {v2}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    cmp-long v2, v3, v9

    if-eqz v2, :cond_4

    invoke-static {v0, v1}, Lcom/anthropic/voiceclient/VoiceCapture;->nativeRetain(J)V

    new-instance v2, Ll37/h;

    invoke-direct {v2, v0, v1}, Ll37/h;-><init>(J)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    invoke-virtual {v6}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    return-object v2

    :catchall_1
    move-exception v0

    goto :goto_2

    :goto_1
    :try_start_3
    invoke-virtual {v7}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :cond_4
    invoke-virtual {v6}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    return-object v8

    :goto_2
    invoke-virtual {v6}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    throw v0
.end method

.method public final BS([D)I
    .locals 6

    iget-object v3, p0, Lcom/anthropic/voiceclient/VoiceCapture;->CF:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v3}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V

    :try_start_0
    iget-wide v0, p0, Lcom/anthropic/voiceclient/VoiceCapture;->CG:J

    const-wide/16 v4, 0x0

    cmp-long v2, v0, v4

    const/4 v4, -0x1

    if-eqz v2, :cond_0

    invoke-static {v0, v1, p1}, Lcom/anthropic/voiceclient/VoiceCapture;->nativeMeters(J[D)I

    move-result v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_0
    invoke-virtual {v3}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    return v4

    :catchall_0
    move-exception v0

    invoke-virtual {v3}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    throw v0
.end method

.method public final BT(J)Z
    .locals 6

    iget-object v3, p0, Lcom/anthropic/voiceclient/VoiceCapture;->CF:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v3}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V

    :try_start_0
    iget-wide v0, p0, Lcom/anthropic/voiceclient/VoiceCapture;->CG:J

    const-wide/16 v4, 0x0

    cmp-long v2, v0, v4

    const/4 v4, 0x0

    if-eqz v2, :cond_0

    invoke-static {v0, v1, p1, p2}, Lcom/anthropic/voiceclient/VoiceCapture;->nativeNoteAnswer(JJ)Z

    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v0, :cond_0

    const/4 v4, 0x1

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    :goto_0
    invoke-virtual {v3}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    return v4

    :goto_1
    invoke-virtual {v3}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    throw v0
.end method

.method public final BV()V
    .locals 6

    iget-object v3, p0, Lcom/anthropic/voiceclient/VoiceCapture;->CF:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v3}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V

    :try_start_0
    iget-wide v0, p0, Lcom/anthropic/voiceclient/VoiceCapture;->CG:J

    const-wide/16 v4, 0x0

    cmp-long v2, v0, v4

    if-eqz v2, :cond_0

    invoke-static {v0, v1}, Lcom/anthropic/voiceclient/VoiceCapture;->nativeRevoke(J)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    :goto_0
    invoke-virtual {v3}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    return-void

    :goto_1
    invoke-virtual {v3}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    throw v0
.end method

.method public final BX()V
    .locals 6

    iget-object v3, p0, Lcom/anthropic/voiceclient/VoiceCapture;->CF:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v3}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V

    :try_start_0
    iget-wide v0, p0, Lcom/anthropic/voiceclient/VoiceCapture;->CG:J

    const-wide/16 v4, 0x0

    cmp-long v2, v0, v4

    if-eqz v2, :cond_0

    const/4 v2, 0x0

    invoke-static {v0, v1, v2, v4, v5}, Lcom/anthropic/voiceclient/VoiceCapture;->nativeSendTo(JIJ)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    :goto_0
    invoke-virtual {v3}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    return-void

    :goto_1
    invoke-virtual {v3}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    throw v0
.end method

.method public final C3()Ll37/k;
    .locals 6

    iget-object v3, p0, Lcom/anthropic/voiceclient/VoiceCapture;->CF:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v3}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V

    :try_start_0
    iget-wide v0, p0, Lcom/anthropic/voiceclient/VoiceCapture;->CG:J

    const-wide/16 v4, 0x0

    cmp-long v2, v0, v4

    const/4 v4, 0x0

    if-eqz v2, :cond_0

    new-instance v4, Ll37/k;

    invoke-static {v0, v1}, Lcom/anthropic/voiceclient/VoiceCapture;->nativeStats(J)[J

    move-result-object v0

    invoke-direct {v4, v0}, Ll37/k;-><init>([J)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_0
    invoke-virtual {v3}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    return-object v4

    :catchall_0
    move-exception v0

    invoke-virtual {v3}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    throw v0
.end method

.method public final close()V
    .locals 6

    iget-object v3, p0, Lcom/anthropic/voiceclient/VoiceCapture;->CF:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v3}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->lock()V

    :try_start_0
    iget-wide v0, p0, Lcom/anthropic/voiceclient/VoiceCapture;->CG:J

    const-wide/16 v4, 0x0

    cmp-long v2, v0, v4

    if-eqz v2, :cond_0

    invoke-static {v0, v1}, Lcom/anthropic/voiceclient/VoiceCapture;->nativeShut(J)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_2

    :cond_0
    :goto_0
    invoke-virtual {v3}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    invoke-virtual {v3}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;->lock()V

    :try_start_1
    iget-wide v0, p0, Lcom/anthropic/voiceclient/VoiceCapture;->CG:J
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    cmp-long v2, v0, v4

    if-nez v2, :cond_1

    :goto_1
    invoke-virtual {v3}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;->unlock()V

    return-void

    :cond_1
    :try_start_2
    invoke-static {v0, v1}, Lcom/anthropic/voiceclient/VoiceCapture;->nativeRelease(J)V

    iput-wide v4, p0, Lcom/anthropic/voiceclient/VoiceCapture;->CG:J
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    goto :goto_1

    :catchall_1
    move-exception v0

    invoke-virtual {v3}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;->unlock()V

    throw v0

    :goto_2
    invoke-virtual {v3}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;->unlock()V

    throw v0
.end method
