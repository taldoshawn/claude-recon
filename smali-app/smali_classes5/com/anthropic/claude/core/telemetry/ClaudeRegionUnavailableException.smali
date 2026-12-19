.class public final Lcom/anthropic/claude/core/telemetry/ClaudeRegionUnavailableException;
.super Ljava/io/IOException;
.source "SourceFile"


# instance fields
.field public final CF:Ljava/lang/Integer;


# direct methods
.method public constructor <init>(Ljava/lang/Integer;)V
    .locals 1

    const-string v0, "Claude is not available in this region"

    invoke-direct {p0, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    iput-object p1, p0, Lcom/anthropic/claude/core/telemetry/ClaudeRegionUnavailableException;->CF:Ljava/lang/Integer;

    return-void
.end method


# virtual methods
.method public final B()Ljava/lang/Integer;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/core/telemetry/ClaudeRegionUnavailableException;->CF:Ljava/lang/Integer;

    return-object v0
.end method
