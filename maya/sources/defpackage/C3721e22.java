package defpackage;

import android.content.Context;
import android.net.nsd.NsdServiceInfo;
import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.net.InetAddress;
import java.util.List;

/* renamed from: e22, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3721e22 extends AbstractC5016jD0 implements InterfaceC0543Ff0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ Object P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3721e22(Object obj, Object obj2, Object obj3, int i) {
        super(1);
        this.O = i;
        this.Q = obj;
        this.R = obj2;
        this.P = obj3;
    }

    @Override // defpackage.InterfaceC0543Ff0
    public final Object l(Object obj) {
        C7494t72 c;
        C3400cl2 a;
        C7494t72 c2;
        C3400cl2 a2;
        C7494t72 c3;
        C3400cl2 a3;
        C7494t72 c7494t72 = null;
        C0589Fq2 c0589Fq2 = C0589Fq2.a;
        Object obj2 = this.P;
        Object obj3 = this.Q;
        Object obj4 = this.R;
        switch (this.O) {
            case 0:
                C8970z12 c8970z12 = (C8970z12) obj;
                C7167rp c7167rp = (C7167rp) ((InterfaceC7417sp) obj3);
                String str = c7167rp.c;
                C5589lV0 c5589lV0 = (C5589lV0) obj4;
                int i = c5589lV0.e;
                boolean z = c7167rp.a.c;
                String str2 = c5589lV0.c;
                if (AbstractC2396Xa2.p(str2)) {
                    str2 = c8970z12.f;
                }
                String str3 = str2;
                String str4 = c5589lV0.b;
                if (AbstractC2396Xa2.p(str4)) {
                    str4 = c8970z12.b;
                }
                return C8970z12.a(c8970z12, str4, null, null, null, str3, str, false, i, z, (String) obj2, null, null, 0L, 28765);
            case 1:
                InetAddress host = ((NsdServiceInfo) obj).getHost();
                String hostAddress = host != null ? host.getHostAddress() : null;
                if (hostAddress != null) {
                    C2723a32 c2723a32 = (C2723a32) obj3;
                    KX2.d(c2723a32.d, null, 0, new M22(c2723a32, hostAddress, (String) obj2, (NL) ((ML) obj4), null), 3);
                }
                return c0589Fq2;
            case 2:
                AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                if (TX2.b(accessibilityNodeInfo.getViewIdResourceName(), (String) obj2)) {
                    ((MayaAccessibilityService) obj3).getClass();
                    if (TX2.b(MayaAccessibilityService.e(accessibilityNodeInfo), (C1937Sq) obj4)) {
                        r1 = true;
                    }
                }
                return Boolean.valueOf(r1);
            case 3:
                Boolean bool = (Boolean) obj;
                boolean booleanValue = bool.booleanValue();
                ((InterfaceC1367Nd1) obj2).setValue(bool);
                AbstractC4244g8.p(((C3737e62) obj3).a, "daily_on", booleanValue);
                AbstractC6966r03.a((Context) obj4);
                return c0589Fq2;
            case 4:
                Context context = (Context) obj4;
                C2916aq c2916aq = new C2916aq(5, context, (C2663Zp1) obj2);
                InterfaceC9036zI0 interfaceC9036zI0 = (InterfaceC9036zI0) obj3;
                interfaceC9036zI0.f().a(c2916aq);
                if (interfaceC9036zI0.f().d.a(EnumC6037nI0.R)) {
                    C6139nh2 c6139nh2 = C6139nh2.a;
                    C6139nh2.o(context, true);
                }
                return new C8967z1(interfaceC9036zI0, c2916aq, context);
            case 5:
                C1708Qk2 c1708Qk2 = (C1708Qk2) ((UG1) obj2).N;
                C0669Gk2 i2 = ((C6510pB1) obj3).i((List) obj);
                if (c1708Qk2 != null) {
                    c1708Qk2.a(null, i2);
                }
                ((InterfaceC0543Ff0) obj4).l(i2);
                return c0589Fq2;
            case 6:
                C2120Uj2 c2120Uj2 = (C2120Uj2) obj;
                C8869yd c8869yd = (C8869yd) obj4;
                C3400cl2 a4 = ((XI0) c8869yd.a).a();
                C7494t72 c7494t722 = a4 != null ? a4.a : null;
                C2785aJ0 c2785aJ0 = (C2785aJ0) obj2;
                r1 = (c2785aJ0.a.h() & 1) != 0;
                Object obj5 = c8869yd.a;
                C7494t72 c7494t723 = (!r1 || (a3 = ((XI0) obj5).a()) == null) ? null : a3.b;
                ((C3150bl2) obj3).getClass();
                if (c7494t722 != null && (c3 = c7494t722.c(c7494t723)) != null) {
                    c7494t723 = c3;
                }
                C2663Zp1 c2663Zp1 = c2785aJ0.a;
                C7494t72 c7494t724 = ((c2663Zp1.h() & 2) == 0 || (a2 = ((XI0) obj5).a()) == null) ? null : a2.c;
                if (c7494t723 != null && (c2 = c7494t723.c(c7494t724)) != null) {
                    c7494t724 = c2;
                }
                if ((c2663Zp1.h() & 4) != 0 && (a = ((XI0) obj5).a()) != null) {
                    c7494t72 = a.d;
                }
                if (c7494t724 != null && (c = c7494t724.c(c7494t72)) != null) {
                    c7494t72 = c;
                }
                if (c7494t72 != null) {
                    c2120Uj2.a.a(c7494t72, c8869yd.b, c8869yd.c);
                }
                return c0589Fq2;
            case 7:
                String str5 = (String) obj;
                return Boolean.valueOf(((C7416so2) obj3).p((C6667po2) obj4, str5, TX2.b(AbstractC1564Pa2.s0(str5).toString(), (String) obj2) ? "joined" : "whole"));
            case 8:
                C2360Wr2 c2360Wr2 = (C2360Wr2) obj3;
                boolean canRequestPackageInstalls = c2360Wr2.a.getPackageManager().canRequestPackageInstalls();
                StringBuilder g = AbstractC8232w42.g("back from the install-apps page granted=", canRequestPackageInstalls ? "yes" : "no", " via=");
                g.append((String) obj2);
                c2360Wr2.g(g.toString());
                if (canRequestPackageInstalls) {
                    c2360Wr2.e((Context) obj4);
                }
                return c0589Fq2;
            default:
                EnumC0392Dt1 enumC0392Dt1 = (EnumC0392Dt1) obj;
                InterfaceC1367Nd1 interfaceC1367Nd1 = (InterfaceC1367Nd1) obj4;
                if (enumC0392Dt1 != ((EnumC0392Dt1) interfaceC1367Nd1.getValue())) {
                    ((C6207ny2) obj3).d();
                    ((InterfaceC1367Nd1) obj2).setValue(null);
                    interfaceC1367Nd1.setValue(enumC0392Dt1);
                }
                return c0589Fq2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C3721e22(Object obj, String str, Object obj2, int i) {
        super(1);
        this.O = i;
        this.Q = obj;
        this.P = str;
        this.R = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3721e22(String str, MayaAccessibilityService mayaAccessibilityService, C1937Sq c1937Sq) {
        super(1);
        this.O = 2;
        this.P = str;
        this.Q = mayaAccessibilityService;
        this.R = c1937Sq;
    }
}
