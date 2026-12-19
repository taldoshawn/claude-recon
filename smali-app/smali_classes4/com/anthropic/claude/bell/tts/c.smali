.class public abstract Lcom/anthropic/claude/bell/tts/c;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final B(Lq41/bf;Ljava/lang/String;)Lc6/k;
    .locals 4

    invoke-virtual {p0}, Lq41/bf;->toFile()Ljava/io/File;

    move-result-object p0

    invoke-virtual {p0}, Ljava/io/File;->mkdirs()Z

    new-instance v2, Ljava/io/File;

    invoke-direct {v2, p0, p1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    invoke-virtual {v2}, Ljava/io/File;->createNewFile()Z

    move-result v0

    if-eqz v0, :cond_1

    :try_start_0
    new-instance v3, Ljava/io/RandomAccessFile;

    const-string v0, "rw"

    invoke-direct {v3, v2, v0}, Ljava/io/RandomAccessFile;-><init>(Ljava/io/File;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    invoke-virtual {v2}, Ljava/io/File;->delete()Z

    move-result v0

    if-eqz v0, :cond_0

    new-instance v0, Lc6/k;

    const/4 v1, 0x4

    invoke-direct {v0, v3, v1}, Lc6/k;-><init>(Ljava/lang/Object;B)V

    return-object v0

    :cond_0
    :try_start_1
    invoke-virtual {v3}, Ljava/io/RandomAccessFile;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :catchall_0
    new-instance v0, Lcom/anthropic/claude/bell/tts/NameNotRemoved;

    invoke-direct {v0}, Ljava/io/IOException;-><init>()V

    throw v0

    :catch_0
    move-exception v0

    invoke-virtual {v2}, Ljava/io/File;->delete()Z

    throw v0

    :cond_1
    new-instance v0, Lcom/anthropic/claude/bell/tts/NameTaken;

    invoke-direct {v0}, Ljava/io/IOException;-><init>()V

    throw v0
.end method
