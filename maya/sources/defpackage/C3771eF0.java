package defpackage;

import java.util.LinkedHashMap;

/* renamed from: eF0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3771eF0 {
    public final InterfaceC3053bN1 a;
    public final InterfaceC0439Ef0 b;
    public final LinkedHashMap c = new LinkedHashMap();

    public C3771eF0(InterfaceC3053bN1 interfaceC3053bN1, C8179vs c8179vs) {
        this.a = interfaceC3053bN1;
        this.b = c8179vs;
    }

    public final InterfaceC0959Jf0 a(int i, Object obj, Object obj2) {
        C5802mM c5802mM;
        LinkedHashMap linkedHashMap = this.c;
        C3521dF0 c3521dF0 = (C3521dF0) linkedHashMap.get(obj);
        if (c3521dF0 != null && c3521dF0.c == i && TX2.b(c3521dF0.b, obj2)) {
            InterfaceC0959Jf0 interfaceC0959Jf0 = c3521dF0.d;
            if (interfaceC0959Jf0 != null) {
                return interfaceC0959Jf0;
            }
            c5802mM = new C5802mM(new K8(14, c3521dF0.e, c3521dF0), true, 1403994769);
            c3521dF0.d = c5802mM;
        } else {
            C3521dF0 c3521dF02 = new C3521dF0(this, i, obj, obj2);
            linkedHashMap.put(obj, c3521dF02);
            InterfaceC0959Jf0 interfaceC0959Jf02 = c3521dF02.d;
            if (interfaceC0959Jf02 != null) {
                return interfaceC0959Jf02;
            }
            c5802mM = new C5802mM(new K8(14, this, c3521dF02), true, 1403994769);
            c3521dF02.d = c5802mM;
        }
        return c5802mM;
    }

    public final Object b(Object obj) {
        if (obj == null) {
            return null;
        }
        C3521dF0 c3521dF0 = (C3521dF0) this.c.get(obj);
        if (c3521dF0 != null) {
            return c3521dF0.b;
        }
        InterfaceC4022fF0 interfaceC4022fF0 = (InterfaceC4022fF0) this.b.a();
        int a = interfaceC4022fF0.a(obj);
        if (a != -1) {
            return interfaceC4022fF0.d(a);
        }
        return null;
    }
}
