package defpackage;

/* renamed from: cb, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3357cb implements InterfaceC0508Ew1 {
    public final int a;

    public C3357cb(int i) {
        this.a = i;
    }

    @Override // defpackage.InterfaceC0508Ew1
    public final C3370ce0 a(C3370ce0 c3370ce0) {
        int i = this.a;
        return (i == 0 || i == Integer.MAX_VALUE) ? c3370ce0 : new C3370ce0(BU2.l(c3370ce0.N + i, 1, 1000));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C3357cb) && this.a == ((C3357cb) obj).a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.a);
    }

    public final String toString() {
        return AbstractC5894mj.l(new StringBuilder("AndroidFontResolveInterceptor(fontWeightAdjustment="), this.a, ')');
    }
}
