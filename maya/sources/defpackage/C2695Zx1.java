package defpackage;

import android.app.NotificationManager;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: Zx1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2695Zx1 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public int R;
    public final /* synthetic */ Long S;
    public final /* synthetic */ C0204By1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2695Zx1(Long l, C0204By1 c0204By1, CS cs) {
        super(2, cs);
        this.S = l;
        this.T = c0204By1;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C2695Zx1) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C2695Zx1(this.S, this.T, cs);
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        String str;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.R;
        if (i == 0) {
            LX2.c(obj);
            long longValue = this.S.longValue() + 50;
            this.R = 1;
            if (AbstractC4040fJ2.d(longValue, this) == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            LX2.c(obj);
        }
        C0204By1 c0204By1 = this.T;
        C6502p91 c6502p91 = c0204By1.y;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        c6502p91.getClass();
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = c6502p91.a;
        for (Map.Entry entry : SK.q0(linkedHashMap.entrySet())) {
            String str2 = (String) entry.getKey();
            C0623Fz0 c0623Fz0 = (C0623Fz0) entry.getValue();
            boolean z = c0623Fz0.f.O;
            long j = c0623Fz0.i;
            if (!z) {
                if (c0623Fz0.c) {
                    j += 5000;
                }
                if (elapsedRealtime >= j) {
                    C0623Fz0 a = C0623Fz0.a(c0623Fz0, null, null, false, null, null, EnumC0831Hz0.V, null, 0L, 0L, null, 991);
                    linkedHashMap.put(str2, a);
                    arrayList.add(a);
                }
            } else if (elapsedRealtime - j > 600000) {
                linkedHashMap.remove(str2);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C0623Fz0 c0623Fz02 = (C0623Fz0) it.next();
            if (!c0623Fz02.c && (str = c0623Fz02.b) != null) {
                try {
                    Object systemService = c0204By1.a.getSystemService("notification");
                    NotificationManager notificationManager = systemService instanceof NotificationManager ? (NotificationManager) systemService : null;
                    if (notificationManager != null) {
                        notificationManager.cancel((str.hashCode() & 1048575) + 61100000);
                    }
                } catch (Throwable unused) {
                }
            }
        }
        c0204By1.C();
        return C0589Fq2.a;
    }
}
