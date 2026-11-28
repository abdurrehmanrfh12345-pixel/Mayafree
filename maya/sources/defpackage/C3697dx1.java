package defpackage;

import org.json.JSONObject;

/* renamed from: dx1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3697dx1 extends AbstractC4701hx1 {
    public final String a;
    public final String b;
    public final String c;
    public final JSONObject d;

    public C3697dx1(String str, String str2, String str3, JSONObject jSONObject) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3697dx1)) {
            return false;
        }
        C3697dx1 c3697dx1 = (C3697dx1) obj;
        return TX2.b(this.a, c3697dx1.a) && TX2.b(this.b, c3697dx1.b) && TX2.b(this.c, c3697dx1.c) && TX2.b(this.d, c3697dx1.d);
    }

    public final int hashCode() {
        int i = AbstractC2628Zg2.i(AbstractC2628Zg2.i(this.a.hashCode() * 31, this.b, 31), this.c, 31);
        JSONObject jSONObject = this.d;
        return i + (jSONObject == null ? 0 : jSONObject.hashCode());
    }

    public final String toString() {
        return "Err(code=" + this.a + ", msg=" + this.b + ", reason=" + this.c + ", frame=" + this.d + ")";
    }

    public /* synthetic */ C3697dx1(String str) {
        this(str, "", "", null);
    }
}
