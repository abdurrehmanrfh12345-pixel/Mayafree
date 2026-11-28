package defpackage;

import android.content.Context;
import android.hardware.display.VirtualDisplay;
import android.media.ImageReader;
import android.media.projection.MediaProjection;
import android.os.Trace;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class XO {
    public static volatile int j;
    public static volatile int k;
    public static volatile boolean l;
    public static volatile byte[] m;
    public static volatile long n;
    public final /* synthetic */ int a;
    public final Object b;
    public final Object c;
    public Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;
    public Object i;

    public XO(Context context, LW0 lw0, C6343oW0 c6343oW0) {
        this.a = 3;
        this.b = lw0;
        this.c = c6343oW0;
        this.d = AbstractC5815mP0.a(AbstractC6588pV.c(AbstractC5565lP0.a(), AbstractC7349sY.b));
        this.i = new SO1(this);
    }

    public static final void a(XO xo, AbstractC0112Bb1 abstractC0112Bb1, AbstractC8883yg1 abstractC8883yg1) {
        xo.getClass();
        for (AbstractC0112Bb1 abstractC0112Bb12 = abstractC0112Bb1.R; abstractC0112Bb12 != null; abstractC0112Bb12 = abstractC0112Bb12.R) {
            if (abstractC0112Bb12 == AbstractC7883ug1.a) {
                UD0 s = ((UD0) xo.b).s();
                abstractC8883yg1.b0 = s != null ? (C5451kx0) s.j0.c : null;
                xo.d = abstractC8883yg1;
                return;
            } else {
                if ((abstractC0112Bb12.P & 2) != 0) {
                    return;
                }
                abstractC0112Bb12.P0(abstractC8883yg1);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [Bb1, Zn] */
    public static AbstractC0112Bb1 b(InterfaceC0008Ab1 interfaceC0008Ab1, AbstractC0112Bb1 abstractC0112Bb1) {
        AbstractC0112Bb1 abstractC0112Bb12;
        if (interfaceC0008Ab1 instanceof AbstractC0840Ib1) {
            abstractC0112Bb12 = ((AbstractC0840Ib1) interfaceC0008Ab1).m();
            abstractC0112Bb12.P = AbstractC9133zg1.g(abstractC0112Bb12);
        } else {
            ?? abstractC0112Bb13 = new AbstractC0112Bb1();
            abstractC0112Bb13.P = AbstractC9133zg1.e(interfaceC0008Ab1);
            abstractC0112Bb13.a0 = interfaceC0008Ab1;
            abstractC0112Bb13.c0 = new HashSet();
            abstractC0112Bb12 = abstractC0112Bb13;
        }
        if (!(!abstractC0112Bb12.Z)) {
            EX2.e("A ModifierNodeElement cannot return an already attached node from create() ");
            throw null;
        }
        abstractC0112Bb12.V = true;
        AbstractC0112Bb1 abstractC0112Bb14 = abstractC0112Bb1.S;
        if (abstractC0112Bb14 != null) {
            abstractC0112Bb14.R = abstractC0112Bb12;
            abstractC0112Bb12.S = abstractC0112Bb14;
        }
        abstractC0112Bb1.S = abstractC0112Bb12;
        abstractC0112Bb12.R = abstractC0112Bb1;
        return abstractC0112Bb12;
    }

    public static AbstractC0112Bb1 c(AbstractC0112Bb1 abstractC0112Bb1) {
        boolean z = abstractC0112Bb1.Z;
        if (z) {
            C8871yd1 c8871yd1 = AbstractC9133zg1.a;
            if (!z) {
                EX2.e("autoInvalidateRemovedNode called on unattached node");
                throw null;
            }
            AbstractC9133zg1.b(abstractC0112Bb1, -1, 2);
            abstractC0112Bb1.N0();
            abstractC0112Bb1.H0();
        }
        AbstractC0112Bb1 abstractC0112Bb12 = abstractC0112Bb1.S;
        AbstractC0112Bb1 abstractC0112Bb13 = abstractC0112Bb1.R;
        if (abstractC0112Bb12 != null) {
            abstractC0112Bb12.R = abstractC0112Bb13;
            abstractC0112Bb1.S = null;
        }
        if (abstractC0112Bb13 != null) {
            abstractC0112Bb13.S = abstractC0112Bb12;
            abstractC0112Bb1.R = null;
        }
        return abstractC0112Bb13;
    }

    public static void p(InterfaceC0008Ab1 interfaceC0008Ab1, InterfaceC0008Ab1 interfaceC0008Ab12, AbstractC0112Bb1 abstractC0112Bb1) {
        if ((interfaceC0008Ab1 instanceof AbstractC0840Ib1) && (interfaceC0008Ab12 instanceof AbstractC0840Ib1)) {
            C7633tg1 c7633tg1 = AbstractC7883ug1.a;
            ((AbstractC0840Ib1) interfaceC0008Ab12).n(abstractC0112Bb1);
            if (abstractC0112Bb1.Z) {
                AbstractC9133zg1.d(abstractC0112Bb1);
                return;
            } else {
                abstractC0112Bb1.W = true;
                return;
            }
        }
        if (!(abstractC0112Bb1 instanceof C2653Zn)) {
            throw new IllegalStateException("Unknown Modifier.Node type".toString());
        }
        C2653Zn c2653Zn = (C2653Zn) abstractC0112Bb1;
        if (c2653Zn.Z) {
            c2653Zn.R0();
        }
        c2653Zn.a0 = interfaceC0008Ab12;
        c2653Zn.P = AbstractC9133zg1.e(interfaceC0008Ab12);
        if (c2653Zn.Z) {
            c2653Zn.Q0(false);
        }
        if (abstractC0112Bb1.Z) {
            AbstractC9133zg1.d(abstractC0112Bb1);
        } else {
            abstractC0112Bb1.W = true;
        }
    }

    public void d() {
        Set set = (Set) this.b;
        if (!set.isEmpty()) {
            Trace.beginSection("Compose:abandons");
            try {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    II1 ii1 = (II1) it.next();
                    it.remove();
                    ii1.c();
                }
            } finally {
                Trace.endSection();
            }
        }
    }

    public void e() {
        i(Integer.MIN_VALUE);
        ArrayList arrayList = (ArrayList) this.d;
        boolean z = !arrayList.isEmpty();
        Set set = (Set) this.b;
        if (z) {
            Trace.beginSection("Compose:onForgotten");
            try {
                C1056Kd1 c1056Kd1 = (C1056Kd1) this.g;
                int size = arrayList.size();
                while (true) {
                    size--;
                    if (-1 >= size) {
                        break;
                    }
                    Object obj = arrayList.get(size);
                    if (obj instanceof II1) {
                        set.remove(obj);
                        ((II1) obj).d();
                    }
                    if (obj instanceof BO) {
                        if (c1056Kd1 == null || !c1056Kd1.c(obj)) {
                            ((BO) obj).e();
                        } else {
                            ((BO) obj).d();
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ArrayList arrayList2 = (ArrayList) this.c;
        if (!arrayList2.isEmpty()) {
            Trace.beginSection("Compose:onRemembered");
            try {
                int size2 = arrayList2.size();
                for (int i = 0; i < size2; i++) {
                    II1 ii1 = (II1) arrayList2.get(i);
                    set.remove(ii1);
                    ii1.b();
                }
            } finally {
                Trace.endSection();
            }
        }
    }

    public boolean f(int i) {
        return (i & ((AbstractC0112Bb1) this.f).Q) != 0;
    }

    public boolean g() {
        F82 f82 = (F82) this.h;
        return f82 != null && f82.c();
    }

    public String h() {
        Object rk1;
        try {
            rk1 = ((InterfaceC0439Ef0) this.d).a();
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = "";
        }
        return (String) rk1;
    }

    public void i(int i) {
        ArrayList arrayList = (ArrayList) this.f;
        if (!arrayList.isEmpty()) {
            int i2 = 0;
            ArrayList arrayList2 = null;
            int i3 = 0;
            C6372od1 c6372od1 = null;
            C6372od1 c6372od12 = null;
            while (true) {
                C6372od1 c6372od13 = (C6372od1) this.i;
                if (i3 >= c6372od13.b) {
                    break;
                }
                if (i <= c6372od13.c(i3)) {
                    Object remove = arrayList.remove(i3);
                    int d = c6372od13.d(i3);
                    int d2 = ((C6372od1) this.h).d(i3);
                    if (arrayList2 == null) {
                        arrayList2 = TK.o(remove);
                        c6372od12 = new C6372od1();
                        c6372od12.a(d);
                        c6372od1 = new C6372od1();
                        c6372od1.a(d2);
                    } else {
                        arrayList2.add(remove);
                        c6372od12.a(d);
                        c6372od1.a(d2);
                    }
                } else {
                    i3++;
                }
            }
            if (arrayList2 != null) {
                int size = arrayList2.size() - 1;
                while (i2 < size) {
                    int i4 = i2 + 1;
                    int size2 = arrayList2.size();
                    for (int i5 = i4; i5 < size2; i5++) {
                        int c = c6372od12.c(i2);
                        int c2 = c6372od12.c(i5);
                        if (c < c2 || (c2 == c && c6372od1.c(i2) < c6372od1.c(i5))) {
                            Object obj = arrayList2.get(i2);
                            arrayList2.set(i2, arrayList2.get(i5));
                            arrayList2.set(i5, obj);
                            int c3 = c6372od1.c(i2);
                            c6372od1.e(i2, c6372od1.c(i5));
                            c6372od1.e(i5, c3);
                            int c4 = c6372od12.c(i2);
                            c6372od12.e(i2, c6372od12.c(i5));
                            c6372od12.e(i5, c4);
                        }
                    }
                    i2 = i4;
                }
                ((ArrayList) this.d).addAll(arrayList2);
            }
        }
    }

    public void j(Object obj, int i, int i2, int i3) {
        i(i);
        if (i3 < 0 || i3 >= i) {
            ((ArrayList) this.d).add(obj);
            return;
        }
        ((ArrayList) this.f).add(obj);
        ((C6372od1) this.h).a(i2);
        ((C6372od1) this.i).a(i3);
    }

    public void k() {
        for (AbstractC0112Bb1 abstractC0112Bb1 = (AbstractC0112Bb1) this.f; abstractC0112Bb1 != null; abstractC0112Bb1 = abstractC0112Bb1.S) {
            abstractC0112Bb1.M0();
            if (abstractC0112Bb1.V) {
                AbstractC9133zg1.a(abstractC0112Bb1);
            }
            if (abstractC0112Bb1.W) {
                AbstractC9133zg1.d(abstractC0112Bb1);
            }
            abstractC0112Bb1.V = false;
            abstractC0112Bb1.W = false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:86:0x0058, code lost:
    
        if (r2 < 259200001) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Boolean l(String str) {
        Object obj;
        C3693dw1 c3693dw1;
        Object rk1;
        String str2;
        Boolean bool;
        List q = q();
        InterfaceC0439Ef0 interfaceC0439Ef0 = (InterfaceC0439Ef0) this.g;
        long longValue = ((Number) interfaceC0439Ef0.a()).longValue();
        if (!AbstractC2396Xa2.p(str)) {
            Iterator it = q.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                if (AbstractC2396Xa2.o(AbstractC1564Pa2.s0(((C3693dw1) obj).a).toString(), AbstractC1564Pa2.s0(str).toString())) {
                    break;
                }
            }
            c3693dw1 = (C3693dw1) obj;
            if (c3693dw1 != null) {
                long j2 = longValue - c3693dw1.c;
                if (0 <= j2) {
                }
            }
        }
        c3693dw1 = null;
        if (c3693dw1 != null) {
            return Boolean.valueOf(c3693dw1.b);
        }
        String lowerCase = AbstractC1564Pa2.s0(str).toString().toLowerCase(Locale.ROOT);
        HashSet hashSet = (HashSet) this.i;
        if (!hashSet.add(lowerCase)) {
            return null;
        }
        try {
            rk1 = ((InterfaceC0439Ef0) this.f).a();
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = null;
        }
        M60 m60 = (M60) rk1;
        InterfaceC0543Ff0 interfaceC0543Ff0 = (InterfaceC0543Ff0) this.h;
        if (m60 == null || (bool = m60.a) == null) {
            YK1.e("AGENTIC plan sight probe could not ask (", (m60 == null || (str2 = m60.c) == null) ? "no answer" : AbstractC1564Pa2.p0(120, str2), ") - sight unchanged", interfaceC0543Ff0);
            return null;
        }
        boolean booleanValue = bool.booleanValue();
        String str3 = m60.b;
        if (str3 == null) {
            str3 = "";
        }
        if (!AbstractC2396Xa2.p(str3)) {
            str = str3;
        }
        if (AbstractC2396Xa2.p(str)) {
            str = h();
        }
        interfaceC0543Ff0.l("AGENTIC plan sight probe model=" + ((Object) (AbstractC2396Xa2.p(str) ? "-" : str)) + " sees=" + booleanValue);
        if (!AbstractC2396Xa2.p(str)) {
            try {
                InterfaceC0543Ff0 interfaceC0543Ff02 = (InterfaceC0543Ff0) this.c;
                C3693dw1 c3693dw12 = new C3693dw1(((Number) interfaceC0439Ef0.a()).longValue(), str, booleanValue);
                List singletonList = Collections.singletonList(c3693dw12);
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : q) {
                    if (!AbstractC2396Xa2.o(AbstractC1564Pa2.s0(((C3693dw1) obj2).a).toString(), AbstractC1564Pa2.s0(c3693dw12.a).toString())) {
                        arrayList.add(obj2);
                    }
                }
                List<C3693dw1> l0 = SK.l0(SK.d0(arrayList, singletonList), 6);
                JSONArray jSONArray = new JSONArray();
                for (C3693dw1 c3693dw13 : l0) {
                    jSONArray.put(new JSONObject().put("m", c3693dw13.a).put("s", c3693dw13.b).put("t", c3693dw13.c));
                }
                interfaceC0543Ff02.l(jSONArray.toString());
            } catch (Throwable unused) {
            }
            hashSet.add(AbstractC1564Pa2.s0(str).toString().toLowerCase(Locale.ROOT));
            if (!AbstractC2396Xa2.p(str) && !str.equals(h())) {
                try {
                    ((InterfaceC0543Ff0) this.e).l(str);
                } catch (Throwable unused2) {
                }
            }
        }
        return bool;
    }

    public void m() {
        l = false;
        m = null;
        n = 0L;
        j = 0;
        k = 0;
        F82 f82 = (F82) this.h;
        if (f82 != null) {
            f82.g(null);
        }
        this.h = null;
        VirtualDisplay virtualDisplay = (VirtualDisplay) this.f;
        if (virtualDisplay != null) {
            virtualDisplay.release();
        }
        this.f = null;
        ImageReader imageReader = (ImageReader) this.g;
        if (imageReader != null) {
            imageReader.close();
        }
        this.g = null;
        MediaProjection mediaProjection = (MediaProjection) this.e;
        if (mediaProjection != null) {
            try {
                mediaProjection.unregisterCallback((SO1) this.i);
            } catch (Exception unused) {
            }
            mediaProjection.stop();
        }
        this.e = null;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r11v16 ??, still in use, count: 1, list:
          (r11v16 ?? I:java.lang.Object) from 0x0020: IPUT (r11v16 ?? I:java.lang.Object), (r29v0 'this' ?? I:XO A[IMMUTABLE_TYPE, THIS]) XO.i java.lang.Object
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:151)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:116)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:88)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:87)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:72)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:54)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:34)
        */
    public void n(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r11v16 ??, still in use, count: 1, list:
          (r11v16 ?? I:java.lang.Object) from 0x0020: IPUT (r11v16 ?? I:java.lang.Object), (r29v0 'this' ?? I:XO A[IMMUTABLE_TYPE, THIS]) XO.i java.lang.Object
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:151)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:116)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:88)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:87)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:72)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:54)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r30v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:237)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:223)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:168)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:401)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        */

    public void o() {
        UD0 ud0;
        QD0 qd0;
        AbstractC0112Bb1 abstractC0112Bb1 = ((C8630xf2) this.e).R;
        AbstractC8883yg1 abstractC8883yg1 = (C5451kx0) this.c;
        AbstractC0112Bb1 abstractC0112Bb12 = abstractC0112Bb1;
        while (true) {
            ud0 = (UD0) this.b;
            if (abstractC0112Bb12 == null) {
                break;
            }
            OD0 c = AbstractC4793iJ2.c(abstractC0112Bb12);
            if (c != null) {
                AbstractC8883yg1 abstractC8883yg12 = abstractC0112Bb12.U;
                if (abstractC8883yg12 != null) {
                    QD0 qd02 = (QD0) abstractC8883yg12;
                    OD0 od0 = qd02.y0;
                    qd02.x1(c);
                    qd0 = qd02;
                    if (od0 != abstractC0112Bb12) {
                        InterfaceC1619Po1 interfaceC1619Po1 = qd02.r0;
                        qd0 = qd02;
                        if (interfaceC1619Po1 != null) {
                            interfaceC1619Po1.invalidate();
                            qd0 = qd02;
                        }
                    }
                } else {
                    QD0 qd03 = new QD0(ud0, c);
                    abstractC0112Bb12.P0(qd03);
                    qd0 = qd03;
                }
                abstractC8883yg1.b0 = qd0;
                qd0.a0 = abstractC8883yg1;
                abstractC8883yg1 = qd0;
            } else {
                abstractC0112Bb12.P0(abstractC8883yg1);
            }
            abstractC0112Bb12 = abstractC0112Bb12.R;
        }
        UD0 s = ud0.s();
        abstractC8883yg1.b0 = s != null ? (C5451kx0) s.j0.c : null;
        this.d = abstractC8883yg1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [H30] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.ArrayList] */
    public List q() {
        Object rk1;
        try {
            rk1 = ((InterfaceC0439Ef0) this.b).a();
        } catch (Throwable th) {
            rk1 = new RK1(th);
        }
        if (rk1 instanceof RK1) {
            rk1 = "";
        }
        String str = (String) rk1;
        ?? r1 = H30.N;
        if (str != null && !AbstractC2396Xa2.p(str)) {
            try {
                JSONArray jSONArray = new JSONArray(str);
                C9204zy0 v = BU2.v(0, jSONArray.length());
                r1 = new ArrayList();
                Iterator it = v.iterator();
                while (((C8954yy0) it).hasNext()) {
                    JSONObject optJSONObject = jSONArray.optJSONObject(((AbstractC7704ty0) it).a());
                    C3693dw1 c3693dw1 = null;
                    if (optJSONObject != null) {
                        String k2 = AbstractC8195vw.k("m", optJSONObject);
                        if (k2.length() != 0 && optJSONObject.has("s")) {
                            c3693dw1 = new C3693dw1(optJSONObject.optLong("t", 0L), k2, optJSONObject.optBoolean("s"));
                        }
                    }
                    if (c3693dw1 != null) {
                        r1.add(c3693dw1);
                    }
                }
            } catch (Exception unused) {
            }
        }
        return r1;
    }

    public String toString() {
        switch (this.a) {
            case 1:
                StringBuilder sb = new StringBuilder("[");
                AbstractC0112Bb1 abstractC0112Bb1 = (AbstractC0112Bb1) this.f;
                C8630xf2 c8630xf2 = (C8630xf2) this.e;
                if (abstractC0112Bb1 == c8630xf2) {
                    sb.append("]");
                } else {
                    while (true) {
                        if (abstractC0112Bb1 != null && abstractC0112Bb1 != c8630xf2) {
                            sb.append(String.valueOf(abstractC0112Bb1));
                            if (abstractC0112Bb1.S == c8630xf2) {
                                sb.append("]");
                            } else {
                                sb.append(",");
                                abstractC0112Bb1 = abstractC0112Bb1.S;
                            }
                        }
                    }
                }
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public XO(UD0 ud0) {
        this.a = 1;
        this.b = ud0;
        C5451kx0 c5451kx0 = new C5451kx0(ud0);
        this.c = c5451kx0;
        this.d = c5451kx0;
        C8630xf2 c8630xf2 = c5451kx0.y0;
        this.e = c8630xf2;
        this.f = c8630xf2;
    }

    public XO(long[] jArr, long[] jArr2, boolean[] zArr, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, List list) {
        this.a = 4;
        this.b = jArr;
        this.c = jArr2;
        this.d = zArr;
        this.e = arrayList;
        this.f = arrayList2;
        this.g = arrayList3;
        this.h = arrayList4;
        this.i = list;
    }

    public XO(C3979f41 c3979f41, C4230g41 c4230g41, C3979f41 c3979f412, C4230g41 c4230g412, C7450sx0 c7450sx0) {
        this.a = 2;
        P31 p31 = P31.U;
        C1647Pv1 c1647Pv1 = C1647Pv1.V;
        this.b = c3979f41;
        this.c = c4230g41;
        this.d = c3979f412;
        this.e = c4230g412;
        this.f = c7450sx0;
        this.g = c1647Pv1;
        this.h = p31;
        this.i = new HashSet();
    }

    public XO(Set set) {
        this.a = 0;
        this.b = set;
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.h = new C6372od1();
        this.i = new C6372od1();
    }
}
