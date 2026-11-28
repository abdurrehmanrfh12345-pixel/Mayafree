package defpackage;

import java.util.List;

/* renamed from: qN0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6807qN0 {
    public final AbstractC4716i03 a;
    public final int b;
    public final List c;
    public final List d;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ C6807qN0(AbstractC4716i03 abstractC4716i03, int i, List list, int i2) {
        this(abstractC4716i03, i, r5 != 0 ? r0 : list, r0);
        i = (i2 & 2) != 0 ? 0 : i;
        int i3 = i2 & 4;
        H30 h30 = H30.N;
    }

    public static C6807qN0 a(C6807qN0 c6807qN0, int i, List list, int i2) {
        AbstractC4716i03 abstractC4716i03 = c6807qN0.a;
        if ((i2 & 4) != 0) {
            list = c6807qN0.c;
        }
        List list2 = c6807qN0.d;
        c6807qN0.getClass();
        return new C6807qN0(abstractC4716i03, i, list, list2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6807qN0)) {
            return false;
        }
        C6807qN0 c6807qN0 = (C6807qN0) obj;
        return TX2.b(this.a, c6807qN0.a) && this.b == c6807qN0.b && TX2.b(this.c, c6807qN0.c) && TX2.b(this.d, c6807qN0.d);
    }

    public final int hashCode() {
        AbstractC4716i03 abstractC4716i03 = this.a;
        return this.d.hashCode() + AbstractC8232w42.d(this.c, IB0.d(this.b, (abstractC4716i03 == null ? 0 : abstractC4716i03.hashCode()) * 31, 31), 31);
    }

    public final String toString() {
        return "Result(failure=" + this.a + ", roll=" + this.b + ", legal=" + this.c + ", played=" + this.d + ")";
    }

    public C6807qN0(AbstractC4716i03 abstractC4716i03, int i, List list, List list2) {
        this.a = abstractC4716i03;
        this.b = i;
        this.c = list;
        this.d = list2;
    }
}
