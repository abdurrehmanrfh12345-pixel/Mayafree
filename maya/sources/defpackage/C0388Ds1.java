package defpackage;

import org.json.JSONObject;

/* renamed from: Ds1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0388Ds1 extends AbstractC0492Es1 {
    public final JSONObject a;

    public C0388Ds1(JSONObject jSONObject) {
        this.a = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0388Ds1) && TX2.b(this.a, ((C0388Ds1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Refused(answer=" + this.a + ")";
    }
}
