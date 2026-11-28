package defpackage;

import org.json.JSONObject;

/* renamed from: Vy1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2283Vy1 extends OS2 {
    public final int a;
    public final String b;
    public final String c;
    public final String d;
    public JSONObject e;

    public C2283Vy1(int i, String str, String str2, String str3) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2283Vy1)) {
            return false;
        }
        C2283Vy1 c2283Vy1 = (C2283Vy1) obj;
        return this.a == c2283Vy1.a && TX2.b(this.b, c2283Vy1.b) && TX2.b(this.c, c2283Vy1.c) && TX2.b(this.d, c2283Vy1.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + AbstractC2628Zg2.i(AbstractC2628Zg2.i(Integer.hashCode(this.a) * 31, this.b, 31), this.c, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Err(id=");
        sb.append(this.a);
        sb.append(", code=");
        sb.append(this.b);
        sb.append(", msg=");
        sb.append(this.c);
        sb.append(", reason=");
        return AbstractC6454oy.g(sb, this.d, ")");
    }
}
