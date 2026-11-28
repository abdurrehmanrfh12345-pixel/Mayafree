package defpackage;

import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.R;
import com.google.crypto.tink.shaded.protobuf.Reader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/* renamed from: sa */
/* loaded from: classes.dex */
public final class C7357sa extends L0 {
    public static final C6372od1 N;
    public C6622pd1 A;
    public final C6872qd1 B;
    public final C6122nd1 C;
    public final C6122nd1 D;
    public final String E;
    public final String F;
    public final C0556Fi1 G;
    public final C6622pd1 H;
    public C7831uT1 I;
    public boolean J;
    public final Q9 K;
    public final ArrayList L;
    public final C6858qa M;
    public final C4105fa d;
    public int e = Integer.MIN_VALUE;
    public final C6858qa f = new C6858qa(this, 0);
    public final AccessibilityManager g;
    public long h;
    public final AccessibilityManagerAccessibilityStateChangeListenerC4607ha i;
    public final AccessibilityManagerTouchExplorationStateChangeListenerC4858ia j;
    public List k;
    public final Handler l;
    public final C5858ma m;
    public int n;
    public C2962b1 o;
    public boolean p;
    public final C6622pd1 q;
    public final C6622pd1 r;
    public final C8494x72 s;
    public final C8494x72 t;
    public int u;
    public Integer v;
    public final C5890mi w;
    public final C4181ft x;
    public boolean y;
    public C6358oa z;

