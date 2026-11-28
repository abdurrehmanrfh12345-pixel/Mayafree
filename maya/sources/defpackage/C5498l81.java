package defpackage;

/* renamed from: l81, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5498l81 extends AbstractC5998n81 {
    public final C6248o81 a;

    public C5498l81(C6248o81 c6248o81) {
        this.a = c6248o81;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5498l81) && TX2.b(this.a, ((C5498l81) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Kept(result=" + this.a + ")";
    }
}
