package defpackage;

/* renamed from: Rt0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1846Rt0 extends AbstractC2054Tt0 {
    public final C2678Zt0 a;

    public C1846Rt0(C2678Zt0 c2678Zt0) {
        this.a = c2678Zt0;
    }

    @Override // defpackage.AbstractC2054Tt0
    public final long a() {
        return this.a.h;
    }

    @Override // defpackage.AbstractC2054Tt0
    public final String b() {
        return AbstractC5894mj.s("l:", this.a.a);
    }

    @Override // defpackage.AbstractC2054Tt0
    public final String c() {
        return this.a.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1846Rt0) && TX2.b(this.a, ((C1846Rt0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Local(row=" + this.a + ")";
    }
}
