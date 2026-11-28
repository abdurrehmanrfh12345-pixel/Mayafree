package defpackage;

import com.google.crypto.tink.subtle.Base64;
import java.util.ArrayList;

/* renamed from: m42, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5733m42 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC1367Nd1 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5733m42(InterfaceC1367Nd1 interfaceC1367Nd1, int i) {
        super(1);
        this.O = i;
        this.P = interfaceC1367Nd1;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        switch (this.O) {
            case 0:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                this.P.setValue(bool);
                return C0589Fq2.a;
            case 1:
                Boolean bool2 = (Boolean) obj;
                bool2.booleanValue();
                this.P.setValue(bool2);
                return C0589Fq2.a;
            case 2:
                this.P.setValue((String) obj);
                return C0589Fq2.a;
            case 3:
                this.P.setValue((String) obj);
                return C0589Fq2.a;
            case 4:
                this.P.setValue((String) obj);
                return C0589Fq2.a;
            case 5:
                String str = (String) obj;
                StringBuilder sb = new StringBuilder();
                int length = str.length();
                for (int i = 0; i < length; i++) {
                    char charAt = str.charAt(i);
                    if (Character.isDigit(charAt)) {
                        sb.append(charAt);
                    }
                }
                this.P.setValue(AbstractC1564Pa2.p0(2, sb.toString()));
                return C0589Fq2.a;
            case 6:
                Boolean bool3 = (Boolean) obj;
                bool3.booleanValue();
                this.P.setValue(bool3);
                return C0589Fq2.a;
            case 7:
                Boolean bool4 = (Boolean) obj;
                bool4.booleanValue();
                this.P.setValue(bool4);
                return C0589Fq2.a;
            case 8:
                Boolean bool5 = (Boolean) obj;
                bool5.booleanValue();
                this.P.setValue(bool5);
                return C0589Fq2.a;
            case 9:
                Boolean bool6 = (Boolean) obj;
                bool6.booleanValue();
                this.P.setValue(bool6);
                return C0589Fq2.a;
            case 10:
                Boolean bool7 = (Boolean) obj;
                bool7.booleanValue();
                this.P.setValue(bool7);
                return C0589Fq2.a;
            case 11:
                this.P.setValue((String) obj);
                return C0589Fq2.a;
            case 12:
                this.P.setValue((String) obj);
                return C0589Fq2.a;
            case TYPE_UINT32_VALUE:
                this.P.setValue((String) obj);
                return C0589Fq2.a;
            case TYPE_ENUM_VALUE:
                this.P.setValue((String) obj);
                return C0589Fq2.a;
            case 15:
                ArrayList arrayList = AbstractC1444Nw2.a;
                this.P.setValue((String) obj);
                return C0589Fq2.a;
            case 16:
                this.P.setValue((String) obj);
                return C0589Fq2.a;
            case TYPE_SINT32_VALUE:
                Boolean bool8 = (Boolean) obj;
                if (bool8.booleanValue()) {
                    C2172Uw2 c2172Uw2 = C2172Uw2.a;
                    C2172Uw2.p();
                    C2172Uw2.o = true;
                    C2172Uw2.A = 0L;
                    C2172Uw2.B = 0;
                    C2172Uw2.h();
                    C2172Uw2.y = 0L;
                    C2172Uw2.O = false;
                    C2172Uw2.T();
                } else {
                    C2172Uw2 c2172Uw22 = C2172Uw2.a;
                    C2172Uw2.l();
                }
                this.P.setValue(bool8);
                return C0589Fq2.a;
            case TYPE_SINT64_VALUE:
                this.P.setValue(Float.valueOf(((Number) obj).floatValue()));
                return C0589Fq2.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                this.P.setValue((String) obj);
                return C0589Fq2.a;
            case 20:
                this.P.setValue((String) obj);
                return C0589Fq2.a;
            case 21:
                this.P.setValue(AbstractC1564Pa2.p0(1500, (String) obj));
                return C0589Fq2.a;
            case 22:
                this.P.setValue((String) obj);
                return C0589Fq2.a;
            case 23:
                this.P.setValue((String) obj);
                return C0589Fq2.a;
            default:
                this.P.setValue((String) obj);
                return C0589Fq2.a;
        }
    }
}
