package defpackage;

/* renamed from: lv, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5692lv extends AbstractC3599dY2 {
    public final String a;
    public final int b;

    public C5692lv(String str, int i) {
        this.a = str;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5692lv)) {
            return false;
        }
        C5692lv c5692lv = (C5692lv) obj;
        return TX2.b(this.a, c5692lv.a) && this.b == c5692lv.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WaitIn(callId=");
        sb.append(this.a);
        sb.append(", etaSec=");
        return AbstractC5894mj.m(sb, this.b, ")");
    }
}
