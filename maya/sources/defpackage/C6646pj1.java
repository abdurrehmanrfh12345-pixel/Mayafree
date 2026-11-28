package defpackage;

/* renamed from: pj1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6646pj1 implements InterfaceC8645xj1 {
    public final String a;

    public C6646pj1(String str) {
        this.a = str;
    }

    @Override // defpackage.InterfaceC8645xj1
    public final C1548Ow2 a() {
        return PO2.g(this);
    }

    @Override // defpackage.InterfaceC8645xj1
    public final String b() {
        return PO2.f(this);
    }

    @Override // defpackage.InterfaceC8645xj1
    public final String c() {
        return PO2.e(this);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6646pj1) && TX2.b(this.a, ((C6646pj1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("EngineFailed(detail="), this.a, ")");
    }
}
