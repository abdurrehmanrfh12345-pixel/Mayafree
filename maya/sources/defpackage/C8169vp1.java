package defpackage;

/* renamed from: vp1, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C8169vp1 implements VF {
    public final Class a;

    public C8169vp1(Class cls) {
        this.a = cls;
    }

    @Override // defpackage.VF
    public final Class a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C8169vp1) {
            if (TX2.b(this.a, ((C8169vp1) obj).a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString() + " (Kotlin reflection is not available)";
    }
}
