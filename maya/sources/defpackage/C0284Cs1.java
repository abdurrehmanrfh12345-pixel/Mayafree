package defpackage;

/* renamed from: Cs1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0284Cs1 extends AbstractC0492Es1 {
    public final C3673dr1 a;

    public C0284Cs1(C3673dr1 c3673dr1) {
        this.a = c3673dr1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0284Cs1) && TX2.b(this.a, ((C0284Cs1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Found(source=" + this.a + ")";
    }
}
