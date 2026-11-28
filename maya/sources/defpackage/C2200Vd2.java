package defpackage;

/* renamed from: Vd2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2200Vd2 extends AbstractC2871ae2 {
    public final boolean a;

    public C2200Vd2(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2200Vd2) && this.a == ((C2200Vd2) obj).a;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.a);
    }

    public final String toString() {
        return "Locked(panelOpen=" + this.a + ")";
    }
}
