package defpackage;

/* renamed from: wU, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C8333wU {
    public final Class a;
    public final boolean b;

    public C8333wU(Class cls, boolean z) {
        this.a = cls;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C8333wU)) {
            return false;
        }
        C8333wU c8333wU = (C8333wU) obj;
        return c8333wU.a.equals(this.a) && c8333wU.b == this.b;
    }

    public final int hashCode() {
        return ((this.a.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.b).hashCode();
    }
}
