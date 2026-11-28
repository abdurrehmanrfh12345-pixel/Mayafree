package defpackage;

/* renamed from: tj1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7645tj1 implements InterfaceC8645xj1 {
    public final int a;
    public final String b;

    public C7645tj1(int i, String str) {
        this.a = i;
        this.b = str;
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
        if (!(obj instanceof C7645tj1)) {
            return false;
        }
        C7645tj1 c7645tj1 = (C7645tj1) obj;
        return this.a == c7645tj1.a && TX2.b(this.b, c7645tj1.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (AbstractC8195vw.C(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NotOnThisPhone(why=");
        sb.append(AT0.p(this.a));
        sb.append(", detail=");
        return AbstractC6454oy.g(sb, this.b, ")");
    }
}
