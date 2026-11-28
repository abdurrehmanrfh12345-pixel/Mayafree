package defpackage;

/* renamed from: ul, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C7901ul extends AbstractC3880eg1 {
    public final EnumC3630dg1 a;
    public final EnumC3379cg1 b;

    public C7901ul(EnumC3630dg1 enumC3630dg1, EnumC3379cg1 enumC3379cg1) {
        this.a = enumC3630dg1;
        this.b = enumC3379cg1;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC3880eg1)) {
            return false;
        }
        AbstractC3880eg1 abstractC3880eg1 = (AbstractC3880eg1) obj;
        EnumC3630dg1 enumC3630dg1 = this.a;
        if (enumC3630dg1 != null ? enumC3630dg1.equals(((C7901ul) abstractC3880eg1).a) : ((C7901ul) abstractC3880eg1).a == null) {
            EnumC3379cg1 enumC3379cg1 = this.b;
            if (enumC3379cg1 == null) {
                if (((C7901ul) abstractC3880eg1).b == null) {
                    return true;
                }
            } else if (enumC3379cg1.equals(((C7901ul) abstractC3880eg1).b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        EnumC3630dg1 enumC3630dg1 = this.a;
        int hashCode = ((enumC3630dg1 == null ? 0 : enumC3630dg1.hashCode()) ^ 1000003) * 1000003;
        EnumC3379cg1 enumC3379cg1 = this.b;
        return (enumC3379cg1 != null ? enumC3379cg1.hashCode() : 0) ^ hashCode;
    }

    public final String toString() {
        return "NetworkConnectionInfo{networkType=" + this.a + ", mobileSubtype=" + this.b + "}";
    }
}
