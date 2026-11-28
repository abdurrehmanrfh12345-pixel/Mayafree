package defpackage;

import android.content.ClipDescription;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.SpannableString;
import android.text.style.BackgroundColorSpan;
import android.text.style.ClickableSpan;
import android.text.style.ScaleXSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TtsSpan;
import android.text.style.URLSpan;
import android.text.style.UnderlineSpan;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.compose.ui.focus.b;
import androidx.security.crypto.MasterKey;
import com.getmaya.android.R;
import java.text.BreakIterator;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.WeakHashMap;

/* renamed from: ma, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5858ma extends C3463d1 {
    public final /* synthetic */ C7357sa b;

    public C5858ma(C7357sa c7357sa) {
        this.b = c7357sa;
        this.a = new C3212c1(this);
    }

    @Override // defpackage.C3463d1
    public final void a(int i, C2962b1 c2962b1, String str, Bundle bundle) {
        this.b.e(i, c2962b1, str, bundle);
    }

    /* JADX WARN: Code restructure failed: missing block: B:369:0x0752, code lost:
    
        if (defpackage.TX2.b(defpackage.AbstractC2851aZ2.b(r0.d, defpackage.C8581xT1.k), java.lang.Boolean.TRUE) == false) goto L390;
     */
    /* JADX WARN: Code restructure failed: missing block: B:370:0x0754, code lost:
    
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:392:0x079a, code lost:
    
        if (r1 == false) goto L390;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00ca, code lost:
    
        if (defpackage.C7581tT1.h(r14, true, 4).isEmpty() != false) goto L49;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0c35  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x058c  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0591  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x05a1  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x05a6  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x060b  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0610  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x062f  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0634  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0647  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x06d3  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x06df  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x0779 A[LOOP:8: B:374:0x075c->B:383:0x0779, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:384:0x077f A[EDGE_INSN: B:384:0x077f->B:385:0x077f BREAK  A[LOOP:8: B:374:0x075c->B:383:0x0779], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:402:0x07bb  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x07c7  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x07e0  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x07f2  */
    /* JADX WARN: Removed duplicated region for block: B:433:0x0891  */
    /* JADX WARN: Removed duplicated region for block: B:436:0x0910  */
    /* JADX WARN: Removed duplicated region for block: B:446:0x0944  */
    /* JADX WARN: Removed duplicated region for block: B:473:0x09d2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:480:0x09f2  */
    /* JADX WARN: Removed duplicated region for block: B:483:0x0a07  */
    /* JADX WARN: Removed duplicated region for block: B:486:0x0a11  */
    /* JADX WARN: Removed duplicated region for block: B:503:0x0a4d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:510:0x0a6d  */
    /* JADX WARN: Removed duplicated region for block: B:513:0x0a82  */
    /* JADX WARN: Removed duplicated region for block: B:516:0x0a8c  */
    /* JADX WARN: Removed duplicated region for block: B:525:0x0ab0  */
    /* JADX WARN: Removed duplicated region for block: B:528:0x0ac1  */
    /* JADX WARN: Removed duplicated region for block: B:531:0x0ad4  */
    /* JADX WARN: Removed duplicated region for block: B:558:0x0bd8  */
    /* JADX WARN: Removed duplicated region for block: B:561:0x0bf6  */
    /* JADX WARN: Removed duplicated region for block: B:567:0x0c1d  */
    /* JADX WARN: Removed duplicated region for block: B:572:0x0c12  */
    /* JADX WARN: Removed duplicated region for block: B:573:0x0bdc  */
    /* JADX WARN: Removed duplicated region for block: B:587:0x0ac5  */
    /* JADX WARN: Removed duplicated region for block: B:588:0x089e  */
    /* JADX WARN: Type inference failed for: r10v70, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v19, types: [java.util.ArrayList] */
    @Override // defpackage.C3463d1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C2962b1 b(int i) {
        C4105fa c4105fa;
        C2962b1 c2962b1;
        AccessibilityNodeInfo accessibilityNodeInfo;
        C7581tT1 c7581tT1;
        C6332oT1 c6332oT1;
        SpannableString spannableString;
        AccessibilityNodeInfo accessibilityNodeInfo2;
        boolean z;
        Object obj;
        Object obj2;
        I0 i0;
        C2962b1 c2962b12;
        Object obj3;
        I0 i02;
        Object obj4;
        I0 i03;
        String s;
        int i2;
        CharSequence e;
        C5768mD1 c5768mD1;
        RK rk;
        C7581tT1 j;
        PP1 pp1;
        PP1 pp12;
        int i3;
        int e2;
        C4105fa c4105fa2;
        int e3;
        C2962b1 c2962b13;
        AbstractC0530Fc f;
        RK rk2;
        int i4;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        H30 h30;
        H30 h302;
        ?? r3;
        C0556Fi1 c0556Fi1;
        H30 h303;
        int i5;
        InterfaceC9036zI0 interfaceC9036zI0;
        BI0 f2;
        C7357sa c7357sa = this.b;
        C4105fa c4105fa3 = c7357sa.d;
        R9 viewTreeOwners = c4105fa3.getViewTreeOwners();
        if (((viewTreeOwners == null || (interfaceC9036zI0 = viewTreeOwners.a) == null || (f2 = interfaceC9036zI0.f()) == null) ? null : f2.d) != EnumC6037nI0.N) {
            AccessibilityNodeInfo obtain = AccessibilityNodeInfo.obtain();
            C2962b1 c2962b14 = new C2962b1(obtain);
            AccessibilityNodeInfo accessibilityNodeInfo3 = c2962b14.a;
            C8081vT1 c8081vT1 = (C8081vT1) c7357sa.o().f(i);
            if (c8081vT1 != null) {
                C7581tT1 c7581tT12 = c8081vT1.a;
                if (i == -1) {
                    Object parentForAccessibility = c4105fa3.getParentForAccessibility();
                    View view = parentForAccessibility instanceof View ? (View) parentForAccessibility : null;
                    c2962b14.b = -1;
                    obtain.setParent(view);
                } else {
                    C7581tT1 j2 = c7581tT12.j();
                    Integer valueOf = j2 != null ? Integer.valueOf(j2.g) : null;
                    if (valueOf == null) {
                        EX2.f("semanticsNode " + i + " has null parent");
                        throw null;
                    }
                    int intValue = valueOf.intValue();
                    if (intValue == c4105fa3.getSemanticsOwner().a().g) {
                        intValue = -1;
                    }
                    c2962b14.b = intValue;
                    obtain.setParent(c4105fa3, intValue);
                }
                c2962b14.c = i;
                obtain.setSource(c4105fa3, i);
                obtain.setBoundsInScreen(c7357sa.f(c8081vT1));
                c2962b14.g("android.view.View");
                if (c7581tT12.d.N.containsKey(C8581xT1.x)) {
                    c2962b14.g("android.widget.EditText");
                }
                AT1 at1 = C8581xT1.u;
                C6332oT1 c6332oT12 = c7581tT12.d;
                if (c6332oT12.N.containsKey(at1)) {
                    c2962b14.g("android.widget.TextView");
                }
                AT1 at12 = C8581xT1.s;
                LinkedHashMap linkedHashMap = c6332oT12.N;
                Object obj5 = linkedHashMap.get(at12);
                if (obj5 == null) {
                    obj5 = null;
                }
                JL1 jl1 = (JL1) obj5;
                if (jl1 != null) {
                    int i6 = !c7581tT12.e ? 4 : 4;
                    int i7 = jl1.a;
                    if (JL1.a(i7, i6)) {
                        obtain.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", c4105fa3.getContext().getResources().getString(R.string.tab));
                    } else if (JL1.a(i7, 2)) {
                        obtain.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", c4105fa3.getContext().getResources().getString(R.string.switch_role));
                    } else {
                        String g = AbstractC3813eP2.g(i7);
                        if (!JL1.a(i7, 5) || c7581tT12.n() || c6332oT12.O) {
                            c2962b14.g(g);
                        }
                    }
                }
                if (linkedHashMap.containsKey(AbstractC6082nT1.i)) {
                    c2962b14.g("android.widget.EditText");
                }
                if (linkedHashMap.containsKey(at1)) {
                    c2962b14.g("android.widget.TextView");
                }
                obtain.setPackageName(c4105fa3.getContext().getPackageName());
                obtain.setImportantForAccessibility(AbstractC3813eP2.e(c7581tT12));
                List h = C7581tT1.h(c7581tT12, true, 4);
                int size = h.size();
                for (int i8 = 0; i8 < size; i8++) {
                    C7581tT1 c7581tT13 = (C7581tT1) h.get(i8);
                    if (c7357sa.o().b(c7581tT13.g)) {
                        AbstractC0530Fc abstractC0530Fc = c4105fa3.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().get(c7581tT13.c);
                        int i9 = c7581tT13.g;
                        if (i9 != -1) {
                            if (abstractC0530Fc != null) {
                                obtain.addChild(abstractC0530Fc);
                            } else {
                                obtain.addChild(c4105fa3, i9);
                            }
                        }
                    }
                }
                if (i == c7357sa.n) {
                    accessibilityNodeInfo3.setAccessibilityFocused(true);
                    c2962b14.a(V0.d);
                } else {
                    accessibilityNodeInfo3.setAccessibilityFocused(false);
                    c2962b14.a(V0.c);
                }
                C9119zd r = C7357sa.r(c7581tT12);
                if (r != null) {
                    c4105fa3.getFontFamilyResolver();
                    PW density = c4105fa3.getDensity();
                    String str = r.N;
                    SpannableString spannableString2 = new SpannableString(str);
                    List list = r.O;
                    if (list != null) {
                        int size2 = list.size();
                        int i10 = 0;
                        while (i10 < size2) {
                            int i11 = size2;
                            C8869yd c8869yd = (C8869yd) list.get(i10);
                            List list2 = list;
                            C7494t72 c7494t72 = (C7494t72) c8869yd.a;
                            C4105fa c4105fa4 = c4105fa3;
                            C2962b1 c2962b15 = c2962b14;
                            AccessibilityNodeInfo accessibilityNodeInfo4 = accessibilityNodeInfo3;
                            long a = c7494t72.a.a();
                            InterfaceC0981Jk2 interfaceC0981Jk2 = c7494t72.a;
                            C7581tT1 c7581tT14 = c7581tT12;
                            C6332oT1 c6332oT13 = c6332oT12;
                            if (!ZK.c(a, interfaceC0981Jk2.a())) {
                                interfaceC0981Jk2 = a != 16 ? new C6548pL(a) : C0877Ik2.a;
                            }
                            long a2 = interfaceC0981Jk2.a();
                            int i12 = c8869yd.b;
                            int i13 = c8869yd.c;
                            AbstractC8466x03.e(spannableString2, a2, i12, i13);
                            AbstractC8466x03.f(spannableString2, c7494t72.b, density, i12, i13);
                            C3370ce0 c3370ce0 = c7494t72.c;
                            C2510Yd0 c2510Yd0 = c7494t72.d;
                            if (c3370ce0 == null && c2510Yd0 == null) {
                                i5 = 33;
                            } else {
                                if (c3370ce0 == null) {
                                    c3370ce0 = C3370ce0.R;
                                }
                                StyleSpan styleSpan = new StyleSpan(FS2.a(c2510Yd0 != null ? c2510Yd0.a : 0, c3370ce0));
                                i5 = 33;
                                spannableString2.setSpan(styleSpan, i12, i13, 33);
                            }
                            C2224Vj2 c2224Vj2 = c7494t72.m;
                            if (c2224Vj2 != null) {
                                int i14 = c2224Vj2.a;
                                if ((i14 | 1) == i14) {
                                    spannableString2.setSpan(new UnderlineSpan(), i12, i13, i5);
                                }
                                if ((i14 | 2) == i14) {
                                    spannableString2.setSpan(new StrikethroughSpan(), i12, i13, i5);
                                }
                            }
                            C1085Kk2 c1085Kk2 = c7494t72.j;
                            if (c1085Kk2 != null) {
                                spannableString2.setSpan(new ScaleXSpan(c1085Kk2.a), i12, i13, i5);
                            }
                            C8298wL0 c8298wL0 = c7494t72.k;
                            if (c8298wL0 != null) {
                                spannableString2.setSpan(AL0.a.a(c8298wL0), i12, i13, i5);
                            }
                            long j3 = c7494t72.l;
                            if (j3 != 16) {
                                spannableString2.setSpan(new BackgroundColorSpan(AbstractC5216k03.j(j3)), i12, i13, i5);
                            }
                            i10++;
                            size2 = i11;
                            list = list2;
                            c4105fa3 = c4105fa4;
                            c2962b14 = c2962b15;
                            accessibilityNodeInfo3 = accessibilityNodeInfo4;
                            c7581tT12 = c7581tT14;
                            c6332oT12 = c6332oT13;
                        }
                    }
                    c4105fa = c4105fa3;
                    c2962b1 = c2962b14;
                    accessibilityNodeInfo = accessibilityNodeInfo3;
                    c7581tT1 = c7581tT12;
                    c6332oT1 = c6332oT12;
                    int length = str.length();
                    H30 h304 = H30.N;
                    List list3 = r.Q;
                    if (list3 != null) {
                        ?? arrayList = new ArrayList(list3.size());
                        int size3 = list3.size();
                        int i15 = 0;
                        while (i15 < size3) {
                            Object obj6 = list3.get(i15);
                            C8869yd c8869yd2 = (C8869yd) obj6;
                            if (c8869yd2.a instanceof C1744Qt2) {
                                h303 = h304;
                                if (AbstractC0014Ad.c(0, length, c8869yd2.b, c8869yd2.c)) {
                                    arrayList.add(obj6);
                                }
                            } else {
                                h303 = h304;
                            }
                            i15++;
                            h304 = h303;
                        }
                        h30 = h304;
                        h302 = arrayList;
                    } else {
                        h30 = h304;
                        h302 = h30;
                    }
                    int size4 = h302.size();
                    for (int i16 = 0; i16 < size4; i16++) {
                        C8869yd c8869yd3 = (C8869yd) h302.get(i16);
                        C1744Qt2 c1744Qt2 = (C1744Qt2) c8869yd3.a;
                        if (!(c1744Qt2 instanceof C1744Qt2)) {
                            throw new RuntimeException();
                        }
                        spannableString2.setSpan(new TtsSpan.VerbatimBuilder(c1744Qt2.a).build(), c8869yd3.b, c8869yd3.c, 33);
                    }
                    int length2 = str.length();
                    if (list3 != null) {
                        r3 = new ArrayList(list3.size());
                        int size5 = list3.size();
                        for (int i17 = 0; i17 < size5; i17++) {
                            Object obj7 = list3.get(i17);
                            C8869yd c8869yd4 = (C8869yd) obj7;
                            if ((c8869yd4.a instanceof C5433ks2) && AbstractC0014Ad.c(0, length2, c8869yd4.b, c8869yd4.c)) {
                                r3.add(obj7);
                            }
                        }
                    } else {
                        r3 = h30;
                    }
                    int size6 = r3.size();
                    int i18 = 0;
                    while (true) {
                        c0556Fi1 = c7357sa.G;
                        if (i18 >= size6) {
                            break;
                        }
                        C8869yd c8869yd5 = (C8869yd) r3.get(i18);
                        C5433ks2 c5433ks2 = (C5433ks2) c8869yd5.a;
                        WeakHashMap weakHashMap = (WeakHashMap) c0556Fi1.O;
                        Object obj8 = weakHashMap.get(c5433ks2);
                        if (obj8 == null) {
                            obj8 = new URLSpan(c5433ks2.a);
                            weakHashMap.put(c5433ks2, obj8);
                        }
                        spannableString2.setSpan((URLSpan) obj8, c8869yd5.b, c8869yd5.c, 33);
                        i18++;
                    }
                    List a3 = r.a(str.length());
                    int size7 = a3.size();
                    for (int i19 = 0; i19 < size7; i19++) {
                        C8869yd c8869yd6 = (C8869yd) a3.get(i19);
                        Object obj9 = c8869yd6.a;
                        XI0 xi0 = (XI0) obj9;
                        boolean z6 = xi0 instanceof WI0;
                        int i20 = c8869yd6.c;
                        int i21 = c8869yd6.b;
                        if (z6) {
                            xi0.getClass();
                            WI0 wi0 = (WI0) obj9;
                            C8869yd c8869yd7 = new C8869yd(wi0, i21, i20);
                            WeakHashMap weakHashMap2 = (WeakHashMap) c0556Fi1.P;
                            Object obj10 = weakHashMap2.get(c8869yd7);
                            if (obj10 == null) {
                                obj10 = new URLSpan(wi0.a);
                                weakHashMap2.put(c8869yd7, obj10);
                            }
                            spannableString2.setSpan((URLSpan) obj10, i21, i20, 33);
                        } else {
                            WeakHashMap weakHashMap3 = (WeakHashMap) c0556Fi1.Q;
                            Object obj11 = weakHashMap3.get(c8869yd6);
                            if (obj11 == null) {
                                obj11 = new C8309wO(xi0);
                                weakHashMap3.put(c8869yd6, obj11);
                            }
                            spannableString2.setSpan((ClickableSpan) obj11, i21, i20, 33);
                        }
                    }
                    spannableString = (SpannableString) C7357sa.L(spannableString2);
                } else {
                    c4105fa = c4105fa3;
                    c2962b1 = c2962b14;
                    accessibilityNodeInfo = accessibilityNodeInfo3;
                    c7581tT1 = c7581tT12;
                    c6332oT1 = c6332oT12;
                    spannableString = null;
                }
                obtain.setText(spannableString);
                AT1 at13 = C8581xT1.D;
                if (linkedHashMap.containsKey(at13)) {
                    obtain.setContentInvalid(true);
                    Object obj12 = linkedHashMap.get(at13);
                    if (obj12 == null) {
                        obj12 = null;
                    }
                    obtain.setError((CharSequence) obj12);
                }
                C7581tT1 c7581tT15 = c7581tT1;
                String q = c7357sa.q(c7581tT15);
                if (Build.VERSION.SDK_INT >= 30) {
                    accessibilityNodeInfo2 = accessibilityNodeInfo;
                    W0.c(accessibilityNodeInfo2, q);
                } else {
                    accessibilityNodeInfo2 = accessibilityNodeInfo;
                    accessibilityNodeInfo2.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", q);
                }
                obtain.setCheckable(C7357sa.p(c7581tT15));
                Object obj13 = linkedHashMap.get(C8581xT1.B);
                if (obj13 == null) {
                    obj13 = null;
                }
                EnumC6409om2 enumC6409om2 = (EnumC6409om2) obj13;
                if (enumC6409om2 != null) {
                    if (enumC6409om2 == EnumC6409om2.N) {
                        accessibilityNodeInfo2.setChecked(true);
                    } else if (enumC6409om2 == EnumC6409om2.O) {
                        accessibilityNodeInfo2.setChecked(false);
                    }
                }
                Object obj14 = linkedHashMap.get(C8581xT1.A);
                if (obj14 == null) {
                    obj14 = null;
                }
                Boolean bool = (Boolean) obj14;
                if (bool != null) {
                    boolean booleanValue = bool.booleanValue();
                    if (jl1 == null ? false : JL1.a(jl1.a, 4)) {
                        obtain.setSelected(booleanValue);
                    } else {
                        accessibilityNodeInfo2.setChecked(booleanValue);
                    }
                }
                C6332oT1 c6332oT14 = c6332oT1;
                if (!c6332oT14.O || C7581tT1.h(c7581tT15, true, 4).isEmpty()) {
                    Object obj15 = linkedHashMap.get(C8581xT1.a);
                    if (obj15 == null) {
                        obj15 = null;
                    }
                    List list4 = (List) obj15;
                    obtain.setContentDescription(list4 != null ? (String) SK.M(list4) : null);
                }
                Object obj16 = linkedHashMap.get(C8581xT1.t);
                if (obj16 == null) {
                    obj16 = null;
                }
                String str2 = (String) obj16;
                if (str2 != null) {
                    C7581tT1 c7581tT16 = c7581tT15;
                    while (true) {
                        if (c7581tT16 == null) {
                            z5 = false;
                            break;
                        }
                        AT1 at14 = AbstractC8831yT1.a;
                        C6332oT1 c6332oT15 = c7581tT16.d;
                        if (c6332oT15.N.containsKey(at14)) {
                            z5 = ((Boolean) c6332oT15.e(at14)).booleanValue();
                            break;
                        }
                        c7581tT16 = c7581tT16.j();
                    }
                    if (z5) {
                        obtain.setViewIdResourceName(str2);
                    }
                }
                AT1 at15 = C8581xT1.a;
                Object obj17 = linkedHashMap.get(C8581xT1.h);
                if (obj17 == null) {
                    obj17 = null;
                }
                if (((C0589Fq2) obj17) != null) {
                    if (Build.VERSION.SDK_INT >= 28) {
                        accessibilityNodeInfo2.setHeading(true);
                    } else {
                        Bundle extras = accessibilityNodeInfo2.getExtras();
                        if (extras != null) {
                            extras.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", (extras.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (-3)) | 2);
                        }
                    }
                }
                obtain.setPassword(linkedHashMap.containsKey(C8581xT1.C));
                obtain.setEditable(linkedHashMap.containsKey(C8581xT1.F));
                Object obj18 = linkedHashMap.get(C8581xT1.G);
                if (obj18 == null) {
                    obj18 = null;
                }
                Integer num = (Integer) obj18;
                obtain.setMaxTextLength(num != null ? num.intValue() : -1);
                obtain.setEnabled(AbstractC8828yS2.a(c7581tT15));
                AT1 at16 = C8581xT1.k;
                obtain.setFocusable(linkedHashMap.containsKey(at16));
                if (obtain.isFocusable()) {
                    obtain.setFocused(((Boolean) c6332oT14.e(at16)).booleanValue());
                    if (obtain.isFocused()) {
                        accessibilityNodeInfo2.addAction(2);
                    } else {
                        accessibilityNodeInfo2.addAction(1);
                    }
                }
                AbstractC8883yg1 c = c7581tT15.c();
                if (!(c != null ? c.g1() : false)) {
                    if (!c6332oT14.N.containsKey(C8581xT1.m)) {
                        z = true;
                        accessibilityNodeInfo2.setVisibleToUser(z);
                        obj = linkedHashMap.get(C8581xT1.j);
                        if (obj == null) {
                            obj = null;
                        }
                        if (((C3040bK0) obj) != null) {
                            obtain.setLiveRegion(1);
                        }
                        accessibilityNodeInfo2.setClickable(false);
                        obj2 = linkedHashMap.get(AbstractC6082nT1.b);
                        if (obj2 == null) {
                            obj2 = null;
                        }
                        i0 = (I0) obj2;
                        if (i0 != null) {
                            Object obj19 = linkedHashMap.get(C8581xT1.A);
                            if (obj19 == null) {
                                obj19 = null;
                            }
                            boolean b = TX2.b(obj19, Boolean.TRUE);
                            if (!(jl1 == null ? false : JL1.a(jl1.a, 4))) {
                                if (!(jl1 == null ? false : JL1.a(jl1.a, 3))) {
                                    z4 = false;
                                    accessibilityNodeInfo2.setClickable(z4 || (z4 && !b));
                                    if (AbstractC8828yS2.a(c7581tT15) && obtain.isClickable()) {
                                        V0 v0 = new V0(null, 16, i0.a, null);
                                        c2962b12 = c2962b1;
                                        c2962b12.a(v0);
                                        accessibilityNodeInfo2.setLongClickable(false);
                                        obj3 = linkedHashMap.get(AbstractC6082nT1.c);
                                        if (obj3 == null) {
                                            obj3 = null;
                                        }
                                        i02 = (I0) obj3;
                                        if (i02 != null) {
                                            accessibilityNodeInfo2.setLongClickable(true);
                                            if (AbstractC8828yS2.a(c7581tT15)) {
                                                c2962b12.a(new V0(null, 32, i02.a, null));
                                            }
                                        }
                                        obj4 = linkedHashMap.get(AbstractC6082nT1.o);
                                        if (obj4 == null) {
                                            obj4 = null;
                                        }
                                        i03 = (I0) obj4;
                                        if (i03 != null) {
                                            c2962b12.a(new V0(null, 16384, i03.a, null));
                                        }
                                        if (AbstractC8828yS2.a(c7581tT15)) {
                                            Object obj20 = linkedHashMap.get(AbstractC6082nT1.i);
                                            if (obj20 == null) {
                                                obj20 = null;
                                            }
                                            I0 i04 = (I0) obj20;
                                            if (i04 != null) {
                                                c2962b12.a(new V0(null, 2097152, i04.a, null));
                                            }
                                            Object obj21 = linkedHashMap.get(AbstractC6082nT1.n);
                                            if (obj21 == null) {
                                                obj21 = null;
                                            }
                                            I0 i05 = (I0) obj21;
                                            if (i05 != null) {
                                                c2962b12.a(new V0(null, android.R.id.accessibilityActionImeEnter, i05.a, null));
                                            }
                                            Object obj22 = linkedHashMap.get(AbstractC6082nT1.p);
                                            if (obj22 == null) {
                                                obj22 = null;
                                            }
                                            I0 i06 = (I0) obj22;
                                            if (i06 != null) {
                                                c2962b12.a(new V0(null, 65536, i06.a, null));
                                            }
                                            Object obj23 = linkedHashMap.get(AbstractC6082nT1.q);
                                            if (obj23 == null) {
                                                obj23 = null;
                                            }
                                            I0 i07 = (I0) obj23;
                                            if (i07 != null && obtain.isFocused()) {
                                                ClipDescription primaryClipDescription = c4105fa.m5x98bdcad().a.getPrimaryClipDescription();
                                                if (primaryClipDescription != null ? primaryClipDescription.hasMimeType("text/*") : false) {
                                                    c2962b12.a(new V0(null, 32768, i07.a, null));
                                                }
                                            }
                                        }
                                        s = C7357sa.s(c7581tT15);
                                        if (!(s != null || s.length() == 0)) {
                                            obtain.setTextSelection(c7357sa.n(c7581tT15), c7357sa.m(c7581tT15));
                                            Object obj24 = linkedHashMap.get(AbstractC6082nT1.h);
                                            if (obj24 == null) {
                                                obj24 = null;
                                            }
                                            I0 i08 = (I0) obj24;
                                            c2962b12.a(new V0(null, 131072, i08 != null ? i08.a : null, null));
                                            accessibilityNodeInfo2.addAction(MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE);
                                            accessibilityNodeInfo2.addAction(512);
                                            accessibilityNodeInfo2.setMovementGranularities(11);
                                            Object obj25 = linkedHashMap.get(C8581xT1.a);
                                            if (obj25 == null) {
                                                obj25 = null;
                                            }
                                            List list5 = (List) obj25;
                                            if (list5 == null || list5.isEmpty()) {
                                                if (c6332oT14.N.containsKey(AbstractC6082nT1.a)) {
                                                    if (c7581tT15.d.N.containsKey(C8581xT1.x)) {
                                                    }
                                                    UD0 s2 = c7581tT15.c.s();
                                                    while (true) {
                                                        if (s2 == null) {
                                                            s2 = null;
                                                            break;
                                                        }
                                                        C6332oT1 o = s2.o();
                                                        if (o != null && o.O) {
                                                            if (o.N.containsKey(C8581xT1.x)) {
                                                                z3 = true;
                                                                if (!z3) {
                                                                    break;
                                                                }
                                                                s2 = s2.s();
                                                            }
                                                        }
                                                        z3 = false;
                                                        if (!z3) {
                                                        }
                                                    }
                                                    if (s2 != null) {
                                                        C6332oT1 o2 = s2.o();
                                                        if (o2 != null) {
                                                            Object obj26 = o2.N.get(C8581xT1.k);
                                                            if (obj26 == null) {
                                                                obj26 = null;
                                                            }
                                                            z2 = TX2.b(obj26, Boolean.TRUE);
                                                        } else {
                                                            z2 = false;
                                                        }
                                                    }
                                                    boolean z7 = false;
                                                    if (!z7) {
                                                        accessibilityNodeInfo2.setMovementGranularities(accessibilityNodeInfo2.getMovementGranularities() | 20);
                                                    }
                                                }
                                            }
                                        }
                                        i2 = Build.VERSION.SDK_INT;
                                        ArrayList arrayList2 = new ArrayList();
                                        arrayList2.add("androidx.compose.ui.semantics.id");
                                        e = c2962b12.e();
                                        if (!(e != null || e.length() == 0)) {
                                            if (c6332oT14.N.containsKey(AbstractC6082nT1.a)) {
                                                arrayList2.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                                            }
                                        }
                                        if (c6332oT14.N.containsKey(C8581xT1.t)) {
                                            arrayList2.add("androidx.compose.ui.semantics.testTag");
                                        }
                                        c2962b12.f(arrayList2);
                                        c5768mD1 = (C5768mD1) AbstractC2851aZ2.b(c6332oT14, C8581xT1.c);
                                        if (c5768mD1 != null) {
                                            AT1 at17 = AbstractC6082nT1.g;
                                            if (c6332oT14.N.containsKey(at17)) {
                                                c2962b12.g("android.widget.SeekBar");
                                            } else {
                                                c2962b12.g("android.widget.ProgressBar");
                                            }
                                            C5768mD1 c5768mD12 = C5768mD1.d;
                                            float f3 = c5768mD1.a;
                                            ZG zg = c5768mD1.b;
                                            if (c5768mD1 != c5768mD12) {
                                                c2962b12.h(new C2711a1(AccessibilityNodeInfo.RangeInfo.obtain(1, Float.valueOf(zg.a).floatValue(), Float.valueOf(zg.b).floatValue(), f3)));
                                            }
                                            if (c6332oT14.N.containsKey(at17) && AbstractC8828yS2.a(c7581tT15)) {
                                                if (f3 < BU2.e(Float.valueOf(zg.b).floatValue(), Float.valueOf(zg.a).floatValue())) {
                                                    c2962b12.a(V0.e);
                                                }
                                                if (f3 > BU2.h(Float.valueOf(zg.a).floatValue(), Float.valueOf(zg.b).floatValue())) {
                                                    c2962b12.a(V0.f);
                                                }
                                            }
                                        }
                                        AbstractC5358ka.a(c2962b12, c7581tT15);
                                        rk = (RK) AbstractC2851aZ2.b(c7581tT15.i(), C8581xT1.f);
                                        if (rk == null) {
                                            accessibilityNodeInfo2.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(rk.a, rk.b, false, 0));
                                        } else {
                                            ArrayList arrayList3 = new ArrayList();
                                            if (AbstractC2851aZ2.b(c7581tT15.i(), C8581xT1.e) != null) {
                                                List h2 = C7581tT1.h(c7581tT15, true, 4);
                                                int size8 = h2.size();
                                                for (int i22 = 0; i22 < size8; i22++) {
                                                    C7581tT1 c7581tT17 = (C7581tT1) h2.get(i22);
                                                    if (c7581tT17.i().N.containsKey(C8581xT1.A)) {
                                                        arrayList3.add(c7581tT17);
                                                    }
                                                }
                                            }
                                            if (!arrayList3.isEmpty()) {
                                                boolean a4 = AbstractC4465h03.a(arrayList3);
                                                accessibilityNodeInfo2.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(a4 ? 1 : arrayList3.size(), a4 ? arrayList3.size() : 1, false, 0));
                                            }
                                        }
                                        AbstractC8232w42.l(AbstractC2851aZ2.b(c7581tT15.i(), C8581xT1.g));
                                        j = c7581tT15.j();
                                        if (j != null && AbstractC2851aZ2.b(j.i(), C8581xT1.e) != null && ((rk2 = (RK) AbstractC2851aZ2.b(j.i(), C8581xT1.f)) == null || (rk2.a >= 0 && rk2.b >= 0))) {
                                            if (c7581tT15.i().N.containsKey(C8581xT1.A)) {
                                                ArrayList arrayList4 = new ArrayList();
                                                List h3 = C7581tT1.h(j, true, 4);
                                                int size9 = h3.size();
                                                int i23 = 0;
                                                int i24 = 0;
                                                while (i23 < size9) {
                                                    C7581tT1 c7581tT18 = (C7581tT1) h3.get(i23);
                                                    if (c7581tT18.i().N.containsKey(C8581xT1.A)) {
                                                        arrayList4.add(c7581tT18);
                                                        if (c7581tT18.c.t() < c7581tT15.c.t()) {
                                                            i4 = 1;
                                                            i24++;
                                                            i23 += i4;
                                                        }
                                                    }
                                                    i4 = 1;
                                                    i23 += i4;
                                                }
                                                if (!arrayList4.isEmpty()) {
                                                    boolean a5 = AbstractC4465h03.a(arrayList4);
                                                    int i25 = a5 ? 0 : i24;
                                                    int i26 = a5 ? i24 : 0;
                                                    Object obj27 = c7581tT15.i().N.get(C8581xT1.A);
                                                    Object obj28 = obj27;
                                                    if (obj27 == null) {
                                                        obj28 = Boolean.FALSE;
                                                    }
                                                    accessibilityNodeInfo2.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(i25, 1, i26, 1, false, ((Boolean) obj28).booleanValue()));
                                                }
                                            }
                                        }
                                        pp1 = (PP1) AbstractC2851aZ2.b(c6332oT14, C8581xT1.o);
                                        I0 i09 = (I0) AbstractC2851aZ2.b(c6332oT14, AbstractC6082nT1.d);
                                        if (pp1 != null && i09 != null) {
                                            if (!(AbstractC2851aZ2.b(c7581tT15.i(), C8581xT1.f) == null || AbstractC2851aZ2.b(c7581tT15.i(), C8581xT1.e) != null)) {
                                                c2962b12.g("android.widget.HorizontalScrollView");
                                            }
                                            if (((Number) pp1.b.a()).floatValue() > 0.0f) {
                                                accessibilityNodeInfo2.setScrollable(true);
                                            }
                                            if (AbstractC8828yS2.a(c7581tT15)) {
                                                if (C7357sa.y(pp1)) {
                                                    c2962b12.a(V0.e);
                                                    c2962b12.a(!AbstractC8828yS2.b(c7581tT15) ? V0.j : V0.h);
                                                }
                                                if (C7357sa.x(pp1)) {
                                                    c2962b12.a(V0.f);
                                                    c2962b12.a(!AbstractC8828yS2.b(c7581tT15) ? V0.h : V0.j);
                                                }
                                            }
                                        }
                                        pp12 = (PP1) AbstractC2851aZ2.b(c6332oT14, C8581xT1.p);
                                        if (pp12 != null && i09 != null) {
                                            if (!(AbstractC2851aZ2.b(c7581tT15.i(), C8581xT1.f) == null || AbstractC2851aZ2.b(c7581tT15.i(), C8581xT1.e) != null)) {
                                                c2962b12.g("android.widget.ScrollView");
                                            }
                                            if (((Number) pp12.b.a()).floatValue() > 0.0f) {
                                                accessibilityNodeInfo2.setScrollable(true);
                                            }
                                            if (AbstractC8828yS2.a(c7581tT15)) {
                                                if (C7357sa.y(pp12)) {
                                                    c2962b12.a(V0.e);
                                                    c2962b12.a(V0.i);
                                                }
                                                if (C7357sa.x(pp12)) {
                                                    c2962b12.a(V0.f);
                                                    c2962b12.a(V0.g);
                                                }
                                            }
                                        }
                                        if (i2 >= 29) {
                                            AbstractC5608la.a(c2962b12, c7581tT15);
                                        }
                                        CharSequence charSequence = (CharSequence) AbstractC2851aZ2.b(c7581tT15.l(), C8581xT1.d);
                                        if (i2 < 28) {
                                            accessibilityNodeInfo2.setPaneTitle(charSequence);
                                        } else {
                                            accessibilityNodeInfo2.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY", charSequence);
                                        }
                                        if (AbstractC8828yS2.a(c7581tT15)) {
                                            I0 i010 = (I0) AbstractC2851aZ2.b(c7581tT15.l(), AbstractC6082nT1.r);
                                            if (i010 != null) {
                                                c2962b12.a(new V0(262144, i010.a));
                                            }
                                            I0 i011 = (I0) AbstractC2851aZ2.b(c7581tT15.l(), AbstractC6082nT1.s);
                                            if (i011 != null) {
                                                c2962b12.a(new V0(524288, i011.a));
                                            }
                                            I0 i012 = (I0) AbstractC2851aZ2.b(c7581tT15.l(), AbstractC6082nT1.t);
                                            if (i012 != null) {
                                                c2962b12.a(new V0(1048576, i012.a));
                                            }
                                            C6332oT1 l = c7581tT15.l();
                                            AT1 at18 = AbstractC6082nT1.v;
                                            if (l.d(at18)) {
                                                List list6 = (List) c7581tT15.l().e(at18);
                                                int size10 = list6.size();
                                                C6372od1 c6372od1 = C7357sa.N;
                                                if (size10 >= c6372od1.b) {
                                                    throw new IllegalStateException(AbstractC5894mj.m(new StringBuilder("Can't have more than "), c6372od1.b, " custom actions for one widget"));
                                                }
                                                C8494x72 c8494x72 = new C8494x72(0);
                                                C8871yd1 c8871yd1 = AbstractC2886ai1.a;
                                                C8871yd1 c8871yd12 = new C8871yd1();
                                                C8494x72 c8494x722 = c7357sa.t;
                                                i3 = i;
                                                if (c8494x722.c(i3)) {
                                                    C6372od1 c6372od12 = new C6372od1();
                                                    int[] iArr = c6372od1.a;
                                                    int i27 = c6372od1.b;
                                                    for (int i28 = 0; i28 < i27; i28++) {
                                                        c6372od12.a(iArr[i28]);
                                                    }
                                                    ArrayList arrayList5 = new ArrayList();
                                                    if (list6.size() > 0) {
                                                        AbstractC8232w42.l(list6.get(0));
                                                        throw null;
                                                    }
                                                    if (arrayList5.size() > 0) {
                                                        AbstractC8232w42.l(arrayList5.get(0));
                                                        c6372od12.c(0);
                                                        throw null;
                                                    }
                                                } else if (list6.size() > 0) {
                                                    AbstractC8232w42.l(list6.get(0));
                                                    c6372od1.c(0);
                                                    throw null;
                                                }
                                                c7357sa.s.f(i3, c8494x72);
                                                c8494x722.f(i3, c8871yd12);
                                                boolean u = c7357sa.u(c7581tT15);
                                                if (Build.VERSION.SDK_INT >= 28) {
                                                    accessibilityNodeInfo2.setScreenReaderFocusable(u);
                                                } else {
                                                    Bundle extras2 = accessibilityNodeInfo2.getExtras();
                                                    if (extras2 != null) {
                                                        extras2.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", (u ? 1 : 0) | (extras2.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (-2)));
                                                    }
                                                }
                                                e2 = c7357sa.C.e(i3);
                                                if (e2 != -1) {
                                                    AbstractC0530Fc f4 = AbstractC3813eP2.f(c4105fa.getAndroidViewsHandler$ui_release(), e2);
                                                    if (f4 != null) {
                                                        accessibilityNodeInfo2.setTraversalBefore(f4);
                                                        c4105fa2 = c4105fa;
                                                    } else {
                                                        c4105fa2 = c4105fa;
                                                        accessibilityNodeInfo2.setTraversalBefore(c4105fa2, e2);
                                                    }
                                                    c7357sa.e(i3, c2962b12, c7357sa.E, null);
                                                } else {
                                                    c4105fa2 = c4105fa;
                                                }
                                                e3 = c7357sa.D.e(i3);
                                                if (e3 != -1 && (f = AbstractC3813eP2.f(c4105fa2.getAndroidViewsHandler$ui_release(), e3)) != null) {
                                                    accessibilityNodeInfo2.setTraversalAfter(f);
                                                    c7357sa.e(i3, c2962b12, c7357sa.F, null);
                                                }
                                                c2962b13 = c2962b12;
                                                if (c7357sa.p && i3 == c7357sa.n) {
                                                    c7357sa.o = c2962b13;
                                                }
                                                return c2962b13;
                                            }
                                        }
                                        i3 = i;
                                        boolean u2 = c7357sa.u(c7581tT15);
                                        if (Build.VERSION.SDK_INT >= 28) {
                                        }
                                        e2 = c7357sa.C.e(i3);
                                        if (e2 != -1) {
                                        }
                                        e3 = c7357sa.D.e(i3);
                                        if (e3 != -1) {
                                            accessibilityNodeInfo2.setTraversalAfter(f);
                                            c7357sa.e(i3, c2962b12, c7357sa.F, null);
                                        }
                                        c2962b13 = c2962b12;
                                        if (c7357sa.p) {
                                            c7357sa.o = c2962b13;
                                        }
                                        return c2962b13;
                                    }
                                }
                            }
                            z4 = true;
                            accessibilityNodeInfo2.setClickable(z4 || (z4 && !b));
                            if (AbstractC8828yS2.a(c7581tT15)) {
                                V0 v02 = new V0(null, 16, i0.a, null);
                                c2962b12 = c2962b1;
                                c2962b12.a(v02);
                                accessibilityNodeInfo2.setLongClickable(false);
                                obj3 = linkedHashMap.get(AbstractC6082nT1.c);
                                if (obj3 == null) {
                                }
                                i02 = (I0) obj3;
                                if (i02 != null) {
                                }
                                obj4 = linkedHashMap.get(AbstractC6082nT1.o);
                                if (obj4 == null) {
                                }
                                i03 = (I0) obj4;
                                if (i03 != null) {
                                }
                                if (AbstractC8828yS2.a(c7581tT15)) {
                                }
                                s = C7357sa.s(c7581tT15);
                                if (!(s != null || s.length() == 0)) {
                                }
                                i2 = Build.VERSION.SDK_INT;
                                ArrayList arrayList22 = new ArrayList();
                                arrayList22.add("androidx.compose.ui.semantics.id");
                                e = c2962b12.e();
                                if (!(e != null || e.length() == 0)) {
                                }
                                if (c6332oT14.N.containsKey(C8581xT1.t)) {
                                }
                                c2962b12.f(arrayList22);
                                c5768mD1 = (C5768mD1) AbstractC2851aZ2.b(c6332oT14, C8581xT1.c);
                                if (c5768mD1 != null) {
                                }
                                AbstractC5358ka.a(c2962b12, c7581tT15);
                                rk = (RK) AbstractC2851aZ2.b(c7581tT15.i(), C8581xT1.f);
                                if (rk == null) {
                                }
                                AbstractC8232w42.l(AbstractC2851aZ2.b(c7581tT15.i(), C8581xT1.g));
                                j = c7581tT15.j();
                                if (j != null) {
                                    if (c7581tT15.i().N.containsKey(C8581xT1.A)) {
                                    }
                                }
                                pp1 = (PP1) AbstractC2851aZ2.b(c6332oT14, C8581xT1.o);
                                I0 i092 = (I0) AbstractC2851aZ2.b(c6332oT14, AbstractC6082nT1.d);
                                if (pp1 != null) {
                                    if (!(AbstractC2851aZ2.b(c7581tT15.i(), C8581xT1.f) == null || AbstractC2851aZ2.b(c7581tT15.i(), C8581xT1.e) != null)) {
                                    }
                                    if (((Number) pp1.b.a()).floatValue() > 0.0f) {
                                    }
                                    if (AbstractC8828yS2.a(c7581tT15)) {
                                    }
                                }
                                pp12 = (PP1) AbstractC2851aZ2.b(c6332oT14, C8581xT1.p);
                                if (pp12 != null) {
                                    if (!(AbstractC2851aZ2.b(c7581tT15.i(), C8581xT1.f) == null || AbstractC2851aZ2.b(c7581tT15.i(), C8581xT1.e) != null)) {
                                    }
                                    if (((Number) pp12.b.a()).floatValue() > 0.0f) {
                                    }
                                    if (AbstractC8828yS2.a(c7581tT15)) {
                                    }
                                }
                                if (i2 >= 29) {
                                }
                                CharSequence charSequence2 = (CharSequence) AbstractC2851aZ2.b(c7581tT15.l(), C8581xT1.d);
                                if (i2 < 28) {
                                }
                                if (AbstractC8828yS2.a(c7581tT15)) {
                                }
                                i3 = i;
                                boolean u22 = c7357sa.u(c7581tT15);
                                if (Build.VERSION.SDK_INT >= 28) {
                                }
                                e2 = c7357sa.C.e(i3);
                                if (e2 != -1) {
                                }
                                e3 = c7357sa.D.e(i3);
                                if (e3 != -1) {
                                }
                                c2962b13 = c2962b12;
                                if (c7357sa.p) {
                                }
                                return c2962b13;
                            }
                        }
                        c2962b12 = c2962b1;
                        accessibilityNodeInfo2.setLongClickable(false);
                        obj3 = linkedHashMap.get(AbstractC6082nT1.c);
                        if (obj3 == null) {
                        }
                        i02 = (I0) obj3;
                        if (i02 != null) {
                        }
                        obj4 = linkedHashMap.get(AbstractC6082nT1.o);
                        if (obj4 == null) {
                        }
                        i03 = (I0) obj4;
                        if (i03 != null) {
                        }
                        if (AbstractC8828yS2.a(c7581tT15)) {
                        }
                        s = C7357sa.s(c7581tT15);
                        if (!(s != null || s.length() == 0)) {
                        }
                        i2 = Build.VERSION.SDK_INT;
                        ArrayList arrayList222 = new ArrayList();
                        arrayList222.add("androidx.compose.ui.semantics.id");
                        e = c2962b12.e();
                        if (!(e != null || e.length() == 0)) {
                        }
                        if (c6332oT14.N.containsKey(C8581xT1.t)) {
                        }
                        c2962b12.f(arrayList222);
                        c5768mD1 = (C5768mD1) AbstractC2851aZ2.b(c6332oT14, C8581xT1.c);
                        if (c5768mD1 != null) {
                        }
                        AbstractC5358ka.a(c2962b12, c7581tT15);
                        rk = (RK) AbstractC2851aZ2.b(c7581tT15.i(), C8581xT1.f);
                        if (rk == null) {
                        }
                        AbstractC8232w42.l(AbstractC2851aZ2.b(c7581tT15.i(), C8581xT1.g));
                        j = c7581tT15.j();
                        if (j != null) {
                        }
                        pp1 = (PP1) AbstractC2851aZ2.b(c6332oT14, C8581xT1.o);
                        I0 i0922 = (I0) AbstractC2851aZ2.b(c6332oT14, AbstractC6082nT1.d);
                        if (pp1 != null) {
                        }
                        pp12 = (PP1) AbstractC2851aZ2.b(c6332oT14, C8581xT1.p);
                        if (pp12 != null) {
                        }
                        if (i2 >= 29) {
                        }
                        CharSequence charSequence22 = (CharSequence) AbstractC2851aZ2.b(c7581tT15.l(), C8581xT1.d);
                        if (i2 < 28) {
                        }
                        if (AbstractC8828yS2.a(c7581tT15)) {
                        }
                        i3 = i;
                        boolean u222 = c7357sa.u(c7581tT15);
                        if (Build.VERSION.SDK_INT >= 28) {
                        }
                        e2 = c7357sa.C.e(i3);
                        if (e2 != -1) {
                        }
                        e3 = c7357sa.D.e(i3);
                        if (e3 != -1) {
                        }
                        c2962b13 = c2962b12;
                        if (c7357sa.p) {
                        }
                        return c2962b13;
                    }
                }
                z = false;
                accessibilityNodeInfo2.setVisibleToUser(z);
                obj = linkedHashMap.get(C8581xT1.j);
                if (obj == null) {
                }
                if (((C3040bK0) obj) != null) {
                }
                accessibilityNodeInfo2.setClickable(false);
                obj2 = linkedHashMap.get(AbstractC6082nT1.b);
                if (obj2 == null) {
                }
                i0 = (I0) obj2;
                if (i0 != null) {
                }
                c2962b12 = c2962b1;
                accessibilityNodeInfo2.setLongClickable(false);
                obj3 = linkedHashMap.get(AbstractC6082nT1.c);
                if (obj3 == null) {
                }
                i02 = (I0) obj3;
                if (i02 != null) {
                }
                obj4 = linkedHashMap.get(AbstractC6082nT1.o);
                if (obj4 == null) {
                }
                i03 = (I0) obj4;
                if (i03 != null) {
                }
                if (AbstractC8828yS2.a(c7581tT15)) {
                }
                s = C7357sa.s(c7581tT15);
                if (!(s != null || s.length() == 0)) {
                }
                i2 = Build.VERSION.SDK_INT;
                ArrayList arrayList2222 = new ArrayList();
                arrayList2222.add("androidx.compose.ui.semantics.id");
                e = c2962b12.e();
                if (!(e != null || e.length() == 0)) {
                }
                if (c6332oT14.N.containsKey(C8581xT1.t)) {
                }
                c2962b12.f(arrayList2222);
                c5768mD1 = (C5768mD1) AbstractC2851aZ2.b(c6332oT14, C8581xT1.c);
                if (c5768mD1 != null) {
                }
                AbstractC5358ka.a(c2962b12, c7581tT15);
                rk = (RK) AbstractC2851aZ2.b(c7581tT15.i(), C8581xT1.f);
                if (rk == null) {
                }
                AbstractC8232w42.l(AbstractC2851aZ2.b(c7581tT15.i(), C8581xT1.g));
                j = c7581tT15.j();
                if (j != null) {
                }
                pp1 = (PP1) AbstractC2851aZ2.b(c6332oT14, C8581xT1.o);
                I0 i09222 = (I0) AbstractC2851aZ2.b(c6332oT14, AbstractC6082nT1.d);
                if (pp1 != null) {
                }
                pp12 = (PP1) AbstractC2851aZ2.b(c6332oT14, C8581xT1.p);
                if (pp12 != null) {
                }
                if (i2 >= 29) {
                }
                CharSequence charSequence222 = (CharSequence) AbstractC2851aZ2.b(c7581tT15.l(), C8581xT1.d);
                if (i2 < 28) {
                }
                if (AbstractC8828yS2.a(c7581tT15)) {
                }
                i3 = i;
                boolean u2222 = c7357sa.u(c7581tT15);
                if (Build.VERSION.SDK_INT >= 28) {
                }
                e2 = c7357sa.C.e(i3);
                if (e2 != -1) {
                }
                e3 = c7357sa.D.e(i3);
                if (e3 != -1) {
                }
                c2962b13 = c2962b12;
                if (c7357sa.p) {
                }
                return c2962b13;
            }
        }
        i3 = i;
        c2962b13 = null;
        if (c7357sa.p) {
        }
        return c2962b13;
    }

    @Override // defpackage.C3463d1
    public final C2962b1 c() {
        return b(this.b.n);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:451:0x0632, code lost:
    
        if (r0 != 16) goto L407;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:21:0x0052. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0162 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x017a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01e4  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:165:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:222:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:457:0x06d7  */
    /* JADX WARN: Removed duplicated region for block: B:481:0x072c  */
    /* JADX WARN: Removed duplicated region for block: B:483:0x072e  */
    /* JADX WARN: Type inference failed for: r9v28, types: [O0, M0] */
    /* JADX WARN: Type inference failed for: r9v34, types: [P0, M0] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:132:0x015f -> B:76:0x0160). Please report as a decompilation issue!!! */
    @Override // defpackage.C3463d1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean d(int i, int i2, Bundle bundle) {
        boolean z;
        C7581tT1 c7581tT1;
        int i3;
        M0 m0;
        int i4;
        int i5;
        C2332Wk2 d;
        InterfaceC0439Ef0 interfaceC0439Ef0;
        int i6;
        int i7;
        InterfaceC0439Ef0 interfaceC0439Ef02;
        Integer num;
        Boolean bool;
        InterfaceC0439Ef0 interfaceC0439Ef03;
        InterfaceC0439Ef0 interfaceC0439Ef04;
        float f;
        float f2;
        I0 i0;
        InterfaceC0439Ef0 interfaceC0439Ef05;
        I0 i02;
        InterfaceC0439Ef0 interfaceC0439Ef06;
        InterfaceC0543Ff0 interfaceC0543Ff0;
        InterfaceC0439Ef0 interfaceC0439Ef07;
        InterfaceC0439Ef0 interfaceC0439Ef08;
        InterfaceC0439Ef0 interfaceC0439Ef09;
        InterfaceC0439Ef0 interfaceC0439Ef010;
        InterfaceC0439Ef0 interfaceC0439Ef011;
        InterfaceC0543Ff0 interfaceC0543Ff02;
        I0 i03;
        long j;
        PP1 pp1;
        PP1 pp12;
        float f3;
        float f4;
        float f5;
        InterfaceC0959Jf0 interfaceC0959Jf0;
        C6332oT1 c6332oT1;
        Object obj;
        C6332oT1 c6332oT12;
        I0 i04;
        InterfaceC0543Ff0 interfaceC0543Ff03;
        InterfaceC0439Ef0 interfaceC0439Ef012;
        InterfaceC0439Ef0 interfaceC0439Ef013;
        InterfaceC0439Ef0 interfaceC0439Ef014;
        InterfaceC0439Ef0 interfaceC0439Ef015;
        InterfaceC0439Ef0 interfaceC0439Ef016;
        List list;
        C7357sa c7357sa = this.b;
        C8081vT1 c8081vT1 = (C8081vT1) c7357sa.o().f(i);
        if (c8081vT1 == null || (c7581tT1 = c8081vT1.a) == null) {
            z = false;
        } else {
            C4105fa c4105fa = c7357sa.d;
            if (i2 == 64) {
                z = false;
                AccessibilityManager accessibilityManager = c7357sa.g;
                if (accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled() && (i3 = c7357sa.n) != i) {
                    if (i3 != Integer.MIN_VALUE) {
                        C7357sa.D(c7357sa, i3, 65536, null, 12);
                    }
                    c7357sa.n = i;
                    c4105fa.invalidate();
                    C7357sa.D(c7357sa, i, 32768, null, 12);
                    return true;
                }
            } else if (i2 != 128) {
                int i8 = c7581tT1.g;
                C6332oT1 c6332oT13 = c7581tT1.d;
                if (i2 != 256 && i2 != 512) {
                    if (i2 == 16384) {
                        I0 i05 = (I0) AbstractC2851aZ2.b(c6332oT13, AbstractC6082nT1.o);
                        if (i05 != null && (interfaceC0439Ef0 = (InterfaceC0439Ef0) i05.b) != null) {
                            return ((Boolean) interfaceC0439Ef0.a()).booleanValue();
                        }
                    } else {
                        if (i2 == 131072) {
                            if (bundle != null) {
                                i6 = -1;
                                i7 = bundle.getInt("ACTION_ARGUMENT_SELECTION_START_INT", -1);
                            } else {
                                i6 = -1;
                                i7 = -1;
                            }
                            boolean J = c7357sa.J(c7581tT1, i7, bundle != null ? bundle.getInt("ACTION_ARGUMENT_SELECTION_END_INT", i6) : -1, false);
                            if (J) {
                                C7357sa.D(c7357sa, c7357sa.z(i8), 0, null, 12);
                            }
                            return J;
                        }
                        if (!AbstractC8828yS2.a(c7581tT1)) {
                            return false;
                        }
                        if (i2 == 1) {
                            I0 i06 = (I0) AbstractC2851aZ2.b(c6332oT13, AbstractC6082nT1.u);
                            if (i06 != null && (interfaceC0439Ef02 = (InterfaceC0439Ef0) i06.b) != null) {
                                return ((Boolean) interfaceC0439Ef02.a()).booleanValue();
                            }
                        } else if (i2 != 2) {
                            switch (i2) {
                                case 16:
                                    I0 i07 = (I0) AbstractC2851aZ2.b(c6332oT13, AbstractC6082nT1.b);
                                    if (i07 == null || (interfaceC0439Ef03 = (InterfaceC0439Ef0) i07.b) == null) {
                                        num = null;
                                        bool = null;
                                    } else {
                                        bool = (Boolean) interfaceC0439Ef03.a();
                                        num = null;
                                    }
                                    C7357sa.D(c7357sa, i, 1, num, 12);
                                    if (bool != null) {
                                        return bool.booleanValue();
                                    }
                                    break;
                                case 32:
                                    I0 i08 = (I0) AbstractC2851aZ2.b(c6332oT13, AbstractC6082nT1.c);
                                    if (i08 != null && (interfaceC0439Ef04 = (InterfaceC0439Ef0) i08.b) != null) {
                                        return ((Boolean) interfaceC0439Ef04.a()).booleanValue();
                                    }
                                    break;
                                case 4096:
                                case 8192:
                                    boolean z2 = i2 == 4096;
                                    boolean z3 = i2 == 8192;
                                    boolean z4 = i2 == 16908345;
                                    boolean z5 = i2 == 16908347;
                                    boolean z6 = i2 == 16908344;
                                    boolean z7 = i2 == 16908346;
                                    boolean z8 = z4 || z5 || z2 || z3;
                                    boolean z9 = z6 || z7 || z2 || z3;
                                    if (z2 || z3) {
                                        C5768mD1 c5768mD1 = (C5768mD1) AbstractC2851aZ2.b(c6332oT13, C8581xT1.c);
                                        Object obj2 = c6332oT13.N.get(AbstractC6082nT1.g);
                                        if (obj2 == null) {
                                            obj2 = null;
                                        }
                                        I0 i09 = (I0) obj2;
                                        if (c5768mD1 != null && i09 != null) {
                                            ZG zg = c5768mD1.b;
                                            float f6 = zg.b;
                                            float f7 = zg.a;
                                            float e = BU2.e(f6, f7);
                                            float h = BU2.h(f7, zg.b);
                                            int i9 = c5768mD1.c;
                                            if (i9 > 0) {
                                                f = e - h;
                                                f2 = i9 + 1;
                                            } else {
                                                f = e - h;
                                                f2 = 20;
                                            }
                                            float f8 = f / f2;
                                            if (z3) {
                                                f8 = -f8;
                                            }
                                            InterfaceC0543Ff0 interfaceC0543Ff04 = (InterfaceC0543Ff0) i09.b;
                                            if (interfaceC0543Ff04 != null) {
                                                return ((Boolean) interfaceC0543Ff04.l(Float.valueOf(c5768mD1.a + f8))).booleanValue();
                                            }
                                            return false;
                                        }
                                    }
                                    long e2 = IY2.b((C5451kx0) c7581tT1.c.j0.c).e();
                                    ArrayList arrayList = new ArrayList();
                                    I0 i010 = (I0) AbstractC2851aZ2.b(c6332oT13, AbstractC6082nT1.A);
                                    Float f9 = (i010 == null || (interfaceC0543Ff0 = (InterfaceC0543Ff0) i010.b) == null || !((Boolean) interfaceC0543Ff0.l(arrayList)).booleanValue()) ? null : (Float) arrayList.get(0);
                                    AT1 at1 = AbstractC6082nT1.d;
                                    LinkedHashMap linkedHashMap = c6332oT13.N;
                                    Object obj3 = linkedHashMap.get(at1);
                                    if (obj3 == null) {
                                        obj3 = null;
                                    }
                                    I0 i011 = (I0) obj3;
                                    if (i011 == null) {
                                        return false;
                                    }
                                    Object obj4 = linkedHashMap.get(C8581xT1.o);
                                    if (obj4 == null) {
                                        obj4 = null;
                                    }
                                    PP1 pp13 = (PP1) obj4;
                                    InterfaceC0751Hf0 interfaceC0751Hf0 = i011.b;
                                    if (pp13 != null && z8) {
                                        float floatValue = f9 != null ? f9.floatValue() : C5716m02.d(e2);
                                        if (z4 || z3) {
                                            floatValue = -floatValue;
                                        }
                                        if (pp13.c) {
                                            floatValue = -floatValue;
                                        }
                                        if (AbstractC8828yS2.b(c7581tT1) && (z4 || z5)) {
                                            floatValue = -floatValue;
                                        }
                                        if (C7357sa.w(pp13, floatValue)) {
                                            AT1 at12 = AbstractC6082nT1.x;
                                            if (linkedHashMap.containsKey(at12) || linkedHashMap.containsKey(AbstractC6082nT1.z)) {
                                                if (floatValue > 0.0f) {
                                                    Object obj5 = linkedHashMap.get(AbstractC6082nT1.z);
                                                    i02 = (I0) (obj5 == null ? null : obj5);
                                                } else {
                                                    Object obj6 = linkedHashMap.get(at12);
                                                    i02 = (I0) (obj6 == null ? null : obj6);
                                                }
                                                if (i02 != null && (interfaceC0439Ef06 = (InterfaceC0439Ef0) i02.b) != null) {
                                                    return ((Boolean) interfaceC0439Ef06.a()).booleanValue();
                                                }
                                            } else {
                                                InterfaceC0959Jf0 interfaceC0959Jf02 = (InterfaceC0959Jf0) interfaceC0751Hf0;
                                                if (interfaceC0959Jf02 != null) {
                                                    return ((Boolean) interfaceC0959Jf02.j(Float.valueOf(floatValue), Float.valueOf(0.0f))).booleanValue();
                                                }
                                            }
                                        }
                                    }
                                    Object obj7 = linkedHashMap.get(C8581xT1.p);
                                    if (obj7 == null) {
                                        obj7 = null;
                                    }
                                    PP1 pp14 = (PP1) obj7;
                                    if (pp14 != null && z9) {
                                        float floatValue2 = f9 != null ? f9.floatValue() : C5716m02.b(e2);
                                        if (z6 || z3) {
                                            floatValue2 = -floatValue2;
                                        }
                                        if (pp14.c) {
                                            floatValue2 = -floatValue2;
                                        }
                                        if (C7357sa.w(pp14, floatValue2)) {
                                            AT1 at13 = AbstractC6082nT1.w;
                                            if (linkedHashMap.containsKey(at13) || linkedHashMap.containsKey(AbstractC6082nT1.y)) {
                                                if (floatValue2 > 0.0f) {
                                                    Object obj8 = linkedHashMap.get(AbstractC6082nT1.y);
                                                    i0 = (I0) (obj8 == null ? null : obj8);
                                                } else {
                                                    Object obj9 = linkedHashMap.get(at13);
                                                    i0 = (I0) (obj9 == null ? null : obj9);
                                                }
                                                if (i0 != null && (interfaceC0439Ef05 = (InterfaceC0439Ef0) i0.b) != null) {
                                                    return ((Boolean) interfaceC0439Ef05.a()).booleanValue();
                                                }
                                            } else {
                                                InterfaceC0959Jf0 interfaceC0959Jf03 = (InterfaceC0959Jf0) interfaceC0751Hf0;
                                                if (interfaceC0959Jf03 != null) {
                                                    return ((Boolean) interfaceC0959Jf03.j(Float.valueOf(0.0f), Float.valueOf(floatValue2))).booleanValue();
                                                }
                                            }
                                        }
                                    }
                                    break;
                                case 32768:
                                    I0 i012 = (I0) AbstractC2851aZ2.b(c6332oT13, AbstractC6082nT1.q);
                                    if (i012 == null || (interfaceC0439Ef07 = (InterfaceC0439Ef0) i012.b) == null) {
                                        return false;
                                    }
                                    return ((Boolean) interfaceC0439Ef07.a()).booleanValue();
                                case 65536:
                                    I0 i013 = (I0) AbstractC2851aZ2.b(c6332oT13, AbstractC6082nT1.p);
                                    if (i013 == null || (interfaceC0439Ef08 = (InterfaceC0439Ef0) i013.b) == null) {
                                        return false;
                                    }
                                    return ((Boolean) interfaceC0439Ef08.a()).booleanValue();
                                case 262144:
                                    I0 i014 = (I0) AbstractC2851aZ2.b(c6332oT13, AbstractC6082nT1.r);
                                    if (i014 == null || (interfaceC0439Ef09 = (InterfaceC0439Ef0) i014.b) == null) {
                                        return false;
                                    }
                                    return ((Boolean) interfaceC0439Ef09.a()).booleanValue();
                                case 524288:
                                    I0 i015 = (I0) AbstractC2851aZ2.b(c6332oT13, AbstractC6082nT1.s);
                                    if (i015 == null || (interfaceC0439Ef010 = (InterfaceC0439Ef0) i015.b) == null) {
                                        return false;
                                    }
                                    return ((Boolean) interfaceC0439Ef010.a()).booleanValue();
                                case 1048576:
                                    I0 i016 = (I0) AbstractC2851aZ2.b(c6332oT13, AbstractC6082nT1.t);
                                    if (i016 == null || (interfaceC0439Ef011 = (InterfaceC0439Ef0) i016.b) == null) {
                                        return false;
                                    }
                                    return ((Boolean) interfaceC0439Ef011.a()).booleanValue();
                                case 2097152:
                                    String string = bundle != null ? bundle.getString("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE") : null;
                                    I0 i017 = (I0) AbstractC2851aZ2.b(c6332oT13, AbstractC6082nT1.i);
                                    if (i017 == null || (interfaceC0543Ff02 = (InterfaceC0543Ff0) i017.b) == null) {
                                        return false;
                                    }
                                    if (string == null) {
                                        string = "";
                                    }
                                    return ((Boolean) interfaceC0543Ff02.l(new C9119zd(6, string, null))).booleanValue();
                                case android.R.id.accessibilityActionShowOnScreen:
                                    C7581tT1 j2 = c7581tT1.j();
                                    if (j2 != null && (c6332oT12 = j2.d) != null) {
                                        Object obj10 = c6332oT12.N.get(AbstractC6082nT1.d);
                                        if (obj10 == null) {
                                            obj10 = null;
                                        }
                                        i03 = (I0) obj10;
                                        while (j2 != null && i03 == null) {
                                            j2 = j2.j();
                                            if (j2 != null && (c6332oT1 = j2.d) != null) {
                                                obj = c6332oT1.N.get(AbstractC6082nT1.d);
                                                if (obj != null) {
                                                    obj = null;
                                                }
                                                i03 = (I0) obj;
                                            }
                                        }
                                        if (j2 != null) {
                                            return false;
                                        }
                                        UD0 ud0 = j2.c;
                                        WF1 b = IY2.b((C5451kx0) ud0.j0.c);
                                        GD0 k = ((C5451kx0) ud0.j0.c).k();
                                        WF1 l = b.l(k != null ? ((AbstractC8883yg1) k).W(0L) : 0L);
                                        AbstractC8883yg1 c = c7581tT1.c();
                                        if (c != null) {
                                            if (!c.Z0().Z) {
                                                c = null;
                                            }
                                            if (c != null) {
                                                j = c.W(0L);
                                                AbstractC8883yg1 c2 = c7581tT1.c();
                                                WF1 a = XU2.a(j, OX2.c(c2 != null ? c2.P : 0L));
                                                AT1 at14 = C8581xT1.o;
                                                C6332oT1 c6332oT14 = j2.d;
                                                pp1 = (PP1) AbstractC2851aZ2.b(c6332oT14, at14);
                                                Object obj11 = c6332oT14.N.get(C8581xT1.p);
                                                pp12 = (PP1) (obj11 != null ? obj11 : null);
                                                f3 = a.a - l.a;
                                                f4 = a.c - l.c;
                                                if (Math.signum(f3) == Math.signum(f4)) {
                                                    f3 = 0.0f;
                                                } else if (Math.abs(f3) >= Math.abs(f4)) {
                                                    f3 = f4;
                                                }
                                                if (pp1 != null && pp1.c) {
                                                    f3 = -f3;
                                                }
                                                if (AbstractC8828yS2.b(c7581tT1)) {
                                                    f3 = -f3;
                                                }
                                                float f10 = a.b - l.b;
                                                float f11 = a.d - l.d;
                                                f5 = Math.signum(f10) == Math.signum(f11) ? Math.abs(f10) < Math.abs(f11) ? f10 : f11 : 0.0f;
                                                if (pp12 != null && pp12.c) {
                                                    f5 = -f5;
                                                }
                                                if (i03 == null && (interfaceC0959Jf0 = (InterfaceC0959Jf0) i03.b) != null) {
                                                    return ((Boolean) interfaceC0959Jf0.j(Float.valueOf(f3), Float.valueOf(f5))).booleanValue();
                                                }
                                            }
                                        }
                                        j = 0;
                                        AbstractC8883yg1 c22 = c7581tT1.c();
                                        WF1 a2 = XU2.a(j, OX2.c(c22 != null ? c22.P : 0L));
                                        AT1 at142 = C8581xT1.o;
                                        C6332oT1 c6332oT142 = j2.d;
                                        pp1 = (PP1) AbstractC2851aZ2.b(c6332oT142, at142);
                                        Object obj112 = c6332oT142.N.get(C8581xT1.p);
                                        pp12 = (PP1) (obj112 != null ? obj112 : null);
                                        f3 = a2.a - l.a;
                                        f4 = a2.c - l.c;
                                        if (Math.signum(f3) == Math.signum(f4)) {
                                        }
                                        if (pp1 != null) {
                                            f3 = -f3;
                                        }
                                        if (AbstractC8828yS2.b(c7581tT1)) {
                                        }
                                        float f102 = a2.b - l.b;
                                        float f112 = a2.d - l.d;
                                        if (Math.signum(f102) == Math.signum(f112)) {
                                        }
                                        if (pp12 != null) {
                                            f5 = -f5;
                                        }
                                        return i03 == null ? false : false;
                                    }
                                    i03 = null;
                                    while (j2 != null) {
                                        j2 = j2.j();
                                        if (j2 != null) {
                                            obj = c6332oT1.N.get(AbstractC6082nT1.d);
                                            if (obj != null) {
                                            }
                                            i03 = (I0) obj;
                                        }
                                        i03 = null;
                                        while (j2 != null) {
                                        }
                                    }
                                    if (j2 != null) {
                                    }
                                    break;
                                case android.R.id.accessibilityActionSetProgress:
                                    if (bundle == null || !bundle.containsKey("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE") || (i04 = (I0) AbstractC2851aZ2.b(c6332oT13, AbstractC6082nT1.g)) == null || (interfaceC0543Ff03 = (InterfaceC0543Ff0) i04.b) == null) {
                                        return false;
                                    }
                                    return ((Boolean) interfaceC0543Ff03.l(Float.valueOf(bundle.getFloat("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE")))).booleanValue();
                                case android.R.id.accessibilityActionImeEnter:
                                    I0 i018 = (I0) AbstractC2851aZ2.b(c6332oT13, AbstractC6082nT1.n);
                                    if (i018 == null || (interfaceC0439Ef012 = (InterfaceC0439Ef0) i018.b) == null) {
                                        return false;
                                    }
                                    return ((Boolean) interfaceC0439Ef012.a()).booleanValue();
                                default:
                                    switch (i2) {
                                        case android.R.id.accessibilityActionScrollUp:
                                        case android.R.id.accessibilityActionScrollLeft:
                                        case android.R.id.accessibilityActionScrollDown:
                                        case android.R.id.accessibilityActionScrollRight:
                                            break;
                                        default:
                                            switch (i2) {
                                                case android.R.id.accessibilityActionPageUp:
                                                    I0 i019 = (I0) AbstractC2851aZ2.b(c6332oT13, AbstractC6082nT1.w);
                                                    if (i019 == null || (interfaceC0439Ef013 = (InterfaceC0439Ef0) i019.b) == null) {
                                                        return false;
                                                    }
                                                    return ((Boolean) interfaceC0439Ef013.a()).booleanValue();
                                                case android.R.id.accessibilityActionPageDown:
                                                    I0 i020 = (I0) AbstractC2851aZ2.b(c6332oT13, AbstractC6082nT1.y);
                                                    if (i020 == null || (interfaceC0439Ef014 = (InterfaceC0439Ef0) i020.b) == null) {
                                                        return false;
                                                    }
                                                    return ((Boolean) interfaceC0439Ef014.a()).booleanValue();
                                                case android.R.id.accessibilityActionPageLeft:
                                                    I0 i021 = (I0) AbstractC2851aZ2.b(c6332oT13, AbstractC6082nT1.x);
                                                    if (i021 == null || (interfaceC0439Ef015 = (InterfaceC0439Ef0) i021.b) == null) {
                                                        return false;
                                                    }
                                                    return ((Boolean) interfaceC0439Ef015.a()).booleanValue();
                                                case android.R.id.accessibilityActionPageRight:
                                                    I0 i022 = (I0) AbstractC2851aZ2.b(c6332oT13, AbstractC6082nT1.z);
                                                    if (i022 == null || (interfaceC0439Ef016 = (InterfaceC0439Ef0) i022.b) == null) {
                                                        return false;
                                                    }
                                                    return ((Boolean) interfaceC0439Ef016.a()).booleanValue();
                                                default:
                                                    C8494x72 c8494x72 = (C8494x72) c7357sa.s.d(i);
                                                    if (c8494x72 == null || ((CharSequence) c8494x72.d(i2)) == null || (list = (List) AbstractC2851aZ2.b(c6332oT13, AbstractC6082nT1.v)) == null || list.size() <= 0) {
                                                        return false;
                                                    }
                                                    AbstractC8232w42.l(list.get(0));
                                                    throw null;
                                            }
                                    }
                            }
                        } else if (TX2.b(AbstractC2851aZ2.b(c6332oT13, C8581xT1.k), Boolean.TRUE)) {
                            ((b) c4105fa.getFocusOwner()).a(8, false, true);
                            return true;
                        }
                    }
                    return false;
                }
                if (bundle != null) {
                    int i10 = bundle.getInt("ACTION_ARGUMENT_MOVEMENT_GRANULARITY_INT");
                    boolean z10 = bundle.getBoolean("ACTION_ARGUMENT_EXTEND_SELECTION_BOOLEAN");
                    boolean z11 = i2 == 256;
                    Integer num2 = c7357sa.v;
                    if (num2 == null || i8 != num2.intValue()) {
                        c7357sa.u = -1;
                        c7357sa.v = Integer.valueOf(i8);
                    }
                    String s = C7357sa.s(c7581tT1);
                    if (s != null && s.length() != 0) {
                        String s2 = C7357sa.s(c7581tT1);
                        if (s2 != null && s2.length() != 0) {
                            if (i10 == 1) {
                                Locale locale = c4105fa.getContext().getResources().getConfiguration().locale;
                                if (N0.e == null) {
                                    N0 n0 = new N0(0);
                                    n0.d = BreakIterator.getCharacterInstance(locale);
                                    N0.e = n0;
                                }
                                N0 n02 = N0.e;
                                n02.e(s2);
                                m0 = n02;
                            } else if (i10 != 2) {
                                if (i10 != 4) {
                                    if (i10 == 8) {
                                        if (P0.c == null) {
                                            P0.c = new M0();
                                        }
                                        P0 p0 = P0.c;
                                        p0.a = s2;
                                        m0 = p0;
                                    }
                                }
                                if (c6332oT13.N.containsKey(AbstractC6082nT1.a) && (d = AbstractC3813eP2.d(c6332oT13)) != null) {
                                    if (i10 == 4) {
                                        if (N0.g == null) {
                                            N0.g = new N0(2);
                                        }
                                        N0 n03 = N0.g;
                                        n03.a = s2;
                                        n03.d = d;
                                        m0 = n03;
                                    } else {
                                        if (O0.e == null) {
                                            ?? m02 = new M0();
                                            new Rect();
                                            O0.e = m02;
                                        }
                                        O0 o0 = O0.e;
                                        o0.a = s2;
                                        o0.c = d;
                                        o0.d = c7581tT1;
                                        m0 = o0;
                                    }
                                }
                            } else {
                                Locale locale2 = c4105fa.getContext().getResources().getConfiguration().locale;
                                if (N0.f == null) {
                                    N0 n04 = new N0(1);
                                    n04.d = BreakIterator.getWordInstance(locale2);
                                    N0.f = n04;
                                }
                                N0 n05 = N0.f;
                                n05.e(s2);
                                m0 = n05;
                            }
                            if (m0 != null) {
                                int m = c7357sa.m(c7581tT1);
                                if (m == -1) {
                                    m = z11 ? 0 : s.length();
                                }
                                int[] a3 = z11 ? m0.a(m) : m0.c(m);
                                if (a3 != null) {
                                    int i11 = a3[0];
                                    int i12 = a3[1];
                                    if (z10) {
                                        if (!c6332oT13.N.containsKey(C8581xT1.a)) {
                                            if (c6332oT13.N.containsKey(C8581xT1.x)) {
                                                i4 = c7357sa.n(c7581tT1);
                                                if (i4 == -1) {
                                                    i4 = z11 ? i11 : i12;
                                                }
                                                i5 = z11 ? i12 : i11;
                                                c7357sa.z = new C6358oa(c7581tT1, !z11 ? 256 : 512, i10, i11, i12, SystemClock.uptimeMillis());
                                                c7357sa.J(c7581tT1, i4, i5, true);
                                                return true;
                                            }
                                        }
                                    }
                                    i4 = z11 ? i12 : i11;
                                    i5 = i4;
                                    c7357sa.z = new C6358oa(c7581tT1, !z11 ? 256 : 512, i10, i11, i12, SystemClock.uptimeMillis());
                                    c7357sa.J(c7581tT1, i4, i5, true);
                                    return true;
                                }
                            }
                            return false;
                        }
                        m0 = null;
                        if (m0 != null) {
                        }
                        return false;
                    }
                }
                z = false;
            } else {
                z = false;
                if (c7357sa.n == i) {
                    c7357sa.n = Integer.MIN_VALUE;
                    c7357sa.o = null;
                    c4105fa.invalidate();
                    C7357sa.D(c7357sa, i, 65536, null, 12);
                    return true;
                }
            }
        }
        return z;
    }
}
