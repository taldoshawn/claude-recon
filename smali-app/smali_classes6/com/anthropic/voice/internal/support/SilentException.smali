.class public final Lcom/anthropic/voice/internal/support/SilentException;
.super Ljava/lang/RuntimeException;
.source "SourceFile"


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-direct {p0, p1, v0, v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;ZZ)V

    return-void
.end method

.method public static synthetic C(Lcom/anthropic/voice/internal/support/SilentException;II)V
    .locals 1

    and-int/lit8 v0, p2, 0x1

    if-eqz v0, :cond_0

    const/4 p1, 0x3

    :cond_0
    const/4 v0, 0x0

    invoke-virtual {p0, p1, v0}, Lcom/anthropic/voice/internal/support/SilentException;->B(ILjava/util/List;)V

    return-void
.end method


# virtual methods
.method public final B(ILjava/util/List;)V
    .locals 6

    sget-object v0, Ll28/bc_;->B:Ll28/bf;

    move-object v0, p0

    move v2, p1

    move-object v4, p2

    const/4 v1, 0x0

    const/4 v3, 0x0

    const/16 v5, 0xa

    invoke-static/range {v0 .. v5}, Ll28/bc_;->G(Lcom/anthropic/voice/internal/support/SilentException;Ljava/lang/String;ILjava/util/Map;Ljava/util/List;I)V

    return-void
.end method

.method public final initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;
    .locals 0

    return-object p0
.end method
