.class public final Lcom/anthropic/claude/filedownload/PublicDownloadsException;
.super Ljava/io/IOException;
.source "SourceFile"


# instance fields
.field public final CF:I

.field public final CG:Ljava/lang/Boolean;

.field public final CH:Lf44/kb;


# direct methods
.method public constructor <init>(ILjava/lang/Exception;)V
    .locals 6

    .line 64
    move-object v0, p0

    move v1, p1

    move-object v2, p2

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/16 v5, 0x18

    .line 65
    invoke-direct/range {v0 .. v5}, Lcom/anthropic/claude/filedownload/PublicDownloadsException;-><init>(ILjava/lang/Throwable;Ljava/lang/Boolean;Lf44/kb;I)V

    return-void
.end method

.method public synthetic constructor <init>(ILjava/lang/Throwable;Ljava/lang/Boolean;Lf44/kb;I)V
    .locals 1

    .line 72
    and-int/lit8 v0, p5, 0x10

    if-eqz v0, :cond_0

    const/4 p4, 0x0

    :cond_0
    move-object p5, p4

    const/4 p4, 0x0

    .line 73
    invoke-direct/range {p0 .. p5}, Lcom/anthropic/claude/filedownload/PublicDownloadsException;-><init>(ILjava/lang/Throwable;Ljava/lang/Boolean;ZLf44/kb;)V

    return-void
.end method

.method public constructor <init>(ILjava/lang/Throwable;Ljava/lang/Boolean;ZLf44/kb;)V
    .locals 1

    const/4 v0, 0x0

    if-eqz p5, :cond_0

    const/4 v0, 0x1

    :cond_0
    invoke-static {p1, p3, p4, v0}, Lh34/j1;->C(ILjava/lang/Boolean;ZZ)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    iput p1, p0, Lcom/anthropic/claude/filedownload/PublicDownloadsException;->CF:I

    iput-object p3, p0, Lcom/anthropic/claude/filedownload/PublicDownloadsException;->CG:Ljava/lang/Boolean;

    iput-object p5, p0, Lcom/anthropic/claude/filedownload/PublicDownloadsException;->CH:Lf44/kb;

    return-void
.end method
