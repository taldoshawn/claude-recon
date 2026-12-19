.class public final synthetic Lcom/anthropic/claude/project/details/custominstructions/h;
.super Lp70/n;
.source "SourceFile"

# interfaces
.implements Lp69/g;


# static fields
.field public static final CF:Lcom/anthropic/claude/project/details/custominstructions/h;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    new-instance v0, Lcom/anthropic/claude/project/details/custominstructions/h;

    const-string v4, "1087738ade43"

    const-string v3, ""

    const/4 v1, 0x1

    const/4 v2, 0x0

    const/4 v5, 0x0

    invoke-direct/range {v0 .. v5}, Lp70/n;-><init>(ILjava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    sput-object v0, Lcom/anthropic/claude/project/details/custominstructions/h;->CF:Lcom/anthropic/claude/project/details/custominstructions/h;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    check-cast p1, Lcom/anthropic/claude/project/details/custominstructions/g;

    invoke-virtual {p1}, Lcom/anthropic/claude/project/details/custominstructions/g;->NZ()Li76/b;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    move-result p0

    const/4 v0, 0x1

    if-eqz p0, :cond_0

    if-eq p0, v0, :cond_0

    const/4 v1, 0x2

    if-eq p0, v1, :cond_0

    const/4 v0, 0x0

    :cond_0
    iget-object p0, p1, Lcom/anthropic/claude/project/details/custominstructions/g;->CL:Lg3/w;

    invoke-virtual {p0}, Lg3/w;->G()Lg3/m;

    move-result-object p0

    iget-object p0, p0, Lg3/m;->CH:Ljava/lang/CharSequence;

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p1}, Lcom/anthropic/claude/project/details/custominstructions/g;->P0()Z

    move-result p1

    if-eqz p1, :cond_1

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result p1

    const/16 v0, 0x4e20

    if-gt p1, v0, :cond_1

    return-object p0

    :cond_1
    const/4 p0, 0x0

    return-object p0
.end method
