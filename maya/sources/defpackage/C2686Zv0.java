package defpackage;

/* renamed from: Zv0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2686Zv0 implements InterfaceC3192bw0 {
    public final C2037Tp a;

    public C2686Zv0(C2037Tp c2037Tp) {
        this.a = c2037Tp;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2686Zv0) && TX2.b(this.a, ((C2686Zv0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Live(editor=" + this.a + ")";
    }
}
