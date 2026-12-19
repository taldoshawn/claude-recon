.class public final Lcom/anthropic/claude/core/telemetry/SilentException;
.super Ljava/lang/RuntimeException;
.source "SourceFile"


# instance fields
.field public CF:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/Throwable;)V
    .locals 0

    .line 64
    invoke-direct {p0, p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public static B(Lcom/anthropic/claude/core/telemetry/SilentException;Lg59/z;Ljava/util/List;I)V
    .locals 4
    .annotation build Ldalvik/annotation/optimization/NeverInline;
    .end annotation

    and-int/lit8 v0, p3, 0x1

    if-eqz v0, :cond_0

    sget-object p1, Lg59/z;->CH:Lg59/z;

    :cond_0
    and-int/lit8 v0, p3, 0x4

    if-eqz v0, :cond_1

    const/4 p2, 0x0

    :cond_1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v1, Lg59/b1;->B:Lg59/b1;

    move-object v2, p0

    move-object p0, p1

    const/4 v3, 0x0

    const/4 p1, 0x0

    const/16 p3, 0x1a

    invoke-static/range {v1 .. v7}, Lg59/b1;->M(Lg59/b1;Ljava/lang/Throwable;Ljava/lang/String;Lg59/z;Ljava/util/Map;Ljava/util/List;I)V

    return-void
.end method
