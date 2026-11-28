package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: Zb2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2608Zb2 {
    public static final C1310Mp0 f = new C1310Mp0(15);
    public static volatile C2608Zb2 g;
    public boolean a;
    public boolean b;
    public final Object c;
    public final Object d;
    public Object e;

    public C2608Zb2(File file) {
        this.c = file;
        this.d = new Object();
        this.e = new ArrayList();
    }

    public static void a(C2608Zb2 c2608Zb2, String str, String str2, boolean z, String str3, String str4) {
        Long l;
        long currentTimeMillis = System.currentTimeMillis();
        synchronized (c2608Zb2.d) {
            try {
                c2608Zb2.d();
                Iterator it = ((ArrayList) c2608Zb2.e).iterator();
                if (it.hasNext()) {
                    Long valueOf = Long.valueOf(((C2400Xb2) it.next()).a);
                    while (it.hasNext()) {
                        Long valueOf2 = Long.valueOf(((C2400Xb2) it.next()).a);
                        if (valueOf.compareTo(valueOf2) < 0) {
                            valueOf = valueOf2;
                        }
                    }
                    l = valueOf;
                } else {
                    l = null;
                }
                long longValue = l != null ? l.longValue() : 0L;
                ((ArrayList) c2608Zb2.e).add(new C2400Xb2(currentTimeMillis > longValue ? currentTimeMillis : longValue + 1, currentTimeMillis, AbstractC1564Pa2.p0(60, AbstractC1564Pa2.s0(str).toString()), str2, z, AbstractC1564Pa2.p0(200, AbstractC1564Pa2.s0(str3.replace('\n', ' ')).toString()), str4));
                c2608Zb2.e = new ArrayList(C1310Mp0.G((ArrayList) c2608Zb2.e, currentTimeMillis));
                c2608Zb2.e();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int b(List list) {
        int size;
        if (!list.isEmpty()) {
            int size2 = list.size();
            List list2 = (List) this.c;
            if (size2 <= list2.size() && (size = list2.size() - list.size()) >= 0) {
                int i = 0;
                while (true) {
                    int size3 = list.size();
                    for (int i2 = 0; i2 < size3; i2++) {
                        if (!TX2.b(list2.get(i + i2), list.get(i2))) {
                            if (i == size) {
                                break;
                            }
                            i++;
                        }
                    }
                    return i;
                }
            }
        }
        return -1;
    }

    public C8405wm c(EnumC7405sm enumC7405sm, String str, int i) {
        int i2;
        if (i >= 0) {
            int[] iArr = (int[]) this.d;
            if (i <= iArr.length - 1) {
                i2 = iArr[i];
                return new C8405wm(enumC7405sm, str, i2);
            }
        }
        i2 = 0;
        return new C8405wm(enumC7405sm, str, i2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r3v7 */
    public void d() {
        if (this.a) {
            return;
        }
        this.a = true;
        C1074Ki c = T03.c((File) this.c, C7002r92.S);
        this.b = T03.d(c);
        Long l = null;
        String str = c.a;
        List<C2400Xb2> t = str != null ? C1310Mp0.t(str) : null;
        if (t == null) {
            t = H30.N;
        }
        HashSet hashSet = new HashSet(t.size() * 2);
        Iterator it = t.iterator();
        if (it.hasNext()) {
            l = Long.valueOf(((C2400Xb2) it.next()).a);
            while (it.hasNext()) {
                Long valueOf = Long.valueOf(((C2400Xb2) it.next()).a);
                if (l.compareTo(valueOf) < 0) {
                    l = valueOf;
                }
            }
        }
        long longValue = l != null ? l.longValue() : 0L;
        ?? arrayList = new ArrayList(t.size());
        boolean z = false;
        for (C2400Xb2 c2400Xb2 : t) {
            if (hashSet.add(Long.valueOf(c2400Xb2.a))) {
                arrayList.add(c2400Xb2);
            } else {
                longValue++;
                hashSet.add(Long.valueOf(longValue));
                arrayList.add(new C2400Xb2(longValue, c2400Xb2.b, c2400Xb2.c, c2400Xb2.d, c2400Xb2.e, c2400Xb2.f, c2400Xb2.g));
                z = true;
            }
        }
        if (!z) {
            arrayList = t;
        }
        this.e = new ArrayList((Collection) arrayList);
        if (arrayList != t) {
            e();
        }
    }

    public void e() {
        boolean z = this.b;
        boolean isEmpty = ((ArrayList) this.e).isEmpty();
        if (z && isEmpty) {
            return;
        }
        ArrayList arrayList = (ArrayList) this.e;
        JSONArray jSONArray = new JSONArray();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C2400Xb2 c2400Xb2 = (C2400Xb2) it.next();
            jSONArray.put(new JSONObject().put("id", c2400Xb2.a).put("at", c2400Xb2.b).put("chat", c2400Xb2.c).put("kind", c2400Xb2.d).put("owner", c2400Xb2.e).put("note", c2400Xb2.f).put("outcome", c2400Xb2.g));
        }
        AbstractC4084fU2.j((File) this.c, new JSONObject().put("v", 1).put("entries", jSONArray).toString());
    }

    public C2608Zb2(Context context, String str, C3874ef c3874ef, boolean z, boolean z2) {
        this.c = context;
        this.d = str;
        this.e = c3874ef;
        this.a = z;
        this.b = z2;
    }

    public C2608Zb2(List list, int[] iArr, boolean z, boolean z2, HashMap hashMap) {
        this.c = list;
        this.d = iArr;
        this.a = z;
        this.b = z2;
        this.e = hashMap;
    }
}
