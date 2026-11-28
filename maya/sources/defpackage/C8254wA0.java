package defpackage;

import java.util.Date;
import java.util.HashMap;

/* renamed from: wA0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C8254wA0 implements X30 {
    public static final C8004vA0 R = new Object();
    public final HashMap N;
    public final HashMap O;
    public final C7504tA0 P;
    public boolean Q;

    public C8254wA0() {
        HashMap hashMap = new HashMap();
        this.N = hashMap;
        HashMap hashMap2 = new HashMap();
        this.O = hashMap2;
        this.P = C7504tA0.b;
        this.Q = false;
        hashMap2.put(String.class, C7754uA0.b);
        hashMap.remove(String.class);
        hashMap2.put(Boolean.class, C7754uA0.c);
        hashMap.remove(Boolean.class);
        hashMap2.put(Date.class, R);
        hashMap.remove(Date.class);
    }

    @Override // defpackage.X30
    public final X30 a(Class cls, InterfaceC2527Yh1 interfaceC2527Yh1) {
        this.N.put(cls, interfaceC2527Yh1);
        this.O.remove(cls);
        return this;
    }
}
