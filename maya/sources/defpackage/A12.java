package defpackage;

import android.os.SystemClock;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class A12 extends AbstractC5016jD0 implements InterfaceC0959Jf0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C2723a32 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ A12(C2723a32 c2723a32, int i) {
        super(2);
        this.O = i;
        this.P = c2723a32;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        Object obj3;
        C8970z12 e;
        switch (this.O) {
            case 0:
                String str = (String) obj;
                C5839mV0 c5839mV0 = (C5839mV0) obj2;
                C2723a32 c2723a32 = this.P;
                Iterator it = c2723a32.b.b().iterator();
                while (true) {
                    if (it.hasNext()) {
                        obj3 = it.next();
                        if (AbstractC2396Xa2.o(C2723a32.o((C8970z12) obj3), str)) {
                        }
                    } else {
                        obj3 = null;
                    }
                }
                C8970z12 c8970z12 = (C8970z12) obj3;
                if (c8970z12 != null) {
                    c2723a32.k(c8970z12.a, c5839mV0.a(8));
                }
                return C0589Fq2.a;
            case 1:
                String str2 = (String) obj;
                Boolean bool = (Boolean) obj2;
                C2723a32 c2723a322 = this.P;
                c2723a322.getClass();
                String lowerCase = str2.toLowerCase(Locale.ROOT);
                ConcurrentHashMap concurrentHashMap = c2723a322.p;
                ConcurrentHashMap.KeySetView keySetView = c2723a322.q;
                if (bool == null) {
                    concurrentHashMap.remove(lowerCase);
                    keySetView.add(lowerCase);
                } else {
                    concurrentHashMap.put(lowerCase, bool);
                    keySetView.remove(lowerCase);
                }
                c2723a322.G();
                if (TX2.b(bool, Boolean.TRUE) && (e = c2723a322.b.e(str2)) != null) {
                    KX2.d(c2723a322.d, null, 0, new C22(c2723a322, e, null), 3);
                }
                return C0589Fq2.a;
            default:
                String str3 = (String) obj;
                C2723a32 c2723a323 = this.P;
                c2723a323.getClass();
                String lowerCase2 = str3.toLowerCase(Locale.ROOT);
                c2723a323.p.put(lowerCase2, Boolean.TRUE);
                c2723a323.q.remove(lowerCase2);
                c2723a323.r.put(lowerCase2, Long.valueOf(SystemClock.elapsedRealtime()));
                c2723a323.k(str3, (Map) obj2);
                return C0589Fq2.a;
        }
    }
}
