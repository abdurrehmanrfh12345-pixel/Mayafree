package defpackage;

/* renamed from: e51, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3732e51 extends V03 {
    public final C2981b51 a;

    public C3732e51(C2981b51 c2981b51) {
        this.a = c2981b51;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3732e51) && TX2.b(this.a, ((C3732e51) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "One(option=" + this.a + ")";
    }
}
