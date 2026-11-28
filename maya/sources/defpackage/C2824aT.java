package defpackage;

import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import com.getmaya.android.core.MayaForegroundService;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: aT, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2824aT extends AbstractC5016jD0 implements InterfaceC0439Ef0 {
    public final /* synthetic */ int O;
    public final /* synthetic */ boolean P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2824aT(U41 u41, boolean z, MayaForegroundService mayaForegroundService) {
        super(0);
        this.O = 4;
        this.Q = u41;
        this.P = z;
        this.R = mayaForegroundService;
    }

    @Override // defpackage.InterfaceC0439Ef0
    public final Object a() {
        I62 i62;
        boolean z;
        Set set;
        Integer num;
        int i;
        ZL1 zl1;
        Map map;
        int i2;
        switch (this.O) {
            case 0:
                boolean z2 = !this.P;
                C7032rH0 c7032rH0 = (C7032rH0) this.Q;
                if (!c7032rH0.b()) {
                    ((C1466Oc0) this.R).b();
                } else if (z2 && (i62 = c7032rH0.c) != null) {
                    ((BW) i62).b();
                }
                return Boolean.TRUE;
            case 1:
                if (this.P) {
                    ((XM1) ((H50) this.Q).d).e((String) this.R);
                }
                return C0589Fq2.a;
            case 2:
                ((InterfaceC1367Nd1) this.Q).setValue(new M81());
                ((InterfaceC0543Ff0) this.R).l(Boolean.valueOf(!this.P));
                return C0589Fq2.a;
            case 3:
                AccessibilityNodeInfo a = C3700dy0.a((C3700dy0) this.Q, (MayaAccessibilityService) this.R);
                if (a == null) {
                    return null;
                }
                if (a.isChecked() == this.P) {
                    return a;
                }
                return null;
            case 4:
                U41 u41 = (U41) this.Q;
                if (u41 != null) {
                    u41.e0.k0();
                    u41.X(((Boolean) MayaForegroundService.y6.getValue()).booleanValue());
                }
                if (this.P && ((MayaForegroundService) this.R).d0) {
                    MayaForegroundService mayaForegroundService = (MayaForegroundService) this.R;
                    if (mayaForegroundService.f0 == null) {
                        mayaForegroundService.j3();
                    }
                }
                return C0589Fq2.a;
            case 5:
                return this.P ? "" : MayaForegroundService.l((MayaForegroundService) this.Q, ((V41) this.R).h);
            case 6:
                String str = (String) ((AtomicReference) this.R).get();
                C3160bo0 c3160bo0 = MayaForegroundService.p5;
                ((MayaForegroundService) this.Q).getClass();
                if (!this.P) {
                    return str;
                }
                Set set2 = ZL0.a;
                return XT1.i(new C2498Ya0(AbstractC1564Pa2.R(str), false, YG0.X), "\n", null, 62);
            case 7:
                return (this.P || !((C4536hI0) this.Q).s()) ? "" : (String) this.R;
            case 8:
                ((InterfaceC0439Ef0) (this.P ? this.Q : this.R)).a();
                return C0589Fq2.a;
            case 9:
                if (this.P) {
                    C5218k10 c5218k10 = (C5218k10) this.Q;
                    if (((Boolean) ((InterfaceC0543Ff0) c5218k10.a.d).l(EnumC5469l10.N)).booleanValue()) {
                        KX2.d((InterfaceC7329sT) this.R, null, 0, new C7379sf1(c5218k10, null), 3);
                    }
                }
                return C0589Fq2.a;
            case 10:
                C0204By1 c0204By1 = (C0204By1) this.Q;
                C3299cM1 c3299cM1 = (C3299cM1) c0204By1.h.getValue();
                if (c3299cM1 != null) {
                    C3299cM1 c3299cM12 = TX2.b(c3299cM1.a, (String) this.R) ? c3299cM1 : null;
                    if (c3299cM12 != null) {
                        if (this.P) {
                            z = true;
                            set = null;
                            num = null;
                            i = 1;
                            zl1 = null;
                            map = null;
                            i2 = 33545215;
                        } else {
                            z = false;
                            set = null;
                            num = null;
                            i = 4;
                            zl1 = null;
                            map = null;
                            i2 = 33546239;
                        }
                        C3299cM1 a2 = C3299cM1.a(c3299cM12, null, 0, null, null, null, z, set, num, i, zl1, map, null, null, i2);
                        M92 m92 = c0204By1.h;
                        m92.getClass();
                        m92.j(null, a2);
                    }
                }
                return C0589Fq2.a;
            default:
                boolean z3 = this.P;
                C9014zC2 c9014zC2 = (C9014zC2) this.R;
                MayaAccessibilityService mayaAccessibilityService = (MayaAccessibilityService) this.Q;
                if (z3) {
                    AccessibilityNodeInfo e = AbstractC8452wx2.e(c9014zC2, ":id/menuitem_videocall", mayaAccessibilityService);
                    return e == null ? mayaAccessibilityService.o("Video call") : e;
                }
                AccessibilityNodeInfo e2 = AbstractC8452wx2.e(c9014zC2, ":id/menuitem_call", mayaAccessibilityService);
                if (e2 != null) {
                    return e2;
                }
                AccessibilityNodeInfo o = mayaAccessibilityService.o("Voice call");
                return o == null ? mayaAccessibilityService.o("Call") : o;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2824aT(Object obj, Object obj2, boolean z, int i) {
        super(0);
        this.O = i;
        this.Q = obj;
        this.R = obj2;
        this.P = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2824aT(boolean z, Object obj, Object obj2, int i) {
        super(0);
        this.O = i;
        this.P = z;
        this.Q = obj;
        this.R = obj2;
    }
}
