package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public final class PJ1 {
    public final C1414Np0 a;
    public final String b;
    public final C0675Gm0 c;
    public final SO2 d;
    public final Map e;
    public C3183bu f;

    public PJ1(C1414Np0 c1414Np0, String str, C0675Gm0 c0675Gm0, SO2 so2, Map map) {
        this.a = c1414Np0;
        this.b = str;
        this.c = c0675Gm0;
        this.d = so2;
        this.e = map;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [OJ1, java.lang.Object] */
    public final OJ1 a() {
        ?? obj = new Object();
        obj.e = new LinkedHashMap();
        obj.a = this.a;
        obj.b = this.b;
        obj.d = this.d;
        Map map = this.e;
        obj.e = map.isEmpty() ? new LinkedHashMap() : new LinkedHashMap(map);
        obj.c = this.c.f();
        return obj;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Request{method=");
        sb.append(this.b);
        sb.append(", url=");
        sb.append(this.a);
        C0675Gm0 c0675Gm0 = this.c;
        if (c0675Gm0.size() != 0) {
            sb.append(", headers=[");
            int i = 0;
            for (Object obj : c0675Gm0) {
                int i2 = i + 1;
                if (i < 0) {
                    TK.s();
                    throw null;
                }
                C1727Qp1 c1727Qp1 = (C1727Qp1) obj;
                String str = (String) c1727Qp1.N;
                String str2 = (String) c1727Qp1.O;
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append(str);
                sb.append(':');
                sb.append(str2);
                i = i2;
            }
            sb.append(']');
        }
        Map map = this.e;
        if (!map.isEmpty()) {
            sb.append(", tags=");
            sb.append(map);
        }
        sb.append('}');
        return sb.toString();
    }
}
