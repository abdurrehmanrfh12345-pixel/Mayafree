package defpackage;

/* renamed from: Sj1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1911Sj1 implements InterfaceC2015Tj1 {
    public final int a;

    public C1911Sj1(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1911Sj1) && this.a == ((C1911Sj1) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC5894mj.m(new StringBuilder("Unsayable(latinWords="), this.a, ")");
    }
}
