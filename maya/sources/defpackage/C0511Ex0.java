package defpackage;

/* renamed from: Ex0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0511Ex0 implements InterfaceC8669xp1 {
    public final OD2 a;
    public final PW b;

    public C0511Ex0(OD2 od2, PW pw) {
        this.a = od2;
        this.b = pw;
    }

    @Override // defpackage.InterfaceC8669xp1
    public final float a(HD0 hd0) {
        OD2 od2 = this.a;
        PW pw = this.b;
        return pw.y0(od2.d(pw, hd0));
    }

    @Override // defpackage.InterfaceC8669xp1
    public final float b(HD0 hd0) {
        OD2 od2 = this.a;
        PW pw = this.b;
        return pw.y0(od2.c(pw, hd0));
    }

    @Override // defpackage.InterfaceC8669xp1
    public final float c() {
        OD2 od2 = this.a;
        PW pw = this.b;
        return pw.y0(od2.a(pw));
    }

    @Override // defpackage.InterfaceC8669xp1
    public final float d() {
        OD2 od2 = this.a;
        PW pw = this.b;
        return pw.y0(od2.b(pw));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0511Ex0)) {
            return false;
        }
        C0511Ex0 c0511Ex0 = (C0511Ex0) obj;
        return TX2.b(this.a, c0511Ex0.a) && TX2.b(this.b, c0511Ex0.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "InsetsPaddingValues(insets=" + this.a + ", density=" + this.b + ')';
    }
}
