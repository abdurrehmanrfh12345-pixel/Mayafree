package defpackage;

/* renamed from: lA, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5504lA extends UY2 {
    public final int a;

    public C5504lA(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C5504lA) && this.a == ((C5504lA) obj).a;
    }

    public final int hashCode() {
        return AbstractC8195vw.C(this.a);
    }

    public final String toString() {
        return "Rules(why=" + AbstractC6454oy.p(this.a) + ")";
    }
}
