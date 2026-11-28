package defpackage;

import java.util.HashSet;
import java.util.Set;

/* renamed from: Dm, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0362Dm {
    public static final C0362Dm a = new Object();
    public static final HashSet b = new HashSet();
    public static final M92 c;
    public static final M92 d;

    /* JADX WARN: Type inference failed for: r0v0, types: [Dm, java.lang.Object] */
    static {
        M92 b2 = AbstractC8066vP2.b(M30.N);
        c = b2;
        d = b2;
    }

    public static void a(String str) {
        HashSet hashSet = b;
        synchronized (hashSet) {
            if (hashSet.remove(str)) {
                M92 m92 = c;
                Set t0 = SK.t0(hashSet);
                m92.getClass();
                m92.j(null, t0);
            }
        }
    }

    public static boolean b(String str) {
        boolean z;
        HashSet hashSet = b;
        synchronized (hashSet) {
            if (hashSet.add(str)) {
                M92 m92 = c;
                Set t0 = SK.t0(hashSet);
                m92.getClass();
                m92.j(null, t0);
                z = true;
            } else {
                z = false;
            }
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, C8229w4 c8229w4, CS cs) {
        C0050Am c0050Am;
        int i;
        C0362Dm c0362Dm;
        if (cs instanceof C0050Am) {
            c0050Am = (C0050Am) cs;
            int i2 = c0050Am.U;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c0050Am.U = i2 - Integer.MIN_VALUE;
                Object obj = c0050Am.S;
                Object obj2 = EnumC7579tT.N;
                i = c0050Am.U;
                if (i != 0) {
                    LX2.c(obj);
                    if (!b(str)) {
                        return null;
                    }
                    try {
                        c0050Am.Q = this;
                        c0050Am.R = str;
                        c0050Am.U = 1;
                        obj = c8229w4.l(c0050Am);
                        if (obj == obj2) {
                            return obj2;
                        }
                        c0362Dm = this;
                    } catch (Throwable th) {
                        th = th;
                        c0362Dm = this;
                        c0362Dm.getClass();
                        a(str);
                        throw th;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = c0050Am.R;
                    c0362Dm = c0050Am.Q;
                    try {
                        LX2.c(obj);
                    } catch (Throwable th2) {
                        th = th2;
                        c0362Dm.getClass();
                        a(str);
                        throw th;
                    }
                }
                c0362Dm.getClass();
                a(str);
                return obj;
            }
        }
        c0050Am = new C0050Am(this, cs);
        Object obj3 = c0050Am.S;
        Object obj22 = EnumC7579tT.N;
        i = c0050Am.U;
        if (i != 0) {
        }
        c0362Dm.getClass();
        a(str);
        return obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /* JADX WARN: Type inference failed for: r8v0, types: [Z6] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(String str, Z6 z6, CS cs) {
        C0154Bm c0154Bm;
        EnumC7579tT enumC7579tT;
        int i;
        InterfaceC0543Ff0 interfaceC0543Ff0;
        C0362Dm c0362Dm;
        C0258Cm c0258Cm;
        try {
            if (cs instanceof C0154Bm) {
                c0154Bm = (C0154Bm) cs;
                int i2 = c0154Bm.V;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    c0154Bm.V = i2 - Integer.MIN_VALUE;
                    Object obj = c0154Bm.T;
                    enumC7579tT = EnumC7579tT.N;
                    i = c0154Bm.V;
                    if (i != 0) {
                        LX2.c(obj);
                        interfaceC0543Ff0 = z6;
                        c0362Dm = this;
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            str = c0154Bm.R;
                            C0362Dm c0362Dm2 = c0154Bm.Q;
                            LX2.c(obj);
                            z6 = c0362Dm2;
                            return obj;
                        }
                        InterfaceC0543Ff0 interfaceC0543Ff02 = c0154Bm.S;
                        String str2 = c0154Bm.R;
                        C0362Dm c0362Dm3 = c0154Bm.Q;
                        LX2.c(obj);
                        interfaceC0543Ff0 = interfaceC0543Ff02;
                        str = str2;
                        c0362Dm = c0362Dm3;
                    }
                    do {
                        c0362Dm.getClass();
                        if (!b(str)) {
                            c0154Bm.Q = c0362Dm;
                            c0154Bm.R = str;
                            c0154Bm.S = null;
                            c0154Bm.V = 2;
                            obj = interfaceC0543Ff0.l(c0154Bm);
                            z6 = c0362Dm;
                            if (obj == enumC7579tT) {
                                return enumC7579tT;
                            }
                            return obj;
                        }
                        c0258Cm = new C0258Cm(str, null);
                        c0154Bm.Q = c0362Dm;
                        c0154Bm.R = str;
                        c0154Bm.S = interfaceC0543Ff0;
                        c0154Bm.V = 1;
                    } while (AbstractC7070rQ2.j(d, c0258Cm, c0154Bm) != enumC7579tT);
                    return enumC7579tT;
                }
            }
            if (i != 0) {
            }
            do {
                c0362Dm.getClass();
                if (!b(str)) {
                }
            } while (AbstractC7070rQ2.j(d, c0258Cm, c0154Bm) != enumC7579tT);
            return enumC7579tT;
        } finally {
            z6.getClass();
            a(str);
        }
        c0154Bm = new C0154Bm(this, cs);
        Object obj2 = c0154Bm.T;
        enumC7579tT = EnumC7579tT.N;
        i = c0154Bm.V;
    }
}
