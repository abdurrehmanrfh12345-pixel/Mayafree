package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: c00, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3208c00 {
    public final InterfaceC0439Ef0 a = C3309cP.f0;
    public final long b = 180000;
    public final long c = 120000;
    public final HashMap d = new HashMap();
    public final HashMap e = new HashMap();

    /* JADX WARN: Removed duplicated region for block: B:17:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(NL nl, CS cs) {
        C2958b00 c2958b00;
        int i;
        try {
            if (cs instanceof C2958b00) {
                c2958b00 = (C2958b00) cs;
                int i2 = c2958b00.S;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    c2958b00.S = i2 - Integer.MIN_VALUE;
                    Object obj = c2958b00.Q;
                    Object obj2 = EnumC7579tT.N;
                    i = c2958b00.S;
                    if (i != 0) {
                        LX2.c(obj);
                        c2958b00.S = 1;
                        obj = nl.x(c2958b00);
                        if (obj == obj2) {
                            return obj2;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        LX2.c(obj);
                    }
                    return (TZ) obj;
                }
            }
            if (i != 0) {
            }
            return (TZ) obj;
        } catch (PZ unused) {
            return null;
        }
        c2958b00 = new C2958b00(this, cs);
        Object obj3 = c2958b00.Q;
        Object obj22 = EnumC7579tT.N;
        i = c2958b00.S;
    }

    public final void b() {
        long longValue = ((Number) this.a.a()).longValue();
        long max = Math.max(this.b, this.c);
        HashMap hashMap = this.e;
        Iterator it = hashMap.entrySet().iterator();
        while (it.hasNext()) {
            if (Boolean.valueOf(longValue - ((QZ) ((Map.Entry) it.next()).getValue()).c > max).booleanValue()) {
                it.remove();
            }
        }
        YK.x(hashMap.entrySet(), new C1537Ou(longValue, this, 1));
    }
}
