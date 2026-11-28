package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* renamed from: Fa, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class ViewOnAttachStateChangeListenerC0522Fa implements OV, View.OnAttachStateChangeListener {
    public final C4105fa N;
    public final InterfaceC0439Ef0 O;
    public C5822mR P;
    public final C6622pd1 Q = new C6622pd1();
    public final C6872qd1 R = new C6872qd1();
    public final long S = 100;
    public int T = 1;
    public boolean U = true;
    public final C5890mi V = new C5890mi(0);
    public final C4181ft W = AbstractC5607lZ2.a(1, 0, 6);
    public final Handler X = new Handler(Looper.getMainLooper());
    public C6622pd1 Y;
    public long Z;
    public final C6622pd1 a0;
    public C7831uT1 b0;
    public boolean c0;
    public final Q9 d0;

    public ViewOnAttachStateChangeListenerC0522Fa(C4105fa c4105fa, T9 t9) {
        this.N = c4105fa;
        this.O = t9;
        C6622pd1 c6622pd1 = AbstractC8204vy0.a;
        this.Y = c6622pd1;
        this.a0 = new C6622pd1();
        this.b0 = new C7831uT1(c4105fa.getSemanticsOwner().a(), c6622pd1);
        this.d0 = new Q9(this, 2);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x005a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0063 A[Catch: all -> 0x002e, TryCatch #1 {all -> 0x002e, blocks: (B:12:0x002a, B:13:0x004e, B:17:0x005b, B:19:0x0063, B:21:0x006c, B:22:0x006f, B:24:0x0073, B:25:0x007c, B:34:0x003c), top: B:7:0x0020 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x008d -> B:13:0x004e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(CS cs) {
        C0418Ea c0418Ea;
        Object obj;
        EnumC7579tT enumC7579tT;
        int i;
        ViewOnAttachStateChangeListenerC0522Fa viewOnAttachStateChangeListenerC0522Fa;
        C2928at c2928at;
        try {
            if (cs instanceof C0418Ea) {
                c0418Ea = (C0418Ea) cs;
                int i2 = c0418Ea.U;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    c0418Ea.U = i2 - Integer.MIN_VALUE;
                    obj = c0418Ea.S;
                    enumC7579tT = EnumC7579tT.N;
                    i = c0418Ea.U;
                    if (i != 0) {
                        LX2.c(obj);
                        try {
                            C4181ft c4181ft = this.W;
                            c4181ft.getClass();
                            c2928at = new C2928at(c4181ft);
                            viewOnAttachStateChangeListenerC0522Fa = this;
                        } catch (Throwable th) {
                            th = th;
                            viewOnAttachStateChangeListenerC0522Fa = this;
                            viewOnAttachStateChangeListenerC0522Fa.V.clear();
                            throw th;
                        }
                    } else if (i == 1) {
                        c2928at = c0418Ea.R;
                        viewOnAttachStateChangeListenerC0522Fa = c0418Ea.Q;
                        LX2.c(obj);
                        if (!((Boolean) obj).booleanValue()) {
                            viewOnAttachStateChangeListenerC0522Fa.V.clear();
                            return C0589Fq2.a;
                        }
                        c2928at.c();
                        if (viewOnAttachStateChangeListenerC0522Fa.c()) {
                            viewOnAttachStateChangeListenerC0522Fa.d();
                        }
                        if (!viewOnAttachStateChangeListenerC0522Fa.c0) {
                            viewOnAttachStateChangeListenerC0522Fa.c0 = true;
                            viewOnAttachStateChangeListenerC0522Fa.X.post(viewOnAttachStateChangeListenerC0522Fa.d0);
                        }
                        viewOnAttachStateChangeListenerC0522Fa.V.clear();
                        long j = viewOnAttachStateChangeListenerC0522Fa.S;
                        c0418Ea.Q = viewOnAttachStateChangeListenerC0522Fa;
                        c0418Ea.R = c2928at;
                        c0418Ea.U = 2;
                        if (AbstractC4040fJ2.d(j, c0418Ea) == enumC7579tT) {
                            return enumC7579tT;
                        }
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c2928at = c0418Ea.R;
                        viewOnAttachStateChangeListenerC0522Fa = c0418Ea.Q;
                        LX2.c(obj);
                    }
                    c0418Ea.Q = viewOnAttachStateChangeListenerC0522Fa;
                    c0418Ea.R = c2928at;
                    c0418Ea.U = 1;
                    obj = c2928at.b(c0418Ea);
                    if (obj == enumC7579tT) {
                        return enumC7579tT;
                    }
                    if (!((Boolean) obj).booleanValue()) {
                    }
                }
            }
            if (i != 0) {
            }
            c0418Ea.Q = viewOnAttachStateChangeListenerC0522Fa;
            c0418Ea.R = c2928at;
            c0418Ea.U = 1;
            obj = c2928at.b(c0418Ea);
            if (obj == enumC7579tT) {
            }
            if (!((Boolean) obj).booleanValue()) {
            }
        } catch (Throwable th2) {
            th = th2;
        }
        c0418Ea = new C0418Ea(this, cs);
        obj = c0418Ea.S;
        enumC7579tT = EnumC7579tT.N;
        i = c0418Ea.U;
    }

    public final C6622pd1 b() {
        if (this.U) {
            this.U = false;
            this.Y = AbstractC3813eP2.b(this.N.getSemanticsOwner());
            this.Z = System.currentTimeMillis();
        }
        return this.Y;
    }

    public final boolean c() {
        return this.P != null;
    }

    public final void d() {
        String str;
        String str2;
        C5822mR c5822mR = this.P;
        if (c5822mR != null && Build.VERSION.SDK_INT >= 29) {
            C6622pd1 c6622pd1 = this.Q;
            int i = c6622pd1.e;
            Object obj = c5822mR.a;
            String str3 = "TREAT_AS_VIEW_TREE_APPEARED";
            char c = 7;
            long j = -9187201950435737472L;
            int i2 = 0;
            View view = c5822mR.b;
            if (i != 0) {
                ArrayList arrayList = new ArrayList();
                Object[] objArr = c6622pd1.c;
                long[] jArr = c6622pd1.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i3 = 0;
                    while (true) {
                        long j2 = jArr[i3];
                        str2 = str3;
                        if ((((~j2) << 7) & j2 & j) != j) {
                            int i4 = 8 - ((~(i3 - length)) >>> 31);
                            for (int i5 = 0; i5 < i4; i5++) {
                                if ((j2 & 255) < 128) {
                                    arrayList.add((C1129Kv2) objArr[(i3 << 3) + i5]);
                                }
                                j2 >>= 8;
                            }
                            if (i4 != 8) {
                                break;
                            }
                        }
                        if (i3 == length) {
                            break;
                        }
                        i3++;
                        str3 = str2;
                        j = -9187201950435737472L;
                    }
                } else {
                    str2 = "TREAT_AS_VIEW_TREE_APPEARED";
                }
                ArrayList arrayList2 = new ArrayList(arrayList.size());
                int size = arrayList.size();
                for (int i6 = 0; i6 < size; i6++) {
                    arrayList2.add(((C1129Kv2) arrayList.get(i6)).a);
                }
                int i7 = Build.VERSION.SDK_INT;
                if (i7 >= 34) {
                    AbstractC5322kR.a(F9.h(obj), arrayList2);
                } else if (i7 >= 29) {
                    ViewStructure b = AbstractC5071jR.b(F9.h(obj), view);
                    AbstractC4822iR.a(b).putBoolean("TREAT_AS_VIEW_TREE_APPEARING", true);
                    AbstractC5071jR.d(F9.h(obj), b);
                    for (int i8 = 0; i8 < arrayList2.size(); i8++) {
                        AbstractC5071jR.d(F9.h(obj), (ViewStructure) arrayList2.get(i8));
                    }
                    ViewStructure b2 = AbstractC5071jR.b(F9.h(obj), view);
                    str3 = str2;
                    AbstractC4822iR.a(b2).putBoolean(str3, true);
                    AbstractC5071jR.d(F9.h(obj), b2);
                    c6622pd1.a();
                }
                str3 = str2;
                c6622pd1.a();
            }
            C6872qd1 c6872qd1 = this.R;
            if (c6872qd1.d != 0) {
                ArrayList arrayList3 = new ArrayList();
                int[] iArr = c6872qd1.b;
                long[] jArr2 = c6872qd1.a;
                int length2 = jArr2.length - 2;
                if (length2 >= 0) {
                    int i9 = 0;
                    while (true) {
                        long j3 = jArr2[i9];
                        long[] jArr3 = jArr2;
                        str = str3;
                        if ((((~j3) << c) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i10 = 8 - ((~(i9 - length2)) >>> 31);
                            for (int i11 = 0; i11 < i10; i11++) {
                                if ((j3 & 255) < 128) {
                                    arrayList3.add(Integer.valueOf(iArr[(i9 << 3) + i11]));
                                }
                                j3 >>= 8;
                            }
                            if (i10 != 8) {
                                break;
                            }
                        }
                        if (i9 == length2) {
                            break;
                        }
                        i9++;
                        jArr2 = jArr3;
                        str3 = str;
                        c = 7;
                    }
                } else {
                    str = str3;
                }
                ArrayList arrayList4 = new ArrayList(arrayList3.size());
                int size2 = arrayList3.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    arrayList4.add(Long.valueOf(((Number) arrayList3.get(i12)).intValue()));
                }
                long[] jArr4 = new long[arrayList4.size()];
                Iterator it = arrayList4.iterator();
                while (it.hasNext()) {
                    jArr4[i2] = ((Number) it.next()).longValue();
                    i2++;
                }
                int i13 = Build.VERSION.SDK_INT;
                if (i13 >= 34) {
                    AbstractC5071jR.f(F9.h(obj), AbstractC4192fv2.a(view), jArr4);
                } else if (i13 >= 29) {
                    ViewStructure b3 = AbstractC5071jR.b(F9.h(obj), view);
                    AbstractC4822iR.a(b3).putBoolean("TREAT_AS_VIEW_TREE_APPEARING", true);
                    AbstractC5071jR.d(F9.h(obj), b3);
                    AbstractC5071jR.f(F9.h(obj), AbstractC4192fv2.a(view), jArr4);
                    ViewStructure b4 = AbstractC5071jR.b(F9.h(obj), view);
                    AbstractC4822iR.a(b4).putBoolean(str, true);
                    AbstractC5071jR.d(F9.h(obj), b4);
                }
                c6872qd1.b();
            }
        }
    }

    public final void e(C7581tT1 c7581tT1, C7831uT1 c7831uT1) {
        List h = C7581tT1.h(c7581tT1, true, 4);
        int size = h.size();
        for (int i = 0; i < size; i++) {
            C7581tT1 c7581tT12 = (C7581tT1) h.get(i);
            if (b().b(c7581tT12.g) && !c7831uT1.b.c(c7581tT12.g)) {
                h(c7581tT12);
            }
        }
        C6622pd1 c6622pd1 = this.a0;
        int[] iArr = c6622pd1.b;
        long[] jArr = c6622pd1.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i2 = 0;
            while (true) {
                long j = jArr[i2];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j) < 128) {
                            int i5 = iArr[(i2 << 3) + i4];
                            if (!b().b(i5)) {
                                C6622pd1 c6622pd12 = this.Q;
                                if (c6622pd12.c(i5)) {
                                    c6622pd12.h(i5);
                                } else {
                                    this.R.a(i5);
                                }
                            }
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
        for (int i6 = 0; i6 < size2; i6++) {
            C7581tT1 c7581tT13 = (C7581tT1) h2.get(i6);
            if (b().b(c7581tT13.g)) {
                int i7 = c7581tT13.g;
                if (c6622pd1.b(i7)) {
                    Object f = c6622pd1.f(i7);
                    if (f == null) {
                        EX2.f("node not present in pruned tree before this change");
                        throw null;
                    }
                    e(c7581tT13, (C7831uT1) f);
                } else {
                    continue;
                }
            }
        }
    }

    public final void f(int i, String str) {
        C5822mR c5822mR;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29 && (c5822mR = this.P) != null) {
            long j = i;
            Object obj = c5822mR.a;
            AutofillId a = i2 >= 29 ? AbstractC5071jR.a(F9.h(obj), AbstractC4192fv2.a(c5822mR.b), j) : null;
            if (a == null) {
                EX2.f("Invalid content capture ID");
                throw null;
            }
            if (i2 >= 29) {
                AbstractC5071jR.e(F9.h(obj), a, str);
            }
        }
    }

    public final void g(C7581tT1 c7581tT1, C7831uT1 c7831uT1) {
        C6872qd1 c6872qd1 = new C6872qd1();
        List h = C7581tT1.h(c7581tT1, true, 4);
        int size = h.size();
        int i = 0;
        while (true) {
            C4181ft c4181ft = this.W;
            C0589Fq2 c0589Fq2 = C0589Fq2.a;
            C5890mi c5890mi = this.V;
            UD0 ud0 = c7581tT1.c;
            if (i >= size) {
                C6872qd1 c6872qd12 = c7831uT1.b;
                int[] iArr = c6872qd12.b;
                long[] jArr = c6872qd12.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i2 = 0;
                    while (true) {
                        long j = jArr[i2];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i3 = 8;
                            int i4 = 8 - ((~(i2 - length)) >>> 31);
                            for (int i5 = 0; i5 < i4; i5++) {
                                if ((j & 255) < 128) {
                                    if (!c6872qd1.c(iArr[(i2 << 3) + i5])) {
                                        if (c5890mi.add(ud0)) {
                                            c4181ft.o(c0589Fq2);
                                            return;
                                        }
                                        return;
                                    }
                                    i3 = 8;
                                }
                                j >>= i3;
                            }
                            if (i4 != i3) {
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
                for (int i6 = 0; i6 < size2; i6++) {
                    C7581tT1 c7581tT12 = (C7581tT1) h2.get(i6);
                    if (b().b(c7581tT12.g)) {
                        Object f = this.a0.f(c7581tT12.g);
                        if (f == null) {
                            EX2.f("node not present in pruned tree before this change");
                            throw null;
                        }
                        g(c7581tT12, (C7831uT1) f);
                    }
                }
                return;
            }
            C7581tT1 c7581tT13 = (C7581tT1) h.get(i);
            if (b().b(c7581tT13.g)) {
                C6872qd1 c6872qd13 = c7831uT1.b;
                int i7 = c7581tT13.g;
                if (!c6872qd13.c(i7)) {
                    if (c5890mi.add(ud0)) {
                        c4181ft.o(c0589Fq2);
                        return;
                    }
                    return;
                }
                c6872qd1.a(i7);
            }
            i++;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x0218, code lost:
    
        r15 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00a0, code lost:
    
        if (r10 == null) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0216, code lost:
    
        if (((r4 & ((~r4) << 6)) & (-9187201950435737472L)) == 0) goto L118;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(C7581tT1 c7581tT1) {
        InterfaceC0543Ff0 interfaceC0543Ff0;
        int i;
        int i2;
        AbstractC8883yg1 c;
        String g;
        InterfaceC0543Ff0 interfaceC0543Ff02;
        if (c()) {
            C6332oT1 c6332oT1 = c7581tT1.d;
            Boolean bool = (Boolean) AbstractC2851aZ2.b(c6332oT1, C8581xT1.w);
            int i3 = this.T;
            int i4 = 1;
            LinkedHashMap linkedHashMap = c6332oT1.N;
            if (i3 == 1 && TX2.b(bool, Boolean.TRUE)) {
                Object obj = linkedHashMap.get(AbstractC6082nT1.k);
                if (obj == null) {
                    obj = null;
                }
                I0 i0 = (I0) obj;
                if (i0 != null && (interfaceC0543Ff02 = (InterfaceC0543Ff0) i0.b) != null) {
                }
            } else if (this.T == 2 && TX2.b(bool, Boolean.FALSE)) {
                Object obj2 = linkedHashMap.get(AbstractC6082nT1.k);
                if (obj2 == null) {
                    obj2 = null;
                }
                I0 i02 = (I0) obj2;
                if (i02 != null && (interfaceC0543Ff0 = (InterfaceC0543Ff0) i02.b) != null) {
                }
            }
            C5822mR c5822mR = this.P;
            int i5 = c7581tT1.g;
            if (c5822mR != null && (i2 = Build.VERSION.SDK_INT) >= 29) {
                AutofillId a = AbstractC4192fv2.a(this.N);
                C7581tT1 j = c7581tT1.j();
                Object obj3 = c5822mR.a;
                if (j != null) {
                    a = i2 >= 29 ? AbstractC5071jR.a(F9.h(obj3), AbstractC4192fv2.a(c5822mR.b), j.g) : null;
                }
                C1129Kv2 c1129Kv2 = i2 >= 29 ? new C1129Kv2(AbstractC5071jR.c(F9.h(obj3), a, i5)) : 0;
                if (c1129Kv2 != 0) {
                    AT1 at1 = C8581xT1.C;
                    C6332oT1 c6332oT12 = c7581tT1.d;
                    if (!c6332oT12.N.containsKey(at1)) {
                        ViewStructure viewStructure = c1129Kv2.a;
                        Bundle a2 = AbstractC1025Jv2.a(viewStructure);
                        if (a2 != null) {
                            a2.putLong("android.view.contentcapture.EventTimestamp", this.Z);
                        }
                        AT1 at12 = C8581xT1.t;
                        LinkedHashMap linkedHashMap2 = c6332oT12.N;
                        Object obj4 = linkedHashMap2.get(at12);
                        if (obj4 == null) {
                            obj4 = null;
                        }
                        String str = (String) obj4;
                        if (str != null) {
                            viewStructure.setId(i5, null, null, str);
                        }
                        Object obj5 = linkedHashMap2.get(C8581xT1.u);
                        if (obj5 == null) {
                            obj5 = null;
                        }
                        List list = (List) obj5;
                        ViewStructure viewStructure2 = c1129Kv2.a;
                        if (list != null) {
                            AbstractC1025Jv2.b(viewStructure2, "android.widget.TextView");
                            AbstractC1025Jv2.e(viewStructure2, FZ2.c(list, "\n", null, 62));
                        }
                        Object obj6 = linkedHashMap2.get(C8581xT1.x);
                        if (obj6 == null) {
                            obj6 = null;
                        }
                        C9119zd c9119zd = (C9119zd) obj6;
                        if (c9119zd != null) {
                            AbstractC1025Jv2.b(viewStructure2, "android.widget.EditText");
                            AbstractC1025Jv2.e(viewStructure2, c9119zd);
                        }
                        Object obj7 = linkedHashMap2.get(C8581xT1.a);
                        if (obj7 == null) {
                            obj7 = null;
                        }
                        List list2 = (List) obj7;
                        if (list2 != null) {
                            AbstractC1025Jv2.c(viewStructure, FZ2.c(list2, "\n", null, 62));
                        }
                        Object obj8 = linkedHashMap2.get(C8581xT1.s);
                        if (obj8 == null) {
                            obj8 = null;
                        }
                        JL1 jl1 = (JL1) obj8;
                        if (jl1 != null && (g = AbstractC3813eP2.g(jl1.a)) != null) {
                            AbstractC1025Jv2.b(viewStructure2, g);
                        }
                        C2332Wk2 d = AbstractC3813eP2.d(c6332oT12);
                        if (d != null) {
                            C2228Vk2 c2228Vk2 = d.a;
                            float c2 = C7404sl2.c(c2228Vk2.b.a.b);
                            PW pw = c2228Vk2.g;
                            AbstractC1025Jv2.f(viewStructure, pw.n() * pw.a() * c2, 0, 0, 0);
                        }
                        C7581tT1 j2 = c7581tT1.j();
                        WF1 wf1 = WF1.e;
                        if (j2 != null && (c = c7581tT1.c()) != null) {
                            r6 = c.Z0().Z ? c : null;
                            if (r6 != null) {
                                wf1 = AbstractC4793iJ2.e(j2.a, 8).N(r6, true);
                            }
                        }
                        AbstractC1025Jv2.d(viewStructure, (int) wf1.a, (int) wf1.b, 0, 0, (int) wf1.g(), (int) wf1.d());
                        r6 = c1129Kv2;
                    }
                }
            }
            if (r6 != null) {
                C6872qd1 c6872qd1 = this.R;
                if (c6872qd1.c(i5)) {
                    int hashCode = Integer.hashCode(i5) * (-862048943);
                    int i6 = hashCode ^ (hashCode << 16);
                    int i7 = i6 & 127;
                    int i8 = c6872qd1.c;
                    int i9 = (i6 >>> 7) & i8;
                    int i10 = 0;
                    loop0: while (true) {
                        long[] jArr = c6872qd1.a;
                        int i11 = i9 >> 3;
                        int i12 = (i9 & 7) << 3;
                        long j3 = (((-i12) >> 63) & (jArr[i11 + i4] << (64 - i12))) | (jArr[i11] >>> i12);
                        long j4 = (i7 * 72340172838076673L) ^ j3;
                        long j5 = (~j4) & (j4 - 72340172838076673L) & (-9187201950435737472L);
                        while (true) {
                            if (j5 == 0) {
                                break;
                            }
                            i = ((Long.numberOfTrailingZeros(j5) >> 3) + i9) & i8;
                            if (c6872qd1.b[i] == i5) {
                                break loop0;
                            } else {
                                j5 &= j5 - 1;
                            }
                        }
                        i10 += 8;
                        i9 = (i9 + i10) & i8;
                        i4 = 1;
                    }
                    if (i >= 0) {
                        c6872qd1.f(i);
                    }
                } else {
                    this.Q.i(i5, r6);
                }
            }
            List h = C7581tT1.h(c7581tT1, true, 4);
            int size = h.size();
            for (int i13 = 0; i13 < size; i13++) {
                h((C7581tT1) h.get(i13));
            }
        }
    }

    public final void i(C7581tT1 c7581tT1) {
        if (c()) {
            int i = c7581tT1.g;
            C6622pd1 c6622pd1 = this.Q;
            if (c6622pd1.c(i)) {
                c6622pd1.h(i);
            } else {
                this.R.a(i);
            }
            List h = C7581tT1.h(c7581tT1, true, 4);
            int size = h.size();
            for (int i2 = 0; i2 < size; i2++) {
                i((C7581tT1) h.get(i2));
            }
        }
    }

    @Override // defpackage.OV
    public final void onStart(InterfaceC9036zI0 interfaceC9036zI0) {
        this.P = (C5822mR) this.O.a();
        h(this.N.getSemanticsOwner().a());
        d();
    }

    @Override // defpackage.OV
    public final void onStop(InterfaceC9036zI0 interfaceC9036zI0) {
        i(this.N.getSemanticsOwner().a());
        d();
        this.P = null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.X.removeCallbacks(this.d0);
        this.P = null;
    }
}
