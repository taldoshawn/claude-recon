.class public final Lcom/anthropic/claude/filedownload/WaitingFileProvider;
.super Lp5/d;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lp5/d;-><init>()V

    return-void
.end method


# virtual methods
.method public final openFile(Landroid/net/Uri;Ljava/lang/String;)Landroid/os/ParcelFileDescriptor;
    .locals 1

    sget-object v0, Lh34/fq;->H:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-static {p1}, Lh34/j1;->D(Landroid/net/Uri;)Lh34/fq;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lh34/fq;->D()Z

    move-result v0

    if-nez v0, :cond_0

    new-instance v0, Ljava/io/FileNotFoundException;

    invoke-direct {v0}, Ljava/io/FileNotFoundException;-><init>()V

    throw v0

    :cond_0
    invoke-super {p0, p1, p2}, Lp5/d;->openFile(Landroid/net/Uri;Ljava/lang/String;)Landroid/os/ParcelFileDescriptor;

    move-result-object v0

    return-object v0
.end method

.method public final query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;
    .locals 7

    sget-object v0, Lh34/fq;->H:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-static {p1}, Lh34/j1;->D(Landroid/net/Uri;)Lh34/fq;

    move-result-object v2

    if-nez v2, :cond_0

    invoke-super/range {p0 .. p5}, Lp5/d;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-object p0

    :cond_0
    const-string v3, "_size"

    if-eqz p2, :cond_1

    invoke-static {p2, v3}, Lp52/t;->B9([Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    const/4 v4, 0x0

    if-eqz v0, :cond_2

    :cond_1
    invoke-virtual {v2}, Lh34/fq;->C()Ljava/lang/Long;

    move-result-object v4

    :cond_2
    invoke-virtual {v2}, Lh34/fq;->B()Ljava/lang/Boolean;

    move-result-object v2

    invoke-super/range {p0 .. p5}, Lp5/d;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v2, v0}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    return-object p0

    :cond_3
    new-instance p2, Landroid/database/MatrixCursor;

    invoke-interface {p0}, Landroid/database/Cursor;->getColumnNames()[Ljava/lang/String;

    move-result-object v0

    invoke-direct {p2, v0}, Landroid/database/MatrixCursor;-><init>([Ljava/lang/String;)V

    if-nez v2, :cond_6

    :try_start_0
    invoke-interface {p0}, Landroid/database/Cursor;->moveToFirst()Z

    move-result v0

    if-eqz v0, :cond_6

    invoke-interface {p0}, Landroid/database/Cursor;->getColumnNames()[Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p3, Ljava/util/ArrayList;

    array-length v0, p1

    invoke-direct {p3, v0}, Ljava/util/ArrayList;-><init>(I)V

    array-length p4, p1

    const/4 v2, 0x0

    const/4 v5, 0x0

    :goto_0
    if-ge v2, p4, :cond_5

    aget-object v0, p1, v2

    add-int/lit8 v6, v5, 0x1

    invoke-static {v0, v3}, Lp70/q;->H(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    move-object v1, v4

    if-nez v0, :cond_4

    invoke-interface {p0, v5}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v1

    :cond_4
    invoke-virtual {p3, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v2, v2, 0x1

    move v5, v6

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_5
    invoke-virtual {p2, p3}, Landroid/database/MatrixCursor;->addRow(Ljava/lang/Iterable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :goto_1
    :try_start_1
    throw v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :catchall_1
    move-exception v1

    invoke-static {p0, v0}, Lp65/b;->B(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    throw v1

    :cond_6
    :goto_2
    invoke-interface {p0}, Ljava/io/Closeable;->close()V

    return-object p2
.end method
