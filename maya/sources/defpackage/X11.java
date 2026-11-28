package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.hardware.input.InputManager;
import android.os.Build;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.getmaya.android.MainActivity;
import com.getmaya.android.automation.MayaAccessibilityService;
import com.getmaya.android.core.MayaForegroundService;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes.dex */
public final class X11 extends AbstractC8122vd2 implements InterfaceC0959Jf0 {
    public QG1 R;
    public QG1 S;
    public QG1 T;
    public UG1 U;
    public UG1 V;
    public UG1 W;
    public SG1 X;
    public SG1 Y;
    public int Z;
    public /* synthetic */ Object a0;
    public final /* synthetic */ MayaForegroundService b0;
    public final /* synthetic */ C6484p5 c0;
    public final /* synthetic */ C4526hF2 d0;
    public final /* synthetic */ M31 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X11(MayaForegroundService mayaForegroundService, C6484p5 c6484p5, C4526hF2 c4526hF2, M31 m31, CS cs) {
        super(2, cs);
        this.b0 = mayaForegroundService;
        this.c0 = c6484p5;
        this.d0 = c4526hF2;
        this.e0 = m31;
    }

    @Override // defpackage.InterfaceC0959Jf0
    public final Object j(Object obj, Object obj2) {
        return ((X11) r((CS) obj2, (InterfaceC7329sT) obj)).u(C0589Fq2.a);
    }

