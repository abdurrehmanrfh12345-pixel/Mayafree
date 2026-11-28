package defpackage;

/* renamed from: Ik, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0874Ik extends HU2 {
    public final int a;

    public C0874Ik(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0874Ik) && this.a == ((C0874Ik) obj).a;
    }

    public final int hashCode() {
        return AbstractC8195vw.C(this.a);
    }

    public final String toString() {
        return "Skip(reason=" + AbstractC5894mj.v(this.a) + ")";
    }
}
