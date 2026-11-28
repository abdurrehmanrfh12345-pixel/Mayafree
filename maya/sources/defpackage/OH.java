package defpackage;

import android.content.Context;
import java.util.List;

/* loaded from: classes.dex */
public final class OH {
    public static volatile String e;
    public static volatile int f;
    public final Context a;
    public final C9114zb2 b;
    public final InterfaceC0959Jf0 c;
    public static final C3841eW2 d = new C3841eW2(23);
    public static final AS g = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.b));
    public static final List h = TK.m(".png", ".jpg", ".jpeg", ".webp");
    public static final List i = TK.m(".log", ".diff", ".patch", ".lock", ".sql", ".graphql", ".vue", ".svelte", ".astro", ".scss", ".sass", ".less", ".tsx", ".jsx", ".dart", ".swift");

    public OH(Context context, C9114zb2 c9114zb2, C4495h8 c4495h8) {
        this.a = context;
        this.b = c9114zb2;
        this.c = c4495h8;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:1|(2:3|(9:5|6|(1:(1:(3:10|11|12)(2:14|15))(4:16|17|18|19))(2:36|(2:38|39)(7:40|(18:44|45|46|47|48|49|50|51|52|53|54|55|56|57|58|59|60|(1:63)(1:62))(1:42)|43|33|23|24|(2:26|27)(4:28|(1:30)|11|12)))|20|21|22|23|24|(0)(0)))|79|6|(0)(0)|20|21|22|23|24|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00ac, code lost:
    
        r8 = r6;
        r20 = r9;
        r9 = r0;
        r0 = r20;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(OH oh, FI fi, String str, List list, JK jk, C6536pI c6536pI, CS cs) {
        KH kh;
        int i2;
        FI fi2;
        String str2;
        List list2;
        JK jk2;
        C6536pI c6536pI2;
        List list3;
        OH oh2;
        JK jk3;
        OH oh3;
        FI fi3;
        String str3;
        List list4;
        JK jk4;
        String c;
        OH oh4 = oh;
        oh.getClass();
        if (cs instanceof KH) {
            kh = (KH) cs;
            int i3 = kh.Y;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                kh.Y = i3 - Integer.MIN_VALUE;
                Object obj = kh.W;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = kh.Y;
                if (i2 != 0) {
                    LX2.c(obj);
                    if (!oh4.b.l()) {
                        return new IH("Sub-agent brain set nahi hai - Settings > Sub-agents me ek provider daal do.");
                    }
                    C6909qm2 c6909qm2 = C6909qm2.a;
                    if (C6909qm2.a()) {
                        fi2 = fi;
                        str2 = str;
                        list2 = list;
                        jk2 = jk;
                    } else {
                        try {
                            C4536hI0 r = C4536hI0.w.r(oh4.a);
                            kh.Q = oh4;
                            fi2 = fi;
                            try {
                                kh.R = fi2;
                                str2 = str;
                                try {
                                    kh.S = str2;
                                    list2 = list;
                                    try {
                                        kh.T = list2;
                                        jk2 = jk;
                                        try {
                                            kh.U = jk2;
                                            c6536pI2 = c6536pI;
                                            try {
                                                kh.V = c6536pI2;
                                                kh.Y = 1;
                                                obj = r.n(kh);
                                                if (obj == enumC7579tT) {
                                                    return enumC7579tT;
                                                }
                                                list3 = list2;
                                                oh2 = oh4;
                                                jk3 = jk2;
                                            } catch (Throwable unused) {
                                            }
                                        } catch (Throwable unused2) {
                                        }
                                    } catch (Throwable unused3) {
                                        jk2 = jk;
                                        c6536pI2 = c6536pI;
                                        oh3 = oh4;
                                        fi3 = fi2;
                                        str3 = str2;
                                        list4 = list2;
                                        jk4 = jk2;
                                        C6536pI c6536pI3 = c6536pI2;
                                        C6909qm2 c6909qm22 = C6909qm2.a;
                                        c = C6909qm2.c("codeChatSystem", new C1727Qp1[0]);
                                        if (c != null) {
                                        }
                                    }
                                } catch (Throwable unused4) {
                                    list2 = list;
                                    jk2 = jk;
                                    c6536pI2 = c6536pI;
                                    oh3 = oh4;
                                    fi3 = fi2;
                                    str3 = str2;
                                    list4 = list2;
                                    jk4 = jk2;
                                    C6536pI c6536pI32 = c6536pI2;
                                    C6909qm2 c6909qm222 = C6909qm2.a;
                                    c = C6909qm2.c("codeChatSystem", new C1727Qp1[0]);
                                    if (c != null) {
                                    }
                                }
                            } catch (Throwable unused5) {
                                str2 = str;
                                list2 = list;
                                jk2 = jk;
                                c6536pI2 = c6536pI;
                                oh3 = oh4;
                                fi3 = fi2;
                                str3 = str2;
                                list4 = list2;
                                jk4 = jk2;
                                C6536pI c6536pI322 = c6536pI2;
                                C6909qm2 c6909qm2222 = C6909qm2.a;
                                c = C6909qm2.c("codeChatSystem", new C1727Qp1[0]);
                                if (c != null) {
                                }
                            }
                        } catch (Throwable unused6) {
                            fi2 = fi;
                        }
                    }
                    c6536pI2 = c6536pI;
                    oh3 = oh4;
                    fi3 = fi2;
                    str3 = str2;
                    list4 = list2;
                    jk4 = jk2;
                    C6536pI c6536pI3222 = c6536pI2;
                    C6909qm2 c6909qm22222 = C6909qm2.a;
                    c = C6909qm2.c("codeChatSystem", new C1727Qp1[0]);
                    if (c != null) {
                        return new IH("Coding chat abhi nahi chal sakti - iske instructions is phone pe nahi aaye. Thodi der baad phir bhejo.");
                    }
                    LV lv = AbstractC7349sY.b;
                    LH lh = new LH(oh3, fi3, list4, str3, c, jk4, c6536pI3222, null);
                    kh.Q = null;
                    kh.R = null;
                    kh.S = null;
                    kh.T = null;
                    kh.U = null;
                    kh.V = null;
                    kh.Y = 2;
                    obj = KX2.h(lv, lh, kh);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    return obj;
                }
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                    return obj;
                }
                C6536pI c6536pI4 = kh.V;
                JK jk5 = kh.U;
                list3 = kh.T;
                str2 = kh.S;
                FI fi4 = kh.R;
                oh2 = kh.Q;
                try {
                    LX2.c(obj);
                    c6536pI2 = c6536pI4;
                    jk3 = jk5;
                    fi2 = fi4;
                } catch (Throwable unused7) {
                    c6536pI2 = c6536pI4;
                    oh4 = oh2;
                    jk2 = jk5;
                    fi2 = fi4;
                    list2 = list3;
                }
                ((Boolean) obj).getClass();
                jk4 = jk3;
                fi3 = fi2;
                list4 = list3;
                str3 = str2;
                oh3 = oh2;
                C6536pI c6536pI32222 = c6536pI2;
                C6909qm2 c6909qm222222 = C6909qm2.a;
                c = C6909qm2.c("codeChatSystem", new C1727Qp1[0]);
                if (c != null) {
                }
            }
        }
        kh = new KH(oh4, cs);
        Object obj2 = kh.W;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = kh.Y;
        if (i2 != 0) {
        }
        ((Boolean) obj2).getClass();
        jk4 = jk3;
        fi3 = fi2;
        list4 = list3;
        str3 = str2;
        oh3 = oh2;
        C6536pI c6536pI322222 = c6536pI2;
        C6909qm2 c6909qm2222222 = C6909qm2.a;
        c = C6909qm2.c("codeChatSystem", new C1727Qp1[0]);
        if (c != null) {
        }
    }
}
