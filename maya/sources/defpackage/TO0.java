package defpackage;

import android.content.Context;
import android.os.Handler;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class TO0 {
    public static final C3160bo0 h = new C3160bo0(3);
    public static volatile TO0 i;
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;
    public Object g;

    public TO0(Context context) {
        this.b = context.getApplicationContext();
        this.c = new File(context.getFilesDir(), "maya_macros.json");
        this.d = new File(context.getFilesDir(), "maya_macro_draft.json");
        this.e = new File(context.getFilesDir(), "maya_macros_seed.json");
        this.f = new Object();
    }

    public static long h(List list, long j) {
        HashSet hashSet = new HashSet();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            hashSet.add(Long.valueOf(((QO0) it.next()).a));
        }
        while (hashSet.contains(Long.valueOf(j))) {
            j++;
        }
        return j;
    }

    public static int l(Set set, QO0 qo0) {
        C6534pH1 c6534pH1 = SO0.a;
        StringBuilder i2 = AbstractC1815Rl1.i(qo0.b, " ");
        i2.append(qo0.c);
        Set a = SO0.a(i2.toString());
        Set<String> set2 = set;
        if ((set2 instanceof Collection) && set2.isEmpty()) {
            return 0;
        }
        int i3 = 0;
        for (String str : set2) {
            Set<String> set3 = a;
            if (!(set3 instanceof Collection) || !set3.isEmpty()) {
                for (String str2 : set3) {
                    if (AbstractC1564Pa2.x(str2, str, false) || AbstractC1564Pa2.x(str, str2, false)) {
                        i3++;
                        if (i3 < 0) {
                            TK.r();
                            throw null;
                        }
                    }
                }
            }
        }
        return i3;
    }

    public List a() {
        List q0;
        synchronized (this.f) {
            q0 = SK.q0(f());
        }
        return q0;
    }

    public C9126ze2 b() {
        Object c8626xe2;
        if (this.a) {
            c8626xe2 = new C8876ye2((C6522pE1) this.f, (C6522pE1) this.g, (C4911in1) this.e, (Executor) this.b, (ScheduledExecutorService) this.c, (Handler) this.d);
        } else {
            c8626xe2 = new C8626xe2((C4911in1) this.e, (Executor) this.b, (ScheduledExecutorService) this.c, (Handler) this.d);
        }
        return new C9126ze2(c8626xe2, 0);
    }

    public void c() {
        synchronized (this.f) {
            try {
                if (((File) this.d).exists()) {
                    ((File) this.d).delete();
                }
            } catch (Exception unused) {
            }
        }
    }

    public void d(long j) {
        synchronized (this.f) {
            List<QO0> f = f();
            if (!f.isEmpty()) {
                for (QO0 qo0 : f) {
                    if (qo0.a == j && qo0.i) {
                        return;
                    }
                }
            }
            f.size();
            YK.y(f, new C0938Ja(6, j));
            j(f);
            f.size();
        }
    }

    public QO0 e(String str) {
        Object obj;
        synchronized (this.f) {
            try {
                List<QO0> f = f();
                String obj2 = AbstractC1564Pa2.s0(str).toString();
                Iterator it = f.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (AbstractC2396Xa2.o(((QO0) obj).b, obj2)) {
                        break;
                    }
                }
                QO0 qo0 = (QO0) obj;
                if (qo0 != null) {
                    return qo0;
                }
                Set a = SO0.a(obj2);
                if (a.isEmpty()) {
                    return null;
                }
                ArrayList arrayList = new ArrayList(UK.t(f, 10));
                for (QO0 qo02 : f) {
                    arrayList.add(new C1727Qp1(qo02, Integer.valueOf(l(a, qo02))));
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    if (((Number) ((C1727Qp1) next).O).intValue() > 0) {
                        arrayList2.add(next);
                    }
                }
                C1727Qp1 c1727Qp1 = (C1727Qp1) SK.Y(arrayList2, new C7107ra(new C4528hG0(8), 14));
                return c1727Qp1 != null ? (QO0) c1727Qp1.N : null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(24:(24:50|51|52|54|55|56|(3:58|59|60)|70|71|72|73|74|(1:76)(1:175)|77|(1:79)|80|(6:82|(1:84)(3:89|(1:91)(4:93|(2:94|(2:96|(1:99)(1:98))(2:160|161))|100|(7:106|(1:108)|109|(3:111|(2:113|114)(2:116|(2:118|119)(4:120|(1:122)|123|124))|115)|125|126|(11:128|(4:130|(5:133|(1:135)|(3:137|138|139)(1:141)|140|131)|142|143)(1:158)|144|(1:146)(1:157)|147|(1:149)(1:156)|150|(1:152)(1:155)|153|154|88)(4:159|86|87|88))(2:103|(1:105)))|92)|85|86|87|88)|162|163|164|165|166|(2:171|172)(1:169)|170)|54|55|56|(0)|70|71|72|73|74|(0)(0)|77|(0)|80|(0)|162|163|164|165|166|(0)|171|172|170) */
    /* JADX WARN: Can't wrap try/catch for region: R(6:46|(2:47|48)|(24:(24:50|51|52|54|55|56|(3:58|59|60)|70|71|72|73|74|(1:76)(1:175)|77|(1:79)|80|(6:82|(1:84)(3:89|(1:91)(4:93|(2:94|(2:96|(1:99)(1:98))(2:160|161))|100|(7:106|(1:108)|109|(3:111|(2:113|114)(2:116|(2:118|119)(4:120|(1:122)|123|124))|115)|125|126|(11:128|(4:130|(5:133|(1:135)|(3:137|138|139)(1:141)|140|131)|142|143)(1:158)|144|(1:146)(1:157)|147|(1:149)(1:156)|150|(1:152)(1:155)|153|154|88)(4:159|86|87|88))(2:103|(1:105)))|92)|85|86|87|88)|162|163|164|165|166|(2:171|172)(1:169)|170)|54|55|56|(0)|70|71|72|73|74|(0)(0)|77|(0)|80|(0)|162|163|164|165|166|(0)|171|172|170)|184|51|52) */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x03d0, code lost:
    
        r9 = false;
        r17 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x03ce, code lost:
    
        r17 = r11;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:168:0x03d3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x021b  */
    /* JADX WARN: Type inference failed for: r15v9, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r17v11 */
    /* JADX WARN: Type inference failed for: r17v12 */
    /* JADX WARN: Type inference failed for: r17v13 */
    /* JADX WARN: Type inference failed for: r17v14 */
    /* JADX WARN: Type inference failed for: r17v15 */
    /* JADX WARN: Type inference failed for: r17v16 */
    /* JADX WARN: Type inference failed for: r17v18, types: [long] */
    /* JADX WARN: Type inference failed for: r17v20 */
    /* JADX WARN: Type inference failed for: r17v21 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r17v5 */
    /* JADX WARN: Type inference failed for: r17v6 */
    /* JADX WARN: Type inference failed for: r17v8 */
    /* JADX WARN: Type inference failed for: r17v9 */
    /* JADX WARN: Type inference failed for: r41v0, types: [TO0] */
    /* JADX WARN: Type inference failed for: r9v25, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List f() {
        H30 h30;
        ?? r17;
        int i2;
        boolean z;
        int read;
        JSONArray optJSONArray;
        int length;
        int i3;
        JSONArray jSONArray;
        String str;
        Object obj;
        boolean z2;
        String str2;
        int i4;
        String str3;
        boolean z3;
        File file;
        H30 h302;
        int i5;
        String str4;
        long h2;
        JSONArray jSONArray2;
        String str5;
        H30 h303;
        H30 h304 = H30.N;
        String str6 = "name";
        String str7 = "tool";
        String str8 = "steps";
        List list = (List) this.g;
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        try {
            C1074Ki c = T03.c((File) this.c, YG0.c0);
            this.a = T03.d(c);
            String str9 = c.a;
            if (str9 != null) {
                JSONArray jSONArray3 = new JSONArray(str9);
                int length2 = jSONArray3.length();
                int i6 = 0;
                while (i6 < length2) {
                    JSONObject jSONObject = jSONArray3.getJSONObject(i6);
                    JSONArray optJSONArray2 = jSONObject.optJSONArray("steps");
                    if (optJSONArray2 == null) {
                        optJSONArray2 = new JSONArray();
                    }
                    ArrayList arrayList2 = new ArrayList();
                    int length3 = optJSONArray2.length();
                    h30 = h304;
                    int i7 = 0;
                    while (i7 < length3) {
                        int i8 = length3;
                        try {
                            JSONObject jSONObject2 = optJSONArray2.getJSONObject(i7);
                            int i9 = length2;
                            JSONArray jSONArray4 = jSONArray3;
                            String optString = jSONObject2.optString("tool");
                            JSONObject optJSONObject = jSONObject2.optJSONObject("args");
                            if (optJSONObject == null) {
                                optJSONObject = new JSONObject();
                            }
                            arrayList2.add(new UO0(optString, optJSONObject));
                            i7++;
                            length3 = i8;
                            length2 = i9;
                            jSONArray3 = jSONArray4;
                        } catch (Exception unused) {
                        }
                    }
                    int i10 = length2;
                    JSONArray jSONArray5 = jSONArray3;
                    r17 = jSONObject.optLong("id");
                    String optString2 = jSONObject.optString("name");
                    String optString3 = jSONObject.optString("intent");
                    String optString4 = jSONObject.optString("paramName");
                    String str10 = optString4.length() == 0 ? null : optString4;
                    long optLong = jSONObject.optLong("createdAt");
                    int optInt = jSONObject.optInt("playCount", 0);
                    JSONArray optJSONArray3 = jSONObject.optJSONArray("params");
                    if (optJSONArray3 != null) {
                        C9204zy0 v = BU2.v(0, optJSONArray3.length());
                        ?? arrayList3 = new ArrayList();
                        C8954yy0 it = v.iterator();
                        while (it.P) {
                            String optString5 = optJSONArray3.optString(it.a());
                            if (optString5.length() == 0) {
                                optString5 = null;
                            }
                            if (optString5 != null) {
                                arrayList3.add(optString5);
                            }
                        }
                        h303 = arrayList3;
                    } else {
                        h303 = h30;
                    }
                    arrayList.add(new QO0(r17, optString2, optString3, str10, arrayList2, optLong, optInt, h303, jSONObject.optBoolean("builtin", false)));
                    i6++;
                    h304 = h30;
                    length2 = i10;
                    jSONArray3 = jSONArray5;
                }
            }
        } catch (Exception unused2) {
        }
        h30 = h304;
        ArrayList arrayList4 = new ArrayList(UK.t(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList4.add(Long.valueOf(((QO0) it2.next()).a));
        }
        ArrayList c2 = AbstractC6966r03.c(System.currentTimeMillis(), arrayList4);
        boolean z4 = !c2.equals(arrayList4);
        if (z4) {
            int size = arrayList.size();
            int i11 = 0;
            r17 = r17;
            while (i11 < size) {
                if (((QO0) arrayList.get(i11)).a != ((Number) c2.get(i11)).longValue()) {
                    long j = ((QO0) arrayList.get(i11)).a;
                    Object obj2 = c2.get(i11);
                    String str11 = ((QO0) arrayList.get(i11)).b;
                    Objects.toString(obj2);
                    r17 = 0;
                    arrayList.set(i11, QO0.a((QO0) arrayList.get(i11), ((Number) c2.get(i11)).longValue(), 0, false, 510));
                }
                i11++;
                r17 = r17;
            }
        }
        this.g = arrayList;
        if (this.a) {
            return arrayList;
        }
        File file2 = (File) this.e;
        try {
            if (file2.exists()) {
                i2 = new JSONObject(AbstractC1250Ma0.k(file2)).optInt("version", 0);
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(((Context) this.b).getAssets().open("macros/builtin_macros.json"), GC.a), 8192);
                StringWriter stringWriter = new StringWriter();
                char[] cArr = new char[8192];
                read = bufferedReader.read(cArr);
                while (read >= 0) {
                    r17 = z4;
                    try {
                        stringWriter.write(cArr, 0, read);
                        read = bufferedReader.read(cArr);
                        z4 = r17 == true ? 1 : 0;
                    } catch (Throwable th) {
                        th = th;
                        Throwable th2 = th;
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            PZ2.s(bufferedReader, th2);
                            throw th3;
                        }
                    }
                }
                r17 = z4;
                JSONObject jSONObject3 = new JSONObject(stringWriter.toString());
                PZ2.s(bufferedReader, null);
                int optInt2 = jSONObject3.optInt("version", 0);
                boolean z5 = optInt2 <= i2;
                optJSONArray = jSONObject3.optJSONArray("macros");
                if (optJSONArray == null) {
                    optJSONArray = new JSONArray();
                }
                length = optJSONArray.length();
                i3 = 0;
                boolean z6 = false;
                while (i3 < length) {
                    JSONObject optJSONObject2 = optJSONArray.optJSONObject(i3);
                    if (optJSONObject2 == null) {
                        str = str6;
                        str3 = str7;
                        str2 = str8;
                        file = file2;
                        z2 = z5;
                        jSONArray = optJSONArray;
                    } else {
                        jSONArray = optJSONArray;
                        String k = AbstractC8195vw.k(str6, optJSONObject2);
                        if (k.length() == 0) {
                            str = str6;
                        } else {
                            Iterator it3 = arrayList.iterator();
                            while (true) {
                                if (!it3.hasNext()) {
                                    str = str6;
                                    obj = null;
                                    break;
                                }
                                obj = it3.next();
                                str = str6;
                                if (AbstractC2396Xa2.o(((QO0) obj).b, k)) {
                                    break;
                                }
                                str6 = str;
                            }
                            QO0 qo0 = (QO0) obj;
                            if (qo0 == null || z5) {
                                z2 = z5;
                                ArrayList arrayList5 = new ArrayList();
                                JSONArray optJSONArray4 = optJSONObject2.optJSONArray(str8);
                                if (optJSONArray4 == null) {
                                    optJSONArray4 = new JSONArray();
                                }
                                JSONArray jSONArray6 = optJSONArray4;
                                str2 = str8;
                                int length4 = jSONArray6.length();
                                i4 = length;
                                int i12 = 0;
                                while (i12 < length4) {
                                    int i13 = length4;
                                    JSONArray jSONArray7 = jSONArray6;
                                    boolean z7 = z6;
                                    JSONObject optJSONObject3 = jSONArray7.optJSONObject(i12);
                                    if (optJSONObject3 == null) {
                                        str5 = str7;
                                        jSONArray2 = jSONArray7;
                                    } else {
                                        jSONArray2 = jSONArray7;
                                        String k2 = AbstractC8195vw.k(str7, optJSONObject3);
                                        if (k2.length() == 0) {
                                            str5 = str7;
                                        } else {
                                            str5 = str7;
                                            JSONObject optJSONObject4 = optJSONObject3.optJSONObject("args");
                                            if (optJSONObject4 == null) {
                                                optJSONObject4 = new JSONObject();
                                            }
                                            arrayList5.add(new UO0(k2, optJSONObject4));
                                        }
                                    }
                                    i12++;
                                    z6 = z7;
                                    length4 = i13;
                                    jSONArray6 = jSONArray2;
                                    str7 = str5;
                                }
                                str3 = str7;
                                z3 = z6;
                                if (arrayList5.isEmpty()) {
                                    file = file2;
                                    i5 = optInt2;
                                    i3++;
                                    file2 = file;
                                    optInt2 = i5;
                                    optJSONArray = jSONArray;
                                    z5 = z2;
                                    str8 = str2;
                                    str6 = str;
                                    z6 = z3;
                                    length = i4;
                                    str7 = str3;
                                } else {
                                    JSONArray optJSONArray5 = optJSONObject2.optJSONArray("params");
                                    if (optJSONArray5 != null) {
                                        C9204zy0 v2 = BU2.v(0, optJSONArray5.length());
                                        ?? arrayList6 = new ArrayList();
                                        C8954yy0 it4 = v2.iterator();
                                        while (it4.P) {
                                            String obj3 = AbstractC1564Pa2.s0(optJSONArray5.optString(it4.a())).toString();
                                            if (obj3.length() == 0) {
                                                obj3 = null;
                                            }
                                            if (obj3 != null) {
                                                arrayList6.add(obj3);
                                            }
                                        }
                                        h302 = arrayList6;
                                    } else {
                                        h302 = h30;
                                    }
                                    YK.y(arrayList, new J8(k, 28));
                                    file = file2;
                                    if (qo0 != null) {
                                        h2 = qo0.a;
                                        i5 = optInt2;
                                        str4 = k;
                                    } else {
                                        i5 = optInt2;
                                        str4 = k;
                                        h2 = h(arrayList, System.currentTimeMillis() + i3);
                                    }
                                    arrayList.add(new QO0(h2, str4, AbstractC8195vw.k("intent", optJSONObject2), (String) SK.M(h302), arrayList5, qo0 != null ? qo0.f : System.currentTimeMillis(), qo0 != null ? qo0.g : 0, h302, true));
                                    z3 = true;
                                    i3++;
                                    file2 = file;
                                    optInt2 = i5;
                                    optJSONArray = jSONArray;
                                    z5 = z2;
                                    str8 = str2;
                                    str6 = str;
                                    z6 = z3;
                                    length = i4;
                                    str7 = str3;
                                }
                            } else if (!qo0.i) {
                                arrayList.set(arrayList.indexOf(qo0), QO0.a(qo0, 0L, 0, true, 255));
                                z6 = true;
                            }
                        }
                        str3 = str7;
                        str2 = str8;
                        file = file2;
                        z2 = z5;
                    }
                    i4 = length;
                    z3 = z6;
                    i5 = optInt2;
                    i3++;
                    file2 = file;
                    optInt2 = i5;
                    optJSONArray = jSONArray;
                    z5 = z2;
                    str8 = str2;
                    str6 = str;
                    z6 = z3;
                    length = i4;
                    str7 = str3;
                }
                boolean z8 = z6;
                AbstractC1250Ma0.o(file2, new JSONObject().put("version", optInt2).toString());
                z = z8;
                boolean z9 = r17;
                if (!z || z9) {
                    j(arrayList);
                }
                return arrayList;
            }
            StringWriter stringWriter2 = new StringWriter();
            char[] cArr2 = new char[8192];
            read = bufferedReader.read(cArr2);
            while (read >= 0) {
            }
            r17 = z4;
            JSONObject jSONObject32 = new JSONObject(stringWriter2.toString());
            PZ2.s(bufferedReader, null);
            int optInt22 = jSONObject32.optInt("version", 0);
            if (optInt22 <= i2) {
            }
            optJSONArray = jSONObject32.optJSONArray("macros");
            if (optJSONArray == null) {
            }
            length = optJSONArray.length();
            i3 = 0;
            boolean z62 = false;
            while (i3 < length) {
            }
            boolean z82 = z62;
            AbstractC1250Ma0.o(file2, new JSONObject().put("version", optInt22).toString());
            z = z82;
            boolean z92 = r17;
            if (!z) {
            }
            j(arrayList);
            return arrayList;
        } catch (Throwable th4) {
            th = th4;
            r17 = z4;
        }
        i2 = 0;
        BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(((Context) this.b).getAssets().open("macros/builtin_macros.json"), GC.a), 8192);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RO0 g() {
        H30 h30;
        synchronized (this.f) {
            try {
                if (!((File) this.d).exists()) {
                    return null;
                }
                JSONObject jSONObject = new JSONObject(AbstractC1250Ma0.k((File) this.d));
                long optLong = jSONObject.optLong("startedAt");
                if (System.currentTimeMillis() - optLong > 21600000) {
                    ((File) this.d).delete();
                    return null;
                }
                JSONArray optJSONArray = jSONObject.optJSONArray("steps");
                if (optJSONArray == null) {
                    optJSONArray = new JSONArray();
                }
                ArrayList arrayList = new ArrayList();
                int length = optJSONArray.length();
                for (int i2 = 0; i2 < length; i2++) {
                    JSONObject jSONObject2 = optJSONArray.getJSONObject(i2);
                    String optString = jSONObject2.optString("tool");
                    JSONObject optJSONObject = jSONObject2.optJSONObject("args");
                    if (optJSONObject == null) {
                        optJSONObject = new JSONObject();
                    }
                    arrayList.add(new UO0(optString, optJSONObject));
                }
                String optString2 = jSONObject.optString("name");
                String optString3 = jSONObject.optString("intent");
                String optString4 = jSONObject.optString("paramName");
                String str = optString4.length() == 0 ? null : optString4;
                JSONArray optJSONArray2 = jSONObject.optJSONArray("params");
                if (optJSONArray2 != null) {
                    C9204zy0 v = BU2.v(0, optJSONArray2.length());
                    ArrayList arrayList2 = new ArrayList();
                    C8954yy0 it = v.iterator();
                    while (it.P) {
                        String optString5 = optJSONArray2.optString(it.a());
                        if (optString5.length() == 0) {
                            optString5 = null;
                        }
                        if (optString5 != null) {
                            arrayList2.add(optString5);
                        }
                    }
                    h30 = arrayList2;
                } else {
                    h30 = H30.N;
                }
                return new RO0(optString2, optString3, str, arrayList, optLong, h30);
            } catch (Exception unused) {
                return null;
            }
        }
    }

    public QO0 i(String str, String str2, List list, List list2) {
        QO0 qo0;
        synchronized (this.f) {
            try {
                List f = f();
                YK.y(f, new J8(str, 27));
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    String obj = AbstractC1564Pa2.s0((String) it.next()).toString();
                    if (obj.length() == 0) {
                        obj = null;
                    }
                    if (obj != null) {
                        arrayList.add(obj);
                    }
                }
                qo0 = new QO0(h(f, System.currentTimeMillis()), AbstractC1564Pa2.s0(str).toString(), AbstractC1564Pa2.s0(str2).toString(), (String) SK.M(arrayList), list2, System.currentTimeMillis(), 0, arrayList, false);
                f.add(qo0);
                while (f.size() > 50) {
                    Iterator it2 = f.iterator();
                    int i2 = 0;
                    while (true) {
                        if (!it2.hasNext()) {
                            i2 = -1;
                            break;
                        }
                        if (!((QO0) it2.next()).i) {
                            break;
                        }
                        i2++;
                    }
                    if (i2 < 0) {
                        break;
                    }
                    f.remove(i2);
                }
                j(f);
            } catch (Throwable th) {
                throw th;
            }
        }
        return qo0;
    }

    public void j(List list) {
        this.g = list;
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                QO0 qo0 = (QO0) it.next();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", qo0.a);
                jSONObject.put("name", qo0.b);
                jSONObject.put("intent", qo0.c);
                Object obj = qo0.d;
                if (obj == null) {
                    obj = "";
                }
                jSONObject.put("paramName", obj);
                JSONArray jSONArray2 = new JSONArray();
                Iterator it2 = qo0.h.iterator();
                while (it2.hasNext()) {
                    jSONArray2.put((String) it2.next());
                }
                jSONObject.put("params", jSONArray2);
                jSONObject.put("createdAt", qo0.f);
                jSONObject.put("playCount", qo0.g);
                jSONObject.put("builtin", qo0.i);
                JSONArray jSONArray3 = new JSONArray();
                for (UO0 uo0 : qo0.e) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("tool", uo0.a);
                    jSONObject2.put("args", uo0.b);
                    jSONArray3.put(jSONObject2);
                }
                jSONObject.put("steps", jSONArray3);
                jSONArray.put(jSONObject);
            }
            boolean z = this.a;
            boolean isEmpty = list.isEmpty();
            if (z && isEmpty) {
                return;
            }
            AbstractC4084fU2.j((File) this.c, jSONArray.toString());
        } catch (Exception unused) {
        }
    }

    public void k(RO0 ro0) {
        synchronized (this.f) {
            try {
                File file = (File) this.d;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("name", ro0.a);
                jSONObject.put("intent", ro0.b);
                Object obj = ro0.c;
                if (obj == null) {
                    obj = "";
                }
                jSONObject.put("paramName", obj);
                JSONArray jSONArray = new JSONArray();
                Iterator it = ro0.f.iterator();
                while (it.hasNext()) {
                    jSONArray.put((String) it.next());
                }
                jSONObject.put("params", jSONArray);
                jSONObject.put("startedAt", ro0.e);
                JSONArray jSONArray2 = new JSONArray();
                for (UO0 uo0 : ro0.d) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("tool", uo0.a);
                    jSONObject2.put("args", uo0.b);
                    jSONArray2.put(jSONObject2);
                }
                jSONObject.put("steps", jSONArray2);
                AbstractC1250Ma0.o(file, jSONObject.toString());
            } catch (Exception unused) {
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public TO0(ExecutorC3081bU1 executorC3081bU1, ScheduledExecutorServiceC3653dm0 scheduledExecutorServiceC3653dm0, Handler handler, C4911in1 c4911in1, C6522pE1 c6522pE1, C6522pE1 c6522pE12) {
        boolean z;
        this.b = executorC3081bU1;
        this.c = scheduledExecutorServiceC3653dm0;
        this.d = handler;
        this.e = c4911in1;
        this.f = c6522pE1;
        this.g = c6522pE12;
        boolean a = c6522pE12.a(AbstractC0049Al2.class);
        boolean a2 = c6522pE1.a(C3259cC1.class);
        boolean a3 = c6522pE1.a(C7813uP.class);
        if (a || a2 || a3 || new C2180Uy2(c6522pE1).a) {
            z = true;
        } else {
            z = false;
        }
        this.a = z;
    }
}
