package defpackage;

import android.content.Context;
import com.getmaya.android.agentic.HunterSttNative;
import java.util.Collections;

/* renamed from: bc0, reason: case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C3112bc0 implements InterfaceC1151Lb0 {
    public final /* synthetic */ int N;
    public final /* synthetic */ Object O;
    public final /* synthetic */ Object P;

    public /* synthetic */ C3112bc0(int i, Object obj, Object obj2) {
        this.N = i;
        this.O = obj;
        this.P = obj2;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object a(int i, CS cs) {
        D92 d92;
        int i2;
        if (cs instanceof D92) {
            d92 = (D92) cs;
            int i3 = d92.S;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                d92.S = i3 - Integer.MIN_VALUE;
                Object obj = d92.Q;
                EnumC7579tT enumC7579tT = EnumC7579tT.N;
                i2 = d92.S;
                C0589Fq2 c0589Fq2 = C0589Fq2.a;
                if (i2 != 0) {
                    LX2.c(obj);
                    if (i > 0) {
                        QG1 qg1 = (QG1) this.O;
                        if (!qg1.N) {
                            qg1.N = true;
                            BY1 by1 = BY1.N;
                            d92.S = 1;
                            if (((InterfaceC1151Lb0) this.P).n(by1, d92) == enumC7579tT) {
                                return enumC7579tT;
                            }
                        }
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    LX2.c(obj);
                }
                return c0589Fq2;
            }
        }
        d92 = new D92(this, cs);
        Object obj2 = d92.Q;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i2 = d92.S;
        C0589Fq2 c0589Fq22 = C0589Fq2.a;
        if (i2 != 0) {
        }
        return c0589Fq22;
    }

    /* JADX WARN: Code restructure failed: missing block: B:278:0x05c6, code lost:
    
        if (r2 != false) goto L347;
     */
    /* JADX WARN: Code restructure failed: missing block: B:300:0x058c, code lost:
    
        if (defpackage.AbstractC2396Xa2.p(r7) != false) goto L322;
     */
    /* JADX WARN: Removed duplicated region for block: B:282:0x05cd  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x05dc  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x05ef  */
    /* JADX WARN: Removed duplicated region for block: B:291:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:292:0x05f2  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x05e3  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x0734  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x0741  */
    /* JADX WARN: Removed duplicated region for block: B:440:0x07c0  */
    /* JADX WARN: Removed duplicated region for block: B:447:0x07cd  */
    /* JADX WARN: Removed duplicated region for block: B:500:0x089c  */
    /* JADX WARN: Removed duplicated region for block: B:504:0x08c9  */
    /* JADX WARN: Removed duplicated region for block: B:506:0x08cc  */
    /* JADX WARN: Removed duplicated region for block: B:510:0x08ac  */
    /* JADX WARN: Removed duplicated region for block: B:522:0x08f7  */
    /* JADX WARN: Removed duplicated region for block: B:528:0x094a  */
    /* JADX WARN: Removed duplicated region for block: B:530:0x094d  */
    /* JADX WARN: Removed duplicated region for block: B:537:0x0932  */
    /* JADX WARN: Removed duplicated region for block: B:541:0x0947  */
    /* JADX WARN: Removed duplicated region for block: B:542:0x0913  */
    @Override // defpackage.InterfaceC1151Lb0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n(Object obj, CS cs) {
        C2861ac0 c2861ac0;
        int i;
        boolean z;
        Object obj2;
        C3112bc0 c3112bc0;
        boolean z2;
        C3112bc0 c3112bc02;
        C3863ec0 c3863ec0;
        Object obj3;
        int i2;
        C3112bc0 c3112bc03;
        int i3;
        int i4;
        C6240o61 c6240o61;
        int i5;
        C9205zy1 c9205zy1;
        int i6;
        GW1 gw1;
        int i7;
        boolean z3;
        V41 v41;
        boolean z4;
        Object obj4 = obj;
        switch (this.N) {
            case 0:
                if (cs instanceof C2861ac0) {
                    c2861ac0 = (C2861ac0) cs;
                    int i8 = c2861ac0.S;
                    if ((i8 & Integer.MIN_VALUE) != 0) {
                        c2861ac0.S = i8 - Integer.MIN_VALUE;
                        Object obj5 = c2861ac0.R;
                        EnumC7579tT enumC7579tT = EnumC7579tT.N;
                        i = c2861ac0.S;
                        if (i != 0) {
                            LX2.c(obj5);
                            c2861ac0.Q = this;
                            c2861ac0.U = obj4;
                            z = true;
                            c2861ac0.S = 1;
                            Object j = ((InterfaceC0959Jf0) this.O).j(obj4, c2861ac0);
                            if (j == enumC7579tT) {
                                return enumC7579tT;
                            }
                            obj2 = j;
                            c3112bc0 = this;
                        } else {
                            if (i != 1) {
                                if (i != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                c3112bc02 = c2861ac0.Q;
                                LX2.c(obj5);
                                z = true;
                                c3112bc0 = c3112bc02;
                                z2 = z;
                                if (z2) {
                                    return C0589Fq2.a;
                                }
                                throw new C6712q(c3112bc0);
                            }
                            obj4 = c2861ac0.U;
                            c3112bc0 = c2861ac0.Q;
                            LX2.c(obj5);
                            obj2 = obj5;
                            z = true;
                        }
                        if (((Boolean) obj2).booleanValue()) {
                            z2 = false;
                            if (z2) {
                            }
                        } else {
                            InterfaceC1151Lb0 interfaceC1151Lb0 = (InterfaceC1151Lb0) c3112bc0.P;
                            c2861ac0.Q = c3112bc0;
                            c2861ac0.U = null;
                            c2861ac0.S = 2;
                            if (interfaceC1151Lb0.n(obj4, c2861ac0) == enumC7579tT) {
                                return enumC7579tT;
                            }
                            c3112bc02 = c3112bc0;
                            c3112bc0 = c3112bc02;
                            z2 = z;
                            if (z2) {
                            }
                        }
                    }
                }
                c2861ac0 = new C2861ac0(this, cs);
                Object obj52 = c2861ac0.R;
                EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
                i = c2861ac0.S;
                if (i != 0) {
                }
                if (((Boolean) obj2).booleanValue()) {
                }
            case 1:
                if (cs instanceof C3863ec0) {
                    c3863ec0 = (C3863ec0) cs;
                    int i9 = c3863ec0.S;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        c3863ec0.S = i9 - Integer.MIN_VALUE;
                        obj3 = c3863ec0.R;
                        EnumC7579tT enumC7579tT3 = EnumC7579tT.N;
                        i2 = c3863ec0.S;
                        if (i2 != 0) {
                            LX2.c(obj3);
                            c3863ec0.Q = this;
                            c3863ec0.U = obj4;
                            c3863ec0.S = 1;
                            obj3 = ((InterfaceC0959Jf0) this.O).j(obj4, c3863ec0);
                            if (obj3 == enumC7579tT3) {
                                return enumC7579tT3;
                            }
                            c3112bc03 = this;
                        } else {
                            if (i2 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            obj4 = c3863ec0.U;
                            c3112bc03 = c3863ec0.Q;
                            LX2.c(obj3);
                        }
                        if (((Boolean) obj3).booleanValue()) {
                            return C0589Fq2.a;
                        }
                        ((UG1) c3112bc03.P).N = obj4;
                        throw new C6712q(c3112bc03);
                    }
                }
                c3863ec0 = new C3863ec0(this, cs);
                obj3 = c3863ec0.R;
                EnumC7579tT enumC7579tT32 = EnumC7579tT.N;
                i2 = c3863ec0.S;
                if (i2 != 0) {
                }
                if (((Boolean) obj3).booleanValue()) {
                }
            case 2:
                int i10 = 0;
                InterfaceC1139Ky0 interfaceC1139Ky0 = (InterfaceC1139Ky0) obj4;
                boolean z5 = interfaceC1139Ky0 instanceof C2138Uo0 ? true : interfaceC1139Ky0 instanceof C0115Bc0 ? true : interfaceC1139Ky0 instanceof SB1;
                C9121zd1 c9121zd1 = (C9121zd1) this.O;
                if (z5) {
                    c9121zd1.a(interfaceC1139Ky0);
                } else if (interfaceC1139Ky0 instanceof C2242Vo0) {
                    c9121zd1.c(((C2242Vo0) interfaceC1139Ky0).a);
                } else if (interfaceC1139Ky0 instanceof C0219Cc0) {
                    c9121zd1.c(((C0219Cc0) interfaceC1139Ky0).a);
                } else if (interfaceC1139Ky0 instanceof TB1) {
                    c9121zd1.c(((TB1) interfaceC1139Ky0).a);
                } else if (interfaceC1139Ky0 instanceof RB1) {
                    c9121zd1.c(((RB1) interfaceC1139Ky0).a);
                }
                Object[] objArr = c9121zd1.a;
                int i11 = c9121zd1.b;
                int i12 = 0;
                while (true) {
                    C2785aJ0 c2785aJ0 = (C2785aJ0) this.P;
                    if (i12 >= i11) {
                        c2785aJ0.a.i(i10);
                        return C0589Fq2.a;
                    }
                    InterfaceC1139Ky0 interfaceC1139Ky02 = (InterfaceC1139Ky0) objArr[i12];
                    if (interfaceC1139Ky02 instanceof C2138Uo0) {
                        c2785aJ0.getClass();
                        i10 |= 2;
                        i3 = 1;
                    } else {
                        if (interfaceC1139Ky02 instanceof C0115Bc0) {
                            c2785aJ0.getClass();
                            i3 = 1;
                            i4 = i10 | 1;
                        } else {
                            i3 = 1;
                            if (interfaceC1139Ky02 instanceof SB1) {
                                c2785aJ0.getClass();
                                i4 = i10 | 4;
                            }
                        }
                        i10 = i4;
                    }
                    i12 += i3;
                }
            case 3:
                if (cs instanceof C6240o61) {
                    c6240o61 = (C6240o61) cs;
                    int i13 = c6240o61.R;
                    if ((i13 & Integer.MIN_VALUE) != 0) {
                        c6240o61.R = i13 - Integer.MIN_VALUE;
                        Object obj6 = c6240o61.Q;
                        EnumC7579tT enumC7579tT4 = EnumC7579tT.N;
                        i5 = c6240o61.R;
                        if (i5 != 0) {
                            LX2.c(obj6);
                            V41 v412 = (V41) obj4;
                            int i14 = E61.J;
                            ((E61) this.O).getClass();
                            C7420sp2 c7420sp2 = new C7420sp2(v412.W, v412.V, v412.n);
                            c6240o61.R = 1;
                            if (((InterfaceC1151Lb0) this.P).n(c7420sp2, c6240o61) == enumC7579tT4) {
                                return enumC7579tT4;
                            }
                        } else {
                            if (i5 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            LX2.c(obj6);
                        }
                        return C0589Fq2.a;
                    }
                }
                c6240o61 = new C6240o61(this, cs);
                Object obj62 = c6240o61.Q;
                EnumC7579tT enumC7579tT42 = EnumC7579tT.N;
                i5 = c6240o61.R;
                if (i5 != 0) {
                }
                return C0589Fq2.a;
            case 4:
                C7655tm c7655tm = (C7655tm) obj4;
                C0589Fq2 c0589Fq2 = C0589Fq2.a;
                if (c7655tm != null) {
                    long j2 = c7655tm.a;
                    TG1 tg1 = (TG1) this.O;
                    if (j2 != tg1.N) {
                        tg1.N = j2;
                        E61 e61 = (E61) this.P;
                        if (e61.r) {
                            e61.p.a(c7655tm.b, c7655tm.c, c7655tm.d);
                            if (((E61) this.P).t) {
                                ((E61) this.P).e();
                            }
                        }
                    }
                }
                return c0589Fq2;
            case 5:
                if (cs instanceof C9205zy1) {
                    c9205zy1 = (C9205zy1) cs;
                    int i15 = c9205zy1.R;
                    if ((i15 & Integer.MIN_VALUE) != 0) {
                        c9205zy1.R = i15 - Integer.MIN_VALUE;
                        Object obj7 = c9205zy1.Q;
                        EnumC7579tT enumC7579tT5 = EnumC7579tT.N;
                        i6 = c9205zy1.R;
                        if (i6 != 0) {
                            LX2.c(obj7);
                            C0555Fi0 c0555Fi0 = C0204By1.Y;
                            Boolean valueOf = Boolean.valueOf(((C0204By1) this.O).r().s());
                            c9205zy1.R = 1;
                            if (((InterfaceC1151Lb0) this.P).n(valueOf, c9205zy1) == enumC7579tT5) {
                                return enumC7579tT5;
                            }
                        } else {
                            if (i6 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            LX2.c(obj7);
                        }
                        return C0589Fq2.a;
                    }
                }
                c9205zy1 = new C9205zy1(this, cs);
                Object obj72 = c9205zy1.Q;
                EnumC7579tT enumC7579tT52 = EnumC7579tT.N;
                i6 = c9205zy1.R;
                if (i6 != 0) {
                }
                return C0589Fq2.a;
            case 6:
                InterfaceC1139Ky0 interfaceC1139Ky03 = (InterfaceC1139Ky0) obj4;
                boolean z6 = interfaceC1139Ky03 instanceof SB1;
                AbstractC8799yL1 abstractC8799yL1 = (AbstractC8799yL1) this.O;
                if (z6) {
                    SB1 sb1 = (SB1) interfaceC1139Ky03;
                    C2605Zb c2605Zb = (C2605Zb) abstractC8799yL1;
                    C8049vL1 c8049vL1 = c2605Zb.U;
                    if (c8049vL1 == null) {
                        c8049vL1 = HL1.a(c2605Zb.T);
                        c2605Zb.U = c8049vL1;
                    }
                    C8549xL1 a = c8049vL1.a(c2605Zb);
                    a.b(sb1, c2605Zb.P, c2605Zb.X, c2605Zb.Y, ((ZK) c2605Zb.R.getValue()).a, ((C5300kL1) c2605Zb.S.getValue()).d, c2605Zb.Z);
                    c2605Zb.V.setValue(a);
                } else if (interfaceC1139Ky03 instanceof TB1) {
                    SB1 sb12 = ((TB1) interfaceC1139Ky03).a;
                    C8549xL1 c8549xL1 = (C8549xL1) ((C2605Zb) abstractC8799yL1).V.getValue();
                    if (c8549xL1 != null) {
                        c8549xL1.d();
                    }
                } else if (interfaceC1139Ky03 instanceof RB1) {
                    SB1 sb13 = ((RB1) interfaceC1139Ky03).a;
                    C8549xL1 c8549xL12 = (C8549xL1) ((C2605Zb) abstractC8799yL1).V.getValue();
                    if (c8549xL12 != null) {
                        c8549xL12.d();
                    }
                } else {
                    abstractC8799yL1.O.l(interfaceC1139Ky03, (InterfaceC7329sT) this.P);
                }
                return C0589Fq2.a;
            case 7:
                InterfaceC1139Ky0 interfaceC1139Ky04 = (InterfaceC1139Ky0) obj4;
                boolean z7 = interfaceC1139Ky04 instanceof UB1;
                CL1 cl1 = (CL1) this.O;
                if (!z7) {
                    C7567tQ c7567tQ = cl1.f0;
                    if (c7567tQ == null) {
                        c7567tQ = new C7567tQ(cl1.b0, cl1.e0);
                        AbstractC4044fK2.d(cl1);
                        cl1.f0 = c7567tQ;
                    }
                    c7567tQ.l(interfaceC1139Ky04, (InterfaceC7329sT) this.P);
                } else if (cl1.i0) {
                    cl1.S0((UB1) interfaceC1139Ky04);
                } else {
                    cl1.j0.a(interfaceC1139Ky04);
                }
                return C0589Fq2.a;
            case 8:
                long j3 = ((C7891ui1) obj4).a;
                C1569Pc c1569Pc = (C1569Pc) this.O;
                boolean f = HO2.f(((C7891ui1) c1569Pc.d()).a);
                C0589Fq2 c0589Fq22 = C0589Fq2.a;
                if (f && HO2.f(j3) && C7891ui1.f(((C7891ui1) c1569Pc.d()).a) != C7891ui1.f(j3)) {
                    KX2.d((InterfaceC7329sT) this.P, null, 0, new C7077rS1(c1569Pc, j3, null), 3);
                    return c0589Fq22;
                }
                Object e = c1569Pc.e(cs, new C7891ui1(j3));
                return e == EnumC7579tT.N ? e : c0589Fq22;
            case 9:
                if (cs instanceof GW1) {
                    gw1 = (GW1) cs;
                    int i16 = gw1.R;
                    if ((i16 & Integer.MIN_VALUE) != 0) {
                        gw1.R = i16 - Integer.MIN_VALUE;
                        Object obj8 = gw1.Q;
                        EnumC7579tT enumC7579tT6 = EnumC7579tT.N;
                        i7 = gw1.R;
                        if (i7 != 0) {
                            LX2.c(obj8);
                            C0224Cd1 c0224Cd1 = (C0224Cd1) obj4;
                            IW1 iw1 = (IW1) this.O;
                            String g = iw1.g();
                            String str = (String) c0224Cd1.c(IW1.k);
                            if (str == null) {
                                str = IW1.P0;
                            }
                            String str2 = str;
                            String str3 = (String) c0224Cd1.c(IW1.l);
                            if (str3 == null) {
                                str3 = "gemini-3.8-flash, gemini-3.5-flash-lite, gemini-2.5-flash-lite";
                            }
                            String str4 = str3;
                            String str5 = (String) c0224Cd1.c(IW1.j);
                            if (str5 == null) {
                                str5 = "Aoede";
                            }
                            String str6 = str5;
                            String str7 = (String) c0224Cd1.c(IW1.Y);
                            String str8 = str7 == null ? "" : str7;
                            String str9 = (String) c0224Cd1.c(IW1.Z);
                            String str10 = str9 == null ? "" : str9;
                            String str11 = (String) c0224Cd1.c(IW1.a0);
                            String str12 = str11 == null ? "" : str11;
                            String str13 = (String) c0224Cd1.c(IW1.m);
                            String str14 = str13 == null ? "" : str13;
                            String str15 = (String) c0224Cd1.c(IW1.n);
                            String str16 = str15 == null ? "" : str15;
                            UU1 uu1 = IW1.g;
                            String str17 = (String) c0224Cd1.c(IW1.o);
                            uu1.getClass();
                            String i17 = UU1.i(str17);
                            Boolean bool = (Boolean) c0224Cd1.c(IW1.p);
                            boolean booleanValue = bool != null ? bool.booleanValue() : true;
                            String str18 = (String) c0224Cd1.c(IW1.r);
                            String str19 = str18 == null ? "" : str18;
                            String E = iw1.E("youtube_api_key");
                            if (E == null) {
                                E = "";
                            }
                            String h = UU1.h(E);
                            if (h.length() == 0) {
                                h = YO2.g("fthYG5dxGtcglQevMLS2UXDnYwmhWQfgKeAcrCnS8VsS5GEirUYH");
                            }
                            String str20 = h;
                            String str21 = (String) c0224Cd1.c(IW1.s);
                            if (str21 == null) {
                                str21 = "maya";
                            }
                            String str22 = str21;
                            Boolean bool2 = (Boolean) c0224Cd1.c(IW1.t);
                            boolean booleanValue2 = bool2 != null ? bool2.booleanValue() : false;
                            Integer num = (Integer) c0224Cd1.c(IW1.u);
                            int intValue = num != null ? num.intValue() : 0;
                            Boolean bool3 = (Boolean) c0224Cd1.c(IW1.v);
                            boolean booleanValue3 = bool3 != null ? bool3.booleanValue() : false;
                            Long l = (Long) c0224Cd1.c(IW1.x);
                            long longValue = l != null ? l.longValue() : 0L;
                            Boolean bool4 = (Boolean) c0224Cd1.c(IW1.y);
                            boolean booleanValue4 = bool4 != null ? bool4.booleanValue() : false;
                            Integer num2 = (Integer) c0224Cd1.c(IW1.w);
                            int intValue2 = num2 != null ? num2.intValue() : 0;
                            Boolean bool5 = (Boolean) c0224Cd1.c(IW1.z);
                            boolean booleanValue5 = bool5 != null ? bool5.booleanValue() : false;
                            Boolean bool6 = (Boolean) c0224Cd1.c(IW1.A);
                            boolean booleanValue6 = bool6 != null ? bool6.booleanValue() : true;
                            Integer num3 = (Integer) c0224Cd1.c(IW1.B);
                            int intValue3 = num3 != null ? num3.intValue() : 8;
                            Boolean bool7 = (Boolean) c0224Cd1.c(IW1.C);
                            boolean booleanValue7 = bool7 != null ? bool7.booleanValue() : true;
                            Boolean bool8 = (Boolean) c0224Cd1.c(IW1.G);
                            boolean booleanValue8 = bool8 != null ? bool8.booleanValue() : true;
                            Boolean bool9 = (Boolean) c0224Cd1.c(IW1.H);
                            boolean booleanValue9 = bool9 != null ? bool9.booleanValue() : true;
                            String i18 = iw1.i();
                            String l2 = iw1.l();
                            String E2 = iw1.E("maps_api_key");
                            String obj9 = E2 != null ? AbstractC1564Pa2.s0(E2).toString() : null;
                            if (obj9 == null) {
                                obj9 = "";
                            }
                            if (obj9.length() == 0) {
                                obj9 = iw1.g();
                            }
                            String str23 = obj9;
                            String E3 = iw1.E("tavily_api_key");
                            String obj10 = E3 != null ? AbstractC1564Pa2.s0(E3).toString() : null;
                            String str24 = obj10 == null ? "" : obj10;
                            String E4 = iw1.E("brave_api_key");
                            String obj11 = E4 != null ? AbstractC1564Pa2.s0(E4).toString() : null;
                            String str25 = obj11 == null ? "" : obj11;
                            String E5 = iw1.E("serpapi_api_key");
                            String obj12 = E5 != null ? AbstractC1564Pa2.s0(E5).toString() : null;
                            String str26 = obj12 == null ? "" : obj12;
                            String E6 = iw1.E("search_provider");
                            if (E6 == null) {
                                E6 = "";
                            }
                            if (AbstractC2396Xa2.p(E6)) {
                                E6 = "auto";
                            }
                            String str27 = E6;
                            String E7 = iw1.E("pollinations_token");
                            String obj13 = E7 != null ? AbstractC1564Pa2.s0(E7).toString() : null;
                            String str28 = obj13 == null ? "" : obj13;
                            String str29 = (String) c0224Cd1.c(IW1.T);
                            String str30 = str29 == null ? "" : str29;
                            String str31 = (String) c0224Cd1.c(IW1.U);
                            String str32 = str31 == null ? "" : str31;
                            String str33 = (String) c0224Cd1.c(IW1.V);
                            String str34 = str33 == null ? "" : str33;
                            Boolean bool10 = (Boolean) c0224Cd1.c(IW1.X);
                            boolean booleanValue10 = bool10 != null ? bool10.booleanValue() : true;
                            String str35 = (String) c0224Cd1.c(IW1.g0);
                            String str36 = str35 == null ? "" : str35;
                            String str37 = (String) c0224Cd1.c(IW1.h0);
                            String str38 = str37 == null ? "" : str37;
                            String str39 = (String) c0224Cd1.c(IW1.i0);
                            String str40 = str39 == null ? "" : str39;
                            Boolean bool11 = (Boolean) c0224Cd1.c(IW1.j0);
                            boolean booleanValue11 = bool11 != null ? bool11.booleanValue() : false;
                            String str41 = (String) c0224Cd1.c(IW1.k0);
                            String str42 = str41 == null ? "" : str41;
                            Integer num4 = (Integer) c0224Cd1.c(IW1.l0);
                            int l3 = BU2.l(num4 != null ? num4.intValue() : 190, 120, 300);
                            String str43 = (String) c0224Cd1.c(IW1.m0);
                            String str44 = str43 == null ? "" : str43;
                            String str45 = (String) c0224Cd1.c(IW1.n0);
                            String str46 = str45 == null ? "" : str45;
                            Integer num5 = (Integer) c0224Cd1.c(IW1.o0);
                            int l4 = BU2.l(num5 != null ? num5.intValue() : 100, 50, 150);
                            Boolean bool12 = (Boolean) c0224Cd1.c(IW1.p0);
                            boolean booleanValue12 = bool12 != null ? bool12.booleanValue() : true;
                            Integer num6 = (Integer) c0224Cd1.c(IW1.q0);
                            int l5 = BU2.l(num6 != null ? num6.intValue() : 190, 100, 340);
                            Boolean bool13 = (Boolean) c0224Cd1.c(IW1.r0);
                            boolean booleanValue13 = bool13 != null ? bool13.booleanValue() : false;
                            Boolean bool14 = (Boolean) c0224Cd1.c(IW1.s0);
                            boolean booleanValue14 = bool14 != null ? bool14.booleanValue() : false;
                            Boolean bool15 = (Boolean) c0224Cd1.c(IW1.t0);
                            boolean booleanValue15 = bool15 != null ? bool15.booleanValue() : false;
                            Boolean bool16 = (Boolean) c0224Cd1.c(IW1.u0);
                            boolean booleanValue16 = bool16 != null ? bool16.booleanValue() : true;
                            C7259sB1 c7259sB1 = IW1.v0;
                            String str47 = (String) c0224Cd1.c(c7259sB1);
                            String str48 = str47 == null ? "hinglish" : str47;
                            String str49 = (String) c0224Cd1.c(IW1.w0);
                            if (str49 == null) {
                                str49 = "91";
                            }
                            String str50 = str49;
                            String str51 = (String) c0224Cd1.c(IW1.x0);
                            String str52 = str51 == null ? "" : str51;
                            Boolean bool17 = (Boolean) c0224Cd1.c(IW1.y0);
                            boolean booleanValue17 = bool17 != null ? bool17.booleanValue() : true;
                            String str53 = (String) c0224Cd1.c(IW1.z0);
                            if (str53 == null) {
                                str53 = IW1.N0;
                            }
                            String str54 = str53;
                            String str55 = (String) c0224Cd1.c(IW1.A0);
                            if (str55 == null) {
                                str55 = "normal";
                            }
                            String str56 = str55;
                            Boolean bool18 = (Boolean) c0224Cd1.c(IW1.B0);
                            boolean booleanValue18 = bool18 != null ? bool18.booleanValue() : true;
                            Boolean bool19 = (Boolean) c0224Cd1.c(IW1.I);
                            boolean booleanValue19 = bool19 != null ? bool19.booleanValue() : false;
                            String str57 = (String) c0224Cd1.c(IW1.J);
                            if (str57 == null) {
                                str57 = "BALANCED";
                            }
                            String str58 = str57;
                            Integer num7 = (Integer) c0224Cd1.c(IW1.K);
                            int intValue4 = num7 != null ? num7.intValue() : 20;
                            Boolean bool20 = (Boolean) c0224Cd1.c(IW1.L);
                            boolean booleanValue20 = bool20 != null ? bool20.booleanValue() : true;
                            Boolean bool21 = (Boolean) c0224Cd1.c(IW1.M);
                            boolean booleanValue21 = bool21 != null ? bool21.booleanValue() : true;
                            Boolean bool22 = (Boolean) c0224Cd1.c(IW1.N);
                            boolean booleanValue22 = bool22 != null ? bool22.booleanValue() : true;
                            Boolean bool23 = (Boolean) c0224Cd1.c(IW1.O);
                            boolean booleanValue23 = bool23 != null ? bool23.booleanValue() : false;
                            Boolean bool24 = (Boolean) c0224Cd1.c(IW1.P);
                            boolean booleanValue24 = bool24 != null ? bool24.booleanValue() : false;
                            Boolean bool25 = (Boolean) c0224Cd1.c(IW1.Q);
                            if (bool25 != null ? bool25.booleanValue() : false) {
                                Context context = iw1.a;
                                String str59 = (String) c0224Cd1.c(c7259sB1);
                                UU1 uu12 = IW1.g;
                                String str60 = str59 != null ? str59 : "hinglish";
                                uu12.getClass();
                                C7266sD0 g2 = UU1.g(str60);
                                String str61 = g2.c;
                                String str62 = g2.g;
                                if (str62 == null || AbstractC2396Xa2.p(str62)) {
                                    str62 = "hi-IN";
                                    if (!g2.e) {
                                        if (str61 != null) {
                                            break;
                                        }
                                    }
                                }
                                str61 = str62;
                                if (AbstractC6177nr0.g(str61.equalsIgnoreCase("en-IN") ? Collections.singletonList("en-IN") : TK.m(str61, "en-IN"))) {
                                    if (!C0767Hj0.X) {
                                        boolean z8 = HunterSttNative.INSTANCE.getAvailable() && C3923er0.o.g(context);
                                        if (z8) {
                                            C0767Hj0.X = true;
                                            break;
                                        }
                                    }
                                    z4 = true;
                                    if (z4) {
                                        z3 = true;
                                        Boolean bool26 = (Boolean) c0224Cd1.c(IW1.R);
                                        boolean booleanValue25 = bool26 == null ? bool26.booleanValue() : false;
                                        String str63 = (String) c0224Cd1.c(IW1.S);
                                        v41 = new V41(g, str2, str4, str6, str8, str10, str12, str14, str16, i17, booleanValue, str19, str20, str22, booleanValue2, intValue, booleanValue3, longValue, booleanValue4, intValue2, booleanValue5, booleanValue6, intValue3, booleanValue7, booleanValue8, booleanValue9, i18, l2, str23, str24, str25, str26, str27, str28, str30, str32, str34, booleanValue10, str36, str42, l3, str44, str46, l4, booleanValue12, l5, booleanValue13, str38, str40, booleanValue11, booleanValue14, booleanValue15, booleanValue16, str48, str50, str52, booleanValue17, str54, str56, booleanValue18, booleanValue19, str58, intValue4, booleanValue20, booleanValue21, booleanValue22, booleanValue23, booleanValue24, z3, booleanValue25, str63 != null ? "" : str63);
                                        gw1.R = 1;
                                        if (((InterfaceC1151Lb0) this.P).n(v41, gw1) == enumC7579tT6) {
                                            return enumC7579tT6;
                                        }
                                    }
                                }
                                z4 = false;
                                if (z4) {
                                }
                            }
                            z3 = false;
                            Boolean bool262 = (Boolean) c0224Cd1.c(IW1.R);
                            if (bool262 == null) {
                            }
                            String str632 = (String) c0224Cd1.c(IW1.S);
                            v41 = new V41(g, str2, str4, str6, str8, str10, str12, str14, str16, i17, booleanValue, str19, str20, str22, booleanValue2, intValue, booleanValue3, longValue, booleanValue4, intValue2, booleanValue5, booleanValue6, intValue3, booleanValue7, booleanValue8, booleanValue9, i18, l2, str23, str24, str25, str26, str27, str28, str30, str32, str34, booleanValue10, str36, str42, l3, str44, str46, l4, booleanValue12, l5, booleanValue13, str38, str40, booleanValue11, booleanValue14, booleanValue15, booleanValue16, str48, str50, str52, booleanValue17, str54, str56, booleanValue18, booleanValue19, str58, intValue4, booleanValue20, booleanValue21, booleanValue22, booleanValue23, booleanValue24, z3, booleanValue25, str632 != null ? "" : str632);
                            gw1.R = 1;
                            if (((InterfaceC1151Lb0) this.P).n(v41, gw1) == enumC7579tT6) {
                            }
                        } else {
                            if (i7 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            LX2.c(obj8);
                        }
                        return C0589Fq2.a;
                    }
                }
                gw1 = new GW1(this, cs);
                Object obj82 = gw1.Q;
                EnumC7579tT enumC7579tT62 = EnumC7579tT.N;
                i7 = gw1.R;
                if (i7 != 0) {
                }
                return C0589Fq2.a;
            case 10:
                return a(((Number) obj4).intValue(), cs);
            case 11:
                InterfaceC1139Ky0 interfaceC1139Ky05 = (InterfaceC1139Ky0) obj4;
                boolean z9 = interfaceC1139Ky05 instanceof SB1;
                SG1 sg1 = (SG1) this.O;
                if (z9) {
                    sg1.N++;
                } else if (interfaceC1139Ky05 instanceof TB1) {
                    sg1.N--;
                } else if (interfaceC1139Ky05 instanceof RB1) {
                    sg1.N--;
                }
                boolean z10 = sg1.N > 0;
                C2024Tl2 c2024Tl2 = (C2024Tl2) this.P;
                if (c2024Tl2.c0 != z10) {
                    c2024Tl2.c0 = z10;
                    KY2.g(c2024Tl2);
                }
                return C0589Fq2.a;
            default:
                ((InterfaceC6396oj1) this.O).b((C5777mF2) this.P, (NQ) obj4);
                return C0589Fq2.a;
        }
    }

    public /* synthetic */ C3112bc0(InterfaceC1151Lb0 interfaceC1151Lb0, Object obj, int i) {
        this.N = i;
        this.P = interfaceC1151Lb0;
        this.O = obj;
    }
}
