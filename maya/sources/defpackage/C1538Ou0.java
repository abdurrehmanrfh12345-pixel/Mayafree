package defpackage;

import android.content.Context;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: Ou0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1538Ou0 {
    public static final C1538Ou0 a = new Object();
    public static final AS b = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.b));
    public static final AtomicBoolean c = new AtomicBoolean(false);
    public static final C4625he1 d = SN2.a();
    public static final long[] e = {30000, 90000};

    public static final Object a(Context context, String str, long j, String str2, C6216o02 c6216o02, String str3, boolean z, CS cs) {
        C1538Ou0 c1538Ou0 = a;
        C5744m71 c5744m71 = C2586Yw0.a;
        AbstractC7098rX2 g = C2586Yw0.g(str);
        if (g instanceof C3784eI1) {
            return c1538Ou0.c(context, ((C3784eI1) g).a, c6216o02, str, j, str2, str3, z, cs);
        }
        if (g.equals(C4035fI1.a)) {
            return C8438wu0.a;
        }
        boolean z2 = g instanceof C4286gI1;
        C0291Cu0 c0291Cu0 = C0291Cu0.a;
        if (z2) {
            if (TX2.b(((C4286gI1) g).a, "no_lease")) {
                return C8688xu0.a;
            }
        } else if (!(g instanceof C4788iI1)) {
            if (g instanceof C4537hI1) {
                return C9188zu0.a;
            }
            throw new RuntimeException();
        }
        return c0291Cu0;
    }

    public static final C6216o02 b(C2262Vt0 c2262Vt0) {
        String str = c2262Vt0.d;
        int i = c2262Vt0.e;
        int i2 = c2262Vt0.f;
        C6216o02 c6216o02 = new C6216o02(i, i2, "custom", str);
        if (i <= 0 || i2 <= 0) {
            return null;
        }
        return c6216o02;
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00f0, code lost:
    
        if (r12 == null) goto L56;
     */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ec A[Catch: all -> 0x00a9, TRY_ENTER, TryCatch #0 {all -> 0x00a9, blocks: (B:11:0x0089, B:14:0x0091, B:16:0x0097, B:18:0x009f, B:20:0x00a5, B:21:0x00ac, B:22:0x00b2, B:24:0x00b8, B:28:0x00c9, B:30:0x00cd, B:33:0x00d5, B:43:0x00de, B:45:0x00e2, B:49:0x00ec, B:52:0x0105, B:57:0x011a, B:59:0x0137, B:60:0x013a, B:62:0x00f4, B:65:0x00fb), top: B:10:0x0089 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00f4 A[Catch: all -> 0x00a9, TryCatch #0 {all -> 0x00a9, blocks: (B:11:0x0089, B:14:0x0091, B:16:0x0097, B:18:0x009f, B:20:0x00a5, B:21:0x00ac, B:22:0x00b2, B:24:0x00b8, B:28:0x00c9, B:30:0x00cd, B:33:0x00d5, B:43:0x00de, B:45:0x00e2, B:49:0x00ec, B:52:0x0105, B:57:0x011a, B:59:0x0137, B:60:0x013a, B:62:0x00f4, B:65:0x00fb), top: B:10:0x0089 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Context context, byte[] bArr, C6216o02 c6216o02, String str, long j, String str2, String str3, boolean z, CS cs) {
        C1434Nu0 c1434Nu0;
        int i;
        Context context2;
        C6216o02 c6216o022;
        String str4;
        String str5;
        String str6;
        C4625he1 c4625he1;
        boolean z2;
        byte[] bArr2;
        long j2;
        byte[] bArr3;
        Object obj;
        Object obj2;
        try {
            if (cs instanceof C1434Nu0) {
                c1434Nu0 = (C1434Nu0) cs;
                int i2 = c1434Nu0.b0;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    c1434Nu0.b0 = i2 - Integer.MIN_VALUE;
                    Object obj3 = c1434Nu0.Z;
                    EnumC7579tT enumC7579tT = EnumC7579tT.N;
                    i = c1434Nu0.b0;
                    if (i != 0) {
                        LX2.c(obj3);
                        context2 = context;
                        c1434Nu0.Q = context2;
                        c1434Nu0.R = bArr;
                        c6216o022 = c6216o02;
                        c1434Nu0.S = c6216o022;
                        str4 = str;
                        c1434Nu0.T = str4;
                        str5 = str2;
                        c1434Nu0.U = str5;
                        str6 = str3;
                        c1434Nu0.V = str6;
                        c4625he1 = d;
                        c1434Nu0.W = c4625he1;
                        c1434Nu0.X = j;
                        z2 = z;
                        c1434Nu0.Y = z2;
                        c1434Nu0.b0 = 1;
                        if (c4625he1.d(c1434Nu0, null) == enumC7579tT) {
                            return enumC7579tT;
                        }
                        bArr2 = bArr;
                        j2 = j;
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        boolean z3 = c1434Nu0.Y;
                        j2 = c1434Nu0.X;
                        C4625he1 c4625he12 = c1434Nu0.W;
                        String str7 = c1434Nu0.V;
                        str5 = c1434Nu0.U;
                        String str8 = c1434Nu0.T;
                        C6216o02 c6216o023 = c1434Nu0.S;
                        bArr2 = c1434Nu0.R;
                        Context context3 = c1434Nu0.Q;
                        LX2.c(obj3);
                        context2 = context3;
                        z2 = z3;
                        c4625he1 = c4625he12;
                        c6216o022 = c6216o023;
                        str6 = str7;
                        str4 = str8;
                    }
                    C2933au0 i3 = AbstractC3184bu0.i(context2);
                    String str9 = "";
                    if (z2 && str4.length() > 0 && i3.c.contains(str4)) {
                        if (str6.length() > 0) {
                            AbstractC3184bu0.b(context2, str6);
                        }
                        Iterator it = i3.a.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                obj2 = null;
                                break;
                            }
                            obj2 = it.next();
                            if (TX2.b(((C2678Zt0) obj2).j, str4)) {
                                break;
                            }
                        }
                        C2678Zt0 c2678Zt0 = (C2678Zt0) obj2;
                        String str10 = c2678Zt0 != null ? c2678Zt0.b : null;
                        if (str10 != null) {
                            str9 = str10;
                        }
                        obj = new C8188vu0(str9);
                    } else {
                        if (c6216o022 != null || c6216o022.c <= 0 || c6216o022.d <= 0) {
                            c6216o022 = null;
                        }
                        Object obj4 = C8938yu0.a;
                        if (c6216o022 == null) {
                            bArr3 = RU2.d(bArr2, c6216o022);
                        } else {
                            C1727Qp1 a2 = RU2.a(bArr2);
                            if (a2 == null) {
                                obj = obj4;
                            } else {
                                bArr3 = (byte[]) a2.N;
                                c6216o022 = (C6216o02) a2.O;
                                String str11 = c6216o022.b;
                                int i4 = c6216o022.c;
                                int i5 = c6216o022.d;
                                if (!DI1.c.e(str6)) {
                                    str6 = null;
                                }
                                if (str6 == null) {
                                    str6 = "";
                                }
                                String W = UG.W(context2, str5, bArr3, new C2158Ut0(str5, str11, i4, i5, "relay", str4, str6, j2));
                                if (W == null) {
                                    obj = C0083Au0.a;
                                } else {
                                    obj4 = new C0187Bu0(W);
                                    obj = obj4;
                                }
                            }
                        }
                    }
                    return obj;
                }
            }
            C2933au0 i32 = AbstractC3184bu0.i(context2);
            String str92 = "";
            if (z2) {
            }
            if (c6216o022 != null) {
            }
            c6216o022 = null;
            Object obj42 = C8938yu0.a;
            if (c6216o022 == null) {
            }
            return obj;
        } finally {
            c4625he1.f(null);
        }
        c1434Nu0 = new C1434Nu0(this, cs);
        Object obj32 = c1434Nu0.Z;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c1434Nu0.b0;
        if (i != 0) {
        }
    }
}
