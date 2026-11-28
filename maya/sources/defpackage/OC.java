package defpackage;

import android.content.Context;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class OC {
    public static final C3841eW2 k = new C3841eW2(22);
    public static volatile OC l;
    public final File a;
    public final AS b;
    public final AtomicReference c;
    public boolean d;
    public final M92 e;
    public final ME1 f;
    public final M92 g;
    public final ME1 h;
    public long i;
    public boolean j;

    public OC(Context context) {
        this.a = new File(context.getFilesDir(), "chat_history.json");
        C2192Vb2 a = AbstractC5565lP0.a();
        AbstractC7349sY.b.getClass();
        this.b = AbstractC5815mP0.a(AbstractC6588pV.c(a, C0901Iq2.O.v0(1)));
        this.c = new AtomicReference(null);
        H30 h30 = H30.N;
        M92 b = AbstractC8066vP2.b(h30);
        this.e = b;
        this.f = new ME1(b);
        M92 b2 = AbstractC8066vP2.b(h30);
        this.g = b2;
        this.h = new ME1(b2);
        this.i = System.currentTimeMillis();
    }

    public static ArrayList d(JSONArray jSONArray) {
        C9204zy0 v = BU2.v(0, jSONArray.length());
        ArrayList arrayList = new ArrayList(UK.t(v, 10));
        Iterator it = v.iterator();
        while (((C8954yy0) it).P) {
            JSONObject jSONObject = jSONArray.getJSONObject(((AbstractC7704ty0) it).a());
            boolean optBoolean = jSONObject.optBoolean("m");
            arrayList.add(new PC(jSONObject.optLong("at"), jSONObject.optString("t"), optBoolean));
        }
        return arrayList;
    }

    public static String g(long j) {
        return AbstractC3830eU.i(j, new SimpleDateFormat("d MMM · HH:mm", Locale.getDefault()));
    }

    public static JSONArray h(List list) {
        JSONArray jSONArray = new JSONArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            PC pc = (PC) it.next();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("m", pc.a);
            jSONObject.put("t", pc.b);
            jSONObject.put("at", pc.c);
            jSONArray.put(jSONObject);
        }
        return jSONArray;
    }

    public final synchronized void a(QC qc) {
        c();
        if (AbstractC2396Xa2.p(qc.b)) {
            return;
        }
        M92 m92 = this.e;
        Collection collection = (Collection) m92.getValue();
        boolean z = qc.a;
        ArrayList e0 = SK.e0(new PC(System.currentTimeMillis(), qc.b, z), collection);
        m92.getClass();
        m92.j(null, e0);
        e();
    }

    public final void b() {
        Object obj;
        List list = (List) this.e.getValue();
        if (list.isEmpty()) {
            return;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            } else {
                obj = it.next();
                if (!((PC) obj).a) {
                    break;
                }
            }
        }
        PC pc = (PC) obj;
        if (pc == null) {
            pc = (PC) SK.K(list);
        }
        List singletonList = Collections.singletonList(new FS(this.i, AbstractC1564Pa2.p0(60, pc.b.replace('\n', ' ')), list));
        M92 m92 = this.g;
        List l0 = SK.l0(SK.d0((Iterable) m92.getValue(), singletonList), 50);
        m92.getClass();
        m92.j(null, l0);
    }

    public final void c() {
        if (this.j) {
            return;
        }
        this.j = true;
        C1074Ki c = T03.c(this.a, C2908ao.j0);
        this.d = T03.d(c);
        String str = c.a;
        if (str == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.i = jSONObject.optLong("currentStartedAt", System.currentTimeMillis());
            M92 m92 = this.e;
            JSONArray optJSONArray = jSONObject.optJSONArray("current");
            if (optJSONArray == null) {
                optJSONArray = new JSONArray();
            }
            ArrayList d = d(optJSONArray);
            m92.getClass();
            m92.j(null, d);
            JSONArray optJSONArray2 = jSONObject.optJSONArray("past");
            if (optJSONArray2 == null) {
                optJSONArray2 = new JSONArray();
            }
            M92 m922 = this.g;
            C9204zy0 v = BU2.v(0, optJSONArray2.length());
            ArrayList arrayList = new ArrayList(UK.t(v, 10));
            C8954yy0 it = v.iterator();
            while (it.P) {
                JSONObject jSONObject2 = optJSONArray2.getJSONObject(it.a());
                long optLong = jSONObject2.optLong("id");
                String optString = jSONObject2.optString("title");
                JSONArray optJSONArray3 = jSONObject2.optJSONArray("lines");
                if (optJSONArray3 == null) {
                    optJSONArray3 = new JSONArray();
                }
                arrayList.add(new FS(optLong, optString, d(optJSONArray3)));
            }
            List l0 = SK.l0(arrayList, 50);
            m922.getClass();
            m922.j(null, l0);
        } catch (Throwable unused) {
        }
    }

    public final void e() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("currentStartedAt", this.i);
        M92 m92 = this.e;
        jSONObject.put("current", h((List) m92.getValue()));
        JSONArray jSONArray = new JSONArray();
        M92 m922 = this.g;
        for (FS fs : (Iterable) m922.getValue()) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("id", fs.a);
            jSONObject2.put("title", fs.b);
            jSONObject2.put("lines", h(fs.c));
            jSONArray.put(jSONObject2);
        }
        jSONObject.put("past", jSONArray);
        String jSONObject3 = jSONObject.toString();
        boolean z = this.d;
        boolean z2 = ((List) m92.getValue()).isEmpty() && ((List) m922.getValue()).isEmpty();
        if (z && z2) {
            return;
        }
        this.c.set(jSONObject3);
        KX2.d(this.b, null, 0, new NC(this, null), 3);
    }

    public final synchronized ArrayList f() {
        Object obj;
        try {
            c();
            List list = (List) this.e.getValue();
            obj = null;
            if (!list.isEmpty()) {
                long j = this.i;
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (!((PC) next).a) {
                        obj = next;
                        break;
                    }
                }
                PC pc = (PC) obj;
                if (pc == null) {
                    pc = (PC) SK.K(list);
                }
                obj = new FS(j, AbstractC1564Pa2.p0(60, pc.b.replace('\n', ' ')), list);
            }
        } catch (Throwable th) {
            throw th;
        }
        return SK.d0((Iterable) this.g.getValue(), TK.n(obj));
    }
}
