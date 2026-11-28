package defpackage;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: f41, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3979f41 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ U41 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3979f41(U41 u41, int i) {
        super(0);
        this.O = i;
        this.P = u41;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        Object rk1;
        Object rk12;
        switch (this.O) {
            case 0:
                return Boolean.valueOf(this.P.e0.R());
            case 1:
                this.P.c.a.i4 = System.currentTimeMillis();
                return C0589Fq2.a;
            case 2:
                C1552Ox2 c1552Ox2 = this.P.e0;
                return Long.valueOf(Math.max(c1552Ox2.C, c1552Ox2.D));
            case 3:
                C8741y7 c8741y7 = this.P.Y;
                String str = c8741y7 != null ? c8741y7.B0 : null;
                if (str == null) {
                    str = "-";
                }
                return "agentic/".concat(str);
            case 4:
                U41 u41 = this.P;
                if (u41.o.a) {
                    u41.P("button");
                } else {
                    u41.d0("button");
                }
                return C0589Fq2.a;
            case 5:
                return Boolean.valueOf(this.P.e0.n);
            case 6:
                return Boolean.valueOf(this.P.Y != null);
            case 7:
                this.P.c.a.i4 = System.currentTimeMillis();
                return C0589Fq2.a;
            case 8:
                C1552Ox2 c1552Ox22 = this.P.e0;
                return Long.valueOf(Math.max(c1552Ox22.C, c1552Ox22.D));
            case 9:
                return Boolean.valueOf(this.P.e0.R());
            case 10:
                return Long.valueOf(this.P.a.getSharedPreferences("attend_mode", 0).getLong("name_only_until", 0L));
            case 11:
                long currentTimeMillis = System.currentTimeMillis();
                this.P.getClass();
                return AbstractC1815Rl1.g("(Internal CLOCK note from the app, not the user's words: it is now ", AbstractC3830eU.i(currentTimeMillis, new SimpleDateFormat("EEEE, dd MMM yyyy, hh:mm a", Locale.ENGLISH)), ". Use it whenever the time or date matters; never repeat, quote or mention this note.)");
            case 12:
                String g = AbstractC8195vw.g(this.P.a, "maya_agentic", 0, "plan_sight", null);
                return g == null ? "" : g;
            case TYPE_UINT32_VALUE:
                String g2 = AbstractC8195vw.g(this.P.a, "maya_agentic", 0, "plan_served_model", null);
                return g2 == null ? "" : g2;
            case TYPE_ENUM_VALUE:
                JSONArray d = C0157Bm2.d(this.P.b.g);
                C9204zy0 v = BU2.v(0, d.length());
                ArrayList arrayList = new ArrayList();
                C8954yy0 it = v.iterator();
                while (it.P) {
                    JSONObject optJSONObject = d.optJSONObject(it.a());
                    if (optJSONObject != null) {
                        arrayList.add(optJSONObject);
                    }
                }
                int e = CP0.e(UK.t(arrayList, 10));
                if (e < 16) {
                    e = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(e);
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    linkedHashMap.put(((JSONObject) next).optString("name"), next);
                }
                return linkedHashMap;
            case 15:
                try {
                    rk1 = this.P.T.e;
                } catch (Throwable th) {
                    rk1 = new RK1(th);
                }
                Object obj = this.P.j;
                if (rk1 instanceof RK1) {
                    rk1 = obj;
                }
                return (EnumC4457gz0) rk1;
            case 16:
                try {
                    rk12 = this.P.T.e;
                } catch (Throwable th2) {
                    rk12 = new RK1(th2);
                }
                Object obj2 = this.P.j;
                if (rk12 instanceof RK1) {
                    rk12 = obj2;
                }
                return (EnumC4457gz0) rk12;
            default:
                long andSet = this.P.q0.getAndSet(0L);
                long andSet2 = this.P.r0.getAndSet(0L);
                if (this.P.c0.q() || (andSet + andSet2 <= 0 ? System.currentTimeMillis() - this.P.h0 > 2500 : andSet <= andSet2)) {
                    this.P.p0.set(0);
                    return null;
                }
                if (this.P.p0.incrementAndGet() == 40) {
                    U41.s(this.P);
                }
                return "PC wali Maya";
        }
    }
}
