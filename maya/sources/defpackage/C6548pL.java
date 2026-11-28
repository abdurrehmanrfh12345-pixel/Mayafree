package defpackage;

/* renamed from: pL, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6548pL implements InterfaceC0981Jk2 {
    public final long a;

    public C6548pL(long j) {
        this.a = j;
        if (j == 16) {
            throw new IllegalArgumentException("ColorStyle value must be specified, use TextForegroundStyle.Unspecified instead.".toString());
        }
    }

    @Override // defpackage.InterfaceC0981Jk2
    public final long a() {
        return this.a;
    }

    @Override // defpackage.InterfaceC0981Jk2
    public final AbstractC1321Ms b() {
        return null;
    }

    @Override // defpackage.InterfaceC0981Jk2
    public final float c() {
        return ZK.d(this.a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C6548pL) && ZK.c(this.a, ((C6548pL) obj).a);
    }

    public final int hashCode() {
        int i = ZK.i;
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return "ColorStyle(value=" + ((Object) ZK.i(this.a)) + ')';
    }
}
