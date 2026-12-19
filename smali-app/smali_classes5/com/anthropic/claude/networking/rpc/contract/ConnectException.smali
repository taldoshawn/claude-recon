.class public final Lcom/anthropic/claude/networking/rpc/contract/ConnectException;
.super Ljava/lang/Exception;
.source "SourceFile"


# instance fields
.field public final CF:Li28/b;

.field public final CG:Ljava/lang/Throwable;

.field public final CH:Ljava/util/Map;

.field public final CJ:Ljava/util/List;

.field public final CK:Ljava/lang/Integer;


# direct methods
.method public constructor <init>(Li28/b;Ljava/lang/String;Ljava/lang/Throwable;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;)V
    .locals 0

    .line 64
    invoke-direct {p0, p2, p3}, Ljava/lang/Exception;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 65
    iput-object p1, p0, Lcom/anthropic/claude/networking/rpc/contract/ConnectException;->CF:Li28/b;

    .line 66
    iput-object p3, p0, Lcom/anthropic/claude/networking/rpc/contract/ConnectException;->CG:Ljava/lang/Throwable;

    .line 67
    iput-object p4, p0, Lcom/anthropic/claude/networking/rpc/contract/ConnectException;->CH:Ljava/util/Map;

    .line 68
    iput-object p5, p0, Lcom/anthropic/claude/networking/rpc/contract/ConnectException;->CJ:Ljava/util/List;

    .line 69
    iput-object p6, p0, Lcom/anthropic/claude/networking/rpc/contract/ConnectException;->CK:Ljava/lang/Integer;

    return-void
.end method

.method public synthetic constructor <init>(Li28/b;Ljava/lang/String;Ljava/lang/Throwable;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;I)V
    .locals 1

    and-int/lit8 v0, p7, 0x2

    if-eqz v0, :cond_0

    const/4 p2, 0x0

    :cond_0
    and-int/lit8 v0, p7, 0x4

    if-eqz v0, :cond_1

    const/4 p3, 0x0

    :cond_1
    and-int/lit8 v0, p7, 0x8

    if-eqz v0, :cond_2

    sget-object p4, Lp52/bb;->CF:Lp52/bb;

    :cond_2
    and-int/lit8 v0, p7, 0x10

    if-eqz v0, :cond_3

    sget-object p5, Lp52/b9;->CF:Lp52/b9;

    :cond_3
    and-int/lit8 v0, p7, 0x20

    if-eqz v0, :cond_4

    const/4 p6, 0x0

    :cond_4
    invoke-direct/range {p0 .. p6}, Lcom/anthropic/claude/networking/rpc/contract/ConnectException;-><init>(Li28/b;Ljava/lang/String;Ljava/lang/Throwable;Ljava/util/Map;Ljava/util/List;Ljava/lang/Integer;)V

    return-void
.end method


# virtual methods
.method public final B()Li28/b;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/networking/rpc/contract/ConnectException;->CF:Li28/b;

    return-object v0
.end method

.method public final C()Ljava/util/List;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/networking/rpc/contract/ConnectException;->CJ:Ljava/util/List;

    return-object v0
.end method

.method public final D()Ljava/lang/Throwable;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/networking/rpc/contract/ConnectException;->CG:Ljava/lang/Throwable;

    return-object v0
.end method

.method public final F()Ljava/lang/Integer;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/networking/rpc/contract/ConnectException;->CK:Ljava/lang/Integer;

    return-object v0
.end method

.method public final G()Ljava/util/Map;
    .locals 1

    iget-object v0, p0, Lcom/anthropic/claude/networking/rpc/contract/ConnectException;->CH:Ljava/util/Map;

    return-object v0
.end method
