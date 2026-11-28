package defpackage;

/* renamed from: aw0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2941aw0 implements InterfaceC3192bw0 {
    public final int a;

    public C2941aw0(int i) {
        this.a = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2941aw0) && this.a == ((C2941aw0) obj).a;
    }

    public final int hashCode() {
        return AbstractC8195vw.C(this.a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("None(why=");
        int i = this.a;
        sb.append(i != 1 ? i != 2 ? i != 3 ? "null" : "NO_KEYBOARD" : "NOT_GRANTED" : "OLD_ANDROID");
        sb.append(")");
        return sb.toString();
    }
}
