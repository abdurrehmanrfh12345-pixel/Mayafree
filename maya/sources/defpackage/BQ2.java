package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class BQ2 {
    /* JADX WARN: Removed duplicated region for block: B:24:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C1827Ro1 d(String str, ArrayList arrayList) {
        Object next;
        boolean z;
        String str2;
        M80 m80;
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                A70 a70 = ((C70) next).a;
                float f = a70.d * a70.e;
                do {
                    Object next2 = it.next();
                    A70 a702 = ((C70) next2).a;
                    float f2 = a702.d * a702.e;
                    if (Float.compare(f, f2) < 0) {
                        next = next2;
                        f = f2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        C70 c70 = (C70) next;
        if (c70 == null) {
            return new C1827Ro1(0, null, false, 0.0f, "");
        }
        M80 m802 = M80.N;
        O80 o80 = c70.b;
        if (str != null) {
            N80 n80 = o80.b;
            if (TX2.b(n80 != null ? n80.a : null, str) && ((m80 = o80.a) == m802 || m80 == M80.O)) {
                z = true;
                boolean z2 = z;
                if (o80.a == m802) {
                    N80 n802 = o80.b;
                    String str3 = n802 != null ? n802.b : null;
                    if (str3 != null) {
                        str2 = str3;
                        int size = arrayList.size();
                        int i = J70.j;
                        return new C1827Ro1(size, o80.a, z2, AbstractC8816yP2.b(c70.a).a, str2);
                    }
                }
                str2 = "";
                int size2 = arrayList.size();
                int i2 = J70.j;
                return new C1827Ro1(size2, o80.a, z2, AbstractC8816yP2.b(c70.a).a, str2);
            }
        }
        z = false;
        boolean z22 = z;
        if (o80.a == m802) {
        }
        str2 = "";
        int size22 = arrayList.size();
        int i22 = J70.j;
        return new C1827Ro1(size22, o80.a, z22, AbstractC8816yP2.b(c70.a).a, str2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:106:0x0075, code lost:
    
        continue;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final EnumC1778Rc0 e(InterfaceC9116zc0 interfaceC9116zc0) {
        EnumC1778Rc0 R0;
        AbstractC0112Bb1 abstractC0112Bb1 = (AbstractC0112Bb1) interfaceC9116zc0;
        AbstractC0112Bb1 abstractC0112Bb12 = abstractC0112Bb1.N;
        C2199Vd1 c2199Vd1 = null;
        while (true) {
            int i = 0;
            if (abstractC0112Bb12 == null) {
                AbstractC0112Bb1 abstractC0112Bb13 = abstractC0112Bb1.N;
                if (!abstractC0112Bb13.Z) {
                    throw new IllegalStateException("visitChildren called on an unattached node".toString());
                }
                C2199Vd1 c2199Vd12 = new C2199Vd1(new AbstractC0112Bb1[16]);
                AbstractC0112Bb1 abstractC0112Bb14 = abstractC0112Bb13.S;
                if (abstractC0112Bb14 == null) {
                    AbstractC4793iJ2.a(c2199Vd12, abstractC0112Bb13);
                } else {
                    c2199Vd12.c(abstractC0112Bb14);
                }
                while (c2199Vd12.m()) {
                    AbstractC0112Bb1 abstractC0112Bb15 = (AbstractC0112Bb1) c2199Vd12.o(c2199Vd12.P - 1);
                    if ((abstractC0112Bb15.Q & 1024) == 0) {
                        AbstractC4793iJ2.a(c2199Vd12, abstractC0112Bb15);
                    } else {
                        while (true) {
                            if (abstractC0112Bb15 == null) {
                                break;
                            }
                            if ((abstractC0112Bb15.P & 1024) != 0) {
                                C2199Vd1 c2199Vd13 = null;
                                while (abstractC0112Bb15 != null) {
                                    if (abstractC0112Bb15 instanceof C1882Sc0) {
                                        EnumC1778Rc0 R02 = ((C1882Sc0) abstractC0112Bb15).R0();
                                        int ordinal = R02.ordinal();
                                        if (ordinal == 0 || ordinal == 1 || ordinal == 2) {
                                            return R02;
                                        }
                                    } else if ((abstractC0112Bb15.P & 1024) != 0 && (abstractC0112Bb15 instanceof AbstractC9091zW)) {
                                        int i2 = 0;
                                        for (AbstractC0112Bb1 abstractC0112Bb16 = ((AbstractC9091zW) abstractC0112Bb15).b0; abstractC0112Bb16 != null; abstractC0112Bb16 = abstractC0112Bb16.S) {
                                            if ((abstractC0112Bb16.P & 1024) != 0) {
                                                i2++;
                                                if (i2 == 1) {
                                                    abstractC0112Bb15 = abstractC0112Bb16;
                                                } else {
                                                    if (c2199Vd13 == null) {
                                                        c2199Vd13 = new C2199Vd1(new AbstractC0112Bb1[16]);
                                                    }
                                                    if (abstractC0112Bb15 != null) {
                                                        c2199Vd13.c(abstractC0112Bb15);
                                                        abstractC0112Bb15 = null;
                                                    }
                                                    c2199Vd13.c(abstractC0112Bb16);
                                                }
                                            }
                                        }
                                        if (i2 == 1) {
                                        }
                                    }
                                    abstractC0112Bb15 = AbstractC4793iJ2.b(c2199Vd13);
                                }
                            } else {
                                abstractC0112Bb15 = abstractC0112Bb15.S;
                            }
                        }
                    }
                }
                return EnumC1778Rc0.P;
            }
            if (abstractC0112Bb12 instanceof C1882Sc0) {
                R0 = ((C1882Sc0) abstractC0112Bb12).R0();
                int ordinal2 = R0.ordinal();
                if (ordinal2 == 0 || ordinal2 == 1 || ordinal2 == 2) {
                    break;
                }
            } else if ((abstractC0112Bb12.P & 1024) != 0 && (abstractC0112Bb12 instanceof AbstractC9091zW)) {
                for (AbstractC0112Bb1 abstractC0112Bb17 = ((AbstractC9091zW) abstractC0112Bb12).b0; abstractC0112Bb17 != null; abstractC0112Bb17 = abstractC0112Bb17.S) {
                    if ((abstractC0112Bb17.P & 1024) != 0) {
                        i++;
                        if (i == 1) {
                            abstractC0112Bb12 = abstractC0112Bb17;
                        } else {
                            if (c2199Vd1 == null) {
                                c2199Vd1 = new C2199Vd1(new AbstractC0112Bb1[16]);
                            }
                            if (abstractC0112Bb12 != null) {
                                c2199Vd1.c(abstractC0112Bb12);
                                abstractC0112Bb12 = null;
                            }
                            c2199Vd1.c(abstractC0112Bb17);
                        }
                    }
                }
                if (i == 1) {
                }
            }
            abstractC0112Bb12 = AbstractC4793iJ2.b(c2199Vd1);
        }
        return R0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11, types: [Bb1] */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [Bb1] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [Vd1] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [Vd1] */
    public static final void h(C1882Sc0 c1882Sc0) {
        XO xo;
        AbstractC0112Bb1 abstractC0112Bb1 = c1882Sc0.N;
        if (!abstractC0112Bb1.Z) {
            throw new IllegalStateException("visitAncestors called on an unattached node".toString());
        }
        UD0 g = AbstractC4793iJ2.g(c1882Sc0);
        AbstractC0112Bb1 abstractC0112Bb12 = abstractC0112Bb1;
        while (g != null) {
            if ((((AbstractC0112Bb1) g.j0.f).Q & 5120) != 0) {
                while (abstractC0112Bb12 != null) {
                    int i = abstractC0112Bb12.P;
                    if ((i & 5120) != 0) {
                        if (abstractC0112Bb12 != abstractC0112Bb1 && (i & 1024) != 0) {
                            return;
                        }
                        if ((i & 4096) != 0) {
                            AbstractC9091zW abstractC9091zW = abstractC0112Bb12;
                            ?? r4 = 0;
                            while (abstractC9091zW != 0) {
                                if (abstractC9091zW instanceof InterfaceC9116zc0) {
                                    InterfaceC9116zc0 interfaceC9116zc0 = (InterfaceC9116zc0) abstractC9091zW;
                                    interfaceC9116zc0.X(e(interfaceC9116zc0));
                                } else if ((abstractC9091zW.P & 4096) != 0 && (abstractC9091zW instanceof AbstractC9091zW)) {
                                    AbstractC0112Bb1 abstractC0112Bb13 = abstractC9091zW.b0;
                                    int i2 = 0;
                                    abstractC9091zW = abstractC9091zW;
                                    r4 = r4;
                                    while (abstractC0112Bb13 != null) {
                                        if ((abstractC0112Bb13.P & 4096) != 0) {
                                            i2++;
                                            r4 = r4;
                                            if (i2 == 1) {
                                                abstractC9091zW = abstractC0112Bb13;
                                            } else {
                                                if (r4 == 0) {
                                                    r4 = new C2199Vd1(new AbstractC0112Bb1[16]);
                                                }
                                                if (abstractC9091zW != 0) {
                                                    r4.c(abstractC9091zW);
                                                    abstractC9091zW = 0;
                                                }
                                                r4.c(abstractC0112Bb13);
                                            }
                                        }
                                        abstractC0112Bb13 = abstractC0112Bb13.S;
                                        abstractC9091zW = abstractC9091zW;
                                        r4 = r4;
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                abstractC9091zW = AbstractC4793iJ2.b(r4);
                            }
                        }
                    }
                    abstractC0112Bb12 = abstractC0112Bb12.R;
                }
            }
            g = g.s();
            abstractC0112Bb12 = (g == null || (xo = g.j0) == null) ? null : (C8630xf2) xo.e;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0044, code lost:
    
        if (r4.equals("bad_json") == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:?, code lost:
    
        return new defpackage.C1548Ow2(60000, 5, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004e, code lost:
    
        if (r4.equals("plan_none") == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:?, code lost:
    
        return new defpackage.C1548Ow2(600000, 1, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006c, code lost:
    
        if (r4.equals("ultra_off") == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0076, code lost:
    
        if (r4.equals("budget_weekly") == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:?, code lost:
    
        return new defpackage.C1548Ow2(3600000, 2, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x007f, code lost:
    
        if (r4.equals("bad_request") == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0088, code lost:
    
        if (r4.equals("body_too_large") == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0098, code lost:
    
        if (r4.equals("plan_expired") == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00ab, code lost:
    
        if (r4.equals("budget_daily") == false) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00c3, code lost:
    
        if (r4.equals("ultra_daily_chars") == false) goto L56;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:14:0x0039. Please report as an issue. */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C1548Ow2 i(String str, int i, boolean z) {
        Object rk1;
        try {
            rk1 = new JSONObject(str).optString("error");
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = "";
        }
        String str2 = (String) rk1;
        if (!z) {
            return new C1548Ow2(30000L, 7, AbstractC5894mj.i("HTTP ", i, " not from the relay"));
        }
        if (str2 != null) {
            switch (str2.hashCode()) {
                case -1833290204:
                    break;
                case -1565771506:
                    if (str2.equals("ultra_upstream")) {
                        return new C1548Ow2(60000L, 6, str2);
                    }
                    break;
                case -1363892065:
                    break;
                case -1309302769:
                    break;
                case -1138122189:
                    break;
                case 1207582805:
                    break;
                case 1216546491:
                    break;
                case 1453637212:
                    break;
                case 2102006095:
                    if (str2.equals("plan_busy")) {
                        return new C1548Ow2(5000L, 3, str2);
                    }
                    break;
                case 2102357646:
                    break;
                case 2139153634:
                    break;
            }
        }
        if (str2.length() == 0) {
            str2 = AbstractC4244g8.j("HTTP ", i);
        }
        return new C1548Ow2(60000L, 6, AbstractC1564Pa2.p0(40, str2));
    }

    public abstract boolean a(AbstractC7712u0 abstractC7712u0, C6713q0 c6713q0, C6713q0 c6713q02);

    public abstract boolean b(AbstractC7712u0 abstractC7712u0, Object obj, Object obj2);

    public abstract boolean c(AbstractC7712u0 abstractC7712u0, C7462t0 c7462t0, C7462t0 c7462t02);

    public abstract void f(C7462t0 c7462t0, C7462t0 c7462t02);

    public abstract void g(C7462t0 c7462t0, Thread thread);
}