    static {
        int[] iArr = {R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31};
        int i = AbstractC7954uy0.a;
        C6372od1 c6372od1 = new C6372od1(32);
        int i2 = c6372od1.b;
        if (i2 < 0) {
            StringBuilder h = AbstractC1815Rl1.h("Index ", i2, " must be in 0..");
            h.append(c6372od1.b);
            throw new IndexOutOfBoundsException(h.toString());
        }
        int i3 = i2 + 32;
        c6372od1.b(i3);
        int[] iArr2 = c6372od1.a;
        int i4 = c6372od1.b;
        if (i2 != i4) {
            AbstractC6140ni.g(i3, i2, i4, iArr2, iArr2);
        }
        AbstractC6140ni.j(i2, 0, 12, iArr, iArr2);
        c6372od1.b += 32;
        N = c6372od1;
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [ha] */
    /* JADX WARN: Type inference failed for: r2v4, types: [ia] */
    public C7357sa(C4105fa c4105fa) {
        this.d = c4105fa;
        AccessibilityManager accessibilityManager = (AccessibilityManager) c4105fa.getContext().getSystemService("accessibility");
        this.g = accessibilityManager;
        this.h = 100L;
        this.i = new AccessibilityManager.AccessibilityStateChangeListener() { // from class: ha
            @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
            public final void onAccessibilityStateChanged(boolean z) {
                C7357sa c7357sa = C7357sa.this;
                c7357sa.k = z ? c7357sa.g.getEnabledAccessibilityServiceList(-1) : H30.N;
            }
        };
        this.j = new AccessibilityManager.TouchExplorationStateChangeListener() { // from class: ia
            @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
            public final void onTouchExplorationStateChanged(boolean z) {
                C7357sa c7357sa = C7357sa.this;
                c7357sa.k = c7357sa.g.getEnabledAccessibilityServiceList(-1);
            }
        };
        this.k = accessibilityManager.getEnabledAccessibilityServiceList(-1);
        this.l = new Handler(Looper.getMainLooper());
        this.m = new C5858ma(this);
        this.n = Integer.MIN_VALUE;
        this.q = new C6622pd1();
        this.r = new C6622pd1();
        this.s = new C8494x72(0);
        this.t = new C8494x72(0);
        this.u = -1;
        this.w = new C5890mi(0);
        this.x = AbstractC5607lZ2.a(1, 0, 6);
        this.y = true;
        C6622pd1 c6622pd1 = AbstractC8204vy0.a;
        this.A = c6622pd1;
        this.B = new C6872qd1();
        this.C = new C6122nd1();
        this.D = new C6122nd1();
        this.E = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALBEFORE_VAL";
        this.F = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALAFTER_VAL";
        this.G = new C0556Fi1(17);
        this.H = new C6622pd1();
        this.I = new C7831uT1(c4105fa.getSemanticsOwner().a(), c6622pd1);
        c4105fa.addOnAttachStateChangeListener(new ViewOnAttachStateChangeListenerC5107ja(this, 0));
        this.K = new Q9(this, 1);
        this.L = new ArrayList();
        this.M = new C6858qa(this, 1);
    }

    public static /* synthetic */ void D(C7357sa c7357sa, int i, int i2, Integer num, int i3) {
        if ((i3 & 4) != 0) {
            num = null;
        }
        c7357sa.C(i, i2, num, null);
    }

    public static CharSequence L(CharSequence charSequence) {
        if (charSequence.length() != 0) {
            int i = 100000;
            if (charSequence.length() > 100000) {
                if (Character.isHighSurrogate(charSequence.charAt(99999)) && Character.isLowSurrogate(charSequence.charAt(100000))) {
                    i = 99999;
                }
                return charSequence.subSequence(0, i);
            }
        }
        return charSequence;
    }

    public static boolean p(C7581tT1 c7581tT1) {
        EnumC6409om2 enumC6409om2 = (EnumC6409om2) AbstractC2851aZ2.b(c7581tT1.d, C8581xT1.B);
        AT1 at1 = C8581xT1.s;
        C6332oT1 c6332oT1 = c7581tT1.d;
        JL1 jl1 = (JL1) AbstractC2851aZ2.b(c6332oT1, at1);
        boolean z = enumC6409om2 != null;
        Object obj = c6332oT1.N.get(C8581xT1.A);
        if (obj == null) {
            obj = null;
        }
        if (((Boolean) obj) != null) {
            return jl1 != null ? JL1.a(jl1.a, 4) : false ? z : true;
        }
        return z;
    }

    public static C9119zd r(C7581tT1 c7581tT1) {
        C9119zd c9119zd = (C9119zd) AbstractC2851aZ2.b(c7581tT1.d, C8581xT1.x);
        List list = (List) AbstractC2851aZ2.b(c7581tT1.d, C8581xT1.u);
        return c9119zd == null ? list != null ? (C9119zd) SK.M(list) : null : c9119zd;
    }

    public static String s(C7581tT1 c7581tT1) {
        C9119zd c9119zd;
        if (c7581tT1 == null) {
            return null;
        }
        AT1 at1 = C8581xT1.a;
        C6332oT1 c6332oT1 = c7581tT1.d;
        if (c6332oT1.N.containsKey(at1)) {
            return FZ2.c((List) c6332oT1.e(at1), ",", null, 62);
        }
        AT1 at12 = C8581xT1.x;
        LinkedHashMap linkedHashMap = c6332oT1.N;
        if (linkedHashMap.containsKey(at12)) {
            C9119zd c9119zd2 = (C9119zd) AbstractC2851aZ2.b(c6332oT1, at12);
            if (c9119zd2 != null) {
                return c9119zd2.N;
            }
            return null;
        }
        Object obj = linkedHashMap.get(C8581xT1.u);
        if (obj == null) {
            obj = null;
        }
        List list = (List) obj;
        if (list == null || (c9119zd = (C9119zd) SK.M(list)) == null) {
            return null;
        }
        return c9119zd.N;
    }

    public static final boolean w(PP1 pp1, float f) {
        InterfaceC0439Ef0 interfaceC0439Ef0 = pp1.a;
        return (f < 0.0f && ((Number) interfaceC0439Ef0.a()).floatValue() > 0.0f) || (f > 0.0f && ((Number) interfaceC0439Ef0.a()).floatValue() < ((Number) pp1.b.a()).floatValue());
    }

    public static final boolean x(PP1 pp1) {
        InterfaceC0439Ef0 interfaceC0439Ef0 = pp1.a;
        float floatValue = ((Number) interfaceC0439Ef0.a()).floatValue();
        boolean z = pp1.c;
        return (floatValue > 0.0f && !z) || (((Number) interfaceC0439Ef0.a()).floatValue() < ((Number) pp1.b.a()).floatValue() && z);
    }

    public static final boolean y(PP1 pp1) {
        InterfaceC0439Ef0 interfaceC0439Ef0 = pp1.a;
        float floatValue = ((Number) interfaceC0439Ef0.a()).floatValue();
        float floatValue2 = ((Number) pp1.b.a()).floatValue();
        boolean z = pp1.c;
        return (floatValue < floatValue2 && !z) || (((Number) interfaceC0439Ef0.a()).floatValue() > 0.0f && z);
    }

    public final void A(C7581tT1 c7581tT1, C7831uT1 c7831uT1) {
        int[] iArr = AbstractC0307Cy0.a;
        C6872qd1 c6872qd1 = new C6872qd1();
        List h = C7581tT1.h(c7581tT1, true, 4);
        int size = h.size();
        int i = 0;
        while (true) {
            UD0 ud0 = c7581tT1.c;
            if (i >= size) {
                C6872qd1 c6872qd12 = c7831uT1.b;
                int[] iArr2 = c6872qd12.b;
                long[] jArr = c6872qd12.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i2 = 0;
                    while (true) {
                        long j = jArr[i2];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i3 = 8 - ((~(i2 - length)) >>> 31);
                            for (int i4 = 0; i4 < i3; i4++) {
                                if ((j & 255) < 128 && !c6872qd1.c(iArr2[(i2 << 3) + i4])) {
                                    v(ud0);
                                    return;
                                }
                                j >>= 8;
                            }
                            if (i3 != 8) {
                                break;
                            }
                        }
                        if (i2 == length) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
                List h2 = C7581tT1.h(c7581tT1, true, 4);
                int size2 = h2.size();
                for (int i5 = 0; i5 < size2; i5++) {
                    C7581tT1 c7581tT12 = (C7581tT1) h2.get(i5);
                    if (o().b(c7581tT12.g)) {
                        A(c7581tT12, (C7831uT1) this.H.f(c7581tT12.g));
                    }
                }
                return;
            }
            C7581tT1 c7581tT13 = (C7581tT1) h.get(i);
            if (o().b(c7581tT13.g)) {
                C6872qd1 c6872qd13 = c7831uT1.b;
                int i6 = c7581tT13.g;
                if (!c6872qd13.c(i6)) {
                    v(ud0);
                    return;
                }
                c6872qd1.a(i6);
            }
            i++;
        }
    }

    public final boolean B(AccessibilityEvent accessibilityEvent) {
        if (!t()) {
            return false;
        }
        if (accessibilityEvent.getEventType() == 2048 || accessibilityEvent.getEventType() == 32768) {
            this.p = true;
        }
        try {
            return ((Boolean) this.f.l(accessibilityEvent)).booleanValue();
        } finally {
            this.p = false;
        }
    }

    public final boolean C(int i, int i2, Integer num, List list) {
        if (i == Integer.MIN_VALUE || !t()) {
            return false;
        }
        AccessibilityEvent j = j(i, i2);
        if (num != null) {
            j.setContentChangeTypes(num.intValue());
        }
        if (list != null) {
            j.setContentDescription(FZ2.c(list, ",", null, 62));
        }
        Trace.beginSection("sendEvent");
        try {
            return B(j);
        } finally {
            Trace.endSection();
        }
    }

    public final void E(int i, String str, int i2) {
        AccessibilityEvent j = j(z(i), 32);
        j.setContentChangeTypes(i2);
        if (str != null) {
            j.getText().add(str);
        }
        B(j);
    }

    public final void F(int i) {
        C6358oa c6358oa = this.z;
        if (c6358oa != null) {
            C7581tT1 c7581tT1 = (C7581tT1) c6358oa.f;
            if (i != c7581tT1.g) {
                return;
            }
            if (SystemClock.uptimeMillis() - c6358oa.b <= 1000) {
                AccessibilityEvent j = j(z(c7581tT1.g), 131072);
                j.setFromIndex(c6358oa.d);
                j.setToIndex(c6358oa.e);
                j.setAction(c6358oa.a);
                j.setMovementGranularity(c6358oa.c);
                j.getText().add(s(c7581tT1));
                B(j);
            }
        }
        this.z = null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:89:0x0590, code lost:
    
        if (r1 != false) goto L491;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0588, code lost:
    
        if (r3 != null) goto L508;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x058d, code lost:
    
        if (r3 == null) goto L508;
     */
    /* JADX WARN: Removed duplicated region for block: B:223:0x00fe A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0123  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void G(C6622pd1 c6622pd1) {
        ArrayList arrayList;
        int[] iArr;
        long[] jArr;
        int i;
        int i2;
        ArrayList arrayList2;
        int[] iArr2;
        long[] jArr2;
        int i3;
        int i4;
        int i5;
        int i6;
        XP1 xp1;
        boolean z;
        AT1 at1;
        AT1 at12;
        int i7;
        ArrayList arrayList3;
        int[] iArr3;
        long[] jArr3;
        int i8;
        C7831uT1 c7831uT1;
        int i9;
        C7581tT1 c7581tT1;
        int i10;
        int i11;
        int i12;
        C7831uT1 c7831uT12;
        int i13;
        int i14;
        AccessibilityEvent k;
        String str;
        XP1 xp12;
        boolean z2;
        C6622pd1 c6622pd12 = c6622pd1;
        ArrayList arrayList4 = this.L;
        ArrayList arrayList5 = new ArrayList(arrayList4);
        arrayList4.clear();
        int[] iArr4 = c6622pd12.b;
        long[] jArr4 = c6622pd12.a;
        int length = jArr4.length - 2;
        if (length < 0) {
            return;
        }
        int i15 = 0;
        while (true) {
            long j = jArr4[i15];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i16 = 8;
                int i17 = 8 - ((~(i15 - length)) >>> 31);
                long j2 = j;
                int i18 = 0;
                while (i18 < i17) {
                    if ((j2 & 255) < 128) {
                        int i19 = iArr4[(i15 << 3) + i18];
                        C7831uT1 c7831uT13 = (C7831uT1) this.H.f(i19);
                        if (c7831uT13 != null) {
                            C8081vT1 c8081vT1 = (C8081vT1) c6622pd12.f(i19);
                            C7581tT1 c7581tT12 = c8081vT1 != null ? c8081vT1.a : null;
                            if (c7581tT12 == null) {
                                EX2.f("no value for specified key");
                                throw null;
                            }
                            C6332oT1 c6332oT1 = c7581tT12.d;
                            Iterator it = c6332oT1.iterator();
                            boolean z3 = false;
                            while (true) {
                                boolean hasNext = it.hasNext();
                                C6332oT1 c6332oT12 = c7831uT13.a;
                                if (hasNext) {
                                    Map.Entry entry = (Map.Entry) it.next();
                                    Object key = entry.getKey();
                                    C7831uT1 c7831uT14 = c7831uT13;
                                    AT1 at13 = C8581xT1.o;
                                    if (TX2.b(key, at13)) {
                                        i6 = i18;
                                    } else {
                                        i6 = i18;
                                        if (!TX2.b(entry.getKey(), C8581xT1.p)) {
                                            z = false;
                                            if (!z || !TX2.b(entry.getValue(), AbstractC2851aZ2.b(c6332oT12, (AT1) entry.getKey()))) {
                                                at1 = (AT1) entry.getKey();
                                                at12 = C8581xT1.d;
                                                if (TX2.b(at1, at12)) {
                                                    if (TX2.b(at1, C8581xT1.b) ? true : TX2.b(at1, C8581xT1.B)) {
                                                        D(this, z(i19), 2048, 64, 8);
                                                        D(this, z(i19), 2048, 0, 8);
                                                        arrayList3 = arrayList5;
                                                        iArr3 = iArr4;
                                                        jArr3 = jArr4;
                                                        i8 = length;
                                                        c7831uT1 = c7831uT14;
                                                        i9 = i6;
                                                        c7581tT1 = c7581tT12;
                                                        i10 = i19;
                                                        i11 = 8;
                                                        i7 = i17;
                                                    } else {
                                                        int i20 = i17;
                                                        int i21 = 8;
                                                        if (TX2.b(at1, C8581xT1.c)) {
                                                            D(this, z(i19), 2048, 64, 8);
                                                            D(this, z(i19), 2048, 0, 8);
                                                            arrayList3 = arrayList5;
                                                            iArr3 = iArr4;
                                                            jArr3 = jArr4;
                                                            i8 = length;
                                                            c7831uT1 = c7831uT14;
                                                            i9 = i6;
                                                            c7581tT1 = c7581tT12;
                                                            i10 = i19;
                                                        } else {
                                                            AT1 at14 = C8581xT1.A;
                                                            boolean b = TX2.b(at1, at14);
                                                            UD0 ud0 = c7581tT12.c;
                                                            arrayList3 = arrayList5;
                                                            LinkedHashMap linkedHashMap = c6332oT1.N;
                                                            iArr3 = iArr4;
                                                            if (b) {
                                                                Object obj = linkedHashMap.get(C8581xT1.s);
                                                                if (obj == null) {
                                                                    obj = null;
                                                                }
                                                                JL1 jl1 = (JL1) obj;
                                                                if (jl1 == null ? false : JL1.a(jl1.a, 4)) {
                                                                    Object obj2 = linkedHashMap.get(at14);
                                                                    if (obj2 == null) {
                                                                        obj2 = null;
                                                                    }
                                                                    if (TX2.b(obj2, Boolean.TRUE)) {
                                                                        AccessibilityEvent j3 = j(z(i19), 4);
                                                                        C7581tT1 c7581tT13 = new C7581tT1(c7581tT12.a, true, ud0, c6332oT1);
                                                                        List list = (List) AbstractC2851aZ2.b(c7581tT13.i(), C8581xT1.a);
                                                                        String c = list != null ? FZ2.c(list, ",", null, 62) : null;
                                                                        List list2 = (List) AbstractC2851aZ2.b(c7581tT13.i(), C8581xT1.u);
                                                                        String c2 = list2 != null ? FZ2.c(list2, ",", null, 62) : null;
                                                                        if (c != null) {
                                                                            j3.setContentDescription(c);
                                                                        }
                                                                        if (c2 != null) {
                                                                            j3.getText().add(c2);
                                                                        }
                                                                        B(j3);
                                                                    } else {
                                                                        i21 = 8;
                                                                        D(this, z(i19), 2048, 0, 8);
                                                                    }
                                                                } else {
                                                                    i21 = 8;
                                                                    D(this, z(i19), 2048, 64, 8);
                                                                    D(this, z(i19), 2048, 0, 8);
                                                                }
                                                                c7581tT1 = c7581tT12;
                                                                i10 = i19;
                                                                jArr3 = jArr4;
                                                                i8 = length;
                                                                c7831uT1 = c7831uT14;
                                                                i9 = i6;
                                                            } else if (TX2.b(at1, C8581xT1.a)) {
                                                                C(z(i19), 2048, 4, (List) entry.getValue());
                                                            } else {
                                                                AT1 at15 = C8581xT1.x;
                                                                String str2 = "";
                                                                if (TX2.b(at1, at15)) {
                                                                    if (linkedHashMap.containsKey(AbstractC6082nT1.i)) {
                                                                        C9119zd c9119zd = (C9119zd) AbstractC2851aZ2.b(c6332oT12, at15);
                                                                        if (c9119zd == null) {
                                                                            c9119zd = "";
                                                                        }
                                                                        CharSequence charSequence = (C9119zd) AbstractC2851aZ2.b(c6332oT1, at15);
                                                                        if (charSequence == null) {
                                                                            charSequence = "";
                                                                        }
                                                                        CharSequence L = L(charSequence);
                                                                        int length2 = c9119zd.length();
                                                                        int length3 = charSequence.length();
                                                                        int i22 = length2 > length3 ? length3 : length2;
                                                                        C7581tT1 c7581tT14 = c7581tT12;
                                                                        int i23 = 0;
                                                                        while (true) {
                                                                            jArr3 = jArr4;
                                                                            if (i23 >= i22) {
                                                                                i8 = length;
                                                                                break;
                                                                            }
                                                                            i8 = length;
                                                                            if (c9119zd.charAt(i23) != charSequence.charAt(i23)) {
                                                                                break;
                                                                            }
                                                                            i23++;
                                                                            jArr4 = jArr3;
                                                                            length = i8;
                                                                        }
                                                                        int i24 = 0;
                                                                        while (i24 < i22 - i23) {
                                                                            int i25 = i22;
                                                                            if (c9119zd.charAt((length2 - 1) - i24) != charSequence.charAt((length3 - 1) - i24)) {
                                                                                break;
                                                                            }
                                                                            i24++;
                                                                            i22 = i25;
                                                                        }
                                                                        int i26 = (length2 - i24) - i23;
                                                                        int i27 = (length3 - i24) - i23;
                                                                        AT1 at16 = C8581xT1.C;
                                                                        LinkedHashMap linkedHashMap2 = c6332oT12.N;
                                                                        boolean containsKey = linkedHashMap2.containsKey(at16);
                                                                        boolean containsKey2 = linkedHashMap.containsKey(at16);
                                                                        boolean containsKey3 = linkedHashMap2.containsKey(C8581xT1.x);
                                                                        boolean z4 = containsKey3 && !containsKey && containsKey2;
                                                                        boolean z5 = containsKey3 && containsKey && !containsKey2;
                                                                        if (z4 || z5) {
                                                                            int z6 = z(i19);
                                                                            Integer valueOf = Integer.valueOf(length3);
                                                                            c7581tT1 = c7581tT14;
                                                                            c7831uT12 = c7831uT14;
                                                                            i12 = i19;
                                                                            i9 = i6;
                                                                            i13 = i20;
                                                                            i14 = 8;
                                                                            k = k(z6, 0, 0, valueOf, L);
                                                                        } else {
                                                                            AccessibilityEvent j4 = j(z(i19), 16);
                                                                            j4.setFromIndex(i23);
                                                                            j4.setRemovedCount(i26);
                                                                            j4.setAddedCount(i27);
                                                                            j4.setBeforeText(c9119zd);
                                                                            j4.getText().add(L);
                                                                            i12 = i19;
                                                                            k = j4;
                                                                            c7831uT12 = c7831uT14;
                                                                            i9 = i6;
                                                                            i13 = i20;
                                                                            c7581tT1 = c7581tT14;
                                                                            i14 = 8;
                                                                        }
                                                                        k.setClassName("android.widget.EditText");
                                                                        B(k);
                                                                        if (z4 || z5) {
                                                                            long j5 = ((C4904il2) c6332oT1.e(C8581xT1.y)).a;
                                                                            k.setFromIndex((int) (j5 >> 32));
                                                                            k.setToIndex((int) (j5 & 4294967295L));
                                                                            B(k);
                                                                        }
                                                                    } else {
                                                                        c7581tT1 = c7581tT12;
                                                                        i12 = i19;
                                                                        jArr3 = jArr4;
                                                                        i8 = length;
                                                                        c7831uT12 = c7831uT14;
                                                                        i9 = i6;
                                                                        i13 = i20;
                                                                        i14 = 8;
                                                                        D(this, z(i12), 2048, 2, 8);
                                                                    }
                                                                    i10 = i12;
                                                                    c7831uT1 = c7831uT12;
                                                                    i7 = i13;
                                                                    i11 = i14;
                                                                } else {
                                                                    c7581tT1 = c7581tT12;
                                                                    i10 = i19;
                                                                    jArr3 = jArr4;
                                                                    i8 = length;
                                                                    i9 = i6;
                                                                    AT1 at17 = C8581xT1.y;
                                                                    boolean b2 = TX2.b(at1, at17);
                                                                    int i28 = c7581tT1.g;
                                                                    if (b2) {
                                                                        C9119zd c9119zd2 = (C9119zd) AbstractC2851aZ2.b(c6332oT1, at15);
                                                                        if (c9119zd2 != null && (str = c9119zd2.N) != null) {
                                                                            str2 = str;
                                                                        }
                                                                        C4904il2 c4904il2 = (C4904il2) c6332oT1.e(at17);
                                                                        int z7 = z(i10);
                                                                        long j6 = c4904il2.a;
                                                                        c7831uT1 = c7831uT14;
                                                                        i11 = 8;
                                                                        B(k(z7, Integer.valueOf((int) (j6 >> 32)), Integer.valueOf((int) (j6 & 4294967295L)), Integer.valueOf(str2.length()), L(str2)));
                                                                        F(i28);
                                                                        i7 = i20;
                                                                        i10 = i10;
                                                                    } else {
                                                                        i7 = i20;
                                                                        c7831uT1 = c7831uT14;
                                                                        i11 = 8;
                                                                        if (TX2.b(at1, at13) ? true : TX2.b(at1, C8581xT1.p)) {
                                                                            v(ud0);
                                                                            int size = arrayList4.size();
                                                                            int i29 = 0;
                                                                            while (true) {
                                                                                if (i29 >= size) {
                                                                                    xp12 = null;
                                                                                    break;
                                                                                } else {
                                                                                    if (((XP1) arrayList4.get(i29)).N == i10) {
                                                                                        xp12 = (XP1) arrayList4.get(i29);
                                                                                        break;
                                                                                    }
                                                                                    i29++;
                                                                                }
                                                                            }
                                                                            Object obj3 = linkedHashMap.get(at13);
                                                                            if (obj3 == null) {
                                                                                obj3 = null;
                                                                            }
                                                                            xp12.R = (PP1) obj3;
                                                                            Object obj4 = linkedHashMap.get(C8581xT1.p);
                                                                            if (obj4 == null) {
                                                                                obj4 = null;
                                                                            }
                                                                            xp12.S = (PP1) obj4;
                                                                            if (xp12.O.contains(xp12)) {
                                                                                this.d.getSnapshotObserver().a(xp12, this.M, new D1(3, xp12, this));
                                                                            }
                                                                        } else if (TX2.b(at1, C8581xT1.k)) {
                                                                            if (((Boolean) entry.getValue()).booleanValue()) {
                                                                                B(j(z(i28), 8));
                                                                            }
                                                                            D(this, z(i28), 2048, 0, 8);
                                                                        } else {
                                                                            AT1 at18 = AbstractC6082nT1.v;
                                                                            if (TX2.b(at1, at18)) {
                                                                                List list3 = (List) c6332oT1.e(at18);
                                                                                List list4 = (List) AbstractC2851aZ2.b(c6332oT12, at18);
                                                                                if (list4 != null) {
                                                                                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                                                                                    if (list3.size() > 0) {
                                                                                        AbstractC8232w42.l(list3.get(0));
                                                                                        throw null;
                                                                                    }
                                                                                    LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                                                                                    if (list4.size() > 0) {
                                                                                        AbstractC8232w42.l(list4.get(0));
                                                                                        throw null;
                                                                                    }
                                                                                    if (!linkedHashSet.containsAll(linkedHashSet2) || !linkedHashSet2.containsAll(linkedHashSet)) {
                                                                                        z3 = true;
                                                                                    }
                                                                                    z3 = false;
                                                                                } else if (!list3.isEmpty()) {
                                                                                    z3 = true;
                                                                                    i17 = i7;
                                                                                    i16 = 8;
                                                                                    c7831uT13 = c7831uT1;
                                                                                    i18 = i9;
                                                                                    arrayList5 = arrayList3;
                                                                                    jArr4 = jArr3;
                                                                                    length = i8;
                                                                                    i19 = i10;
                                                                                    c7581tT12 = c7581tT1;
                                                                                    iArr4 = iArr3;
                                                                                }
                                                                            } else {
                                                                                if (entry.getValue() instanceof I0) {
                                                                                    I0 i0 = (I0) entry.getValue();
                                                                                    Object b3 = AbstractC2851aZ2.b(c6332oT12, (AT1) entry.getKey());
                                                                                    if (i0 != b3) {
                                                                                        if (b3 instanceof I0) {
                                                                                            I0 i02 = (I0) b3;
                                                                                            if (TX2.b(i0.a, i02.a)) {
                                                                                                InterfaceC0751Hf0 interfaceC0751Hf0 = i02.b;
                                                                                                InterfaceC0751Hf0 interfaceC0751Hf02 = i0.b;
                                                                                                if (interfaceC0751Hf02 == null) {
                                                                                                }
                                                                                                if (interfaceC0751Hf02 != null) {
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        z2 = false;
                                                                                    }
                                                                                    z2 = true;
                                                                                }
                                                                                z3 = true;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            c7581tT1 = c7581tT12;
                                                            i10 = i19;
                                                            jArr3 = jArr4;
                                                            i8 = length;
                                                            c7831uT1 = c7831uT14;
                                                            i9 = i6;
                                                            i7 = i20;
                                                            i11 = 8;
                                                        }
                                                        i11 = i21;
                                                        i7 = i20;
                                                    }
                                                } else {
                                                    String str3 = (String) entry.getValue();
                                                    if (c6332oT12.N.containsKey(at12)) {
                                                        E(i19, str3, 8);
                                                        i7 = i17;
                                                        arrayList3 = arrayList5;
                                                        iArr3 = iArr4;
                                                        jArr3 = jArr4;
                                                        i8 = length;
                                                        c7831uT1 = c7831uT14;
                                                        i9 = i6;
                                                        c7581tT1 = c7581tT12;
                                                        i10 = i19;
                                                        i11 = 8;
                                                    }
                                                }
                                                i19 = i10;
                                                i17 = i7;
                                                c7581tT12 = c7581tT1;
                                                i16 = i11;
                                                c7831uT13 = c7831uT1;
                                                i18 = i9;
                                                arrayList5 = arrayList3;
                                                iArr4 = iArr3;
                                                jArr4 = jArr3;
                                                length = i8;
                                            }
                                            i7 = i17;
                                            arrayList3 = arrayList5;
                                            iArr3 = iArr4;
                                            jArr3 = jArr4;
                                            i8 = length;
                                            c7831uT1 = c7831uT14;
                                            i9 = i6;
                                            i11 = 8;
                                            c7581tT1 = c7581tT12;
                                            i10 = i19;
                                            i19 = i10;
                                            i17 = i7;
                                            c7581tT12 = c7581tT1;
                                            i16 = i11;
                                            c7831uT13 = c7831uT1;
                                            i18 = i9;
                                            arrayList5 = arrayList3;
                                            iArr4 = iArr3;
                                            jArr4 = jArr3;
                                            length = i8;
                                        }
                                    }
                                    int size2 = arrayList5.size();
                                    int i30 = 0;
                                    while (true) {
                                        if (i30 >= size2) {
                                            xp1 = null;
                                            break;
                                        }
                                        int i31 = size2;
                                        if (((XP1) arrayList5.get(i30)).N == i19) {
                                            xp1 = (XP1) arrayList5.get(i30);
                                            break;
                                        } else {
                                            i30++;
                                            size2 = i31;
                                        }
                                    }
                                    if (xp1 != null) {
                                        z = false;
                                    } else {
                                        xp1 = new XP1(i19, arrayList4);
                                        z = true;
                                    }
                                    arrayList4.add(xp1);
                                    if (!z) {
                                    }
                                    at1 = (AT1) entry.getKey();
                                    at12 = C8581xT1.d;
                                    if (TX2.b(at1, at12)) {
                                    }
                                    i19 = i10;
                                    i17 = i7;
                                    c7581tT12 = c7581tT1;
                                    i16 = i11;
                                    c7831uT13 = c7831uT1;
                                    i18 = i9;
                                    arrayList5 = arrayList3;
                                    iArr4 = iArr3;
                                    jArr4 = jArr3;
                                    length = i8;
                                } else {
                                    i2 = i18;
                                    arrayList2 = arrayList5;
                                    iArr2 = iArr4;
                                    jArr2 = jArr4;
                                    i3 = length;
                                    C7581tT1 c7581tT15 = c7581tT12;
                                    int i32 = i19;
                                    i4 = i16;
                                    i5 = i17;
                                    if (!z3) {
                                        Iterator it2 = c6332oT12.iterator();
                                        while (true) {
                                            if (!it2.hasNext()) {
                                                z3 = false;
                                                break;
                                            }
                                            if (!c7581tT15.i().N.containsKey((AT1) ((Map.Entry) it2.next()).getKey())) {
                                                z3 = true;
                                                break;
                                            }
                                        }
                                    }
                                    if (z3) {
                                        D(this, z(i32), 2048, 0, i4);
                                    }
                                }
                            }
                        }
                    }
                    i2 = i18;
                    arrayList2 = arrayList5;
                    iArr2 = iArr4;
                    jArr2 = jArr4;
                    i3 = length;
                    i4 = i16;
                    i5 = i17;
                    j2 >>= i4;
                    i18 = i2 + 1;
                    c6622pd12 = c6622pd1;
                    i17 = i5;
                    i16 = i4;
                    arrayList5 = arrayList2;
                    iArr4 = iArr2;
                    jArr4 = jArr2;
                    length = i3;
                }
                arrayList = arrayList5;
                iArr = iArr4;
                jArr = jArr4;
                int i33 = length;
                if (i17 != i16) {
                    return;
                } else {
                    i = i33;
                }
            } else {
                arrayList = arrayList5;
                iArr = iArr4;
                jArr = jArr4;
                i = length;
            }
            if (i15 == i) {
                return;
            }
            i15++;
            c6622pd12 = c6622pd1;
            length = i;
            arrayList5 = arrayList;
            iArr4 = iArr;
            jArr4 = jArr;
        }
    }

    public final void H(UD0 ud0, C6872qd1 c6872qd1) {
        C6332oT1 o;
        if (ud0.E() && !this.d.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().containsKey(ud0)) {
            UD0 ud02 = null;
            if (!ud0.j0.f(8)) {
                ud0 = ud0.s();
                while (true) {
                    if (ud0 == null) {
                        ud0 = null;
                        break;
                    } else if (ud0.j0.f(8)) {
                        break;
                    } else {
                        ud0 = ud0.s();
                    }
                }
            }
            if (ud0 == null || (o = ud0.o()) == null) {
                return;
            }
            if (!o.O) {
                UD0 s = ud0.s();
                while (true) {
                    if (s == null) {
                        break;
                    }
                    C6332oT1 o2 = s.o();
                    boolean z = false;
                    if (o2 != null && o2.O) {
                        z = true;
                    }
                    if (z) {
                        ud02 = s;
                        break;
                    }
                    s = s.s();
                }
                if (ud02 != null) {
                    ud0 = ud02;
                }
            }
            int i = ud0.O;
            if (c6872qd1.a(i)) {
                D(this, z(i), 2048, 1, 8);
            }
        }
    }

    public final void I(UD0 ud0) {
        if (ud0.E() && !this.d.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().containsKey(ud0)) {
            int i = ud0.O;
            PP1 pp1 = (PP1) this.q.f(i);
            PP1 pp12 = (PP1) this.r.f(i);
            if (pp1 == null && pp12 == null) {
                return;
            }
            AccessibilityEvent j = j(i, 4096);
            if (pp1 != null) {
                j.setScrollX((int) ((Number) pp1.a.a()).floatValue());
                j.setMaxScrollX((int) ((Number) pp1.b.a()).floatValue());
            }
            if (pp12 != null) {
                j.setScrollY((int) ((Number) pp12.a.a()).floatValue());
                j.setMaxScrollY((int) ((Number) pp12.b.a()).floatValue());
            }
            B(j);
        }
    }

    public final boolean J(C7581tT1 c7581tT1, int i, int i2, boolean z) {
        String s;
        C6332oT1 c6332oT1 = c7581tT1.d;
        AT1 at1 = AbstractC6082nT1.h;
        if (c6332oT1.N.containsKey(at1) && AbstractC8828yS2.a(c7581tT1)) {
            InterfaceC1063Kf0 interfaceC1063Kf0 = (InterfaceC1063Kf0) ((I0) c7581tT1.d.e(at1)).b;
            if (interfaceC1063Kf0 != null) {
                return ((Boolean) interfaceC1063Kf0.i(Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z))).booleanValue();
            }
            return false;
        }
        if ((i == i2 && i2 == this.u) || (s = s(c7581tT1)) == null) {
            return false;
        }
        if (i < 0 || i != i2 || i2 > s.length()) {
            i = -1;
        }
        this.u = i;
        boolean z2 = s.length() > 0;
        int i3 = c7581tT1.g;
        B(k(z(i3), z2 ? Integer.valueOf(this.u) : null, z2 ? Integer.valueOf(this.u) : null, z2 ? Integer.valueOf(s.length()) : null, s));
        F(i3);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00ce A[LOOP:1: B:8:0x002f->B:26:0x00ce, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00d1 A[EDGE_INSN: B:27:0x00d1->B:34:0x00d1 BREAK  A[LOOP:1: B:8:0x002f->B:26:0x00ce], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ArrayList K(ArrayList arrayList, boolean z) {
        int i = 1;
        C6622pd1 c6622pd1 = AbstractC8204vy0.a;
        C6622pd1 c6622pd12 = new C6622pd1();
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            l((C7581tT1) arrayList.get(i2), arrayList2, c6622pd12);
        }
        ArrayList arrayList3 = new ArrayList();
        int l = TK.l(arrayList2);
        if (l >= 0) {
            int i3 = 0;
            while (true) {
                C7581tT1 c7581tT1 = (C7581tT1) arrayList2.get(i3);
                if (i3 != 0) {
                    WF1 f = c7581tT1.f();
                    WF1 f2 = c7581tT1.f();
                    float f3 = f.b;
                    float f4 = f2.d;
                    boolean z2 = f3 >= f4;
                    int l2 = TK.l(arrayList3);
                    if (l2 >= 0) {
                        int i4 = 0;
                        while (true) {
                            WF1 wf1 = (WF1) ((C1727Qp1) arrayList3.get(i4)).N;
                            float f5 = wf1.b;
                            float f6 = wf1.d;
                            boolean z3 = f5 >= f6;
                            if (!z2 && !z3 && Math.max(f3, f5) < Math.min(f4, f6)) {
                                arrayList3.set(i4, new C1727Qp1(new WF1(Math.max(wf1.a, 0.0f), Math.max(wf1.b, f3), Math.min(wf1.c, Float.POSITIVE_INFINITY), Math.min(f6, f4)), ((C1727Qp1) arrayList3.get(i4)).O));
                                ((List) ((C1727Qp1) arrayList3.get(i4)).O).add(c7581tT1);
                                break;
                            }
                            if (i4 == l2) {
                                break;
                            }
                            i4++;
                        }
                        if (i3 != l) {
                            break;
                        }
                        i3++;
                    }
                }
                arrayList3.add(new C1727Qp1(c7581tT1.f(), TK.o(c7581tT1)));
                if (i3 != l) {
                }
            }
        }
        XK.v(arrayList3, C6108na.d);
        ArrayList arrayList4 = new ArrayList();
        int size2 = arrayList3.size();
        for (int i5 = 0; i5 < size2; i5++) {
            C1727Qp1 c1727Qp1 = (C1727Qp1) arrayList3.get(i5);
            XK.v((List) c1727Qp1.O, new C7107ra(new C7107ra(z ? C6108na.c : C6108na.b), i));
            arrayList4.addAll((Collection) c1727Qp1.O);
        }
        int i6 = 0;
        XK.v(arrayList4, new C4356ga(0));
        while (i6 <= TK.l(arrayList4)) {
            List list = (List) c6622pd12.f(((C7581tT1) arrayList4.get(i6)).g);
            if (list != null) {
                if (u((C7581tT1) arrayList4.get(i6))) {
                    i6++;
                } else {
                    arrayList4.remove(i6);
                }
                arrayList4.addAll(i6, list);
                i6 += list.size();
            } else {
                i6++;
            }
        }
        return arrayList4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x0143, code lost:
    
        r28 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0151, code lost:
    
        if (((r0 & ((~r0) << 6)) & (-9187201950435737472L)) == 0) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0153, code lost:
    
        r24 = -1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void M() {
        C7357sa c7357sa;
        long[] jArr;
        int[] iArr;
        long[] jArr2;
        int i;
        int i2;
        int[] iArr2;
        int i3;
        int i4;
        C6332oT1 c6332oT1;
        C6872qd1 c6872qd1 = new C6872qd1();
        C6872qd1 c6872qd12 = this.B;
        int[] iArr3 = c6872qd12.b;
        long[] jArr3 = c6872qd12.a;
        int length = jArr3.length - 2;
        C6622pd1 c6622pd1 = this.H;
        char c = 7;
        long j = -9187201950435737472L;
        int i5 = 8;
        if (length >= 0) {
            int i6 = 0;
            while (true) {
                long j2 = jArr3[i6];
                if ((((~j2) << c) & j2 & j) != j) {
                    int i7 = 8 - ((~(i6 - length)) >>> 31);
                    for (int i8 = 0; i8 < i7; i8++) {
                        if ((j2 & 255) < 128) {
                            int i9 = iArr3[(i6 << 3) + i8];
                            C8081vT1 c8081vT1 = (C8081vT1) o().f(i9);
                            C7581tT1 c7581tT1 = c8081vT1 != null ? c8081vT1.a : null;
                            if (c7581tT1 != null) {
                                if (c7581tT1.d.N.containsKey(C8581xT1.d)) {
                                }
                            }
                            c6872qd1.a(i9);
                            C7831uT1 c7831uT1 = (C7831uT1) c6622pd1.f(i9);
                            if (c7831uT1 != null && (c6332oT1 = c7831uT1.a) != null) {
                                Object obj = c6332oT1.N.get(C8581xT1.d);
                                r20 = obj != 0 ? obj : null;
                            }
                            E(i9, r20, 32);
                        }
                        j2 >>= 8;
                    }
                    if (i7 != 8) {
                        break;
                    }
                }
                if (i6 == length) {
                    break;
                }
                i6++;
                c = 7;
                j = -9187201950435737472L;
            }
        }
        int[] iArr4 = c6872qd1.b;
        long[] jArr4 = c6872qd1.a;
        int length2 = jArr4.length - 2;
        if (length2 >= 0) {
            int i10 = 0;
            while (true) {
                long j3 = jArr4[i10];
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i11 = 8 - ((~(i10 - length2)) >>> 31);
                    int i12 = 0;
                    while (i12 < i11) {
                        if ((j3 & 255) < 128) {
                            int i13 = iArr4[(i10 << 3) + i12];
                            int hashCode = Integer.hashCode(i13) * (-862048943);
                            int i14 = hashCode ^ (hashCode << 16);
                            int i15 = i14 & 127;
                            int i16 = c6872qd12.c;
                            int i17 = (i14 >>> 7) & i16;
                            int i18 = 0;
                            while (true) {
                                long[] jArr5 = c6872qd12.a;
                                int i19 = i17 >> 3;
                                jArr2 = jArr4;
                                int i20 = (i17 & 7) << 3;
                                long j4 = (jArr5[i19] >>> i20) | ((jArr5[i19 + 1] << (64 - i20)) & ((-i20) >> 63));
                                iArr2 = iArr4;
                                i = length2;
                                long j5 = (i15 * 72340172838076673L) ^ j4;
                                long j6 = (j5 - 72340172838076673L) & (~j5) & (-9187201950435737472L);
                                while (true) {
                                    if (j6 == 0) {
                                        break;
                                    }
                                    i4 = (i17 + (Long.numberOfTrailingZeros(j6) >> 3)) & i16;
                                    int i21 = i15;
                                    if (c6872qd12.b[i4] == i13) {
                                        break;
                                    }
                                    j6 &= j6 - 1;
                                    i15 = i21;
                                }
                                i18 += 8;
                                i17 = (i17 + i18) & i16;
                                iArr4 = iArr2;
                                length2 = i;
                                jArr4 = jArr2;
                                i15 = i3;
                            }
                            int i22 = i4;
                            if (i22 >= 0) {
                                c6872qd12.f(i22);
                            }
                            i2 = 8;
                        } else {
                            jArr2 = jArr4;
                            i = length2;
                            i2 = i5;
                            iArr2 = iArr4;
                        }
                        j3 >>= i2;
                        i12++;
                        iArr4 = iArr2;
                        length2 = i;
                        jArr4 = jArr2;
                        i5 = i2;
                    }
                    jArr = jArr4;
                    int i23 = length2;
                    int i24 = i5;
                    iArr = iArr4;
                    if (i11 != i24) {
                        break;
                    } else {
                        length2 = i23;
                    }
                } else {
                    jArr = jArr4;
                    iArr = iArr4;
                }
                if (i10 == length2) {
                    break;
                }
                i10++;
                iArr4 = iArr;
                jArr4 = jArr;
                i5 = 8;
            }
        }
        c6622pd1.a();
        C6622pd1 o = o();
        int[] iArr5 = o.b;
        Object[] objArr = o.c;
        long[] jArr6 = o.a;
        int length3 = jArr6.length - 2;
        if (length3 >= 0) {
            int i25 = 0;
            while (true) {
                long j7 = jArr6[i25];
                if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i26 = 8 - ((~(i25 - length3)) >>> 31);
                    for (int i27 = 0; i27 < i26; i27++) {
                        if ((j7 & 255) < 128) {
                            int i28 = (i25 << 3) + i27;
                            int i29 = iArr5[i28];
                            C8081vT1 c8081vT12 = (C8081vT1) objArr[i28];
                            C6332oT1 c6332oT12 = c8081vT12.a.d;
                            AT1 at1 = C8581xT1.d;
                            boolean containsKey = c6332oT12.N.containsKey(at1);
                            C7581tT1 c7581tT12 = c8081vT12.a;
                            if (containsKey && c6872qd12.a(i29)) {
                                E(i29, (String) c7581tT12.d.e(at1), 16);
                            }
                            c6622pd1.i(i29, new C7831uT1(c7581tT12, o()));
                        }
                        j7 >>= 8;
                    }
                    c7357sa = this;
                    if (i26 != 8) {
                        break;
                    }
                } else {
                    c7357sa = this;
                }
                if (i25 == length3) {
                    break;
                } else {
                    i25++;
                }
            }
        } else {
            c7357sa = this;
        }
        c7357sa.I = new C7831uT1(c7357sa.d.getSemanticsOwner().a(), o());
    }

    @Override // defpackage.L0
    public final C3463d1 a(View view) {
        return this.m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e(int i, C2962b1 c2962b1, String str, Bundle bundle) {
        C7581tT1 c7581tT1;
        C2332Wk2 d;
        RectF rectF;
        C8081vT1 c8081vT1 = (C8081vT1) o().f(i);
        if (c8081vT1 == null || (c7581tT1 = c8081vT1.a) == null) {
            return;
        }
        String s = s(c7581tT1);
        boolean b = TX2.b(str, this.E);
        AccessibilityNodeInfo accessibilityNodeInfo = c2962b1.a;
        if (b) {
            int e = this.C.e(i);
            if (e != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, e);
                return;
            }
            return;
        }
        if (TX2.b(str, this.F)) {
            int e2 = this.D.e(i);
            if (e2 != -1) {
                accessibilityNodeInfo.getExtras().putInt(str, e2);
                return;
            }
            return;
        }
        AT1 at1 = AbstractC6082nT1.a;
        C6332oT1 c6332oT1 = c7581tT1.d;
        AbstractC8883yg1 abstractC8883yg1 = null;
        if (!c6332oT1.N.containsKey(at1) || bundle == null || !TX2.b(str, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY")) {
            AT1 at12 = C8581xT1.t;
            LinkedHashMap linkedHashMap = c6332oT1.N;
            if (!linkedHashMap.containsKey(at12) || bundle == null || !TX2.b(str, "androidx.compose.ui.semantics.testTag")) {
                if (TX2.b(str, "androidx.compose.ui.semantics.id")) {
                    accessibilityNodeInfo.getExtras().putInt(str, c7581tT1.g);
                    return;
                }
                return;
            } else {
                Object obj = linkedHashMap.get(at12);
                String str2 = (String) (obj == null ? null : obj);
                if (str2 != null) {
                    accessibilityNodeInfo.getExtras().putCharSequence(str, str2);
                    return;
                }
                return;
            }
        }
        int i2 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX", -1);
        int i3 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH", -1);
        if (i3 <= 0 || i2 < 0) {
            return;
        }
        if (i2 < (s != null ? s.length() : Reader.READ_DONE) && (d = AbstractC3813eP2.d(c6332oT1)) != null) {
            ArrayList arrayList = new ArrayList();
            int i4 = 0;
            while (i4 < i3) {
                int i5 = i2 + i4;
                if (i5 >= d.a.a.N.length()) {
                    arrayList.add(abstractC8883yg1);
                } else {
                    WF1 b2 = d.b(i5);
                    AbstractC8883yg1 c = c7581tT1.c();
                    long j = 0;
                    if (c != null) {
                        if (!c.Z0().Z) {
                            c = abstractC8883yg1;
                        }
                        if (c != null) {
                            j = c.W(0L);
                        }
                    }
                    WF1 l = b2.l(j);
                    WF1 e3 = c7581tT1.e();
                    WF1 h = l.j(e3) ? l.h(e3) : abstractC8883yg1;
                    if (h != 0) {
                        long a = HO2.a(h.a, h.b);
                        C4105fa c4105fa = this.d;
                        long o = c4105fa.o(a);
                        long o2 = c4105fa.o(HO2.a(h.c, h.d));
                        rectF = new RectF(C7891ui1.e(o), C7891ui1.f(o), C7891ui1.e(o2), C7891ui1.f(o2));
                    } else {
                        rectF = null;
                    }
                    arrayList.add(rectF);
                }
                i4++;
                abstractC8883yg1 = null;
            }
            accessibilityNodeInfo.getExtras().putParcelableArray(str, (Parcelable[]) arrayList.toArray(new RectF[0]));
        }
    }

    public final Rect f(C8081vT1 c8081vT1) {
        Rect rect = c8081vT1.b;
        long a = HO2.a(rect.left, rect.top);
        C4105fa c4105fa = this.d;
        long o = c4105fa.o(a);
        long o2 = c4105fa.o(HO2.a(rect.right, rect.bottom));
        return new Rect((int) Math.floor(C7891ui1.e(o)), (int) Math.floor(C7891ui1.f(o)), (int) Math.ceil(C7891ui1.e(o2)), (int) Math.ceil(C7891ui1.f(o2)));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0067 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0074 A[Catch: all -> 0x0031, TRY_LEAVE, TryCatch #0 {all -> 0x0031, blocks: (B:12:0x002c, B:14:0x0059, B:19:0x006c, B:21:0x0074, B:24:0x007f, B:26:0x0084, B:28:0x0093, B:30:0x009a, B:31:0x00a3, B:40:0x0042), top: B:7:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x007d -> B:13:0x00c1). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00be -> B:13:0x00c1). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(CS cs) {
        C6608pa c6608pa;
        int i;
        C7357sa c7357sa;
        C6872qd1 c6872qd1;
        C2928at c2928at;
        C6872qd1 c6872qd12;
        C2928at c2928at2;
        Object b;
        try {
            if (cs instanceof C6608pa) {
                c6608pa = (C6608pa) cs;
                int i2 = c6608pa.V;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    c6608pa.V = i2 - Integer.MIN_VALUE;
                    Object obj = c6608pa.T;
                    EnumC7579tT enumC7579tT = EnumC7579tT.N;
                    i = c6608pa.V;
                    if (i != 0) {
                        LX2.c(obj);
                        try {
                            c6872qd1 = new C6872qd1();
                            C4181ft c4181ft = this.x;
                            c4181ft.getClass();
                            c2928at = new C2928at(c4181ft);
                            c7357sa = this;
                            c6608pa.Q = c7357sa;
                            c6608pa.R = c6872qd1;
                            c6608pa.S = c2928at;
                            c6608pa.V = 1;
                            b = c2928at.b(c6608pa);
                            if (b == enumC7579tT) {
                            }
                        } catch (Throwable th) {
                            th = th;
                            c7357sa = this;
                            c7357sa.w.clear();
                            throw th;
                        }
                    } else if (i == 1) {
                        c2928at2 = c6608pa.S;
                        c6872qd12 = c6608pa.R;
                        c7357sa = c6608pa.Q;
                        LX2.c(obj);
                        if (((Boolean) obj).booleanValue()) {
                        }
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c2928at2 = c6608pa.S;
                        c6872qd12 = c6608pa.R;
                        c7357sa = c6608pa.Q;
                        LX2.c(obj);
                        c6872qd1 = c6872qd12;
                        c2928at = c2928at2;
                        c6608pa.Q = c7357sa;
                        c6608pa.R = c6872qd1;
                        c6608pa.S = c2928at;
                        c6608pa.V = 1;
                        b = c2928at.b(c6608pa);
                        if (b == enumC7579tT) {
                            return enumC7579tT;
                        }
                        C2928at c2928at3 = c2928at;
                        c6872qd12 = c6872qd1;
                        obj = b;
                        c2928at2 = c2928at3;
                        if (((Boolean) obj).booleanValue()) {
                            c7357sa.w.clear();
                            return C0589Fq2.a;
                        }
                        c2928at2.c();
                        boolean t = c7357sa.t();
                        C5890mi c5890mi = c7357sa.w;
                        if (t) {
                            int i3 = c5890mi.P;
                            for (int i4 = 0; i4 < i3; i4++) {
                                UD0 ud0 = (UD0) c5890mi.O[i4];
                                c7357sa.H(ud0, c6872qd12);
                                c7357sa.I(ud0);
                            }
                            c6872qd12.b();
                            if (!c7357sa.J) {
                                c7357sa.J = true;
                                c7357sa.l.post(c7357sa.K);
                            }
                            c5890mi.clear();
                            c7357sa.q.a();
                            c7357sa.r.a();
                            long j = c7357sa.h;
                            c6608pa.Q = c7357sa;
                            c6608pa.R = c6872qd12;
                            c6608pa.S = c2928at2;
                            c6608pa.V = 2;
                            if (AbstractC4040fJ2.d(j, c6608pa) == enumC7579tT) {
                                return enumC7579tT;
                            }
                        }
                        c6872qd1 = c6872qd12;
                        c2928at = c2928at2;
                        c6608pa.Q = c7357sa;
                        c6608pa.R = c6872qd1;
                        c6608pa.S = c2928at;
                        c6608pa.V = 1;
                        b = c2928at.b(c6608pa);
                        if (b == enumC7579tT) {
                        }
                    }
                }
            }
            if (i != 0) {
            }
        } catch (Throwable th2) {
            th = th2;
        }
        c6608pa = new C6608pa(this, cs);
        Object obj2 = c6608pa.T;
        EnumC7579tT enumC7579tT2 = EnumC7579tT.N;
        i = c6608pa.V;
    }

    public final boolean h(int i, long j, boolean z) {
        AT1 at1;
        int i2;
        PP1 pp1;
        int i3 = 0;
        if (!TX2.b(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            return false;
        }
        C6622pd1 o = o();
        if (!C7891ui1.c(j, 9205357640488583168L) && C7891ui1.g(j)) {
            if (z) {
                at1 = C8581xT1.p;
            } else {
                if (z) {
                    throw new RuntimeException();
                }
                at1 = C8581xT1.o;
            }
            Object[] objArr = o.c;
            long[] jArr = o.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i4 = 0;
                boolean z2 = false;
                while (true) {
                    long j2 = jArr[i4];
                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i5 = 8;
                        int i6 = 8 - ((~(i4 - length)) >>> 31);
                        int i7 = i3;
                        while (i7 < i6) {
                            if ((j2 & 255) < 128) {
                                C8081vT1 c8081vT1 = (C8081vT1) objArr[(i4 << 3) + i7];
                                if (VU2.h(c8081vT1.b).a(j) && (pp1 = (PP1) AbstractC2851aZ2.b(c8081vT1.a.d, at1)) != null) {
                                    boolean z3 = pp1.c;
                                    int i8 = z3 ? -i : i;
                                    if (i == 0 && z3) {
                                        i8 = -1;
                                    }
                                    InterfaceC0439Ef0 interfaceC0439Ef0 = pp1.a;
                                    if (i8 >= 0 ? ((Number) interfaceC0439Ef0.a()).floatValue() < ((Number) pp1.b.a()).floatValue() : ((Number) interfaceC0439Ef0.a()).floatValue() > 0.0f) {
                                        z2 = true;
                                    }
                                }
                                i2 = 8;
                            } else {
                                i2 = i5;
                            }
                            j2 >>= i2;
                            i7++;
                            i5 = i2;
                        }
                        if (i6 != i5) {
                            break;
                        }
                    }
                    if (i4 == length) {
                        break;
                    }
                    i4++;
                    i3 = 0;
                }
                return z2;
            }
        }
        return false;
    }

    public final void i() {
        Trace.beginSection("sendAccessibilitySemanticsStructureChangeEvents");
        try {
            if (t()) {
                A(this.d.getSemanticsOwner().a(), this.I);
            }
            Trace.endSection();
            Trace.beginSection("sendSemanticsPropertyChangeEvents");
            try {
                G(o());
                Trace.endSection();
                Trace.beginSection("updateSemanticsNodesCopyAndPanes");
                try {
                    M();
                } finally {
                }
            } finally {
            }
        } finally {
        }
    }

    public final AccessibilityEvent j(int i, int i2) {
        C8081vT1 c8081vT1;
        AccessibilityEvent obtain = AccessibilityEvent.obtain(i2);
        obtain.setEnabled(true);
        obtain.setClassName("android.view.View");
        C4105fa c4105fa = this.d;
        obtain.setPackageName(c4105fa.getContext().getPackageName());
        obtain.setSource(c4105fa, i);
        if (t() && (c8081vT1 = (C8081vT1) o().f(i)) != null) {
            obtain.setPassword(c8081vT1.a.d.N.containsKey(C8581xT1.C));
        }
        return obtain;
    }

    public final AccessibilityEvent k(int i, Integer num, Integer num2, Integer num3, CharSequence charSequence) {
        AccessibilityEvent j = j(i, 8192);
        if (num != null) {
            j.setFromIndex(num.intValue());
        }
        if (num2 != null) {
            j.setToIndex(num2.intValue());
        }
        if (num3 != null) {
            j.setItemCount(num3.intValue());
        }
        if (charSequence != null) {
            j.getText().add(charSequence);
        }
        return j;
    }

    public final void l(C7581tT1 c7581tT1, ArrayList arrayList, C6622pd1 c6622pd1) {
        boolean b = AbstractC8828yS2.b(c7581tT1);
        Object obj = c7581tT1.d.N.get(C8581xT1.l);
        if (obj == null) {
            obj = Boolean.FALSE;
        }
        boolean booleanValue = ((Boolean) obj).booleanValue();
        int i = c7581tT1.g;
        if ((booleanValue || u(c7581tT1)) && o().c(i)) {
            arrayList.add(c7581tT1);
        }
        if (booleanValue) {
            c6622pd1.i(i, K(new ArrayList(C7581tT1.h(c7581tT1, false, 7)), b));
            return;
        }
        List h = C7581tT1.h(c7581tT1, false, 7);
        int size = h.size();
        for (int i2 = 0; i2 < size; i2++) {
            l((C7581tT1) h.get(i2), arrayList, c6622pd1);
        }
    }

    public final int m(C7581tT1 c7581tT1) {
        C6332oT1 c6332oT1 = c7581tT1.d;
        if (!c6332oT1.N.containsKey(C8581xT1.a)) {
            AT1 at1 = C8581xT1.y;
            C6332oT1 c6332oT12 = c7581tT1.d;
            if (c6332oT12.N.containsKey(at1)) {
                return (int) (4294967295L & ((C4904il2) c6332oT12.e(at1)).a);
            }
        }
        return this.u;
    }

    public final int n(C7581tT1 c7581tT1) {
        C6332oT1 c6332oT1 = c7581tT1.d;
        if (!c6332oT1.N.containsKey(C8581xT1.a)) {
            AT1 at1 = C8581xT1.y;
            C6332oT1 c6332oT12 = c7581tT1.d;
            if (c6332oT12.N.containsKey(at1)) {
                return (int) (((C4904il2) c6332oT12.e(at1)).a >> 32);
            }
        }
        return this.u;
    }

    public final C6622pd1 o() {
        if (this.y) {
            this.y = false;
            this.A = AbstractC3813eP2.b(this.d.getSemanticsOwner());
            if (t()) {
                C6122nd1 c6122nd1 = this.C;
                c6122nd1.a();
                C6122nd1 c6122nd12 = this.D;
                c6122nd12.a();
                C8081vT1 c8081vT1 = (C8081vT1) o().f(-1);
                C7581tT1 c7581tT1 = c8081vT1 != null ? c8081vT1.a : null;
                ArrayList K = K(TK.o(c7581tT1), AbstractC8828yS2.b(c7581tT1));
                int l = TK.l(K);
                int i = 1;
                if (1 <= l) {
                    while (true) {
                        int i2 = ((C7581tT1) K.get(i - 1)).g;
                        int i3 = ((C7581tT1) K.get(i)).g;
                        c6122nd1.g(i2, i3);
                        c6122nd12.g(i3, i2);
                        if (i == l) {
                            break;
                        }
                        i++;
                    }
                }
            }
        }
        return this.A;
    }

    public final String q(C7581tT1 c7581tT1) {
        Object b = AbstractC2851aZ2.b(c7581tT1.d, C8581xT1.b);
        AT1 at1 = C8581xT1.B;
        C6332oT1 c6332oT1 = c7581tT1.d;
        EnumC6409om2 enumC6409om2 = (EnumC6409om2) AbstractC2851aZ2.b(c6332oT1, at1);
        AT1 at12 = C8581xT1.s;
        LinkedHashMap linkedHashMap = c6332oT1.N;
        Object obj = linkedHashMap.get(at12);
        Object obj2 = null;
        if (obj == null) {
            obj = null;
        }
        JL1 jl1 = (JL1) obj;
        C4105fa c4105fa = this.d;
        if (enumC6409om2 != null) {
            int ordinal = enumC6409om2.ordinal();
            if (ordinal == 0) {
                if ((jl1 == null ? false : JL1.a(jl1.a, 2)) && b == null) {
                    b = c4105fa.getContext().getResources().getString(R.string.state_on);
                }
            } else if (ordinal == 1) {
                if ((jl1 == null ? false : JL1.a(jl1.a, 2)) && b == null) {
                    b = c4105fa.getContext().getResources().getString(R.string.state_off);
                }
            } else if (ordinal == 2 && b == null) {
                b = c4105fa.getContext().getResources().getString(R.string.indeterminate);
            }
        }
        Object obj3 = linkedHashMap.get(C8581xT1.A);
        if (obj3 == null) {
            obj3 = null;
        }
        Boolean bool = (Boolean) obj3;
        if (bool != null) {
            boolean booleanValue = bool.booleanValue();
            if (!(jl1 == null ? false : JL1.a(jl1.a, 4)) && b == null) {
                b = booleanValue ? c4105fa.getContext().getResources().getString(R.string.selected) : c4105fa.getContext().getResources().getString(R.string.not_selected);
            }
        }
        Object obj4 = linkedHashMap.get(C8581xT1.c);
        if (obj4 == null) {
            obj4 = null;
        }
        C5768mD1 c5768mD1 = (C5768mD1) obj4;
        if (c5768mD1 != null) {
            if (c5768mD1 != C5768mD1.d) {
                if (b == null) {
                    ZG zg = c5768mD1.b;
                    float f = zg.b;
                    float f2 = zg.a;
                    float f3 = ((f - f2) > 0.0f ? 1 : ((f - f2) == 0.0f ? 0 : -1)) == 0 ? 0.0f : (c5768mD1.a - f2) / (zg.b - f2);
                    if (f3 < 0.0f) {
                        f3 = 0.0f;
                    }
                    if (f3 > 1.0f) {
                        f3 = 1.0f;
                    }
                    if (!(f3 == 0.0f)) {
                        r7 = (f3 == 1.0f ? 1 : 0) != 0 ? 100 : BU2.l(Math.round(f3 * 100), 1, 99);
                    }
                    b = c4105fa.getContext().getResources().getString(R.string.template_percent, Integer.valueOf(r7));
                }
            } else if (b == null) {
                b = c4105fa.getContext().getResources().getString(R.string.in_progress);
            }
        }
        AT1 at13 = C8581xT1.x;
        if (linkedHashMap.containsKey(at13)) {
            C6332oT1 i = new C7581tT1(c7581tT1.a, true, c7581tT1.c, c6332oT1).i();
            Collection collection = (Collection) AbstractC2851aZ2.b(i, C8581xT1.a);
            if (collection == null || collection.isEmpty()) {
                AT1 at14 = C8581xT1.u;
                LinkedHashMap linkedHashMap2 = i.N;
                Object obj5 = linkedHashMap2.get(at14);
                if (obj5 == null) {
                    obj5 = null;
                }
                Collection collection2 = (Collection) obj5;
                if (collection2 == null || collection2.isEmpty()) {
                    Object obj6 = linkedHashMap2.get(at13);
                    if (obj6 == null) {
                        obj6 = null;
                    }
                    CharSequence charSequence = (CharSequence) obj6;
                    if (charSequence == null || charSequence.length() == 0) {
                        obj2 = c4105fa.getContext().getResources().getString(R.string.state_empty);
                    }
                }
            }
            b = obj2;
        }
        return (String) b;
    }

    public final boolean t() {
        return this.g.isEnabled() && (this.k.isEmpty() ^ true);
    }

    public final boolean u(C7581tT1 c7581tT1) {
        List list = (List) AbstractC2851aZ2.b(c7581tT1.d, C8581xT1.a);
        boolean z = ((list != null ? (String) SK.M(list) : null) == null && r(c7581tT1) == null && q(c7581tT1) == null && !p(c7581tT1)) ? false : true;
        if (c7581tT1.d.O) {
            return true;
        }
        return c7581tT1.n() && z;
    }

    public final void v(UD0 ud0) {
        if (this.w.add(ud0)) {
            this.x.o(C0589Fq2.a);
        }
    }

    public final int z(int i) {
        if (i == this.d.getSemanticsOwner().a().g) {
            return -1;
        }
        return i;
    }
}
