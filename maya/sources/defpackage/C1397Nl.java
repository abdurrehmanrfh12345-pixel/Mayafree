package defpackage;

/* renamed from: Nl, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1397Nl {
    public final int a = 0;
    public final C3619dd2 b;

    public C1397Nl(C3619dd2 c3619dd2) {
        if (c3619dd2 == null) {
            throw new NullPointerException("Null surfaceOutput");
        }
        this.b = c3619dd2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C1397Nl)) {
            return false;
        }
        C1397Nl c1397Nl = (C1397Nl) obj;
        return this.a == c1397Nl.a && this.b.equals(c1397Nl.b);
    }

    public final int hashCode() {
        return ((this.a ^ 1000003) * 1000003) ^ this.b.hashCode();
    }

    public final String toString() {
        return "Event{eventCode=" + this.a + ", surfaceOutput=" + this.b + "}";
    }
}
