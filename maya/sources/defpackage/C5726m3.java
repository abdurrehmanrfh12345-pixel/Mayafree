package defpackage;

import com.getmaya.android.ui.browser.BrowserActivity;
import com.google.crypto.tink.subtle.Base64;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* renamed from: m3, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5726m3 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ InterfaceC1367Nd1 P;
    public final /* synthetic */ InterfaceC1367Nd1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5726m3(InterfaceC1367Nd1 interfaceC1367Nd1, InterfaceC1367Nd1 interfaceC1367Nd12, int i) {
        super(1);
        this.O = i;
        this.P = interfaceC1367Nd1;
        this.Q = interfaceC1367Nd12;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        int i = 0;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        InterfaceC1367Nd1 interfaceC1367Nd1 = this.Q;
        InterfaceC1367Nd1 interfaceC1367Nd12 = this.P;
        switch (this.O) {
            case 0:
                String str = (String) obj;
                StringBuilder sb = new StringBuilder();
                int length = str.length();
                while (i < length) {
                    char charAt = str.charAt(i);
                    if (Character.isDigit(charAt)) {
                        sb.append(charAt);
                    }
                    i++;
                }
                interfaceC1367Nd12.setValue(AbstractC1564Pa2.p0(4, sb.toString()));
                interfaceC1367Nd1.setValue("");
                return c0589Fq2;
            case 1:
                interfaceC1367Nd12.setValue(AbstractC1564Pa2.p0(32, (String) obj));
                interfaceC1367Nd1.setValue(null);
                return c0589Fq2;
            case 2:
                Set set = BrowserActivity.p0;
                interfaceC1367Nd12.setValue((String) obj);
                interfaceC1367Nd1.setValue(Boolean.FALSE);
                return c0589Fq2;
            case 3:
                interfaceC1367Nd12.setValue(Float.valueOf(((Number) obj).floatValue()));
                interfaceC1367Nd1.setValue(Boolean.FALSE);
                return c0589Fq2;
            case 4:
                GD0 gd0 = (GD0) obj;
                interfaceC1367Nd12.setValue(Float.valueOf(C7891ui1.f(gd0.g(0L))));
                interfaceC1367Nd1.setValue(Integer.valueOf((int) (gd0.V() & 4294967295L)));
                return c0589Fq2;
            case 5:
                interfaceC1367Nd12.setValue(((String) obj).toUpperCase(Locale.ROOT));
                interfaceC1367Nd1.setValue("");
                return c0589Fq2;
            case 6:
                interfaceC1367Nd12.setValue((String) obj);
                interfaceC1367Nd1.setValue(null);
                return c0589Fq2;
            case 7:
                interfaceC1367Nd12.setValue((String) obj);
                interfaceC1367Nd1.setValue(null);
                return c0589Fq2;
            case 8:
                interfaceC1367Nd12.setValue((String) obj);
                interfaceC1367Nd1.setValue(null);
                return c0589Fq2;
            case 9:
                interfaceC1367Nd12.setValue((String) obj);
                interfaceC1367Nd1.setValue(null);
                return c0589Fq2;
            case 10:
                interfaceC1367Nd12.setValue((String) obj);
                interfaceC1367Nd1.setValue(null);
                return c0589Fq2;
            case 11:
                interfaceC1367Nd12.setValue((String) obj);
                interfaceC1367Nd1.setValue(null);
                return c0589Fq2;
            case 12:
                String str2 = (String) obj;
                StringBuilder sb2 = new StringBuilder();
                int length2 = str2.length();
                while (i < length2) {
                    char charAt2 = str2.charAt(i);
                    if (Character.digit(charAt2, 10) >= 0) {
                        sb2.append(charAt2);
                    }
                    i++;
                }
                interfaceC1367Nd12.setValue(AbstractC1564Pa2.p0(16, sb2.toString()));
                interfaceC1367Nd1.setValue(null);
                return c0589Fq2;
            case TYPE_UINT32_VALUE:
                interfaceC1367Nd12.setValue((String) obj);
                interfaceC1367Nd1.setValue(Boolean.FALSE);
                return c0589Fq2;
            case TYPE_ENUM_VALUE:
                interfaceC1367Nd12.setValue((String) obj);
                interfaceC1367Nd1.setValue(Boolean.FALSE);
                return c0589Fq2;
            case 15:
                interfaceC1367Nd12.setValue((String) obj);
                interfaceC1367Nd1.setValue(Boolean.FALSE);
                return c0589Fq2;
            case 16:
                interfaceC1367Nd12.setValue((String) obj);
                interfaceC1367Nd1.setValue(Boolean.FALSE);
                return c0589Fq2;
            case TYPE_SINT32_VALUE:
                interfaceC1367Nd12.setValue((String) obj);
                interfaceC1367Nd1.setValue(Boolean.FALSE);
                return c0589Fq2;
            case TYPE_SINT64_VALUE:
                interfaceC1367Nd12.setValue((String) obj);
                interfaceC1367Nd1.setValue(Boolean.FALSE);
                return c0589Fq2;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                interfaceC1367Nd12.setValue((String) obj);
                interfaceC1367Nd1.setValue(Boolean.FALSE);
                return c0589Fq2;
            default:
                C1851Ru1 c1851Ru1 = (C1851Ru1) SK.M((List) obj);
                if (c1851Ru1 != null) {
                    if (AbstractC2396Xa2.p((String) interfaceC1367Nd12.getValue())) {
                        interfaceC1367Nd12.setValue(c1851Ru1.a);
                    }
                    interfaceC1367Nd1.setValue(c1851Ru1.b);
                }
                return c0589Fq2;
        }
    }
}
