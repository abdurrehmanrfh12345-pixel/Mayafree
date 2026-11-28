package defpackage;

import org.json.JSONObject;

/* renamed from: fx1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4199fx1 extends AbstractC4701hx1 {
    public final JSONObject a;

    public C4199fx1(JSONObject jSONObject) {
        this.a = jSONObject;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C4199fx1) && TX2.b(this.a, ((C4199fx1) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Ok(body=" + this.a + ")";
    }
}
