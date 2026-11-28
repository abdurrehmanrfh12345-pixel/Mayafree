package defpackage;

/* loaded from: classes.dex */
public final class F3 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC7329sT P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;
    public final /* synthetic */ IW1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ F3(int i, AS as, InterfaceC1367Nd1 interfaceC1367Nd1, IW1 iw1) {
        super(1);
        this.O = i;
        this.P = as;
        this.Q = interfaceC1367Nd1;
        this.R = iw1;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                int intValue = ((Number) obj).intValue();
                this.Q.setValue(Integer.valueOf(intValue));
                KX2.d(this.P, null, 0, new E3(this.R, intValue, null), 3);
                return C0589Fq2.a;
            case 1:
                String str = (String) obj;
                this.Q.setValue(str);
                KX2.d(this.P, null, 0, new J3(this.R, str, null), 3);
                return C0589Fq2.a;
            case 2:
                int intValue2 = ((Number) obj).intValue();
                this.Q.setValue(Integer.valueOf(intValue2));
                KX2.d(this.P, null, 0, new M3(this.R, intValue2, null), 3);
                return C0589Fq2.a;
            case 3:
                Boolean bool = (Boolean) obj;
                boolean booleanValue = bool.booleanValue();
                this.Q.setValue(bool);
                KX2.d(this.P, null, 0, new N3(this.R, booleanValue, null), 3);
                return C0589Fq2.a;
            case 4:
                EnumC0576Fn1 enumC0576Fn1 = (EnumC0576Fn1) obj;
                this.Q.setValue(enumC0576Fn1);
                KX2.d(this.P, null, 0, new T3(this.R, enumC0576Fn1, null), 3);
                return C0589Fq2.a;
            case 5:
                EnumC0587Fq0 enumC0587Fq0 = (EnumC0587Fq0) obj;
                InterfaceC1367Nd1 interfaceC1367Nd1 = this.Q;
                interfaceC1367Nd1.setValue(C0795Hq0.a((C0795Hq0) interfaceC1367Nd1.getValue(), enumC0587Fq0, null, 0, false, 14));
                KX2.d(this.P, null, 0, new U3(this.R, enumC0587Fq0, null), 3);
                return C0589Fq2.a;
            case 6:
                EnumC0587Fq0 enumC0587Fq02 = (EnumC0587Fq0) obj;
                InterfaceC1367Nd1 interfaceC1367Nd12 = this.Q;
                interfaceC1367Nd12.setValue(C0795Hq0.a((C0795Hq0) interfaceC1367Nd12.getValue(), null, enumC0587Fq02, 0, false, 13));
                KX2.d(this.P, null, 0, new V3(this.R, enumC0587Fq02, null), 3);
                return C0589Fq2.a;
            case 7:
                int intValue3 = ((Number) obj).intValue();
                InterfaceC1367Nd1 interfaceC1367Nd13 = this.Q;
                if (intValue3 != ((C0795Hq0) interfaceC1367Nd13.getValue()).c) {
                    interfaceC1367Nd13.setValue(C0795Hq0.a((C0795Hq0) interfaceC1367Nd13.getValue(), null, null, intValue3, false, 11));
                    KX2.d(this.P, null, 0, new W3(this.R, intValue3, null), 3);
                }
                return C0589Fq2.a;
            case 8:
                boolean booleanValue2 = ((Boolean) obj).booleanValue();
                InterfaceC1367Nd1 interfaceC1367Nd14 = this.Q;
                interfaceC1367Nd14.setValue(C0795Hq0.a((C0795Hq0) interfaceC1367Nd14.getValue(), null, null, 0, booleanValue2, 7));
                KX2.d(this.P, null, 0, new X3(this.R, booleanValue2, null), 3);
                return C0589Fq2.a;
            case 9:
                EnumC1719Qn1 enumC1719Qn1 = (EnumC1719Qn1) obj;
                this.Q.setValue(enumC1719Qn1);
                KX2.d(this.P, null, 0, new Y3(this.R, enumC1719Qn1, null), 3);
                return C0589Fq2.a;
            case 10:
                String str2 = (String) obj;
                this.Q.setValue(str2);
                KX2.d(this.P, null, 0, new C2724a4(this.R, str2, null), 3);
                return C0589Fq2.a;
            case 11:
                String str3 = (String) obj;
                this.Q.setValue(str3);
                KX2.d(this.P, null, 0, new P4(this.R, str3, null), 3);
                return C0589Fq2.a;
            case 12:
                Boolean bool2 = (Boolean) obj;
                boolean booleanValue3 = bool2.booleanValue();
                this.Q.setValue(bool2);
                KX2.d(this.P, null, 0, new C2545Ym(this.R, booleanValue3, null), 3);
                return C0589Fq2.a;
            case TYPE_UINT32_VALUE:
                String str4 = (String) obj;
                this.Q.setValue(str4);
                KX2.d(this.P, null, 0, new C3343cX1(this.R, str4, null), 3);
                return C0589Fq2.a;
            case TYPE_ENUM_VALUE:
                String str5 = (String) obj;
                this.Q.setValue(str5);
                KX2.d(this.P, null, 0, new C3594dX1(this.R, str5, null), 3);
                return C0589Fq2.a;
            case 15:
                Boolean bool3 = (Boolean) obj;
                boolean booleanValue4 = bool3.booleanValue();
                this.Q.setValue(bool3);
                KX2.d(this.P, null, 0, new C3844eX1(this.R, booleanValue4, null), 3);
                return C0589Fq2.a;
            case 16:
                String str6 = (String) obj;
                this.Q.setValue(str6);
                KX2.d(this.P, null, 0, new C4346gX1(this.R, str6, null), 3);
                return C0589Fq2.a;
            case TYPE_SINT32_VALUE:
                String str7 = (String) obj;
                this.Q.setValue(str7);
                KX2.d(this.P, null, 0, new C7347sX1(this.R, str7, null), 3);
                return C0589Fq2.a;
            case TYPE_SINT64_VALUE:
                String str8 = (String) obj;
                this.Q.setValue(str8);
                KX2.d(this.P, null, 0, new C7847uX1(this.R, str8, null), 3);
                return C0589Fq2.a;
            default:
                String str9 = (String) obj;
                this.Q.setValue(str9);
                KX2.d(this.P, null, 0, new C8847yX1(this.R, str9, null), 3);
                return C0589Fq2.a;
        }
    }
}
