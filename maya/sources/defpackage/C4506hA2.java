package defpackage;

import android.content.Context;
import java.io.File;
import java.util.Iterator;

/* renamed from: hA2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4506hA2 {
    public final Context a;
    public final InterfaceC7329sT b;
    public final InterfaceC1063Kf0 c;
    public final C5006jA2 d;
    public InterfaceC1974Sz0 e;
    public volatile String f;

    public C4506hA2(Context context, InterfaceC7329sT interfaceC7329sT, C3362cc0 c3362cc0) {
        this.a = context;
        this.b = interfaceC7329sT;
        this.c = c3362cc0;
        C3180bt0 c3180bt0 = C5006jA2.g;
        C5006jA2 c5006jA2 = C5006jA2.h;
        if (c5006jA2 == null) {
            synchronized (c3180bt0) {
                c5006jA2 = C5006jA2.h;
                if (c5006jA2 == null) {
                    c5006jA2 = new C5006jA2(new File(context.getApplicationContext().getFilesDir(), "watches.json"));
                    C5006jA2.h = c5006jA2;
                }
            }
        }
        this.d = c5006jA2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:1|(2:3|(9:5|6|7|(1:(1:10)(2:19|20))(5:21|48|35|36|(2:38|39))|11|12|(1:14)|15|16))|53|6|7|(0)(0)|11|12|(0)|15|16) */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0030, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00d1, code lost:
    
        r0 = new defpackage.RK1(r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(C4506hA2 c4506hA2, C2392Wz2 c2392Wz2, String str, CS cs) {
        C3002bA2 c3002bA2;
        int i;
        Throwable a;
        C3002bA2 c3002bA22;
        c4506hA2.getClass();
        if (cs instanceof C3002bA2) {
            c3002bA2 = (C3002bA2) cs;
            int i2 = c3002bA2.S;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c3002bA2.S = i2 - Integer.MIN_VALUE;
                Object obj = c3002bA2.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c3002bA2.S;
                if (i != 0) {
                    LX2.c(obj);
                    C5006jA2 c5006jA2 = c4506hA2.d;
                    long j = c2392Wz2.a;
                    long currentTimeMillis = System.currentTimeMillis();
                    synchronized (c5006jA2.b) {
                        c5006jA2.b();
                        Iterator it = c5006jA2.c.iterator();
                        int i3 = 0;
                        while (true) {
                            if (!it.hasNext()) {
                                c3002bA22 = c3002bA2;
                                i3 = -1;
                                break;
                            }
                            c3002bA22 = c3002bA2;
                            if (((C2392Wz2) it.next()).a == j) {
                                break;
                            }
                            i3++;
                            c3002bA2 = c3002bA22;
                        }
                        int i4 = i3;
                        if (i4 >= 0) {
                            C2392Wz2 c2392Wz22 = (C2392Wz2) c5006jA2.c.get(i4);
                            if (c2392Wz22.i) {
                                c5006jA2.c.remove(i4);
                            } else {
                                c5006jA2.c.set(i4, C2392Wz2.a(c2392Wz22, 0L, currentTimeMillis, 511));
                            }
                            c5006jA2.c();
                        }
                    }
                    File file = W5.a;
                    W5.c("WATCH fired id=" + c2392Wz2.a + " kind=" + c2392Wz2.b.N);
                    InterfaceC1063Kf0 interfaceC1063Kf0 = c4506hA2.c;
                    C3002bA2 c3002bA23 = c3002bA22;
                    c3002bA23.S = 1;
                    if (interfaceC1063Kf0.i(c2392Wz2, str, c3002bA23) == enumC7579tT) {
                        return enumC7579tT;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                Object rk1 = C0589Fq2.a;
                a = SK1.a(rk1);
                if (a != null) {
                    File file2 = W5.a;
                    W5.c("WATCH announce failed: ".concat(a.getClass().getSimpleName()));
                }
                return C0589Fq2.a;
            }
        }
        c3002bA2 = new C3002bA2(c4506hA2, cs);
        Object obj2 = c3002bA2.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c3002bA2.S;
        if (i != 0) {
        }
        Object rk12 = C0589Fq2.a;
        a = SK1.a(rk12);
        if (a != null) {
        }
        return C0589Fq2.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(EnumC2288Vz2 enumC2288Vz2, String str, String str2, String str3, String str4, boolean z, long j, CS cs) {
        C2496Xz2 c2496Xz2;
        int i;
        C4506hA2 c4506hA2;
        if (cs instanceof C2496Xz2) {
            c2496Xz2 = (C2496Xz2) cs;
            int i2 = c2496Xz2.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c2496Xz2.T = i2 - Integer.MIN_VALUE;
                C2496Xz2 c2496Xz22 = c2496Xz2;
                Object obj = c2496Xz22.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c2496Xz22.T;
                if (i != 0) {
                    LX2.c(obj);
                    LV lv = AbstractC7349sY.b;
                    C2600Yz2 c2600Yz2 = new C2600Yz2(this, enumC2288Vz2, str, str2, str3, str4, z, j, null);
                    c2496Xz22.Q = this;
                    c2496Xz22.T = 1;
                    obj = KX2.h(lv, c2600Yz2, c2496Xz22);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c4506hA2 = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c4506hA2 = c2496Xz22.Q;
                    LX2.c(obj);
                }
                C2392Wz2 c2392Wz2 = (C2392Wz2) obj;
                File file = W5.a;
                StringBuilder m = AbstractC8195vw.m("WATCH added id=", c2392Wz2.a, " kind=", c2392Wz2.b.N);
                m.append(" once=");
                m.append(c2392Wz2.i);
                W5.c(m.toString());
                c4506hA2.d();
                return obj;
            }
        }
        c2496Xz2 = new C2496Xz2(this, cs);
        C2496Xz2 c2496Xz222 = c2496Xz2;
        Object obj2 = c2496Xz222.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c2496Xz222.T;
        if (i != 0) {
        }
        C2392Wz2 c2392Wz22 = (C2392Wz2) obj2;
        File file2 = W5.a;
        StringBuilder m2 = AbstractC8195vw.m("WATCH added id=", c2392Wz22.a, " kind=", c2392Wz22.b.N);
        m2.append(" once=");
        m2.append(c2392Wz22.i);
        W5.c(m2.toString());
        c4506hA2.d();
        return obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, CS cs) {
        C2704Zz2 c2704Zz2;
        int i;
        C4506hA2 c4506hA2;
        if (cs instanceof C2704Zz2) {
            c2704Zz2 = (C2704Zz2) cs;
            int i2 = c2704Zz2.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c2704Zz2.T = i2 - Integer.MIN_VALUE;
                Object obj = c2704Zz2.R;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i = c2704Zz2.T;
                if (i != 0) {
                    LX2.c(obj);
                    LV lv = AbstractC7349sY.b;
                    C2751aA2 c2751aA2 = new C2751aA2(str, this, null);
                    c2704Zz2.Q = this;
                    c2704Zz2.T = 1;
                    obj = KX2.h(lv, c2751aA2, c2704Zz2);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    c4506hA2 = this;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c4506hA2 = c2704Zz2.Q;
                    LX2.c(obj);
                }
                ((Number) obj).intValue();
                c4506hA2.d();
                return obj;
            }
        }
        c2704Zz2 = new C2704Zz2(this, cs);
        Object obj2 = c2704Zz2.R;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c2704Zz2.T;
        if (i != 0) {
        }
        ((Number) obj2).intValue();
        c4506hA2.d();
        return obj2;
    }

    public final void d() {
        KX2.d(this.b, AbstractC7349sY.b, 0, new C4004fA2(this, null), 2);
    }
}
