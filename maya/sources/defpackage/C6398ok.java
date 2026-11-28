package defpackage;

import java.util.Comparator;
import org.json.JSONObject;

/* renamed from: ok, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6398ok implements Comparator {
    public final /* synthetic */ int a;
    public final /* synthetic */ JSONObject b;

    public /* synthetic */ C6398ok(int i, JSONObject jSONObject) {
        this.a = i;
        this.b = jSONObject;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.a) {
            case 0:
                JSONObject jSONObject = this.b;
                return AbstractC6467p03.b(Long.valueOf(jSONObject.optLong((String) obj, 0L)), Long.valueOf(jSONObject.optLong((String) obj2, 0L)));
            case 1:
                JSONObject jSONObject2 = this.b;
                JSONObject optJSONObject = jSONObject2.optJSONObject((String) obj);
                Long valueOf = Long.valueOf(optJSONObject != null ? optJSONObject.optLong("at") : 0L);
                JSONObject optJSONObject2 = jSONObject2.optJSONObject((String) obj2);
                return AbstractC6467p03.b(valueOf, Long.valueOf(optJSONObject2 != null ? optJSONObject2.optLong("at") : 0L));
            default:
                JSONObject jSONObject3 = this.b;
                return AbstractC6467p03.b(Long.valueOf(jSONObject3.optLong((String) obj2)), Long.valueOf(jSONObject3.optLong((String) obj)));
        }
    }
}
