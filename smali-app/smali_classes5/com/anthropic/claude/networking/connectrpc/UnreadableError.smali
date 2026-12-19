.class final Lcom/anthropic/claude/networking/connectrpc/UnreadableError;
.super Ljava/lang/Exception;
.source "SourceFile"


# instance fields
.field public final CF:Ljava/lang/Exception;


# direct methods
.method public constructor <init>(Ljava/lang/Exception;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Exception;-><init>()V

    iput-object p1, p0, Lcom/anthropic/claude/networking/connectrpc/UnreadableError;->CF:Ljava/lang/Exception;

    return-void
.end method


# virtual methods
.method public final getCause()Ljava/lang/Throwable;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/networking/connectrpc/UnreadableError;->CF:Ljava/lang/Exception;

    return-object v0
.end method
