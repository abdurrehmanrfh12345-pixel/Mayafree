package defpackage;

/* renamed from: zC, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C9011zC {
    public static final C8761yC b = new Object();
    public final Object a;

    public static final Object a(Object obj) {
        if (obj instanceof C8761yC) {
            return null;
        }
        return obj;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C9011zC) {
            return TX2.b(this.a, ((C9011zC) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.a;
        if (obj instanceof C8511xC) {
            return ((C8511xC) obj).toString();
        }
        return "Value(" + obj + ')';
    }
}
