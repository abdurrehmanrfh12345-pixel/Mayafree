package defpackage;

/* renamed from: Ap1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0064Ap1 implements OD2 {
    public final InterfaceC8669xp1 a;

    public C0064Ap1(InterfaceC8669xp1 interfaceC8669xp1) {
        this.a = interfaceC8669xp1;
    }

    @Override // defpackage.OD2
    public final int a(PW pw) {
        return pw.T(this.a.c());
    }

    @Override // defpackage.OD2
    public final int b(PW pw) {
        return pw.T(this.a.d());
    }

    @Override // defpackage.OD2
    public final int c(PW pw, HD0 hd0) {
        return pw.T(this.a.b(hd0));
    }

    @Override // defpackage.OD2
    public final int d(PW pw, HD0 hd0) {
        return pw.T(this.a.a(hd0));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0064Ap1) {
            return TX2.b(((C0064Ap1) obj).a, this.a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        HD0 hd0 = HD0.N;
        InterfaceC8669xp1 interfaceC8669xp1 = this.a;
        return "PaddingValues(" + ((Object) LZ.b(interfaceC8669xp1.a(hd0))) + ", " + ((Object) LZ.b(interfaceC8669xp1.d())) + ", " + ((Object) LZ.b(interfaceC8669xp1.b(hd0))) + ", " + ((Object) LZ.b(interfaceC8669xp1.c())) + ')';
    }
}
