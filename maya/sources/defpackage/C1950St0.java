package defpackage;

/* renamed from: St0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1950St0 extends AbstractC2054Tt0 {
    public final CI1 a;

    public C1950St0(CI1 ci1) {
        this.a = ci1;
    }

    @Override // defpackage.AbstractC2054Tt0
    public final long a() {
        return this.a.c;
    }

    @Override // defpackage.AbstractC2054Tt0
    public final String b() {
        return AbstractC5894mj.s("r:", this.a.a);
    }

    @Override // defpackage.AbstractC2054Tt0
    public final String c() {
        return this.a.g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1950St0) && TX2.b(this.a, ((C1950St0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Remote(remote=" + this.a + ")";
    }
}
