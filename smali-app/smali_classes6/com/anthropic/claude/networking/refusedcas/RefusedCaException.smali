.class final Lcom/anthropic/claude/networking/refusedcas/RefusedCaException;
.super Ljavax/net/ssl/SSLPeerUnverifiedException;
.source "SourceFile"


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 2

    const-string v0, "Gave up the connection: the server\'s certificate chain includes a certificate of, or issued by, "

    const-string v1, ", a certificate authority that this app refuses"

    invoke-static {v0, p1, v1}, Ld54/ss;->N(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, Ljavax/net/ssl/SSLPeerUnverifiedException;-><init>(Ljava/lang/String;)V

    return-void
.end method
