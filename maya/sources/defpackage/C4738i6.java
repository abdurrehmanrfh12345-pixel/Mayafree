package defpackage;

/* renamed from: i6, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4738i6 implements InterfaceC1151Lb0 {
    public final /* synthetic */ int N;
    public final /* synthetic */ InterfaceC1151Lb0 O;

    public /* synthetic */ C4738i6(InterfaceC1151Lb0 interfaceC1151Lb0, int i) {
        this.N = i;
        this.O = interfaceC1151Lb0;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0423  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x046c  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x047a  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x04b0  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x04be  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x04fa  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0508  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x053e  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x054c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x05ac  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x05ba  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x05f6  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x0604  */
    /* JADX WARN: Removed duplicated region for block: B:400:0x0640  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x064e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0163  */
    @Override // defpackage.InterfaceC1151Lb0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object n(Object obj, CS cs) {
        C4487h6 c4487h6;
        int i;
        C7003rA c7003rA;
        int i2;
        C8519xE c8519xE;
        int i3;
        TU tu;
        int i4;
        C1630Pr0 c1630Pr0;
        int i5;
        C8806yN0 c8806yN0;
        int i6;
        C8084vU0 c8084vU0;
        int i7;
        C8334wU0 c8334wU0;
        int i8;
        C2833aV0 c2833aV0;
        int i9;
        O11 o11;
        int i10;
        NG1 ng1;
        int i11;
        C3335cV1 c3335cV1;
        int i12;
        C3836eV1 c3836eV1;
        int i13;
        C4087fV1 c4087fV1;
        int i14;
        C4338gV1 c4338gV1;
        int i15;
        C4589hV1 c4589hV1;
        int i16;
        C4840iV1 c4840iV1;
        int i17;
        V32 v32;
        int i18;
        C8948yw2 c8948yw2;
        int i19;
        C7280sG2 c7280sG2;
        int i20;
        switch (this.N) {
            case 0:
                if (cs instanceof C4487h6) {
                    c4487h6 = (C4487h6) cs;
                    int i21 = c4487h6.R;
                    if ((i21 & Integer.MIN_VALUE) != 0) {
                        c4487h6.R = i21 - Integer.MIN_VALUE;
                        Object obj2 = c4487h6.Q;
                        EnumC7579tT enumC7579tT = EnumC7579tT.N;
                        i = c4487h6.R;
                        if (i != 0) {
                            LX2.c(obj2);
                            String str = ((V41) obj).b0;
                            c4487h6.R = 1;
                            if (this.O.n(str, c4487h6) == enumC7579tT) {
                                return enumC7579tT;
                            }
                        } else {
                            if (i != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            LX2.c(obj2);
                        }
                        return C0589Fq2.a;
                    }
                }
                c4487h6 = new C4487h6(this, cs);
                Object obj22 = c4487h6.Q;
                EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
                i = c4487h6.R;
                if (i != 0) {
                }
                return C0589Fq2.a;
            case 1:
                if (cs instanceof C7003rA) {
                    c7003rA = (C7003rA) cs;
                    int i22 = c7003rA.R;
                    if ((i22 & Integer.MIN_VALUE) != 0) {
                        c7003rA.R = i22 - Integer.MIN_VALUE;
                        Object obj3 = c7003rA.Q;
                        EnumC7579tT enumC7579tT3 = EnumC7579tT.N;
                        i2 = c7003rA.R;
                        if (i2 != 0) {
                            LX2.c(obj3);
                            C5756mA1 c5756mA1 = ((C0308Cy1) obj).a;
                            String str2 = c5756mA1 != null ? c5756mA1.a : null;
                            c7003rA.R = 1;
                            if (this.O.n(str2, c7003rA) == enumC7579tT3) {
                                return enumC7579tT3;
                            }
                        } else {
                            if (i2 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            LX2.c(obj3);
                        }
                        return C0589Fq2.a;
                    }
                }
                c7003rA = new C7003rA(this, cs);
                Object obj32 = c7003rA.Q;
                EnumC7579tT enumC7579tT32 = EnumC7579tT.N;
                i2 = c7003rA.R;
                if (i2 != 0) {
                }
                return C0589Fq2.a;
            case 2:
                if (cs instanceof C8519xE) {
                    c8519xE = (C8519xE) cs;
                    int i23 = c8519xE.R;
                    if ((i23 & Integer.MIN_VALUE) != 0) {
                        c8519xE.R = i23 - Integer.MIN_VALUE;
                        Object obj4 = c8519xE.Q;
                        EnumC7579tT enumC7579tT4 = EnumC7579tT.N;
                        i3 = c8519xE.R;
                        if (i3 != 0) {
                            LX2.c(obj4);
                            C5756mA1 c5756mA12 = ((C0308Cy1) obj).a;
                            String str3 = c5756mA12 != null ? c5756mA12.a : null;
                            c8519xE.R = 1;
                            if (this.O.n(str3, c8519xE) == enumC7579tT4) {
                                return enumC7579tT4;
                            }
                        } else {
                            if (i3 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            LX2.c(obj4);
                        }
                        return C0589Fq2.a;
                    }
                }
                c8519xE = new C8519xE(this, cs);
                Object obj42 = c8519xE.Q;
                EnumC7579tT enumC7579tT42 = EnumC7579tT.N;
                i3 = c8519xE.R;
                if (i3 != 0) {
                }
                return C0589Fq2.a;
            case 3:
                if (cs instanceof TU) {
                    tu = (TU) cs;
                    int i24 = tu.R;
                    if ((i24 & Integer.MIN_VALUE) != 0) {
                        tu.R = i24 - Integer.MIN_VALUE;
                        Object obj5 = tu.Q;
                        EnumC7579tT enumC7579tT5 = EnumC7579tT.N;
                        i4 = tu.R;
                        if (i4 != 0) {
                            LX2.c(obj5);
                            I92 i92 = (I92) obj;
                            if (i92 instanceof IE1) {
                                throw ((IE1) i92).b;
                            }
                            if (!(i92 instanceof AU)) {
                                if (i92 instanceof C2602Za0 ? true : i92 instanceof C8424wq2) {
                                    throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542".toString());
                                }
                                throw new RuntimeException();
                            }
                            Object obj6 = ((AU) i92).b;
                            tu.R = 1;
                            if (this.O.n(obj6, tu) == enumC7579tT5) {
                                return enumC7579tT5;
                            }
                        } else {
                            if (i4 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            LX2.c(obj5);
                        }
                        return C0589Fq2.a;
                    }
                }
                tu = new TU(this, cs);
                Object obj52 = tu.Q;
                EnumC7579tT enumC7579tT52 = EnumC7579tT.N;
                i4 = tu.R;
                if (i4 != 0) {
                }
                return C0589Fq2.a;
            case 4:
                if (cs instanceof C1630Pr0) {
                    c1630Pr0 = (C1630Pr0) cs;
                    int i25 = c1630Pr0.R;
                    if ((i25 & Integer.MIN_VALUE) != 0) {
                        c1630Pr0.R = i25 - Integer.MIN_VALUE;
                        Object obj7 = c1630Pr0.Q;
                        EnumC7579tT enumC7579tT6 = EnumC7579tT.N;
                        i5 = c1630Pr0.R;
                        if (i5 != 0) {
                            LX2.c(obj7);
                            String str4 = ((V41) obj).b0;
                            c1630Pr0.R = 1;
                            if (this.O.n(str4, c1630Pr0) == enumC7579tT6) {
                                return enumC7579tT6;
                            }
                        } else {
                            if (i5 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            LX2.c(obj7);
                        }
                        return C0589Fq2.a;
                    }
                }
                c1630Pr0 = new C1630Pr0(this, cs);
                Object obj72 = c1630Pr0.Q;
                EnumC7579tT enumC7579tT62 = EnumC7579tT.N;
                i5 = c1630Pr0.R;
                if (i5 != 0) {
                }
                return C0589Fq2.a;
            case 5:
                if (cs instanceof C8806yN0) {
                    c8806yN0 = (C8806yN0) cs;
                    int i26 = c8806yN0.R;
                    if ((i26 & Integer.MIN_VALUE) != 0) {
                        c8806yN0.R = i26 - Integer.MIN_VALUE;
                        Object obj8 = c8806yN0.Q;
                        EnumC7579tT enumC7579tT7 = EnumC7579tT.N;
                        i6 = c8806yN0.R;
                        if (i6 != 0) {
                            LX2.c(obj8);
                            C5756mA1 c5756mA13 = ((C0308Cy1) obj).a;
                            String str5 = c5756mA13 != null ? c5756mA13.a : null;
                            c8806yN0.R = 1;
                            if (this.O.n(str5, c8806yN0) == enumC7579tT7) {
                                return enumC7579tT7;
                            }
                        } else {
                            if (i6 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            LX2.c(obj8);
                        }
                        return C0589Fq2.a;
                    }
                }
                c8806yN0 = new C8806yN0(this, cs);
                Object obj82 = c8806yN0.Q;
                EnumC7579tT enumC7579tT72 = EnumC7579tT.N;
                i6 = c8806yN0.R;
                if (i6 != 0) {
                }
                return C0589Fq2.a;
            case 6:
                if (cs instanceof C8084vU0) {
                    c8084vU0 = (C8084vU0) cs;
                    int i27 = c8084vU0.R;
                    if ((i27 & Integer.MIN_VALUE) != 0) {
                        c8084vU0.R = i27 - Integer.MIN_VALUE;
                        Object obj9 = c8084vU0.Q;
                        EnumC7579tT enumC7579tT8 = EnumC7579tT.N;
                        i7 = c8084vU0.R;
                        if (i7 != 0) {
                            LX2.c(obj9);
                            String str6 = ((V41) obj).V;
                            c8084vU0.R = 1;
                            if (this.O.n(str6, c8084vU0) == enumC7579tT8) {
                                return enumC7579tT8;
                            }
                        } else {
                            if (i7 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            LX2.c(obj9);
                        }
                        return C0589Fq2.a;
                    }
                }
                c8084vU0 = new C8084vU0(this, cs);
                Object obj92 = c8084vU0.Q;
                EnumC7579tT enumC7579tT82 = EnumC7579tT.N;
                i7 = c8084vU0.R;
                if (i7 != 0) {
                }
                return C0589Fq2.a;
            case 7:
                if (cs instanceof C8334wU0) {
                    c8334wU0 = (C8334wU0) cs;
                    int i28 = c8334wU0.R;
                    if ((i28 & Integer.MIN_VALUE) != 0) {
                        c8334wU0.R = i28 - Integer.MIN_VALUE;
                        Object obj10 = c8334wU0.Q;
                        EnumC7579tT enumC7579tT9 = EnumC7579tT.N;
                        i8 = c8334wU0.R;
                        if (i8 != 0) {
                            LX2.c(obj10);
                            V41 v41 = (V41) obj;
                            C0795Hq0 b = AbstractC6087nU2.b(v41.P, v41.Q, new Integer(v41.R), Boolean.valueOf(v41.S));
                            c8334wU0.R = 1;
                            if (this.O.n(b, c8334wU0) == enumC7579tT9) {
                                return enumC7579tT9;
                            }
                        } else {
                            if (i8 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            LX2.c(obj10);
                        }
                        return C0589Fq2.a;
                    }
                }
                c8334wU0 = new C8334wU0(this, cs);
                Object obj102 = c8334wU0.Q;
                EnumC7579tT enumC7579tT92 = EnumC7579tT.N;
                i8 = c8334wU0.R;
                if (i8 != 0) {
                }
                return C0589Fq2.a;
            case 8:
                if (cs instanceof C2833aV0) {
                    c2833aV0 = (C2833aV0) cs;
                    int i29 = c2833aV0.R;
                    if ((i29 & Integer.MIN_VALUE) != 0) {
                        c2833aV0.R = i29 - Integer.MIN_VALUE;
                        Object obj11 = c2833aV0.Q;
                        EnumC7579tT enumC7579tT10 = EnumC7579tT.N;
                        i9 = c2833aV0.R;
                        if (i9 != 0) {
                            LX2.c(obj11);
                            String str7 = ((V41) obj).n;
                            c2833aV0.R = 1;
                            if (this.O.n(str7, c2833aV0) == enumC7579tT10) {
                                return enumC7579tT10;
                            }
                        } else {
                            if (i9 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            LX2.c(obj11);
                        }
                        return C0589Fq2.a;
                    }
                }
                c2833aV0 = new C2833aV0(this, cs);
                Object obj112 = c2833aV0.Q;
                EnumC7579tT enumC7579tT102 = EnumC7579tT.N;
                i9 = c2833aV0.R;
                if (i9 != 0) {
                }
                return C0589Fq2.a;
            case 9:
                if (cs instanceof O11) {
                    o11 = (O11) cs;
                    int i30 = o11.R;
                    if ((i30 & Integer.MIN_VALUE) != 0) {
                        o11.R = i30 - Integer.MIN_VALUE;
                        Object obj12 = o11.Q;
                        EnumC7579tT enumC7579tT11 = EnumC7579tT.N;
                        i10 = o11.R;
                        if (i10 != 0) {
                            LX2.c(obj12);
                            if (((EnumC4787iI0) obj) == EnumC4787iI0.P) {
                                o11.R = 1;
                                if (this.O.n(obj, o11) == enumC7579tT11) {
                                    return enumC7579tT11;
                                }
                            }
                        } else {
                            if (i10 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            LX2.c(obj12);
                        }
                        return C0589Fq2.a;
                    }
                }
                o11 = new O11(this, cs);
                Object obj122 = o11.Q;
                EnumC7579tT enumC7579tT112 = EnumC7579tT.N;
                i10 = o11.R;
                if (i10 != 0) {
                }
                return C0589Fq2.a;
            case 10:
                if (cs instanceof NG1) {
                    ng1 = (NG1) cs;
                    int i31 = ng1.R;
                    if ((i31 & Integer.MIN_VALUE) != 0) {
                        ng1.R = i31 - Integer.MIN_VALUE;
                        Object obj13 = ng1.Q;
                        EnumC7579tT enumC7579tT12 = EnumC7579tT.N;
                        i11 = ng1.R;
                        if (i11 != 0) {
                            LX2.c(obj13);
                            Boolean valueOf = Boolean.valueOf(AbstractC1031Jx0.m((EnumC5732m41) obj));
                            ng1.R = 1;
                            if (this.O.n(valueOf, ng1) == enumC7579tT12) {
                                return enumC7579tT12;
                            }
                        } else {
                            if (i11 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            LX2.c(obj13);
                        }
                        return C0589Fq2.a;
                    }
                }
                ng1 = new NG1(this, cs);
                Object obj132 = ng1.Q;
                EnumC7579tT enumC7579tT122 = EnumC7579tT.N;
                i11 = ng1.R;
                if (i11 != 0) {
                }
                return C0589Fq2.a;
            case 11:
                if (cs instanceof C3335cV1) {
                    c3335cV1 = (C3335cV1) cs;
                    int i32 = c3335cV1.R;
                    if ((i32 & Integer.MIN_VALUE) != 0) {
                        c3335cV1.R = i32 - Integer.MIN_VALUE;
                        Object obj14 = c3335cV1.Q;
                        EnumC7579tT enumC7579tT13 = EnumC7579tT.N;
                        i12 = c3335cV1.R;
                        if (i12 != 0) {
                            LX2.c(obj14);
                            String str8 = (String) ((C0224Cd1) obj).c(IW1.w0);
                            if (str8 == null) {
                                str8 = "91";
                            }
                            c3335cV1.R = 1;
                            if (this.O.n(str8, c3335cV1) == enumC7579tT13) {
                                return enumC7579tT13;
                            }
                        } else {
                            if (i12 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            LX2.c(obj14);
                        }
                        return C0589Fq2.a;
                    }
                }
                c3335cV1 = new C3335cV1(this, cs);
                Object obj142 = c3335cV1.Q;
                EnumC7579tT enumC7579tT132 = EnumC7579tT.N;
                i12 = c3335cV1.R;
                if (i12 != 0) {
                }
                return C0589Fq2.a;
            case 12:
                if (cs instanceof C3836eV1) {
                    c3836eV1 = (C3836eV1) cs;
                    int i33 = c3836eV1.R;
                    if ((i33 & Integer.MIN_VALUE) != 0) {
                        c3836eV1.R = i33 - Integer.MIN_VALUE;
                        Object obj15 = c3836eV1.Q;
                        EnumC7579tT enumC7579tT14 = EnumC7579tT.N;
                        i13 = c3836eV1.R;
                        if (i13 != 0) {
                            LX2.c(obj15);
                            C0224Cd1 c0224Cd1 = (C0224Cd1) obj;
                            String str9 = (String) c0224Cd1.c(IW1.G0);
                            if (str9 == null) {
                                str9 = "";
                            }
                            Long l = (Long) c0224Cd1.c(IW1.H0);
                            C1727Qp1 c1727Qp1 = new C1727Qp1(str9, new Long(l != null ? l.longValue() : 0L));
                            c3836eV1.R = 1;
                            if (this.O.n(c1727Qp1, c3836eV1) == enumC7579tT14) {
                                return enumC7579tT14;
                            }
                        } else {
                            if (i13 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            LX2.c(obj15);
                        }
                        return C0589Fq2.a;
                    }
                }
                c3836eV1 = new C3836eV1(this, cs);
                Object obj152 = c3836eV1.Q;
                EnumC7579tT enumC7579tT142 = EnumC7579tT.N;
                i13 = c3836eV1.R;
                if (i13 != 0) {
                }
                return C0589Fq2.a;
            case TYPE_UINT32_VALUE:
                if (cs instanceof C4087fV1) {
                    c4087fV1 = (C4087fV1) cs;
                    int i34 = c4087fV1.R;
                    if ((i34 & Integer.MIN_VALUE) != 0) {
                        c4087fV1.R = i34 - Integer.MIN_VALUE;
                        Object obj16 = c4087fV1.Q;
                        EnumC7579tT enumC7579tT15 = EnumC7579tT.N;
                        i14 = c4087fV1.R;
                        if (i14 != 0) {
                            LX2.c(obj16);
                            String str10 = (String) ((C0224Cd1) obj).c(IW1.E0);
                            if (str10 == null) {
                                str10 = "";
                            }
                            c4087fV1.R = 1;
                            if (this.O.n(str10, c4087fV1) == enumC7579tT15) {
                                return enumC7579tT15;
                            }
                        } else {
                            if (i14 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            LX2.c(obj16);
                        }
                        return C0589Fq2.a;
                    }
                }
                c4087fV1 = new C4087fV1(this, cs);
                Object obj162 = c4087fV1.Q;
                EnumC7579tT enumC7579tT152 = EnumC7579tT.N;
                i14 = c4087fV1.R;
                if (i14 != 0) {
                }
                return C0589Fq2.a;
            case TYPE_ENUM_VALUE:
                if (cs instanceof C4338gV1) {
                    c4338gV1 = (C4338gV1) cs;
                    int i35 = c4338gV1.R;
                    if ((i35 & Integer.MIN_VALUE) != 0) {
                        c4338gV1.R = i35 - Integer.MIN_VALUE;
                        Object obj17 = c4338gV1.Q;
                        EnumC7579tT enumC7579tT16 = EnumC7579tT.N;
                        i15 = c4338gV1.R;
                        if (i15 != 0) {
                            LX2.c(obj17);
                            C0224Cd1 c0224Cd12 = (C0224Cd1) obj;
                            String str11 = (String) c0224Cd12.c(IW1.L0);
                            if (str11 == null) {
                                str11 = "";
                            }
                            Long l2 = (Long) c0224Cd12.c(IW1.M0);
                            C1727Qp1 c1727Qp12 = new C1727Qp1(str11, new Long(l2 != null ? l2.longValue() : 0L));
                            c4338gV1.R = 1;
                            if (this.O.n(c1727Qp12, c4338gV1) == enumC7579tT16) {
                                return enumC7579tT16;
                            }
                        } else {
                            if (i15 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            LX2.c(obj17);
                        }
                        return C0589Fq2.a;
                    }
                }
                c4338gV1 = new C4338gV1(this, cs);
                Object obj172 = c4338gV1.Q;
                EnumC7579tT enumC7579tT162 = EnumC7579tT.N;
                i15 = c4338gV1.R;
                if (i15 != 0) {
                }
                return C0589Fq2.a;
            case 15:
                if (cs instanceof C4589hV1) {
                    c4589hV1 = (C4589hV1) cs;
                    int i36 = c4589hV1.R;
                    if ((i36 & Integer.MIN_VALUE) != 0) {
                        c4589hV1.R = i36 - Integer.MIN_VALUE;
                        Object obj18 = c4589hV1.Q;
                        EnumC7579tT enumC7579tT17 = EnumC7579tT.N;
                        i16 = c4589hV1.R;
                        if (i16 != 0) {
                            LX2.c(obj18);
                            C0224Cd1 c0224Cd13 = (C0224Cd1) obj;
                            String str12 = (String) c0224Cd13.c(IW1.I0);
                            if (str12 == null) {
                                str12 = "";
                            }
                            Long l3 = (Long) c0224Cd13.c(IW1.J0);
                            Long l4 = new Long(l3 != null ? l3.longValue() : 0L);
                            Long l5 = (Long) c0224Cd13.c(IW1.K0);
                            C7420sp2 c7420sp2 = new C7420sp2(str12, l4, new Long(l5 != null ? l5.longValue() : 0L));
                            c4589hV1.R = 1;
                            if (this.O.n(c7420sp2, c4589hV1) == enumC7579tT17) {
                                return enumC7579tT17;
                            }
                        } else {
                            if (i16 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            LX2.c(obj18);
                        }
                        return C0589Fq2.a;
                    }
                }
                c4589hV1 = new C4589hV1(this, cs);
                Object obj182 = c4589hV1.Q;
                EnumC7579tT enumC7579tT172 = EnumC7579tT.N;
                i16 = c4589hV1.R;
                if (i16 != 0) {
                }
                return C0589Fq2.a;
            case 16:
                if (cs instanceof C4840iV1) {
                    c4840iV1 = (C4840iV1) cs;
                    int i37 = c4840iV1.R;
                    if ((i37 & Integer.MIN_VALUE) != 0) {
                        c4840iV1.R = i37 - Integer.MIN_VALUE;
                        Object obj19 = c4840iV1.Q;
                        EnumC7579tT enumC7579tT18 = EnumC7579tT.N;
                        i17 = c4840iV1.R;
                        if (i17 != 0) {
                            LX2.c(obj19);
                            Integer num = (Integer) ((C0224Cd1) obj).c(IW1.q);
                            Integer num2 = new Integer(num != null ? num.intValue() : 0);
                            c4840iV1.R = 1;
                            if (this.O.n(num2, c4840iV1) == enumC7579tT18) {
                                return enumC7579tT18;
                            }
                        } else {
                            if (i17 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            LX2.c(obj19);
                        }
                        return C0589Fq2.a;
                    }
                }
                c4840iV1 = new C4840iV1(this, cs);
                Object obj192 = c4840iV1.Q;
                EnumC7579tT enumC7579tT182 = EnumC7579tT.N;
                i17 = c4840iV1.R;
                if (i17 != 0) {
                }
                return C0589Fq2.a;
            case TYPE_SINT32_VALUE:
                if (cs instanceof V32) {
                    v32 = (V32) cs;
                    int i38 = v32.R;
                    if ((i38 & Integer.MIN_VALUE) != 0) {
                        v32.R = i38 - Integer.MIN_VALUE;
                        Object obj20 = v32.Q;
                        EnumC7579tT enumC7579tT19 = EnumC7579tT.N;
                        i18 = v32.R;
                        if (i18 != 0) {
                            LX2.c(obj20);
                            C5756mA1 c5756mA14 = ((C0308Cy1) obj).a;
                            String str13 = c5756mA14 != null ? c5756mA14.a : null;
                            v32.R = 1;
                            if (this.O.n(str13, v32) == enumC7579tT19) {
                                return enumC7579tT19;
                            }
                        } else {
                            if (i18 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            LX2.c(obj20);
                        }
                        return C0589Fq2.a;
                    }
                }
                v32 = new V32(this, cs);
                Object obj202 = v32.Q;
                EnumC7579tT enumC7579tT192 = EnumC7579tT.N;
                i18 = v32.R;
                if (i18 != 0) {
                }
                return C0589Fq2.a;
            case TYPE_SINT64_VALUE:
                if (cs instanceof C8948yw2) {
                    c8948yw2 = (C8948yw2) cs;
                    int i39 = c8948yw2.R;
                    if ((i39 & Integer.MIN_VALUE) != 0) {
                        c8948yw2.R = i39 - Integer.MIN_VALUE;
                        Object obj21 = c8948yw2.Q;
                        EnumC7579tT enumC7579tT20 = EnumC7579tT.N;
                        i19 = c8948yw2.R;
                        if (i19 != 0) {
                            LX2.c(obj21);
                            String str14 = ((V41) obj).b0;
                            c8948yw2.R = 1;
                            if (this.O.n(str14, c8948yw2) == enumC7579tT20) {
                                return enumC7579tT20;
                            }
                        } else {
                            if (i19 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            LX2.c(obj21);
                        }
                        return C0589Fq2.a;
                    }
                }
                c8948yw2 = new C8948yw2(this, cs);
                Object obj212 = c8948yw2.Q;
                EnumC7579tT enumC7579tT202 = EnumC7579tT.N;
                i19 = c8948yw2.R;
                if (i19 != 0) {
                }
                return C0589Fq2.a;
            default:
                if (cs instanceof C7280sG2) {
                    c7280sG2 = (C7280sG2) cs;
                    int i40 = c7280sG2.R;
                    if ((i40 & Integer.MIN_VALUE) != 0) {
                        c7280sG2.R = i40 - Integer.MIN_VALUE;
                        Object obj23 = c7280sG2.Q;
                        EnumC7579tT enumC7579tT21 = EnumC7579tT.N;
                        i20 = c7280sG2.R;
                        if (i20 != 0) {
                            LX2.c(obj23);
                            Boolean valueOf2 = Boolean.valueOf(AbstractC1031Jx0.m((EnumC5732m41) obj));
                            c7280sG2.R = 1;
                            if (this.O.n(valueOf2, c7280sG2) == enumC7579tT21) {
                                return enumC7579tT21;
                            }
                        } else {
                            if (i20 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            LX2.c(obj23);
                        }
                        return C0589Fq2.a;
                    }
                }
                c7280sG2 = new C7280sG2(this, cs);
                Object obj232 = c7280sG2.Q;
                EnumC7579tT enumC7579tT212 = EnumC7579tT.N;
                i20 = c7280sG2.R;
                if (i20 != 0) {
                }
                return C0589Fq2.a;
        }
    }
}
