.class public final Lcom/anthropic/voiceclient/VoiceTurnTiming;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static bridge synthetic B([JIJJJJ)J
    .locals 11

    const/4 v10, 0x0

    move-object v0, p0

    move v1, p1

    move-wide v2, p2

    move-wide v4, p4

    move-wide/from16 v6, p6

    move-wide/from16 v8, p8

    invoke-static/range {v0 .. v10}, Lcom/anthropic/voiceclient/VoiceTurnTiming;->nativeStep([JIJJJJ[J)J

    move-result-wide p0

    return-wide p0
.end method

.method public static C([JIJJ)[J
    .locals 11

    const/16 v0, 0xc

    new-array v10, v0, [J

    move-object v0, p0

    move v1, p1

    move-wide v2, p2

    move-wide v4, p4

    const-wide/16 v6, 0x0

    move-wide v8, v6

    invoke-static/range {v0 .. v10}, Lcom/anthropic/voiceclient/VoiceTurnTiming;->nativeStep([JIJJJJ[J)J

    return-object v10
.end method

.method private static native nativeStep([JIJJJJ[J)J
.end method
