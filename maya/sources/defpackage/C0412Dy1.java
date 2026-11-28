package defpackage;

/* renamed from: Dy1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0412Dy1 extends MS2 {
    public final LY b;

    public C0412Dy1(LY ly) {
        this.b = ly;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0412Dy1) && TX2.b(this.b, ((C0412Dy1) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return "DmIn(dm=" + this.b + ")";
    }
}
