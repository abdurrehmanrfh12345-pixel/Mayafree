package defpackage;

/* renamed from: sj1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7395sj1 implements InterfaceC8645xj1 {
    public final String a;

    public C7395sj1(String str) {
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
        return (obj instanceof C7395sj1) && TX2.b(this.a, ((C7395sj1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return AbstractC6454oy.g(new StringBuilder("LoadFailed(detail="), this.a, ")");
    }
}
