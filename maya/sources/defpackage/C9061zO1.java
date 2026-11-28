package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;

/* renamed from: zO1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C9061zO1 {
    public static final C1310Mp0 e = new C1310Mp0(13);
    public static volatile C9061zO1 f;
    public final File a;
    public final Object b = new Object();
    public List c;
    public boolean d;

    public C9061zO1(Context context) {
        this.a = new File(context.getFilesDir(), "scheduled_tasks.json");
    }

    public static void g(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!((C8811yO1) obj).m) {
                arrayList.add(obj);
            }
        }
        List k0 = SK.k0(arrayList, new C8403wl1(21));
        int size = k0.size() - 30;
        if (size > 0) {
            list.removeAll(SK.t0(SK.l0(k0, size)));
        }
    }

    public final List a() {
        List k0;
        synchronized (this.b) {
            try {
                List d = d();
                ArrayList arrayList = new ArrayList();
                for (Object obj : d) {
                    if (((C8811yO1) obj).m) {
                        arrayList.add(obj);
                    }
                }
                k0 = SK.k0(arrayList, new C8403wl1(20));
            } catch (Throwable th) {
                throw th;
            }
        }
        return k0;
    }

    public final C8811yO1 b(InterfaceC0543Ff0 interfaceC0543Ff0) {
        synchronized (this.b) {
            List d = d();
            int i = 0;
            if (!d.isEmpty()) {
                Iterator it = d.iterator();
                while (it.hasNext()) {
                    if (((C8811yO1) it.next()).m && (i = i + 1) < 0) {
                        TK.r();
                        throw null;
                    }
                }
            }
            if (i >= 20) {
                return null;
            }
            long currentTimeMillis = System.currentTimeMillis();
            HashSet hashSet = new HashSet();
            Iterator it2 = d.iterator();
            while (it2.hasNext()) {
                hashSet.add(Long.valueOf(((C8811yO1) it2.next()).a));
            }
            while (hashSet.contains(Long.valueOf(currentTimeMillis))) {
                currentTimeMillis++;
            }
            C8811yO1 c8811yO1 = (C8811yO1) interfaceC0543Ff0.l(Long.valueOf(currentTimeMillis));
            d.add(c8811yO1);
            g(d);
            f(d);
            return c8811yO1;
        }
    }

    public final C8811yO1 c(long j) {
        Object obj;
        C8811yO1 c8811yO1;
        synchronized (this.b) {
            try {
                Iterator it = d().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    obj = it.next();
                    if (((C8811yO1) obj).a == j) {
                        break;
                    }
                }
                c8811yO1 = (C8811yO1) obj;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c8811yO1;
    }

    public final List d() {
        List list = this.c;
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        try {
            C1074Ki c = T03.c(this.a, C8307wN1.i0);
            this.d = T03.d(c);
            String str = c.a;
            if (str != null) {
                arrayList.addAll(C1310Mp0.o(new JSONArray(str)));
            }
        } catch (Exception unused) {
        }
        ArrayList arrayList2 = new ArrayList(UK.t(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Long.valueOf(((C8811yO1) it.next()).a));
        }
        ArrayList c2 = AbstractC6966r03.c(System.currentTimeMillis(), arrayList2);
        boolean z = !c2.equals(arrayList2);
        if (z) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (((C8811yO1) arrayList.get(i)).a != ((Number) c2.get(i)).longValue()) {
                    arrayList.set(i, C8811yO1.a((C8811yO1) arrayList.get(i), ((Number) c2.get(i)).longValue(), 0L, 0L, 0, null, 0L, 0L, 0L, false, false, 32766));
                }
            }
        }
        this.c = arrayList;
        if (z) {
            f(arrayList);
        }
        return arrayList;
    }

    public final void e(C8811yO1 c8811yO1) {
        synchronized (this.b) {
            List d = d();
            Iterator it = d.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                } else if (((C8811yO1) it.next()).a == c8811yO1.a) {
                    break;
                } else {
                    i++;
                }
            }
            if (i < 0) {
                return;
            }
            if (TX2.b(d.get(i), c8811yO1)) {
                return;
            }
            d.set(i, c8811yO1);
            f(d);
        }
    }

    public final void f(List list) {
        this.c = list;
        try {
            boolean z = this.d;
            boolean isEmpty = list.isEmpty();
            if (z && isEmpty) {
                return;
            }
            AbstractC4084fU2.j(this.a, C1310Mp0.q(list).toString());
        } catch (Exception unused) {
        }
    }

    public final C8811yO1 h(long j, InterfaceC0543Ff0 interfaceC0543Ff0) {
        synchronized (this.b) {
            List d = d();
            Iterator it = d.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    i = -1;
                    break;
                }
                if (((C8811yO1) it.next()).a == j) {
                    break;
                }
                i++;
            }
            if (i < 0) {
                return null;
            }
            C8811yO1 c8811yO1 = (C8811yO1) interfaceC0543Ff0.l(d.get(i));
            if (!TX2.b(c8811yO1, d.get(i))) {
                d.set(i, c8811yO1);
                g(d);
                f(d);
            }
            return c8811yO1;
        }
    }
}
