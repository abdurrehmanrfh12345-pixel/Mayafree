package defpackage;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: Ct0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0287Ct0 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public ArrayList R;
    public int S;
    public /* synthetic */ Object T;
    public final /* synthetic */ String U;
    public final /* synthetic */ C0391Dt0 V;
    public final /* synthetic */ C9184zt0 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0287Ct0(String str, C0391Dt0 c0391Dt0, C9184zt0 c9184zt0, CS cs) {
        super(2, cs);
        this.U = str;
        this.V = c0391Dt0;
        this.W = c9184zt0;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((C0287Ct0) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        C0287Ct0 c0287Ct0 = new C0287Ct0(this.U, this.V, this.W, cs);
        c0287Ct0.T = obj;
        return c0287Ct0;
    }

    @Override // defpackage.AbstractC8163vo
    public final Object u(Object obj) {
        Object a;
        ArrayList arrayList;
        Object rk1;
        int i;
        Object rk12;
        Object c0495Et0;
        String str;
        EnumC7579tT enumC7579tT = EnumC7579tT.N;
        int i2 = this.S;
        String str2 = this.U;
        C0391Dt0 c0391Dt0 = this.V;
        if (i2 == 0) {
            LX2.c(obj);
            InterfaceC7329sT interfaceC7329sT = (InterfaceC7329sT) this.T;
            if (AbstractC2396Xa2.p(str2)) {
                return new C8184vt0(6, "kya badalna hai wo khaali hai");
            }
            ArrayList l = c0391Dt0.a.l();
            this.T = interfaceC7329sT;
            this.R = l;
            this.S = 1;
            a = C0391Dt0.a(c0391Dt0, this);
            if (a == enumC7579tT) {
                return enumC7579tT;
            }
            arrayList = l;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            arrayList = this.R;
            LX2.c(obj);
            a = obj;
        }
        C0079At0 c0079At0 = (C0079At0) a;
        if (arrayList.isEmpty() && c0079At0 == null) {
            int[] iArr = C0391Dt0.c;
            if (!c0391Dt0.f()) {
                return C8434wt0.a;
            }
            W5.c("IMAGE edit: the OpenRouter key is saved but could not be opened (no unlock)");
            AbstractC3925er2 abstractC3925er2 = (AbstractC3925er2) C5496l8.c.getValue();
            if (abstractC3925er2 instanceof C3424cr2) {
                str = "saved key nahi khul pa rahi — Settings → Voice engine me apni key ek baar dobara daalo";
            } else if (abstractC3925er2 instanceof C3174br2) {
                int C = AbstractC8195vw.C(((C3174br2) abstractC3925er2).a);
                if (C == 0) {
                    str = "is phone pe active licence nahi hai";
                } else if (C == 1) {
                    str = "ye licence ya phone block kiya gaya hai";
                } else if (C == 2) {
                    str = "hamara server abhi iske liye taiyaar nahi hai — phone me koi dikkat nahi";
                } else if (C == 3) {
                    str = "phone ki date ya time galat hai — Settings > Date & time theek karo";
                } else if (C == 4) {
                    str = "app aur server ka version mel nahi kha raha — app update karke dekho";
                } else {
                    if (C != 5) {
                        throw new RuntimeException();
                    }
                    str = "server ne abhi request nahi maani — thodi der me dobara try karo";
                }
            } else if (abstractC3925er2 instanceof C3674dr2) {
                int C2 = AbstractC8195vw.C(((C3674dr2) abstractC3925er2).a);
                if (C2 == 0) {
                    str = "server tak nahi pahunch paaye — internet dekh kar dobara try karo";
                } else if (C2 == 1) {
                    str = "server abhi busy hai — ek minute me dobara try karo";
                } else {
                    if (C2 != 2) {
                        throw new RuntimeException();
                    }
                    str = "hamare server me abhi dikkat hai — thodi der me dobara try karo";
                }
            } else {
                if (!abstractC3925er2.equals(C2923ar2.a)) {
                    throw new RuntimeException();
                }
                str = "server se abhi jawab nahi aaya — thodi der me dobara try karo";
            }
            return new C8184vt0(6, "OpenRouter key abhi nahi khul paayi: ".concat(str));
        }
        C9184zt0 c9184zt0 = this.W;
        String str3 = (String) c9184zt0.b.getValue();
        String s = AbstractC5894mj.s("Edit the attached photo as described below and return the edited image. Keep everything that is not mentioned exactly as it is: the same people, faces, pose and framing.\nEdit: ", AbstractC1564Pa2.s0(str2).toString());
        File file = W5.a;
        int length = c9184zt0.a.length / 1024;
        int size = arrayList.size();
        boolean z = c0079At0 != null;
        StringBuilder p = AbstractC5894mj.p(length, size, "IMAGE edit own upload=", "KB gemini=", " openrouter=");
        p.append(z);
        W5.c(p.toString());
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            EnumC1430Nt0 enumC1430Nt0 = EnumC1430Nt0.O;
            EnumC1430Nt0 enumC1430Nt02 = EnumC1430Nt0.N;
            if (!hasNext) {
                EnumC1430Nt0 enumC1430Nt03 = EnumC1430Nt0.Q;
                if (c0079At0 != null) {
                    try {
                        rk1 = C0391Dt0.b(c0391Dt0, c0079At0, s, str3);
                    } catch (Throwable th) {
                        rk1 = new RK1(th);
                    }
                    Throwable a2 = SK1.a(rk1);
                    if (a2 != null) {
                        String message = a2.getMessage();
                        if (message == null) {
                            message = a2.getClass().getSimpleName();
                        }
                        rk1 = new C0495Et0(message, enumC1430Nt03);
                    }
                    AbstractC0703Gt0 abstractC0703Gt0 = (AbstractC0703Gt0) rk1;
                    if (abstractC0703Gt0 instanceof C0599Ft0) {
                        File file2 = W5.a;
                        byte[] bArr = ((C0599Ft0) abstractC0703Gt0).a;
                        W5.c("IMAGE edit ok via openrouter bytes=" + bArr.length);
                        return new C8684xt0("OpenRouter", bArr);
                    }
                    if (abstractC0703Gt0 instanceof C0495Et0) {
                        File file3 = W5.a;
                        C0495Et0 c0495Et02 = (C0495Et0) abstractC0703Gt0;
                        int[] iArr2 = C0391Dt0.c;
                        c0391Dt0.getClass();
                        EnumC1430Nt0 enumC1430Nt04 = c0495Et02.b;
                        W5.c("IMAGE edit openrouter -> " + enumC1430Nt04 + " " + (enumC1430Nt04 != enumC1430Nt02 ? AbstractC1564Pa2.p0(100, c0495Et02.a) : ""));
                        arrayList2.add(new C1727Qp1("OpenRouter", abstractC0703Gt0));
                    }
                }
                int[] iArr3 = C0391Dt0.c;
                ArrayList arrayList3 = new ArrayList(UK.t(arrayList2, 10));
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(((C0495Et0) ((C1727Qp1) it2.next()).O).b);
                }
                if (arrayList3.isEmpty()) {
                    i = 1;
                } else {
                    if (!arrayList3.isEmpty()) {
                        Iterator it3 = arrayList3.iterator();
                        while (it3.hasNext()) {
                            if (((EnumC1430Nt0) it3.next()) == enumC1430Nt02) {
                                i = 3;
                                break;
                            }
                        }
                    }
                    if (!arrayList3.isEmpty()) {
                        Iterator it4 = arrayList3.iterator();
                        while (it4.hasNext()) {
                            if (((EnumC1430Nt0) it4.next()) == enumC1430Nt03) {
                                i = 6;
                                break;
                            }
                        }
                    }
                    if (!arrayList3.isEmpty()) {
                        Iterator it5 = arrayList3.iterator();
                        while (true) {
                            if (!it5.hasNext()) {
                                break;
                            }
                            if (((EnumC1430Nt0) it5.next()) != enumC1430Nt0) {
                                if (!arrayList3.isEmpty()) {
                                    Iterator it6 = arrayList3.iterator();
                                    while (it6.hasNext()) {
                                        if (((EnumC1430Nt0) it6.next()) == EnumC1430Nt0.P) {
                                        }
                                    }
                                }
                                i = 5;
                            }
                        }
                    }
                    i = 4;
                }
                return new C8184vt0(i, SK.R(arrayList2, "; ", null, null, C7652tl0.o0, 30));
            }
            C5188ju0 c5188ju0 = (C5188ju0) it.next();
            C1742Qt0 c1742Qt0 = c0391Dt0.a;
            c1742Qt0.getClass();
            String str4 = c5188ju0.a;
            long b = C1742Qt0.b(str4);
            if (b > 0) {
                c0495Et0 = new C0495Et0(AbstractC1815Rl1.f(b / 1000, "rate limit (", "s baaki)"), enumC1430Nt0);
            } else {
                try {
                    rk12 = c1742Qt0.g(c5188ju0, s, null, new C6527pF2(str3));
                } catch (Throwable th2) {
                    rk12 = new RK1(th2);
                }
                Throwable a3 = SK1.a(rk12);
                if (a3 != null) {
                    String message2 = a3.getMessage();
                    if (message2 == null) {
                        message2 = a3.getClass().getSimpleName();
                    }
                    rk12 = new C0807Ht0(message2, false);
                }
                AbstractC1015Jt0 abstractC1015Jt0 = (AbstractC1015Jt0) rk12;
                if (abstractC1015Jt0 instanceof C0911It0) {
                    c0495Et0 = new C0599Ft0(((C0911It0) abstractC1015Jt0).a);
                } else {
                    if (!(abstractC1015Jt0 instanceof C0807Ht0)) {
                        throw new RuntimeException();
                    }
                    C0807Ht0 c0807Ht0 = (C0807Ht0) abstractC1015Jt0;
                    boolean z2 = c0807Ht0.b;
                    if (z2) {
                        C1742Qt0.e.put(str4, Long.valueOf(System.currentTimeMillis() + 90000));
                    }
                    if (!z2) {
                        enumC1430Nt0 = c0807Ht0.c;
                    }
                    c0495Et0 = new C0495Et0(c0807Ht0.a, enumC1430Nt0);
                }
            }
            boolean z3 = c0495Et0 instanceof C0599Ft0;
            String str5 = c5188ju0.b;
            if (z3) {
                File file4 = W5.a;
                byte[] bArr2 = ((C0599Ft0) c0495Et0).a;
                W5.c("IMAGE edit ok via gemini bytes=" + bArr2.length);
                return new C8684xt0(str5, bArr2);
            }
            if (c0495Et0 instanceof C0495Et0) {
                File file5 = W5.a;
                C0495Et0 c0495Et03 = (C0495Et0) c0495Et0;
                EnumC1430Nt0 enumC1430Nt05 = c0495Et03.b;
                W5.c("IMAGE edit gemini -> " + enumC1430Nt05 + " " + (enumC1430Nt05 != enumC1430Nt02 ? AbstractC1564Pa2.p0(100, c0495Et03.a) : ""));
                arrayList2.add(new C1727Qp1(str5, c0495Et0));
            }
        }
    }
}
