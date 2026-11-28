package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: mh2, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5889mh2 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public C0973Ji2 R;
    public int S;
    public final /* synthetic */ boolean T;
    public final /* synthetic */ C2420Xg2 U;
    public final /* synthetic */ C3791eK0 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5889mh2(boolean z, C2420Xg2 c2420Xg2, C3791eK0 c3791eK0, CS cs) {
        super(2, cs);
        this.T = z;
        this.U = c2420Xg2;
        this.V = c3791eK0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C5889mh2) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        return new C5889mh2(this.T, this.U, this.V, cs);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0210 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0227 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0230  */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        String str;
        C0973Ji2 j;
        AbstractC2220Vi2 abstractC2220Vi2;
        C1596Pi2 c1596Pi2;
        C4042fK0 c4042fK0;
        String d;
        Object obj2;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i = this.S;
        if (i == 0) {
            LX2.c(obj);
            Context context = C6139nh2.f;
            if (context == null) {
                return C0589Fq2.a;
            }
            char c = this.T ? (char) 2 : (char) 1;
            C4395gj2 c4395gj2 = C4395gj2.a;
            String str2 = this.U.b;
            StringBuilder g = AbstractC8232w42.g("t=", str2, "\nf=\"");
            g.append("${TMPDIR:-/data/data/com.termux/files/usr/tmp}/maya-run-" + str2 + ".pid");
            g.append("\"\nsh=$(cat \"$f\" 2>/dev/null); case \"$sh\" in ''|*[!0-9]*) sh=\"\" ;; esac\n[ -n \"$sh\" ] && ! kill -0 \"$sh\" 2>/dev/null && sh=\"\"\nkids=$(grep -lsz -x \"MAYA_RUN=$t\" /proc/[0-9]*/environ 2>/dev/null | cut -d/ -f3 | tr '\n' ' ')\nsent=\"\"\nfor p in $sh $kids; do\n  [ \"$p\" = \"$$\" ] && continue\n  case \",$sent\" in *,$p,*) continue ;; esac\n  kill -s ");
            if (c == 1) {
                str = "INT";
            } else {
                if (c != 2) {
                    throw null;
                }
                str = "KILL";
            }
            g.append(str);
            g.append(" \"$p\" 2>/dev/null && sent=\"$sent$p,\"\ndone\nMAYA_RUN=self-$t sleep 5 > /dev/null 2>&1 &\nsp=$!\nscan=broken; grep -qsz -x \"MAYA_RUN=self-$t\" \"/proc/$sp/environ\" 2>/dev/null && scan=ok\nkill \"$sp\" 2>/dev/null\necho \"MAYA_STOP sent=${sent:-none} scan=$scan\"\n");
            j = C4395gj2.j(context, g.toString());
            if (j == null) {
                abstractC2220Vi2 = null;
                c1596Pi2 = !(abstractC2220Vi2 instanceof C1596Pi2) ? (C1596Pi2) abstractC2220Vi2 : null;
                if (c1596Pi2 != null) {
                    Iterator it = AbstractC1564Pa2.d0(AbstractC2396Xa2.s(c1596Pi2.a, "\r", "", false), new char[]{'\n'}, 0, 6).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            obj2 = null;
                            break;
                        }
                        obj2 = it.next();
                        if (AbstractC2396Xa2.u((String) obj2, "MAYA_STOP ", false)) {
                            break;
                        }
                    }
                    String str3 = (String) obj2;
                    if (str3 != null) {
                        List<String> d0 = AbstractC1564Pa2.d0(AbstractC1564Pa2.s0(AbstractC1564Pa2.X("MAYA_STOP", str3)).toString(), new char[]{' '}, 0, 6);
                        ArrayList arrayList = new ArrayList();
                        for (String str4 : d0) {
                            int K = AbstractC1564Pa2.K(str4, '=', 0, false, 6);
                            C1727Qp1 c1727Qp1 = K > 0 ? new C1727Qp1(str4.substring(0, K), str4.substring(K + 1)) : null;
                            if (c1727Qp1 != null) {
                                arrayList.add(c1727Qp1);
                            }
                        }
                        Map l = CP0.l(arrayList);
                        String str5 = (String) l.get("sent");
                        if (str5 == null) {
                            str5 = "";
                        }
                        List d02 = AbstractC1564Pa2.d0(str5, new char[]{','}, 0, 6);
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it2 = d02.iterator();
                        while (it2.hasNext()) {
                            Integer k = AbstractC2292Wa2.k(10, (String) it2.next());
                            if (k != null) {
                                arrayList2.add(k);
                            }
                        }
                        ArrayList arrayList3 = new ArrayList();
                        Iterator it3 = arrayList2.iterator();
                        while (it3.hasNext()) {
                            Object next = it3.next();
                            if (((Number) next).intValue() > 1) {
                                arrayList3.add(next);
                            }
                        }
                        c4042fK0 = new C4042fK0(arrayList3, TX2.b(l.get("scan"), "ok"));
                        File file = W5.a;
                        String str6 = this.T ? "force" : "interrupt";
                        int i2 = this.U.a;
                        if (j == null) {
                            d = "not_sent";
                        } else if (c4042fK0 == null) {
                            d = "no_answer";
                        } else {
                            d = AT0.d(c4042fK0.a.size(), "sent=", " scan=", c4042fK0.b ? "ok" : "broken");
                        }
                        AbstractC8195vw.y(AbstractC5894mj.q("TERMINAL stop ", i2, str6, " seq=", " "), d);
                        if (this.U.a()) {
                            if (c4042fK0 == null) {
                                this.U.o = EnumC2883ah2.U;
                            } else if (c4042fK0.a.isEmpty()) {
                                this.U.o = EnumC2883ah2.T;
                                if (c4042fK0.b) {
                                    LinkedHashMap linkedHashMap = C6139nh2.e;
                                    C2420Xg2 c2420Xg2 = this.U;
                                    C3791eK0 c3791eK0 = this.V;
                                    synchronized (linkedHashMap) {
                                        if (linkedHashMap.get(c2420Xg2.b) == c3791eK0) {
                                            linkedHashMap.remove(c2420Xg2.b);
                                        }
                                    }
                                }
                            } else {
                                this.U.o = this.T ? EnumC2883ah2.S : EnumC2883ah2.P;
                            }
                        }
                        C6139nh2 c6139nh2 = C6139nh2.a;
                        C6139nh2.e();
                        if (!this.T && c4042fK0 != null && (!c4042fK0.a.isEmpty())) {
                            this.R = null;
                            this.S = 2;
                            if (AbstractC4040fJ2.d(3000L, this) == enumC7579tT) {
                                return enumC7579tT;
                            }
                            if (this.U.a()) {
                                this.U.o = EnumC2883ah2.Q;
                                C6139nh2 c6139nh22 = C6139nh2.a;
                                C6139nh2.e();
                                C6139nh2.i();
                            }
                        }
                        return C0589Fq2.a;
                    }
                }
                c4042fK0 = null;
                File file2 = W5.a;
                if (this.T) {
                }
                int i22 = this.U.a;
                if (j == null) {
                }
                AbstractC8195vw.y(AbstractC5894mj.q("TERMINAL stop ", i22, str6, " seq=", " "), d);
                if (this.U.a()) {
                }
                C6139nh2 c6139nh23 = C6139nh2.a;
                C6139nh2.e();
                if (!this.T) {
                    this.R = null;
                    this.S = 2;
                    if (AbstractC4040fJ2.d(3000L, this) == enumC7579tT) {
                    }
                    if (this.U.a()) {
                    }
                }
                return C0589Fq2.a;
            }
            this.R = j;
            this.S = 1;
            obj = c4395gj2.b(j, 8000L, this);
            if (obj == enumC7579tT) {
                return enumC7579tT;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                LX2.c(obj);
                if (this.U.a() && this.U.o == EnumC2883ah2.P) {
                    this.U.o = EnumC2883ah2.Q;
                    C6139nh2 c6139nh222 = C6139nh2.a;
                    C6139nh2.e();
                    C6139nh2.i();
                }
                return C0589Fq2.a;
            }
            j = this.R;
            LX2.c(obj);
        }
        abstractC2220Vi2 = (AbstractC2220Vi2) obj;
        if (!(abstractC2220Vi2 instanceof C1596Pi2)) {
        }
        if (c1596Pi2 != null) {
        }
        c4042fK0 = null;
        File file22 = W5.a;
        if (this.T) {
        }
        int i222 = this.U.a;
        if (j == null) {
        }
        AbstractC8195vw.y(AbstractC5894mj.q("TERMINAL stop ", i222, str6, " seq=", " "), d);
        if (this.U.a()) {
        }
        C6139nh2 c6139nh232 = C6139nh2.a;
        C6139nh2.e();
        if (!this.T) {
        }
        return C0589Fq2.a;
    }
}
