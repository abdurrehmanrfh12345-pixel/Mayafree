package defpackage;

/* renamed from: Tk, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2017Tk {
    public final int a;
    public final C2121Uk b;

    public C2017Tk(int i, C2121Uk c2121Uk) {
        if (i == 0) {
            throw new NullPointerException("Null type");
        }
        this.a = i;
        this.b = c2121Uk;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2017Tk)) {
            return false;
        }
        C2017Tk c2017Tk = (C2017Tk) obj;
        if (AbstractC8195vw.a(this.a, c2017Tk.a)) {
            C2121Uk c2121Uk = c2017Tk.b;
            C2121Uk c2121Uk2 = this.b;
            if (c2121Uk2 == null) {
                if (c2121Uk == null) {
                    return true;
                }
            } else if (c2121Uk2.equals(c2121Uk)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int C = (AbstractC8195vw.C(this.a) ^ 1000003) * 1000003;
        C2121Uk c2121Uk = this.b;
        return C ^ (c2121Uk == null ? 0 : c2121Uk.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CameraState{type=");
        int i = this.a;
        sb.append(i != 1 ? i != 2 ? i != 3 ? i != 4 ? i != 5 ? "null" : "CLOSED" : "CLOSING" : "OPEN" : "OPENING" : "PENDING_OPEN");
        sb.append(", error=");
        sb.append(this.b);
        sb.append("}");
        return sb.toString();
    }
}
