.class public final synthetic Lcom/anthropic/claude/sessions/api/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lp69/g;


# direct methods
.method public synthetic constructor <init>(Lj10/bj;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, Lg59/b1;->B:Lg59/b1;

    const/4 v0, 0x0

    new-array v2, v0, [Lg59/b2;

    const-string v0, "ranged-read-not-taken"

    invoke-static {v0}, Lp52/v;->S(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v4

    sget-object v0, Lg59/z;->CG:Lg59/z;

    const-string v1, "A ranged read was answered with something other than the slice asked for"

    const/4 v3, 0x0

    const/16 v5, 0x28

    invoke-static/range {v0 .. v5}, Lg59/b1;->K(Lg59/z;Ljava/lang/String;[Lg59/b2;Ljava/lang/Enum;Ljava/util/List;I)V

    new-instance v0, Ld27/c;

    new-instance v1, Lcom/anthropic/claude/sessions/api/RangeNotTakenException;

    const-string v2, "files:open answered something other than the slice it was asked for"

    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    invoke-direct {v0, v1}, Ld27/c;-><init>(Ljava/lang/Throwable;)V

    return-object v0
.end method
