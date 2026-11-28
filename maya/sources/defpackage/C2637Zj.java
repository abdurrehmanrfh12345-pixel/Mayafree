package defpackage;

/* renamed from: Zj, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2637Zj extends AbstractC3143bk {
    public final EnumC2533Yj a;

    public C2637Zj(EnumC2533Yj enumC2533Yj) {
        this.a = enumC2533Yj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2637Zj) && this.a == ((C2637Zj) obj).a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Hold(why=" + this.a + ")";
    }
}
