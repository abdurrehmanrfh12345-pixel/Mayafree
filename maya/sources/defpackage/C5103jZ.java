package defpackage;

/* renamed from: jZ, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5103jZ extends AbstractC6104nZ {
    public final String c;

    public C5103jZ(String str) {
        super(false, "nothing_to_do");
        this.c = str;
    }

    @Override // defpackage.AbstractC6104nZ
    public final String a() {
        return AbstractC6454oy.g(new StringBuilder("Badlav ke baad bhi '"), this.c, "' bilkul waisa hi nikla, isliye file nahi chhui. Boss se saaf poochho kya aur kahan badalna hai.");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5103jZ) && TX2.b(this.c, ((C5103jZ) obj).c);
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("Unchanged(fileName="), this.c, ")");
    }
}
