package defpackage;

import android.app.NotificationManager;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* renamed from: px1, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C6702px1 extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ C0204By1 P;
    public final /* synthetic */ String Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C6702px1(C0204By1 c0204By1, String str, int i) {
        super(0);
        this.O = i;
        this.P = c0204By1;
        this.Q = str;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        NotificationManager notificationManager;
        String str = this.Q;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        C0204By1 c0204By1 = this.P;
        switch (this.O) {
            case 0:
                C0308Cy1 c0308Cy1 = (C0308Cy1) c0204By1.d.getValue();
                if (!c0308Cy1.d(str)) {
                    List<C5879mf0> list = c0308Cy1.c;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        for (C5879mf0 c5879mf0 : list) {
                            if (!TX2.b(c5879mf0.a, str) || !c5879mf0.c) {
                            }
                        }
                    }
                    c0308Cy1 = C0308Cy1.a(c0308Cy1, null, null, SK.e0(new C5879mf0(str, "", true), list), null, null, 27);
                }
                c0204By1.M(c0308Cy1, false);
                return c0589Fq2;
            case 1:
                C0308Cy1 c0308Cy12 = (C0308Cy1) c0204By1.d.getValue();
                ArrayList arrayList = new ArrayList();
                for (Object obj : c0308Cy12.c) {
                    C5879mf0 c5879mf02 = (C5879mf0) obj;
                    if (!TX2.b(c5879mf02.a, str) || c5879mf02.c) {
                        arrayList.add(obj);
                    }
                }
                c0204By1.M(C0308Cy1.a(c0308Cy12, null, null, arrayList, null, null, 27), false);
                try {
                    Object systemService = c0204By1.a.getSystemService("notification");
                    notificationManager = systemService instanceof NotificationManager ? (NotificationManager) systemService : null;
                    if (notificationManager != null) {
                        notificationManager.cancel((1048575 & str.hashCode()) + 61200000);
                    }
                } catch (Throwable unused) {
                }
                return c0589Fq2;
            case 2:
                C6502p91 c6502p91 = c0204By1.y;
                C0779Hm0 c0779Hm0 = EnumC0831Hz0.P;
                c6502p91.e(this.Q, SystemClock.elapsedRealtime(), "expired", null);
                try {
                    Object systemService2 = c0204By1.a.getSystemService("notification");
                    notificationManager = systemService2 instanceof NotificationManager ? (NotificationManager) systemService2 : null;
                    if (notificationManager != null) {
                        notificationManager.cancel((1048575 & str.hashCode()) + 61100000);
                    }
                } catch (Throwable unused2) {
                }
                c0204By1.C();
                return c0589Fq2;
            case 3:
                c0204By1.V.add(str);
                return c0589Fq2;
            case 4:
                C6502p91 c6502p912 = c0204By1.y;
                c6502p912.getClass();
                C0779Hm0 c0779Hm02 = EnumC0831Hz0.P;
                c6502p912.e(this.Q, 0L, "cancelled", null);
                c0204By1.C();
                return c0589Fq2;
            case 5:
                C3299cM1 c3299cM1 = (C3299cM1) c0204By1.h.getValue();
                if (c3299cM1 != null) {
                    C3299cM1 c3299cM12 = TX2.b(c3299cM1.a, str) ? c3299cM1 : null;
                    if (c3299cM12 != null) {
                        if (!c3299cM12.k) {
                            c3299cM12 = C3299cM1.a(c3299cM12, null, 0, null, null, null, false, null, null, 2, null, null, null, null, 33546239);
                        }
                        M92 m92 = c0204By1.h;
                        m92.getClass();
                        m92.j(null, c3299cM12);
                    }
                }
                return c0589Fq2;
            case 6:
                C3299cM1 c3299cM13 = (C3299cM1) c0204By1.h.getValue();
                if (c3299cM13 != null && TX2.b(c3299cM13.a, str)) {
                    if (c3299cM13.h == EnumC3550dM1.S) {
                        c0204By1.h.i(null);
                        H30 h30 = H30.N;
                        M92 m922 = c0204By1.j;
                        m922.getClass();
                        m922.j(null, h30);
                    }
                }
                return c0589Fq2;
            case 7:
                C0308Cy1 c0308Cy13 = (C0308Cy1) c0204By1.d.getValue();
                C5756mA1 c5756mA1 = c0308Cy13.a;
                if (c5756mA1 != null) {
                    c0308Cy13 = C0308Cy1.a(c0308Cy13, new C5756mA1(c5756mA1.a, str), null, null, null, null, 30);
                }
                c0204By1.M(c0308Cy13, false);
                return c0589Fq2;
            case 8:
                C0308Cy1 c0308Cy14 = (C0308Cy1) c0204By1.d.getValue();
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : c0308Cy14.b) {
                    if (!TX2.b(((C4628hf0) obj2).a, str)) {
                        arrayList2.add(obj2);
                    }
                }
                c0204By1.M(C0308Cy1.a(c0308Cy14, null, arrayList2, null, null, null, 29), false);
                return c0589Fq2;
            default:
                C0308Cy1 c0308Cy15 = (C0308Cy1) c0204By1.d.getValue();
                ArrayList arrayList3 = new ArrayList();
                for (Object obj3 : c0308Cy15.d) {
                    if (!TX2.b(((C5756mA1) obj3).a, str)) {
                        arrayList3.add(obj3);
                    }
                }
                c0204By1.M(C0308Cy1.a(c0308Cy15, null, null, null, arrayList3, null, 23), false);
                return c0589Fq2;
        }
    }
}
