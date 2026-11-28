package defpackage;

/* renamed from: Hi, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0762Hi {
    public final C7045rK1 a;

    public C0762Hi(C7045rK1 c7045rK1) {
        this.a = c7045rK1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0762Hi) {
            return TX2.b(this.a, ((C0762Hi) obj).a) && TX2.b(null, null);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }

    public final String toString() {
        return "Key(font=" + this.a + ", loaderKey=null)";
    }
}
