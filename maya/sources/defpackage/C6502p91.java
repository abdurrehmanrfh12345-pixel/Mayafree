package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* renamed from: p91, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6502p91 {
    public final LinkedHashMap a;
    public int b;

    public C6502p91(int i) {
        switch (i) {
            case 1:
                this.a = new LinkedHashMap();
                return;
            default:
                this.b = 20;
                this.a = new LinkedHashMap();
                return;
        }
    }

    public synchronized List a() {
        List k0;
        k0 = SK.k0(this.a.values(), new C4528hG0(20));
        this.a.clear();
        return k0;
    }

    public void b(String str, String str2) {
        LinkedHashMap linkedHashMap = this.a;
        C0623Fz0 c0623Fz0 = (C0623Fz0) linkedHashMap.get(str);
        if (c0623Fz0 == null || c0623Fz0.f.O) {
            return;
        }
        linkedHashMap.put(str, C0623Fz0.a(c0623Fz0, null, null, false, null, null, EnumC0831Hz0.W, null, 0L, 0L, str2, 479));
    }

    public C0623Fz0 c(String str) {
        Object obj;
        LinkedHashMap linkedHashMap = this.a;
        C0623Fz0 c0623Fz0 = (C0623Fz0) linkedHashMap.get(str);
        if (c0623Fz0 != null) {
            return c0623Fz0;
        }
        Iterator it = linkedHashMap.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (TX2.b(((C0623Fz0) obj).b, str)) {
                break;
            }
        }
        return (C0623Fz0) obj;
    }

    public void d(C7196rw0 c7196rw0, long j) {
        LinkedHashMap linkedHashMap = this.a;
        String str = c7196rw0.a;
        if (((C0623Fz0) linkedHashMap.get(str)) != null) {
            return;
        }
        String str2 = c7196rw0.c;
        String str3 = c7196rw0.a;
        linkedHashMap.put(str, new C0623Fz0(str3, str3, false, c7196rw0.b, str2, EnumC0831Hz0.R, (String) null, j, (BU2.l(c7196rw0.e, 0, 120) * 1000) + j, 576));
    }

    public C0623Fz0 e(String str, long j, String str2, String str3) {
        EnumC0831Hz0.P.getClass();
        EnumC0831Hz0 l = C0779Hm0.l(str2);
        LinkedHashMap linkedHashMap = this.a;
        if (l == null) {
            return (C0623Fz0) linkedHashMap.get(str);
        }
        C0623Fz0 c0623Fz0 = (C0623Fz0) linkedHashMap.get(str);
        if (c0623Fz0 == null) {
            C0623Fz0 c0623Fz02 = new C0623Fz0(str, str, true, new C5756mA1("", ""), "", l, str3, j, j + 120000, 512);
            linkedHashMap.put(str, c0623Fz02);
            return c0623Fz02;
        }
        if (c0623Fz0.f.O) {
            return c0623Fz0;
        }
        C0623Fz0 a = C0623Fz0.a(c0623Fz0, null, null, false, null, null, l, str3 == null ? c0623Fz0.g : str3, 0L, 0L, null, 927);
        linkedHashMap.put(str, a);
        return a;
    }
}
