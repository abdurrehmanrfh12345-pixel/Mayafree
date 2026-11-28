package defpackage;

import java.util.HashMap;
import java.util.Iterator;

/* renamed from: hE1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4521hE1 implements InterfaceC6231o40 {
    public static final HashMap Q;
    public final InterfaceC6231o40 N;
    public final InterfaceC0822Hx O;
    public final C6522pE1 P;

    static {
        HashMap hashMap = new HashMap();
        Q = hashMap;
        hashMap.put(1, C0254Cl.h);
        hashMap.put(8, C0254Cl.f);
        hashMap.put(6, C0254Cl.e);
        hashMap.put(5, C0254Cl.d);
        hashMap.put(4, C0254Cl.c);
        hashMap.put(0, C0254Cl.g);
    }

    public C4521hE1(WW ww, InterfaceC0822Hx interfaceC0822Hx, C6522pE1 c6522pE1) {
        this.N = ww;
        this.O = interfaceC0822Hx;
        this.P = c6522pE1;
    }

    @Override // defpackage.InterfaceC6231o40
    public final InterfaceC6481p40 b(int i) {
        if (d(i)) {
            return this.N.b(i);
        }
        return null;
    }

    @Override // defpackage.InterfaceC6231o40
    public final boolean d(int i) {
        if (this.N.d(i)) {
            C0254Cl c0254Cl = (C0254Cl) Q.get(Integer.valueOf(i));
            if (c0254Cl != null) {
                Iterator it = this.P.c(InterfaceC1644Pu2.class).iterator();
                while (it.hasNext()) {
                    InterfaceC1644Pu2 interfaceC1644Pu2 = (InterfaceC1644Pu2) it.next();
                    if (interfaceC1644Pu2 == null || !interfaceC1644Pu2.a(this.O, c0254Cl) || interfaceC1644Pu2.b()) {
                    }
                }
            }
            return true;
        }
        return false;
    }
}
