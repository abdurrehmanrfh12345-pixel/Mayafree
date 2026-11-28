package defpackage;

/* renamed from: eZ, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3850eZ extends AbstractC6104nZ {
    public final String c;

    public C3850eZ(String str) {
        super(false, "needs_input");
        this.c = str;
    }

    @Override // defpackage.AbstractC6104nZ
    public final String a() {
        return AbstractC6454oy.g(new StringBuilder("'"), this.c, "' me kya badalna hai? Boss se unke shabdon me poochho, phir instructions me wahi bhejo. Kuch nahi badla.");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3850eZ) && TX2.b(this.c, ((C3850eZ) obj).c);
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("NeedsInstructions(fileName="), this.c, ")");
    }
}
