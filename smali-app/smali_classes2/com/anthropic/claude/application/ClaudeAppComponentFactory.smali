.class public final Lcom/anthropic/claude/application/ClaudeAppComponentFactory;
.super Lp4/d;
.source "SourceFile"


# static fields
.field public static final synthetic B:I


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lp4/d;-><init>()V

    return-void
.end method


# virtual methods
.method public final instantiateClassLoader(Ljava/lang/ClassLoader;Landroid/content/pm/ApplicationInfo;)Ljava/lang/ClassLoader;
    .locals 4

    sget-object v0, Ld38/dd;->JZ:Ld38/dd;

    if-nez v0, :cond_1

    new-instance v2, Ld38/dd;

    invoke-direct {v2, p2}, Ld38/dd;-><init>(Landroid/content/pm/ApplicationInfo;)V

    iget-object v0, v2, Ld38/dd;->CH:Ljava/lang/String;

    if-eqz v0, :cond_0

    new-instance v0, Ljava/lang/Thread;

    const-string v1, "code-read-ahead"

    invoke-direct {v0, v2, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    :cond_0
    sput-object v2, Ld38/dd;->JZ:Ld38/dd;

    :cond_1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1e

    if-lt v0, v1, :cond_5

    new-instance v3, Ljava/io/File;

    invoke-static {p2}, Lh94/bs;->F(Landroid/content/pm/ApplicationInfo;)Ljava/io/File;

    move-result-object v0

    const-string v1, "picture_ahead"

    invoke-direct {v3, v0, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    invoke-virtual {v3}, Ljava/io/File;->exists()Z

    move-result v0

    if-nez v0, :cond_2

    const/4 v3, 0x0

    :cond_2
    const/4 v2, 0x0

    if-eqz v3, :cond_4

    :try_start_0
    new-instance v2, Lh94/br;

    invoke-direct {v2, p2, v3}, Lh94/br;-><init>(Landroid/content/pm/ApplicationInfo;Ljava/io/File;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    new-instance v2, Lp51/l;

    invoke-direct {v2, v0}, Lp51/l;-><init>(Ljava/lang/Throwable;)V

    :goto_0
    instance-of v0, v2, Lp51/l;

    if-eqz v0, :cond_3

    const/4 v2, 0x0

    :cond_3
    check-cast v2, Lh94/br;

    :cond_4
    sput-object v2, Lh94/br;->K:Lh94/br;

    :cond_5
    return-object p1
.end method