    @Override // defpackage.AbstractC8163vo
    public final CS r(CS cs, Object obj) {
        X11 x11 = new X11(this.b0, this.c0, this.d0, this.e0, cs);
        x11.a0 = obj;
        return x11;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(16:177|(1:178)|179|(5:182|(1:184)(1:190)|(2:186|187)(1:189)|188|180)|191|192|(1:194)|195|196|197|(1:209)(1:201)|202|(1:204)|205|(1:207)|208) */
    /* JADX WARN: Can't wrap try/catch for region: R(7:265|(1:267)|268|(1:270)(1:277)|271|272|273) */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x03d3, code lost:
    
        if (android.provider.Settings.canDrawOverlays(r36.e0.a) != false) goto L176;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x03d5, code lost:
    
        r7 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x0382, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x0386, code lost:
    
        r0 = new defpackage.RK1(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x03f4, code lost:
    
        if (android.provider.Settings.canDrawOverlays(r36.e0.a) != false) goto L176;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x02e3, code lost:
    
        r7 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x03c1, code lost:
    
        if (r0.d0 == false) goto L171;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x05b6  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0593  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x029a  */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.lang.Object, QG1] */
    /* JADX WARN: Type inference failed for: r11v0, types: [java.lang.Object, UG1] */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.lang.Object, UG1] */
    /* JADX WARN: Type inference failed for: r13v1, types: [java.lang.Object, UG1] */
    /* JADX WARN: Type inference failed for: r13v11, types: [RK1] */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v17, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8, types: [int] */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r14v1, types: [java.lang.Object, SG1] */
    /* JADX WARN: Type inference failed for: r15v1, types: [java.lang.Object, UG1] */
    /* JADX WARN: Type inference failed for: r27v0, types: [java.lang.Object, QG1] */
    /* JADX WARN: Type inference failed for: r29v0, types: [java.lang.Object, UG1] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, QG1] */
    /* JADX WARN: Type inference failed for: r30v0, types: [java.lang.Object, UG1] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, SG1] */
    /* JADX WARN: Type inference failed for: r8v13, types: [android.widget.TextView, android.view.View] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Object, QG1] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:150:0x00e9 -> B:5:0x0023). Please report as a decompilation issue!!! */
    @Override // defpackage.AbstractC8163vo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(Object obj) {
        QG1 qg1;
        InterfaceC7329sT interfaceC7329sT;
        SG1 sg1;
        QG1 qg12;
        SG1 sg12;
        QG1 qg13;
        UG1 ug1;
        UG1 ug12;
        UG1 ug13;
        InterfaceC7329sT interfaceC7329sT2;
        boolean z;
        boolean z2;
        T5 t5;
        SG1 sg13;
        EnumC5732m41 enumC5732m41;
        EnumC7579tT enumC7579tT;
        EnumC5732m41 enumC5732m412;
        SG1 sg14;
        UG1 ug14;
        RV0 rv0;
        QG1 qg14;
        QG1 qg15;
        SG1 sg15;
        boolean z3;
        boolean z4;
        ?? rk1;
        Set set;
        ActivityInfo activityInfo;
        String str;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        int i = this.Z;
        if (i == 0) {
            LX2.c(obj);
            InterfaceC7329sT interfaceC7329sT3 = (InterfaceC7329sT) this.a0;
            ?? obj2 = new Object();
            obj2.N = true;
            ?? obj3 = new Object();
            obj3.N = true;
            ?? obj4 = new Object();
            obj4.N = true;
            ?? obj5 = new Object();
            obj5.N = EnumC0576Fn1.S;
            ?? obj6 = new Object();
            obj6.N = EnumC1719Qn1.S;
            ?? obj7 = new Object();
            obj7.N = C0795Hq0.e;
            ?? obj8 = new Object();
            obj8.N = 190;
            ?? obj9 = new Object();
            obj9.N = 190;
            ?? obj10 = new Object();
            ?? obj11 = new Object();
            obj11.N = "";
            KX2.d(interfaceC7329sT3, null, 0, new W11(this.b0, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, obj11, new Object(), new Object(), this.e0, null), 3);
            qg1 = obj2;
            interfaceC7329sT = interfaceC7329sT3;
            sg1 = obj9;
            qg12 = obj3;
            sg12 = obj8;
            qg13 = obj4;
            ug1 = obj7;
            ug12 = obj5;
            ug13 = obj6;
            if (AbstractC5815mP0.d(interfaceC7329sT)) {
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            sg1 = this.Y;
            sg12 = this.X;
            ug1 = this.W;
            ug13 = this.V;
            ug12 = this.U;
            qg13 = this.T;
            qg12 = this.S;
            qg1 = this.R;
            interfaceC7329sT = (InterfaceC7329sT) this.a0;
            LX2.c(obj);
            InterfaceC7329sT interfaceC7329sT4 = interfaceC7329sT;
            SG1 sg16 = sg1;
            EnumC5732m41 enumC5732m413 = (EnumC5732m41) MayaForegroundService.D5.getValue();
            boolean booleanValue = ((Boolean) MayaForegroundService.F5.getValue()).booleanValue();
            EnumC5732m41 enumC5732m414 = EnumC5732m41.O;
            EnumC5732m41 enumC5732m415 = EnumC5732m41.P;
            EnumC5732m41 enumC5732m416 = (booleanValue || !(enumC5732m413 == EnumC5732m41.N || enumC5732m413 == enumC5732m414)) ? enumC5732m413 : enumC5732m415;
            M92 m92 = MayaForegroundService.H5;
            U41 u41 = this.b0.O;
            if (u41 == null) {
                interfaceC7329sT2 = interfaceC7329sT4;
                if (u41.e0.R()) {
                    z = true;
                    Boolean valueOf = Boolean.valueOf(z);
                    m92.getClass();
                    m92.j(null, valueOf);
                    EnumC5732m41 enumC5732m417 = EnumC5732m41.Q;
                    z2 = (enumC5732m416 != enumC5732m415 || enumC5732m416 == enumC5732m417) && !this.b0.d0;
                    t5 = (T5) MayaForegroundService.p6.getValue();
                    if (t5 == null) {
                        enumC5732m41 = enumC5732m417;
                        C6484p5 c6484p5 = this.c0;
                        enumC7579tT = enumC7579tT2;
                        Context context = (Context) c6484p5.b;
                        if (Settings.canDrawOverlays(context)) {
                            enumC5732m412 = enumC5732m415;
                            C6983r5 c6983r5 = (C6983r5) c6484p5.d;
                            if (c6983r5 == null) {
                                c6983r5 = new C6983r5(context);
                                sg13 = sg16;
                                sg14 = sg12;
                                c6983r5.setOnConfirm(new I(c6484p5, 2));
                                c6983r5.setOnMove(new K(c6484p5, 4));
                                c6983r5.setOnModeChanged(new C8461x(c6484p5, 1));
                                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, 2038, 8, -3);
                                layoutParams.gravity = 8388659;
                                DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                                int i2 = C6484p5.g;
                                ug14 = ug1;
                                if (i2 == Integer.MIN_VALUE) {
                                    i2 = (displayMetrics.widthPixels - c6484p5.k(52)) / 2;
                                }
                                layoutParams.x = i2;
                                layoutParams.y = C6484p5.g != Integer.MIN_VALUE ? C6484p5.h : c6484p5.k(44);
                                ((WindowManager) c6484p5.c).addView(c6983r5, layoutParams);
                                c6484p5.d = c6983r5;
                                c6484p5.e = layoutParams;
                            } else {
                                sg13 = sg16;
                                sg14 = sg12;
                                ug14 = ug1;
                            }
                            c6983r5.a(t5);
                            c6484p5.i();
                        } else {
                            sg13 = sg16;
                            enumC5732m412 = enumC5732m415;
                            sg14 = sg12;
                            ug14 = ug1;
                        }
                    } else {
                        sg13 = sg16;
                        enumC5732m41 = enumC5732m417;
                        enumC7579tT = enumC7579tT2;
                        enumC5732m412 = enumC5732m415;
                        sg14 = sg12;
                        ug14 = ug1;
                        C6484p5 c6484p52 = this.c0;
                        C6983r5 c6983r52 = (C6983r5) c6484p52.d;
                        if (c6983r52 != null) {
                            if (c6983r52 != null) {
                                ((WindowManager) c6484p52.c).removeView(c6983r52);
                            }
                            c6484p52.d = null;
                            c6484p52.e = null;
                        }
                    }
                    if (z2 || !qg13.N) {
                        C4526hF2 c4526hF2 = this.d0;
                        rv0 = (RV0) c4526hF2.Q;
                        if (rv0 != null) {
                            if (rv0 != null) {
                                ((WindowManager) c4526hF2.P).removeView(rv0);
                            }
                            c4526hF2.Q = null;
                            if (qg1.N) {
                                MayaForegroundService mayaForegroundService = this.b0;
                                int i3 = mayaForegroundService.t3;
                                mayaForegroundService.t3 = i3 + 1;
                                if (i3 % 4 == 0) {
                                    C3707e c3707e = C3707e.a;
                                    MayaAccessibilityService mayaAccessibilityService = MayaAccessibilityService.U;
                                    MayaAccessibilityService mayaAccessibilityService2 = MayaAccessibilityService.U;
                                    if (mayaAccessibilityService2 == null || (str = mayaAccessibilityService2.k()) == null) {
                                        str = MayaAccessibilityService.V;
                                    }
                                    mayaForegroundService.u3 = str;
                                }
                                MayaForegroundService mayaForegroundService2 = this.b0;
                                String str2 = mayaForegroundService2.u3;
                                if (str2 != null) {
                                    List list = mayaForegroundService2.s3;
                                    if (!(list instanceof Collection) || !list.isEmpty()) {
                                        Iterator it = list.iterator();
                                        while (it.hasNext()) {
                                            if (AbstractC2396Xa2.u(str2, (String) it.next(), false)) {
                                                break;
                                            }
                                        }
                                    }
                                }
                                boolean z5 = false;
                                if (this.e0.g != null) {
                                    Set set2 = AbstractC7414so0.a;
                                    Context applicationContext = this.b0.getApplicationContext();
                                    long currentTimeMillis = System.currentTimeMillis();
                                    if (!(!AbstractC7414so0.a.isEmpty()) || currentTimeMillis - AbstractC7414so0.b >= 600000) {
                                        PackageManager packageManager = applicationContext.getPackageManager();
                                        Intent addCategory = new Intent("android.intent.action.MAIN").addCategory("android.intent.category.HOME");
                                        qg14 = qg13;
                                        try {
                                        } catch (Throwable th) {
                                            rk1 = new RK1(th);
                                        }
                                        List<ResolveInfo> queryIntentActivities = packageManager.queryIntentActivities(addCategory, 0);
                                        rk1 = new ArrayList();
                                        Iterator it2 = queryIntentActivities.iterator();
                                        while (it2.hasNext()) {
                                            Iterator it3 = it2;
                                            ActivityInfo activityInfo2 = ((ResolveInfo) it2.next()).activityInfo;
                                            String str3 = activityInfo2 != null ? activityInfo2.packageName : null;
                                            if (str3 != null) {
                                                rk1.add(str3);
                                            }
                                            it2 = it3;
                                        }
                                        H30 h30 = H30.N;
                                        boolean z6 = rk1 instanceof RK1;
                                        H30 h302 = rk1;
                                        if (z6) {
                                            h302 = h30;
                                        }
                                        Set s0 = SK.s0(h302);
                                        qg15 = qg1;
                                        z3 = false;
                                        ResolveInfo resolveActivity = packageManager.resolveActivity(addCategory, 0);
                                        Object rk12 = (resolveActivity == null || (activityInfo = resolveActivity.activityInfo) == null) ? null : activityInfo.packageName;
                                        if (rk12 instanceof RK1) {
                                            rk12 = null;
                                        }
                                        String str4 = (String) rk12;
                                        if (str4 != null) {
                                            s0.add(str4);
                                        }
                                        s0.remove("com.android.settings");
                                        s0.remove(applicationContext.getPackageName());
                                        AbstractC7414so0.a = s0;
                                        AbstractC7414so0.b = currentTimeMillis;
                                        set = s0;
                                    } else {
                                        set = AbstractC7414so0.a;
                                        qg14 = qg13;
                                        qg15 = qg1;
                                        z3 = false;
                                    }
                                    boolean z7 = (str2 == null || !set.contains(str2)) ? z3 : true;
                                    if (!z2) {
                                        if (enumC5732m416 == enumC5732m414) {
                                            MayaForegroundService mayaForegroundService3 = this.b0;
                                            if (mayaForegroundService3.O != null) {
                                            }
                                        }
                                        z4 = z3;
                                    }
                                    if (z7) {
                                        C1310Mp0 c1310Mp0 = MainActivity.k0;
                                        if (!MainActivity.l0) {
                                        }
                                    }
                                    z4 = z3;
                                } else {
                                    qg14 = qg13;
                                    qg15 = qg1;
                                    z3 = false;
                                    if (z2 && qg12.N) {
                                        C1310Mp0 c1310Mp02 = MainActivity.k0;
                                        if (!MainActivity.l0) {
                                            if (!z5) {
                                            }
                                        }
                                    }
                                    z4 = z3;
                                }
                                MayaForegroundService mayaForegroundService4 = this.b0;
                                if (z4 != mayaForegroundService4.v3) {
                                    mayaForegroundService4.v3 = z4;
                                    File file = W5.a;
                                    String str5 = z4 ? "show" : "hide";
                                    boolean z8 = this.e0.g != null ? true : z3;
                                    C1310Mp0 c1310Mp03 = MainActivity.k0;
                                    boolean z9 = MainActivity.l0;
                                    StringBuilder sb = new StringBuilder("OVERLAY ");
                                    sb.append(str5);
                                    sb.append(" char=");
                                    sb.append(z8);
                                    sb.append(" state=");
                                    sb.append(enumC5732m416);
                                    sb.append(" fg=");
                                    sb.append(str2);
                                    sb.append(" app=");
                                    AbstractC8452wx2.k(sb, z9);
                                }
                                if (z4) {
                                    M31 m31 = this.e0;
                                    EnumC0576Fn1 enumC0576Fn1 = (EnumC0576Fn1) ug12.N;
                                    if (enumC0576Fn1 != m31.j) {
                                        m31.j = enumC0576Fn1;
                                        N31 n31 = m31.e;
                                        if (n31 != null) {
                                            n31.setStyle(enumC0576Fn1);
                                        }
                                    }
                                    M31 m312 = this.e0;
                                    EnumC1719Qn1 enumC1719Qn1 = (EnumC1719Qn1) ug13.N;
                                    if (enumC1719Qn1 != m312.k) {
                                        m312.k = enumC1719Qn1;
                                        N31 n312 = m312.e;
                                        if (n312 != null) {
                                            n312.setTheme(enumC1719Qn1);
                                        }
                                    }
                                    M31 m313 = this.e0;
                                    ug1 = ug14;
                                    C0795Hq0 c0795Hq0 = (C0795Hq0) ug1.N;
                                    if (!c0795Hq0.equals(m313.l)) {
                                        m313.l = c0795Hq0;
                                        N31 n313 = m313.e;
                                        if (n313 != null) {
                                            n313.setHudLook(c0795Hq0);
                                        }
                                    }
                                    M31 m314 = this.e0;
                                    if (m314.d == null) {
                                        int ordinal = this.b0.J2.ordinal();
                                        int i4 = ordinal == 1 ? -12868650 : ordinal == 2 ? -12730741 : ordinal != 3 ? -11567873 : -10776647;
                                        MayaForegroundService mayaForegroundService5 = this.b0;
                                        mayaForegroundService5.getClass();
                                        List list2 = AbstractC0600Ft1.a;
                                        m314.e(i4, AbstractC0600Ft1.a(mayaForegroundService5.J2).b);
                                    }
                                    M31 m315 = this.e0;
                                    sg12 = sg14;
                                    int i5 = sg12.N;
                                    m315.getClass();
                                    int l = BU2.l(i5, 120, 300);
                                    if (l != m315.m) {
                                        m315.m = l;
                                        if (m315.g == null) {
                                            m315.a();
                                        }
                                    }
                                    M31 m316 = this.e0;
                                    sg15 = sg13;
                                    int i6 = sg15.N;
                                    m316.getClass();
                                    int l2 = BU2.l(i6, 100, 340);
                                    if (l2 != m316.n) {
                                        m316.n = l2;
                                        if (m316.g != null) {
                                            m316.a();
                                        }
                                    }
                                    M31 m317 = this.e0;
                                    EnumC1463Ob1 enumC1463Ob1 = (EnumC1463Ob1) MayaForegroundService.i6.getValue();
                                    C0996Jo1 c0996Jo1 = m317.g;
                                    if (c0996Jo1 != null) {
                                        c0996Jo1.l = enumC1463Ob1;
                                    }
                                    M31 m318 = this.e0;
                                    float floatValue = ((Number) MayaForegroundService.w6.getValue()).floatValue();
                                    N31 n314 = m318.e;
                                    if (n314 != null) {
                                        n314.setLevel(floatValue);
                                    }
                                    C0996Jo1 c0996Jo12 = m318.g;
                                    if (c0996Jo12 != null) {
                                        c0996Jo12.m = floatValue;
                                    }
                                    M31 m319 = this.e0;
                                    boolean booleanValue2 = ((Boolean) MayaForegroundService.y6.getValue()).booleanValue();
                                    N31 n315 = m319.e;
                                    if (n315 != null) {
                                        n315.setMuted(booleanValue2);
                                    }
                                    C0996Jo1 c0996Jo13 = m319.g;
                                    if (c0996Jo13 != null) {
                                        c0996Jo13.d.setVisibility(booleanValue2 ? z3 : 8);
                                        c0996Jo13.c.setAlpha(booleanValue2 ? 0.72f : 1.0f);
                                    }
                                    M31 m3110 = this.e0;
                                    if (((Boolean) MayaForegroundService.H5.getValue()).booleanValue() && enumC5732m416 == enumC5732m412) {
                                        enumC5732m416 = enumC5732m41;
                                    }
                                    N31 n316 = m3110.e;
                                    if (n316 != null) {
                                        n316.setState(enumC5732m416);
                                    }
                                    C0996Jo1 c0996Jo14 = m3110.g;
                                    if (c0996Jo14 != null) {
                                        c0996Jo14.k = enumC5732m416;
                                    }
                                } else {
                                    sg15 = sg13;
                                    sg12 = sg14;
                                    ug1 = ug14;
                                    M31 m3111 = this.e0;
                                    if (m3111.d != null) {
                                        m3111.c();
                                    }
                                }
                            } else {
                                qg14 = qg13;
                                qg15 = qg1;
                                sg15 = sg13;
                                sg12 = sg14;
                                ug1 = ug14;
                                M31 m3112 = this.e0;
                                if (m3112.d != null) {
                                    m3112.c();
                                }
                            }
                            sg1 = sg15;
                            enumC7579tT2 = enumC7579tT;
                            qg13 = qg14;
                            qg1 = qg15;
                            interfaceC7329sT = interfaceC7329sT2;
                            if (AbstractC5815mP0.d(interfaceC7329sT)) {
                                return C0589Fq2.a;
                            }
                            this.a0 = interfaceC7329sT;
                            this.R = qg1;
                            this.S = qg12;
                            this.T = qg13;
                            this.U = ug12;
                            this.V = ug13;
                            this.W = ug1;
                            this.X = sg12;
                            this.Y = sg1;
                            this.Z = 1;
                            if (AbstractC4040fJ2.d(120L, this) == enumC7579tT2) {
                                return enumC7579tT2;
                            }
                            InterfaceC7329sT interfaceC7329sT42 = interfaceC7329sT;
                            SG1 sg162 = sg1;
                            EnumC5732m41 enumC5732m4132 = (EnumC5732m41) MayaForegroundService.D5.getValue();
                            boolean booleanValue3 = ((Boolean) MayaForegroundService.F5.getValue()).booleanValue();
                            EnumC5732m41 enumC5732m4142 = EnumC5732m41.O;
                            EnumC5732m41 enumC5732m4152 = EnumC5732m41.P;
                            if (booleanValue3) {
                            }
                            M92 m922 = MayaForegroundService.H5;
                            U41 u412 = this.b0.O;
                            if (u412 == null) {
                                interfaceC7329sT2 = interfaceC7329sT42;
                            }
                        }
                    } else {
                        C4526hF2 c4526hF22 = this.d0;
                        RV0 rv02 = (RV0) c4526hF22.Q;
                        if (rv02 == null && rv02 == null) {
                            Context context2 = (Context) c4526hF22.O;
                            if (Settings.canDrawOverlays(context2)) {
                                RV0 rv03 = new RV0(context2);
                                int i7 = Build.VERSION.SDK_INT;
                                WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(-1, -1, 2038, 792, -3);
                                if (i7 >= 30) {
                                    layoutParams2.setFitInsetsTypes(0);
                                    layoutParams2.layoutInDisplayCutoutMode = 3;
                                } else if (i7 >= 28) {
                                    layoutParams2.layoutInDisplayCutoutMode = 1;
                                }
                                if (i7 >= 31) {
                                    Object systemService = context2.getSystemService("input");
                                    InputManager inputManager = systemService instanceof InputManager ? (InputManager) systemService : null;
                                    layoutParams2.alpha = inputManager != null ? inputManager.getMaximumObscuringOpacityForTouch() : 0.8f;
                                }
                                ((WindowManager) c4526hF22.P).addView(rv03, layoutParams2);
                                c4526hF22.Q = rv03;
                            }
                        }
                    }
                    if (qg1.N) {
                    }
                    sg1 = sg15;
                    enumC7579tT2 = enumC7579tT;
                    qg13 = qg14;
                    qg1 = qg15;
                    interfaceC7329sT = interfaceC7329sT2;
                    if (AbstractC5815mP0.d(interfaceC7329sT)) {
                    }
                }
            }
            z = false;
            Boolean valueOf2 = Boolean.valueOf(z);
            m922.getClass();
            m922.j(null, valueOf2);
            EnumC5732m41 enumC5732m4172 = EnumC5732m41.Q;
            if (enumC5732m416 != enumC5732m4152) {
            }
            t5 = (T5) MayaForegroundService.p6.getValue();
            if (t5 == null) {
            }
            if (z2) {
            }
            C4526hF2 c4526hF23 = this.d0;
            rv0 = (RV0) c4526hF23.Q;
            if (rv0 != null) {
            }
            if (qg1.N) {
            }
            sg1 = sg15;
            enumC7579tT2 = enumC7579tT;
            qg13 = qg14;
            qg1 = qg15;
            interfaceC7329sT = interfaceC7329sT2;
            if (AbstractC5815mP0.d(interfaceC7329sT)) {
            }
        }
    }
}
